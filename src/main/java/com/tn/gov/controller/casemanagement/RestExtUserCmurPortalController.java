package com.tn.gov.controller.casemanagement;

//import java.io.ByteArrayInputStream;
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
import java.io.IOException;
//import java.io.InputStream;
//import java.io.StringWriter;
//import java.sql.Blob;
//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
import java.util.ArrayList;
//import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
//import com.itextpdf.text.Document;
//import com.itextpdf.text.pdf.PdfWriter;
//import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
//import com.tn.gov.entity.ExternalUserRequestDocketAccessHistoryEntity;
//import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.exception.ApplicationException;
//import com.tn.gov.model.Attachment;
import com.tn.gov.model.ExternalUser;
//import com.tn.gov.model.FormType;
import com.tn.gov.model.StatusDescriptionMaster;
//import com.tn.gov.model.WCSubType;
//import com.tn.gov.model.WCType;
import com.tn.gov.model.casemanagement.CMExtUserDocUpload;
//import com.tn.gov.model.casemanagement.CMRegistration;
import com.tn.gov.model.casemanagement.CMURDocketAccess;
//import com.tn.gov.model.most.Settlement;
//import com.tn.gov.model.most.WorklistFormEntry;
import com.tn.gov.service.casemanagement.ExtUserCmurPortalService;
import com.tn.gov.util.MessagesUtil;

@RestController
@RequestMapping(value = "/extUserCmurPortal", produces = MediaType.APPLICATION_JSON_VALUE)
public class RestExtUserCmurPortalController {
	
private static final Logger log = LogManager.getLogger(RestCaseManagementController.class);
	
	@Autowired
	private MessagesUtil messageUtil;
	
	
	@Autowired
	private ExtUserCmurPortalService extUserCmurPortalService;
	
	@RequestMapping(value = { "/newPrvrRgst" }, method = RequestMethod.GET)
	public CMPrvrRegistrationEntity getNewPvdrRgst() throws ApplicationException {
		CMPrvrRegistrationEntity cMPrvrRegistrationEntity = extUserCmurPortalService.getNewPvdrRgst();
		cMPrvrRegistrationEntity.setAction("New");
		return cMPrvrRegistrationEntity;
	}
	
	@RequestMapping(value= {"/saveCmaRegst"}, method = RequestMethod.POST)
	public ExternalUser saveCmaRegst(@RequestBody ExternalUser cmurExtUser) {
		try {
		//	log.info("RestExtUserCmurPortalController saveCmaRegst data ");
			return extUserCmurPortalService.saveCmaRegst(cmurExtUser);
		} catch (ApplicationException ex) {
			log.error("RestExtUserCmurPortalController::saveCmaRegst => Unable to save ExternalUser: ", ex);
			return null;
		}
	}

	@RequestMapping(value= {"/saveUrpRegst"}, method = RequestMethod.POST)
	public ExternalUser saveUrpRegst(@RequestBody ExternalUser cmurExtUser) {
		try {
		//	log.info("RestExtUserCmurPortalController saveUrpRegst data ");
			return extUserCmurPortalService.saveUrpRegst(cmurExtUser);
		} catch (ApplicationException ex) {
			log.error("RestExtUserCmurPortalController::saveUrpRegst => Unable to save ExternalUser: ", ex);
			return null;
		}
	}
	
	@RequestMapping(value= {"/saveCmpRegst"}, method = RequestMethod.POST)
	public ExternalUser saveCmpRegst(@RequestBody ExternalUser cmurExtUser) {
		try {
		//	log.info("RestExtUserCmurPortalController saveCmpRegst data ");
			return extUserCmurPortalService.saveCmpRegst(cmurExtUser);
		} catch (ApplicationException ex) {
			log.error("RestExtUserCmurPortalController::saveCmpRegst => Unable to save ExternalUser: ", ex);
			return null;
		}
	}
	

	@RequestMapping(value= {"/fetchRequestDocketAccessList/{cmURInd}"}, method = RequestMethod.GET)
	public List<CMURDocketAccess> fetchRequestDocketAccessList(@PathVariable("cmURInd") String cmURInd) {
		List<CMURDocketAccess> result = new ArrayList<CMURDocketAccess>();
		try {
			log.info("RestExtUserCmurPortalController fetchRequestDocketAccessList data ");
			result  = extUserCmurPortalService.fetchRequestDocketAccessList(cmURInd);
		} catch (ApplicationException ex) {
			log.error("RestExtUserCmurPortalController::fetchRequestDocketAccessList => Unable to fetch List<CMURDocketAccess>: ", ex);
		}		
		return result;
	}
	
	@RequestMapping(value= {"/fetchAccessDocket/{requestId}"}, method = RequestMethod.GET)
	public CMURDocketAccess fetchRequestDocketAccess(@PathVariable("requestId") Long requestId) {
		CMURDocketAccess result = new CMURDocketAccess();
		try {
			log.info("RestExtUserCmurPortalController fetchRequestDocketAccess data ");
			result  = extUserCmurPortalService.fetchRequestDocketAccess(requestId);
		} catch (ApplicationException ex) {
			log.error("RestExtUserCmurPortalController::fetchRequestDocketAccess => Unable to fetch CMURDocketAccess: ", ex);
		}		
		return result;
	}

	@RequestMapping(value= {"/saveRequestDocketAccess"}, method = RequestMethod.POST)
	public ExternalUserRequestDocketAccessEntity saveRequestDocketAccess(@RequestBody ExternalUserRequestDocketAccessEntity request) {
		try {
			log.info("RestExtUserCmurPortalController saveRequestDocketAccess data ");
			return extUserCmurPortalService.saveRequestDocketAccess(request);
		} catch (ApplicationException ex) {
			log.error("RestExtUserCmurPortalController::saveRequestDocketAccess => Unable to save ExternalUserRequestDocketAccessEntity: ", ex);
			return null;
		}		
	}
	
	@RequestMapping(value = { "/docTypeList" }, method = RequestMethod.GET)
	public List<StatusDescriptionMaster> getDocTypeList() {
		List<StatusDescriptionMaster> docTypeList = null;
		try {
			docTypeList = extUserCmurPortalService.getDocTypeList("DOC_TYP", "NONE - CMUR");
		} catch (ApplicationException ex) {
			log.error(
					"RestExtUserCmurPortalController::getDocTypeList => Unable to fetch getDocTypeList List : "
							+ ex);
		}
		return docTypeList;
	}
	
	@RequestMapping(value = {"/uploadRegst" }, method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String uploadExtUserRegst(@RequestBody ExternalUser cmurExtUser) throws ApplicationException {
	
		try {
			extUserCmurPortalService.uploadRegistration(cmurExtUser);		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "success";
	}
	
/*	@RequestMapping(value = {"/uploadDocument" }, method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String uploadCMDocuments(@RequestBody CMExtUserDocUpload cMExtUserDocUpload) throws ApplicationException {
	
		try {
			extUserCmurPortalService.uploadCMDocuments(cMExtUserDocUpload);		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "success";
	}
*/
	
	@RequestMapping(value = { "/newCmDocUpload" }, method = RequestMethod.GET)
	public CMExtUserDocUpload getNewCmDocUpload() throws ApplicationException {
		return extUserCmurPortalService.getNewCmDocUpload();
	}
	
	@RequestMapping(value = {"/uploadDocument" }, method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String uploadDocument(@RequestParam("file") MultipartFile formType,
				@RequestParam("user") String cmDocUpload) throws ApplicationException {


		byte[] bytes = null;

		try {
			bytes = formType.getBytes();
			JSONObject jsonObject = new JSONObject(cmDocUpload);
			String docTyp = jsonObject.getString("documentType");
	  
			
			//create model for cmur doc uploads and populate
			//Attachment att = new Attachment();
			//att.setAttachmentContent(bytes);


			//claimsService.uploadExtUserCMDocs(att, "");
	



		} catch (IOException e) {
			e.printStackTrace();
		}
		return "success";
	}
}
