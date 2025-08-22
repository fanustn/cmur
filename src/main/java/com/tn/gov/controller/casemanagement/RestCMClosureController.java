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
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;
import com.tn.gov.service.casemanagement.CMClosureService;
import com.tn.gov.util.MessagesUtil;

@RestController
@RequestMapping(value="/cmClosure", produces = MediaType.APPLICATION_JSON_VALUE)
public class RestCMClosureController {

	private static final Logger log = LogManager.getLogger(RestCMClosureController.class);

	@Autowired
	private MessagesUtil messageUtil;
	
	@Autowired
	private CMClosureService cmClosureService;
	
	
	@RequestMapping(value = { "/search" }, method = RequestMethod.POST)
	public ResponseEntity<List<CMClosureWorkList>> getSearchList(@RequestBody CMClosureMain cmClosureMain) {
		List<CMClosureWorkList> cmClosureWorkList = null;
		HttpStatus httpStatus = null;
		try {
			if (cmClosureMain == null) {
				throw new ApplicationException(messageUtil.message("cmClosureMain.null"));
			}
			cmClosureWorkList = cmClosureService.getSearchList(cmClosureMain);
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::getSearchList => Unable to fetch CMClosureMain list  : " + cmClosureMain);
			cmClosureWorkList = new ArrayList<CMClosureWorkList>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<List<CMClosureWorkList>>(cmClosureWorkList,httpStatus);
	}//saveOrUpdateCMClosureDetails
	

	@RequestMapping(value= {"/saveOrUpdateCMClosureMain"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMClosureWorkList saveOrUpdateCMClousure(@RequestBody CMClosureWorkList cmClosureWorkList) {
		CMClosureWorkList cmClosureWorkLst=null;
		try {
			
			log.info("RestCMClosureController saveOrUpdateCMProviderInformation data ");
			cmClosureWorkLst  = cmClosureService.saveOrUpdateCMClousure(cmClosureWorkList);
			cmClosureWorkLst.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return cmClosureWorkLst;
	}
	
	@RequestMapping(value= {"/saveOrUpdateCMClosureDetails"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMClosureWorkList saveOrUpdateCMClosureDetails(@RequestBody CMClosureWorkList cmClosureWorkList) {
		CMClosureWorkList cmClosureWorkLst=null;
		try {
			
			log.info("RestCMClosureController saveOrUpdateCMProviderInformation data ");
			cmClosureWorkLst  = cmClosureService.saveOrUpdateCMClosureDetails(cmClosureWorkList);
			cmClosureWorkLst.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return cmClosureWorkLst;
	}
	@RequestMapping(value= {"/saveOrUpdateCMPhysician"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMClosureWorkList saveOrUpdateCMClousurePhysicinDtls(@RequestBody CMClosureWorkList cmClosureWorkList) {
		CMClosureWorkList cmClosureWorkLst=null;
		try {
			
			log.info("RestCMClosureController saveOrUpdateCMProviderInformation data ");
			cmClosureWorkLst  = cmClosureService.saveOrUpdateCMClousurePhysician(cmClosureWorkList);
			cmClosureWorkLst.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return cmClosureWorkLst;
	}
	
	@RequestMapping(value= {"/saveOrUpdateCMDiagnosis"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMClosureWorkList saveOrUpdateCMClousureDiagnosis(@RequestBody CMClosureWorkList cmClosureWorkList) {
		CMClosureWorkList cmClosureWorkLst=null;
		try {
			
			log.info("RestCMClosureController saveOrUpdateCMProviderInformation data ");
			cmClosureWorkLst  = cmClosureService.saveOrUpdateCMClousureDiagnosis(cmClosureWorkList);
			cmClosureWorkLst.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return cmClosureWorkLst;
	}
	@RequestMapping(value= {"/saveOrUpdateCaseManagement"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMClosureWorkList saveOrUpdateCMClousureCaseManagement(@RequestBody CMClosureWorkList cmClosureWorkList) {
		CMClosureWorkList cmClosureWorkLst=null;
		try {
			
			log.info("RestCMClosureController saveOrUpdateCMProviderInformation data ");
			cmClosureWorkLst  = cmClosureService.saveOrUpdateCMClousureCaseManagement(cmClosureWorkList);
			cmClosureWorkLst.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return cmClosureWorkLst;
	}
	
	@RequestMapping(value= {"/saveOrUpdateCMClousureSaving"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMClosureWorkList saveOrUpdateCMClousureSaving(@RequestBody CMClosureWorkList cmClosureWorkList) {
		CMClosureWorkList cmClosureWorkLst=null;
		try {
			
			log.info("RestCMClosureController saveOrUpdateCMProviderInformation data ");
			cmClosureWorkLst  = cmClosureService.saveOrUpdateCMClousureSaving(cmClosureWorkList);
			cmClosureWorkLst.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return cmClosureWorkLst;
	}
	
	@RequestMapping(value= {"/getCMCloseHeaderId"}, method = RequestMethod.GET)	
	public Long getCMCloseHeaderId() {
		Long cmCloseHeaderId=null;
		try {
			
			log.info("RestCMClosureController getCMCloseHeaderId data ");
			cmCloseHeaderId  = cmClosureService.getNewSequencecmCloseHeaderEntity();
			
		} catch (ApplicationException ex) {
			log.error("RestCMClosureController::getCMCloseHeaderId =>: " + ex);
			
		}		
		
		return cmCloseHeaderId;
	}

	
}
