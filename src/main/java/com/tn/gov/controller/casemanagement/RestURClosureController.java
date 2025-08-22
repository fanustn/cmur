package com.tn.gov.controller.casemanagement;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMNotificationWorkList;
import com.tn.gov.model.casemanagement.URClosureDetails;
import com.tn.gov.model.casemanagement.URClosureMain;
import com.tn.gov.model.casemanagement.URClosureWorkList;
import com.tn.gov.service.casemanagement.URClosureService;
import com.tn.gov.util.MessagesUtil;

@RestController
@RequestMapping(value="/urClosure", produces = MediaType.APPLICATION_JSON_VALUE)
public class RestURClosureController {

	private static final Logger log = LogManager.getLogger(RestURClosureController.class);

	@Autowired
	private MessagesUtil messageUtil;
	
	@Autowired
	private URClosureService urClosureService;
	
	
	@RequestMapping(value = { "/search" }, method = RequestMethod.POST)
	public ResponseEntity<List<URClosureWorkList>> getSearchList(@RequestBody URClosureMain urClosureMain) {
		List<URClosureWorkList> urClosureWorkList = null;
		HttpStatus httpStatus = null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
			urClosureWorkList = urClosureService.getSearchList(urClosureMain);
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getClaimsHistoryInquiryList => Unable to fetch URClosureMainList list  : " + urClosureMain);
			urClosureWorkList = new ArrayList<URClosureWorkList>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<List<URClosureWorkList>>(urClosureWorkList,httpStatus);
	}
	

	@RequestMapping(value = { "/getCaseClosureDetials" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureDetails> getCaseManagementClosureDetails(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureDetails urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getCaseManagementClosureDetails(urClosureMain);
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getClaimsHistoryInquiryList => Unable to fetch URClosureMainList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		
		return new ResponseEntity<URClosureDetails>(urClosureDetials,httpStatus);
		
	}
	
	@RequestMapping(value = { "/getURClosureUtilizationReview" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureWorkList> getURClosureUtilizationReview(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureWorkList urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getURClosureUtilizationReview(urClosureMain);
				  
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getClaimsHistoryInquiryList => Unable to fetch URClosureMainList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<URClosureWorkList>(urClosureDetials,httpStatus);
		
	}
	
	@RequestMapping(value = { "/getURClosurePreAdmissionReview" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureWorkList> getURClosurePreAdmissionReview(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureWorkList urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getURClosurePreAdmissionReview(urClosureMain);
				  
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getClaimsHistoryInquiryList => Unable to fetch URClosureMainList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<URClosureWorkList>(urClosureDetials,httpStatus);
		
	}
	
	@RequestMapping(value = { "/getURClosureChiropracticReview" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureWorkList> getURClosureChiropracticReview(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureWorkList urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getURClosureChiropracticReview(urClosureMain);
				  
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestClaimsHistoryInquiryController::getClaimsHistoryInquiryList => Unable to fetch URClosureMainList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<URClosureWorkList>(urClosureDetials,httpStatus);
		
	}
	
	@RequestMapping(value = { "/getURClosureRetrospectiveReview" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureWorkList> getURClosureRetrospectiveReview(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureWorkList urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getURClosureRetrospectiveReview(urClosureMain);
				  
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getClaimsHistoryInquiryList => Unable to fetch URClosureMainList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<URClosureWorkList>(urClosureDetials,httpStatus);
		
	}
	
	@RequestMapping(value = { "/getURClosurePhysicalTheraphyReview" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureWorkList> getURClosurePhysicalTheraphyReview(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureWorkList urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getURClosurePhysicalTheraphyReview(urClosureMain);
				  
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getClaimsHistoryInquiryList => Unable to fetch URClosureMainList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<URClosureWorkList>(urClosureDetials,httpStatus);
		
	}
	
	
	@RequestMapping(value = { "/getURClosureTreatments" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureWorkList> getURClosureTreatments(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureWorkList urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getURClosureTreatments(urClosureMain);
				  
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getURClosureTreatments => Unable to fetch URClosureWorkList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<URClosureWorkList>(urClosureDetials,httpStatus);

	}
	
	@RequestMapping(value = { "/getURClosureConcurrentReview" }, method = RequestMethod.POST)
	public ResponseEntity<URClosureWorkList> getURClosureConcurrentReview(@RequestBody URClosureMain urClosureMain) {
		HttpStatus httpStatus = null;
		URClosureWorkList urClosureDetials=null;
		try {
			if (urClosureMain == null) {
				throw new ApplicationException(messageUtil.message("URClosureMain.null"));
			}
		  urClosureDetials = urClosureService.getURClosureConcurrentReview(urClosureMain);
				  
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::getURClosureTreatments => Unable to fetch URClosureWorkList list  : " + urClosureMain);
			//URClosureMainList = new ArrayList<URClosureMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<URClosureWorkList>(urClosureDetials,httpStatus);
		

	}		
	
	
	@RequestMapping(value= {"/saveOrUpdateUrUtilizationReview"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdateUrUtilizationReview(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList  urClosureWorkListResponce=null;
		try {
			
			log.info("RestURClosureController saveOrUpdateUrUtilizationReview data ");
			urClosureWorkListResponce  = urClosureService.saveOrUpdateUrUtilizationReview(urClosureWorkList);
			
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::saveOrUpdateUrUtilizationReview => Unable to save or update UrUtilizationReview: " + ex);
			
		}		
		
		return urClosureWorkListResponce;
	}
	
	@RequestMapping(value= {"/saveOrUpdatePreAdmissionReview"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdatePreAdmissionReview(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList  urClosureWorkListResponce=null;
		try {
			
			log.info("RestURClosureController saveOrUpdatePreAdmissionReview data ");
			urClosureWorkListResponce  = urClosureService.saveOrUpdatePreAdmissionReview(urClosureWorkList);
			
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::saveOrUpdateUrUtilizationReview => Unable to save or update UrUtilizationReview: " + ex);
			
		}		
		
		return urClosureWorkListResponce;
	}
	
	@RequestMapping(value= {"/saveOrUpdateConcurentReview"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdateConcurentReview(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList  urClosureWorkListResponce=null;
		try {
			
			log.info("RestURClosureController saveOrUpdatePreAdmissionReview data ");
			urClosureWorkListResponce  = urClosureService.saveOrUpdateConcurentDEntityReview(urClosureWorkList);
			
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::saveOrUpdateUrUtilizationReview => Unable to save or update saveOrUpdateConcurentReview: " + ex);
			
		}		
		
		return urClosureWorkListResponce;
	}
	
	@RequestMapping(value= {"/saveOrUpdatePhysicianReview"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdatePhysicianReview(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList  urClosureWorkListResponce=null;
		try {
			
			log.info("RestURClosureController saveOrUpdatePreAdmissionReview data ");
			urClosureWorkListResponce  = urClosureService.saveOrUpdatePhysicianDEntityReview(urClosureWorkList);
			
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::saveOrUpdateUrUtilizationReview => Unable to save or update saveOrUpdatePhysicianReview: " + ex);
			
		}		
		
		return urClosureWorkListResponce;
	}
	
	
	@RequestMapping(value= {"/saveOrUpdateRetrospectiveReview"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdateRetrospectiveReview(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList  urClosureWorkListResponce=null;
		try {
			
			log.info("RestURClosureController saveOrUpdateRetrospectiveReview data ");
			urClosureWorkListResponce  = urClosureService.saveOrUpdateRetrospectiveDEntityReview(urClosureWorkList);
			
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::saveOrUpdateUrUtilizationReview => Unable to save or update saveOrUpdateRetrospectiveReview: " + ex);
			
		}		
		
		return urClosureWorkListResponce;
	}
	@RequestMapping(value= {"/saveOrUpdateChiropracticService"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdateChiropracticService(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList  urClosureWorkListResponce=null;
		try {
			
			log.info("RestURClosureController saveOrUpdateChiropracticService data ");
			urClosureWorkListResponce  = urClosureService.saveOrUpdateChiroDEntityReview(urClosureWorkList);
			
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::saveOrUpdateUrUtilizationReview => Unable to save or update saveOrUpdateChiropracticService: " + ex);
			
		}		
		
		return urClosureWorkListResponce;
	}
	
	
	@RequestMapping(value= {"/saveOrUpdateTreatmentReview"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdateTreatmentReview(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList  urClosureWorkListResponce=null;
		try {
			
			log.info("RestURClosureController saveOrUpdateTreatmentReview data ");
			urClosureWorkListResponce  = urClosureService.saveOrUpdateTreatmentEntityReview(urClosureWorkList);
			
		} catch (ApplicationException ex) {
			log.error("RestURClosureController::saveOrUpdateUrUtilizationReview => Unable to save or update saveOrUpdateRetrospectiveReview: " + ex);
			
		}		
		
		return urClosureWorkListResponce;
	}
	

	
	@RequestMapping(value= {"/saveOrUpdateURClosureMain"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public URClosureWorkList saveOrUpdateCMClousure(@RequestBody URClosureWorkList urClosureWorkList) {
		URClosureWorkList urClosureWorkLst=null;
		try {
			
			log.info("RestCMURNotificationController saveOrUpdateCMProviderInformation data ");
			urClosureWorkLst  = urClosureService.saveOrUpdateURClousure(urClosureWorkList);
			urClosureWorkLst.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMURNotificationController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return urClosureWorkLst;
	}
	
}


