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
import com.tn.gov.model.casemanagement.CMURInquiryMain;
import com.tn.gov.service.casemanagement.CMURInquiryService;
import com.tn.gov.util.MessagesUtil;

@RestController
@RequestMapping(value="/cmurInq", produces = MediaType.APPLICATION_JSON_VALUE)
public class RestCMURInquiryController {

	private static final Logger log = LogManager.getLogger(RestCMURInquiryController.class);

	
	@Autowired
	private MessagesUtil messageUtil;
	
	@Autowired
	private CMURInquiryService cmurInquiryService;
	
	@RequestMapping(value = { "/search" }, method = RequestMethod.POST)
	public ResponseEntity<List<CMURInquiryMain>> getInquiryList(@RequestBody CMURInquiryMain cmurInquiry) {
		List<CMURInquiryMain> claimsHistoryInquiryList = null;
		HttpStatus httpStatus = null;
		try {
			if (cmurInquiry == null) {
				throw new ApplicationException(messageUtil.message("cmurInquiry.null"));
			}
			claimsHistoryInquiryList = cmurInquiryService.getCMURInquirySearchList(cmurInquiry);
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestCMURInquiryController::getInquiryList => Unable to fetch cmurInquiry list  : " + cmurInquiry);
			claimsHistoryInquiryList = new ArrayList<CMURInquiryMain>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<List<CMURInquiryMain>>(claimsHistoryInquiryList,httpStatus);
	}
	
	@RequestMapping(value = { "/searchlist" }, method = RequestMethod.POST)
	public ResponseEntity<List<CMClosureWorkList>> getSearchList(@RequestBody CMClosureMain cmClosureMain) {
		List<CMClosureWorkList> claimsHistoryInquiryList = null;
		HttpStatus httpStatus = null;
		try {
			if (cmClosureMain == null) {
				throw new ApplicationException(messageUtil.message("cmurInquiry.null"));
			}
			claimsHistoryInquiryList = cmurInquiryService.getSearchList(cmClosureMain);
			httpStatus = HttpStatus.OK;
		} catch (ApplicationException ex) {
			log.error("RestCMURInquiryController::getInquiryList => Unable to fetch cmurInquiry list  : " + cmClosureMain);
			claimsHistoryInquiryList = new ArrayList<CMClosureWorkList>();
			httpStatus = HttpStatus.FAILED_DEPENDENCY;
		}
		return new ResponseEntity<List<CMClosureWorkList>>(claimsHistoryInquiryList,httpStatus);
	}
}
