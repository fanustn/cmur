package com.tn.gov.service.casemanagement;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.dao.ClaimantMasterDao;
import com.tn.gov.dao.EmployerMasterDao;
import com.tn.gov.dao.InjuryDao;
import com.tn.gov.dao.casemanagement.CMURNotificationDao;
import com.tn.gov.dao.casemanagement.CaseManagementDao;
import com.tn.gov.dao.coverage.CarrierMasterDao;
import com.tn.gov.dao.coverage.TPAMasterDao;
import com.tn.gov.dao.most.WorklistFormEntryDao;
import com.tn.gov.entity.CMNotificationEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.URNotificationDetailsEntity;
import com.tn.gov.entity.cm.URNotificationEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMURNotificationMain;
import com.tn.gov.model.casemanagement.CMURNotificationWorkList;

@Service("cmurNotificationService")
@Transactional
public class CMURNotificationServiceImpl implements CMURNotificationService {
	private static final Logger log = LogManager.getLogger(CMURNotificationServiceImpl.class);

	@Autowired
	private CMURNotificationDao cmURNotificationDao;

	@Autowired
	ClaimantMasterDao claimantMasterDao;

	@Autowired
	private WorklistFormEntryDao worklistFormEntryDao;
	@Autowired
	private EmployerMasterDao employerMasterDao;

	@Autowired
	private CarrierMasterDao carrierDao;

	@Autowired
	private TPAMasterDao tpaDao;

	@Autowired
	private InjuryDao injuryDao;

	@Autowired
	private CaseManagementDao caseManagementDao;

	@Override
	public List<CMURNotificationWorkList> getCMURNotificationSearchList(CMURNotificationMain cmurNotification)
			throws ApplicationException {

		List<CMURNotificationWorkList> cmURNotificationList = new ArrayList<CMURNotificationWorkList>();
		try {
			cmURNotificationList = cmURNotificationDao.getCMURNotificationSearchList(cmurNotification);
		} catch (Exception ex) {
			log.error(
					"CMURNotificationServiceImpl:: getCMURNotificationSearchList=> Unable to fetch ClaimsHistoryInquiryMain List: "
							+ ex);
			throw new ApplicationException(ex.getMessage());
		}

		return cmURNotificationList;

	}

	@Override
	public CMURNotificationWorkList saveOrUpdateURNotification(CMURNotificationWorkList cmurNotificationWorkForm)
			throws ApplicationException {

		// TNC_CLT_CLAIMANT
		ClaimantMasterEntity claimantMasterEntity = null;
		if (cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantId() != null) {
			claimantMasterEntity = claimantMasterDao
					.getClaimantMasterById(cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantId());
		}
		if ((claimantMasterEntity != null) && (claimantMasterEntity.getClaimantId() != null)) {
			claimantMasterEntity.setAction("Edit");
			claimantMasterEntity
					.setClaimantFirstName(cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantFirstName());
			claimantMasterEntity
					.setClaimantLastName(cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantLastName());
			claimantMasterEntity.setClaimantMiddleInitial(
					cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantMiddleInitial());
			claimantMasterEntity.setClaimantSsn(cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantSsn());
			claimantMasterEntity = claimantMasterDao.createOrUpdateClaimantMaster(claimantMasterEntity);
		} else if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("New")) {
			claimantMasterEntity = new ClaimantMasterEntity();
			claimantMasterEntity.setAction("New");
			claimantMasterEntity
					.setClaimantFirstName(cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantFirstName());
			claimantMasterEntity
					.setClaimantLastName(cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantLastName());
			claimantMasterEntity.setClaimantMiddleInitial(
					cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantMiddleInitial());
			claimantMasterEntity.setClaimantSsn(cmurNotificationWorkForm.getClaimantMasterEntity().getClaimantSsn());
			claimantMasterEntity = claimantMasterDao.createOrUpdateClaimantMaster(claimantMasterEntity);
		}

		InjuryEntity injuryEntity = null;
		// udpate TNC_CLT_INJURY

		if (cmurNotificationWorkForm.getInjuryEntity().getClaimTranNumber() != null) {
			injuryEntity = injuryDao
					.getInjuryByClaimTransNumber(cmurNotificationWorkForm.getInjuryEntity().getClaimTranNumber());
		}
		if ((injuryEntity != null) && (injuryEntity.getClaimantId() != null)) {
			injuryEntity.setAction("Edit");
			cmurNotificationWorkForm.getInjuryEntity()
					.setClaimTranNumber(Long.parseLong(String.valueOf(injuryEntity.getClaimTranNumber())));
			injuryEntity.setStateFileNumber(cmurNotificationWorkForm.getInjuryEntity().getStateFileNumber());
			injuryEntity.setStateFileYear(cmurNotificationWorkForm.getInjuryEntity().getStateFileYear());
			injuryEntity.setEmployeeFirstName(cmurNotificationWorkForm.getInjuryEntity().getEmployeeFirstName());
			injuryEntity.setEmployeeMiddleInit(cmurNotificationWorkForm.getInjuryEntity().getEmployeeMiddleInit());
			injuryEntity.setEmployeeLastName(cmurNotificationWorkForm.getInjuryEntity().getEmployeeLastName());
			injuryEntity.setClaimEmployerName(cmurNotificationWorkForm.getInjuryEntity().getClaimEmployerName());
			injuryEntity.setInsurerClaimNumber(cmurNotificationWorkForm.getInjuryEntity().getInsurerClaimNumber()); // need
																													// to
			injuryEntity.setDateofInjury(cmurNotificationWorkForm.getInjuryEntity().getDateofInjury());

			injuryEntity = worklistFormEntryDao.createOrUpdateInjury(injuryEntity);
		} else if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("New")) {
			injuryEntity = new InjuryEntity();
			injuryEntity.setAction("New");
			injuryEntity.setStateFileNumber(cmurNotificationWorkForm.getInjuryEntity().getStateFileNumber());
			injuryEntity.setStateFileYear(cmurNotificationWorkForm.getInjuryEntity().getStateFileYear());
			injuryEntity.setEmployeeFirstName(cmurNotificationWorkForm.getInjuryEntity().getEmployeeFirstName());
			injuryEntity.setEmployeeMiddleInit(cmurNotificationWorkForm.getInjuryEntity().getEmployeeMiddleInit());
			injuryEntity.setEmployeeLastName(cmurNotificationWorkForm.getInjuryEntity().getEmployeeLastName());
			injuryEntity.setClaimEmployerName(cmurNotificationWorkForm.getInjuryEntity().getClaimEmployerName());
			injuryEntity.setInsurerClaimNumber(cmurNotificationWorkForm.getInjuryEntity().getInsurerClaimNumber()); // need
																													// to
			injuryEntity.setDateofInjury(cmurNotificationWorkForm.getInjuryEntity().getDateofInjury());

			injuryEntity = worklistFormEntryDao.createOrUpdateInjury(injuryEntity);
		}

		// TNC_EMT_EMPLOYER_ADDRESS
		if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("Edit")
				&& cmurNotificationWorkForm.getEmployerAddressEntity().getEmployerId() != null) {
			EmployerAddressEntity employerAddressEntity = employerMasterDao.getEmployerAddressByEmployeeId(
					cmurNotificationWorkForm.getEmployerAddressEntity().getEmployerId());
			employerAddressEntity.setAction("Edit");
			employerAddressEntity.setAddress1(cmurNotificationWorkForm.getEmployerAddressEntity().getAddress1());
			employerAddressEntity.setCity(cmurNotificationWorkForm.getEmployerAddressEntity().getCity());
			employerAddressEntity.setZip1(cmurNotificationWorkForm.getEmployerAddressEntity().getZip1());
			employerAddressEntity.setZip2(cmurNotificationWorkForm.getEmployerAddressEntity().getZip2());

			employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
		} else if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("New")) {
			EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
			employerAddressEntity.setAction("New");
			employerAddressEntity.setAddress1(cmurNotificationWorkForm.getEmployerAddressEntity().getAddress1());
			employerAddressEntity.setCity(cmurNotificationWorkForm.getEmployerAddressEntity().getCity());
			employerAddressEntity.setZip1(cmurNotificationWorkForm.getEmployerAddressEntity().getZip1());
			employerAddressEntity.setZip2(cmurNotificationWorkForm.getEmployerAddressEntity().getZip2());
			employerAddressEntity.setAction(cmurNotificationWorkForm.getAction());
			employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
		}
		EmployerMasterEntity employerMasterEntity = null;
		if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("Edit")
				&& cmurNotificationWorkForm.getEmployerMasterEntity() != null) {
			// TNC_EMT_EMPLOYER
			employerMasterEntity = employerMasterDao
					.getEmployerMasterById(cmurNotificationWorkForm.getEmployerMasterEntity().getEmployerId());
		}
		if ((employerMasterEntity != null) && (employerMasterEntity.getEmployerId() != null)) {
			employerMasterEntity.setAction("Edit");
			employerMasterEntity.setFein(cmurNotificationWorkForm.getEmployerMasterEntity() != null
					? cmurNotificationWorkForm.getEmployerMasterEntity().getFein()
					: null);
			employerMasterEntity.setEmployerName(cmurNotificationWorkForm.getEmployerMasterEntity().getEmployerName());
			employerMasterDao.createOrUpdateEmployerMaster(employerMasterEntity);

		} else if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("New")) {
			employerMasterEntity = new EmployerMasterEntity();
			employerMasterEntity.setAction("New");
			employerMasterEntity.setFein(cmurNotificationWorkForm.getEmployerMasterEntity() != null
					? cmurNotificationWorkForm.getEmployerMasterEntity().getFein()
					: null);
			employerMasterEntity.setEmployerName(cmurNotificationWorkForm.getEmployerMasterEntity().getEmployerName());
			employerMasterDao.createOrUpdateEmployerMaster(employerMasterEntity);
		}

		// TNC_EMT_STATE
		StateMasterEntity stateMasterEntity = null;
		if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("Edit")
				&& cmurNotificationWorkForm.getStateMasterEntity().getStateCode() != null) {
			stateMasterEntity = employerMasterDao
					.getStateMaster(cmurNotificationWorkForm.getStateMasterEntity().getStateCode());
		}
		if ((stateMasterEntity != null) && (stateMasterEntity.getStateCode() != null)) {
			stateMasterEntity.setAction("Edit");
			stateMasterEntity.setStateCode(cmurNotificationWorkForm.getStateMasterEntity().getStateCode());
			stateMasterEntity.setStateName(cmurNotificationWorkForm.getStateMasterEntity().getStateName());
			employerMasterDao.createOrUpdateStateMaster(stateMasterEntity);

		} else if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("New")) {
			stateMasterEntity = new StateMasterEntity();
			stateMasterEntity.setAction("New");
			stateMasterEntity.setStateCode(cmurNotificationWorkForm.getStateMasterEntity().getStateCode());
			stateMasterEntity.setStateName(cmurNotificationWorkForm.getStateMasterEntity().getStateName());
			//employerMasterDao.createOrUpdateStateMaster(stateMasterEntity);
		}

		// TNC_COT_CARRIER_ADDRESS for Insurance Carrier need to change
		CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
		// String addressId = "505";
		carrierAddressEntity.setCarrierAddrId(cmurNotificationWorkForm.getCarrierAddressEntity().getCarrierAddrId());
		carrierAddressEntity.setStreet1(cmurNotificationWorkForm.getCarrierAddressEntity().getStreet1());
		carrierAddressEntity.setStreet2(cmurNotificationWorkForm.getCarrierAddressEntity().getStreet2());
		carrierAddressEntity.setZip1(cmurNotificationWorkForm.getCarrierAddressEntity().getZip1());
		carrierAddressEntity.setZip2(cmurNotificationWorkForm.getCarrierAddressEntity().getZip2());
		carrierAddressEntity.setAddrType(cmurNotificationWorkForm.getCarrierAddressEntity().getAddrType());
		carrierAddressEntity.setStateCode(cmurNotificationWorkForm.getCarrierAddressEntity().getStateCode());
		carrierAddressEntity.setCityName(cmurNotificationWorkForm.getCarrierAddressEntity().getCityName());
		if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("Edit")
				&& cmurNotificationWorkForm.getCarrierAddressEntity().getCarrierAddrId() != null) {
			carrierAddressEntity.setAction("Edit");
			carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
		} else if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("New")) {
			carrierAddressEntity.setAction(cmurNotificationWorkForm.getAction());
			carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
		}

		// TNC_COT_TPA_ADDRESS
		TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
		tpaMasterAddressEntity.setAddressId(cmurNotificationWorkForm.getTpaMasterAddressEntity().getAddressId()); // addressId
		tpaMasterAddressEntity.setAddrType(cmurNotificationWorkForm.getTpaMasterAddressEntity().getAddrType());
		tpaMasterAddressEntity.setStreet1(cmurNotificationWorkForm.getTpaMasterAddressEntity().getStreet1());
		tpaMasterAddressEntity.setStreet2(cmurNotificationWorkForm.getTpaMasterAddressEntity().getStreet2());
		tpaMasterAddressEntity.setZip1(cmurNotificationWorkForm.getTpaMasterAddressEntity().getZip1());
		tpaMasterAddressEntity.setZip2(cmurNotificationWorkForm.getTpaMasterAddressEntity().getZip2());
		tpaMasterAddressEntity.setStateCode(cmurNotificationWorkForm.getTpaMasterAddressEntity().getStateCode());
		tpaMasterAddressEntity.setCityName(cmurNotificationWorkForm.getTpaMasterAddressEntity().getCityName());
		if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("Edit")
				&& cmurNotificationWorkForm.getTpaMasterAddressEntity().getAddressId() != null) {
			tpaMasterAddressEntity.setAction(cmurNotificationWorkForm.getAction());
			tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
		} else if (cmurNotificationWorkForm.getAction().equalsIgnoreCase("New")) {
			tpaMasterAddressEntity.setAction(cmurNotificationWorkForm.getAction());
			tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
		}

	//	saveOrUpdateCMURProviderInformation(cmurNotificationWorkForm);
		cmurNotificationWorkForm.setSuccess(true);
		return cmurNotificationWorkForm;
	}

	public CMURNotificationWorkList saveOrUpdateCMURProviderInformation(
			CMURNotificationWorkList cmURNotificationWorkform) throws ApplicationException {

		// TNC_CUT_UR_NOTIFICATION_H
		URNotificationEntity urNotificationEntity = new URNotificationEntity();
		URNotificationDetailsEntity urNotificationDetailsEntity=new URNotificationDetailsEntity();
		urNotificationDetailsEntity.setThresholdId(cmURNotificationWorkform.getUrNotificationDetailsEntity().getThresholdId());
		urNotificationEntity
				.setUrNotificationId(cmURNotificationWorkform.getUrNotificationEntity().getUrNotificationId());
		urNotificationEntity
				.setThresholdComments(cmURNotificationWorkform.getUrNotificationEntity().getThresholdComments());
		urNotificationEntity.setInitDate(cmURNotificationWorkform.getUrNotificationEntity().getInitDate());
		urNotificationEntity.setComment(cmURNotificationWorkform.getUrNotificationEntity().getComment());
		urNotificationEntity.setDateStReceived(cmURNotificationWorkform.getUrNotificationEntity().getDateStReceived());
		urNotificationEntity
				.setClaimTranNumber(cmURNotificationWorkform.getUrNotificationEntity().getClaimTranNumber());
		urNotificationEntity.setUrPrvrRgstId(cmURNotificationWorkform.getUrNotificationEntity().getUrPrvrRgstId());
		urNotificationEntity
				.setPrvrCntctPerson(cmURNotificationWorkform.getUrNotificationEntity().getPrvrCntctPerson());
		urNotificationEntity.setUserId(cmURNotificationWorkform.getUrNotificationEntity().getUserId());
		if (cmURNotificationWorkform.getAction().equalsIgnoreCase("New") && cmURNotificationWorkform.getUrNotificationEntity().getUrNotificationId() == null) {
			urNotificationEntity.setAction("New");
		} else if(cmURNotificationWorkform.getAction().equalsIgnoreCase("Edit") && cmURNotificationWorkform.getUrNotificationEntity().getUrNotificationId() != null  ){
			urNotificationDetailsEntity.setUrNotificationId(cmURNotificationWorkform.getUrNotificationEntity().getUrNotificationId());
			urNotificationEntity.setAction("Edit");
		}

	//	caseManagementDao.createOrUpdateURNotificationEntity(urNotificationEntity,urNotificationDetailsEntity);

		// TNC_CUT_CM_PRVR_RGST
		URPrvrRegistrationHEntity urPrvrRegistrationEntity = new URPrvrRegistrationHEntity();
		urPrvrRegistrationEntity
				.setUrRegistrationID(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrRegistrationID());
		urPrvrRegistrationEntity.setUrProviderCompanyName(
				cmURNotificationWorkform.getUrProviderRegisterEntity().getUrProviderCompanyName());
		urPrvrRegistrationEntity.setUrStreet1(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrStreet1());
		urPrvrRegistrationEntity.setUrStreet2(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrStreet2());
		urPrvrRegistrationEntity.setUrCity(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrCity());
		urPrvrRegistrationEntity.setUrState(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrState());
		urPrvrRegistrationEntity.setUrZip1(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrZip1());
		urPrvrRegistrationEntity.setUrZip2(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrZip2());
		urPrvrRegistrationEntity.setUrFaxNbr(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrFaxNbr());
		urPrvrRegistrationEntity
				.setUrOfficePhoneNbr(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrOfficePhoneNbr());
		urPrvrRegistrationEntity.setUrEmail(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrEmail());
		urPrvrRegistrationEntity
				.setRegisterSTA(cmURNotificationWorkform.getUrProviderRegisterEntity().getRegisterSTA());
		urPrvrRegistrationEntity
				.setDateFormRecieved(cmURNotificationWorkform.getUrProviderRegisterEntity().getDateFormRecieved());
		urPrvrRegistrationEntity.setUserId(cmURNotificationWorkform.getUrProviderRegisterEntity().getUserId());
		urPrvrRegistrationEntity
				.setUrRegistrationNbr(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrRegistrationNbr());
		urPrvrRegistrationEntity
				.setUrRgstStaCmnt(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrRgstStaCmnt());
		urPrvrRegistrationEntity.setUrCmnt(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrCmnt());
		urPrvrRegistrationEntity
				.setUrPrvrSubContract(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrPrvrSubContract());
		urPrvrRegistrationEntity.setUrDateRgstLetterSent(
				cmURNotificationWorkform.getUrProviderRegisterEntity().getUrDateRgstLetterSent());
		urPrvrRegistrationEntity
				.setUrCmrceInsLicNbr(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrCmrceInsLicNbr());
		urPrvrRegistrationEntity.setUrSubmitBy(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrSubmitBy());
		urPrvrRegistrationEntity.setUrTitle(cmURNotificationWorkform.getUrProviderRegisterEntity().getUrTitle());
		urPrvrRegistrationEntity.setCloseDate(cmURNotificationWorkform.getUrProviderRegisterEntity().getCloseDate());
		urPrvrRegistrationEntity.setPassword(cmURNotificationWorkform.getUrProviderRegisterEntity().getPassword());

		if (cmURNotificationWorkform.getAction().equalsIgnoreCase("New") && cmURNotificationWorkform.getUrProviderRegisterEntity().getUrRegistrationID() == null) {
			urPrvrRegistrationEntity
			.setDateFormRecieved(new Date());
			urPrvrRegistrationEntity.setAction("New");
			caseManagementDao.createOrUpdateURPrvrRegistrationEntity(urPrvrRegistrationEntity);
		} else if(cmURNotificationWorkform.getAction().equalsIgnoreCase("Edit") && cmURNotificationWorkform.getUrProviderRegisterEntity().getUrRegistrationID() != null ) {
			urPrvrRegistrationEntity.setAction("Edit");
			caseManagementDao.createOrUpdateURPrvrRegistrationEntity(urPrvrRegistrationEntity);
		}

		

		/// saveOrUpdateCMInstituedReasons(cmURNotificationWorkform);
		cmURNotificationWorkform.setSuccess(true);
		return cmURNotificationWorkform;
	}

}
