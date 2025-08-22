package com.tn.gov.service.casemanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.dao.ClaimantMasterDao;
import com.tn.gov.dao.EmployerMasterDao;
import com.tn.gov.dao.InjuryDao;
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
import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.model.casemanagement.CMRegistration;
import com.tn.gov.entity.cm.CMThresholdEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.model.casemanagement.Notifications;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.mapper.EmployerMasterMapper;
import com.tn.gov.model.StateMaster;
import com.tn.gov.model.casemanagement.CMCodesInquiry;
import com.tn.gov.model.casemanagement.CMNotificationClaimHandler;
import com.tn.gov.model.casemanagement.CMNotificationInsurerClaim;
import com.tn.gov.model.casemanagement.CMNotificationSearchForm;
import com.tn.gov.model.casemanagement.CMNotificationWorkList;
import com.tn.gov.model.casemanagement.CMRegStatus;
import com.tn.gov.model.casemanagement.CMStatusOverride;
import com.tn.gov.util.MessagesUtil;

@Service("CaseManagementService")
@Transactional
public class CaseManagementServiceImpl implements CaseManagementService {

	@Autowired
	private CaseManagementDao caseManagementDao;

	@Autowired
	private ClaimantMasterDao claimantMasterDao;

	@Autowired
	private WorklistFormEntryDao worklistFormEntryDao;

	@Autowired
	private InjuryDao injuryDao;

	@Autowired
	private EmployerMasterDao employerMasterDao;

	@Autowired
	private CarrierMasterDao carrierDao;

	@Autowired
	private TPAMasterDao tpaDao;

	@Autowired
	private MessagesUtil messageUtil;
	private static final Logger log = LogManager.getLogger(CaseManagementServiceImpl.class);

	public List<Notifications> getNotificationsEntity(Notifications notificationsEntity)
			throws ApplicationException {
		List<Notifications> result = caseManagementDao.getNotificationsEntity(notificationsEntity);
		return result;
	}

	@Override
	public List<EmployerMasterEntity> getEmployerMasterEntity(String fein) throws ApplicationException {
		return caseManagementDao.getDoingBusinessAsByEmployerMasterEntity(fein);
	}

	@Override
	public List<CarrierMasterEntity> getCarrierMasterEntityByCarrierFein(String carrierFein)
			throws ApplicationException {
		List<CarrierMasterEntity> carrierMasterEntityList = new ArrayList<CarrierMasterEntity>();
		List<String> carrierNames = caseManagementDao.getCarrierNamesByCarrierMasterEntity(carrierFein);
		for (String str : carrierNames) {
			CarrierMasterEntity carrierMasterEntity = new CarrierMasterEntity();
			carrierMasterEntity.setCarrierName(str);
			carrierMasterEntityList.add(carrierMasterEntity);

		}
		return carrierMasterEntityList;
	}

	@Override
	public List<CMIndividualRegisterEntity> getCMIndividualEntityByCarrierFein(String carrierFein)
			throws ApplicationException {
		return caseManagementDao.getCaseManagerNamesByIndividualRegisterEntity(carrierFein);
	}

	@Override
	public List<CMNotificationWorkList> getCMNotificationWorkListSearch(
			CMNotificationSearchForm cmNotificationSearchForm) throws ApplicationException {
		return caseManagementDao.getCMNotificationWorkListSearch(cmNotificationSearchForm);
	}

	@Override
	public List<CMRegistration> getCMRegistrationSearchEntity(CMRegistration request)
			throws ApplicationException {
		return caseManagementDao.getCMRegistrationSearchEntity(request);
	}

	@Override
	public List<CMRegistration> getCMRegistrationDetails(String request) throws ApplicationException {
		return caseManagementDao.getCMRegistrationDetails(request);
	}

	@Override
	public List<CMRegistration> getCMRegistrationSave(CMRegistration request) throws ApplicationException {
		return caseManagementDao.getCMRegistrationSave(request);
	}

	@Override
	public CMStatusOverride fetchCMPRegDetails() throws ApplicationException {
		return caseManagementDao.fetchCMPRegDetails();
	}

	@Override
	public void updateCMPRegStatus(CMRegStatus regStatus) throws ApplicationException {
		caseManagementDao.updateCMPRegStatus(regStatus);
	}

	@Override
	public CMStatusOverride fetchCMARegDetails() throws ApplicationException {
		return caseManagementDao.fetchCMARegDetails();
	}

	@Override
	public void updateCMARegStatus(CMRegStatus regStatus) throws ApplicationException {
		caseManagementDao.updateCMARegStatus(regStatus);
	}

	@Override
	public CMStatusOverride fetchURPRegDetails() throws ApplicationException {
		return caseManagementDao.fetchURPRegDetails();
	}

	@Override
	public void updateURPRegStatus(CMRegStatus regStatus) throws ApplicationException {
		caseManagementDao.updateURPRegStatus(regStatus);
	}

	@Override
	public List<CMCodesInquiry> fetchCodesInquiry(CMCodesInquiry codesInq) throws ApplicationException {
		return caseManagementDao.fetchCodesInquiry(codesInq);
	}

	@Override
	public List<CMPrvrRegistrationEntity> fetchPrvrReg(CMPrvrRegistrationEntity request) throws ApplicationException {
		return caseManagementDao.fetchPrvrReg(request);
	}

	@Override
	public CMPrvrRegistrationEntity savePrvrReg(CMPrvrRegistrationEntity request) throws ApplicationException {
		return caseManagementDao.savePrvrReg(request);
	}

	public CMNotificationWorkList getCMNotificationWorkLists() throws ApplicationException {
		CMNotificationWorkList cmNotificationWorkList = new CMNotificationWorkList();
		return cmNotificationWorkList;
	}

	@Override
	public CMNotificationWorkList saveOrUpdateClaimantInformation(CMNotificationWorkList cmNotificationWorkform)
			throws ApplicationException {

		// TNC_CLT_CLAIMANT
		ClaimantMasterEntity claimantMasterEntity = null;
		if (cmNotificationWorkform.getClaimantMasterEntity().getClaimantId() != null) {
			claimantMasterEntity = claimantMasterDao
					.getClaimantMasterById(cmNotificationWorkform.getClaimantMasterEntity().getClaimantId());
		}
		if ((claimantMasterEntity != null) && (claimantMasterEntity.getClaimantId() != null)) {
			claimantMasterEntity.setAction("Edit");
		} else {
			claimantMasterEntity = new ClaimantMasterEntity();
			claimantMasterEntity.setAction("New");
		}

		claimantMasterEntity
				.setClaimantFirstName(cmNotificationWorkform.getClaimantMasterEntity().getClaimantFirstName());
		claimantMasterEntity
				.setClaimantLastName(cmNotificationWorkform.getClaimantMasterEntity().getClaimantLastName());
		claimantMasterEntity
				.setClaimantMiddleInitial(cmNotificationWorkform.getClaimantMasterEntity().getClaimantMiddleInitial());
		claimantMasterEntity.setClaimantSsn(cmNotificationWorkform.getClaimantMasterEntity().getClaimantSsn());
		claimantMasterEntity = claimantMasterDao.createOrUpdateClaimantMaster(claimantMasterEntity);

		InjuryEntity injuryEntity = null;
		// udpate TNC_CLT_INJURY

		if (cmNotificationWorkform.getInjuryEntity().getClaimTranNumber() != null) {
			injuryEntity = injuryDao
					.getInjuryByClaimTransNumber(cmNotificationWorkform.getInjuryEntity().getClaimTranNumber());
		}
		if ((injuryEntity != null) && (injuryEntity.getClaimantId() != null)) {
			injuryEntity.setAction("Edit");
			cmNotificationWorkform.getInjuryEntity()
					.setClaimTranNumber(Long.parseLong(String.valueOf(injuryEntity.getClaimTranNumber())));
		} else {
			injuryEntity = new InjuryEntity();
			injuryEntity.setAction("New");
		}
		injuryEntity.setStateFileNumber(cmNotificationWorkform.getInjuryEntity().getStateFileNumber());
		injuryEntity.setStateFileYear(cmNotificationWorkform.getInjuryEntity().getStateFileYear());
		injuryEntity.setEmployeeFirstName(cmNotificationWorkform.getInjuryEntity().getEmployeeFirstName());
		injuryEntity.setEmployeeMiddleInit(cmNotificationWorkform.getInjuryEntity().getEmployeeMiddleInit());
		injuryEntity.setEmployeeLastName(cmNotificationWorkform.getInjuryEntity().getEmployeeLastName());
		injuryEntity.setClaimEmployerName(cmNotificationWorkform.getInjuryEntity().getClaimEmployerName());
		injuryEntity.setInsurerClaimNumber(cmNotificationWorkform.getInjuryEntity().getInsurerClaimNumber()); // need to
		injuryEntity.setDateofInjury(cmNotificationWorkform.getInjuryEntity().getDateofInjury());

		injuryEntity = worklistFormEntryDao.createOrUpdateInjury(injuryEntity);
		// TNC_EMT_EMPLOYER_ADDRESS
		if (cmNotificationWorkform.getAction().equalsIgnoreCase("Edit")
				&& cmNotificationWorkform.getEmployerAddressEntity().getEmployerId() != null) {
			EmployerAddressEntity employerAddressEntity = employerMasterDao
					.getEmployerAddressByEmployeeId(cmNotificationWorkform.getEmployerAddressEntity().getEmployerId());
			employerAddressEntity.setAction("Edit");
			employerAddressEntity.setAddress1(cmNotificationWorkform.getEmployerAddressEntity().getAddress1());
			employerAddressEntity.setCity(cmNotificationWorkform.getEmployerAddressEntity().getCity());
			employerAddressEntity.setZip1(cmNotificationWorkform.getEmployerAddressEntity().getZip1());
			employerAddressEntity.setZip2(cmNotificationWorkform.getEmployerAddressEntity().getZip2());

			employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
		} else if (cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
			EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
			employerAddressEntity.setAction("New");
			employerAddressEntity.setAddress1(cmNotificationWorkform.getEmployerAddressEntity().getAddress1());
			employerAddressEntity.setCity(cmNotificationWorkform.getEmployerAddressEntity().getCity());
			employerAddressEntity.setZip1(cmNotificationWorkform.getEmployerAddressEntity().getZip1());
			employerAddressEntity.setZip2(cmNotificationWorkform.getEmployerAddressEntity().getZip2());
			employerAddressEntity.setAction(cmNotificationWorkform.getAction());
			employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
		}

		// TNC_EMT_EMPLOYER
		EmployerMasterEntity employerMasterEntity = employerMasterDao
				.getEmployerMasterById(cmNotificationWorkform.getEmployerMasterEntity().getEmployerId());
		if ((employerMasterEntity != null) && (employerMasterEntity.getEmployerId() != null)) {
			employerMasterEntity.setAction("Edit");

		} else {
			employerMasterEntity = new EmployerMasterEntity();
			employerMasterEntity.setAction("New");
		}
		employerMasterEntity.setFein(cmNotificationWorkform.getEmployerMasterEntity().getFein());
		employerMasterEntity.setEmployerName(cmNotificationWorkform.getEmployerMasterEntity().getEmployerName());
		employerMasterDao.createOrUpdateEmployerMaster(employerMasterEntity);

		// TNC_EMT_STATE
		StateMasterEntity stateMasterEntity = employerMasterDao
				.getStateMaster(cmNotificationWorkform.getStateMasterEntity().getStateCode());
		if ((stateMasterEntity != null) && (stateMasterEntity.getStateCode() != null)) {
			stateMasterEntity.setAction("Edit");

		} else {
			stateMasterEntity = new StateMasterEntity();
			stateMasterEntity.setAction("New");
		}
		stateMasterEntity.setStateName(cmNotificationWorkform.getStateMasterEntity().getStateName());
		employerMasterDao.createOrUpdateStateMaster(stateMasterEntity);

		// TNC_COT_CARRIER_ADDRESS for Insurance Carrier need to change
		CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
		carrierAddressEntity.setCarrierAddrId(cmNotificationWorkform.getCarrierAddressEntity().getCarrierAddrId());
		carrierAddressEntity.setStreet1(cmNotificationWorkform.getCarrierAddressEntity().getStreet1());
		carrierAddressEntity.setStreet2(cmNotificationWorkform.getCarrierAddressEntity().getStreet2());
		carrierAddressEntity.setZip1(cmNotificationWorkform.getCarrierAddressEntity().getZip1());
		carrierAddressEntity.setZip2(cmNotificationWorkform.getCarrierAddressEntity().getZip2());
		if (cmNotificationWorkform.getAction().equalsIgnoreCase("Edit")
				&& cmNotificationWorkform.getCarrierAddressEntity().getCarrierAddrId() != null) {
			carrierAddressEntity.setAction("Edit");
			carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
		} else if (cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
			carrierAddressEntity.setAction(cmNotificationWorkform.getAction());
			carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
		}

		// TNC_COT_TPA_ADDRESS
		TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
		tpaMasterAddressEntity.setAddressId(cmNotificationWorkform.getTpaMasterAddressEntity().getAddressId()); // addressId
		tpaMasterAddressEntity.setStreet1(cmNotificationWorkform.getTpaMasterAddressEntity().getStreet1());
		tpaMasterAddressEntity.setStreet2(cmNotificationWorkform.getTpaMasterAddressEntity().getStreet2());
		tpaMasterAddressEntity.setZip1(cmNotificationWorkform.getTpaMasterAddressEntity().getZip1());
		tpaMasterAddressEntity.setZip2(cmNotificationWorkform.getTpaMasterAddressEntity().getZip2());
		if (cmNotificationWorkform.getAction().equalsIgnoreCase("Edit")
				&& cmNotificationWorkform.getTpaMasterAddressEntity().getAddressId() != null) {
			tpaMasterAddressEntity.setAction(cmNotificationWorkform.getAction());
			tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
		} else if (cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
			tpaMasterAddressEntity.setAction(cmNotificationWorkform.getAction());
			tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
		}
		// TNC_CUT_CM_NOTE_H
		CMNotificationEntity cmNotificationEntity = new CMNotificationEntity();
		if (cmNotificationWorkform.getCmNotificationEntity() != null) {

			cmNotificationEntity
					.setCmNotificationId(cmNotificationWorkform.getCmNotificationEntity().getCmNotificationId());
			cmNotificationEntity
					.setThresholdComments(cmNotificationWorkform.getCmNotificationEntity().getThresholdComments());
			cmNotificationEntity.setRefDate(cmNotificationWorkform.getCmNotificationEntity().getRefDate());
			cmNotificationEntity.setDateFceMtg(cmNotificationWorkform.getCmNotificationEntity().getDateFceMtg());
			cmNotificationEntity
					.setDateStReceived(cmNotificationWorkform.getCmNotificationEntity().getDateStReceived());
			if (cmNotificationWorkform.getAction().equalsIgnoreCase("Edit")
					&& cmNotificationWorkform.getCmNotificationEntity().getCmNotificationId() != null) {
				cmNotificationEntity.setAction(cmNotificationWorkform.getAction());
				caseManagementDao.createOrUpdateCMNotificationEntity(cmNotificationEntity);
			} else if (cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
				cmNotificationEntity.setAction(cmNotificationWorkform.getAction());
				caseManagementDao.createOrUpdateCMNotificationEntity(cmNotificationEntity);
			}
		}
		cmNotificationWorkform.setSuccess(true);

		return cmNotificationWorkform;

		// return caseManagementDao.saveOrUpdateCMNotification(cmNotificationWorkList);

	}

	public CMNotificationWorkList saveOrUpdateCMProviderInformation(CMNotificationWorkList cmNotificationWorkform)
			throws ApplicationException {

		// TNC_CUT_CM_NOTE_H
		CMNotificationEntity cmNotificationEntity = new CMNotificationEntity();

		
		cmNotificationEntity
				.setThresholdComments(cmNotificationWorkform.getCmNotificationEntity().getThresholdComments());
		cmNotificationEntity.setRefDate(cmNotificationWorkform.getCmNotificationEntity().getRefDate());
		cmNotificationEntity.setDateFceMtg(cmNotificationWorkform.getCmNotificationEntity().getDateFceMtg());
		cmNotificationEntity.setDateStReceived(cmNotificationWorkform.getCmNotificationEntity().getDateStReceived());
		if(cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
			cmNotificationEntity.setAction("New");
		}else {
			cmNotificationEntity.setAction("Edit");
			cmNotificationEntity
			.setCmNotificationId(cmNotificationWorkform.getCmNotificationEntity().getCmNotificationId());
		}
		
		 caseManagementDao.createOrUpdateCMNotificationEntity(cmNotificationEntity);
		// TNC_CUT_CM_INDV_RGST_H
		CMIndividualRegisterEntity cmIndividualRegisterEntity = new CMIndividualRegisterEntity();

		cmIndividualRegisterEntity.setIndividualRegisterID(cmNotificationWorkform.getCmIndividualRegisterEntity().getIndividualRegisterID());
		cmIndividualRegisterEntity.setIndividualLastName(cmNotificationWorkform.getCmIndividualRegisterEntity().getIndividualLastName());
		cmIndividualRegisterEntity.setIndividualFisrtName(cmNotificationWorkform.getCmIndividualRegisterEntity().getIndividualFisrtName());
		cmIndividualRegisterEntity.setCmnt(cmNotificationWorkform.getCmIndividualRegisterEntity().getCmnt());
		cmIndividualRegisterEntity.setRegisterSTA(cmNotificationWorkform.getCmIndividualRegisterEntity().getRegisterSTA());
		if(cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
			cmIndividualRegisterEntity.setAction("New");
		}else {
			cmIndividualRegisterEntity.setAction("Edit");
		}
		
		
		caseManagementDao.createOrUpdateCMIndividualRegisterEntity(cmIndividualRegisterEntity);

		// TNC_CUT_CM_PRVR_RGST
		CMPrvrRegistrationEntity CMPrvrRegistrationEntity = new CMPrvrRegistrationEntity();

		CMPrvrRegistrationEntity
				.setRegistrationID(cmNotificationWorkform.getCmProviderRegisterEntity().getRegistrationID());
		CMPrvrRegistrationEntity
				.setProviderCompanyName(cmNotificationWorkform.getCmProviderRegisterEntity().getProviderCompanyName());
		CMPrvrRegistrationEntity.setStreet1(cmNotificationWorkform.getCmProviderRegisterEntity().getStreet1());
		CMPrvrRegistrationEntity.setStreet2(cmNotificationWorkform.getCmProviderRegisterEntity().getStreet2());
		CMPrvrRegistrationEntity.setCity(cmNotificationWorkform.getCmProviderRegisterEntity().getCity());
		CMPrvrRegistrationEntity.setState(cmNotificationWorkform.getCmProviderRegisterEntity().getState());
		CMPrvrRegistrationEntity.setZip1(cmNotificationWorkform.getCmProviderRegisterEntity().getZip1());
		CMPrvrRegistrationEntity.setZip2(cmNotificationWorkform.getCmProviderRegisterEntity().getZip2());
		CMPrvrRegistrationEntity.setFaxNbr(cmNotificationWorkform.getCmProviderRegisterEntity().getFaxNbr());
		CMPrvrRegistrationEntity.setOfficePhoneNbr(cmNotificationWorkform.getCmProviderRegisterEntity().getOfficePhoneNbr());
		CMPrvrRegistrationEntity.setEmail(cmNotificationWorkform.getCmProviderRegisterEntity().getEmail());
		if(cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
			CMPrvrRegistrationEntity.setAction("New");
		}else {
			CMPrvrRegistrationEntity.setAction("Edit");
		}
		
		caseManagementDao.createOrUpdateCMPrvrRegistrationEntity(CMPrvrRegistrationEntity);

		saveOrUpdateCMInstituedReasons(cmNotificationWorkform);
		cmNotificationWorkform.setSuccess(true);
		return cmNotificationWorkform;
	}

	public CMNotificationWorkList saveOrUpdateCMInstituedReasons(CMNotificationWorkList cmNotificationWorkform)
			throws ApplicationException {
		if (cmNotificationWorkform.getAction().equalsIgnoreCase("New")) {
			cmNotificationWorkform.getCmAdditionalDetailsEntity().setAction("New");
		} else {
			cmNotificationWorkform.getCmAdditionalDetailsEntity().setAction("Edit");
		}
		// TNC_CUT_CM_ADDL_DTLS
		caseManagementDao
				.createOrUpdateCMAdditionalDetailsEntity(cmNotificationWorkform.getCmAdditionalDetailsEntity());
		cmNotificationWorkform.setSuccess(true);
		return cmNotificationWorkform;
	}

	@Override
	public List<CMTreatingFacilityEntity> fetchTreatingFacility(CMTreatingFacilityEntity request)
			throws ApplicationException {
		return caseManagementDao.fetchTreatingFacility(request);
	}

	@Override
	public CMTreatingFacilityEntity saveTreatingFacilit(CMTreatingFacilityEntity request) throws ApplicationException {
		return caseManagementDao.saveTreatingFacilit(request);
	}

	@Override
	public List<CMMediCarePrvrEntity> fetchMediCarePrvr(CMMediCarePrvrEntity request) throws ApplicationException {
		return caseManagementDao.fetchMediCarePrvr(request);
	}

	@Override
	public CMMediCarePrvrEntity saveMediCarePrvr(CMMediCarePrvrEntity request) throws ApplicationException {
		return caseManagementDao.saveMediCarePrvr(request);
	}

	@Override
	public List<CMPrvrRegistrationEntity> getCMProviderNameANdIds(Long cmNotificationId) throws ApplicationException {

		return caseManagementDao.getCMProviderNameANdIds(cmNotificationId);
	}

	@Override
	public List<CMNotificationInsurerClaim> getInsurerCarrierDetails(String insurerClaimId)
			throws ApplicationException {
		return caseManagementDao.getInsurerCarrierDetails(insurerClaimId);
	}

	@Override
	public List<CMNotificationClaimHandler> getClaimHandlerDetails(String insurerClaimId) throws ApplicationException {
		return caseManagementDao.getClaimHandlerDetails(insurerClaimId);
	}
	
	public List<CMThresholdEntity> getCMInstitutedReasonsDropdown(String insurerClaimId) throws ApplicationException{
		return caseManagementDao.getCMInstitutedReasonsDropdown(insurerClaimId);
	}
	

	@Override
	public Map<String, String> fetchSplCodeList() throws ApplicationException {
		return caseManagementDao.fetchSplCodeList();
	}

	public CMThresholdEntity getCMInstitutedReasonsByNoteId(String cmNoteId) throws ApplicationException{
		
		return caseManagementDao.getCMInstitutedReasonsByNoteId(cmNoteId).size()>0?caseManagementDao.getCMInstitutedReasonsByNoteId(cmNoteId).get(0):null;
	}
	@Override
	public List<StateMaster> getStateList() throws ApplicationException{
		List<StateMaster> stateMasterList = EmployerMasterMapper.stateMasterListMapper(employerMasterDao.getStateList());
		return stateMasterList;
	}


}
