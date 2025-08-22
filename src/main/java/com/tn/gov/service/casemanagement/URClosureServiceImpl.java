package com.tn.gov.service.casemanagement;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.dao.ClaimantMasterDao;
import com.tn.gov.dao.EmployerMasterDao;
import com.tn.gov.dao.InjuryDao;
import com.tn.gov.dao.casemanagement.CMClosureHeaderDao;
import com.tn.gov.dao.casemanagement.CaseManagementDao;
import com.tn.gov.dao.casemanagement.URClosureDao;
import com.tn.gov.dao.coverage.CarrierMasterDao;
import com.tn.gov.dao.coverage.TPAMasterDao;
import com.tn.gov.dao.most.WorklistFormEntryDao;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
//import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.dao.casemanagement.UrCommonEntitiesDao;
//import com.tn.gov.entity.MedCareProviderMasterEntity;
import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.entity.cm.PortalFormLogEntity;
import com.tn.gov.entity.cm.URAuthTreatingPhysicianEntity;
import com.tn.gov.entity.cm.URClosureChiroDEntity;
import com.tn.gov.entity.cm.URClosureChiroHEntity;
import com.tn.gov.entity.cm.URClosureConcurrentDEntity;
import com.tn.gov.entity.cm.URClosureConcurrentHEntity;
import com.tn.gov.entity.cm.URClosureHEntity;
import com.tn.gov.entity.cm.URClosurePreAdmissionDEntity;
import com.tn.gov.entity.cm.URClosureRetroHEntity;
import com.tn.gov.entity.cm.URClosureTreatmentEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.entity.cm.UrClosureAdjusterEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherDEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherHEntity;
import com.tn.gov.entity.cm.UrClosureRetroDEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.URClosureDetails;
import com.tn.gov.model.casemanagement.URClosureMain;
import com.tn.gov.model.casemanagement.URClosureWorkList;

@Service("urClosureService")
@Transactional
public class URClosureServiceImpl implements URClosureService {
	private static final Logger log = LogManager.getLogger(URClosureServiceImpl.class);

	@Autowired
	private URClosureDao urClosureDao;
	
	@Autowired
	ClaimantMasterDao claimantMasterDao;
	
	@Autowired
	private CarrierMasterDao carrierDao;

	@Autowired
	private TPAMasterDao tpaDao;

	@Autowired
	private InjuryDao injuryDao;

	
	@Autowired
	private CaseManagementDao caseManagementDao;
	
	@Autowired
	private WorklistFormEntryDao worklistFormEntryDao;

	@Autowired
	private EmployerMasterDao employerMasterDao;
	
	@Autowired
	private CMClosureHeaderDao cmClosureHeaderDao;
	@Autowired
	private UrCommonEntitiesDao urCommonEntitiesDao;

	/**
	 * This method is used to retrieve a list of ClaimsHistoryInquiryMain objects for the given ClaimsHistoryInquiryMain  object.
	 * 
	 * @author cg10934
	 * @param claimsHistoryInquiry of type ClaimsHistoryInquiryMain
	 * @return List<ClaimsHistoryInquiryMain> list of ClaimsHistoryInquiryMain objects
	 * @exception throws ApplicationException
	 * 
	 */	
	@Override
	public List<URClosureWorkList> getSearchList(URClosureMain urClosureMain) throws ApplicationException {
		
		List<URClosureWorkList> urClosureWorkList = new ArrayList<URClosureWorkList> ();
		try {
			urClosureWorkList = urClosureDao.getSearchList(urClosureMain);
			
			
		} catch (Exception ex) {
			log.error("CMClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		
		return urClosureWorkList;
	}

	@Override
	public URClosureDetails getCaseManagementClosureDetails(URClosureMain claimsHistoryInquiry) throws ApplicationException {
		return urClosureDao.getCaseManagementClosureDetails(claimsHistoryInquiry);
		
	}
	
	
	@Override
	public URClosureWorkList getURClosureUtilizationReview(URClosureMain urClosureMain) throws ApplicationException {

		URClosureWorkList urClosureWorkList = null;
		try {
			urClosureWorkList = urClosureDao.getURClosureUtilizationReview(urClosureMain);

		} catch (Exception ex) {
			log.error(
					"CMClosureServiceImpl::getURClosureUtilizationReview => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return urClosureWorkList;
	}

	@Override
	public URClosureWorkList getURClosurePhysicalTheraphyReview(URClosureMain urClosureMain) throws ApplicationException {
		
		URClosureWorkList urClosureWorkList =null;
		try {
			urClosureWorkList = urClosureDao.getURClosurePhysicalTheraphyReview(urClosureMain);
			
			
		} catch (Exception ex) {
			log.error("CMClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return urClosureWorkList;
	}


	@Override
	public URClosureWorkList getURClosurePreAdmissionReview(URClosureMain urClosureMain) throws ApplicationException {
		
		URClosureWorkList urClosureWorkList =null;
		try {
			urClosureWorkList = urClosureDao.getURClosurePreAdmissionReview(urClosureMain);
			
			
		} catch (Exception ex) {
			log.error("CMClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return urClosureWorkList;
	}

	
	
	@Override
	public URClosureWorkList getURClosureRetrospectiveReview(URClosureMain urClosureMain) throws ApplicationException {
		
		URClosureWorkList urClosureWorkList =null;
		try {
			urClosureWorkList = urClosureDao.getURClosureRetrospectiveReview(urClosureMain);
			
			
		} catch (Exception ex) {
			log.error("CMClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return urClosureWorkList;
	}

	@Override
	public URClosureWorkList getURClosureConcurrentReview(URClosureMain urClosureMain) throws ApplicationException {
		
		URClosureWorkList urClosureWorkList =null;
		try {
			urClosureWorkList = urClosureDao.getURClosureConcurrentReview(urClosureMain);
			
			
		} catch (Exception ex) {
			log.error("CMClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return urClosureWorkList;
	}

	@Override
	public URClosureWorkList getURClosureChiropracticReview(URClosureMain urClosureMain) throws ApplicationException {
		
		URClosureWorkList urClosureWorkList =null;
		try {
			urClosureWorkList = urClosureDao.getURClosureChiropracticReview(urClosureMain);
			
			
		} catch (Exception ex) {
			log.error("CMClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return urClosureWorkList;
	}
	@Override
	public URClosureWorkList getURClosureTreatments(URClosureMain urClosureMain) throws ApplicationException {
		
		URClosureWorkList urClosureWorkList =null;
		try {
			urClosureWorkList = urClosureDao.getURClosureTreatments(urClosureMain);
			
			
		} catch (Exception ex) {
			log.error("URClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return urClosureWorkList;
	}
	public URClosureWorkList saveOrUpdateURClousure(URClosureWorkList urClosureWorkList) throws ApplicationException {
	InjuryEntity injuryEntity = null;
		// udpate TNC_CLT_INJURY

		if (urClosureWorkList.getInjuryEntity().getClaimTranNumber() != null) {
			injuryEntity = injuryDao.getInjuryByClaimTransNumber(urClosureWorkList.getInjuryEntity().getClaimTranNumber());
		}
		if ((injuryEntity != null) && (injuryEntity.getClaimantId() != null)) {
			injuryEntity.setAction("Edit");
			urClosureWorkList.getInjuryEntity()
					.setClaimTranNumber(Long.parseLong(String.valueOf(injuryEntity.getClaimTranNumber())));
			injuryEntity.setStateFileNumber(urClosureWorkList.getInjuryEntity().getStateFileNumber());
			injuryEntity.setStateFileYear(urClosureWorkList.getInjuryEntity().getStateFileYear());
			injuryEntity.setEmployeeFirstName(urClosureWorkList.getInjuryEntity().getEmployeeFirstName());
			injuryEntity.setEmployeeMiddleInit(urClosureWorkList.getInjuryEntity().getEmployeeMiddleInit());
			injuryEntity.setEmployeeLastName(urClosureWorkList.getInjuryEntity().getEmployeeLastName());
			injuryEntity.setClaimEmployerName(urClosureWorkList.getInjuryEntity().getClaimEmployerName());
			injuryEntity.setInsurerClaimNumber(urClosureWorkList.getInjuryEntity().getInsurerClaimNumber()); 
																												
			injuryEntity.setDateofInjury(urClosureWorkList.getInjuryEntity().getDateofInjury());

			injuryEntity = worklistFormEntryDao.createOrUpdateInjury(injuryEntity);
		} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			injuryEntity = new InjuryEntity();
			injuryEntity.setAction("New");
			injuryEntity.setStateFileNumber(urClosureWorkList.getInjuryEntity().getStateFileNumber());
			injuryEntity.setStateFileYear(urClosureWorkList.getInjuryEntity().getStateFileYear());
			injuryEntity.setEmployeeFirstName(urClosureWorkList.getInjuryEntity().getEmployeeFirstName());
			injuryEntity.setEmployeeMiddleInit(urClosureWorkList.getInjuryEntity().getEmployeeMiddleInit());
			injuryEntity.setEmployeeLastName(urClosureWorkList.getInjuryEntity().getEmployeeLastName());
			injuryEntity.setClaimEmployerName(urClosureWorkList.getInjuryEntity().getClaimEmployerName());
			injuryEntity.setInsurerClaimNumber(urClosureWorkList.getInjuryEntity().getInsurerClaimNumber()); 
																												
			injuryEntity.setDateofInjury(urClosureWorkList.getInjuryEntity().getDateofInjury());

			injuryEntity = worklistFormEntryDao.createOrUpdateInjury(injuryEntity);
		}

		
		// TNC_CLT_CLAIMANT
				ClaimantMasterEntity claimantMasterEntity = null;
				if (urClosureWorkList.getInjuryEntity().getClaimantId() != null) {
					claimantMasterEntity = claimantMasterDao.getClaimantMasterById(urClosureWorkList.getInjuryEntity().getClaimantId());
				}
				if ((claimantMasterEntity != null) && (claimantMasterEntity.getClaimantId() != null)) {
					claimantMasterEntity.setAction("Edit");
					claimantMasterEntity.setClaimantId(urClosureWorkList.getInjuryEntity().getClaimantId());
					claimantMasterEntity.setClaimantFirstName(urClosureWorkList.getClaimantMasterEntity().getClaimantFirstName());
					claimantMasterEntity.setClaimantLastName(urClosureWorkList.getClaimantMasterEntity().getClaimantLastName());
					claimantMasterEntity.setClaimantMiddleInitial(urClosureWorkList.getClaimantMasterEntity().getClaimantMiddleInitial());
					claimantMasterEntity.setClaimantSsn(urClosureWorkList.getInjuryEntity().getEmployeeSSN());
					claimantMasterEntity = claimantMasterDao.createOrUpdateClaimantMaster(claimantMasterEntity);
				} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					claimantMasterEntity = new ClaimantMasterEntity();
					claimantMasterEntity.setAction("New");
					claimantMasterEntity
							.setClaimantFirstName(urClosureWorkList.getClaimantMasterEntity().getClaimantFirstName());
					claimantMasterEntity
							.setClaimantLastName(urClosureWorkList.getClaimantMasterEntity().getClaimantLastName());
					claimantMasterEntity.setClaimantMiddleInitial(
							urClosureWorkList.getClaimantMasterEntity().getClaimantMiddleInitial());
					claimantMasterEntity.setClaimantSsn(urClosureWorkList.getClaimantMasterEntity().getClaimantSsn());
					claimantMasterEntity = claimantMasterDao.createOrUpdateClaimantMaster(claimantMasterEntity);
				}

			
				// TNC_EMT_EMPLOYER_ADDRESS
				if (urClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& urClosureWorkList.getInjuryEntity().getEmployerId() != null) {
					EmployerAddressEntity employerAddressEntity = employerMasterDao.getEmployerAddressByEmployeeId(urClosureWorkList.getInjuryEntity().getEmployerAddressId());
					employerAddressEntity.setAction("Edit");
					//employerAddressEntity.setEmployerId(urClosureWorkList.getEmployerAddressEntity().getEmployerId());
					//employerAddressEntity.setAddressId(urClosureWorkList.getInjuryEntity().getEmployerAddressId());
					employerAddressEntity.setAddress1(urClosureWorkList.getEmployerAddressEntity().getAddress1());
					employerAddressEntity.setAddress2(urClosureWorkList.getEmployerAddressEntity().getAddress2());
					employerAddressEntity.setCity(urClosureWorkList.getEmployerAddressEntity().getCity());
					employerAddressEntity.setZip1(urClosureWorkList.getEmployerAddressEntity().getZip1());
					employerAddressEntity.setZip2(urClosureWorkList.getEmployerAddressEntity().getZip2());
					employerAddressEntity.setStateCode(urClosureWorkList.getEmployerAddressEntity().getStateCode());

					employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
				} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
					employerAddressEntity.setAction("New");
					employerAddressEntity.setAddress1(urClosureWorkList.getEmployerAddressEntity().getAddress1());
					employerAddressEntity.setCity(urClosureWorkList.getEmployerAddressEntity().getCity());
					employerAddressEntity.setZip1(urClosureWorkList.getEmployerAddressEntity().getZip1());
					employerAddressEntity.setZip2(urClosureWorkList.getEmployerAddressEntity().getZip2());
					employerAddressEntity.setAction(urClosureWorkList.getAction());
					employerAddressEntity.setStateCode(urClosureWorkList.getEmployerAddressEntity().getStateCode());
					employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
				}
				EmployerMasterEntity employerMasterEntity = null;
				if (urClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& urClosureWorkList.getEmployerMasterEntity() != null) {
					// TNC_EMT_EMPLOYER
					employerMasterEntity = employerMasterDao.getEmployerMasterById(urClosureWorkList.getInjuryEntity().getEmployerId());
				}
				if ((employerMasterEntity != null) && (employerMasterEntity.getEmployerId() != null)) {
					employerMasterEntity.setAction("Edit");
					employerMasterEntity.setEmployerId(urClosureWorkList.getInjuryEntity().getEmployerId());
					employerMasterEntity.setFein(urClosureWorkList.getEmployerMasterEntity() != null
							? urClosureWorkList.getEmployerMasterEntity().getFein()
							: null);
					employerMasterEntity.setEmployerName(urClosureWorkList.getEmployerMasterEntity().getEmployerName());
					employerMasterDao.createOrUpdateEmployerMaster(employerMasterEntity);

				} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					employerMasterEntity.setAction("New");
					employerMasterEntity.setFein(urClosureWorkList.getEmployerMasterEntity() != null
							? urClosureWorkList.getEmployerMasterEntity().getFein()
							: null);
					employerMasterEntity.setEmployerName(urClosureWorkList.getInjuryEntity().getClaimEmployerName());
					employerMasterDao.createOrUpdateEmployerMaster(employerMasterEntity);
				}

				/*// TNC_EMT_STATE
				StateMasterEntity stateMasterEntity = null;
				if (urClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& urClosureWorkList.getStateMasterEntity().getStateCode() != null) {
					stateMasterEntity = employerMasterDao.getStateMaster(urClosureWorkList.getStateMasterEntity().getStateCode());
				}
				if ((stateMasterEntity != null) && (stateMasterEntity.getStateCode() != null)) {
					stateMasterEntity.setAction("Edit");
					stateMasterEntity.setStateCode(urClosureWorkList.getStateMasterEntity().getStateCode());
					stateMasterEntity.setStateName(urClosureWorkList.getStateMasterEntity().getStateName());
					employerMasterDao.createOrUpdateStateMaster(stateMasterEntity);

				} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					stateMasterEntity = new StateMasterEntity();
					stateMasterEntity.setAction("New");
					stateMasterEntity.setStateCode(urClosureWorkList.getStateMasterEntity().getStateCode());
					stateMasterEntity.setStateName(urClosureWorkList.getStateMasterEntity().getStateName());
					//employerMasterDao.createOrUpdateStateMaster(stateMasterEntity);
				}*/

				// TNC_COT_CARRIER_ADDRESS for Insurance Carrier need to change
				CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
				// String addressId = "505";
				carrierAddressEntity.setCarrierAddrId(urClosureWorkList.getInjuryEntity().getCarrierAddressId());
				carrierAddressEntity.setStreet1(urClosureWorkList.getCarrierAddressEntity().getStreet1());
				carrierAddressEntity.setStreet2(urClosureWorkList.getCarrierAddressEntity().getStreet2());
				carrierAddressEntity.setZip1(urClosureWorkList.getCarrierAddressEntity().getZip1());
				carrierAddressEntity.setZip2(urClosureWorkList.getCarrierAddressEntity().getZip2());
				carrierAddressEntity.setAddrType(urClosureWorkList.getCarrierAddressEntity().getAddrType());
				carrierAddressEntity.setStateCode(urClosureWorkList.getCarrierAddressEntity().getStateCode());
				carrierAddressEntity.setCityName(urClosureWorkList.getCarrierAddressEntity().getCityName());
				if (urClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& carrierAddressEntity.getCarrierAddrId() != null) {
					carrierAddressEntity.setAction("Edit");
					carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
				} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					carrierAddressEntity.setAction(urClosureWorkList.getAction());
					carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
				}

				// TNC_COT_TPA_ADDRESS
				TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
				tpaMasterAddressEntity.setAddressId(urClosureWorkList.getInjuryEntity().getTpaAddressId()); // addressId
				tpaMasterAddressEntity.setAddrType(urClosureWorkList.getTpaMasterAddressEntity().getAddrType());
				tpaMasterAddressEntity.setStreet1(urClosureWorkList.getTpaMasterAddressEntity().getStreet1());
				tpaMasterAddressEntity.setStreet2(urClosureWorkList.getTpaMasterAddressEntity().getStreet2());
				tpaMasterAddressEntity.setZip1(urClosureWorkList.getTpaMasterAddressEntity().getZip1());
				tpaMasterAddressEntity.setZip2(urClosureWorkList.getTpaMasterAddressEntity().getZip2());
				tpaMasterAddressEntity.setStateCode(urClosureWorkList.getTpaMasterAddressEntity().getStateCode());
				tpaMasterAddressEntity.setCityName(urClosureWorkList.getTpaMasterAddressEntity().getCityName());
				if (urClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& tpaMasterAddressEntity.getAddressId() != null) {
					tpaMasterAddressEntity.setAction(urClosureWorkList.getAction());
					tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
				} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					tpaMasterAddressEntity.setAction(urClosureWorkList.getAction());
					tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
				}
				
				
				CarrierMasterEntity carrierMasterEntity = urClosureWorkList.getCarrierMasterEntity();
		
				if (urClosureWorkList.getAction().equalsIgnoreCase("Edit") && urClosureWorkList.getInjuryEntity().getCarrierId() != null) {
					carrierMasterEntity.setAction(urClosureWorkList.getAction());
					carrierMasterEntity.setCarrierId(urClosureWorkList.getInjuryEntity().getCarrierId());
					urCommonEntitiesDao.urClosureCarrierEntitySaveOrUpdate(carrierMasterEntity);
				} else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					carrierMasterEntity.setAction(urClosureWorkList.getAction());
					urCommonEntitiesDao.urClosureCarrierEntitySaveOrUpdate(carrierMasterEntity);					
				}

				UrClosureAdjusterEntity urClosureAdjusterEntity = urClosureWorkList.getUrClosureAdjusterEntity();
				if (urClosureWorkList.getAction().equalsIgnoreCase("Edit")
				&& urClosureWorkList.getUrClosureAdjusterEntity().getUrTransId() != null) {
					urClosureAdjusterEntity.setAction(urClosureWorkList.getAction());
					urClosureAdjusterEntity.setUrTransId(Double.parseDouble(urClosureWorkList.getUrClosureHEntity().getUrClosureId().toString()));
					
					urCommonEntitiesDao.urClosureAdjusterEntitySaveOrUpdate(urClosureAdjusterEntity);
				}else if (urClosureWorkList.getAction().equalsIgnoreCase("New")) {
					urClosureAdjusterEntity.setAction(urClosureWorkList.getAction());
					urCommonEntitiesDao.urClosureAdjusterEntitySaveOrUpdate(urClosureAdjusterEntity);
				}
				
				
				urClosureWorkList.setSuccess(true);
					
				
				
		return urClosureWorkList;
		
	
	}

	@Override
	public URClosureWorkList saveOrUpdateUrUtilizationReview(URClosureWorkList urClosureWorkList)
			throws ApplicationException {

		// tnc_cut_ur_closure_h
		
		URClosureHEntity urClosureHEntityReq = urClosureWorkList.getUrClosureHEntity();
		if (urClosureHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureHentitySaveOrUpdate(urClosureWorkList.getUrClosureHEntity());

		} else if (urClosureHEntityReq != null	&& urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureHentitySaveOrUpdate(urClosureWorkList.getUrClosureHEntity());
		}
		
		
		//tnc_cut_ur_prvr_rgst_h

		URPrvrRegistrationHEntity urPrvrRegistrationHEntityReq = urClosureWorkList.getUrPrvrRegistrationHEntity();

		if (urPrvrRegistrationHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urPrvrRegistrationHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosurePrvrRegistrationHSaveOrUpdate(urClosureWorkList.getUrPrvrRegistrationHEntity());

		} else if (urPrvrRegistrationHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urPrvrRegistrationHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosurePrvrRegistrationHSaveOrUpdate(urClosureWorkList.getUrPrvrRegistrationHEntity());
		}
		
		//TNC_CUT_CM_MED_CARE_PROV
		CMMediCarePrvrEntity urMediCarePrvrEntityReq = urClosureWorkList.getCmMediCarePrvrEntity();

		if (urMediCarePrvrEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urMediCarePrvrEntityReq.setAction(urClosureWorkList.getAction());
			urMediCarePrvrEntityReq.setMedCareId(urClosureWorkList.getUrClosureHEntity().getMedCareId());
			urCommonEntitiesDao.urClosureMediCareProvSaveOrUpdate(urMediCarePrvrEntityReq);

		} else if (urMediCarePrvrEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urMediCarePrvrEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureMediCareProvSaveOrUpdate(urMediCarePrvrEntityReq);
		}
		
		//TNC_CUT_AUTH_TREAT_PHYSN
		URAuthTreatingPhysicianEntity urAuthTreatingPhysicianEntity = urClosureWorkList.getUrAuthTreatingPhysicianEntity();

		if (urAuthTreatingPhysicianEntity != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urAuthTreatingPhysicianEntity.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureAuthrTreatPhysEntySaveOrUpdate(urAuthTreatingPhysicianEntity);

		} else if (urAuthTreatingPhysicianEntity != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urAuthTreatingPhysicianEntity.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureAuthrTreatPhysEntySaveOrUpdate(urAuthTreatingPhysicianEntity);
		}

		// TNC_CUT_UR_TREATING_FACILITY
		CMTreatingFacilityEntity cmTreatingFacilityEntity = urClosureWorkList.getCmTreatingFacilityEntity();

		if (cmTreatingFacilityEntity != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			cmTreatingFacilityEntity.setAction(urClosureWorkList.getAction());
		//	cmTreatingFacilityEntity.setFacilityId(urClosureWorkList.getUrClosureHEntity().getFacId());
			urCommonEntitiesDao.urClosureTreatingFacilitySaveOrUpdate(cmTreatingFacilityEntity);

		} else if (cmTreatingFacilityEntity != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			cmTreatingFacilityEntity.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureTreatingFacilitySaveOrUpdate(cmTreatingFacilityEntity);
		}
		
		//TNC_CUT_PORTAL_FORM_LOG
		PortalFormLogEntity urPortalformaEntityReq = urClosureWorkList.getPortalFormLogEntity();

		if (urPortalformaEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urPortalformaEntityReq.setAction(urClosureWorkList.getAction());
			urPortalformaEntityReq.setFormTranNum(urClosureWorkList.getUrClosureHEntity().getUrClosureId());
			urCommonEntitiesDao.urClosurePortalFormEntySaveOrUpdate(urPortalformaEntityReq);

		} else if (urPortalformaEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urPortalformaEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosurePortalFormEntySaveOrUpdate(urPortalformaEntityReq);
		}
		
		urClosureWorkList.setSuccess(true);
		
		return urClosureWorkList;
	}

	
	@Override
	public URClosureWorkList saveOrUpdatePreAdmissionReview(URClosureWorkList urClosureWorkList)
			throws ApplicationException {

		// tnc_cut_ur_closure_h

		URClosureHEntity urClosureHEntityReq = urClosureWorkList.getUrClosureHEntity();
		if (urClosureHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureHentitySaveOrUpdate(urClosureWorkList.getUrClosureHEntity());

		} else if (urClosureHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureHentitySaveOrUpdate(urClosureWorkList.getUrClosureHEntity());
		}

		URClosurePreAdmissionDEntity urClosurePreAdmissionDEntityReq = urClosureWorkList.getUrClosurePreAdmissionDEntity();
		if (urClosurePreAdmissionDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosurePreAdmissionDEntityReq.setUrClosureTd(urClosureWorkList.getUrClosureHEntity().getUrClosureId());
			urClosurePreAdmissionDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosurePreAdmnDEntySaveOrUpdate(urClosurePreAdmissionDEntityReq);
		} else if (urClosurePreAdmissionDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosurePreAdmissionDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosurePreAdmnDEntySaveOrUpdate(urClosurePreAdmissionDEntityReq);

		}

		urClosureWorkList.setSuccess(true);

		return urClosureWorkList;

	}
	
	
	@Override
	public URClosureWorkList saveOrUpdateConcurentDEntityReview(URClosureWorkList urClosureWorkList)	throws ApplicationException {

		URClosureConcurrentDEntity urClosureConcurrentDEntityReq = urClosureWorkList.getUrClosureConcurrentDEntity();
		if (urClosureConcurrentDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureConcurrentDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureconcurrentDEntySaveOrUpdate(urClosureConcurrentDEntityReq);
		} else if (urClosureConcurrentDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureConcurrentDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureconcurrentDEntySaveOrUpdate(urClosureConcurrentDEntityReq);

		}
		
		URClosureConcurrentHEntity urClosureConcurrentHEntityReq = urClosureWorkList.getUrClosureConcurrentHEntity();
		if (urClosureConcurrentHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureConcurrentHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureconcurrentHEntySaveOrUpdate(urClosureConcurrentHEntityReq);
		} else if (urClosureConcurrentHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureConcurrentHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureconcurrentHEntySaveOrUpdate(urClosureConcurrentHEntityReq);
		}
		
		urClosureWorkList.setSuccess(true);
		

		return urClosureWorkList;
		}
	@Override
	public URClosureWorkList saveOrUpdateRetrospectiveDEntityReview(URClosureWorkList urClosureWorkList)throws ApplicationException {
          //TNC_CUT_UR_CLOS_RETRO_D
		UrClosureRetroDEntity urClosureRetroDEntityReq = urClosureWorkList.getUrclosureRetroDEntity();
		if (urClosureRetroDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureRetroDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureRetroDEntitySaveOrUpdate(urClosureRetroDEntityReq);
		} else if (urClosureRetroDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureRetroDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureRetroDEntitySaveOrUpdate(urClosureRetroDEntityReq);

		}

		
        //TNC_CUT_UR_CLOS_RETRO_H
		URClosureRetroHEntity urClosureRetroHEntityReq = urClosureWorkList.getUrClosureRetroHEntity();
		if (urClosureRetroHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureRetroHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureRetroHEntitySaveOrUpdate(urClosureRetroHEntityReq);
		} else if (urClosureRetroHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureRetroHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureRetroHEntitySaveOrUpdate(urClosureRetroHEntityReq);

		}
		
		urClosureWorkList.setSuccess(true);
		
		return urClosureWorkList;

	}

	@Override
	public URClosureWorkList saveOrUpdatePhysicianDEntityReview(URClosureWorkList urClosureWorkList)throws ApplicationException {
          //TNC_CUT_UR_CLOS_PHY_THER_D
		UrClosurePhysicianTherDEntity urClosurePhysicianTherDEntityReq = urClosureWorkList.getUrClosurePhysicianTherDEntity();
		if (urClosurePhysicianTherDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosurePhysicianTherDEntityReq.setAction(urClosureWorkList.getAction());
			urClosurePhysicianTherDEntityReq.setUrClosureId(urClosureWorkList.getUrClosureHEntity().getUrClosureId());
			urCommonEntitiesDao.urClosurePhysicianTherDEntitySaveOrUpdate(urClosurePhysicianTherDEntityReq);
		} else if (urClosurePhysicianTherDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosurePhysicianTherDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosurePhysicianTherDEntitySaveOrUpdate(urClosurePhysicianTherDEntityReq);
		}
		
		
        //TNC_CUT_UR_CLOS_PHY_THER_H
		UrClosurePhysicianTherHEntity urClosurePhysicianTherHEntityReq = urClosureWorkList.getUrClosurePhysicianTherHEntity();
		if (urClosurePhysicianTherHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosurePhysicianTherHEntityReq.setAction(urClosureWorkList.getAction());
			urClosurePhysicianTherHEntityReq.setUrClosureId(urClosureWorkList.getUrClosureHEntity().getUrClosureId());
			urCommonEntitiesDao.urClosurePhysicianTherHEntitySaveOrUpdate(urClosurePhysicianTherHEntityReq);
		} else if (urClosurePhysicianTherHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosurePhysicianTherHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosurePhysicianTherHEntitySaveOrUpdate(urClosurePhysicianTherHEntityReq);

		}
		
		urClosureWorkList.setSuccess(true);
		
		return urClosureWorkList;

	}

	
	@Override
	public URClosureWorkList saveOrUpdateChiroDEntityReview(URClosureWorkList urClosureWorkList)throws ApplicationException {
          //TNC_CUT_UR_CLOS_CHIRO_D
		URClosureChiroDEntity urClosureChiroDEntityReq = urClosureWorkList.getUrClosureChiroDEntity();
		if (urClosureChiroDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureChiroDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureChiroDEntitySaveOrUpdate(urClosureChiroDEntityReq);
		} else if (urClosureChiroDEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureChiroDEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureChiroDEntitySaveOrUpdate(urClosureChiroDEntityReq);

		}

        //TNC_CUT_UR_CLOS_CHIRO_H
		URClosureChiroHEntity urClosureChiroHEntityReq = urClosureWorkList.getUrClosureChiroHEntity();
		if (urClosureChiroHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureChiroHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureChiroHEntitySaveOrUpdate(urClosureChiroHEntityReq);
		} else if (urClosureChiroHEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureChiroHEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureChiroHEntitySaveOrUpdate(urClosureChiroHEntityReq);

		}
		
		urClosureWorkList.setSuccess(true);

		return urClosureWorkList;

	}

	
	@Override
	public URClosureWorkList saveOrUpdateTreatmentEntityReview(URClosureWorkList urClosureWorkList)throws ApplicationException {
          //TNC_CUT_UR_CLOS_TREATMENT
		URClosureTreatmentEntity urClosureTreatmentEntityReq = urClosureWorkList.getUrClosureTreatmentEntity();
		if (urClosureTreatmentEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("New")) {
			urClosureTreatmentEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureTreatmentEntitySaveOrUpdate(urClosureTreatmentEntityReq);
		} else if (urClosureTreatmentEntityReq != null && urClosureWorkList.getAction().equalsIgnoreCase("EDIT")) {
			urClosureTreatmentEntityReq.setAction(urClosureWorkList.getAction());
			urCommonEntitiesDao.urClosureTreatmentEntitySaveOrUpdate(urClosureTreatmentEntityReq);

		}

       
		return urClosureWorkList;

	}

	
	
	
}

