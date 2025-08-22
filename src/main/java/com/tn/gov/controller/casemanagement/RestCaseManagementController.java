package com.tn.gov.controller.casemanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.model.casemanagement.CMRegistration;
import com.tn.gov.entity.cm.CMThresholdEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.model.casemanagement.Notifications;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.StateMaster;
import com.tn.gov.model.casemanagement.CMCodesInquiry;
import com.tn.gov.model.casemanagement.CMNotificationClaimHandler;
import com.tn.gov.model.casemanagement.CMNotificationInsurerClaim;
import com.tn.gov.model.casemanagement.CMNotificationSearchForm;
import com.tn.gov.model.casemanagement.CMNotificationWorkList;
import com.tn.gov.model.casemanagement.CMRegStatus;
import com.tn.gov.model.casemanagement.CMStatusOverride;
import com.tn.gov.service.casemanagement.CaseManagementService;
import com.tn.gov.util.MessagesUtil;

@RestController
@RequestMapping(value = "/casemanagement", produces = MediaType.APPLICATION_JSON_VALUE)
public class RestCaseManagementController {

	
	private static final Logger log = LogManager.getLogger(RestCaseManagementController.class);
	
	@Autowired
	private MessagesUtil messageUtil;
	
	@Autowired
	private CaseManagementService caseManagementService;
	
	@RequestMapping(value = { "/stateMasterList" }, method = RequestMethod.GET)
	public List<StateMaster> getStateMasterList() {
		List<StateMaster> stateMasterList = null;
		try {
			stateMasterList = caseManagementService.getStateList();
		} catch (ApplicationException ex) {
			log.error("RestEmployerMasterController::getStateMasterList => Unable to fetch stateMaster List : " + ex);
		}
		return stateMasterList;
	}

	@RequestMapping(value = { "/getNotificationsEntity" }, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public List<Notifications> getNotificationsEntity(@RequestBody Notifications request) {
		List<Notifications> result = null;
		log.info("============================== RestCasemanagementController - getNotificationsEntity ");
		log.info("getPayeid -> " + request.toString());
		try {
			if (request == null) {
				throw new ApplicationException(messageUtil.message("paymentTypeMasterEntry.null"));
			}
			result = caseManagementService.getNotificationsEntity(request);
		} catch (ApplicationException ex) {
			log.error("RestCasemanagementController::getNotificationsEntity => Unable to fetch seListgetttList : " + ex);
		}
		return result;
	}

	@RequestMapping(value= {"/dba/{fein}"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public List<EmployerMasterEntity> getDBA(@PathVariable("fein") String fein) {
		List<EmployerMasterEntity> employerMasterEntityList=new ArrayList<EmployerMasterEntity>();
		try {
			
			log.info("RestCaseManagementController getDBA data ");
			employerMasterEntityList  = caseManagementService.getEmployerMasterEntity(fein);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return employerMasterEntityList;
	}
	
	
	
	@RequestMapping(value= {"/cmprovidernameandids/{cmnotificationid}"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public List<CMPrvrRegistrationEntity> geCMProviderNameAndId(@PathVariable("cmnotificationid") String cmNotificationId) {
		List<CMPrvrRegistrationEntity> cmProviderList=new ArrayList<CMPrvrRegistrationEntity>();
		try {
			
			log.info("RestCaseManagementController getDBA data ");
			cmProviderList  = caseManagementService.getCMProviderNameANdIds(Long.parseLong(cmNotificationId));
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return cmProviderList;
	}
	
	@RequestMapping(value= {"/insurerCarrierDetails/{insurerClaimId}"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public List<CMNotificationInsurerClaim> getInsurerCarrierDetails(@PathVariable("insurerClaimId") String insurerClaimId) {
		List<CMNotificationInsurerClaim> cmProviderList=new ArrayList<CMNotificationInsurerClaim>();
		try {
			
			log.info("RestCaseManagementController getDBA data ");
			cmProviderList  = caseManagementService.getInsurerCarrierDetails(insurerClaimId);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return cmProviderList;
	}
	
	@RequestMapping(value= {"/claimHandlerDetails/{insurerClaimId}"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public List<CMNotificationClaimHandler> getClaimHandlerDetails(@PathVariable("insurerClaimId") String insurerClaimId) {
		List<CMNotificationClaimHandler> cmProviderList=new ArrayList<CMNotificationClaimHandler>();
		try {
			
			log.info("RestCaseManagementController getClaimHandlerDetails data ");
			cmProviderList  = caseManagementService.getClaimHandlerDetails(insurerClaimId);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::getClaimHandlerDetails => Unable to inactivate CMNotificationClaimHandler: " + ex);
			
		}		
		
		return cmProviderList;
	}
	@RequestMapping(value= {"/cmInstitutedReasonsDropdown"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public List<CMThresholdEntity> getCMInstitutedReasonsDropdown() {
		List<CMThresholdEntity> cmThresholdEntityList=new ArrayList<CMThresholdEntity>();
		try {
			
			log.info("getCMInstitutedReasonsDropdown getDBA data ");
			cmThresholdEntityList  = caseManagementService.getCMInstitutedReasonsDropdown(null);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::getCMInstitutedReasonsDropdown => Unable to inactivate CMThresholdEntity: " + ex);
			
		}		
		
		return cmThresholdEntityList;
	}
	
	@RequestMapping(value= {"/cmInstitutedReasonsId/{cmNoteId}"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public CMThresholdEntity getCMInstitutedReasonsByNoteId(@PathVariable("cmNoteId") String cmNoteId) {
		CMThresholdEntity cmThresholdEntityList =  null;
		try {
			
			log.info("getCMInstitutedReasonsDropdown getDBA data ");
			cmThresholdEntityList  = caseManagementService.getCMInstitutedReasonsByNoteId(cmNoteId);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::getCMInstitutedReasonsDropdown => Unable to inactivate CMThresholdEntity: " + ex);
			
		}		
		
		return cmThresholdEntityList;
	}

	
	@RequestMapping(value= {"/carrier/{carrierFein}"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public List<CarrierMasterEntity> getcarrierNames(@PathVariable("carrierFein") String carrierFein) {
		List<CarrierMasterEntity> carrierMasterEntityList=new ArrayList<CarrierMasterEntity>();
		try {
			
			log.info("RestCaseManagementController getcarrierNames data ");
			carrierMasterEntityList  = caseManagementService.getCarrierMasterEntityByCarrierFein(carrierFein);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return carrierMasterEntityList;
	}
	
	@RequestMapping(value= {"/cmName/{cmName}"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.GET)
	public List<CMIndividualRegisterEntity> getCaseManagerNames(@PathVariable("cmName") String cmName) {
		List<CMIndividualRegisterEntity> cmindividualEntityList=new ArrayList<CMIndividualRegisterEntity>();
		try {
			
			log.info("RestCaseManagementController getDBA data ");
			cmindividualEntityList  = caseManagementService.getCMIndividualEntityByCarrierFein(cmName);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return cmindividualEntityList;
	}
	
	
	@RequestMapping(value= {"/CMNotificationWorkList"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public List<CMNotificationWorkList> getCMNotificationWorkListSearch(@RequestBody CMNotificationSearchForm cmNotificationSearchForm) {
		List<CMNotificationWorkList> cmNotificationWorkList=new ArrayList<CMNotificationWorkList>();
		try {
			
			log.info("RestCaseManagementController getDBA data ");
			cmNotificationWorkList  = caseManagementService.getCMNotificationWorkListSearch(cmNotificationSearchForm);
			
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return cmNotificationWorkList;
	}

	
	@RequestMapping(value = { "/getCMRegistrationSearchEntity" }, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public List<CMRegistration> getCMRegistrationSearchEntity(@RequestBody CMRegistration request) {
		List<CMRegistration> result = null;
		log.info("============================== RestCasemanagementController - getCMRegistrationSearchEntity ");
		log.info("getPayeid -> " + request.toString());
		try {
			if (request == null) {
				throw new ApplicationException(messageUtil.message("paymentTypeMasterEntry.null"));
			}
			result = caseManagementService.getCMRegistrationSearchEntity(request);
		} catch (ApplicationException ex) {
			log.error("RestCasemanagementController::getCMRegistrationSearchEntity => Unable to fetch seListgetttList : " + ex);
		}
		return result;
	}

	@RequestMapping(value= {"/getCMRegistrationDetails/{id}"}, method = RequestMethod.GET)
	public List<CMRegistration> getCMRegistrationDetails(@PathVariable("id") String request) {
		List<CMRegistration> result = new ArrayList<CMRegistration>();
		try {
			log.info("RestCaseManagementController getDBA data ");
			result  = caseManagementService.getCMRegistrationDetails(request);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::getCMRegistrationDetails => Unable to inactivate ClaimantMaster: " + ex);
		}		
		return result;
	}

	@RequestMapping(value = { "/getCMRegistrationSave" }, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public List<CMRegistration> getCMRegistrationSave(@RequestBody CMRegistration request) {
		List<CMRegistration> result = null;
		log.info("============================== RestCasemanagementController - getCMRegistrationSave ");
		log.info("getPayeid -> " + request.toString());
		try {
			if (request == null) {
				throw new ApplicationException(messageUtil.message("paymentTypeMasterEntry.null"));
			}
			result = caseManagementService.getCMRegistrationSave(request);
		} catch (ApplicationException ex) {
			log.error("RestCasemanagementController::getCMRegistrationSave => Unable to fetch seListgetttList : " + ex);
		}
		return result;
	}
	

	@RequestMapping(value= {"/fetchCMPRegDetails"}, method = RequestMethod.GET)
	public CMStatusOverride fetchCMPRegDetails() {
		CMStatusOverride result = new CMStatusOverride();
		try {
			log.info("RestCaseManagementController fetchCMPRegDetails data ");
			result  = caseManagementService.fetchCMPRegDetails();
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchCMPRegDetails => Unable to fetch CMStatusOverride: ", ex);
		}		
		return result;
	}
	
	@RequestMapping(value= {"/updCMPRegStatus"}, method = RequestMethod.POST)
	public CMStatusOverride updateCMPRegStatus(@RequestBody CMRegStatus regStatus) {
		try {
			log.info("RestCaseManagementController updateCMPRegStatus data ");
			caseManagementService.updateCMPRegStatus(regStatus);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::updateCMPRegStatus => Unable to save CMRegStatus: ", ex);
		}		
		return fetchCMPRegDetails();
	}
	
	@RequestMapping(value= {"/fetchCMARegDetails"}, method = RequestMethod.GET)
	public CMStatusOverride fetchCMARegDetails() {
		CMStatusOverride result = new CMStatusOverride();
		try {
			log.info("RestCaseManagementController fetchCMPRegDetails data ");
			result  = caseManagementService.fetchCMARegDetails();
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchCMAPRegDetails => Unable to fetch CMStatusOverride: ", ex);
		}		
		return result;
	}
	
	@RequestMapping(value= {"/updCMARegStatus"}, method = RequestMethod.POST)
	public CMStatusOverride updateCMARegStatus(@RequestBody CMRegStatus regStatus) {
		try {
			log.info("RestCaseManagementController updateCMPRegStatus data ");
			caseManagementService.updateCMARegStatus(regStatus);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::updateCMAPRegStatus => Unable to save CMRegStatus: ", ex);
		}		
		return fetchCMARegDetails();
	}

	@RequestMapping(value= {"/fetchURPRegDetails"}, method = RequestMethod.GET)
	public CMStatusOverride fetchURPRegDetails() {
		CMStatusOverride result = new CMStatusOverride();
		try {
			log.info("RestCaseManagementController fetchURPRegDetails data ");
			result  = caseManagementService.fetchURPRegDetails();
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchURPRegDetails => Unable to fetch CMStatusOverride: ", ex);
		}		
		return result;
	}
	
	@RequestMapping(value= {"/updURPRegStatus"}, method = RequestMethod.POST)
	public CMStatusOverride updateURPRegStatus(@RequestBody CMRegStatus regStatus) {
		try {
			log.info("RestCaseManagementController updateURPRegStatus data ");
			caseManagementService.updateURPRegStatus(regStatus);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::updateURPRegStatus => Unable to save CMRegStatus: ", ex);
		}		
		return fetchURPRegDetails();
	}

	@RequestMapping(value= {"/fetchCodesInquiry"}, method = RequestMethod.POST)
	public List<CMCodesInquiry> fetchCodesInquiry(@RequestBody CMCodesInquiry codesInq) {
		List<CMCodesInquiry> result = new ArrayList<CMCodesInquiry>();
		try {
			log.info("RestCaseManagementController fetchCodesInquiry data ");
			result  = caseManagementService.fetchCodesInquiry(codesInq);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchCodesInquiry => Unable to fetch List<CMCodesInquiry>: ", ex);
		}		
		return result;
	}

	@RequestMapping(value= {"/fetchPrvrReg"}, method = RequestMethod.POST)
	public List<CMPrvrRegistrationEntity> fetchPrvrReg(@RequestBody CMPrvrRegistrationEntity request) {
		List<CMPrvrRegistrationEntity> result = new ArrayList<CMPrvrRegistrationEntity>();
		try {
			log.info("RestCaseManagementController fetchPrvrReg data ");
			result  = caseManagementService.fetchPrvrReg(request);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchPrvrReg => Unable to fetch List<CMPrvrRegistrationEntity>: ", ex);
		}		
		return result;
	}

	@RequestMapping(value= {"/savePrvrReg"}, method = RequestMethod.POST)
	public CMPrvrRegistrationEntity savePrvrReg(@RequestBody CMPrvrRegistrationEntity request) {
		try {
			log.info("RestCaseManagementController savePrvrReg data ");
			return caseManagementService.savePrvrReg(request);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::savePrvrReg => Unable to save CMPrvrRegistrationEntity: ", ex);
			return null;
		}		
	}



	@RequestMapping(value= {"/CMNotificationWorkList/new"}, method = RequestMethod.GET)
	public CMNotificationWorkList getNewClaimsHistoryInquiryMain() throws JsonProcessingException  {
		CMNotificationWorkList cmNotificationWorkList=null;
		try {
			 cmNotificationWorkList= caseManagementService.getCMNotificationWorkLists();
			
		} 
		catch (ApplicationException ex) {  //throws JsonProcessingException, ApplicationException
			log.error("RestCaseManagementController::getNewClaimsHistoryInquiryMain => Unable to inactivate CMNotificationWorkList: " + ex);
			ex.printStackTrace();
		}
		return cmNotificationWorkList;
	}
	
	@RequestMapping(value= {"/saveOrUpdateCMNotification"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMNotificationWorkList saveOrUpdateCMNotification(@RequestBody CMNotificationWorkList cmNotificationWorkform) {
		CMNotificationWorkList  CMNotificationWorkObj=null;
		try {
			
			log.info("RestCMController getCMNotificationWorkListSearch data ");
			CMNotificationWorkObj  = caseManagementService.saveOrUpdateClaimantInformation(cmNotificationWorkform);
			
		} catch (ApplicationException ex) {
			log.error("RestCMController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return CMNotificationWorkObj;
	}
	
	@RequestMapping(value= {"/saveOrUpdateCMProviderInformation"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMNotificationWorkList saveOrUpdateCMProviderInformation(@RequestBody CMNotificationWorkList cmNotificationWorkform) {
		CMNotificationWorkList  CMNotificationWorkObj=null;
		try {
			
			log.info("RestCMController saveOrUpdateCMProviderInformation data ");
			CMNotificationWorkObj  = caseManagementService.saveOrUpdateCMProviderInformation(cmNotificationWorkform);
			
		} catch (ApplicationException ex) {
			log.error("RestCMController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return CMNotificationWorkObj;
	}
	
	@RequestMapping(value= {"/saveOrUpdateCMInstituedReasonsn"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMNotificationWorkList saveOrUpdateCMInstituedReasons(@RequestBody CMNotificationWorkList cmNotificationWorkform) {
		CMNotificationWorkList  CMNotificationWorkObj=null;
		try {
			
			log.info("RestCMController saveOrUpdateCMInstituedReasons data ");
			CMNotificationWorkObj  = caseManagementService.saveOrUpdateCMInstituedReasons(cmNotificationWorkform);
			
		} catch (ApplicationException ex) {
			log.error("RestCMController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return CMNotificationWorkObj;
	}
	


	@RequestMapping(value= {"/fetchTreatFaci"}, method = RequestMethod.POST)
	public List<CMTreatingFacilityEntity> fetchTreatingFacility(@RequestBody CMTreatingFacilityEntity request) {
		List<CMTreatingFacilityEntity> result = new ArrayList<CMTreatingFacilityEntity>();
		try {
			log.info("RestCaseManagementController fetchTreatingFacility data ");
			result  = caseManagementService.fetchTreatingFacility(request);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchTreatingFacility => Unable to fetch List<CMTreatingFacilityEntity>: ", ex);
		}		
		return result;
	}

	@RequestMapping(value= {"/saveTreatFaci"}, method = RequestMethod.POST)
	public CMTreatingFacilityEntity saveTreatingFacilit(@RequestBody CMTreatingFacilityEntity request) {
		try {
			log.info("RestCaseManagementController saveTreatingFacilit data ");
			return caseManagementService.saveTreatingFacilit(request);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::saveTreatingFacilit => Unable to save CMTreatingFacilityEntity: ", ex);
			return null;
		}		
	}
	
	@RequestMapping(value= {"/fetchMediCarePrvr"}, method = RequestMethod.POST)
	public List<CMMediCarePrvrEntity> fetchMediCarePrvr(@RequestBody CMMediCarePrvrEntity request) {
		List<CMMediCarePrvrEntity> result = new ArrayList<CMMediCarePrvrEntity>();
		try {
			log.info("RestCaseManagementController fetchMediCarePrvr data ");
			result  = caseManagementService.fetchMediCarePrvr(request);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchMediCarePrvr => Unable to fetch List<CMMediCarePrvrEntity>: ", ex);
		}		
		return result;
	}

	@RequestMapping(value= {"/saveMediCarePrvr"}, method = RequestMethod.POST)
	public CMMediCarePrvrEntity saveMediCarePrvr(@RequestBody CMMediCarePrvrEntity request) {
		try {
			log.info("RestCaseManagementController saveMediCarePrvr data ");
			return caseManagementService.saveMediCarePrvr(request);
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::saveMediCarePrvr => Unable to save CMMediCarePrvrEntity: ", ex);
			return null;
		}		
	}
	
	@RequestMapping(value= {"/fetchSplCode"}, method = RequestMethod.GET)
	public  Map<String, String> fetchSplCodeList() {
		try {
			log.info("RestCaseManagementController fetchSplCode data ");
			return caseManagementService.fetchSplCodeList();
		} catch (ApplicationException ex) {
			log.error("RestCaseManagementController::fetchSplCode => Unable to fetch Spl Code: ", ex);
			return null;
		}		
	}
}
