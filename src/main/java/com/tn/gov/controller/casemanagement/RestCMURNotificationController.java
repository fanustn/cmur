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
import com.tn.gov.model.casemanagement.CMURNotificationMain;
import com.tn.gov.model.casemanagement.CMURNotificationWorkList;
import com.tn.gov.service.casemanagement.CMURNotificationService;
import com.tn.gov.util.MessagesUtil;

@RestController
@RequestMapping(value = "/cmurNotification", produces = MediaType.APPLICATION_JSON_VALUE)
public class RestCMURNotificationController {

	private static final Logger log = LogManager.getLogger(RestCMURNotificationController.class);

	@Autowired
	private MessagesUtil messageUtil;

	@Autowired
	private CMURNotificationService  cmURNotificationService;

	@RequestMapping(value= {"/search"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public ResponseEntity<List<CMURNotificationWorkList>> getURNotificationList(
			@RequestBody CMURNotificationMain cmurNotificationMain) {
		List<CMURNotificationWorkList> urNotificationList = null;
		HttpStatus httpStatus = null;
		try {
			if (cmurNotificationMain == null) {
				throw new ApplicationException(messageUtil.message("cmurNotificationMain.null"));
			}
			urNotificationList =cmURNotificationService.getCMURNotificationSearchList(cmurNotificationMain);
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestCMURNotificationController::urNotificationList => Unable to fetch urNotificationList list  : "
					+ cmurNotificationMain);
			urNotificationList = new ArrayList<CMURNotificationWorkList>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<List<CMURNotificationWorkList>>(urNotificationList, httpStatus);
	}
	
	@RequestMapping(value= {"/saveOrUpdateURNotification"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMURNotificationWorkList saveOrUpdateURNotification(@RequestBody CMURNotificationWorkList cmURNotificationWorkform) {
		CMURNotificationWorkList  cmURNotificationWorkList=null;
		try {
			
			log.info("RestCMURNotificationController getCMNotificationWorkListSearch data ");
			cmURNotificationWorkList 	= cmURNotificationService.saveOrUpdateURNotification(cmURNotificationWorkform);
			
		} catch (ApplicationException ex) {
			log.error("RestCMURNotificationController::inactivateClaimantMaster => Unable to inactivate ClaimantMaster: " + ex);
			
		}		
		
		return cmURNotificationWorkList;
	}
	
	@RequestMapping(value= {"/saveOrUpdateURProviderInformation"}, consumes = MediaType.APPLICATION_JSON_VALUE, method = RequestMethod.POST)
	public CMURNotificationWorkList saveOrUpdateURProviderInformation(@RequestBody CMURNotificationWorkList cmURNotificationWorkform) {
		CMURNotificationWorkList  cmURNotificationWorkList=null;
		try {
			
			log.info("RestCMURNotificationController saveOrUpdateCMProviderInformation data ");
			cmURNotificationWorkList  = cmURNotificationService.saveOrUpdateCMURProviderInformation(cmURNotificationWorkform);
			cmURNotificationWorkList.setSuccess(true);
		} catch (ApplicationException ex) {
			log.error("RestCMURNotificationController::saveOrUpdateCMProviderInformation =>: " + ex);
			
		}		
		
		return cmURNotificationWorkList;
	}

}
