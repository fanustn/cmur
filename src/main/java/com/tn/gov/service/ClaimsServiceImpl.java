package com.tn.gov.service;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.LineMetrics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.activation.DataHandler;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;
import javax.sql.rowset.serial.SerialException;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.apache.logging.log4j.LogManager;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.fasterxml.jackson.dataformat.csv.CsvSchema.ColumnType;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.tn.gov.Holidays;
import com.tn.gov.TNStateHolidays;
import com.tn.gov.dao.ClaimsDao;
import com.tn.gov.dao.CourtStatusDao;
import com.tn.gov.dao.PetitionDao;
import com.tn.gov.dao.SIFAttorneyDao;
import com.tn.gov.dao.UserDao;
import com.tn.gov.entity.AttachmentEntity;
import com.tn.gov.entity.AttorneyEntity;
import com.tn.gov.entity.ClaimEntity;
import com.tn.gov.entity.DCNAIEntity;
import com.tn.gov.entity.DCNEntity;
import com.tn.gov.entity.EmployeeEntity;
import com.tn.gov.entity.EmployerEntity;
import com.tn.gov.entity.InsuranceEntity;
import com.tn.gov.entity.PartyAdditionalIssuesDatesEntity;
import com.tn.gov.entity.PartyAdditionalIssuesInclusionEntity;
import com.tn.gov.entity.TPAEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.mapper.AdminDaysMapper;
import com.tn.gov.mapper.ClaimEmployerMapper;
import com.tn.gov.mapper.ClaimInjuryMapper;
import com.tn.gov.mapper.ClaimsMapper;
import com.tn.gov.mapper.CourtStatusMapper;
import com.tn.gov.mapper.EmployeeMapper;
import com.tn.gov.mapper.EmployerMapper;
import com.tn.gov.mapper.ExternalUserMapper;
import com.tn.gov.mapper.OmbudsmanMapper;
import com.tn.gov.mapper.PartyAdditionalIssuesDatesMapper;
import com.tn.gov.mapper.PartyAdditionalIssuesInclusionMapper;
import com.tn.gov.mapper.PetitionMapper;
import com.tn.gov.mapper.SIFAttorneyMapper;
import com.tn.gov.model.ABMotion;
import com.tn.gov.model.ABMotionBrief;
import com.tn.gov.model.AdminDays;
import com.tn.gov.model.AdvanceSearch;
import com.tn.gov.model.AppelleeItem;
import com.tn.gov.model.Attachment;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ClaimEmployer;
import com.tn.gov.model.ClaimEmployerDetail;
import com.tn.gov.model.ClaimForCSV;
import com.tn.gov.model.ClaimForReport;
import com.tn.gov.model.ClaimInjury;
import com.tn.gov.model.ClaimSummary;
import com.tn.gov.model.ClaimSummaryForCSV;
import com.tn.gov.model.ClaimSummaryForReport;
import com.tn.gov.model.CourtStatus;
import com.tn.gov.model.DCN;
import com.tn.gov.model.DCNAI;
import com.tn.gov.model.DCNReport;
import com.tn.gov.model.DocketInfo;
import com.tn.gov.model.DocumentIndex;
import com.tn.gov.model.Employee;
import com.tn.gov.model.Employer;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.model.ExternalWCSubType;
import com.tn.gov.model.ExternalWCType;
import com.tn.gov.model.Module;
import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.Ombudsman;
import com.tn.gov.model.OralArgument;
import com.tn.gov.model.OralArgumentHistory;
import com.tn.gov.model.PartyAdditionalIssuesDates;
import com.tn.gov.model.PartyAdditionalIssuesInclusion;
import com.tn.gov.model.Petition;
import com.tn.gov.model.Role;
import com.tn.gov.model.SIFAttorney;
import com.tn.gov.model.ScheduleNotification;
import com.tn.gov.model.Status;
import com.tn.gov.model.TNCompStaticValue;
import com.tn.gov.model.User;
import com.tn.gov.util.CountyEnum;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.StateEnum;
import com.tn.gov.util.TnCompUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
@Service("claimsService")
@Transactional
public class ClaimsServiceImpl implements ClaimsService {
	private static final Logger log = LogManager.getLogger(ClaimsServiceImpl.class);
	@Autowired
    private ClaimsDao dao;
	
	@Autowired
    private SIFAttorneyDao sifAttorneyDao;
	@Autowired
	private MessagesUtil messageUtil;
    
	@Autowired
    private PetitionDao petitionDao;
	
	@Autowired
    private CourtStatusDao courtStatusDao;

	@Autowired
    private UserDao userDao;
	
	@Autowired
    private DecisionService decisionService;
	
	@Autowired
    private ExternalUserService externalUserService;
	
	@Autowired
	private TNCompService tnCompService;
	
	@Autowired
	private AdminService adminService;
	
	public List<Claim> getAllClaimsList(String userId, String module, String statusType) throws ApplicationException {

        return dao.getAllClaimsList(userId, module, statusType);
	}
	
	public List<Claim> getAllUpcomingClaimsList() throws ApplicationException {

        return dao.getAllUpcomingClaimsList();
	}
	
	
	public List<Claim> getAllExternalDocumentClaimsList() throws ApplicationException {

        return dao.getAllExternalDocumentClaimsList();
	}
	
	
	public List<Claim> getClaimsList(String user) throws ApplicationException {

        return dao.getClaimsList(user);
	}
	
	

	@Override
	public List<Claim> getClaimsListForUser(String userId, String status, String statusType) throws ApplicationException {
		List<Claim> claimsListForUser = new ArrayList<Claim>();
		if(status.equalsIgnoreCase("DAIPD")){
			claimsListForUser = checkDCNAIDueOrNot(dao.getClaimsListForUser(userId, "DAIIP", statusType));
		} else {
			claimsListForUser = dao.getClaimsListForUser(userId, status, statusType);
		}
	
        return claimsListForUser;
	
	}


	public List<Claim> checkDCNAIDueOrNot(List<Claim> claimsDCNAIinProcess) throws ApplicationException{
		List<Claim> dcnAIDueList= new ArrayList<Claim>();
		List<AdminDays> adminDaysList = AdminDaysMapper.mapAdminDaysEntities(userDao.getAdminDaysList());
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		int dcnAISubmitDays = 0;
		for(AdminDays adm : adminDaysList){
			if(adm.getAdminDaysName().equalsIgnoreCase("DCNAI Submit")){
				dcnAISubmitDays = adm.getAdminDaysCount().intValue();
				break;
			}
		}
		Date currDate = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(currDate);
		int day = cal.get(Calendar.DATE);
		String month = cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault());
		int year = cal.get(Calendar.YEAR); 
		
		for(Claim claim : claimsDCNAIinProcess) {
			String dcnSentOutDateString = claim.getDcnSentOutDate();
			Date dcnSentOutDate = null;
			try {
				if(dcnSentOutDateString != null) {
					dcnSentOutDate = format.parse(dcnSentOutDateString);
				} else {
					return dcnAIDueList;
				}
			} catch (java.text.ParseException e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
				 throw new ApplicationException("invalid dcn sent out date");
			}
			int dayCount = 0;
			String stringDate;
			if(dcnSentOutDate != null)
			cal.setTime(dcnSentOutDate);
			
			while(dayCount < dcnAISubmitDays) {
				cal.add(Calendar.DATE, 1);
				
				if(cal.get(Calendar.DAY_OF_WEEK)!=1 && cal.get(Calendar.DAY_OF_WEEK)!=7){
					stringDate = format.format(cal.getTime());
					List<String> holidaysList = getStateHolidaysListForYear(cal.get(Calendar.YEAR));
					if(holidaysList.contains(stringDate)){
						
					} else {
						dayCount++;
					}
					
				}
				
				
			}
			if(new Date().after(cal.getTime())){
				dcnAIDueList.add(claim);
			}
			
		}
		
		
		return dcnAIDueList;
	}

	@Transactional
	public Claim saveClaimMain(Claim claim) throws ApplicationException {
		if(null==claim.getDocketStatusCode()){
			claim.setDocketStatusCode("DIP"); //DCN In Process
		}
		if(null==claim.getMostStatusCode()){
			claim.setMostStatusCode("DP1IP"); //DCN Pg1 In Process
		}
		if(null != claim.getDcnCloseDate()){
			claim.setDocketStatusCode("DKTC"); //Docket Closed
			if(!claim.getMostStatusCode().equalsIgnoreCase("DAIS"))
				claim.setMostStatusCode("DCBS"); //Closed before Submission
		}/*else{
			claim.setMostStatusCode("DP1IP"); 
			claim.setDocketStatusCode("DIP"); 
		}*/
	
		
		
		ClaimEntity claimEntity=dao.createOrUpdateClaim(ClaimsMapper.claimEntityMapper(claim));
		if(StringUtils.isNotEmpty(claimEntity.getDocketStatusCode()) && claimEntity.getDocketStatusCode().equals("DS")){
			
		
			List<DocumentIndex> mostDocuments = this.getAllMostDocuments(claim);
			for(DocumentIndex documentIndex: mostDocuments){
				if(!(documentIndex.getWcSubTypeValue().equalsIgnoreCase("DCN")&&documentIndex.getWcTypeValue().equalsIgnoreCase("DCN"))){
					this.copyDocument(documentIndex, "Court", claim.getClaimId().toString());
				}
				
			
			}
		}
		 return this.getClaim(claimEntity.getClaimId().toString(), "Edit");
		//return ClaimsMapper.claimsMapper(claimEntity);
		
	
	}
	
	@Transactional
	public ClaimInjury saveClaimInjury(ClaimInjury claimInjury)
			throws ApplicationException {

		dao.createOrUpdateClaimInjury(ClaimInjuryMapper.claimInjuryEntityMapper(claimInjury));
	
	return claimInjury;
	}
	
	
	@Transactional
	public Claim saveEmployee(Claim claim) throws ApplicationException {
		AttorneyEntity attorneyEntity =  null;
		claim.getEmployee().setEmployeeId(Long.parseLong(claim.getEmployeeId()));
		if(StringUtils.isNotEmpty(claim.getEmployeeAttorneyId())){
			claim.getEmployee().setAttorneyId(Long.parseLong(claim.getEmployeeAttorneyId()));
		}else{
			claim.getEmployee().setAttorneyId(new Long(0));
		}
		
		EmployeeEntity employeeEntity = dao.createOrUpdateEmployee(EmployeeMapper.employeeEntityMapper(claim.getEmployee()));
		if((null != claim.getEmployee().getAttorneyId() && claim.getEmployee().getAttorneyId() != 0)|| StringUtils.isNotEmpty(claim.getEmployee().getAttorneyName()) || StringUtils.isNotEmpty(claim.getEmployee().getContactPerson())){
			 attorneyEntity = dao.createOrUpdateAttorney(EmployeeMapper.getAttorneyEntity(claim.getEmployee()));
			 claim.setEmployeeAttorneyId(attorneyEntity.getAttorneyId().toString());
			
		}else {
			claim.setEmployeeAttorneyId("");
		}
		
		
		claim.setEmployeeId(employeeEntity.getEmployeeId().toString());
		if(null != employeeEntity && null != employeeEntity.getEmployeeId()){
			claim.setIsEmployeeExists(true);
		} else{
			claim.setIsEmployeeExists(false);
		}
		dao.createOrUpdateClaim(ClaimsMapper.claimEntityMapper(claim));			
		
		return claim;
	}
	
	@Transactional
	public ClaimEmployerDetail saveEmployer(ClaimEmployerDetail claimEmployerDetail) throws ApplicationException {
	
		EmployerEntity employerEntity = dao.createOrUpdateEmployer(EmployerMapper.employerEntityMapper(claimEmployerDetail.getEmployer()));
		AttorneyEntity attorneyEntity = null;
		if(null != claimEmployerDetail.getEmployer() && ((null != claimEmployerDetail.getEmployer().getAttorneyId() && 0 != claimEmployerDetail.getEmployer().getAttorneyId())||(StringUtils.isNotEmpty(claimEmployerDetail.getEmployer().getAttorneyName())) ||(StringUtils.isNotEmpty(claimEmployerDetail.getEmployer().getContactPerson())))){
			 attorneyEntity = dao.createOrUpdateAttorney(EmployerMapper.getAttorneyEntity(claimEmployerDetail.getEmployer()));
		}
		InsuranceEntity insuranceEntity = null;
		if(null != claimEmployerDetail.getEmployer() && ((null != claimEmployerDetail.getEmployer().getInsuranceId()))||(StringUtils.isNotEmpty(claimEmployerDetail.getEmployer().getInsuranceName())||(StringUtils.isNotEmpty(claimEmployerDetail.getEmployer().getInsAdjusterName())))){
			 insuranceEntity = dao.createOrUpdateInsurance(EmployerMapper.getInsuranceEntity(claimEmployerDetail.getEmployer()));
		}
		TPAEntity tpaEntity = null;
		if(null != claimEmployerDetail.getEmployer() && ((null != claimEmployerDetail.getEmployer().getTpaId())||(StringUtils.isNotEmpty(claimEmployerDetail.getEmployer().getTpaName()))||(StringUtils.isNotEmpty(claimEmployerDetail.getEmployer().getTpaAdjusterName())))){
			tpaEntity = dao.createOrUpdateTPA(EmployerMapper.getTPAEntity(claimEmployerDetail.getEmployer()));
		}
		
		
		ClaimEmployer claimEmployer = new ClaimEmployer();
		//ClaimInjuryDetail claimInjuryDetail = new ClaimInjuryDetail();
		claimEmployer.setClaimId(claimEmployerDetail.getClaimId());
		claimEmployer.setStateFileNumber(claimEmployerDetail.getStateFileNumber());
		claimEmployer.setStateFileYr(claimEmployerDetail.getStateFileYr());
		claimEmployer.setRfaId(claimEmployerDetail.getRfaId());
		if(null != employerEntity && null != employerEntity.getEmployerId()){
			claimEmployer.setEmployerId(employerEntity.getEmployerId());
		}else{
			claimEmployer.setEmployerId(null);
		}
		if(null != attorneyEntity && null != attorneyEntity.getAttorneyId()){
			claimEmployer.setAttorneyId(attorneyEntity.getAttorneyId());
		}else{
			claimEmployer.setAttorneyId(null);
		}
		if(null != insuranceEntity && null != insuranceEntity.getInsuranceId()){
			claimEmployer.setInsuranceId(insuranceEntity.getInsuranceId());
		}else{
			claimEmployer.setInsuranceId(null);
		}
		if(null != tpaEntity && null != tpaEntity.getTpaId()){
			claimEmployer.setTpaId(tpaEntity.getTpaId());
		}else{
			claimEmployer.setTpaId(null);
		}
		claimEmployer.setIsUpdated(claimEmployerDetail.getIsUpdated());
		claimEmployer.setLastUpdateDate(new Date());
		claimEmployer.setIsUpdated("Y");
		dao.saveClaimInjuryDetail(ClaimEmployerMapper.claimEmployerEntityMapper(claimEmployer));
		return claimEmployerDetail;
	}
	
	public Claim getClaim(String claimId, String action) throws ApplicationException {
		Claim claim=new Claim();
		Employee employee=new Employee();
		Employer employer=new Employer();
		
		if("Edit".equalsIgnoreCase(action)){
			claim=ClaimsMapper.claimsMapper(dao.getClaim(claimId));
            claim.setClaimEmployerDetails(dao.getClaimEmployerDetails(claimId));
            claim.setEmployers(this.getAllEmployers(claim.getClaimEmployerDetails()));

			if(claim.getEmployeeId()!=null && claim.getEmployeeId().trim().length()>0){
				employee=EmployeeMapper.employeeMapper(dao.getEmployee(Long.parseLong(claim.getEmployeeId())));
				if(claim.getEmployeeAttorneyId()!=null && claim.getEmployeeAttorneyId().trim().length()>0){
					EmployeeMapper.attorneyMapper(employee,dao.getAttorney(Long.parseLong(claim.getEmployeeAttorneyId())));					
				}
			}
			
			/*if(claim.getEmployerId()!=null && claim.getEmployerId().trim().length()>0){
				employer=EmployerMapper.employerMapper(dao.getEmployer(claim.getEmployerId()));
				if(claim.getEmployerAttorneyId()!=null && claim.getEmployerAttorneyId().trim().length()>0){
					EmployerMapper.attorneyMapper(employer,dao.getAttorney(claim.getEmployerAttorneyId()));					
				}
				if(claim.getEmployerInsId()!=null && claim.getEmployerInsId().trim().length()>0){
					EmployerMapper.insuranceMapper(employer,dao.getInsurance(claim.getEmployerInsId()));
				}
			}*/
		} else {
			claim.setDocketStatusId(-1L); //new claim status 
		}
		List<Status> statusList = tnCompService.getStatusList();
		for(Status status: statusList){
			if(StringUtils.isNotEmpty(claim.getDocketStatusCode()) && claim.getDocketStatusCode().equals(status.getStatusCode())){
				claim.setDocketStatusDesc(status.getStatusDescription());
				break;
			}
			
			
		}
		for(Status status: statusList){
		if(StringUtils.isNotEmpty(claim.getMostStatusCode()) && claim.getMostStatusCode().equals(status.getStatusCode())){
			claim.setMostStatusDesc(status.getStatusDescription());
			break;
			
		}
		}
		for(Status status: statusList){
		if(StringUtils.isNotEmpty(claim.getTcStatusCode()) && claim.getTcStatusCode().equals(status.getStatusCode())){
			claim.setTcStatusDesc(status.getStatusDescription());
			break;
		}
		}
		claim.setEmployee(employee);
		//claim.setEmployer(employer);
		claim.setAction(action);		
		return claim;
	}

	@Override
	public DCN createDCN(DCN dcn, Long claimId) throws ApplicationException {	
		if (claimId >= 0L) {
			DCN success = new DCN();
			DCNEntity savedEntity = dao.createDCN(ClaimsMapper.createEntityFromDCN(dcn), claimId);
			success = ClaimsMapper.createDCNFromEntity(savedEntity);
		return success;
		} else { 
			log.error("Claim Id is incorrect");
			DCN error = new DCN();
			error.setError(messageUtil.message("claim.dcn.save.error"));
			return error;
		}
	}

	@Override
	public DCNAI createDCNAI(DCNAI dcnAI, Long dcnId) throws ApplicationException {
		if (dcnId >= 0L) {
			DCNAI success = new DCNAI();
			DCNAIEntity savedEntity = dao.createDCNAI(ClaimsMapper.createEntityFromDCNAI(dcnAI), dcnId);
			success = ClaimsMapper.createDCNAIFromEntity(savedEntity);
			List<PartyAdditionalIssuesInclusion> partyAIList = dcnAI.getPartyAIList();
			List<PartyAdditionalIssuesInclusion> partyAISuccessList = new ArrayList<PartyAdditionalIssuesInclusion> ();
			 for(PartyAdditionalIssuesInclusion partyAI: partyAIList ){
				 if(null != partyAI && null == partyAI.getPartyId()){
					 partyAI.setDcnAIId(success.getDcnAIId());
					 PartyAdditionalIssuesInclusion successPartyAI = createDCNAIParty(partyAI, success.getDcnAIId());
					 partyAISuccessList.add(successPartyAI);
				 } else if(null != partyAI && null != partyAI.getPartyId()){
					 updateDCNAIParty(partyAI);
					 partyAISuccessList.add(partyAI);
				 } 
			 }
			 success.setPartyAIList(partyAISuccessList);
			return success;
		} else { 
			log.error("DCN Id is incorrect");
			DCNAI error = new DCNAI();
			error.setError(messageUtil.message("claim.dcnai.save.error"));
			return error;
		}
	}

	@Override
	public void updateDCN(DCN dcn) throws ApplicationException {
		dao.updateDCN(ClaimsMapper.createEntityFromDCN(dcn));	
	}

	@Override
	public void updateDCNAI(DCNAI dcnai) throws ApplicationException {
		dao.updateDCNAI(ClaimsMapper.createEntityFromDCNAI(dcnai));
		List<PartyAdditionalIssuesInclusion> partyAIPreviousList = getDCNAIPartyListByDCNAIId(dcnai.getDcnAIId());
		List<PartyAdditionalIssuesInclusion> partyAIRemoveList = new ArrayList<PartyAdditionalIssuesInclusion> ();
		List<PartyAdditionalIssuesInclusion> partyAIList = dcnai.getPartyAIList();
		List<PartyAdditionalIssuesInclusion> partyAISuccessList = new ArrayList<PartyAdditionalIssuesInclusion> ();
		 for(PartyAdditionalIssuesInclusion partyAI: partyAIList ){
			 if(null != partyAI && null == partyAI.getPartyId()){
				 partyAI.setDcnAIId(dcnai.getDcnAIId());
				 PartyAdditionalIssuesInclusion successPartyAI = createDCNAIParty(partyAI, dcnai.getDcnAIId());
				 partyAISuccessList.add(successPartyAI);
			 } else if(null != partyAI && null != partyAI.getPartyId()){
				 for(PartyAdditionalIssuesInclusion pAI: partyAIPreviousList ){
					 if(pAI.getPartyId().equals(partyAI.getPartyId())){
						 partyAIRemoveList.add(pAI);
						 break;
					 }
				 }
				 updateDCNAIParty(partyAI);
				 partyAISuccessList.add(partyAI);
			 } 
		 }
		 partyAIPreviousList.removeAll(partyAIRemoveList);
		 for(PartyAdditionalIssuesInclusion pRemoveAI: partyAIPreviousList ){
			 removeDCNAIParty(pRemoveAI.getPartyId());
		 }
		 dcnai.setPartyAIList(partyAISuccessList);
	}

	@Override
	public DCN getDCNByClaimId(Long claimId) throws ApplicationException {
		return ClaimsMapper.createDCNFromEntity(dao.getDCNByClaimId(claimId));
	}

	@Override
	public DCNAI getDCNAIByClaimId(Long claimId) throws ApplicationException {
		DCNAI success = ClaimsMapper.createDCNAIFromEntity(dao.getDCNAIByClaimId(claimId));
		success.setPartyAIList(getDCNAIPartyListByDCNAIId(success.getDcnAIId()));
		return success;
	}

	@Override
	public List<Attachment> getAttachmentsList(Long claimId) throws ApplicationException {	
		List<Attachment> attachments = new ArrayList<Attachment>();
		List<AttachmentEntity> entities = dao.getAttachmentsList(claimId);
		try {
			for (AttachmentEntity entity : entities) {
				Attachment attachment;
				attachment = ClaimsMapper.createAttachmentFromEntity(entity);
				attachments.add(attachment);
			}
		} catch (SQLException e) {
			log.error("Cannot get attachment content", e);
			throw new ApplicationException(messageUtil.message("claim.att.content.error"));
		}
		return attachments;
	}

	@Override
	public Attachment createAttachment(Attachment attachment, Long claimId) throws ApplicationException {
		
		attachment.setClaimId(claimId);
		attachment.setCreateDate(new Date());
		attachment.setLastUpdateDate(new Date());
		Attachment success = new Attachment();
		try {
			success = ClaimsMapper.createAttachmentFromEntity(dao.createAttachment(attachment));
		} catch (SQLException e) {
			log.error("Cannot get attachment content", e);
			throw new ApplicationException(messageUtil.message("claim.att.content.error"));
		}
		return success;
	}
	
	public List<String> getCounties() {
		CountyEnum[] counties = CountyEnum.values();
		List<String> list = new ArrayList<String>(counties.length);
		for (int i = 0; i < counties.length; i++) {
			list.add(counties[i].name());
		}
		return list;
	}
	
	public List<String> getStates() {
		StateEnum[] states = StateEnum.values();
		List<String> list = new ArrayList<String>(states.length);
	    for (int i = 0; i < states.length; i++) {
	        list.add(states[i].name());
	    }
	    return list;
	}

	@Override
	public List<String> getAllAttorneysBPR() throws ApplicationException {		
		return dao.getAllAttorneysBPR();
	}
	
	@Override
    public List<Employer> getAllEmployers(
                  List<ClaimEmployerDetail> claimEmployerDetails)
                  throws ApplicationException {
           List<Employer> employers = new ArrayList<Employer>();
           Employer employer = null;
           for(ClaimEmployerDetail claimEmployerDetail: claimEmployerDetails ){
        	   if(claimEmployerDetail.getStateFileNumber() == null || claimEmployerDetail.getStateFileNumber() == "" || claimEmployerDetail.getStateFileYr()=="" || claimEmployerDetail.getStateFileYr()==null){
					
				} else {
				
                  if(null != claimEmployerDetail && null != claimEmployerDetail.getIsUpdated() ){
                	  //&& claimEmployerDetail.getIsUpdated().equals("N")
                        employer = EmployerMapper.employerMapper(dao.getEmployer(claimEmployerDetail));
                  
                  if(claimEmployerDetail.getAttorneyId()!=null){
                         EmployerMapper.attorneyMapper(employer,dao.getAttorney(claimEmployerDetail));                              
                  }
                  if(claimEmployerDetail.getCarrierid()!=null ){
                        EmployerMapper.insuranceMapper(employer,dao.getInsurance(claimEmployerDetail));
                  }
                  if(claimEmployerDetail.getTpaId()!=null ){
                        EmployerMapper.tpaMapper(employer,dao.getTPA(claimEmployerDetail));
                  }
                  employers.add(employer);
                  }
				} 
           }
           return employers;
           
    }

	
	@Override
	public List<String> getAllEmployersFein() throws ApplicationException {		
		return dao.getAllEmployersFein();
	}
	@Override
	public List<String> getAllInsuranceFein() throws ApplicationException {		
		return dao.getAllInsuranceFein();
	}

	@Override
	public Employer getAttorneyByBPRForEmployer(String bpr) throws ApplicationException {
		AttorneyEntity attorney = dao.getAttorneyByBPR(bpr);
		if (attorney != null) {
			Employer employer = new Employer();
			employer.setAttorneyId(attorney.getAttorneyId());
			employer.setAttorneyName(attorney.getAttorneyName());
			employer.setAttorneyEmail(attorney.getAttorneyEmail());
			employer.setBpr(attorney.getBpr());
			//employer.setAttorneyPhoneNo(attorney.getPhoneNo());
			//employer.setAttorneyFaxNo(attorney.getFaxNo());
			employer.setContactPerson(attorney.getContactPerson());
			employer.setContactEmail(attorney.getContactEmail());
			employer.setAttorneyAddress1(attorney.getAddress1());
			employer.setAttorneyAddress2(attorney.getAddress2());
			employer.setAttorneyCity(attorney.getCity());
			employer.setAttorneyState(attorney.getState());
			employer.setAttorneyZip(attorney.getZip());
			employer.setAttorneyCounty(attorney.getCounty());
			employer.setStateAttorney(attorney.isStateAttorney());
			return employer;
		}
		return null;
	}

	@Override
	public Employee getAttorneyByBPRForEmployee(String bpr) throws ApplicationException {
		AttorneyEntity attorney = dao.getAttorneyByBPR(bpr);
		if (attorney != null) {
			Employee employee = new Employee();
			employee.setAttorneyId(attorney.getAttorneyId());
			employee.setAttorneyName(attorney.getAttorneyName());
			employee.setAttorneyEmail(attorney.getAttorneyEmail());
			employee.setBpr(attorney.getBpr());
			//employee.setAttorneyPhoneNo(attorney.getPhoneNo());
			//employee.setAttorneyFaxNo(attorney.getFaxNo());
			employee.setContactPerson(attorney.getContactPerson());
			employee.setContactEmail(attorney.getContactEmail());
			employee.setAttorneyAddress1(attorney.getAddress1());
			employee.setAttorneyAddress2(attorney.getAddress2());
			employee.setAttorneyCity(attorney.getCity());
			employee.setAttorneyState(attorney.getState());
			employee.setAttorneyZip(attorney.getZip());
			employee.setAttorneyCounty(attorney.getCounty());
			employee.setStateAttorney(attorney.isStateAttorney());
			return employee;
		}
		return null;
	}
	
	public Employer getEmployerByFein(String fein) throws ApplicationException {
		return EmployerMapper.employerMapper(dao.getEmployer(fein));
	}
	
	public Employer getInsuranceByFein(String fein) throws ApplicationException {
		InsuranceEntity insurance = dao.getInsurance(fein);
		if (insurance != null) {
			Employer employer = new Employer();
			//employer.setInsuranceId(insurance.getInsuranceId());
			employer.setInsuranceName(insurance.getInsuranceName());
			//employer.setInsAdjusterName(insurance.getInsAdjusterName());
			//employer.setInsAdjusterEmail(insurance.getInsAdjusterEmail());
			employer.setInsAddress(insurance.getInsAddress());
			employer.setInsCity(insurance.getInsCity());
			employer.setInsState(insurance.getInsState());
			employer.setInsZip(insurance.getInsZip());
			//employer.setInsPhoneNo(insurance.getInsPhoneNo());
			//employer.setInsFaxNo(insurance.getInsFaxNo());
			employer.setInsEmail(insurance.getInsEmail());
			return employer;
		}
		return null;
	}



	@Override
	public List<SIFAttorney> getSIFAttorneys() throws ApplicationException  {
		return SIFAttorneyMapper.mapSIFAttorneyEntities(sifAttorneyDao.getSIFAttorneyList());
	}

	@Override
	public List<Ombudsman> getOmbudsmanList() throws ApplicationException  {
		return OmbudsmanMapper.mapOmbudsmanEntities(sifAttorneyDao.getOmbudsmanList());
	}
	
	
	@Override
	public List<ClaimInjury> getClaimInjuries(String claimId)
			throws ApplicationException {
		return ClaimInjuryMapper.mapClaimInjuryEntities(dao.getClaimInjuries(claimId));
	}

	public List<ClaimInjury> getClaimInjuries(Long claimSourceId, Long claimTargetId)
			throws ApplicationException {
		List<ClaimInjury> claimInjuries =  ClaimInjuryMapper.mapClaimInjuryEntities(dao.getClaimInjuries(claimSourceId.toString()));
		
		for(ClaimInjury clmInj : claimInjuries) {
			clmInj.setClaimId(claimTargetId);
			clmInj.setClaimInjuryId(null);
			
			dao.createOrUpdateClaimInjury(ClaimInjuryMapper.claimInjuryEntityMapper(clmInj));
			
			
		}
		
		List<ClaimInjury> claimTargetInjuries =  ClaimInjuryMapper.mapClaimInjuryEntities(dao.getClaimInjuries(claimTargetId.toString()));

		return claimTargetInjuries;
	}

	
	public List<ClaimEmployerDetail> getClaimEmployerDetails(Long claimSourceId, Long claimTargetId) 
		throws ApplicationException {
		List<ClaimEmployerDetail> clmEmplrDtls = dao.getClaimEmployerDetails(claimSourceId.toString());
		try {
			for(ClaimEmployerDetail clmEmplrDtl : clmEmplrDtls) {
				dao.updateClaimInjuryDetailsRFA(claimSourceId.toString(),claimTargetId.toString(),clmEmplrDtl.getRfaId());
			}
		} catch(ApplicationException ex){
			throw new ApplicationException(ex.getMessage());
		} 
		
		return clmEmplrDtls;
	}
	
	
	@Override
	public Long removeClaimInjury(Long claimInjuryId)
			throws ApplicationException {
		
		return dao.removeClaimInjury(claimInjuryId);
	}

	@Override
	public Boolean moveClaimSummaryAttachmentsAndRFA(Long claimSourceId, Long claimTargetId)
		throws ApplicationException {
		
		Claim claim = getClaim(claimSourceId.toString(), "Edit");
		if(claim.getDocketStatusCode().equalsIgnoreCase("ABIP")) {
			return false;
		}
		Boolean result = false;
		try {
			List<ClaimInjury> claimInjuries = getClaimInjuries(claimSourceId, claimTargetId);
			
			List<ClaimEmployerDetail> clmEmplrDtls = getClaimEmployerDetails(claimSourceId, claimTargetId);
			
			List <ClaimSummary> claimSummaryList = getCreateClaimSummaryList(claimSourceId, claimTargetId);
			
			if(claimInjuries.isEmpty() || clmEmplrDtls.isEmpty() || claimSummaryList.isEmpty()) {
				result =  false;
			} else {
				result = true;
			}
		}catch(ApplicationException ex){
			throw new ApplicationException(ex.getMessage());
		}
		return result;
	}
	
	@Override
	public List<Claim> getClaimsFromDocketNoPbdDate (String docketNo, String pbdRecDate)
			throws ApplicationException {
			
		List<Claim> claimsList =  ClaimsMapper.claimsListMapper(dao.getClaimsFromDocketNoPbdDate(docketNo, pbdRecDate));
		List<Claim> claimsDocketList = new ArrayList<Claim> ();
		for(Claim clm : claimsList) {
			Claim claim = getClaim(clm.getClaimId().toString(), "Edit");
			if(!claim.getDocketStatusCode().equalsIgnoreCase("DKTC"))
				claimsDocketList.add(claim);
		}
		
		return claimsDocketList;
	}
		

	@Override
	public List<ClaimEmployer> loadInjuryDetail(List<ClaimInjury> claimInuries)
			throws ApplicationException {
		return dao.loadInjuryDetail(claimInuries);
	}



	@Override
	public void saveClaimInjuryDetails(String claimId, Long employeeId, Long rfaId,
			List<ClaimEmployer> claimEmployers)
			throws ApplicationException {
		
		try{
			dao.saveClaimInjuryDetails(claimId, employeeId, rfaId, ClaimEmployerMapper.mapClaimEmployers(claimEmployers));	
		}catch(ApplicationException ex){
			throw new ApplicationException(ex.getMessage());
		}catch(Exception e){
			throw new ApplicationException( "Employer/Employee RFA #  already used by other Claim/Mediation. Please remove.",e);
		}
		
		
	}
	
	
	@Override
	public Long removeEmployerDetails(Long rfaId)
			throws ApplicationException {
		
		return dao.removeEmployerDetails(rfaId);
		
	}



	@Override
	public Employee getEmployee(String employeeId) throws ApplicationException {
		return EmployeeMapper.employeeMapper(dao.getEmployee(Long.parseLong(employeeId)));
		
	}



	@Override
	public ClaimEmployerDetail editClaimEmployerDetails(
			ClaimEmployerDetail claimEmployerDetail)
			throws ApplicationException {
		ClaimEmployerDetail ceDetail = dao.getClaimEmployerDetail(claimEmployerDetail);
		if(null != ceDetail){
			claimEmployerDetail.setEmployerId(ceDetail.getEmployerId());
			claimEmployerDetail.setAttorneyId(ceDetail.getAttorneyId());
			claimEmployerDetail.setCarrierid(ceDetail.getCarrierid());
			claimEmployerDetail.setTpaId(ceDetail.getTpaId());
		}
		if(claimEmployerDetail.getEmployerId()!=null){
			claimEmployerDetail.setEmployer(EmployerMapper.employerMapper(dao.getEmployer(claimEmployerDetail)));
			if(claimEmployerDetail.getAttorneyId()!=null){
				EmployerMapper.attorneyMapper(claimEmployerDetail.getEmployer(),dao.getAttorney(claimEmployerDetail));					
			}
			if(claimEmployerDetail.getCarrierid()!=null ){
				EmployerMapper.insuranceMapper(claimEmployerDetail.getEmployer(),dao.getInsurance(claimEmployerDetail));
			}
			if(claimEmployerDetail.getTpaId()!=null ){
				EmployerMapper.tpaMapper(claimEmployerDetail.getEmployer(),dao.getTPA(claimEmployerDetail));
			}
		}
		return claimEmployerDetail;
	}

	@Override
	public List<Petition> getPetitions() throws ApplicationException  {
		return PetitionMapper.mapPetitionEntities(petitionDao.getPetitionList());
	}
	
	@Override
	public List<CourtStatus> getCourtStatus() throws ApplicationException  {
		return CourtStatusMapper.mapCourtStatusEntities(courtStatusDao.getCourtStatusList());
	}

	
	

	

	@Override
	public PartyAdditionalIssuesInclusion createDCNAIParty(PartyAdditionalIssuesInclusion partyAdditionalIssuesInclusion, Long dcnAIId) throws ApplicationException {
		if (dcnAIId >= 0L) {
			PartyAdditionalIssuesInclusion success = new PartyAdditionalIssuesInclusion();
			partyAdditionalIssuesInclusion.setCreateDate(new Date());
			partyAdditionalIssuesInclusion.setLastUpdateDate(new Date());
			
			PartyAdditionalIssuesInclusionEntity savedEntity = dao.createDCNAIParty(PartyAdditionalIssuesInclusionMapper.partyAdditionalIssuesInclusionEntityMapper(partyAdditionalIssuesInclusion), dcnAIId);
			success = PartyAdditionalIssuesInclusionMapper.partyAdditionalIssuesInclusionMapper(savedEntity);
			List<PartyAdditionalIssuesDates> partyAIDatesList = partyAdditionalIssuesInclusion.getPartyAIDates();
			List<PartyAdditionalIssuesDates> partyAIDatesSuccessList = new ArrayList<PartyAdditionalIssuesDates> ();
			 for(PartyAdditionalIssuesDates partyAIDates: partyAIDatesList ){
				 if(null != partyAIDates && null == partyAIDates.getPartyDatesId()){
					 partyAIDates.setPartyId(success.getPartyId());
					 PartyAdditionalIssuesDates successPartyAIDates = createDCNAIPartyDates(partyAIDates, success.getPartyId());
					 partyAIDatesSuccessList.add(successPartyAIDates);
				 } else if(null != partyAIDates && null != partyAIDates.getPartyId()){
					 updateDCNAIPartyDates(partyAIDates);
					 partyAIDatesSuccessList.add(partyAIDates);
				 } 
			 }
			 success.setPartyAIDates(partyAIDatesSuccessList);
			return success;
		} else { 
			log.error("DCNAI Party Id is incorrect");
			PartyAdditionalIssuesInclusion error = new PartyAdditionalIssuesInclusion();
			error.setError(messageUtil.message("claim.dcnai.save.error"));
			return error;
		}
	}
	@Override
	public void updateDCNAIParty(PartyAdditionalIssuesInclusion partyAdditionalIssuesInclusion) throws ApplicationException {
		partyAdditionalIssuesInclusion.setLastUpdateDate(new Date());
		dao.updateDCNAIParty(PartyAdditionalIssuesInclusionMapper.partyAdditionalIssuesInclusionEntityMapper(partyAdditionalIssuesInclusion));
		List<PartyAdditionalIssuesDates> partyAIDatesPreviousList = getDCNAIPartyDatesListByPartyId(partyAdditionalIssuesInclusion.getPartyId());
		List<PartyAdditionalIssuesDates> partyAIDatesRemoveList = new ArrayList<PartyAdditionalIssuesDates> ();
		
		List<PartyAdditionalIssuesDates> partyAIDatesList = partyAdditionalIssuesInclusion.getPartyAIDates();
		List<PartyAdditionalIssuesDates> partyAIDatesSuccessList = new ArrayList<PartyAdditionalIssuesDates> ();
		 for(PartyAdditionalIssuesDates partyAIDates: partyAIDatesList ){
			 
			 if(null != partyAIDates && null == partyAIDates.getPartyDatesId()){
				 partyAIDates.setPartyId(partyAdditionalIssuesInclusion.getPartyId());
				 PartyAdditionalIssuesDates successPartyAIDates = createDCNAIPartyDates(partyAIDates, partyAdditionalIssuesInclusion.getPartyId());
				 partyAIDatesSuccessList.add(successPartyAIDates);
			 } else if(null != partyAIDates && null != partyAIDates.getPartyId()){
				 for(PartyAdditionalIssuesDates pAI: partyAIDatesPreviousList ){
					 if(pAI.getPartyDatesId().equals(partyAIDates.getPartyDatesId())){
						 partyAIDatesRemoveList.add(pAI);
						 break;
					 }
				 }
				 updateDCNAIPartyDates(partyAIDates);
				 partyAIDatesSuccessList.add(partyAIDates);
			 } 
		 }
		 partyAIDatesPreviousList.removeAll(partyAIDatesRemoveList);
		 for(PartyAdditionalIssuesDates pRemoveAI: partyAIDatesPreviousList ){
			 removeDCNAIPartyDates(pRemoveAI.getPartyDatesId());
		 }
		 partyAdditionalIssuesInclusion.setPartyAIDates(partyAIDatesSuccessList);
	}

	@Override
	public List<PartyAdditionalIssuesInclusion> getDCNAIPartyListByDCNAIId(Long dcnAIId) throws ApplicationException {
		List<PartyAdditionalIssuesInclusion> partyAIList = PartyAdditionalIssuesInclusionMapper.partyAdditionalIssuesInclusionListMapper(dao.getDCNAIPartyListByDCNAIId(dcnAIId));
		List<PartyAdditionalIssuesInclusion> partyAISuccessList = new ArrayList<PartyAdditionalIssuesInclusion> ();
		for(PartyAdditionalIssuesInclusion partyAI: partyAIList ){
			partyAI.setPartyAIDates(getDCNAIPartyDatesListByPartyId(partyAI.getPartyId()));
			for(PartyAdditionalIssuesDates aiDate : partyAI.getPartyAIDates()){
				if(null != partyAI.getPartyAIDatesString() && partyAI.getPartyAIDatesString().length() != 0) {
					partyAI.setPartyAIDatesString(partyAI.getPartyAIDatesString() + " , " + aiDate.getPartyAdditionalIssuesDate());
				} else {
					partyAI.setPartyAIDatesString(aiDate.getPartyAdditionalIssuesDate());
				}
				
			}
			partyAISuccessList.add(partyAI);
		}
		
		return partyAISuccessList;
	}
	
	@Override
	public Long removeDCNAIParty(Long partyId) throws ApplicationException {
		Long partyRemoveId = dao.removeDCNAIParty(partyId);
		List<PartyAdditionalIssuesDates> partyDatesRemoveList = getDCNAIPartyDatesListByPartyId(partyId);
		for(PartyAdditionalIssuesDates aiDate : partyDatesRemoveList){
			removeDCNAIPartyDates(aiDate.getPartyDatesId());
		}
		return partyRemoveId;
	}
	
	@Override
	public Long removeDCNAIPartyDates(Long partyDatesId) throws ApplicationException {
		return dao.removeDCNAIPartyDates(partyDatesId);
	}
	
	@Override
	public PartyAdditionalIssuesDates createDCNAIPartyDates(PartyAdditionalIssuesDates partyAdditionalIssuesDates, Long partyId) throws ApplicationException {
		if (partyId >= 0L) {
			PartyAdditionalIssuesDates success = new PartyAdditionalIssuesDates();
			partyAdditionalIssuesDates.setCreateDate(new Date());
			partyAdditionalIssuesDates.setLastUpdateDate(new Date());
			PartyAdditionalIssuesDatesEntity savedEntity = dao.createDCNAIPartyDates(PartyAdditionalIssuesDatesMapper.partyAdditionalIssuesDatesEntityMapper(partyAdditionalIssuesDates), partyId);
			success = PartyAdditionalIssuesDatesMapper.partyAdditionalIssuesDatesMapper(savedEntity);
			return success;
		} else { 
			log.error("Party Id is incorrect");
			PartyAdditionalIssuesDates error = new PartyAdditionalIssuesDates();
			error.setError(messageUtil.message("claim.dcnai.save.error"));
			return error;
		}
	}
	@Override
	public void updateDCNAIPartyDates(PartyAdditionalIssuesDates partyAdditionalIssuesDates) throws ApplicationException {
		partyAdditionalIssuesDates.setLastUpdateDate(new Date());
		dao.updateDCNAIPartyDates(PartyAdditionalIssuesDatesMapper.partyAdditionalIssuesDatesEntityMapper(partyAdditionalIssuesDates));		
	}

	@Override
	public List<PartyAdditionalIssuesDates> getDCNAIPartyDatesListByPartyId(Long partyId) throws ApplicationException {
		return PartyAdditionalIssuesDatesMapper.partyAdditionalIssuesDatesListMapper(dao.getDCNAIPartyDatesListByPartyId(partyId));
	}

	
	@Override
	public byte[] generateClaimReportFromClaimList(List<Claim> claimList) throws ApplicationException {
	
		List<ClaimForCSV> claimCSVList =  ClaimsMapper.claimForCSVListMapper(claimList);
		List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
		JasperPrint jasperPrint = null;
		byte[] bytesreport = null;
		try {

			InputStream f = getClass().getClassLoader().getResourceAsStream("resources/claimReport.jrxml");
			JasperDesign fjasperDesign = JRXmlLoader.load(f);
			
			
			String tnSealImg =  getClass().getClassLoader().getResource("resources/images/TN_seal_tn-small.gif").toString();
			
			jasperPrint = fillJasperClaimReport(claimCSVList, fjasperDesign, tnSealImg);

			byte[] dcnByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
			//claimForCSV.setClaimForCSVbyteArray(dcnByteArray);
	
			jasperPrints.add(jasperPrint);
			
			
	
	//Create new FileOutputStream or you can use Http Servlet Response.getOutputStream() to get Servlet output stream
	// Or if you want bytes create ByteArrayOutputStream
	ByteArrayOutputStream byteArrayOutStream = new ByteArrayOutputStream();

	
	
	bytesreport = exportCombineJasperPrintReport(jasperPrints, byteArrayOutStream);
	
	
		} catch (JRException e) {
			
			//e.printStackTrace();
			 throw new ApplicationException("error while generating claim report");
		}
		
		
		
		
		    return bytesreport;
	}
	
	

	@Override
	public byte[] generateClaimReport(List<ClaimForCSV> claimCSVList) throws ApplicationException {
	
		List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
		JasperPrint jasperPrint = null;
		byte[] bytesreport = null;
		try {

			InputStream f = getClass().getClassLoader().getResourceAsStream("resources/claimReport.jrxml");
			JasperDesign fjasperDesign = JRXmlLoader.load(f);
			
			
			String tnSealImg =  getClass().getClassLoader().getResource("resources/images/TN_seal_tn-small.gif").toString();
			
			jasperPrint = fillJasperClaimReport(claimCSVList, fjasperDesign, tnSealImg);

			byte[] dcnByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
			//claimForCSV.setClaimForCSVbyteArray(dcnByteArray);
	
			jasperPrints.add(jasperPrint);
			
			
	
	//Create new FileOutputStream or you can use Http Servlet Response.getOutputStream() to get Servlet output stream
	// Or if you want bytes create ByteArrayOutputStream
	ByteArrayOutputStream byteArrayOutStream = new ByteArrayOutputStream();

	
	
	bytesreport = exportCombineJasperPrintReport(jasperPrints, byteArrayOutStream);
	
	
		} catch (JRException e) {
			
			//e.printStackTrace();
			 throw new ApplicationException("error while generating claim report");
		}
		
		
		
		
		    return bytesreport;
	}

	
	
	private JasperPrint fillJasperClaimReport(List<ClaimForCSV> claimCSVList,
			JasperDesign fjasperDesign, String tnSealImg) throws JRException {
		JasperReport jasperReport = JasperCompileManager.compileReport(fjasperDesign);

		ClaimForReport claimForReport = new ClaimForReport();
		claimForReport.setClaimCSVList(claimCSVList);


		List<ClaimForReport> dataList = new ArrayList<ClaimForReport>();
		dataList.add(claimForReport);

		
		Map<String, Object> dataParamsMap=new HashMap<String, Object>();
		dataParamsMap.put("tnSealImg" , tnSealImg);
		dataParamsMap.put("claimCSVList" , claimCSVList);

		JRBeanCollectionDataSource beanColDataSource =
			      new JRBeanCollectionDataSource(dataList);
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,dataParamsMap, beanColDataSource);
		return jasperPrint;
		
	}

	@Override
	public Claim generateDCN(Claim claim) throws ApplicationException {
		
		List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
		JasperPrint jasperPrint = null;
		DCNReport dcnReport = loadDCNReportObject(claim);
		
		try {
			//String path = System.getProperty("jboss.server.base.dir");
			//InputStream f = MethodHandles.lookup().lookupClass().getClassLoader().getResourceAsStream("templates/dcn.jrxml");
			//InputStream f = getClass().getClassLoader().getResourceAsStream("templates/dcn.jrxml");
	
			// JasperDesign fjasperDesign = JRXmlLoader.load(f);
			
			//InputStream f = MethodHandles.lookup().lookupClass().getClassLoader().getResourceAsStream("resources/templates/dcn.jrxml");
			InputStream f = getClass().getClassLoader().getResourceAsStream("resources/dcn.jrxml");
			JasperDesign fjasperDesign = JRXmlLoader.load(f);
			
			//URL f = MethodHandles.lookup().lookupClass().getClassLoader().getResource("/templates/dcn.jrxml");
			//URL f = getClass().getClassLoader().getResource("dcn.jrxml");
			//URL tnSealImg =  getClass().getClassLoader().getResource("/templates/TN_seal_tn-small.gif");
			//URL tnSealImg = Thread.currentThread().getContextClassLoader().getResource("/templates/TN_seal_tn-small.gif");
		
			String tnSealImg =  getClass().getClassLoader().getResource("resources/images/TN_seal_tn-small.gif").toString();
			//System.out.println("tnsealImg****"+tnSealImg);
			
			
			//putStream tnSealimgis = MethodHandles.lookup().lookupClass().getClassLoader().getResourceAsStream("/templates/TN_seal_tn-small.gif");
			
			
			
		
			jasperPrint = fillJasperReportreport(dcnReport, fjasperDesign, tnSealImg);

			
			
			byte[] dcnByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
			claim.setDcnbyteArray(dcnByteArray);
	
			jasperPrints.add(jasperPrint);
			if(!dcnReport.getUefSelected()){
			f = getClass().getClassLoader().getResourceAsStream("resources/DCNPage1CoverLetter.jrxml");
			fjasperDesign = JRXmlLoader.load(f);
			//f = MethodHandles.lookup().lookupClass().getClassLoader().getResource("/templates/DCNPage1CoverLetter.jrxml");
			//URL f = getClass().getClassLoader().getResource("dcn.jrxml");
			//f = getClass().getClassLoader().getResource(/templates/DCNPage1CoverLetter.jrxml");
			jasperPrint = fillJasperReportreport(dcnReport, fjasperDesign, tnSealImg);

			jasperPrints.add(jasperPrint);
			}
			if(dcnReport.getUefSelected()){
				
				f = getClass().getClassLoader().getResourceAsStream("resources/DCNPage1UEFCoverLetter.jrxml");
				fjasperDesign = JRXmlLoader.load(f);
				//f = MethodHandles.lookup().lookupClass().getClassLoader().getResource("/templates/DCNPage1UEFCoverLetter.jrxml");
				//f = getClass().getClassLoader().getResource("DCNPage1UEFCoverLetter.jrxml");
				jasperPrint = fillJasperReportreport(dcnReport, fjasperDesign, tnSealImg);
				jasperPrints.add(jasperPrint);
			}
			
			
	
	//Create new FileOutputStream or you can use Http Servlet Response.getOutputStream() to get Servlet output stream
	// Or if you want bytes create ByteArrayOutputStream
	ByteArrayOutputStream byteArrayOutStream = new ByteArrayOutputStream();

	
	
	byte[] bytesreport = exportCombineJasperPrintReport(jasperPrints, byteArrayOutStream);
	
	
	claim.setCombineReport(bytesreport);
		} catch (JRException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			throw new ApplicationException("error while generating dcn report");
		}
		
		
		
		
		    return claim;
	}
	
	private DCNReport loadDCNReportObject(Claim claim)
			throws ApplicationException {
		
		DCNReport dcnReport = new DCNReport();
		dcnReport.setDocketNo(claim.getDocketNo());
		String empName = "";
		String empServiceBy = "";
		String empAttorneyName = "";
		String empAttorneyContactName = "";
		String empAttyServiceBy = "";
		String empAttyContactServiceBy = "";
		String employerName = "";
		String carrierNames = "";
		String first2EmployerName = "";
		String first2CarrierName = "";
		String stateFileNumber = "";
		String rfaNumber = "";
		String additionalstateFileNumber = "";
		String additionalrfaNumber = "";
		String additionalDateOfInjury = "";
		String dateOfInjury = "";
		List<Employer> employers = new ArrayList<Employer>();
		
		String empServiceSentTo = "";
		String empAttorneyServiceSentTo = "";
		String empAttorneyCTServiceSentTo = "";
		  DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		List<ClaimEmployerDetail> claimEmployerDetails = dao.getClaimEmployerDetailsForReport(claim.getClaimId().toString());
		if(null != claim.getEmployee()){
			Employee employee = claim.getEmployee();
			empServiceBy = claim.getEmployee().getServiceBy();
			empAttorneyName = claim.getEmployee().getAttorneyName();
			empAttyServiceBy = claim.getEmployee().getEmpAttyServiceBy();
			empAttyContactServiceBy = claim.getEmployee().getEmpAttyCTServiceBy();
			if(null != claim.getEmployee().getFirstName()){
				empName = claim.getEmployee().getFirstName();
			}else{
				empName = "";
			}
			if(null != claim.getEmployee().getMiddleInit()){
				empName +=   " " + claim.getEmployee().getMiddleInit();
			}else{
				empName += " ";
			}
			if(null != claim.getEmployee().getLastName()){
				empName +=   " " + claim.getEmployee().getLastName();
			}else{
				empName += " ";
			}
			
			//empName = claim.getEmployee().getFirstName() + " " + claim.getEmployee().getMiddleInit() + " " +claim.getEmployee().getLastName();
			empAttorneyContactName = claim.getEmployee().getContactPerson();
			
			if(null != employee.getServiceBy()){
				
				if( employee.getServiceBy().equals("Mail")){
					if(StringUtils.isNotEmpty(employee.getAddress1())){
						empServiceSentTo = employee.getAddress1() + " " ;
					}
					if(StringUtils.isNotEmpty(employee.getAddress2())){
						empServiceSentTo +=   employee.getAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employee.getCity())){
						empServiceSentTo += employee.getCity() + " ";
					}
					if(StringUtils.isNotEmpty(employee.getZip())){
						empServiceSentTo += employee.getZip() + " ";
					}
					if(StringUtils.isNotEmpty(employee.getState())){
						empServiceSentTo += employee.getState() + " ";
					}
					
				}else if(employee.getServiceBy().equals("Fax")){
					empServiceSentTo = employee.getFaxNo();
				}else if(employee.getServiceBy().equals("Email")){
					empServiceSentTo = employee.getEmail();
				}
			}
				if(null != employee.getEmpAttyServiceBy()){
					if( employee.getEmpAttyServiceBy().equals("Mail")){
						if(StringUtils.isNotEmpty(employee.getAttorneyAddress1())){
							empAttorneyServiceSentTo = employee.getAttorneyAddress1() + " ";
						}
						if(StringUtils.isNotEmpty(employee.getAttorneyAddress2())){
							empAttorneyServiceSentTo += employee.getAttorneyAddress2() + " ";
						}
						if(StringUtils.isNotEmpty(employee.getAttorneyCity())){
							empAttorneyServiceSentTo += employee.getAttorneyCity() + " ";
						}
						if(StringUtils.isNotEmpty(employee.getAttorneyZip())){
							empAttorneyServiceSentTo += employee.getAttorneyZip() + " ";
						}
						if(StringUtils.isNotEmpty(employee.getAttorneyState())){
							empAttorneyServiceSentTo += employee.getAttorneyState() + " ";
						}
						
					}else if(employee.getEmpAttyServiceBy().equals("Fax")){
						if(StringUtils.isNotEmpty(employee.getAttorneyFaxNo())){
							empAttorneyServiceSentTo = employee.getAttorneyFaxNo();
						}
					
					}else if(employee.getEmpAttyServiceBy().equals("Email")){
						if(StringUtils.isNotEmpty(employee.getAttorneyEmail())){
							empAttorneyServiceSentTo = employee.getAttorneyEmail();
						}
						
					}
				}
				
				if(null != employee.getEmpAttyCTServiceBy()){
					if(employee.getEmpAttyCTServiceBy().equals("Fax")){
						if(StringUtils.isNotEmpty(employee.getContactFaxNo())){
							empAttorneyCTServiceSentTo = employee.getContactFaxNo();
						}
						
					}else if(employee.getEmpAttyCTServiceBy().equals("Email")){
						if(StringUtils.isNotEmpty(employee.getContactEmail())){
							empAttorneyCTServiceSentTo = employee.getContactEmail();
						}
						
					}
				}
		}
		String employerAttorneyName = "";
		if(CollectionUtils.isNotEmpty(claimEmployerDetails)) {
		
			if(StringUtils.isNotEmpty(claimEmployerDetails.get(0).getEmployerName())){
				first2EmployerName =claimEmployerDetails.get(0).getEmployerName();
			}
			if(StringUtils.isNotEmpty(claimEmployerDetails.get(0).getAttorneyName())){
				employerAttorneyName =claimEmployerDetails.get(0).getAttorneyName();
			}
			if(claimEmployerDetails.size()>1 && StringUtils.isNotEmpty(claimEmployerDetails.get(1).getEmployerName())){
				if(StringUtils.isNotEmpty(first2EmployerName)){
					first2EmployerName += " ,  ";
				}
				first2EmployerName += claimEmployerDetails.get(1).getEmployerName();
			}
			if(claimEmployerDetails.size()>1 && StringUtils.isNotEmpty(claimEmployerDetails.get(1).getAttorneyName())){
				if(StringUtils.isNotEmpty(employerAttorneyName)){
					employerAttorneyName += " ,  ";
				}
				employerAttorneyName += claimEmployerDetails.get(1).getAttorneyName();
			}

			if(StringUtils.isNotEmpty(claimEmployerDetails.get(0).getStateFileNumber())){
				stateFileNumber =claimEmployerDetails.get(0).getStateFileNumber()+ "-"+ claimEmployerDetails.get(0).getStateFileYr();
			}
			if(claimEmployerDetails.size()>1 && StringUtils.isNotEmpty(claimEmployerDetails.get(1).getStateFileNumber())){
				if(StringUtils.isNotEmpty(stateFileNumber)){
					stateFileNumber += " ,  ";
				}
				stateFileNumber += claimEmployerDetails.get(1).getStateFileNumber() + "-"+ claimEmployerDetails.get(1).getStateFileYr();
			}
			if(StringUtils.isNotEmpty(claimEmployerDetails.get(0).getRfaId().toString())){
				rfaNumber =claimEmployerDetails.get(0).getRfaId().toString();
			}
			if(claimEmployerDetails.size()>1 && StringUtils.isNotEmpty(claimEmployerDetails.get(1).getRfaId().toString())){
				if(StringUtils.isNotEmpty(rfaNumber)){
					rfaNumber += " ,  ";
				}
				rfaNumber += claimEmployerDetails.get(1).getRfaId();
			}
			if(StringUtils.isNotEmpty(claimEmployerDetails.get(0).getCarrierName())){
				first2CarrierName =claimEmployerDetails.get(0).getCarrierName();
			}
			if(claimEmployerDetails.size()>1 && StringUtils.isNotEmpty(claimEmployerDetails.get(1).getCarrierName())){
				if(StringUtils.isNotEmpty(first2CarrierName)){
					first2CarrierName += " ,  ";
				}
				first2CarrierName += claimEmployerDetails.get(1).getCarrierName();
			}
			
			if(null != claimEmployerDetails.get(0).getDateOfInjury()){
				dateOfInjury = format.format(claimEmployerDetails.get(0).getDateOfInjury());
			}
			if(claimEmployerDetails.size()>1 && null != claimEmployerDetails.get(1).getDateOfInjury()){
				if(StringUtils.isNotEmpty(dateOfInjury)){
					dateOfInjury += " ,  ";
				}
				dateOfInjury += format.format(claimEmployerDetails.get(1).getDateOfInjury());
			}
			int count = 0;
			Employer employer = null;
			for(ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()){
			
				count += 1;
				/*if(null != claimEmployerDetail && null != claimEmployerDetail.getDateOfInjury()){ 
					if(StringUtils.isNotEmpty(dateOfInjury)){
						dateOfInjury += " ,  ";
					}
				
					dateOfInjury += format.format(claimEmployerDetail.getDateOfInjury());
					
				}*/
				
				if(count>2){
				if(null != claimEmployerDetail){
					
					if(StringUtils.isNotEmpty(claimEmployerDetail.getEmployerName())){
						if(StringUtils.isNotEmpty(employerName)){
							employerName += " ,  ";
						}
						
						employerName += claimEmployerDetail.getEmployerName();
						
					}
					if(StringUtils.isNotEmpty(claimEmployerDetail.getAttorneyName())){
						if(StringUtils.isNotEmpty(employerAttorneyName)){
							employerAttorneyName += " ,  ";
						}
						
						employerAttorneyName += claimEmployerDetail.getAttorneyName();
						
					}
					if(StringUtils.isNotEmpty(claimEmployerDetail.getCarrierName())){
						if(StringUtils.isNotEmpty(carrierNames)){
							carrierNames += " ,  ";
						}
						
						carrierNames += claimEmployerDetail.getCarrierName();
						
					}
					if(StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())){
						if(StringUtils.isNotEmpty(additionalstateFileNumber)){
							additionalstateFileNumber += " ,  ";
						}
						additionalstateFileNumber += claimEmployerDetail.getStateFileNumber() + "-"+ claimEmployerDetail.getStateFileYr();
						
					}
					if(StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())){
						if(StringUtils.isNotEmpty(additionalrfaNumber)){
							additionalrfaNumber += " ,  ";
						}
						additionalrfaNumber += claimEmployerDetail.getRfaId();
						
					}
					if(null != claimEmployerDetail.getDateOfInjury()){
						if(StringUtils.isNotEmpty(additionalDateOfInjury)){
							additionalDateOfInjury += " ,  ";
						}
						
						additionalDateOfInjury += format.format(claimEmployerDetail.getDateOfInjury());
						
					}
					
					
					
				}
				}
				claimEmployerDetail = editClaimEmployerDetails(claimEmployerDetail);
				employers.add(claimEmployerDetail.getEmployer());
		}
		}
		
		dcnReport.setDcnReceivedDate(claim.getDcnRecDate());
		dcnReport.setEmployeeServieSentTo(empServiceSentTo);
		dcnReport.setEmployeeAttorneyServiceSentTo(empAttorneyServiceSentTo);
		dcnReport.setEmployeeAttorneyCTServiceSentTo(empAttorneyCTServiceSentTo);
		dcnReport.setEmployeeAttorneyContactName(empAttorneyContactName);
		dcnReport.setEmployers(employers);
		dcnReport.setAdditionalSFN(additionalstateFileNumber);
		dcnReport.setAdditionalRFANos(additionalrfaNumber);
		dcnReport.setDateOfInjuries(dateOfInjury);
		dcnReport.setAdditionalDateOfInjury(additionalDateOfInjury);
		
		if(claim.getDcnSentOutDate() != null) {
			try {
				dcnReport.setDcnSentOutDateString(new SimpleDateFormat("MM-dd-yyyy").format(new SimpleDateFormat("MM-dd-yyyy hh:mm a").parse(claim.getDcnSentOutDate())));
				dcnReport.setDcnSentOutDate(new SimpleDateFormat("MM-dd-yyyy hh:mm a").parse(claim.getDcnSentOutDate()));
			} catch (java.text.ParseException e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
				 throw new ApplicationException("invalid dcn sent out date");
			}
		} else {
			/*try {
				dcnReport.setDcnSentOutDate(new SimpleDateFormat("MM-dd-yyyy hh:mm a").parse(new SimpleDateFormat("MM-dd-yyyy hh:mm a").format(new Date())));
			} catch (java.text.ParseException e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
			}*/
		}
		
		
		if(claim.getDcnRecDate() != null) {
			try {
				dcnReport.setDcnReceivedDateDate(new SimpleDateFormat("MM-dd-yyyy hh:mm a").parse(claim.getDcnRecDate()));
			} catch (java.text.ParseException e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
				 throw new ApplicationException("invalid dcn received date");
			}
		} else {
			
		}
		
		
		
		User user = adminService.getUser(claim.getMediator(), null);
		String mName = "";
		if(null != claim.getMediator() && null != user){
			if(null != user.getFirstName()){
				mName += user.getFirstName();
			}if(null != user.getLastName()){
				mName += " "+user.getLastName();
			}
		}
		dcnReport.setMediatorName(mName);
		dcnReport.setMediatorPhoneNumber(user.getPhoneNo());
		dcnReport.setRfaNo(rfaNumber);
		dcnReport.setStateFileNumbers(stateFileNumber);
		dcnReport.setEmployerNames(first2EmployerName);
		dcnReport.setEmployerAttorneyNames(employerAttorneyName);
		dcnReport.setCarrierNames(first2CarrierName);
		dcnReport.setAdditionalCarrierNames(carrierNames);
		dcnReport.setEmployeeName(empName);
		dcnReport.setEmployeeAttorneyName(empAttorneyName);
		dcnReport.setEmployeeServiceBy(empServiceBy);
		dcnReport.setEmployeeAttorneyServiceBy(empAttyServiceBy);
		dcnReport.setEmployeeAttyContactServiceBy(empAttyContactServiceBy);
		dcnReport.setAdditionalEmployerNames(employerName);
		
		DCNEntity dcnEntity = dao.getDCNByClaimId(claim.getClaimId());
		//String userId = claim.getMediator();
		//userId = "sujithk";
		//user = adminService.getUser(userId, null);
		//dcnReport.setSignatureImg(user.getSignatureImg());
		
		/*byte[] userSig = user.getSignatureImg();
		byte[] fileContent = null;*/
		//File fi = new File("c://TNComp//main//webapp//img//TN_seal_tn-small.gif");
		/*try {
			 fileContent = Files.readAllBytes(fi.toPath());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}*/
		/*try {
			String str = new String(user.getSignatureImg(), "UTF-8");
			System.out.println("str**********"+str);
		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			//e1.printStackTrace();
		}
		*/
		
		/*byte[] bAvatar = user.getSignatureImg();
		FileOutputStream fos;
		try {
			fos = new FileOutputStream("sujji.png");
			fos.write(bAvatar);
		    fos.close();
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			//e1.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}*/
       
		//dcnReport.setSignatureImg(bAvatar);
		
		 /*String encoded = DatatypeConverter.printBase64Binary(user.getSigImg().getBytes());
		 dcnReport.setSigImgStr("data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAACWCAYAAABkW7XSAAAav0lEQVR4Xu2deZQcxX3Hf1V9zLWzs7va1a7uC5CQMCAE6ELaS7s6LBAYjI1NEh/4eMYOyXNeHJLnK45JyLPjOHZiG2L7cRhssLl1rvZASAKBBEZGIHQhgbQr7TEzO1fPdHfVL68Gm0ewQCuxi6a3fw38o+mu/v0+39KX7uqqXzGggwgQASLgEQLMI3FSmESACBABIMOiTkAEiIBnCJBheUYqCpQIEAEyLOoDRIAIeIYAGZZnpKJAiQARIMOiPkAEiIBnCJBheUYqCpQIEAEyLOoDRIAIeIYAGZZnpKJAiQARIMOiPkAEiIBnCJBheUYqCpQIEAEyLOoDRIAIeIYAGZZnpKJAiQARIMOiPkAEiIBnCJBheUYqCpQIEAEyLOoDRIAIeIYAGZZnpKJAiQARIMOiPkAEiIBnCJBheUYqCpQIEAEyLOoDRIAIeIYAGZZnpKJAiQARIMOiPkAEiIBnCJBheUYqCpQIEAEyLOoDRIAIeIYAGZZnpKJAiQARIMOiPkAEiIBnCJBheUYqCpQIEAEyLOoDRIAIeIYAGZZnpKJAiQARIMMa4T6waCOO3b6c9Y7wbah5IuALAmRYIyjz4rsP3iYZ+4RhhtJiQt2ibVew9AjejpomAqOeABnWCEnc1I6XOIm+p3LHDoQjE88Dbgbv6rqy7FMjdDtqlgj4ggAZ1gjJ3LQJb7AH++914t08MGY8aNHqbZ3L2RXDfbvGjTiPM/gIAuztaGX3DHf71B4RKCUCZFjDqMbSNjzfkDAHGCxBBtPtRN8qIxzlTNMAmdaHOv8KABQYwlIOcIUsWCbTdCaFU8WQ5XkodPfxcXD7njnMHkpYjZuw3j5xZJ11/FA4VDfNYYw9svXGqdcP5Vo6hwh4kQAZ1vtUrXkT3ijs3JcB4bzCQHfYiFaaejgGwDkAShB5izHOQAuEAQDRLeSBAQIwjSkjE7lBsPqOArgOhMZNR+kUjup1E2Z3NbLMe4VWvw5XojXwmLDSunQcCFTWghaKCAu08TTI/z5FpctLlgAZ1hlKs7QN52q2tZZzsxYBuXAswIIFhYHjEBw/HfRgBEBKcPMZcJK9YFTUgh4uA1GwwBnsBy0YASNaCdJ1AYUL0smDHo6Cm00ps+vPTq6asutSljtZeAvvfu3hUM2EK91sUmNGEJxUHILV44HrBgqAlZ0tbOMZpkWXEYGSJkCGdZryLGvDyYXBgbtENrmEByOaHggDD4SAazrYmUGw4z0QrJ0MTDdBwbXTA1Do74bw+BlvGVJhoBvMirFFwwLGwUn1g1FWCShdUA9f0rVROHZ/bmr11Leb1sp1GLBE7mAhfqLOHTyhRabOAS0QKd7DLK8GYAwR4AsdLezO00yLTicCniBAhnUaMtU/nntA0/Q1TnZQL/S/waVwITrtQ2+akxTSde28zA5mjfJqgzFuStcBIewQ2nlmxmqKhoS2LYWwmRGtUm+IxT8TuQxTT17q1TFzZC9UzJ4PUgrEfH7vluvHzlYhzr97/1+Eqyf/j5tOlHEzAFbPQQhPOh+4ZkA+3g2ByjrgZgAlwI2dLey+00iLTiUCniFAhjUEqRa145RAvvB7pukxN5NgerQKpFsAO34cQmOnSuHae5gZuLWzha39f80hsvonrMMiMzDZTvZDZNJMwGDoYRDwDdCgnkkIcIAsAEwX+cxXj637X61i9kKQwoHy8+YBCilEWeTDLJn4D8bYTDt5QgvVTgOUUrpWSjLdlNkje8zM/udBC5dD9fwPgxarXv1ncQwhRzqFCHiBABnWe6jUvBnHuKn4nW42fRXomqZe29TguTIUBsx2UvGHtLG1X+lqZP3v1kxDJ+rcFja6DmOarp6qCh0rzeA7z2/egCvcQmbtiY77ePmsy8DNpSA2exFoXJeubXGRz8Cxjb+EKVffIqXrvsxiZS2YSh2UViZsHX/tzact3QAtGG1tX87avND5KEYicLoEyLBOQmzRNhxr9Gd+rRnmYjef0/PHD3E11hSecE5xvEo6hR5phOdvWc7eGArwxvV23O4/VtnTfi+MX/lZcK3095/51My/e+e1jWutg7JgTR/ctwsqLrgCuKYB49qbp0kpnUJ2UAvHruxsZdvUHzVvdF0nNaCpMbFg7VTQIzEUnF3VtYw9MZS46Bwi4DUCZFhvU6yhE4OQte7RzOC1wBjYyT5mlo8BaVtgDw5AcOwkgcD+qaOV3X46Qtc/mnr22BM/vWzyNX8NTjalBthdnesVm5Yz9Tr41tG03nnezSbncjMITDNATXtgjAOoEbKCdWfXVZEv/unkjz6AWrwCbenYvJA4DsHqCcA0XY1hXdfZwh46nfjoXCLgFQJkWADQsA4ngpv9lptJfBw4j+ihcrWUBpjGAV0hEaTtWtnbnrp2zHfORNjmzXirzFvfzR3dx4zyaghUj0c3n+l88qryZkBkDZtgDRQy/yLs/PlW90FeNu0CAM0AzjlIia/amrH0nXOr5u1EoyKOeSeT5OorY6huqjI5tAUseGoFe/ZM4qRriECpE/C1YTV24EWQs+5gunEJSMmzb7zKuRGE8IQZgAyBSZDCtrYHzLI1G1ew+JmKOW8nhiv6RcpOxzX1xCbsAmhmUKLObsGc9S1mmBWykNNEIQcnnnwQJqz6HMiCBVpZOUqDm12NzD3ZvZvWOzk7cSKU2r8LquY2gR6KQM94FhjqTPkzzYeuIwJni4AvDWvpRpzGson7CsneeUZZhcH1AGiRcjX/CdxUAgLV4yQKp90A4+Pvx6jeLuqS3w3cb5RVfCx7dB/TQ2VgRGKgmWEpQXLONTWNAUC4UjgFnuveD7FzL1XjVqIqpQUevJ6JkxrWBueZxJ5t80PVE8CsHAfCse2nrq0KnK3ORPclAiNNwHeGdcVvjv/CiFbeCK6r5Xr2cxQCQhPOBR4MIwg3x7XATe3L2a+HE3zDWqzjJtzkpuLfdq00L/S+DtFzL3lz/hbjiFLkpOs8wEORSbnDe5YxxkDN21LzqrrWxNQg1kmP5s34Jek4P2YomWoLUNrty3UyrOEUj9oqKQK+MSw15hM5kjiQ6943qWzS+YyHykBNRS/0HQUzVi0gEP5ZZwu7eTjVadyIt4Kb/zxwbQJIoSaaaiKXBqvnEESnXwSikBVsTG3rlmbWoe7b3IaPF/qPrbZOvA7l514M6vWUMVaxuYUNniyuhg24TOO4STp2ccoE0zSsSoDxbk9kw5kbtUUEzgYBXxjWwu0YCqdEv2OlgyKX4mrCZ3jieaCHotLOJB9+6rrq64YL/qJ2nGHahR9zrjcDgA5SMDUlQn11RNcFNZ9KOaVaP2iWj5GZCq1yxwKWUvevfyLzHJNwaerALqics1jN9ZKVg9x8NwNq6MQyzcWUm00xLVhWNCyJcHVnK3tsuPKhdohAKREY9Yal1t/lNZEQ2VRIU2v+dKM4KROY7shg9Irh+qLWsBmXYTb9fT0QvkAthlYLn9VTDxbVRjWJapAFwjuYcJdnDr7I1LSFsukXoLALL3atDs9VXwub29BJH3hB08sqwIiOAaZr+a4ro6H36jBNG5y0nRoos/uOQrBuKpjRMbdvbmX/UEqdjGIhAsNFYFQbVlM7zpDZzDO57oPV4YnnFs1KzW2SjjvYO8UcOxxf0xo249WYSnwHuDaL6Yaayl58lVMLkRkCCid/As3Q155sZffM2YNldcdwMHN4DzfLqyC1bydUzmtFbga/zxj0oBDfS72ygzEzCGVTZgMy/krXqkBxLeG7HU2b8T9TL++4RY15BapqARGf6boqunC4Ogi1QwRKicCoNaxlbfihfN+xpzOv7Y6oJw9V1UCZBDMCVsdKUxWnOvMDkdc/nvoRZ9qNomBF0odf0srPmVucu6VKvACCEMJZ7/LA17euYC++/UZLHuj9pVle9ZfdbXfx6PQLIXXgeai8uBn1SEzVey9Xc6+cfBZCNZPU611LZytrf69AVZ6IqO7B1AcEYMzuWEED72cuLl1ZygRGrWE1PJbutJO9DVb3QSifeVnRTKRbyNk1seqnFzHrTEVZ+mjye0ag7CvSdXSRz6jBKejpuAcmr75Zrfnr42Xl3+hcxu54r/YbHss+bSe65xf6jjH1yhgaNw2MWA3Gn9/MahasVgPtIBwHTG6MOdW0iuKM95i0pW0Vlw9xM4iWy87dvoodPNMc6ToiUKoERq1hNa7L9+aPH67Jvv5KcQ2gEauB3PTayLsVxXtPgRBZ02a4GVzndqbrIdfKMe2t9csoZT77rFYW+0L7MrZ7qELXPxTvcTLxOmdwAJKv7IDJa24Gq+8NyBx4AWoWXgluPgcsGL2mazl75FRtNq1zEk66vyL7xl4onzUfmBn6Wmcr+/dTXUe/EwGvERi1hrX04XjcTcUrLTXnafqFoIWi6ETNMVuXsMRQRWrswGanr/ejmhFYw3StBhG1olGpBcmIKJ18nEUin+xsOv0Kn8vacK6TS+9643c/YNULrizGmD22vziuVXP5StCjVWp21U2dLewXp4q3cSP+PL5zw2fUGFaodgqgZuzesqb8olNdR78TAa8RGLWG1bjW6nPTiepc9wEwq+pAj1QA1tVUncqw6tfjZboO35Su2wQodDeX1tP7djL15MIDQbWkBhFRSMa/29XCvvV+BF/6294XrRNHLlQlkyvmLAZECZlDuyEy+XzgRkCZ7DfbW9k/n+oezZtxCThuV2r/Ll6sQhqMiPZWrp/qOvqdCHiNwKg1rCvuO5px0vGIqs6pqnuqKQY8VJYBKXJMD+xlAM9JDoMc4A8AEBSWdTU3zasY0wIAyISdZ+g6ql4xvHb/v8E5n71NlQd1QDdv62hh3x4OoRs6sVoO9B3NHt0XCI87B9x8GgZf2g7BcdMgWDNJhsZNXdG+7NS1rVSVCZ53BqVrm2q6BDcMdCRr2LKcbRmOOKkNIlAqBEalYamiee7xozknnTRUJQM9XA5aJFYczFb/IGOqHAuqKQ52sq84qdOMVSuTKtZUL772qYmeqkK6ENLNJbN6ec11HS3QpqYrDKd4DZ14DqYyu4WVMkQ+p6f374JA9SQZrJvy4rYbJl4y1Hs1ri90M8bHqac0rpsq9Ac7WtnHhno9nUcEvEBg1BoWxgfybi5drIDgZBIQqp0KbjYJiT9sLb5+qfpRWjgKPZvvBbOyDipmL1AF8N6ss45YLJ6HanJCLv1YrVvx0ZFc7qKekJgDt2I+1wScoWaGfpOsgjt2XcqcoXai5jZ8BIVYIwpZNYNfxX6sY6UxcajX03kfDIHmzaiemjd8MHcbfXcZlYalZKp/JNkHiNVqfKhYL2rcDMgceRmcwT4om3ERcDNU3Msv+dJTaqyoOM6ldrLhRkA5FkghdmNQX/Ze5Y9LqTuomfaaKzZK4XBumAAS7PYV6vWWjlIg0NSGX+YItyDA/vZWtqoUYvJiDKPWsJo3Y6N17NB6NzcYUEXz1CC2XhYDN5NUX/nQjFUX9w0sxI+jdGy1r19e2vmnZaj8ni3L2V1eFLNxbT6RT56o0NR8LCMoeax6Xlcr+70Xc/FqzE0bcVHHcrZdxa9WWnAJtwCA2vH7R5LDDzuaaX7c+9F21BqWgqIK9DEXvurm0jPNSDSHAHkAGBAIW6ULhwwdFiADYQfhwa1L2L73A7IUrq1vw8/JeM/P+p9dz8YuvQ5ZuPzrXS3su6UQ22iNobhXZABugGzmRsaN+dmje/OBqvHPmBU1GgM4VzL4YUcL+/Fozf+DzmtUG9YHDbMU7te03nZyPa/p4bqpgBKSnasDlaUQ12iLoaETZ4l4/FtGuPwaxpguhcvV2CcDqVZJCd0MXdXWytaNtrzPdj5kWGdbgWG+f8Pj2acBYEFxobduIEdYTX9xhg/yorU4xXRS/42AzdwIBoHz4q7f6uus2i8SC1bKShz75I5PzyazGj7sb7VEhjUCUM9mk82b8ToQ8oHc8cMMbQuMyloXa6vHnmrC7NmM2Qv3XrQRx+q5xG+Flbk8f/xIIHrOXPU/hOJOReg6FgK0My1wLwbgoXerwe+FPEs9RjKsUlfoDOJreDzbmz2yp8ZOnIDYnMVq89fezlWBccCYel+h4zQJLHk4frsRiv6tm0sbanOQ1KvPQfXlKwp2Ot6pjRn3jSeXsedOs0k6/QwJkGGdIbhSvqxxA14EdnbX4P6dWsXsxaDmdrl5a/+WNdGZpRx3qcW2eCtGjUFrN9fMKcXyPSiAcS7dXOZhI1pxc/sydqLUYh7t8ZBhjVKFlz4U/1c9FP17UbC42v5LzdAXBev3XVdGhjx7fpSiGVJajW34GSbcn6BwzWK9fK4hCmFJTa/vamU7h9QInTTsBMiwhh1p6TRY/1h2DzeM2Viw1DpKtTQJ3Vy67cmrY8tLJ8rSimR+J04MplIPoZRzNTOoF8epGJfCzu8ulrKm46wSIMM6q/hH/ubNG9xBlKJcrZt07TyITBJZMLTPra2a+34KGY585B/sHZZswRrWN/CgdN1FVvcBI3rORWryrVr14IBu/E1HC/vJBxsR3e1kBMiwfNAvGtfljzGujXOSfaz36UdhfMunkBmmQLfwomChf9yyim3yAYaTpnj5DhwT6rfu0Li52snETenkIbGrHWqbbrAdK/NbfcyYv6KvfqXTO8iwSkeLEY1kyW96fqKHY5/P9RzgkYmzAFSlingPONlBGayZPMBDZTf5aXuwpW34IS2f+SnTg/MBpfZmUUYJastvdOz2QLD8S5uWs9dGVBRq/LQJkGGdNjLvXtC0DmegyG5nulnjWlmW7z0MhYHuYlllIxyTiGJv75TA3OHYTajUKKmKGCCgAa3ctegWVumhaK10be3NAXVdfQKUbj71Kg9W3tD5jo1DSi0XP8dDhuUz9dWmFcfDqR/oWvDTIp+NpPe/wCovXKo+1/+xtA4IwbRrnlzOHvciGrVprpGBFg1hAddglptNT+dcHwcajzmDA1rm9T16xayFoAo7qg0jgTEhnMIhCEW+/OQQiiV6kcloipkMazSpeZq5LPzVG7cEYtXf4ZxHULic6SaopSaMcxSF3LMBPbzqVLv2nOYth/30K9pwss6gxe3rvloPR+byQHgsSNSAc6YOtVfanw4nE4f0od1YccFiV2YzB/XKml/ZAHdvbWGvD3tg1OCIECDDGhGs3mm0WG1A5Lo0M3i5qqXFgBeXnNjpBKKdE9wM7dDLqx5hDHZJDt2aACtfgPTW1UPfzGM4aczbiUY0CddDJvNpbpqXAtcihWQvzx7ew2NzFqpqq8WqscUnxj/2boYgXdfOYz77qhmrvtPV4f6uBhgc7uqxw5kntXVyAmRY1DOKBOo34Q06wD2IkotciqnKA33bH4W6ho8B002pykur3TdQCumk+nIo3LwRqUwyTR9kRvhV5PCS0GCr48DeQABSw/llbd5ODEfjcD1Y2S9qZmAuAugoJUfpgipWqIo0Jl56CmoXf0RK6QqUIosSE1w3DzHD2I0A23IMtu6gmeme7+1kWJ6XcPgSmLMHzerXrJ9rmnaNk06GnME+rjZ5VV/QNCOgqhEU/3OtNCT/sAXGzGtVjzKg5nipyZXqKxtKdPOJ42lN1we0QMgBpgWBaybj3FDj2mrUCKVwUDgZdG2Hm6EI0/QAMl1wXevjut4DAlKuY3GRTkzXQtEZWig8BlzBkYF6zytuKKKqIxTf+BzHFVZ2j1Ze9aBAuGdgIpzYMxtcWjc5fP2ilFoiwyolNUoolvpNeI1MxT9phKMrGefB4qYcUqj+wlRtfKvnMJRNuwBQORBXVQs4qNdJRBeElYPky9ug6uImZWRFQ1PGVtzUQ9WMYgBuLg2DrzwDlRc1vGl6XJkeK7an/lWVYZN7n4HKC+uLv3E17aD4msfUKVLa+X4einwPONzf0cyOlRA6CmUECZBhjSDc0dC02oGIF+BC5NDAOIxlslihDvOJ3slGODKXGYEZnGtq4IiBkChRcjcdh+yRlyE2Z1Fx96HitIHiV0ip/Kp4qDr76QMvQOXFDUWjU6b2p9+UcdmDfTDw3AYY1/gJKVFIQFUtFk9wM7TWcuG/tq+iUsOjoX+dbg5kWKdLjM7/MwLzn8HyUBIWgQ4zuYBqzkEgQpko5KoBYAZKUQecBxhghuuBfqYb3U4+k9DNsgxw0MApzEKJM5FBRBXaR1dkhZ1/LRCreQ4RNjIN+oUGh7oamSpxTYePCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI0AGZbXFKN4iYCPCZBh+Vh8Sp0IeI3A/wEflR0t+p7uLQAAAABJRU5ErkJggg==");
		// dcnReport.setSigImgStr("data:image/png;base64,"+user.getSigImg());
		byte[] blobAsBytes = null;
	

	  //release th
		ImageIcon n = new ImageIcon((byte[])user.getSigImgByte());
		
		
		BufferedImage bi = new BufferedImage(100,200, BufferedImage.TYPE_INT_ARGB);
		
		Graphics g = bi.createGraphics();
		g.drawImage(n.getImage(), 0, 0, bi.getWidth(), bi.getHeight(), null);
		g.setColor(Color.BLUE);
		ImageIcon n1 = new ImageIcon(bi);
		
		  dcnReport.setSigImage(n1.getImage());*/
		  
		/*ImageIcon n = new ImageIcon(user.getSignatureImg());
		
		
		BufferedImage bi = new BufferedImage(100,200, BufferedImage.TYPE_INT_ARGB);
		
		Graphics g = bi.createGraphics();
		g.drawImage(n.getImage(), 0, 0, bi.getWidth(), bi.getHeight(), null);
		g.setColor(Color.BLUE);
		ImageIcon n1 = new ImageIcon(bi);
		
		dcnReport.setSigImage(n1.getImage()); */
		
		  
		/* BufferedImage buffered = toBufferedImage(n.getImage());*/
			
		//ImageIcon n = new ImageIcon((byte[])user.getSigImgByte());
		/* n.getImageObserver().imageUpdate(n..getImage(), ImageObserver.ERROR, 1, 1, 10, 10);
		 BufferedImage buffered = (BufferedImage)n.getImage();
		System.out.println("signature height****"+buffered.getHeight());
		System.out.println("signature weight****"+buffered.getWidth());*/
		
		/*encoded = DatatypeConverter.printBase64Binary(userSig);
			
		 String decoded = new String(DatatypeConverter.parseBase64Binary(encoded));
		 
		*/
		 Font font = new Font("SansSerif", Font.ITALIC, 35);
		//dcnReport.setSigImage(readImage(userSig));
			/*int blobLength;
			try {
				blobLength = (int) dcnReport.getSignatureImg().length();
				byte[] blobAsBytes = dcnReport.getSignatureImg().getBytes(1, blobLength);

				
				dcnReport.getSignatureImg().free();
				user.setSigImgByte(blobAsBytes);
			} catch (SQLException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}  */
		 /*ByteArrayInputStream bis = new ByteArrayInputStream(user.getSigImgByte());
		    Iterator<?> readers = ImageIO.getImageReadersByFormatName("jpeg"); //if jpg

		    //ImageIO is a class containing static methods for locating ImageReaders
		    //and ImageWriters, and performing simple encoding and decoding. 
		    ImageReader reader = (ImageReader) readers.next();
		    Object source = bis; 
		    ImageInputStream iis;
			try {
				iis = ImageIO.createImageInputStream(source);
				   reader.setInput(iis, true);
				   ImageReadParam param = reader.getDefaultReadParam();

				    Image image = reader.read(0, param);
				   // dcnReport.setSigImage(image);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
			} 
		 
			*/
		// dcnReport.setSigImage(textToImage(dcnReport.getSigImgStr(),font,20));
	
		//dcnReport.setSigImg(user.getSigImgByte());
		 if(null != dcnEntity.getAverageWeeklyWage()) {
			 dcnReport.setAverageWeeklyWage(String.format("%.02f",dcnEntity.getAverageWeeklyWage()));
		 }
		dcnReport.setBodyPartInjured(dcnEntity.getBodyPartInjured());
		if(null != dcnEntity.getCompensationRate()) {
			dcnReport.setCompensationRate(String.format("%.02f",dcnEntity.getCompensationRate()));
		}
		dcnReport.setDcnId(dcnEntity.getDcnId());
		dcnReport.setDcnTempMedicalBenefits(dcnEntity.getDcnTempMedicalBenefit());
		dcnReport.setDcnPermMedicalBenefits(dcnEntity.getDcnPermMedicalBenefit());
		dcnReport.setDefenses(dcnEntity.getDefenses());
		dcnReport.setDefensesAdditionalSheets(dcnEntity.getDefensesAdditionalSheets());
		if(null != dcnEntity.getDefensesAdditionalSheetsNumber()){
			dcnReport.setDefensesAdditionalSheetsNumber(dcnEntity.getDefensesAdditionalSheetsNumber());
		}else{
			dcnReport.setDefensesAdditionalSheetsNumber(0);
		}
		
		dcnReport.setDisputedIssueJurisdication(dcnEntity.getDisputedIssueJurisdication());
		dcnReport.setDisputedIssuePermDisblBenefits(dcnEntity.getDisputedIssuePermDisblBenefits());
		dcnReport.setDisputedIssueCompensability(dcnEntity.getDisputedIssueCompensability());
		dcnReport.setDisputedIssueMedicalBenefits(dcnEntity.getDisputedIssueMedicalBenefits());
		dcnReport.setDisputedIssueOther(dcnEntity.getDisputedIssueOther());
		if(null != dcnEntity.getDisputedIssueOtherPageNumber()){
			dcnReport.setDisputedIssueOtherPageNumber(dcnEntity.getDisputedIssueOtherPageNumber());
		}else{
			dcnReport.setDisputedIssueOtherPageNumber(0);
		}
		
		dcnReport.setDisputedIssueTempDisblBenefits(dcnEntity.getDisputedIssueTempDisblBenefits());
		dcnReport.setMedicalRecordsExchanged(dcnEntity.getMedicalRecordsExchanged());
		dcnReport.setWageStatementFiled(dcnEntity.getWageStatementFiled());
		dcnReport.setUefSelected(dcnEntity.getUefClaimant());
		
		String sifAttorneyName = "";
		String sfaServiceSentTo = "";
		List<SIFAttorney> sifAttornies = getSIFAttorneys();
		for(SIFAttorney sifAttorney: sifAttornies){
			
			if(StringUtils.isNotEmpty(claim.getSifAttyId()) && claim.getSifAttyId().equals(sifAttorney.getSifAttorneyId())){
				sifAttorneyName = sifAttorney.getFirstName() + " "+ sifAttorney.getLastName();
				sfaServiceSentTo = sifAttorney.getEmail();
				break;
			}
		}
		dcnReport.setSecondInjuryFundAttorney(sifAttorneyName);
		dcnReport.setSfaServiceSentTo(sfaServiceSentTo);
		
		String ombudsmanName = "";
		String ombudsmanServiceSentTo = "";
		List<Ombudsman> ombudsmanList = getOmbudsmanList();
		for(Ombudsman ombudsman: ombudsmanList){
			
			if(StringUtils.isNotEmpty(claim.getOmbudsmanId()) && claim.getOmbudsmanId().equals(ombudsman.getOmbudsmanId())){
				ombudsmanName = ombudsman.getOmbudsmanFirstName() + " "+ ombudsman.getOmbudsmanLastName();
				ombudsmanServiceSentTo = ombudsman.getOmbudsmanEmail();
				break;
			}
		}
		
		dcnReport.setOmbudsman(ombudsmanName);
		dcnReport.setOmbudsmanServiceSentTo(ombudsmanServiceSentTo);
		String courtClerkEmail = dcnReport.getCourtClerkEmail();
		String cWCClaimsWebpage = dcnReport.getcWCClaimsWebpage();
		dcnReport.setCourtClerkEmail(courtClerkEmail);
		dcnReport.setcWCClaimsWebpage(cWCClaimsWebpage);
		
		return dcnReport;
	}
	
	
	
	private JasperPrint fillJasperReport(DCNReport dcnReport, String reportName, String tnSealImg)
			throws JRException {
		
	
		JasperReport jasperReport = JasperCompileManager.compileReport(reportName);

		List<DCNReport> dataList = new ArrayList<DCNReport>();
		dataList.add(dcnReport);

		Map<String, Object> dataParamsMap=new HashMap<String, Object>();
		dataParamsMap.put("tnSealImg" , tnSealImg);

		JRBeanCollectionDataSource beanColDataSource =
			      new JRBeanCollectionDataSource(dataList);
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,dataParamsMap, beanColDataSource);
		return jasperPrint;
	}
	
	private JasperPrint fillJasperReportreport(DCNReport dcnReport, JasperDesign reportName, String tnSealImg)
			throws JRException {
		
	
		JasperReport jasperReport = JasperCompileManager.compileReport(reportName);

		List<DCNReport> dataList = new ArrayList<DCNReport>();
		dataList.add(dcnReport);

		Map<String, Object> dataParamsMap=new HashMap<String, Object>();
		dataParamsMap.put("tnSealImg" , tnSealImg);

		JRBeanCollectionDataSource beanColDataSource =
			      new JRBeanCollectionDataSource(dataList);
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,dataParamsMap, beanColDataSource);
		return jasperPrint;
	}
	
	
	public byte[] exportCombineJasperPrintReport(List<JasperPrint> jasperPrints,
			ByteArrayOutputStream byteArrayOutStream) throws JRException {
		JRPdfExporter exporter = new JRPdfExporter();
		
		//exporter.setParameter(JRExporterParameter.JASPER_PRINT_LIST, jasperPrints);
		//exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, byteArrayOutStream);
		
		
		exporter.setExporterInput(SimpleExporterInput.getInstance(jasperPrints));
		exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(byteArrayOutStream));
		
		
		
		exporter.exportReport();
		byte[] bytesreport = byteArrayOutStream.toByteArray();
		return bytesreport;
	}
	

	private static final HashMap<RenderingHints.Key, Object> RenderingProperties = new HashMap<>();

	static{
	    RenderingProperties.put(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
	    RenderingProperties.put(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
	    RenderingProperties.put(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
	}

	public static BufferedImage textToImage(String Text, Font f, float Size){
	    //Derives font to new specified size, can be removed if not necessary.
	    f = f.deriveFont(Size);

	    FontRenderContext frc = new FontRenderContext(null, true, true);

	    //Calculate size of buffered image.
	    LineMetrics lm = f.getLineMetrics(Text, frc);

	    Rectangle2D r2d = f.getStringBounds(Text, frc);

	    BufferedImage img = new BufferedImage((int)Math.ceil(r2d.getWidth()), (int)Math.ceil(r2d.getHeight()), BufferedImage.TYPE_INT_ARGB);

	    Graphics2D g2d = img.createGraphics();

	    g2d.setRenderingHints(RenderingProperties);

	    g2d.setBackground(Color.WHITE);
	    g2d.setColor(Color.BLACK);

	    g2d.clearRect(0, 0, img.getWidth(), img.getHeight());

	    g2d.setFont(f);

	    g2d.drawString(Text, 0, lm.getAscent());

	    g2d.dispose();

	    return img;
	}



	@Override
	public List<ScheduleNotification> getScheduleNotifications(Claim claim)
			throws ApplicationException {
		List<ScheduleNotification> scheduleNotifications = new ArrayList<ScheduleNotification>();
		ScheduleNotification scheduleNotification = new ScheduleNotification();
		
		
		Employee employee = claim.getEmployee();
		String employeeName = "";
		if(null != employee.getFirstName()){
			employeeName = employee.getFirstName();
		}else{
			employeeName = "";
		}
		if(null != employee.getMiddleInit()){
			employeeName +=   " " + employee.getMiddleInit();
		}else{
			employeeName += " ";
		}
		if(null != employee.getLastName()){
			employeeName +=   " " + employee.getLastName();
		}else{
			employeeName += " ";
		}
		//String employeeName = employee.getFirstName() + " " + employee.getMiddleInit() + " " + employee.getLastName() ;
		if(null != employeeName && "" != employeeName && null != employee.getServiceBy()) {
			
		scheduleNotification.setName(employeeName);
		scheduleNotification.setRole("Employee");
		if(employee.getEmployeeId() != null){
			scheduleNotification.setId(employee.getEmployeeId().toString());

		}
		scheduleNotification.setServiceBy(employee.getServiceBy());
		String empServiceSentTo = "";
		if(StringUtils.isNotEmpty(employee.getEmail())){
			scheduleNotification.setIsEmailAvailable(true);
		}
		if(null != scheduleNotification.getServiceBy()){
			
			if( scheduleNotification.getServiceBy().equals("Mail")){
				if(StringUtils.isNotEmpty(employee.getAddress1())){
					empServiceSentTo = employee.getAddress1() + " " ;
				}
				if(StringUtils.isNotEmpty(employee.getAddress2())){
					empServiceSentTo +=   employee.getAddress2() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getCity())){
					empServiceSentTo += employee.getCity() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getState())){
					empServiceSentTo += employee.getState() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getZip())){
					empServiceSentTo += employee.getZip() + " ";
				}
				
				
			}else if(scheduleNotification.getServiceBy().equals("Fax")){
				empServiceSentTo = employee.getFaxNo();
			}else if(scheduleNotification.getServiceBy().equals("Email")){
				empServiceSentTo = employee.getEmail();
			}
		}
		scheduleNotification.setServiceBySentTo(empServiceSentTo);
		
		scheduleNotifications.add(scheduleNotification);
		}
		scheduleNotification = new ScheduleNotification();
		
		
		
		if(null != employee.getAttorneyId()){
			String empAttorneyName = employee.getAttorneyName();
			if(null != empAttorneyName && "" != empAttorneyName && null != employee.getEmpAttyServiceBy()) {

			scheduleNotification.setName(empAttorneyName);
			
		scheduleNotification.setRole("Employee Attorney");
		
			scheduleNotification.setId(employee.getAttorneyId().toString());
		
		
		scheduleNotification.setServiceBy(employee.getEmpAttyServiceBy());
		String empAttorneyServiceSentTo = "";
		if(StringUtils.isNotEmpty(employee.getAttorneyEmail())){
			scheduleNotification.setIsEmailAvailable(true);
		}
		if(null != scheduleNotification.getServiceBy()){
			if( scheduleNotification.getServiceBy().equals("Mail")){
				if(StringUtils.isNotEmpty(employee.getAttorneyAddress1())){
					empAttorneyServiceSentTo = employee.getAttorneyAddress1() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyAddress2())){
					empAttorneyServiceSentTo += employee.getAttorneyAddress2() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyCity())){
					empAttorneyServiceSentTo += employee.getAttorneyCity() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyState())){
					empAttorneyServiceSentTo += employee.getAttorneyState() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyZip())){
					empAttorneyServiceSentTo += employee.getAttorneyZip() + " ";
				}
				
				
			}else if(scheduleNotification.getServiceBy().equals("Fax")){
				if(StringUtils.isNotEmpty(employee.getAttorneyFaxNo())){
					empAttorneyServiceSentTo = employee.getAttorneyFaxNo();
				}
			
			}else if(scheduleNotification.getServiceBy().equals("Email")){
				if(StringUtils.isNotEmpty(employee.getAttorneyEmail())){
					empAttorneyServiceSentTo = employee.getAttorneyEmail();
				}
				
			}
		}
		scheduleNotification.setServiceBySentTo(empAttorneyServiceSentTo);
		
		scheduleNotifications.add(scheduleNotification);
			}
		scheduleNotification = new ScheduleNotification();
		
		
		String empAttorneyContactName = employee.getContactPerson();
		if(null != empAttorneyContactName && "" != empAttorneyContactName && null != employee.getEmpAttyCTServiceBy()) {

		scheduleNotification.setName(empAttorneyContactName);
		scheduleNotification.setRole("Employee Attorney Contact");
		if(StringUtils.isNotEmpty(employee.getContactEmail())){
			scheduleNotification.setIsEmailAvailable(true);
		}
		scheduleNotification.setId("EACT"+employee.getAttorneyId());
		scheduleNotification.setServiceBy(employee.getEmpAttyCTServiceBy());
		String empAttorneyCTServiceSentTo = "";
		if(null != scheduleNotification.getServiceBy()){
		if(scheduleNotification.getServiceBy().equals("Fax")){
				if(StringUtils.isNotEmpty(employee.getContactFaxNo())){
					empAttorneyCTServiceSentTo = employee.getContactFaxNo();
				}
			
			}else if(scheduleNotification.getServiceBy().equals("Email")){
				if(StringUtils.isNotEmpty(employee.getContactEmail())){
					empAttorneyCTServiceSentTo = employee.getContactEmail();
				}
				
			}
		}
		scheduleNotification.setServiceBySentTo(empAttorneyCTServiceSentTo);
		
		scheduleNotifications.add(scheduleNotification);
		}
		}
		
		
		List<SIFAttorney> sifAttorneys = getSIFAttorneys();
		SIFAttorney sifAttorney = null;
		if(null != claim.getSifAttyId()) {
			for(SIFAttorney sifAtty : sifAttorneys ){
				if(sifAtty.getSifAttorneyId().equalsIgnoreCase(claim.getSifAttyId())) {
					sifAttorney = sifAtty;
					break;
				}
			}
		}
			
		if(sifAttorney != null) {
			String sifName = sifAttorney.getFirstName() + " " + sifAttorney.getLastName();
			if(null != sifName && "" != sifName) {

			scheduleNotification = new ScheduleNotification();
			scheduleNotification.setName(sifName);
			scheduleNotification.setRole("Subsequent Injury Fund Attorney");
			scheduleNotification.setId("SIF"+claim.getSifAttyId());
			scheduleNotification.setServiceBy("Email");
			if(StringUtils.isNotEmpty(sifAttorney.getEmail())){
				scheduleNotification.setIsEmailAvailable(true);
			}
			String sifServiceSentTo = "";
			if(null != scheduleNotification.getServiceBy()){
			
					if(StringUtils.isNotEmpty(sifAttorney.getEmail())){
						sifServiceSentTo = sifAttorney.getEmail();
					}
					
				
			}
			scheduleNotification.setServiceBySentTo(sifServiceSentTo);
			
			scheduleNotifications.add(scheduleNotification);
			}
		}
		
		
		List<Ombudsman> ombudsmanList = getOmbudsmanList();
		Ombudsman ombudsman = null;
		if(null != claim.getOmbudsmanId()) {
			for(Ombudsman ombuds : ombudsmanList ){
				if(ombuds.getOmbudsmanId().equalsIgnoreCase(claim.getOmbudsmanId())) {
					ombudsman = ombuds;
					break;
				}
			}
		}
			
		if(ombudsman != null) {
			String ombudsmanName = ombudsman.getOmbudsmanFirstName() + " " + ombudsman.getOmbudsmanLastName();
			if(null != ombudsmanName && "" != ombudsmanName) {

			scheduleNotification = new ScheduleNotification();
			scheduleNotification.setName(ombudsmanName);
			scheduleNotification.setRole("Ombudsman");
			scheduleNotification.setId("Ombuds"+claim.getOmbudsmanId());
			scheduleNotification.setServiceBy("Email");
			if(StringUtils.isNotEmpty(ombudsman.getOmbudsmanEmail())){
				scheduleNotification.setIsEmailAvailable(true);
			}
			String ombudsmanServiceSentTo = "";
			if(null != scheduleNotification.getServiceBy()){
			
					if(StringUtils.isNotEmpty(ombudsman.getOmbudsmanEmail())){
						ombudsmanServiceSentTo = ombudsman.getOmbudsmanEmail();
					}
					
				
			}
			scheduleNotification.setServiceBySentTo(ombudsmanServiceSentTo);
			
			scheduleNotifications.add(scheduleNotification);
			}
		}
		
		
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			scheduleNotification = new ScheduleNotification();
			
			
			String employerName = employer.getEmployerName();
			if(null != employerName && "" != employerName && null != employer.getEmplServiceBy()) {

			scheduleNotification.setName(employerName);
			scheduleNotification.setRole("Employer");
			scheduleNotification.setId(employer.getEmployerId().toString());
			scheduleNotification.setServiceBy(employer.getEmplServiceBy());
			String emplServiceBySentTo = "";
			if(StringUtils.isNotEmpty(employer.getEmail())){
				scheduleNotification.setIsEmailAvailable(true);
			}
			if(null != scheduleNotification.getServiceBy() ){
				
				if( scheduleNotification.getServiceBy().equals("Mail")){
					if(StringUtils.isNotEmpty(employer.getAddress())){
						emplServiceBySentTo = employer.getAddress() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAddress2())){
						emplServiceBySentTo += employer.getAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getCity())){
						emplServiceBySentTo += employer.getCity() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getState())){
						emplServiceBySentTo += employer.getState() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getEmplZip())){
						emplServiceBySentTo += employer.getEmplZip() + " ";
					}
					
				}else if(scheduleNotification.getServiceBy().equals("Fax")){
					emplServiceBySentTo = employer.getEmpFaxNo();
				}else if(scheduleNotification.getServiceBy().equals("Email")){
					emplServiceBySentTo = employer.getEmail();
				}
			}
			scheduleNotification.setServiceBySentTo(emplServiceBySentTo);
			
			scheduleNotifications.add(scheduleNotification);
			}
		}	
		
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			if(null != employer.getAttorneyId() && 0 != employer.getAttorneyId()){
			scheduleNotification = new ScheduleNotification();
			
			
			String employerAttorneyName = employer.getAttorneyName();
			if(null != employerAttorneyName && "" != employerAttorneyName && null != employer.getAttorneyServiceBy()) {

			scheduleNotification.setName(employerAttorneyName);
			scheduleNotification.setRole("Employer Attorney");
			scheduleNotification.setId(employer.getAttorneyId().toString());
			if(StringUtils.isNotEmpty(employer.getAttorneyEmail())){
				scheduleNotification.setIsEmailAvailable(true);
			}
			scheduleNotification.setServiceBy(employer.getAttorneyServiceBy());
			String emplAttorneyServiceSentTo = "";
			if(null != scheduleNotification.getServiceBy()){
				if(StringUtils.isNotEmpty(scheduleNotification.getServiceBy()) && scheduleNotification.getServiceBy().equals("Mail")){
				
					if(StringUtils.isNotEmpty(employer.getAttorneyAddress1())){
						emplAttorneyServiceSentTo = employer.getAttorneyAddress1() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyAddress2())){
						emplAttorneyServiceSentTo += employer.getAttorneyAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyCity())){
						emplAttorneyServiceSentTo += employer.getAttorneyCity() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyState())){
						emplAttorneyServiceSentTo += employer.getAttorneyState() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyZip())){
						emplAttorneyServiceSentTo += employer.getAttorneyZip() + " ";
					}
					
					
				}else if(StringUtils.isNotEmpty(scheduleNotification.getServiceBy()) && scheduleNotification.getServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getAttorneyFaxNo())){
						emplAttorneyServiceSentTo = employer.getAttorneyFaxNo();
					}
				
				}else if(StringUtils.isNotEmpty(scheduleNotification.getServiceBy()) && scheduleNotification.getServiceBy().equals("Email")){
					if(StringUtils.isNotEmpty(employer.getAttorneyEmail())){
						emplAttorneyServiceSentTo = employer.getAttorneyEmail();
					}
					
				}
			}
			scheduleNotification.setServiceBySentTo(emplAttorneyServiceSentTo);
			scheduleNotifications.add(scheduleNotification);
			}
			}
		}	
		
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			if(null != employer.getAttorneyId()){
			scheduleNotification = new ScheduleNotification();
			
			
			String employerAttorneyCTName = employer.getContactPerson();
			if(null != employerAttorneyCTName && "" != employerAttorneyCTName && null != employer.getAttorneyCTServiceBy()) {

			if(StringUtils.isNotEmpty(employerAttorneyCTName)){
			scheduleNotification.setName(employerAttorneyCTName);
			scheduleNotification.setRole("Employer Attorney Contact");
			if(StringUtils.isNotEmpty(employer.getContactEmail())){
				scheduleNotification.setIsEmailAvailable(true);
			}
			scheduleNotification.setId("ERACT"+employer.getAttorneyId().toString());
			scheduleNotification.setServiceBy(employer.getAttorneyCTServiceBy());
			String emplAttorneyCTServiceSentTo = "";
			if(null != scheduleNotification.getServiceBy()){
				if(StringUtils.isNotEmpty(scheduleNotification.getServiceBy()) &&  scheduleNotification.getServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getContactFaxNo())){
						emplAttorneyCTServiceSentTo = employer.getContactFaxNo();
					}
				
				}else if(scheduleNotification.getServiceBy().equals("Email")){
					if(StringUtils.isNotEmpty(employer.getContactEmail())){
						emplAttorneyCTServiceSentTo = employer.getContactEmail();
					}
					
				}
			}
			scheduleNotification.setServiceBySentTo(emplAttorneyCTServiceSentTo);
			scheduleNotifications.add(scheduleNotification);
			}
			}
			}
		}	
			
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			if(null != employer.getInsuranceId()){
			scheduleNotification = new ScheduleNotification();
			
			
			String emplInsName = employer.getInsuranceName();
			if(null != emplInsName && "" != emplInsName && null != employer.getInsServiceBy()) {

			scheduleNotification.setName(emplInsName);
			scheduleNotification.setRole("Employer Carrier");
			scheduleNotification.setId(employer.getInsuranceId().toString());
			scheduleNotification.setServiceBy(employer.getInsServiceBy());
			String emplInsurnceServiceSentTo = "";
			if(StringUtils.isNotEmpty(employer.getInsEmail())){
				scheduleNotification.setIsEmailAvailable(true);
			}
			if(null != scheduleNotification.getServiceBy()){
				if( scheduleNotification.getServiceBy().equals("Mail")){
					if(StringUtils.isNotEmpty(employer.getInsAddress())){
						emplInsurnceServiceSentTo = employer.getInsAddress() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsAddress2())){
						emplInsurnceServiceSentTo += employer.getInsAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsCity())){
						emplInsurnceServiceSentTo += employer.getInsCity() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsState())){
						emplInsurnceServiceSentTo += employer.getInsState() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsZip())){
						emplInsurnceServiceSentTo += employer.getInsZip() + " ";
					}
					
					
				}else if(scheduleNotification.getServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getInsFaxNo())){
						emplInsurnceServiceSentTo = employer.getInsFaxNo();
					}
				
				}else if(scheduleNotification.getServiceBy().equals("Email")){
					if(StringUtils.isNotEmpty(employer.getInsEmail())){
						emplInsurnceServiceSentTo = employer.getInsEmail();
					}
					
				}
			}
			scheduleNotification.setServiceBySentTo(emplInsurnceServiceSentTo);
			scheduleNotifications.add(scheduleNotification);
			}
			}
		}	
		
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			if(null != employer.getTpaId()){
			scheduleNotification = new ScheduleNotification();
			
			
			String emplTPaName = employer.getTpaName();
			if(null != emplTPaName && "" != emplTPaName && null != employer.getTpaServiceBy()) {

			scheduleNotification.setName(emplTPaName);
			scheduleNotification.setRole("Employer TPA");
			scheduleNotification.setId(employer.getTpaId().toString());
			scheduleNotification.setServiceBy(employer.getTpaServiceBy());
			String emplTPAServiceSentTo = "";
			if(StringUtils.isNotEmpty(employer.getTpaEmail())){
				scheduleNotification.setIsEmailAvailable(true);
			}
			if(null != scheduleNotification.getServiceBy()){
				if( scheduleNotification.getServiceBy().equals("Mail")){
					if(StringUtils.isNotEmpty(employer.getTpaAddress())){
						emplTPAServiceSentTo = employer.getTpaAddress() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaAddress2())){
						emplTPAServiceSentTo += employer.getTpaAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaCity())){
						emplTPAServiceSentTo += employer.getTpaCity() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaState())){
						emplTPAServiceSentTo += employer.getTpaState() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaZip())){
						emplTPAServiceSentTo += employer.getTpaZip() + " ";
					}
					
					
				}else if(scheduleNotification.getServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getTpaFaxNo())){
						emplTPAServiceSentTo = employer.getTpaFaxNo();
					}
				
				}else if(scheduleNotification.getServiceBy().equals("Email")){
					if(StringUtils.isNotEmpty(employer.getTpaEmail())){
						emplTPAServiceSentTo = employer.getTpaEmail();
					}
					
				}
			}
			scheduleNotification.setServiceBySentTo(emplTPAServiceSentTo);
			scheduleNotifications.add(scheduleNotification);
			}
			}
		}	
	
	
			
			
	
		return scheduleNotifications;
	}
	
	
	
	@Override
	public List<AppelleeItem> getAppelleeItems(Claim claim)
			throws ApplicationException {
		List<AppelleeItem> appelleeItems = new ArrayList<AppelleeItem>();
		AppelleeItem appelleeItem = new AppelleeItem();
		
		
		Employee employee = claim.getEmployee();
		String employeeName = "";
		if(null != employee.getFirstName()){
			employeeName = employee.getFirstName();
		}else{
			employeeName = "";
		}
		if(null != employee.getMiddleInit()){
			employeeName +=   " " + employee.getMiddleInit();
		}else{
			employeeName += " ";
		}
		if(null != employee.getLastName()){
			employeeName +=   " " + employee.getLastName();
		}else{
			employeeName += " ";
		}
		//String employeeName = employee.getFirstName() + " " + employee.getMiddleInit() + " " + employee.getLastName() ;
		
		appelleeItem.setName(employeeName);
		appelleeItem.setRole("Employee");
		appelleeItem.setId(employee.getEmployeeId().toString());
		appelleeItem.setServiceBy(employee.getServiceBy());
		String empServiceSentTo = "";
		if(StringUtils.isNotEmpty(employee.getEmail())){
			appelleeItem.setIsEmailAvailable(true);
		}
		if(null != appelleeItem.getServiceBy()){
			
			if( appelleeItem.getServiceBy().equals("Mail")){
				if(StringUtils.isNotEmpty(employee.getAddress1())){
					empServiceSentTo = employee.getAddress1() + " " ;
				}
				if(StringUtils.isNotEmpty(employee.getAddress2())){
					empServiceSentTo +=   employee.getAddress2() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getCity())){
					empServiceSentTo += employee.getCity() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getState())){
					empServiceSentTo += employee.getState() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getZip())){
					empServiceSentTo += employee.getZip() + " ";
				}
				
				
			}else if(appelleeItem.getServiceBy().equals("Fax")){
				empServiceSentTo = employee.getFaxNo();
			}else if(appelleeItem.getServiceBy().equals("Email")){
				empServiceSentTo = employee.getEmail();
			}
		}
		appelleeItem.setServiceBySentTo(empServiceSentTo);
		
		
		
		if(null != employee.getAttorneyId()){
			String empAttorneyName = employee.getAttorneyName();
			
			appelleeItem.setAttorneyName(empAttorneyName);
		appelleeItem.setAttorneyRole("Employee Attorney");
		
			appelleeItem.setAttorneyId(employee.getAttorneyId().toString());
		
		
		appelleeItem.setAttorneyServiceBy(employee.getEmpAttyServiceBy());
		String empAttorneyServiceSentTo = "";
		if(StringUtils.isNotEmpty(employee.getAttorneyEmail())){
			appelleeItem.setIsAttorneyEmailAvailable(true);
		}
		if(null != appelleeItem.getAttorneyServiceBy()){
			if( appelleeItem.getAttorneyServiceBy().equals("Mail")){
				if(StringUtils.isNotEmpty(employee.getAttorneyAddress1())){
					empAttorneyServiceSentTo = employee.getAttorneyAddress1() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyAddress2())){
					empAttorneyServiceSentTo += employee.getAttorneyAddress2() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyCity())){
					empAttorneyServiceSentTo += employee.getAttorneyCity() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyState())){
					empAttorneyServiceSentTo += employee.getAttorneyState() + " ";
				}
				if(StringUtils.isNotEmpty(employee.getAttorneyZip())){
					empAttorneyServiceSentTo += employee.getAttorneyZip() + " ";
				}
				
				
			}else if(appelleeItem.getAttorneyServiceBy().equals("Fax")){
				if(StringUtils.isNotEmpty(employee.getAttorneyFaxNo())){
					empAttorneyServiceSentTo = employee.getAttorneyFaxNo();
				}
			
			}else if(appelleeItem.getAttorneyServiceBy().equals("Email")){
				if(StringUtils.isNotEmpty(employee.getAttorneyEmail())){
					empAttorneyServiceSentTo = employee.getAttorneyEmail();
				}
				
			}
		}
		appelleeItem.setAttorneyServiceBySentTo(empAttorneyServiceSentTo);
		
		
		}
		appelleeItems.add(appelleeItem);
		
		
		
		List<SIFAttorney> sifAttorneys = getSIFAttorneys();
		SIFAttorney sifAttorney = null;
		if(null != claim.getSifAttyId()){
			for(SIFAttorney sifAtty : sifAttorneys ){
				if(sifAtty.getSifAttorneyId().equalsIgnoreCase(claim.getSifAttyId())) {
					sifAttorney = sifAtty;
					break;
				}
			}
		}
		if(sifAttorney != null) {
			String sifName = sifAttorney.getFirstName() + " " + sifAttorney.getLastName();
			
			appelleeItem = new AppelleeItem();
			
			appelleeItem.setName("Subsequent Injury Fund");
			appelleeItem.setRole("Subsequent Injury Fund");
			appelleeItem.setId("SIF"+claim.getSifAttyId());
			appelleeItem.setServiceBy("Email");
			if(StringUtils.isNotEmpty(sifAttorney.getEmail())){
				appelleeItem.setIsEmailAvailable(true);
			}
			String sifServiceSentTo = "";
			if(null != appelleeItem.getServiceBy()){
			
					if(StringUtils.isNotEmpty(sifAttorney.getEmail())){
						sifServiceSentTo = sifAttorney.getEmail();
					}
					
				
			}
			appelleeItem.setServiceBySentTo(sifServiceSentTo);
			
			appelleeItem.setAttorneyName(sifName);
			appelleeItem.setAttorneyRole("Subsequent Injury Fund Attorney");
			appelleeItem.setAttorneyId("SIF"+claim.getSifAttyId());
			appelleeItem.setAttorneyServiceBy("Email");
			if(StringUtils.isNotEmpty(sifAttorney.getEmail())){
				appelleeItem.setIsAttorneyEmailAvailable(true);
			}
			
			appelleeItem.setAttorneyServiceBySentTo(sifServiceSentTo);
			
			appelleeItems.add(appelleeItem);
		}
		
		
		List<Ombudsman> ombudsmanList = getOmbudsmanList();
		Ombudsman ombudsman = null;
		if(null != claim.getOmbudsmanId()) {
			for(Ombudsman ombuds : ombudsmanList ){
				if(ombuds.getOmbudsmanId().equalsIgnoreCase(claim.getOmbudsmanId())) {
					ombudsman = ombuds;
					break;
				}
			}
		}
			
		if(ombudsman != null) {
			String ombudsmanName = ombudsman.getOmbudsmanFirstName() + " " + ombudsman.getOmbudsmanLastName();
			if(null != ombudsmanName && "" != ombudsmanName) {

			appelleeItem = new AppelleeItem();
			appelleeItem.setName(ombudsmanName);
			appelleeItem.setRole("Ombudsman");
			appelleeItem.setId("Ombuds"+claim.getOmbudsmanId());
			appelleeItem.setServiceBy("Email");
			if(StringUtils.isNotEmpty(ombudsman.getOmbudsmanEmail())){
				appelleeItem.setIsEmailAvailable(true);
			}
			String ombudsmanServiceSentTo = "";
			if(null != appelleeItem.getServiceBy()){
			
					if(StringUtils.isNotEmpty(ombudsman.getOmbudsmanEmail())){
						ombudsmanServiceSentTo = ombudsman.getOmbudsmanEmail();
					}
					
				
			}
			appelleeItem.setServiceBySentTo(ombudsmanServiceSentTo);
			
			appelleeItems.add(appelleeItem);
			}
		}
		
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			appelleeItem = new AppelleeItem();
			
			
			String employerName = employer.getEmployerName();
			
			appelleeItem.setName(employerName);
			appelleeItem.setRole("Employer");
			appelleeItem.setId(employer.getEmployerId().toString());
			appelleeItem.setServiceBy(employer.getEmplServiceBy());
			String emplServiceBySentTo = "";
			if(StringUtils.isNotEmpty(employer.getEmail())){
				appelleeItem.setIsEmailAvailable(true);
			}
			if(null != appelleeItem.getServiceBy() ){
				
				if( employer.getEmplServiceBy().equals("Mail")){
					if(StringUtils.isNotEmpty(employer.getAddress())){
						emplServiceBySentTo = employer.getAddress()+ " ";
					}
					if(StringUtils.isNotEmpty(employer.getAddress2())){
						emplServiceBySentTo += employer.getAddress2()+ " ";
					}
					if(StringUtils.isNotEmpty(employer.getCity())){
						emplServiceBySentTo += employer.getCity()+ " ";
					}
					if(StringUtils.isNotEmpty(employer.getState())){
						emplServiceBySentTo += employer.getState()+ " ";
					}
					if(StringUtils.isNotEmpty(employer.getEmplZip())){
						emplServiceBySentTo += employer.getEmplZip()+ " ";
					}
					
				}else if(appelleeItem.getServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getEmpFaxNo())){
						emplServiceBySentTo = employer.getEmpFaxNo();
					}
				}else if(appelleeItem.getServiceBy().equals("Email")){
					
					if(StringUtils.isNotEmpty(employer.getEmail())){
						emplServiceBySentTo = employer.getEmail();
					}
				}
			}
			appelleeItem.setServiceBySentTo(emplServiceBySentTo);
			
			if(null != employer.getAttorneyId() && 0 != employer.getAttorneyId()){
			
			
			String employerAttorneyName = employer.getAttorneyName();
			
			appelleeItem.setAttorneyName(employerAttorneyName);
			appelleeItem.setAttorneyRole("Employer Attorney");
			appelleeItem.setAttorneyId(employer.getAttorneyId().toString());
			if(StringUtils.isNotEmpty(employer.getAttorneyEmail())){
				appelleeItem.setIsAttorneyEmailAvailable(true);
			}
			appelleeItem.setAttorneyServiceBy(employer.getAttorneyServiceBy());
			String emplAttorneyServiceSentTo = "";
			if(null != appelleeItem.getAttorneyServiceBy()){
				if(StringUtils.isNotEmpty(employee.getEmpAttyServiceBy()) && employee.getEmpAttyServiceBy().equals("Mail")){
				
					if(StringUtils.isNotEmpty(employer.getAttorneyAddress1())){
						emplAttorneyServiceSentTo = employer.getAttorneyAddress1() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyAddress2())){
						emplAttorneyServiceSentTo += employer.getAttorneyAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyCity())){
						emplAttorneyServiceSentTo += employer.getAttorneyCity() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyState())){
						emplAttorneyServiceSentTo += employer.getAttorneyState() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getAttorneyZip())){
						emplAttorneyServiceSentTo += employer.getAttorneyZip() + " ";
					}
					
					
				}else if(StringUtils.isNotEmpty(employee.getEmpAttyServiceBy()) && employee.getEmpAttyServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getAttorneyFaxNo())){
						emplAttorneyServiceSentTo = employer.getAttorneyFaxNo();
					}
				
				}else if(StringUtils.isNotEmpty(employee.getEmpAttyServiceBy()) && employee.getEmpAttyServiceBy().equals("Email")){
					if(StringUtils.isNotEmpty(employer.getAttorneyEmail())){
						emplAttorneyServiceSentTo = employer.getAttorneyEmail();
					}
					
				}
			}
			appelleeItem.setAttorneyServiceBySentTo(emplAttorneyServiceSentTo);
			
			}
			appelleeItems.add(appelleeItem);
		}	
		
		
			
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			if(null != employer.getInsuranceId()){
			appelleeItem = new AppelleeItem();
			
			
			String emplInsName = employer.getInsuranceName();
			
			appelleeItem.setName(emplInsName);
			appelleeItem.setRole("Employer Carrier");
			appelleeItem.setId(employer.getInsuranceId().toString());
			appelleeItem.setServiceBy(employer.getInsuranceServiceSentTo());
			String emplInsurnceServiceSentTo = "";
			if(StringUtils.isNotEmpty(employer.getInsEmail())){
				appelleeItem.setIsEmailAvailable(true);
			}
			if(null != appelleeItem.getServiceBy()){
				if( appelleeItem.getServiceBy().equals("Mail")){
					if(StringUtils.isNotEmpty(employer.getInsAddress())){
						emplInsurnceServiceSentTo = employer.getInsAddress() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsAddress2())){
						emplInsurnceServiceSentTo += employer.getInsAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsCity())){
						emplInsurnceServiceSentTo += employer.getInsCity() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsState())){
						emplInsurnceServiceSentTo += employer.getInsState() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getInsZip())){
						emplInsurnceServiceSentTo += employer.getInsZip() + " ";
					}
					
					
				}else if(appelleeItem.getServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getInsFaxNo())){
						emplInsurnceServiceSentTo = employer.getInsFaxNo();
					}
				
				}else if(appelleeItem.getServiceBy().equals("Email")){
					if(StringUtils.isNotEmpty(employer.getInsEmail())){
						emplInsurnceServiceSentTo = employer.getInsEmail();
					}
					
				}
			}
			appelleeItem.setServiceBySentTo(emplInsurnceServiceSentTo);
			appelleeItems.add(appelleeItem);
			}
		}	
		
		for(Employer employer: getAllEmployers(claim.getClaimEmployerDetails())){
			if(null != employer.getTpaId()){
			appelleeItem = new AppelleeItem();
			
			
			String emplTPaName = employer.getTpaName();
			
			appelleeItem.setName(emplTPaName);
			appelleeItem.setRole("Employer TPA");
			appelleeItem.setId(employer.getTpaId().toString());
			appelleeItem.setServiceBy(employer.getTpaServiceBy());
			String emplTPAServiceSentTo = "";
			if(StringUtils.isNotEmpty(employer.getTpaEmail())){
				appelleeItem.setIsEmailAvailable(true);
			}
			if(null != appelleeItem.getServiceBy()){
				if( appelleeItem.getServiceBy().equals("Mail")){
					if(StringUtils.isNotEmpty(employer.getTpaAddress())){
						emplTPAServiceSentTo = employer.getTpaAddress() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaAddress2())){
						emplTPAServiceSentTo += employer.getTpaAddress2() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaCity())){
						emplTPAServiceSentTo += employer.getTpaCity() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaState())){
						emplTPAServiceSentTo += employer.getTpaState() + " ";
					}
					if(StringUtils.isNotEmpty(employer.getTpaZip())){
						emplTPAServiceSentTo += employer.getTpaZip() + " ";
					}
					
					
				}else if(appelleeItem.getServiceBy().equals("Fax")){
					if(StringUtils.isNotEmpty(employer.getTpaFaxNo())){
						emplTPAServiceSentTo = employer.getTpaFaxNo();
					}
				
				}else if(appelleeItem.getServiceBy().equals("Email")){
					if(StringUtils.isNotEmpty(employer.getTpaEmail())){
						emplTPAServiceSentTo = employer.getTpaEmail();
					}
					
				}
			}
			appelleeItem.setServiceBySentTo(emplTPAServiceSentTo);
			appelleeItems.add(appelleeItem);
			}
		}	
		return appelleeItems;
	}
	
	private HttpClient setupSquare9Auth() throws ApplicationException {
		CredentialsProvider provider = new BasicCredentialsProvider();
		
		   //get the property value and print it out
	   
	   
	     String userName = dao.getParamValue("smart.search.userName");
	     String password = dao.getParamValue("smart.search.password");
	     
		UsernamePasswordCredentials credentials = new UsernamePasswordCredentials(userName, password);
		provider.setCredentials(AuthScope.ANY, credentials);
		HttpClient clientGet = HttpClientBuilder.create().setDefaultCredentialsProvider(provider).build();
		return clientGet;
	}
	
	private String getHash(String baseurl, String smartDatabase, String searchId, String token)
			throws ApplicationException {

		HttpClient clientGet = setupSquare9Auth();
		String url = baseurl + "/square9api/api/dbs/" + smartDatabase + "/searches/" + searchId + "?token=" + token
				+ "&format=json";
		HttpGet getter = new HttpGet(url);
		String hashValue = "";
		HttpResponse response = null;
		try {
			response = clientGet.execute(getter);
			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			String result = "";
			while ((result = br.readLine()) != null) {
				JSONArray ja = new JSONArray(result);
				hashValue = ja.getJSONObject(0).getString("Hash");
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return hashValue;
	}
	
	private Map<String, String> getDocId(String baseurl, String smartDatabase, String token, String hash,
			int stFile, int stYear, String formType) throws ApplicationException {

		 String stfilenumber = dao.getParamValue("smart.search.claim.archive.search.stfilenumber"); 
		 String stfileyear = dao.getParamValue("smart.search.claim.archive.search.stfileyear"); 
		 String formtype = dao.getParamValue("smart.search.claim.archive.search.formtype"); 
		 String smartClaimsArchiveSearch = dao.getParamValue("smart.search.claim.archive.search");
		 String smartClaimsArchive = dao.getParamValue("smart.search.claim.archive");
		 
//		 String stfilenumber = "5664";
//		 String stfileyear = "5665";
//		 String formtype = "5666";

		
		HttpClient clientGet = setupSquare9Auth();
		String page = "1";
		String rows = "10";
		Map<String, String> map = new HashMap<String, String>();
		String criteria = "%7B%22"+stfilenumber+"%22%3A%22" + stFile + "%22%2C%20%22"+stfileyear+"%22%3A%22" + stYear + "%22%2C%20%22"+formtype+"%22%3A%22" + formType + "%22%7D";
//		String criteria = " {\"5664\":\"" + stFile + "\", \"5665\":\""+stYear+"\", \"5666\":\""+formType+"\"}";
		String url = baseurl + "/square9api/api/dbs/" + smartDatabase + "/searches/"+smartClaimsArchiveSearch+"/archive/"+smartClaimsArchive+"/documents?page="
				+ page + "&RecordsPerPage=" + rows + "&SearchCriteria=" + criteria + "&SecureId=" + hash + "&token="
				+ token + "&format=json";

		HttpGet getter = new HttpGet(url);
		HttpResponse response = null;
		try {
			response = clientGet.execute(getter);
			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			String result = "";
			while ((result = br.readLine()) != null) {
				JSONObject jsonObject = new JSONObject(result);
				JSONArray ja = jsonObject.getJSONArray("Docs");
				map.put("docId", ja.getJSONObject(0).get("Id").toString());
				map.put("hash", ja.getJSONObject(0).get("Hash").toString());
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return map;
	}

	private String getSquare9License() throws ApplicationException {

		JSONObject content = null;
		// Setup the auth
		HttpClient clientGet = setupSquare9Auth();
		// System.out.println(dao.getParamValue("smart.search.url"));
		// Get a license
		String url = dao.getParamValue("smart.search.url") + "/square9api/api/licenses?format=json";
		HttpGet getter = new HttpGet(url);
		HttpResponse licResponse = null;

		try {
			licResponse = clientGet.execute(getter);

			content = new JSONObject(EntityUtils.toString(licResponse.getEntity()));

		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (JSONException e) {
			// TODO Auto-generated catch block

			// e.printStackTrace();

			throw new ApplicationException("Smart Search Server down.", e);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		if (null != content) {
			return content.getString("Token");
		} else {
			return null;
		}

	}

	@Override
	public String uploadDocumentWithIndexFields(Attachment attachement, Claim claim, String transModule)
			throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");// https://gs-test.tdlwd.tn.gov
		String smartDatabase = dao.getParamValue("smart.search.database");// 18
		String smartMostArchive = dao.getParamValue("smart.search.most.archive");// 138

		uploadDocumentByMost(attachement, claim, envSmartUrl, smartDatabase, smartMostArchive, transModule);

		return "success";
	}

	@Override
	public String uploadExternalDocumentWithIndexFields(Attachment attachement) throws ApplicationException {

		Long claimId = dao.getClaimFromDocketNo(attachement.getDocketNo());
		Claim claim = getClaim(claimId.toString(), "Edit");

		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		uploadDocumentByExternal(attachement, claim, envSmartUrl, smartDatabase, smartCourtArchive);

		return "success";
	}

	private void uploadDocumentByExternal(Attachment attachment, Claim claim, String envSmartUrl, String smartDatabase,
			String smartArchive) throws ApplicationException {
		JSONObject content;
		String uploadModule = "";
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			byte b[] = new byte[1000];

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);

			FileOutputStream fos = new FileOutputStream(tempFile);

			PdfReader pdfReader = new PdfReader(attachment.getAttachmentContent());
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			Rectangle r = pdfReader.getPageSize(1);

			Float pageWidth = r.getWidth();
			Float pageHeight = r.getHeight();

			Float temp = 1f;
			if (pageWidth > pageHeight) {
				temp = pageWidth;
				pageWidth = pageHeight;
				pageHeight = pageWidth;
				temp = 1f;
			} else {
				/*
				 * temp = pageHeight; pageHeight = pageWidth; pageWidth = pageHeight; temp =1f;
				 */
			}
			Float multiplierWidth = 1f;
			Float multiplierHeight = 1f;

			multiplierHeight = (float) (pageHeight / (792.0));
			multiplierWidth = (float) (pageWidth / (612.0));

			Float fontMultiplier = multiplierHeight;

			BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED);
			PdfStamper pdfStamper = new PdfStamper(pdfReader, baos);
			// pdfStamper.insertPage(1, PageSize.A4);

			FontFactory.register("/templates/Times_New_Roman_Bold.ttf", "Times_New_Roman_Bold_Font");
			com.itextpdf.text.Font helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8,
					BaseColor.RED);
			// com.itextpdf.text.Font helvetica8BoldBlue =
			// FontFactory.getFont("Times-Roman", 27, BaseColor.RED);
			PdfContentByte cbt = pdfStamper.getOverContent(1);

			// boolean internalUser = false;

			Phrase myText = null;
			ColumnText ctt = null;
			// if(internalUser == false){
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
			 * cbt.setLeading(1.2f);
			 */

			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("ELECTRONICALLY", helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 600f, 250f, 770f, 8, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.975f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);

			// ctt.setSimpleColumn(myText, 580,750, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			// }
			cbt = pdfStamper.getOverContent(1);
			/* cbt.beginText(); */
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 16 * fontMultiplier, BaseColor.RED);
			/*
			 * cbt.setFontAndSize(bf, 16); cbt.setLeading(1.2f);
			 * cbt.setColorFill(BaseColor.RED);
			 */

			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("FILED", helvetica8BoldBlue);

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 600f, 250f, 755f, 8, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.96f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580,750, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 13 * fontMultiplier, BaseColor.RED);
			String dt = new SimpleDateFormat("MMM dd, yyyy")
					.format(new SimpleDateFormat("MM-dd-yyyy").parse(attachment.getReceivedDate()));
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 13); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase(dt, helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.945f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 740f, 8, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 12 * fontMultiplier, BaseColor.RED);
			dt = new SimpleDateFormat("hh:mm a").format(Calendar.getInstance().getTime());
			String dt2 = new SimpleDateFormat("z").format(Calendar.getInstance().getTime());
			String timeZone = "";

			if (dt2.equalsIgnoreCase("CST") || dt2.equalsIgnoreCase("CDT")) {
				timeZone = "CT";
			} else {
				timeZone = "ET";
			}
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 12); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);

			// SimpleDateFormat sdf = new SimpleDateFormat("H:mm");
			// Date dateObj = sdf.parse(attachment.getReceivedTime());
			// System.out.println(dateObj);
			// System.out.println(new SimpleDateFormat("hh:mm a").format(dateObj));

			myText = new Phrase(dt + /* " " + attachement.getReceivedTimeAMPM() + */ "(" + timeZone + ")",
					helvetica8BoldBlue);

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.932f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 730f, 10,
			// Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(attachment.getFormTypeDesc()) && attachment.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("TENNESSEE", helvetica8BoldBlue);
			} else {
				myText = new Phrase("TENNESSEE COURT OF", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 720f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.92f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);f
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("WORKERS' COMPENSATION", helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 710f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.908f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(attachment.getFormTypeDesc()) && attachment.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("APPEALS BOARD", helvetica8BoldBlue);
			} else {
				myText = new Phrase("CLAIMS", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 700f, 7, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.892f * pageHeight,
					7 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			/*
			 * cbt = pdfStamper.getOverContent(1); helvetica8BoldBlue =
			 * FontFactory.getFont("Times_New_Roman_Bold_Font", 8, BaseColor.RED);
			 * 
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED); //
			 * cbt.setTextMatrix(36, 770); ctt = new ColumnText(cbt);
			 * //ct.setSimpleColumn(120f, 500f, 250f, 780f);
			 * if(StringUtils.isNotEmpty(abMotionBrief.getFormTypeDesc()) &&
			 * abMotionBrief.getFormTypeDesc().equals("APP")){ myText = new
			 * Phrase("Matthew Salyer, CLERK", helvetica8BoldBlue);
			 * 
			 * }else{ myText = new Phrase("Penny Shrum, CLERK", helvetica8BoldBlue);
			 * 
			 * }
			 * 
			 * ctt.setAlignment(Element.ALIGN_RIGHT); //Paragraph p=new
			 * Paragraph("FILED                             "); ctt.setSimpleColumn(myText,
			 * 820f, 550f, 250f, 690f, 10, Element.ALIGN_CENTER); ctt.go(); cbt.endText();
			 */

			pdfStamper.close();
			pdfReader.close();
			fos.write(baos.toByteArray());
			fos.close();

			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, attachment.getFileName());
			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = "";
			String receivedDate = "";

			String uName = "";
			Claim claimForAttachmentFields = getClaim(claim.getClaimId().toString(), "Edit");

			if (claimForAttachmentFields != null && null != claimForAttachmentFields.getClaimEmployerDetails()
					&& claimForAttachmentFields.getClaimEmployerDetails().size() > 0
					&& null != claimForAttachmentFields.getClaimEmployerDetails().get(0)) {
				attachment.setRfaId(claimForAttachmentFields.getClaimEmployerDetails().get(0).getRfaId().toString());
				attachment.setStateFileNumber(
						claimForAttachmentFields.getClaimEmployerDetails().get(0).getStateFileNumber());
				attachment.setStateFileYear(claimForAttachmentFields.getClaimEmployerDetails().get(0).getStateFileYr());
				attachment.setDateOfInjury(claimForAttachmentFields.getClaimEmployerDetails().get(0).getDateOfInjury());
			}
			ExternalUser extUser = externalUserService.getExternalUser(attachment.getLoginUserId(), "Edit");
			if (null != attachment.getLoginUserId() && null != extUser) {
				if (null != extUser.getFirstName()) {
					uName += extUser.getFirstName();
				}
				if (null != extUser.getLastName()) {
					uName += " " + extUser.getLastName();
				}
			}

			if (!(externalUserService
					.getExternalUserRequestDocket(attachment.getLoginUserId(), attachment.getDocketNo(), "Edit")
					.getIsGrantedAccess())) {
				throw new ApplicationException("The user doesn't have access to docket documents.");
			}
			if (null != attachment.getDateOfInjury()) {
				dateofInjury = df.format(attachment.getDateOfInjury());
				df = new SimpleDateFormat("MM-dd-yyyy");
				attachment.setDateOfInjuryStr(df.format(attachment.getDateOfInjury()));
			}

			if (null == attachment.getDocketNo()) {
				attachment.setDocketNo("");
			}
			if (null == attachment.getStateFileYear()) {
				attachment.setStateFileYear("");
			}
			if (null == attachment.getStateFileNumber()) {
				attachment.setStateFileNumber("");
			}
			if (null == attachment.getRfaId()) {
				attachment.setRfaId("");
			}
			if (null == attachment.getSsn()) {
				attachment.setSsn("");
			}
			if (null == attachment.getWcTypeDesc()) {
				attachment.setWcTypeDesc("");
			}
			if (null == attachment.getWcSubTypeDesc()) {
				attachment.setWcSubTypeDesc("");
			}
			if (null == attachment.getFormTypeDesc()) {
				attachment.setFormTypeDesc("");
			}
			if (null == attachment.getLoginUserName()) {
				attachment.setLoginUserName(uName);
			}
			if (null == attachment.getReceivedDate()) {
				Date dat = new Date();
				receivedDate = df.format(dat);
			} else {
				df = new SimpleDateFormat("MM-dd-yyyy");
				Date recDate = df.parse(attachment.getReceivedDate());
				df = new SimpleDateFormat("MM/dd/yyyy");
				receivedDate = df.format(recDate);
			}

			uploadModule = attachment.getUpdatedModule();

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + attachment.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + attachment.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + attachment.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + attachment.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ attachment.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + attachment.getWcTypeDesc() + "\"}" + ",{\"name\":56,\"value\":\""
					+ attachment.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ attachment.getFormTypeDesc() + "\"}" + ",{\"name\":196,\"value\":\""
					+ attachment.getLoginUserName() + "\"}" + ",{\"name\":63,\"value\":\"" + receivedDate + "\"}"
					+ ",{\"name\":195,\"value\":\"NO\"}" + "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";
			// StringEntity stringentity = new
			// StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":159,\"VAL\":\"NO\"}],\"files\":[{\"name\":\""+
			// fileNameString + "\"}]}");
			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103?token="
			// + token);
			HttpPost indexPost = new HttpPost(url);
			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/square9api/api/dbs/16/archives/103?token=" +
			// token);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");
		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}

		dao.createCaseSummaryRecord(
				ClaimsMapper.claimSummaryEntityMapper(createClaimSummary(claim, attachment.getWcTypeDesc(),
						attachment.getWcSubTypeDesc(), uploadModule + " Attachment", attachment.getLoginUserId())));

		if (attachment.getWcTypeDesc().equalsIgnoreCase("NOTICES")
				&& attachment.getWcSubTypeDesc().equalsIgnoreCase("SETTLEMENT")) {
			ClaimSummary clmSumm = new ClaimSummary();
			clmSumm.setClaimId(claim.getClaimId());
			Date date = new Date();
			DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
			clmSumm.setEventDate(format.format(date));
			clmSumm.setEventDescription("SETTLEMENT PENDING");

			clmSumm.setEventDetail("SETTLEMENT PENDING");
			clmSumm.setCreateBy(attachment.getLoginUserId());
			clmSumm.setUpdateBy(attachment.getLoginUserId());
			dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(clmSumm));
		} else if ((attachment.getWcTypeDesc().equalsIgnoreCase("COURT ORDER")
				&& (attachment.getWcSubTypeDesc().equalsIgnoreCase("DISMISSAL WITH PREJUDICE")
						|| attachment.getWcSubTypeDesc().equalsIgnoreCase("DISMISSAL WITHOUT PREJUDICE")
						|| attachment.getWcSubTypeDesc().equalsIgnoreCase("COMPENSATION")))) {
			ClaimSummary clmSumm = new ClaimSummary();
			clmSumm.setClaimId(claim.getClaimId());
			Date date = new Date();
			DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
			clmSumm.setEventDate(format.format(date));
			clmSumm.setEventDescription("APPEAL DEADLINES PENDING");

			clmSumm.setEventDetail("APPEAL DEADLINES PENDING");
			clmSumm.setCreateBy(attachment.getLoginUserId());
			clmSumm.setUpdateBy(attachment.getLoginUserId());
			dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(clmSumm));
		}
		sendExternalFileUploadNotification(attachment, claim, uploadModule);
	}

	@Override
	public String uploadCourtDocumentWithIndexFields(Attachment attachement, Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		uploadDocumentByCourt(attachement, claim, envSmartUrl, smartDatabase, smartCourtArchive);

		return "success";
	}

	@Override
	public String uploadCourtNotificationDocumentWithIndexFields(Attachment attachement, Claim claim)
			throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		uploadNotificationDocumentByCourt(attachement, claim, envSmartUrl, smartDatabase, smartCourtArchive);

		return "success";
	}

	@Override
	public String uploadAppealCourtDocketWithIndexFields(Attachment attachement, Claim claim)
			throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		uploadAppealCourtDocketByCourt(attachement, claim, envSmartUrl, smartDatabase, smartCourtArchive);

		return "success";
	}

	@Override
	public String uploadMotionBriefCourtDocumentWithIndexFields(ABMotionBrief abMotionBrief, Claim claim)
			throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		uploadMotionBriefDocumentByCourt(abMotionBrief, claim, envSmartUrl, smartDatabase, smartCourtArchive);

		return "success";
	}

	private void uploadMotionBriefDocumentByCourt(ABMotionBrief abMotionBrief, Claim claim, String envSmartUrl,
			String smartDatabase, String smartArchive) throws ApplicationException {
		JSONObject content;
		File tempFile = null;
		try {
			abMotionBrief = saveABMotionBrief(abMotionBrief);
			sendABMotionBriefFileUploadNotification(abMotionBrief, claim);
			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			byte b[] = new byte[1000];

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);

			FileOutputStream fos = new FileOutputStream(tempFile);
			PdfReader pdfReader = new PdfReader(abMotionBrief.getAttachmentContent());
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			Rectangle r = pdfReader.getPageSize(1);

			Float pageWidth = r.getWidth();
			Float pageHeight = r.getHeight();

			Float temp = 1f;
			if (pageWidth > pageHeight) {
				temp = pageWidth;
				pageWidth = pageHeight;
				pageHeight = pageWidth;
				temp = 1f;
			} else {
				/*
				 * temp = pageHeight; pageHeight = pageWidth; pageWidth = pageHeight; temp =1f;
				 */
			}
			Float multiplierWidth = 1f;
			Float multiplierHeight = 1f;

			multiplierHeight = (float) (pageHeight / (792.0));
			multiplierWidth = (float) (pageWidth / (612.0));

			Float fontMultiplier = multiplierHeight;

			BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED);
			PdfStamper pdfStamper = new PdfStamper(pdfReader, baos);
			// pdfStamper.insertPage(1, PageSize.A4);

			FontFactory.register("/templates/Times_New_Roman_Bold.ttf", "Times_New_Roman_Bold_Font");
			com.itextpdf.text.Font helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8,
					BaseColor.RED);
			// com.itextpdf.text.Font helvetica8BoldBlue =
			// FontFactory.getFont("Times-Roman", 27, BaseColor.RED);
			PdfContentByte cbt = pdfStamper.getOverContent(1);

			User user = adminService.getUser(abMotionBrief.getLoginUserId(), "User");

			boolean internalUser = false;
			List<Module> modules = user.getModules();

			for (Module module : modules) {
				if (StringUtils.isNotBlank(module.getModuleName()) && module.getModuleName().equals("Appeals")) {
					if (StringUtils.isNotBlank(abMotionBrief.getFormTypeDesc())
							&& abMotionBrief.getFormTypeDesc().equals("APP")) {
						List<Role> roles = module.getRoles();
						for (Role role : roles) {
							if (role.getRoleName().equals("Appeal Board Clerk")) {
								internalUser = true;
								break;
							}
						}
					}
				} else if (!internalUser && StringUtils.isNotBlank(module.getModuleName())
						&& module.getModuleName().equals("Courts")) {
					if (StringUtils.isNotBlank(abMotionBrief.getFormTypeDesc())
							&& !abMotionBrief.getFormTypeDesc().equals("APP")) {
						List<Role> roles = module.getRoles();
						for (Role role : roles) {
							if (role.getRoleName().equals("Court Clerk")) {
								internalUser = true;
								break;
							}
						}
					}
				}

			}

			Phrase myText = null;
			ColumnText ctt = null;
			/*
			 * if(internalUser == false){ cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
			 * cbt.setLeading(1.2f);
			 * 
			 * // cbt.setTextMatrix(36, 770); ctt = new ColumnText(cbt);
			 * //ct.setSimpleColumn(120f, 500f, 250f, 780f); myText = new
			 * Phrase("ELECTRONICALLY", helvetica8BoldBlue);
			 * ctt.setAlignment(Element.ALIGN_RIGHT); // Paragraph p=new
			 * Paragraph("FILED "); ctt.setSimpleColumn(myText, 820f, 600f, 250f, 770f, 8,
			 * Element.ALIGN_CENTER); //ctt.setSimpleColumn(myText, 580,750, 400, 100, 10,
			 * Element.ALIGN_RIGHT); ctt.go(); cbt.endText();
			 * 
			 * }
			 */
			cbt = pdfStamper.getOverContent(1);
			/* cbt.beginText(); */
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 16 * fontMultiplier, BaseColor.RED);
			/*
			 * cbt.setFontAndSize(bf, 16); cbt.setLeading(1.2f);
			 * cbt.setColorFill(BaseColor.RED);
			 */

			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("FILED", helvetica8BoldBlue);

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 600f, 250f, 755f, 8, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.96f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580,750, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 13 * fontMultiplier, BaseColor.RED);
			String dt = new SimpleDateFormat("MMM dd, yyyy")
					.format(new SimpleDateFormat("MM-dd-yyyy").parse(abMotionBrief.getReceivedDateStr()));
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 13); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase(dt, helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 740f, 8, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.945f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 12 * fontMultiplier, BaseColor.RED);
			dt = new SimpleDateFormat("hh:mm a").format(Calendar.getInstance().getTime());
			String dt2 = new SimpleDateFormat("z").format(Calendar.getInstance().getTime());
			String timeZone = "";

			if (dt2.equalsIgnoreCase("CST") || dt2.equalsIgnoreCase("CDT")) {
				timeZone = "CT";
			} else {
				timeZone = "ET";
			}
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 12); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);

			SimpleDateFormat sdf = new SimpleDateFormat("H:mm");
			if (abMotionBrief.getReceivedTime() != null) {
				Date dateObj = sdf.parse(abMotionBrief.getReceivedTime());
				// System.out.println(dateObj);
				// System.out.println(new SimpleDateFormat("hh:mm a").format(dateObj));

				myText = new Phrase(new SimpleDateFormat("hh:mm").format(dateObj) + " "
						+ abMotionBrief.getReceivedTimeAMPM() + "(" + abMotionBrief.getReceivedTimeZone() + ")",
						helvetica8BoldBlue);
			} else {
				myText = new Phrase(dt + /* " " + attachement.getReceivedTimeAMPM() + */ "(" + timeZone + ")",
						helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 730f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.932f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			user = adminService.getUser(abMotionBrief.getLoginUserId(), null);
			String mediatorName = "";
			if (null != claim.getMediator() && null != user) {
				if (null != user.getFirstName()) {
					mediatorName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					mediatorName += " " + user.getLastName();
				}
			}
			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(abMotionBrief.getFormTypeDesc())
					&& abMotionBrief.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("TENNESSEE", helvetica8BoldBlue);
			} else {
				myText = new Phrase("TENNESSEE COURT OF", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 720f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.92f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);f
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("WORKERS' COMPENSATION", helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 710f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.908f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(abMotionBrief.getFormTypeDesc())
					&& abMotionBrief.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("APPEALS BOARD", helvetica8BoldBlue);
			} else {
				myText = new Phrase("CLAIMS", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 700f, 7, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.892f * pageHeight,
					7 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			/*
			 * cbt = pdfStamper.getOverContent(1); helvetica8BoldBlue =
			 * FontFactory.getFont("Times_New_Roman_Bold_Font", 8*fontMultiplier,
			 * BaseColor.RED);
			 * 
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED); //
			 * cbt.setTextMatrix(36, 770); ctt = new ColumnText(cbt);
			 * //ct.setSimpleColumn(120f, 500f, 250f, 780f);
			 * if(StringUtils.isNotEmpty(abMotionBrief.getFormTypeDesc()) &&
			 * abMotionBrief.getFormTypeDesc().equals("APP")){ myText = new
			 * Phrase("Matthew Salyer, CLERK", helvetica8BoldBlue);
			 * 
			 * }else{ myText = new Phrase("Penny Shrum, CLERK", helvetica8BoldBlue);
			 * 
			 * }
			 * 
			 * ctt.setAlignment(Element.ALIGN_RIGHT); //Paragraph p=new
			 * Paragraph("FILED                             "); ctt.setSimpleColumn(myText,
			 * 820f, 550f, 250f, 690f, 10, Element.ALIGN_CENTER); ctt.go(); cbt.endText();
			 */

			pdfStamper.close();
			pdfReader.close();
			fos.write(baos.toByteArray());

			fos.close();

			MultipartEntityBuilder builder = MultipartEntityBuilder.create();

			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, abMotionBrief.getFileName());

			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = "";
			String receivedDate = "";

			String uName = "";
			if (null != abMotionBrief.getLoginUserId() && null != user) {
				if (null != user.getFirstName()) {
					uName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					uName += " " + user.getLastName();
				}
			}

			if (null == abMotionBrief.getDocketNo()) {
				abMotionBrief.setDocketNo("");
			}

			if (null == abMotionBrief.getWcTypeDesc()) {
				abMotionBrief.setWcTypeDesc("");
			}
			if (null == abMotionBrief.getWcSubTypeDesc()) {
				abMotionBrief.setWcSubTypeDesc("");
			}
			if (null == abMotionBrief.getFormTypeDesc()) {
				abMotionBrief.setFormTypeDesc("");
			}
			if (null != abMotionBrief.getReceivedDate()) {
				receivedDate = df.format(abMotionBrief.getReceivedDate());
			}
			if (null == abMotionBrief.getLoginUserName()) {
				abMotionBrief.setLoginUserName(uName);
			}
			if (null != abMotionBrief.getDateOfInjury()) {
				dateofInjury = df.format(abMotionBrief.getDateOfInjury());
			}

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + abMotionBrief.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + abMotionBrief.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + abMotionBrief.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + abMotionBrief.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ abMotionBrief.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + abMotionBrief.getWcTypeDesc() + "\"}"
					+ ",{\"name\":56,\"value\":\"" + abMotionBrief.getWcSubTypeDesc() + "\"}"
					+ ",{\"name\":32,\"value\":\"" + abMotionBrief.getFormTypeDesc() + "\"}"
					+ ",{\"name\":196,\"value\":\"" + abMotionBrief.getLoginUserName() + "\"}"
					+ ",{\"name\":63,\"value\":\"" + receivedDate + "\"}" + ",{\"name\":195,\"value\":\"NO\"}"
					+ "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";

			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;

			HttpPost indexPost = new HttpPost(url);

			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");
		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}

		String uploadModule = "Appeals Board Motion Brief";
		dao.createCaseSummaryRecord(
				ClaimsMapper.claimSummaryEntityMapper(createClaimSummary(claim, abMotionBrief.getWcTypeDesc(),
						abMotionBrief.getWcSubTypeDesc(), uploadModule, abMotionBrief.getLoginUserId())));

	}

	@Override
	public String uploadMotionCourtDocumentWithIndexFields(ABMotion abMotion, Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		uploadMotionDocumentByCourt(abMotion, claim, envSmartUrl, smartDatabase, smartCourtArchive);

		return "success";
	}

	private void uploadMotionDocumentByCourt(ABMotion abMotion, Claim claim, String envSmartUrl, String smartDatabase,
			String smartArchive) throws ApplicationException {
		JSONObject content;
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			byte b[] = new byte[1000];

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);

			FileOutputStream fos = new FileOutputStream(tempFile);
			PdfReader pdfReader = new PdfReader(abMotion.getAttachmentContent());
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			Rectangle r = pdfReader.getPageSize(1);

			Float pageWidth = r.getWidth();
			Float pageHeight = r.getHeight();

			Float temp = 1f;
			if (pageWidth > pageHeight) {
				temp = pageWidth;
				pageWidth = pageHeight;
				pageHeight = pageWidth;
				temp = 1f;
			} else {
				/*
				 * temp = pageHeight; pageHeight = pageWidth; pageWidth = pageHeight; temp =1f;
				 */
			}
			Float multiplierWidth = 1f;
			Float multiplierHeight = 1f;

			multiplierHeight = (float) (pageHeight / (792.0));
			multiplierWidth = (float) (pageWidth / (612.0));

			Float fontMultiplier = multiplierHeight;

			BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED);
			PdfStamper pdfStamper = new PdfStamper(pdfReader, baos);
			// pdfStamper.insertPage(1, PageSize.A4);

			FontFactory.register("/templates/Times_New_Roman_Bold.ttf", "Times_New_Roman_Bold_Font");
			com.itextpdf.text.Font helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8,
					BaseColor.RED);
			// com.itextpdf.text.Font helvetica8BoldBlue =
			// FontFactory.getFont("Times-Roman", 27, BaseColor.RED);
			PdfContentByte cbt = pdfStamper.getOverContent(1);

			User user = adminService.getUser(abMotion.getLoginUserId(), "User");

			boolean internalUser = false;
			List<Module> modules = user.getModules();

			for (Module module : modules) {
				if (StringUtils.isNotBlank(module.getModuleName()) && module.getModuleName().equals("Appeals")) {
					if (StringUtils.isNotBlank(abMotion.getFormTypeDesc())
							&& abMotion.getFormTypeDesc().equals("APP")) {
						List<Role> roles = module.getRoles();
						for (Role role : roles) {
							if (role.getRoleName().equals("Appeal Board Clerk")) {
								internalUser = true;
								break;
							}
						}
					}
				} else if (!internalUser && StringUtils.isNotBlank(module.getModuleName())
						&& module.getModuleName().equals("Courts")) {
					if (StringUtils.isNotBlank(abMotion.getFormTypeDesc())
							&& !abMotion.getFormTypeDesc().equals("APP")) {
						List<Role> roles = module.getRoles();
						for (Role role : roles) {
							if (role.getRoleName().equals("Court Clerk")) {
								internalUser = true;
								break;
							}
						}
					}
				}

			}

			Phrase myText = null;
			ColumnText ctt = null;
			/*
			 * if(internalUser == false){ cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
			 * cbt.setLeading(1.2f);
			 * 
			 * // cbt.setTextMatrix(36, 770); ctt = new ColumnText(cbt);
			 * //ct.setSimpleColumn(120f, 500f, 250f, 780f); myText = new
			 * Phrase("ELECTRONICALLY", helvetica8BoldBlue);
			 * ctt.setAlignment(Element.ALIGN_RIGHT); // Paragraph p=new
			 * Paragraph("FILED "); ctt.setSimpleColumn(myText, 820f, 600f, 250f, 770f, 8,
			 * Element.ALIGN_CENTER); //ctt.setSimpleColumn(myText, 580,750, 400, 100, 10,
			 * Element.ALIGN_RIGHT); ctt.go(); cbt.endText();
			 * 
			 * }
			 */
			cbt = pdfStamper.getOverContent(1);
			/* cbt.beginText(); */
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 16 * fontMultiplier, BaseColor.RED);
			/*
			 * cbt.setFontAndSize(bf, 16); cbt.setLeading(1.2f);
			 * cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("FILED", helvetica8BoldBlue);

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.96f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 820f, 600f, 250f, 755f, 8, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580,750, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 13 * fontMultiplier, BaseColor.RED);
			String dt = new SimpleDateFormat("MMM dd, yyyy")
					.format(new SimpleDateFormat("MM-dd-yyyy").parse(abMotion.getReceivedDateStr()));
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 13); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase(dt, helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.945f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 740f, 8, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 12 * fontMultiplier, BaseColor.RED);
			dt = new SimpleDateFormat("hh:mm a").format(Calendar.getInstance().getTime());
			String dt2 = new SimpleDateFormat("z").format(Calendar.getInstance().getTime());
			String timeZone = "";

			if (dt2.equalsIgnoreCase("CST") || dt2.equalsIgnoreCase("CDT")) {
				timeZone = "CT";
			} else {
				timeZone = "ET";
			}
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 12); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);

			SimpleDateFormat sdf = new SimpleDateFormat("H:mm");

			if (abMotion.getReceivedTime() != null) {
				Date dateObj = sdf.parse(abMotion.getReceivedTime());
				// System.out.println(dateObj);
				// System.out.println(new SimpleDateFormat("hh:mm a").format(dateObj));

				myText = new Phrase(new SimpleDateFormat("hh:mm").format(dateObj) + " " + abMotion.getReceivedTimeAMPM()
						+ "(" + abMotion.getReceivedTimeZone() + ")", helvetica8BoldBlue);

			} else {
				myText = new Phrase(dt + /* " " + attachement.getReceivedTimeAMPM() + */ "(" + timeZone + ")",
						helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.932f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 730f, 10,
			// Element.ALIGN_CENTER);
			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			user = adminService.getUser(abMotion.getLoginUserId(), null);
			String mediatorName = "";
			if (null != claim.getMediator() && null != user) {
				if (null != user.getFirstName()) {
					mediatorName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					mediatorName += " " + user.getLastName();
				}
			}
			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(abMotion.getFormTypeDesc()) && abMotion.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("TENNESSEE", helvetica8BoldBlue);
			} else {
				myText = new Phrase("TENNESSEE COURT OF", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 720f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.92f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);f
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("WORKERS' COMPENSATION", helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 710f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.908f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);

			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(abMotion.getFormTypeDesc()) && abMotion.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("APPEALS BOARD", helvetica8BoldBlue);
			} else {
				myText = new Phrase("CLAIMS", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 820f, 550f, 250f, 700f, 7, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.892f * pageHeight,
					7 * fontMultiplier, Element.ALIGN_CENTER);
			ctt.go();
			/* cbt.endText(); */

			/*
			 * cbt = pdfStamper.getOverContent(1); helvetica8BoldBlue =
			 * FontFactory.getFont("Times_New_Roman_Bold_Font", 8, BaseColor.RED);
			 * 
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED); //
			 * cbt.setTextMatrix(36, 770); ctt = new ColumnText(cbt);
			 * //ct.setSimpleColumn(120f, 500f, 250f, 780f);
			 * if(StringUtils.isNotEmpty(abMotion.getFormTypeDesc()) &&
			 * abMotion.getFormTypeDesc().equals("APP")){ myText = new
			 * Phrase("Matthew Salyer, CLERK", helvetica8BoldBlue);
			 * 
			 * }else{ myText = new Phrase("Penny Shrum, CLERK", helvetica8BoldBlue);
			 * 
			 * }
			 * 
			 * ctt.setAlignment(Element.ALIGN_RIGHT); //Paragraph p=new
			 * Paragraph("FILED                             "); ctt.setSimpleColumn(myText,
			 * 820f, 550f, 250f, 690f, 10, Element.ALIGN_CENTER); ctt.go(); cbt.endText();
			 */

			pdfStamper.close();
			pdfReader.close();
			fos.write(baos.toByteArray());

			fos.close();

			MultipartEntityBuilder builder = MultipartEntityBuilder.create();

			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, abMotion.getFileName());

			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = "";
			String receivedDate = "";

			String uName = "";
			if (null != abMotion.getLoginUserId() && null != user) {
				if (null != user.getFirstName()) {
					uName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					uName += " " + user.getLastName();
				}
			}

			if (null == abMotion.getDocketNo()) {
				abMotion.setDocketNo("");
			}

			if (null == abMotion.getWcTypeDesc()) {
				abMotion.setWcTypeDesc("");
			}
			if (null == abMotion.getWcSubTypeDesc()) {
				abMotion.setWcSubTypeDesc("");
			}
			if (null == abMotion.getFormTypeDesc()) {
				abMotion.setFormTypeDesc("");
			}
			if (null != abMotion.getReceivedDate()) {
				receivedDate = df.format(abMotion.getReceivedDate());
			}
			if (null == abMotion.getLoginUserName()) {
				abMotion.setLoginUserName(uName);
			}
			if (null != abMotion.getDateOfInjury()) {
				dateofInjury = df.format(abMotion.getDateOfInjury());
			}

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + abMotion.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + abMotion.getStateFileYear() + "\"}" + ",{\"name\":60,\"value\":\""
					+ abMotion.getStateFileNumber() + "\"}" + ",{\"name\":67,\"value\":\"" + abMotion.getRfaId() + "\"}"
					+ ",{\"name\":121,\"value\":\"" + abMotion.getSsn() + "\"}" + ",{\"name\":28,\"value\":\""
					+ dateofInjury + "\"}" + ",{\"name\":129,\"value\":\"" + abMotion.getWcTypeDesc() + "\"}"
					+ ",{\"name\":56,\"value\":\"" + abMotion.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ abMotion.getFormTypeDesc() + "\"}" + ",{\"name\":196,\"value\":\"" + abMotion.getLoginUserName()
					+ "\"}" + ",{\"name\":63,\"value\":\"" + receivedDate + "\"}" + ",{\"name\":195,\"value\":\"NO\"}"
					+ "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";

			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;

			HttpPost indexPost = new HttpPost(url);

			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");
		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}
		// if(!abMotion.getIsEdit()){
		abMotion = saveABMotion(abMotion);
		// }

		String uploadModule = "Appeals Board Motion";
		dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(createClaimSummary(claim,
				abMotion.getWcTypeDesc(), abMotion.getWcSubTypeDesc(), uploadModule, abMotion.getLoginUserId())));

		sendABMotionFileUploadNotification(abMotion, claim);
	}

	@Override
	public ABMotion saveABMotion(ABMotion abMotion) throws ApplicationException {
		return decisionService.createOrUpdateABMotion(abMotion);
	}

	@Override
	public ABMotionBrief saveABMotionBrief(ABMotionBrief abMotionBrief) throws ApplicationException {
		return decisionService.createOrUpdateABMotionBrief(abMotionBrief);
	}

	private void uploadDocumentByCourt(Attachment attachement, Claim claim, String envSmartUrl, String smartDatabase,
			String smartArchive) throws ApplicationException {
		JSONObject content;
		String uploadModule = "";
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs/16/archives/78/documents/"+docId+"/Copy?DestinationArchive=101&SecureID="+hashValue+"&Token="+
			// token +"");

			/*
			 * BufferedWriter bufWriter = new BufferedWriter(new FileWriter(
			 * "C:/work/pdf/destination.pdf"));
			 */

			byte b[] = new byte[1000];

			User user = adminService.getUser(attachement.getLoginUserId(), "User");

			// String pdfFileName = "C:/work/pdf/destination.pdf"; //Static test file
			// InputStream inputStream = new FileInputStream(pdfFileName);

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);

			try (FileOutputStream fos = new FileOutputStream(tempFile)) {

				if (attachement.getWcTypeDesc().equalsIgnoreCase("DCN")
						&& attachement.getWcSubTypeDesc().equalsIgnoreCase("DCN PDADR")) {
					fos.write(attachement.getAttachmentContent());

				} else {
					PdfReader pdfReader = new PdfReader(attachement.getAttachmentContent());
					ByteArrayOutputStream baos = new ByteArrayOutputStream();

					Rectangle r = pdfReader.getPageSize(1);

					Float pageWidth = r.getWidth();
					Float pageHeight = r.getHeight();

					Float temp = 1f;
					if (pageWidth > pageHeight) {
						temp = pageWidth;
						pageWidth = pageHeight;
						pageHeight = pageWidth;
						temp = 1f;
					} else {
						/*
						 * temp = pageHeight; pageHeight = pageWidth; pageWidth = pageHeight; temp =1f;
						 */
					}
					Float multiplierWidth = 1f;
					Float multiplierHeight = 1f;

					multiplierHeight = (float) (pageHeight / (792.0));
					multiplierWidth = (float) (pageWidth / (612.0));

					Float fontMultiplier = multiplierHeight;

					BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED);
					PdfStamper pdfStamper = new PdfStamper(pdfReader, baos);
					// pdfStamper.insertPage(1, PageSize.A4);

					FontFactory.register("/templates/Times_New_Roman_Bold.ttf", "Times_New_Roman_Bold_Font");
					com.itextpdf.text.Font helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8,
							BaseColor.RED);
					// com.itextpdf.text.Font helvetica8BoldBlue =
					// FontFactory.getFont("Times-Roman", 27, BaseColor.RED);
					PdfContentByte cbt = pdfStamper.getOverContent(1);

					boolean internalUser = false;
					List<Module> modules = user.getModules();

					for (Module module : modules) {
						if (StringUtils.isNotBlank(module.getModuleName())
								&& module.getModuleName().equals("Appeals")) {
							if (StringUtils.isNotBlank(attachement.getFormTypeDesc())
									&& attachement.getFormTypeDesc().equals("APP")) {
								List<Role> roles = module.getRoles();
								for (Role role : roles) {
									if (role.getRoleName().equals("Appeal Board Clerk")) {
										internalUser = true;

										break;
									}
								}
							}

						} else if (!internalUser && StringUtils.isNotBlank(module.getModuleName())
								&& module.getModuleName().equals("Courts")) {
							if (StringUtils.isNotBlank(attachement.getFormTypeDesc())
									&& !attachement.getFormTypeDesc().equals("APP")) {
								List<Role> roles = module.getRoles();
								for (Role role : roles) {
									if (role.getRoleName().equals("Court Clerk")) {
										internalUser = true;
										break;
									}
								}
							}
						}

					}

					Phrase myText = null;
					ColumnText ctt = null;
					/*
					 * if(internalUser == false){ cbt.beginText();
					 * 
					 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
					 * cbt.setLeading(1.2f);
					 * 
					 * // cbt.setTextMatrix(36, 770); ctt = new ColumnText(cbt);
					 * //ct.setSimpleColumn(120f, 500f, 250f, 780f); myText = new
					 * Phrase("ELECTRONICALLY", helvetica8BoldBlue);
					 * ctt.setAlignment(Element.ALIGN_RIGHT); // Paragraph p=new
					 * Paragraph("FILED "); ctt.setSimpleColumn(myText, 820f, 600f, 250f, 770f, 8,
					 * Element.ALIGN_CENTER); //ctt.setSimpleColumn(myText, 580,750, 400, 100, 10,
					 * Element.ALIGN_RIGHT); ctt.go(); cbt.endText();
					 * 
					 * }
					 */
					cbt = pdfStamper.getOverContent(1);
					// cbt.beginText();
					helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 16 * fontMultiplier,
							BaseColor.RED);
					// cbt.setFontAndSize(bf, 16);
					// cbt.setLeading(1.2f);
					// cbt.setColorFill(BaseColor.RED);
					// cbt.setTextMatrix(36, 770);
					ctt = new ColumnText(cbt);
					// ct.setSimpleColumn(120f, 500f, 250f, 780f);
					myText = new Phrase("FILED", helvetica8BoldBlue);

					// ctt.setAlignment(Element.ALIGN_RIGHT);
					// Paragraph p=new Paragraph("FILED ");
					// if(pageWidth > pageHeight){
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 1.08f*pageHeight,
					// 0.96f*pageWidth, 1.17f*pageHeight, 8*fontMultiplier, Element.ALIGN_CENTER);
					// } else {

					ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth,
							0.96f * pageHeight, 8 * fontMultiplier, Element.ALIGN_CENTER);
					// }
					// ctt.setSimpleColumn(myText, 820f*multiplierWidth, 600f*multiplierWidth,
					// 250f*multiplierWidth, 755f*multiplierWidth, 8*fontMultiplier,
					// Element.ALIGN_CENTER);
					// ctt.setSimpleColumn(myText, 580,750, 400, 100, 10, Element.ALIGN_RIGHT);
					ctt.go();
					// cbt.endText();

					cbt = pdfStamper.getOverContent(1);
					helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 13 * fontMultiplier,
							BaseColor.RED);
					//As per Zendesk Ticket Z91965 changes the date to be picked from system date rather than recivedDate String dt = new SimpleDateFormat("MMM dd, yyyy").format(new SimpleDateFormat("MM-dd-yyyy").parse(attachement.getReceivedDate()));
					// String dt =new SimpleDateFormat("MMM dd, yyyy").format(Calendar.getInstance().getTime());
		
					//Correction to Zendesk Ticket Z91965  - external users need to use system date, but internal users need to use the received date
					 String dt =new SimpleDateFormat("MMM dd, yyyy").format(Calendar.getInstance().getTime());  //dt is system date
					 String dt3 = new SimpleDateFormat("MMM dd, yyyy").format(new SimpleDateFormat("MM-dd-yyyy").parse(attachement.getReceivedDate())); //dt2 is received date
					
					 
					 /*
					 * cbt.beginText();
					 * 
					 * cbt.setFontAndSize(bf, 13); cbt.setColorFill(BaseColor.RED);
					 */
					// cbt.setTextMatrix(36, 770);
					ctt = new ColumnText(cbt);
					// ct.setSimpleColumn(120f, 500f, 250f, 780f);
					
					//Correction to Zendesk Ticket Z91965  - added if stmt to check for internal vs external user
					//myText = new Phrase(dt, helvetica8BoldBlue);
					
					if (attachement.getReceivedDate() != null) {
						myText = new Phrase(dt3, helvetica8BoldBlue);
					} else {
						myText = new Phrase(dt, helvetica8BoldBlue);
					}
					
					/* ctt.setAlignment(Element.ALIGN_RIGHT); */
					// Paragraph p=new Paragraph("FILED ");
					// ctt.setSimpleColumn(myText, 820f*multiplierWidth, 550f*multiplierWidth,
					// 250f*multiplierWidth, 740f*multiplierWidth, 8*fontMultiplier,
					// Element.ALIGN_CENTER);
					// if(pageWidth > pageHeight){
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 1.08f*pageHeight,
					// 0.96f*pageWidth, 1.154f*pageHeight, 8*fontMultiplier, Element.ALIGN_CENTER);
					// } else {

					ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth,
							0.945f * pageHeight, 8 * fontMultiplier, Element.ALIGN_CENTER);
					// }
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 0.8f*pageHeight,
					// 0.96f*pageWidth, 0.945f*pageHeight, 8*fontMultiplier, Element.ALIGN_CENTER);
					// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
					ctt.go();
					/* cbt.endText(); */

					cbt = pdfStamper.getOverContent(1);
					helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 12 * fontMultiplier,
							BaseColor.RED);
					dt = new SimpleDateFormat("hh:mm a").format(Calendar.getInstance().getTime());
					String dt2 = new SimpleDateFormat("z").format(Calendar.getInstance().getTime());
					String timeZone = "";

					if (dt2.equalsIgnoreCase("CST") || dt2.equalsIgnoreCase("CDT")) {
						timeZone = "CT";
					} else {
						timeZone = "ET";
					}
					// dt = new Simpl*fontMultiplier, BaseColor.REDh:mm" ).format(
					// Calendar.getInstance().getTime() );
					/*
					 * cbt.beginText();
					 * 
					 * cbt.setFontAndSize(bf, 12); cbt.setColorFill(BaseColor.RED);
					 */
					// cbt.setTextMatrix(36, 770);
					ctt = new ColumnText(cbt);
					// ct.setSimpleColumn(120f, 500f, 250f, 780f);

					SimpleDateFormat sdf = new SimpleDateFormat("H:mm");
					if (attachement.getReceivedTime() != null) {
						Date dateObj = sdf.parse(attachement.getReceivedTime());
						// System.out.println(dateObj);
						// System.out.println(new SimpleDateFormat("hh:mm a").format(dateObj));

						myText = new Phrase(new SimpleDateFormat("hh:mm").format(dateObj) + " "
								+ attachement.getReceivedTimeAMPM() + "(" + attachement.getReceivedTimeZone() + ")",
								helvetica8BoldBlue);
					} else {
						myText = new Phrase(dt + /* " " + attachement.getReceivedTimeAMPM() + */ "(" + timeZone + ")",
								helvetica8BoldBlue);
					}

					/* ctt.setAlignment(Element.ALIGN_RIGHT); */
					// Paragraph p=new Paragraph("FILED ");
					// ctt.setSimpleColumn(myText, 820f*multiplierWidth, 550f*multiplierWidth,
					// 250f*multiplierWidth, 730f*multiplierWidth, 10*fontMultiplier,
					// Element.ALIGN_CENTER);
					// if(pageWidth > pageHeight){
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 1.08f*pageHeight,
					// 0.96f*pageWidth, 1.14f*pageHeight, 10*fontMultiplier, Element.ALIGN_CENTER);
					// } else {
					ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth,
							0.932f * pageHeight, 10 * fontMultiplier, Element.ALIGN_CENTER);
					// }
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 0.8f*pageHeight,
					// 0.96f*pageWidth, 0.932f*pageHeight, 10*fontMultiplier, Element.ALIGN_CENTER);
					// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
					ctt.go();
					/* cbt.endText(); */

					User mediatorUser = adminService.getUser(claim.getMediator(), null);
					String mediatorName = "";
					if (null != claim.getMediator() && null != mediatorUser) {
						if (null != mediatorUser.getFirstName()) {
							mediatorName += mediatorUser.getFirstName();
						}
						if (null != mediatorUser.getLastName()) {
							mediatorName += " " + mediatorUser.getLastName();
						}
					}
					cbt = pdfStamper.getOverContent(1);
					helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier,
							BaseColor.RED);

					/*
					 * cbt.beginText();
					 * 
					 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
					 */
					// cbt.setTextMatrix(36, 770);
					ctt = new ColumnText(cbt);
					// ct.setSimpleColumn(120f, 500f, 250f, 780f);
					if (StringUtils.isNotEmpty(attachement.getFormTypeDesc())
							&& attachement.getFormTypeDesc().equals("APP")) {
						myText = new Phrase("TENNESSEE", helvetica8BoldBlue);
					} else {
						myText = new Phrase("TENNESSEE COURT OF", helvetica8BoldBlue);
					}

					/* ctt.setAlignment(Element.ALIGN_RIGHT); */
					// Paragraph p=new Paragraph("FILED ");
					// ctt.setSimpleColumn(myText, 820f*multiplierWidth, 550f*multiplierWidth,
					// 250f*multiplierWidth, 720f*multiplierWidth, 10*fontMultiplier,
					// Element.ALIGN_CENTER);
					// if(pageWidth > pageHeight){
					// ctt.setSimpleColumn(myText, 0.72f*pageWidth, 1.08f*pageHeight,
					// 0.99f*pageWidth, 1.127f*pageHeight, 10*fontMultiplier, Element.ALIGN_CENTER);
					// } else {
					ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth,
							0.92f * pageHeight, 10 * fontMultiplier, Element.ALIGN_CENTER);
					// }
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 0.8f*pageHeight,
					// 0.96f*pageWidth, 0.92f*pageHeight, 10*fontMultiplier, Element.ALIGN_CENTER);
					ctt.go();
					/* cbt.endText(); */

					cbt = pdfStamper.getOverContent(1);
					helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier,
							BaseColor.RED);

					/*
					 * cbt.beginText();
					 * 
					 * cbt.setFontAndSize(bf, 7); cbt.setColorFill(BaseColor.RED);
					 */
					// cbt.setTextMatrix(36, 770);f
					ctt = new ColumnText(cbt);
					// ct.setSimpleColumn(120f, 500f, 250f, 780f);
					myText = new Phrase("WORKERS' COMPENSATION", helvetica8BoldBlue);
					/* ctt.setAlignment(Element.ALIGN_RIGHT); */
					// Paragraph p=new Paragraph("FILED ");
					// ctt.setSimpleColumn(myText, 820f*multiplierWidth, 550f*multiplierWidth,
					// 250f*multiplierWidth, 710f*multiplierWidth, 10*fontMultiplier,
					// Element.ALIGN_CENTER);
					// if(pageWidth > pageHeight){
					// ctt.setSimpleColumn(myText, 0.72f*pageWidth, 1.08f*pageHeight,
					// 0.99f*pageWidth, 1.114f*pageHeight, 10*fontMultiplier, Element.ALIGN_CENTER);
					// } else {
					ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth,
							0.908f * pageHeight, 10 * fontMultiplier, Element.ALIGN_CENTER);
					// }
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 0.8f*pageHeight,
					// 0.96f*pageWidth, 0.908f*pageHeight, 10*fontMultiplier, Element.ALIGN_CENTER);
					ctt.go();
					/* cbt.endText(); */

					cbt = pdfStamper.getOverContent(1);
					helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier,
							BaseColor.RED);

					/*
					 * cbt.beginText();
					 * 
					 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED);
					 */
					// cbt.setTextMatrix(36, 770);
					ctt = new ColumnText(cbt);
					// ct.setSimpleColumn(120f, 500f, 250f, 780f);
					if (StringUtils.isNotEmpty(attachement.getFormTypeDesc())
							&& attachement.getFormTypeDesc().equals("APP")) {
						myText = new Phrase("APPEALS BOARD", helvetica8BoldBlue);
					} else {
						myText = new Phrase("CLAIMS", helvetica8BoldBlue);
					}

					/* ctt.setAlignment(Element.ALIGN_RIGHT); */
					// Paragraph p=new Paragraph("FILED ");
					// ctt.setSimpleColumn(myText, 820f*multiplierWidth, 550f*multiplierWidth,
					// 250f*multiplierWidth, 700f*multiplierWidth, 7*fontMultiplier,
					// Element.ALIGN_CENTER);
					// if(pageWidth > pageHeight){
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 1.08f*pageHeight,
					// 0.96f*pageWidth, 1.098f*pageHeight, 7*fontMultiplier, Element.ALIGN_CENTER);
					// } else {
					ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth,
							0.892f * pageHeight, 7 * fontMultiplier, Element.ALIGN_CENTER);
					// }
					// ctt.setSimpleColumn(myText, 0.75f*pageWidth, 0.8f*pageHeight,
					// 0.96f*pageWidth, 0.896f*pageHeight, 7*fontMultiplier, Element.ALIGN_CENTER);
					ctt.go();
					/* cbt.endText(); */

					/*
					 * cbt = pdfStamper.getOverContent(1); helvetica8BoldBlue =
					 * FontFactory.getFont("Times_New_Roman_Bold_Font", 8, BaseColor.RED);
					 * 
					 * cbt.beginText();
					 * 
					 * cbt.setFontAndSize(bf, 10); cbt.setColorFill(BaseColor.RED); //
					 * cbt.setTextMatrix(36, 770); ctt = new ColumnText(cbt);
					 * //ct.setSimpleColumn(120f, 500f, 250f, 780f);
					 * if(StringUtils.isNotEmpty(attachement.getFormTypeDesc()) &&
					 * attachement.getFormTypeDesc().equals("APP")){ myText = new
					 * Phrase("Matthew Salyer, CLERK", helvetica8BoldBlue);
					 * 
					 * }else{ myText = new Phrase("Penny Shrum, CLERK", helvetica8BoldBlue);
					 * 
					 * }
					 * 
					 * ctt.setAlignment(Element.ALIGN_RIGHT); //Paragraph p=new
					 * Paragraph("FILED                             "); ctt.setSimpleColumn(myText,
					 * 820f, 550f, 250f, 690f, 10, Element.ALIGN_CENTER); ctt.go(); cbt.endText();
					 */

					/*
					 * PdfContentByte cb = pdfStamper.getOverContent(1);
					 * 
					 * 
					 * cb.beginText();
					 * 
					 * cb.setFontAndSize(bf, 27); cb.setColorFill(BaseColor.RED);
					 * cb.setTextMatrix(36, 770); ColumnText ct = new ColumnText(cb);
					 * ct.setSimpleColumn(120f, 500f, 250f, 780f);
					 * ct.setAlignment(Element.ALIGN_RIGHT); Paragraph p=new
					 * Paragraph("FILED                             "); ct.addElement(p);
					 * 
					 * ct.go(); cb.endText(); PdfContentByte cb1 = pdfStamper.getOverContent(1);
					 * cb1.beginText();
					 * 
					 * cb1.setFontAndSize(bf, 20); cb1.setColorFill(BaseColor.RED);
					 * cb1.setTextMatrix(36, 770); ColumnText ct1 = new ColumnText(cb1);
					 * ct1.setSimpleColumn(120f, 500f, 250f, 780f);
					 * ct1.setAlignment(Element.ALIGN_RIGHT); Paragraph p1=new
					 * Paragraph("           " + dt + "                     "); ct1.addElement(p1);
					 * 
					 * 
					 * ct1.go(); cb1.endText(); PdfContentByte cb2 = pdfStamper.getOverContent(1);
					 * cb2.beginText();
					 * 
					 * cb2.setFontAndSize(bf, 15); cb2.setColorFill(BaseColor.RED);
					 * cb2.setTextMatrix(36, 770); ColumnText ct2 = new ColumnText(cb);
					 * ct2.setSimpleColumn(120f, 500f, 250f, 780f);
					 * ct2.setAlignment(Element.ALIGN_RIGHT);
					 * 
					 * 
					 * // ct.setSimpleColumn(300, 1000, 780, 317, 15, Element.ALIGN_RIGHT);
					 * cb.showTextAligned(PdfContentByte.ALIGN_CENTER, " FILED\n", 250, 700, 0);
					 * cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
					 * " TENNESSEE  WORKERS’ COMPENSATION \n", 250, 700, 0);
					 * cb.showTextAligned(PdfContentByte.ALIGN_CENTER, " FILED\n", 250, 700, 0);
					 * cb.showTextAligned(PdfContentByte.ALIGN_CENTER, " FILED\n", 250, 700, 0);
					 * cb.showTextAligned(PdfContentByte.ALIGN_CENTER, " FILED\n", 250, 700, 0);
					 * 
					 * 
					 * 
					 * 
					 * Paragraph p2=new Paragraph("                                 TENNESSEE " +
					 * "WORKERS' COMPENSATION "+ " APPEALS BOARD "+ mediatorName+ ", CLERK");
					 * 
					 * 
					 * 
					 * 
					 * ct2.addElement(p2);
					 * 
					 * 
					 * ct2.go(); cb2.endText();
					 */
					// cb.rectangle(120, 500, 130, 280);
					// cb.stroke();
					// cb.showText(str);
					/*
					 * cb.showText("TENNESSEE  WORKERS’ COMPENSATION \n");
					 * cb.showText("TENNESSEE  WORKERS’ COMPENSATION \n");
					 * cb.showText("TENNESSEE  WORKERS’ COMPENSATION \n");
					 * cb.showText("TENNESSEE  WORKERS’ COMPENSATION \n");
					 * cb.showText("TENNESSEE  WORKERS’ COMPENSATION \n");
					 */
					// cb.endText();
					// pdfStamper.addAnnotation(PdfAnnotation.createText(pdfStamper.getWriter(), new
					// Rectangle(30f, 750f,
					// 80f, 800f), "inserted page", "This page is the title page.", true, null), 1);

					pdfStamper.close();

					pdfReader.close();
					fos.write(baos.toByteArray());

					fos.close();
				}
			} catch (Exception e) {
				throw new ApplicationException("Error while uploading the document ");
			}

			/*
			 * FileOutputStream fos = new FileOutputStream(tempFile);
			 * fos.write(attachement.getAttachmentContent());
			 */

			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
			// builder.addPart("File", new FileBody(new File(pdfFileName)));
			// b = attachement.getAttachmentContent();
			/*
			 * ContentBody cd = new InputStreamBody(new
			 * ByteArrayInputStream(attachement.getAttachmentContent()),
			 * attachement.getUploadedFile().getFileName());
			 * 
			 * builder.addPart("File", cd);
			 */
			// builder.setMode(HttpMultipartMode.BROWSER_COMPATIBLE);
			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, attachement.getFileName());
			// builder.addTextBody("text", message, ContentType.DEFAULT_BINARY);
			// builder.addPart("File", tempFile);
			// builder.addPart("File", new
			// InputStreamBody(attachement.getUploadedFile().getInputstream(),attachement.getUploadedFile().getFileName()));
			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			// We need the server's file name, so get that out of the data returned.
			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = "";
			String receivedDate = "";

			String uName = "";
			if (null != attachement.getLoginUserId() && null != user) {
				if (null != user.getFirstName()) {
					uName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					uName += " " + user.getLastName();
				}
			}
			if (null != attachement.getDateOfInjury()) {
				dateofInjury = df.format(attachement.getDateOfInjury());
			}

			if (null == attachement.getDocketNo()) {
				attachement.setDocketNo("");
			}
			if (null == attachement.getStateFileYear()) {
				attachement.setStateFileYear("");
			}
			if (null == attachement.getStateFileNumber()) {
				attachement.setStateFileNumber("");
			}
			if (null == attachement.getRfaId()) {
				attachement.setRfaId("");
			}
			if (null == attachement.getSsn()) {
				attachement.setSsn("");
			}
			if (null == attachement.getWcTypeDesc()) {
				attachement.setWcTypeDesc("");
			}
			if (null == attachement.getWcSubTypeDesc()) {
				attachement.setWcSubTypeDesc("");
			}
			if (null == attachement.getFormTypeDesc()) {
				attachement.setFormTypeDesc("");
			}
			if (null == attachement.getLoginUserName()) {
				attachement.setLoginUserName(uName);
			}
			if (null == attachement.getReceivedDate()) {
				Date dat = new Date();
				receivedDate = df.format(dat);
			} else {
				df = new SimpleDateFormat("MM-dd-yyyy");
				Date recDate = df.parse(attachement.getReceivedDate());
				df = new SimpleDateFormat("MM/dd/yyyy");
				receivedDate = df.format(recDate);
			}

			uploadModule = attachement.getUpdatedModule();

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + attachement.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + attachement.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + attachement.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + attachement.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ attachement.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + attachement.getWcTypeDesc() + "\"}" + ",{\"name\":56,\"value\":\""
					+ attachement.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ attachement.getFormTypeDesc() + "\"}" + ",{\"name\":196,\"value\":\""
					+ attachement.getLoginUserName() + "\"}" + ",{\"name\":63,\"value\":\"" + receivedDate + "\"}"
					+ ",{\"name\":195,\"value\":\"NO\"}" + "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";
			// StringEntity stringentity = new
			// StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":159,\"VAL\":\"NO\"}],\"files\":[{\"name\":\""+
			// fileNameString + "\"}]}");
			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103?token="
			// + token);
			HttpPost indexPost = new HttpPost(url);
			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/square9api/api/dbs/16/archives/103?token=" +
			// token);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");
		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}

		dao.createCaseSummaryRecord(
				ClaimsMapper.claimSummaryEntityMapper(createClaimSummary(claim, attachement.getWcTypeDesc(),
						attachement.getWcSubTypeDesc(), uploadModule + " Attachment", attachement.getLoginUserId())));

		if (attachement.getWcTypeDesc().equalsIgnoreCase("NOTICES")
				&& attachement.getWcSubTypeDesc().equalsIgnoreCase("SETTLEMENT")) {
			ClaimSummary clmSumm = new ClaimSummary();
			clmSumm.setClaimId(claim.getClaimId());
			Date date = new Date();
			DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
			clmSumm.setEventDate(format.format(date));
			clmSumm.setEventDescription("SETTLEMENT PENDING");

			clmSumm.setEventDetail("SETTLEMENT PENDING");
			clmSumm.setCreateBy(attachement.getLoginUserId());
			clmSumm.setUpdateBy(attachement.getLoginUserId());
			dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(clmSumm));
		} else if ((attachement.getWcTypeDesc().equalsIgnoreCase("COURT ORDER")
				&& (attachement.getWcSubTypeDesc().equalsIgnoreCase("DISMISSAL WITH PREJUDICE")
						|| attachement.getWcSubTypeDesc().equalsIgnoreCase("DISMISSAL WITHOUT PREJUDICE")
						|| attachement.getWcSubTypeDesc().equalsIgnoreCase("COMPENSATION")))) {
			ClaimSummary clmSumm = new ClaimSummary();
			clmSumm.setClaimId(claim.getClaimId());
			Date date = new Date();
			DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
			clmSumm.setEventDate(format.format(date));
			clmSumm.setEventDescription("APPEAL DEADLINES PENDING");

			clmSumm.setEventDetail("APPEAL DEADLINES PENDING");
			clmSumm.setCreateBy(attachement.getLoginUserId());
			clmSumm.setUpdateBy(attachement.getLoginUserId());
			dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(clmSumm));
		}

		sendCourtFileUploadNotification(attachement, claim, uploadModule);
	}

	private void uploadNotificationDocumentByCourt(Attachment attachement, Claim claim, String envSmartUrl,
			String smartDatabase, String smartArchive) throws ApplicationException {
		JSONObject content;
		String uploadModule = "";
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs/16/archives/78/documents/"+docId+"/Copy?DestinationArchive=101&SecureID="+hashValue+"&Token="+
			// token +"");

			/*
			 * BufferedWriter bufWriter = new BufferedWriter(new FileWriter(
			 * "C:/work/pdf/destination.pdf"));
			 */

			byte b[] = new byte[1000];

			// String pdfFileName = "C:/work/pdf/destination.pdf"; //Static test file
			// InputStream inputStream = new FileInputStream(pdfFileName);

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);

			FileOutputStream fos = new FileOutputStream(tempFile);
			PdfReader pdfReader = new PdfReader(attachement.getAttachmentContent());
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			Rectangle r = pdfReader.getPageSize(1);

			Float pageWidth = r.getWidth();
			Float pageHeight = r.getHeight();

			Float temp = 1f;
			if (pageWidth > pageHeight) {
				temp = pageWidth;
				pageWidth = pageHeight;
				pageHeight = pageWidth;
				temp = 1f;
			} else {
				/*
				 * temp = pageHeight; pageHeight = pageWidth; pageWidth = pageHeight; temp =1f;
				 */
			}
			Float multiplierWidth = 1f;
			Float multiplierHeight = 1f;

			multiplierHeight = (float) (pageHeight / (792.0));
			multiplierWidth = (float) (pageWidth / (612.0));

			Float fontMultiplier = multiplierHeight;

			BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.WINANSI, BaseFont.NOT_EMBEDDED);
			PdfStamper pdfStamper = new PdfStamper(pdfReader, baos);
			// pdfStamper.insertPage(1, PageSize.A4);

			FontFactory.register("/templates/Times_New_Roman_Bold.ttf", "Times_New_Roman_Bold_Font");
			com.itextpdf.text.Font helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8,
					BaseColor.RED);
			// com.itextpdf.text.Font helvetica8BoldBlue =
			// FontFactory.getFont("Times-Roman", 27, BaseColor.RED);
			PdfContentByte cbt = pdfStamper.getOverContent(1);

			User user = adminService.getUser(attachement.getLoginUserId(), "User");

			boolean internalUser = false;
			List<Module> modules = user.getModules();

			for (Module module : modules) {
				if (StringUtils.isNotBlank(module.getModuleName()) && module.getModuleName().equals("Appeals")) {
					if (StringUtils.isNotBlank(attachement.getFormTypeDesc())
							&& attachement.getFormTypeDesc().equals("APP")) {
						List<Role> roles = module.getRoles();
						for (Role role : roles) {
							if (role.getRoleName().equals("Appeal Board Clerk")) {
								internalUser = true;

								break;
							}
						}
					}

				} else if (!internalUser && StringUtils.isNotBlank(module.getModuleName())
						&& module.getModuleName().equals("Courts")) {
					if (StringUtils.isNotBlank(attachement.getFormTypeDesc())
							&& !attachement.getFormTypeDesc().equals("APP")) {
						List<Role> roles = module.getRoles();
						for (Role role : roles) {
							if (role.getRoleName().equals("Court Clerk")) {
								internalUser = true;
								break;
							}
						}
					}
				}

			}

			Phrase myText = null;
			ColumnText ctt = null;

			cbt = pdfStamper.getOverContent(1);
			/* cbt.beginText(); */
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 16 * fontMultiplier, BaseColor.RED);
			/*
			 * cbt.setFontAndSize(bf, 16); cbt.setLeading(1.2f);
			 * cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("FILED", helvetica8BoldBlue);

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 760f, 400f, 250f, 805f, 8, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.96f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);

			// ctt.setSimpleColumn(myText, 580,750, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 13, BaseColor.RED);
			String dt = new SimpleDateFormat("MMM dd, yyyy")
					.format(new SimpleDateFormat("MM-dd-yyyy").parse(attachement.getReceivedDate()));// format(
																										// Calendar.getInstance().getTime()
																										// );
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 13); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase(dt, helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 760f, 350f, 250f, 790f, 8, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.945f * pageHeight,
					8 * fontMultiplier, Element.ALIGN_CENTER);

			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 12 * fontMultiplier, BaseColor.RED);
			dt = new SimpleDateFormat("hh:mm a").format(Calendar.getInstance().getTime());
			String dt2 = new SimpleDateFormat("z").format(Calendar.getInstance().getTime());
			String timeZone = "";

			if (dt2.equalsIgnoreCase("CST") || dt2.equalsIgnoreCase("CDT")) {
				timeZone = "CT";
			} else {
				timeZone = "ET";
			}
			// dt = new SimpleDateFormat( "hh:mm" ).format( Calendar.getInstance().getTime()
			// );
			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 12); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);

			SimpleDateFormat sdf = new SimpleDateFormat("H:mm");
			if (attachement.getReceivedTime() != null) {
				Date dateObj = sdf.parse(attachement.getReceivedTime());
				// System.out.println(dateObj);
				// System.out.println(new SimpleDateFormat("hh:mm a").format(dateObj));

				myText = new Phrase(new SimpleDateFormat("hh:mm").format(dateObj) + " "
						+ attachement.getReceivedTimeAMPM() + "(" + attachement.getReceivedTimeZone() + ")",
						helvetica8BoldBlue);
			} else {
				myText = new Phrase(dt + /* " " + attachement.getReceivedTimeAMPM() + */ "(" + timeZone + ")",
						helvetica8BoldBlue);
			}
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 760f, 350f, 250f, 780f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.932f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);

			// ctt.setSimpleColumn(myText, 580, 760, 400, 100, 10, Element.ALIGN_RIGHT);
			ctt.go();
			/* cbt.endText(); */

			User mediatorUser = adminService.getUser(claim.getMediator(), null);
			String mediatorName = "";
			if (null != claim.getMediator() && null != mediatorUser) {
				if (null != mediatorUser.getFirstName()) {
					mediatorName += mediatorUser.getFirstName();
				}
				if (null != mediatorUser.getLastName()) {
					mediatorName += " " + mediatorUser.getLastName();
				}
			}
			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 8); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(attachement.getFormTypeDesc()) && attachement.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("TENNESSEE", helvetica8BoldBlue);
			} else {
				myText = new Phrase("TENNESSEE COURT OF", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 760f, 350f, 250f, 770f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.92f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);

			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 8); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);f
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			myText = new Phrase("WORKERS' COMPENSATION", helvetica8BoldBlue);
			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 760f, 350f, 250f, 760f, 10,
			// Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.72f * pageWidth, 0.8f * pageHeight, 0.99f * pageWidth, 0.908f * pageHeight,
					10 * fontMultiplier, Element.ALIGN_CENTER);

			ctt.go();
			/* cbt.endText(); */

			cbt = pdfStamper.getOverContent(1);
			helvetica8BoldBlue = FontFactory.getFont("Times_New_Roman_Bold_Font", 8 * fontMultiplier, BaseColor.RED);

			/*
			 * cbt.beginText();
			 * 
			 * cbt.setFontAndSize(bf, 8); cbt.setColorFill(BaseColor.RED);
			 */
			// cbt.setTextMatrix(36, 770);
			ctt = new ColumnText(cbt);
			// ct.setSimpleColumn(120f, 500f, 250f, 780f);
			if (StringUtils.isNotEmpty(attachement.getFormTypeDesc()) && attachement.getFormTypeDesc().equals("APP")) {
				myText = new Phrase("APPEALS BOARD", helvetica8BoldBlue);
			} else {
				myText = new Phrase("CLAIMS", helvetica8BoldBlue);
			}

			/* ctt.setAlignment(Element.ALIGN_RIGHT); */
			// Paragraph p=new Paragraph("FILED ");
			// ctt.setSimpleColumn(myText, 760f, 350f, 250f, 750f, 7, Element.ALIGN_CENTER);
			ctt.setSimpleColumn(myText, 0.75f * pageWidth, 0.8f * pageHeight, 0.96f * pageWidth, 0.892f * pageHeight,
					7 * fontMultiplier, Element.ALIGN_CENTER);

			ctt.go();
			/* cbt.endText(); */

			pdfStamper.close();
			pdfReader.close();
			fos.write(baos.toByteArray());
			fos.close();
			MultipartEntityBuilder builder = MultipartEntityBuilder.create();

			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, attachement.getFileName());

			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			// We need the server's file name, so get that out of the data returned.
			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = "";
			String receivedDate = "";

			String uName = "";
			if (null != attachement.getLoginUserId() && null != user) {
				if (null != user.getFirstName()) {
					uName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					uName += " " + user.getLastName();
				}
			}
			if (null != attachement.getDateOfInjury()) {
				dateofInjury = df.format(attachement.getDateOfInjury());
			}

			if (null == attachement.getDocketNo()) {
				attachement.setDocketNo("");
			}
			if (null == attachement.getStateFileYear()) {
				attachement.setStateFileYear("");
			}
			if (null == attachement.getStateFileNumber()) {
				attachement.setStateFileNumber("");
			}
			if (null == attachement.getRfaId()) {
				attachement.setRfaId("");
			}
			if (null == attachement.getSsn()) {
				attachement.setSsn("");
			}
			if (null == attachement.getWcTypeDesc()) {
				attachement.setWcTypeDesc("");
			}
			if (null == attachement.getWcSubTypeDesc()) {
				attachement.setWcSubTypeDesc("");
			}
			if (null == attachement.getFormTypeDesc()) {
				attachement.setFormTypeDesc("");
			}
			if (null == attachement.getLoginUserName()) {
				attachement.setLoginUserName(uName);
			}
			if (null == attachement.getReceivedDate()) {
				Date dat = new Date();
				receivedDate = df.format(dat);
			} else {
				df = new SimpleDateFormat("MM-dd-yyyy");
				Date recDate = df.parse(attachement.getReceivedDate());
				df = new SimpleDateFormat("MM/dd/yyyy");
				receivedDate = df.format(recDate);
			}

			uploadModule = attachement.getUpdatedModule();

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + attachement.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + attachement.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + attachement.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + attachement.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ attachement.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + attachement.getWcTypeDesc() + "\"}" + ",{\"name\":56,\"value\":\""
					+ attachement.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ attachement.getFormTypeDesc() + "\"}" + ",{\"name\":196,\"value\":\""
					+ attachement.getLoginUserName() + "\"}" + ",{\"name\":63,\"value\":\"" + receivedDate + "\"}"
					+ ",{\"name\":195,\"value\":\"NO\"}" + "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";
			// StringEntity stringentity = new
			// StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":159,\"VAL\":\"NO\"}],\"files\":[{\"name\":\""+
			// fileNameString + "\"}]}");
			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103?token="
			// + token);
			HttpPost indexPost = new HttpPost(url);
			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/square9api/api/dbs/16/archives/103?token=" +
			// token);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");
		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}

		dao.createCaseSummaryRecord(
				ClaimsMapper.claimSummaryEntityMapper(createClaimSummary(claim, attachement.getWcTypeDesc(),
						attachement.getWcSubTypeDesc(), uploadModule + " Attachment", attachement.getLoginUserId())));

		// sendCourtFileUploadNotification(attachement,claim, uploadModule);
	}

	private void uploadAppealCourtDocketByCourt(Attachment attachment, Claim claim, String envSmartUrl,
			String smartDatabase, String smartArchive) throws ApplicationException {
		JSONObject content;
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs/16/archives/78/documents/"+docId+"/Copy?DestinationArchive=101&SecureID="+hashValue+"&Token="+
			// token +"");

			/*
			 * BufferedWriter bufWriter = new BufferedWriter(new FileWriter(
			 * "C:/work/pdf/destination.pdf"));
			 */

			byte b[] = new byte[1000];

			// String pdfFileName = "C:/work/pdf/destination.pdf"; //Static test file
			// InputStream inputStream = new FileInputStream(pdfFileName);

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);

			try (FileOutputStream fos = new FileOutputStream(tempFile)) {
				fos.write(attachment.getAttachmentContent());
			} catch (Exception e) {
				throw new ApplicationException("Error while uploading the document ");
			}

			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
			// builder.addPart("File", new FileBody(new File(pdfFileName)));
			// b = attachement.getAttachmentContent();
			/*
			 * ContentBody cd = new InputStreamBody(new
			 * ByteArrayInputStream(attachement.getAttachmentContent()),
			 * attachement.getUploadedFile().getFileName());
			 * 
			 * builder.addPart("File", cd);
			 */
			// builder.setMode(HttpMultipartMode.BROWSER_COMPATIBLE);
			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, attachment.getFileName());
			// builder.addTextBody("text", message, ContentType.DEFAULT_BINARY);
			// builder.addPart("File", tempFile);
			// builder.addPart("File", new
			// InputStreamBody(attachement.getUploadedFile().getInputstream(),attachement.getUploadedFile().getFileName()));
			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			// We need the server's file name, so get that out of the data returned.
			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = "";
			String receivedDate = "";
			User user = adminService.getUser(attachment.getLoginUserId(), "User");
			String uName = "";
			if (null != attachment.getLoginUserId() && null != user) {
				if (null != user.getFirstName()) {
					uName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					uName += " " + user.getLastName();
				}
			}

			attachment.setInjuredWorkerFName(claim.getEmployee().getFirstName());
			attachment.setInjuredWorkerLName(claim.getEmployee().getLastName());
			attachment.setInjuredWorkerMName(claim.getEmployee().getMiddleInit());
			attachment.setSsn(claim.getEmployee().getSsn());

			if (null != attachment.getDateOfInjury()) {
				dateofInjury = df.format(attachment.getDateOfInjury());
			}

			if (null == attachment.getDocketNo()) {
				attachment.setDocketNo("");
			}
			if (null == attachment.getStateFileYear()) {
				attachment.setStateFileYear("");
			}
			if (null == attachment.getStateFileNumber()) {
				attachment.setStateFileNumber("");
			}
			if (null == attachment.getRfaId()) {
				attachment.setRfaId("");
			}
			if (null == attachment.getSsn()) {
				attachment.setSsn("");
			}
			if (null == attachment.getWcTypeDesc()) {
				attachment.setWcTypeDesc("");
			}
			if (null == attachment.getWcSubTypeDesc()) {
				attachment.setWcSubTypeDesc("");
			}
			if (null == attachment.getFormTypeDesc()) {
				attachment.setFormTypeDesc("");
			}
			if (null == attachment.getLoginUserName()) {
				attachment.setLoginUserName(uName);
			}
			if (null == attachment.getReceivedDate()) {
				Date dat = new Date();
				receivedDate = df.format(dat);
			} else {
				df = new SimpleDateFormat("MM-dd-yyyy");
				Date recDate = df.parse(attachment.getReceivedDate());
				df = new SimpleDateFormat("MM/dd/yyyy");
				receivedDate = df.format(recDate);
			}
			if (null == attachment.getInjuredWorkerFName()) {
				attachment.setInjuredWorkerFName("");
			}
			if (null == attachment.getInjuredWorkerLName()) {
				attachment.setInjuredWorkerLName("");
			}
			if (null == attachment.getInjuredWorkerMName()) {
				attachment.setInjuredWorkerMName("");
			}

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + attachment.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + attachment.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + attachment.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + attachment.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ attachment.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + attachment.getWcTypeDesc() + "\"}" + ",{\"name\":56,\"value\":\""
					+ attachment.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ attachment.getFormTypeDesc() + "\"}" + ",{\"name\":38,\"value\":\""
					+ attachment.getInjuredWorkerFName() + "\"}" + ",{\"name\":39,\"value\":\""
					+ attachment.getInjuredWorkerLName() + "\"}" + ",{\"name\":41,\"value\":\""
					+ attachment.getInjuredWorkerMName() + "\"}" + ",{\"name\":196,\"value\":\""
					+ attachment.getLoginUserName() + "\"}" + ",{\"name\":63,\"value\":\"" + receivedDate + "\"}"
					+ ",{\"name\":195,\"value\":\"NO\"}" + "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";
			// StringEntity stringentity = new
			// StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":159,\"VAL\":\"NO\"}],\"files\":[{\"name\":\""+
			// fileNameString + "\"}]}");
			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103?token="
			// + token);
			HttpPost indexPost = new HttpPost(url);
			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/square9api/api/dbs/16/archives/103?token=" +
			// token);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");
		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}

		String transModule = " Appeals Docket";
		dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(createClaimSummary(claim,
				attachment.getWcTypeDesc(), attachment.getWcSubTypeDesc(), transModule, attachment.getLoginUserId())));

		saveAppealCourtDocketNotification(attachment, claim);
	}

	@Override
	public void sendWithoutUploadDocumentByMost(Attachment attachment, Claim claim, String transModule)
			throws ApplicationException {
		DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
		String dateofInjury = "";
		String receivedDate = "";
		User user = adminService.getUser(attachment.getLoginUserId(), null);
		String uName = "";
		if (null != attachment.getLoginUserId() && null != user) {
			if (null != user.getFirstName()) {
				uName += user.getFirstName();
			}
			if (null != user.getLastName()) {
				uName += " " + user.getLastName();
			}
		}
		if (null != attachment.getDateOfInjury()) {
			dateofInjury = df.format(attachment.getDateOfInjury());
		}

		if (null == attachment.getDocketNo()) {
			attachment.setDocketNo("");
		}
		if (null == attachment.getStateFileYear()) {
			attachment.setStateFileYear("");
		}
		if (null == attachment.getStateFileNumber()) {
			attachment.setStateFileNumber("");
		}
		if (null == attachment.getRfaId()) {
			attachment.setRfaId("");
		}
		if (null == attachment.getSsn()) {
			attachment.setSsn("");
		}
		if (null == attachment.getWcTypeDesc()) {
			attachment.setWcTypeDesc("");
		}
		if (null == attachment.getWcSubTypeDesc()) {
			attachment.setWcSubTypeDesc("");
		}
		if (null == attachment.getFormTypeDesc()) {
			attachment.setFormTypeDesc("");
		}
		if (null == attachment.getLoginUserName()) {
			attachment.setLoginUserName(uName);
		}
		if (null == attachment.getReceivedDate()) {
			Date dt = new Date();
			receivedDate = df.format(dt);
		} else {
			df = new SimpleDateFormat("MM-dd-yyyy");
			Date recDate = null;
			try {
				recDate = df.parse(attachment.getReceivedDate());
			} catch (java.text.ParseException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("invalid attachment received date");
			}
			df = new SimpleDateFormat("MM/dd/yyyy");
			receivedDate = df.format(recDate);
		}

		transModule = "Most " + transModule;
		sendMostTransactionNotification(attachment, claim, transModule);
	}

	private void uploadDocumentByMost(Attachment attachement, Claim claim, String envSmartUrl, String smartDatabase,
			String smartArchive, String transModule) throws ApplicationException {
		JSONObject content;
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			byte b[] = new byte[1000];

			// String pdfFileName = "C:/work/pdf/destination.pdf"; //Static test file
			// InputStream inputStream = new FileInputStream(pdfFileName);

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);
			try (FileOutputStream fos = new FileOutputStream(tempFile)) {
				fos.write(attachement.getAttachmentContent());
			} catch (Exception e) {
				throw new ApplicationException("Error while uploading the document ");
			}
			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
			// builder.addPart("File", new FileBody(new File(pdfFileName)));
			// b = attachement.getAttachmentContent();
			/*
			 * ContentBody cd = new InputStreamBody(new
			 * ByteArrayInputStream(attachement.getAttachmentContent()),
			 * attachement.getUploadedFile().getFileName());
			 * 
			 * builder.addPart("File", cd);
			 */
			// builder.setMode(HttpMultipartMode.BROWSER_COMPATIBLE);
			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, "most.pdf");
			// builder.addTextBody("text", message, ContentType.DEFAULT_BINARY);
			// builder.addPart("File", tempFile);
			// builder.addPart("File", new
			// InputStreamBody(attachement.getUploadedFile().getInputstream(),attachement.getUploadedFile().getFileName()));
			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			// We need the server's file name, so get that out of the data returned.
			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = "";
			String receivedDate = "";
			User user = adminService.getUser(attachement.getLoginUserId(), null);
			String uName = "";
			if (null != attachement.getLoginUserId() && null != user) {
				if (null != user.getFirstName()) {
					uName += user.getFirstName();
				}
				if (null != user.getLastName()) {
					uName += " " + user.getLastName();
				}
			}
			if (null != attachement.getDateOfInjury()) {
				dateofInjury = df.format(attachement.getDateOfInjury());
			}

			if (null == attachement.getDocketNo()) {
				attachement.setDocketNo("");
			}
			if (null == attachement.getStateFileYear()) {
				attachement.setStateFileYear("");
			}
			if (null == attachement.getStateFileNumber()) {
				attachement.setStateFileNumber("");
			}
			if (null == attachement.getRfaId()) {
				attachement.setRfaId("");
			}
			if (null == attachement.getSsn()) {
				attachement.setSsn("");
			}
			if (null == attachement.getWcTypeDesc()) {
				attachement.setWcTypeDesc("");
			}
			if (null == attachement.getWcSubTypeDesc()) {
				attachement.setWcSubTypeDesc("");
			}
			if (null == attachement.getFormTypeDesc()) {
				attachement.setFormTypeDesc("");
			}
			if (null == attachement.getLoginUserName()) {
				attachement.setLoginUserName(uName);
			}
			if (null == attachement.getReceivedDate()) {
				Date dt = new Date();
				receivedDate = df.format(dt);
			} else {
				df = new SimpleDateFormat("MM-dd-yyyy");
				Date recDate = df.parse(attachement.getReceivedDate());
				df = new SimpleDateFormat("MM/dd/yyyy");
				receivedDate = df.format(recDate);
			}

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + attachement.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + attachement.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + attachement.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + attachement.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ attachement.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + attachement.getWcTypeDesc() + "\"}" + ",{\"name\":56,\"value\":\""
					+ attachement.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ attachement.getFormTypeDesc() + "\"}" + ",{\"name\":196,\"value\":\""
					+ attachement.getLoginUserName() + "\"}" + ",{\"name\":63,\"value\":\"" + receivedDate + "\"}"
					+ ",{\"name\":195,\"value\":\"NO\"}" + "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";
			// StringEntity stringentity = new
			// StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":159,\"VAL\":\"NO\"}],\"files\":[{\"name\":\""+
			// fileNameString + "\"}]}");
			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103?token="
			// + token);
			HttpPost indexPost = new HttpPost(url);
			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/square9api/api/dbs/16/archives/103?token=" +
			// token);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");

		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}
		transModule = "Most " + transModule;
		dao.createCaseSummaryRecord(
				ClaimsMapper.claimSummaryEntityMapper(createClaimSummary(claim, attachement.getWcTypeDesc(),
						attachement.getWcSubTypeDesc(), transModule + " Attachment", attachement.getLoginUserId())));

		sendMostFileUploadNotification(attachement, claim, transModule);
	}

	public ClaimSummary createClaimSummary(Claim claim, String wcTypeDesc, String wcSubTypeDesc, String transModule,
			String createBy) {
		ClaimSummary claimSummary = new ClaimSummary();
		Date date = new Date();
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		claimSummary.setClaimId(claim.getClaimId());
		claimSummary.setEventDate(format.format(date));
		claimSummary.setEventDescription(transModule);// + " - " + wcTypeDesc);

		claimSummary.setEventDetail(wcTypeDesc + " / " + wcSubTypeDesc);
		claimSummary.setCreateBy(createBy);
		claimSummary.setUpdateBy(createBy);

		return claimSummary;

	}

	@Override
	public List<ClaimSummary> getClaimSummaryList(Long claimId) throws ApplicationException {
		List<ClaimSummary> claimSummaryList = ClaimsMapper
				.claimSummaryListMapper(dao.getClaimSummaryEntityList(claimId));
		return claimSummaryList;

	}

	@Override
	public List<ClaimSummary> getCreateClaimSummaryList(Long claimSourceId, Long claimTargetId)
			throws ApplicationException {
		ClaimSummary clmSumm = new ClaimSummary();
		clmSumm.setClaimId(claimSourceId);
		clmSumm.setEventDescription("DCN PDADR Moved");
		clmSumm.setEventDetail("DCN PDADR Moved");
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		clmSumm.setEventDate(format.format(new Date()));

		dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(clmSumm));
		List<ClaimSummary> claimSummaryList = ClaimsMapper
				.claimSummaryListMapper(dao.getClaimSummaryEntityListAsc(claimSourceId));

		for (ClaimSummary cs : claimSummaryList) {
			cs.setClaimId(claimTargetId);
			cs.setClaimSummaryId(null);
			cs.setAction("New");
			cs.setEventDetail(
					((cs.getEventDetail() == null || cs.getEventDetail().equalsIgnoreCase("DCN PDADR Moved")) ? ""
							: cs.getEventDetail()) + " DCN PDADR Moved");
			dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(cs));
		}

		List<ClaimSummary> claimSummaryTargetList = ClaimsMapper
				.claimSummaryListMapper(dao.getClaimSummaryEntityList(claimTargetId));

		return claimSummaryTargetList;

	}

	@Override
	public List<ClaimSummary> getClaimSummaryListByDocketNo(String docketNo) throws ApplicationException {
		List<ClaimSummary> claimSummaryList = ClaimsMapper
				.claimSummaryListMapper(dao.getClaimSummaryEntityList(dao.getClaimFromDocketNo(docketNo)));
		return claimSummaryList;

	}

	@Override
	public List<ClaimSummaryForCSV> getClaimSummaryForCSVList(Long claimId) throws ApplicationException {
		List<ClaimSummaryForCSV> claimSummaryForCsvList = ClaimsMapper
				.claimSummaryForCSVListMapper(getClaimSummaryList(claimId));
		return claimSummaryForCsvList;

	}

	@Override
	public List<ClaimSummaryForCSV> getClaimSummaryForCSVListByDocketNo(String docketNo) throws ApplicationException {
		List<ClaimSummaryForCSV> claimSummaryForCsvList = ClaimsMapper
				.claimSummaryForCSVListMapper(getClaimSummaryListByDocketNo(docketNo));
		return claimSummaryForCsvList;

	}

	@Override
	public void saveAppealCourtDocketNotification(Attachment attachment, Claim claim) throws ApplicationException {

		String emailId = null;
		List<ScheduleNotification> notifications = attachment.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();

		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		attachment.setClaim(claim);
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (null != attachment.getClaim() && notificationTemplate.getNoteTemplateType().equals("UPLOAD")
					&& notificationTemplate.getNoteTemplateName().equals("File Upload")) {
				attachment.getClaim().setNotificationTemplate(notificationTemplate);
				break;
			}
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}

		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}
		attachment.setUpdatedModule("Appeals");
		attachment.setPurpose("Docket");
		String transModule = "Appeals Docket";

		try {
			tnCompService.createNotificationTransaction(
					TnCompUtil.getFileUploadNotification(attachment, claim.getClaimId(), transModule));
		} catch (SQLException e) {

			// e.printStackTrace();
			throw new ApplicationException("error while creating notification");
		}

	}

	@Override
	public void sendExternalFileUploadNotification(Attachment attachment, Claim claim, String module)
			throws ApplicationException {
		String schedulebodyText = null;
		String subject = "";
		String webroot = dao.getParamValue("env.webroot");
		String emailId = null;
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		List<ScheduleNotification> claimNotifications = getScheduleNotifications(claim);
		for (ScheduleNotification notif : claimNotifications) {
			if (notif.getServiceBy().equalsIgnoreCase("EMAIL")) {
				notif.setIsSelected(true);
			}
		}
		attachment.setNotifications(claimNotifications);
		String empName = claim.getEmployee().getLastName() + " " + claim.getEmployee().getFirstName();
		attachment.setClaim(claim);
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (null != attachment.getClaim() && notificationTemplate.getNoteTemplateType().equals("UPLOAD")
					&& notificationTemplate.getNoteTemplateName().equals("File Upload")) {
				attachment.getClaim().setNotificationTemplate(notificationTemplate);
				break;
			}
		}

		if (null != attachment.getClaim().getNotificationTemplate()
				&& StringUtils.isNotEmpty(attachment.getClaim().getNotificationTemplate().getSubject())) {
			subject = attachment.getClaim().getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}

		if (claim != null && claim.getTrialCtAssignedJudge() != null && claim.getTrialCtAssignedJudge() != "") {
			String tcAssignedJudge = claim.getTrialCtAssignedJudge();

			List<User> courtLegalStaff = adminService.getLegalAssistantList(tcAssignedJudge);
			for (User user : courtLegalStaff) {
				emailId = user.getEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);
			}

		}

		if (attachment.getFormTypeDesc().equalsIgnoreCase("PBD")) {
			List<User> courtClerks = adminService.getUsersByRoleId("32");
			for (User user : courtClerks) {
				emailId = user.getEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);
			}
		} else if (attachment.getFormTypeDesc().equalsIgnoreCase("APP")) {
			List<User> appealBoardClerks = adminService.getUsersByRoleId("2");
			for (User user : appealBoardClerks) {
				emailId = user.getEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);
			}
		}

		if (StringUtils.isNotEmpty(claim.getEmployee().getEmail())
				&& claim.getEmployee().getServiceBy().equals("Email")) {

			emailId = claim.getEmployee().getEmail();
			EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment, webroot);

		}

		if (StringUtils.isNotEmpty(claim.getEmployee().getAttorneyEmail())
				&& claim.getEmployee().getEmpAttyServiceBy().equals("Email")) {

			emailId = claim.getEmployee().getAttorneyEmail();
			EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment, webroot);

		}

		if (StringUtils.isNotEmpty(claim.getEmployee().getContactEmail())
				&& claim.getEmployee().getEmpAttyCTServiceBy().equals("Email")) {

			emailId = claim.getEmployee().getContactEmail();
			EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment, webroot);

		}

		if (StringUtils.isNotEmpty(claim.getSifAttyEmail())) {

			emailId = claim.getSifAttyEmail();
			EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment, webroot);

		}

		if (StringUtils.isNotEmpty(claim.getOmbudsmanEmail())) {

			emailId = claim.getOmbudsmanEmail();
			EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment, webroot);

		}

		List<Employer> employers = getAllEmployers(claim.getClaimEmployerDetails());
		for (Employer employer : employers) {

			emailId = null;

			if (null != employer && StringUtils.isNotEmpty(employer.getEmail())
					&& employer.getEmplServiceBy().equals("Email")) {

				emailId = employer.getEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);

			}
			emailId = null;

			if (null != employer && StringUtils.isNotEmpty(employer.getAttorneyEmail())
					&& employer.getAttorneyServiceBy().equals("Email")) {

				emailId = employer.getAttorneyEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);

			}
			emailId = null;

			if (null != employer && StringUtils.isNotEmpty(employer.getContactEmail())
					&& employer.getAttorneyCTServiceBy().equals("Email")) {

				emailId = employer.getContactEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);

			}
			emailId = null;

			if (null != employer && StringUtils.isNotEmpty(employer.getInsEmail())
					&& employer.getInsServiceBy().equals("Email")) {

				emailId = employer.getInsEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);

			}
			emailId = null;

			if (null != employer && StringUtils.isNotEmpty(employer.getTpaEmail())
					&& employer.getTpaServiceBy().equals("Email")) {

				emailId = employer.getTpaEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-External File Uploaded", attachment,
						webroot);

			}

		}
		String transModule = "Attachment " + module;
		try {
			tnCompService.createNotificationTransaction(
					TnCompUtil.getFileUploadNotification(attachment, claim.getClaimId(), transModule));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error while creating notification");
		}

	}

	public void sendMostTransactionNotification(Attachment attachment, Claim claim, String module)
			throws ApplicationException {
		// TODO Auto-generated method stub
		// ScheduleReport scheduleReport = new ScheduleReport();
		String schedulebodyText = null;
		String subject = "";

		String emailId = null;
		List<ScheduleNotification> notifications = attachment.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();
		// scheduleReport.setSchedule(schedule);
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		attachment.setClaim(claim);
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (null != attachment.getClaim() && notificationTemplate.getNoteTemplateType().equals("UPLOAD")
					&& notificationTemplate.getNoteTemplateName().equals("File Upload")) {
				attachment.getClaim().setNotificationTemplate(notificationTemplate);
				break;
			}
		}
		if (null != attachment.getClaim().getNotificationTemplate()
				&& StringUtils.isNotEmpty(attachment.getClaim().getNotificationTemplate().getSubject())) {
			subject = attachment.getClaim().getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}
		// to stop DCN and DCNAI file upload notification.
		// if(!module.contains("DCN")) {
		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}
		// }

		String transModule = "Attachment " + module;
		try {
			tnCompService.createNotificationTransaction(
					TnCompUtil.getFileUploadNotification(attachment, claim.getClaimId(), transModule));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error while creating notification");
		}

		// EmailUtil.sendMailWithAttachments("@tn.gov","test mail", "TNComp - DCN",
		// attachFiles);
	}

	@Override
	public void sendMostFileUploadNotification(Attachment attachment, Claim claim, String module)
			throws ApplicationException {
		// TODO Auto-generated method stub
		// ScheduleReport scheduleReport = new ScheduleReport();
		String schedulebodyText = null;
		String subject = "";
		String webroot = dao.getParamValue("env.webroot");
		String emailId = null;
		List<ScheduleNotification> notifications = attachment.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();
		// scheduleReport.setSchedule(schedule);
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		String empName = claim.getEmployee().getLastName() + " " + claim.getEmployee().getFirstName();
		attachment.setClaim(claim);
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (null != attachment.getClaim() && notificationTemplate.getNoteTemplateType().equals("UPLOAD")
					&& notificationTemplate.getNoteTemplateName().equals("File Upload")) {
				attachment.getClaim().setNotificationTemplate(notificationTemplate);
				break;
			}
		}
		if (null != attachment.getClaim().getNotificationTemplate()
				&& StringUtils.isNotEmpty(attachment.getClaim().getNotificationTemplate().getSubject())) {
			subject = attachment.getClaim().getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}
		// to stop DCN and DCNAI file upload notification.
		// if(!module.contains("DCN")) {
		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}
		// }
		User user = adminService.getUser(claim.getMediator(), null);
		String mName = "";
		if (null != claim.getMediator() && null != user) {
			if (null != user.getFirstName()) {
				mName += user.getFirstName();
			}
			if (null != user.getLastName()) {
				mName += " " + user.getLastName();
			}
		}
		claim.setMediatorName(mName);
		subject = subject + " (" + mName + ")";

		// EmailUtil.sendFileUploadVelocityEmail("@tn.gov", "File Uploaded",
		// attachment);
		if (selectedNotificationGroup.contains("Employee")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getEmail())
					&& claim.getEmployee().getServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Employee Attorney")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getAttorneyEmail())
					&& claim.getEmployee().getEmpAttyServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getAttorneyEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if ((selectedNotificationGroup.contains("Employee Attorney Contact"))) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getContactEmail())
					&& claim.getEmployee().getEmpAttyCTServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getContactEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Subsequent Injury Fund Attorney")
				|| selectedNotificationGroup.contains("Second Injury Fund Attorney")) {
			if (StringUtils.isNotEmpty(claim.getSifAttyEmail())) {

				emailId = claim.getSifAttyEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Ombudsman")) {
			if (StringUtils.isNotEmpty(claim.getOmbudsmanEmail())) {

				emailId = claim.getOmbudsmanEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		List<Employer> employers = getAllEmployers(claim.getClaimEmployerDetails());
		for (Employer employer : employers) {

			emailId = null;

			if (selectedNotificationGroup.contains("Employer")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getEmail())
						&& employer.getEmplServiceBy().equals("Email")) {

					emailId = employer.getEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getAttorneyEmail())
						&& employer.getAttorneyServiceBy().equals("Email")) {

					emailId = employer.getAttorneyEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney Contact")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getContactEmail())
						&& employer.getAttorneyCTServiceBy().equals("Email")) {

					emailId = employer.getContactEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Carrier")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getInsEmail())
						&& employer.getInsServiceBy().equals("Email")) {

					emailId = employer.getInsEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer TPA")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getTpaEmail())
						&& employer.getTpaServiceBy().equals("Email")) {

					emailId = employer.getTpaEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}

		}
		String transModule = "Attachment " + module;
		try {
			tnCompService.createNotificationTransaction(
					TnCompUtil.getFileUploadNotification(attachment, claim.getClaimId(), transModule));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error while creating notification");
		}

		// EmailUtil.sendMailWithAttachments("@tn.gov","test mail", "TNComp - DCN",
		// attachFiles);
	}

	public void sendCourtFileUploadNotification(Attachment attachment, Claim claim, String module)
			throws ApplicationException {
		// TODO Auto-generated method stub
		// ScheduleReport scheduleReport = new ScheduleReport();
		String schedulebodyText = null;
		String subject = "";
		String webroot = dao.getParamValue("env.webroot");
		String emailId = null;
		List<ScheduleNotification> notifications = attachment.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();
		// scheduleReport.setSchedule(schedule);
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		String empName = claim.getEmployee().getLastName() + " " + claim.getEmployee().getFirstName();
		attachment.setClaim(claim);
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (null != attachment.getClaim() && notificationTemplate.getNoteTemplateType().equals("UPLOAD")
					&& notificationTemplate.getNoteTemplateName().equals("File Upload")) {
				attachment.getClaim().setNotificationTemplate(notificationTemplate);
				break;
			}
		}
		if (null != attachment.getClaim().getNotificationTemplate()
				&& StringUtils.isNotEmpty(attachment.getClaim().getNotificationTemplate().getSubject())) {
			subject = attachment.getClaim().getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}
		// to stop DCN and DCNAI file upload notification.
		// if(!module.contains("DCN")) {
		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}
		// }
		User user = adminService.getUser(claim.getMediator(), null);
		String mName = "";
		if (null != claim.getMediator() && null != user) {
			if (null != user.getFirstName()) {
				mName += user.getFirstName();
			}
			if (null != user.getLastName()) {
				mName += " " + user.getLastName();
			}
		}
		claim.setMediatorName(mName);
		subject = subject + " (" + mName + ")";
		String judgeName = "";
		if (claim.getTrialCtAssignedJudge() != null) {
			User tcJudge = adminService.getUser(claim.getTrialCtAssignedJudge(), null);
			judgeName = "Judge " + tcJudge.getLastName();
		} else {
			judgeName = "Court";
		}

		if (attachment.getFormTypeDesc().equalsIgnoreCase("APP")) {
			mName = "Appeals Board";
		} else if (attachment.getFormTypeDesc().equalsIgnoreCase("PBD")) {
			mName = judgeName;
		}
		// EmailUtil.sendFileUploadVelocityEmail("@tn.gov", "File Uploaded",
		// attachment);
		if (selectedNotificationGroup.contains("Employee")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getEmail())
					&& claim.getEmployee().getServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Employee Attorney")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getAttorneyEmail())
					&& claim.getEmployee().getEmpAttyServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getAttorneyEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if ((selectedNotificationGroup.contains("Employee Attorney Contact"))) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getContactEmail())
					&& claim.getEmployee().getEmpAttyCTServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getContactEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Subsequent Injury Fund Attorney")
				|| selectedNotificationGroup.contains("Second Injury Fund Attorney")) {
			if (StringUtils.isNotEmpty(claim.getSifAttyEmail())) {

				emailId = claim.getSifAttyEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Ombudsman")) {
			if (StringUtils.isNotEmpty(claim.getOmbudsmanEmail())) {

				emailId = claim.getOmbudsmanEmail();
				EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
						attachment, webroot);

			}
		}

		List<Employer> employers = getAllEmployers(claim.getClaimEmployerDetails());
		for (Employer employer : employers) {

			emailId = null;

			if (selectedNotificationGroup.contains("Employer")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getEmail())
						&& employer.getEmplServiceBy().equals("Email")) {

					emailId = employer.getEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getAttorneyEmail())
						&& employer.getAttorneyServiceBy().equals("Email")) {

					emailId = employer.getAttorneyEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney Contact")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getContactEmail())
						&& employer.getAttorneyCTServiceBy().equals("Email")) {

					emailId = employer.getContactEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Carrier")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getInsEmail())
						&& employer.getInsServiceBy().equals("Email")) {

					emailId = employer.getInsEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer TPA")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getTpaEmail())
						&& employer.getTpaServiceBy().equals("Email")) {

					emailId = employer.getTpaEmail();
					EmailUtil.sendFileUploadVelocityEmail(emailId, empName + "-File Uploaded" + " (" + mName + ")",
							attachment, webroot);

				}
			}

		}
		String transModule = "Attachment " + module;
		try {
			tnCompService.createNotificationTransaction(
					TnCompUtil.getFileUploadNotification(attachment, claim.getClaimId(), transModule));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error while creating notification");
		}

		// EmailUtil.sendMailWithAttachments("@tn.gov","test mail", "TNComp - DCN",
		// attachFiles);
	}

	private void sendABMotionFileUploadNotification(ABMotion abMotion, Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub
		// ScheduleReport scheduleReport = new ScheduleReport();
		String schedulebodyText = null;
		String subject = "";
		String webroot = dao.getParamValue("env.webroot");
		String emailId = null;
		List<ScheduleNotification> notifications = abMotion.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();
		// scheduleReport.setSchedule(schedule);
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		String empName = claim.getEmployee().getLastName() + " " + claim.getEmployee().getFirstName();
		abMotion.setClaim(claim);
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (null != abMotion.getClaim() && notificationTemplate.getNoteTemplateType().equals("UPLOAD")
					&& notificationTemplate.getNoteTemplateName().equals("Motion File Upload")) {
				abMotion.getClaim().setNotificationTemplate(notificationTemplate);
				break;
			}
		}
		if (null != abMotion.getClaim().getNotificationTemplate()
				&& StringUtils.isNotEmpty(abMotion.getClaim().getNotificationTemplate().getSubject())) {
			subject = abMotion.getClaim().getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}

		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}

		// EmailUtil.sendFileUploadMotionEmail("@tn.gov", "File Uploaded", abMotion);
		if (selectedNotificationGroup.contains("Employee")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getEmail())
					&& claim.getEmployee().getServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getEmail();
				EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
						webroot);

			}
		}

		if (selectedNotificationGroup.contains("Employee Attorney")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getAttorneyEmail())
					&& claim.getEmployee().getEmpAttyServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getAttorneyEmail();
				EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
						webroot);

			}
		}

		if ((selectedNotificationGroup.contains("Employee Attorney Contact"))) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getContactEmail())
					&& claim.getEmployee().getEmpAttyCTServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getContactEmail();
				EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
						webroot);

			}
		}

		if (selectedNotificationGroup.contains("Subsequent Injury Fund Attorney")
				|| selectedNotificationGroup.contains("Second Injury Fund Attorney")) {
			if (StringUtils.isNotEmpty(claim.getSifAttyEmail())) {

				emailId = claim.getSifAttyEmail();
				EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
						webroot);

			}
		}

		if (selectedNotificationGroup.contains("Ombudsman")) {
			if (StringUtils.isNotEmpty(claim.getOmbudsmanEmail())) {

				emailId = claim.getOmbudsmanEmail();
				EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
						webroot);

			}
		}

		List<Employer> employers = getAllEmployers(claim.getClaimEmployerDetails());
		for (Employer employer : employers) {

			emailId = null;

			if (selectedNotificationGroup.contains("Employer")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getEmail())
						&& employer.getEmplServiceBy().equals("Email")) {

					emailId = employer.getEmail();
					EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
							webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getAttorneyEmail())
						&& employer.getAttorneyServiceBy().equals("Email")) {

					emailId = employer.getAttorneyEmail();
					EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
							webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney Contact")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getContactEmail())
						&& employer.getAttorneyCTServiceBy().equals("Email")) {

					emailId = employer.getContactEmail();
					EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
							webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Carrier")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getInsEmail())
						&& employer.getInsServiceBy().equals("Email")) {

					emailId = employer.getInsEmail();
					EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
							webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer TPA")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getTpaEmail())
						&& employer.getTpaServiceBy().equals("Email")) {

					emailId = employer.getTpaEmail();
					EmailUtil.sendFileUploadMotionEmail(emailId, empName + "-File Uploaded (Appeals Board)", abMotion,
							webroot);

				}
			}

		}
		Attachment attachment = new Attachment();
		attachment.setStateFileNumber(abMotion.getStateFileNumber());
		attachment.setStateFileYear(abMotion.getStateFileYear());
		attachment.setDocketNo(abMotion.getDocketNo());
		attachment.setRfaId(Long.toString(abMotion.getRfaId()));
		attachment.setDateOfInjury(abMotion.getDateOfInjury());
		attachment.setWcTypeDesc(abMotion.getWcTypeDesc());
		attachment.setWcSubTypeDesc(abMotion.getWcSubTypeDesc());
		attachment.setNotifications(abMotion.getNotifications());
		attachment.setLoginUserId(abMotion.getLoginUserId());
		attachment.setUpdatedModule("Appeals");
		attachment.setPurpose("Motion");
		String transModule = "Appeals Motion";
		try {
			tnCompService.createNotificationTransaction(
					TnCompUtil.getFileUploadNotification(attachment, claim.getClaimId(), transModule));
		} catch (SQLException e) {
			// e.printStackTrace();
			throw new ApplicationException("error while creating notification");
		}

	}

	private void sendABMotionBriefFileUploadNotification(ABMotionBrief abMotionBrief, Claim claim)
			throws ApplicationException {
		// TODO Auto-generated method stub
		// ScheduleReport scheduleReport = new ScheduleReport();
		String schedulebodyText = null;
		String subject = "";
		String webroot = dao.getParamValue("env.webroot");
		String emailId = null;
		List<ScheduleNotification> notifications = abMotionBrief.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();
		// scheduleReport.setSchedule(schedule);
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		String empName = claim.getEmployee().getLastName() + " " + claim.getEmployee().getFirstName();
		abMotionBrief.setClaim(claim);
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (null != abMotionBrief.getClaim() && notificationTemplate.getNoteTemplateType().equals("UPLOAD")
					&& notificationTemplate.getNoteTemplateName().equals("Motion Brief File Upload")) {
				abMotionBrief.getClaim().setNotificationTemplate(notificationTemplate);
				break;
			}
		}
		if (null != abMotionBrief.getClaim().getNotificationTemplate()
				&& StringUtils.isNotEmpty(abMotionBrief.getClaim().getNotificationTemplate().getSubject())) {
			subject = abMotionBrief.getClaim().getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}

		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}

		// EmailUtil.sendFileUploadMotionBriefEmail("@tn.gov", "File Uploaded",
		// abMotionBrief);
		if (selectedNotificationGroup.contains("Employee")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getEmail())
					&& claim.getEmployee().getServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getEmail();
				EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
						abMotionBrief, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Employee Attorney")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getAttorneyEmail())
					&& claim.getEmployee().getEmpAttyServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getAttorneyEmail();
				EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
						abMotionBrief, webroot);

			}
		}

		if ((selectedNotificationGroup.contains("Employee Attorney Contact"))) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getContactEmail())
					&& claim.getEmployee().getEmpAttyCTServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getContactEmail();
				EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
						abMotionBrief, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Subsequent Injury Fund Attorney")
				|| selectedNotificationGroup.contains("Second Injury Fund Attorney")) {
			if (StringUtils.isNotEmpty(claim.getSifAttyEmail())) {

				emailId = claim.getSifAttyEmail();
				EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
						abMotionBrief, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Ombudsman")) {
			if (StringUtils.isNotEmpty(claim.getOmbudsmanEmail())) {

				emailId = claim.getOmbudsmanEmail();
				EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
						abMotionBrief, webroot);

			}
		}

		List<Employer> employers = getAllEmployers(claim.getClaimEmployerDetails());
		for (Employer employer : employers) {

			emailId = null;

			if (selectedNotificationGroup.contains("Employer")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getEmail())
						&& employer.getEmplServiceBy().equals("Email")) {

					emailId = employer.getEmail();
					EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
							abMotionBrief, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getAttorneyEmail())
						&& employer.getAttorneyServiceBy().equals("Email")) {

					emailId = employer.getAttorneyEmail();
					EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
							abMotionBrief, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney Contact")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getContactEmail())
						&& employer.getAttorneyCTServiceBy().equals("Email")) {

					emailId = employer.getContactEmail();
					EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
							abMotionBrief, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Carrier")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getInsEmail())
						&& employer.getInsServiceBy().equals("Email")) {

					emailId = employer.getInsEmail();
					EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
							abMotionBrief, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer TPA")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getTpaEmail())
						&& employer.getTpaServiceBy().equals("Email")) {

					emailId = employer.getTpaEmail();
					EmailUtil.sendFileUploadMotionBriefEmail(emailId, empName + "-File Uploaded (Appeals Board)",
							abMotionBrief, webroot);

				}
			}

		}
		Attachment attachment = new Attachment();
		attachment.setStateFileNumber(abMotionBrief.getStateFileNumber());
		attachment.setStateFileYear(abMotionBrief.getStateFileYear());
		attachment.setDocketNo(abMotionBrief.getDocketNo());
		attachment.setRfaId(Long.toString(abMotionBrief.getRfaId()));
		attachment.setDateOfInjury(abMotionBrief.getDateOfInjury());
		attachment.setWcTypeDesc(abMotionBrief.getWcTypeDesc());
		attachment.setWcSubTypeDesc(abMotionBrief.getWcSubTypeDesc());
		attachment.setNotifications(abMotionBrief.getNotifications());
		attachment.setLoginUserId(abMotionBrief.getLoginUserId());
		attachment.setUpdatedModule("Appeals");
		attachment.setPurpose("Brief");
		String transModule = "Appeals Brief";
		try {
			tnCompService.createNotificationTransaction(
					TnCompUtil.getFileUploadNotification(attachment, claim.getClaimId(), transModule));
		} catch (SQLException e) {
			// e.printStackTrace();
			throw new ApplicationException("error while creating notification");
		}
		// EmailUtil.sendMailWithAttachments("@tn.gov","test mail", "TNComp - DCN",
		// attachFiles);
	}

	@Override
	public void sendDCNAINotification(Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub
		// ScheduleReport scheduleReport = new ScheduleReport();
		String schedulebodyText = null;
		String subject = "DCN ,DCN AI Generated";
		String webroot = dao.getParamValue("env.webroot");
		String emailId = null;
		List<ScheduleNotification> notifications = claim.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();
		// scheduleReport.setSchedule(schedule);
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		String empName = claim.getEmployee().getLastName() + " " + claim.getEmployee().getFirstName();
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (notificationTemplate.getNoteTemplateType().equals("EMAIL")
					&& notificationTemplate.getNoteTemplateName().equals("DCN AI Notification")) {
				claim.setNotificationTemplate(notificationTemplate);
				break;
			}
		}
		if (null != claim.getNotificationTemplate()
				&& StringUtils.isNotEmpty(claim.getNotificationTemplate().getSubject())) {
			subject = empName + " " + claim.getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}
		User user = adminService.getUser(claim.getMediator(), null);
		String mName = "";
		if (null != claim.getMediator() && null != user) {
			if (null != user.getFirstName()) {
				mName += user.getFirstName();
			}
			if (null != user.getLastName()) {
				mName += " " + user.getLastName();
			}
		}
		claim.setMediatorName(mName);
		subject = subject + " (" + mName + ")";

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}

		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}
		List<DocumentIndex> documentIndexs = claim.getMostDocuments();
		byte[] documentByte = null;
		Multipart multipart = new MimeMultipart();
		MimeBodyPart attachment = null;
		String fileName = null;
		try {
			for (DocumentIndex documentIndex : documentIndexs) {
				if (null != documentIndex.getIsSelected() && documentIndex.getIsSelected().booleanValue()) {
					InputStream is = downloadMostDocument(documentIndex.getDocId(), documentIndex.getDocHash());
					try {
						ByteArrayOutputStream buffer = new ByteArrayOutputStream();
						int nRead;
						byte[] data = new byte[1024];
						while ((nRead = is.read(data)) != -1) {
							buffer.write(data, 0, nRead);
						}
						is.close();
						buffer.flush();
						documentByte = buffer.toByteArray();

					} catch (FileNotFoundException e) {
						log.error("RestMostController::downloadMostDocument => Unable to fetch claim : " + e);
						System.err.println(e);
						throw new ApplicationException("error fetching document");
					} catch (IOException e) {
						log.error("RestMostController::downloadMostDocument => Unable to fetch claim : " + e);
						throw new ApplicationException("error fetching document");
					}

					attachment = new MimeBodyPart();

					ByteArrayDataSource ds = new ByteArrayDataSource(documentByte, "application/pdf");

					attachment.setDataHandler(new DataHandler(ds));
					fileName = "Document-" + documentIndex.getDocId() + ".pdf";
					attachment.setFileName(fileName);

					attachment.setDisposition(Part.ATTACHMENT);
					multipart.addBodyPart(attachment);

				}
			}
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error while sending email");
		}

		/*
		 * if(StringUtils.isNotEmpty(user.getEmail())){ emailId = user.getEmail();
		 * EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart);
		 * 
		 * }
		 */
		// EmailUtil.sendDCNAIVelocityEmail("@tn.gov", subject, claim, multipart);
		if (selectedNotificationGroup.contains("Employee")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getEmail())
					&& claim.getEmployee().getServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getEmail();
				EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Employee Attorney")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getAttorneyEmail())
					&& claim.getEmployee().getEmpAttyServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getAttorneyEmail();
				EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if ((selectedNotificationGroup.contains("Employee Attorney Contact"))) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getContactEmail())
					&& claim.getEmployee().getEmpAttyCTServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getContactEmail();
				EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Subsequent Injury Fund Attorney")
				|| selectedNotificationGroup.contains("Second Injury Fund Attorney")) {
			if (StringUtils.isNotEmpty(claim.getSifAttyEmail())) {

				emailId = claim.getSifAttyEmail();
				EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Ombudsman")) {
			if (StringUtils.isNotEmpty(claim.getOmbudsmanEmail())) {

				emailId = claim.getOmbudsmanEmail();
				EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		List<Employer> employers = getAllEmployers(claim.getClaimEmployerDetails());
		for (Employer employer : employers) {

			emailId = null;

			if (selectedNotificationGroup.contains("Employer")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getEmail())
						&& employer.getEmplServiceBy().equals("Email")) {

					emailId = employer.getEmail();
					EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getAttorneyEmail())
						&& employer.getAttorneyServiceBy().equals("Email")) {

					emailId = employer.getAttorneyEmail();
					EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney Contact")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getContactEmail())
						&& employer.getAttorneyCTServiceBy().equals("Email")) {

					emailId = employer.getContactEmail();
					EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Carrier")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getInsEmail())
						&& employer.getInsServiceBy().equals("Email")) {

					emailId = employer.getInsEmail();
					EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer TPA")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getTpaEmail())
						&& employer.getTpaServiceBy().equals("Email")) {

					emailId = employer.getTpaEmail();
					EmailUtil.sendDCNAIVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}

		}

		if (null != claim && StringUtils.isEmpty(claim.getDcnAISentOutDate())) {
			dao.saveDCNAISentOutDate(new Date(), claim.getClaimId());
		}

		/*
		 * try { tnCompService.createNotificationTransaction(TnCompUtil.
		 * getFileUploadNotification(attachment, claim.getClaimId())); } catch
		 * (SQLException e) { // TODO Auto-generated catch block //e.printStackTrace();
		 * }
		 */

		// EmailUtil.sendMailWithAttachments("@tn.gov","test mail", "TNComp - DCN",
		// attachFiles);
	}

	@Override
	public void saveDCNSentOutDate(Claim claim) throws ApplicationException {
		if (null != claim && !StringUtils.isEmpty(claim.getDcnSentOutDate())) {
			dao.saveDCNSentOutDate(new Date(), claim.getClaimId());
		}
	}

	@Override
	public void sendDCNNotification(Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub
		// ScheduleReport scheduleReport = new ScheduleReport();
		String schedulebodyText = null;
		String subject = "DCN Generated";
		String webroot = dao.getParamValue("env.webroot");
		String emailId = null;
		List<ScheduleNotification> notifications = claim.getNotifications();
		List<String> selectedNotificationGroup = new ArrayList<String>();
		// scheduleReport.setSchedule(schedule);
		String employersName = "";
		String carriers = "";
		String statefileNos = "";
		String rfaNos = "";
		String tpaNames = "";
		String empName = claim.getEmployee().getLastName() + " " + claim.getEmployee().getFirstName();
		if (null != claim && StringUtils.isEmpty(claim.getDcnSentOutDate())) {
			dao.saveDCNSentOutDate(new Date(), claim.getClaimId());
		}

		for (ClaimEmployerDetail claimEmployerDetail : claim.getClaimEmployerDetails()) {
			if (StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber())) {
				statefileNos += claimEmployerDetail.getStateFileNumber() + "/" + claimEmployerDetail.getStateFileYr();
				statefileNos += " ,  ";
			}
			if (StringUtils.isNotEmpty(claimEmployerDetail.getRfaId().toString())) {
				rfaNos += claimEmployerDetail.getRfaId();
				rfaNos += " ,  ";
			}
		}
		for (Employer employer : getAllEmployers(claim.getClaimEmployerDetails())) {
			if (StringUtils.isNotEmpty(employer.getInsuranceName())) {
				carriers += employer.getInsuranceName();
				carriers += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getTpaName())) {
				tpaNames += employer.getTpaName();
				tpaNames += " ,  ";
			}
			if (StringUtils.isNotEmpty(employer.getEmployerName())) {
				employersName += employer.getEmployerName();
				employersName += " ,  ";
			}
		}

		List<DocumentIndex> documentIndexs = claim.getMostDocuments();
		byte[] documentByte = null;
		Multipart multipart = new MimeMultipart();
		MimeBodyPart attachment = null;
		String fileName = null;
		try {
			for (DocumentIndex documentIndex : documentIndexs) {
				if (null != documentIndex.getIsSelected() && documentIndex.getIsSelected().booleanValue()) {
					InputStream is = downloadMostDocument(documentIndex.getDocId(), documentIndex.getDocHash());
					try {
						ByteArrayOutputStream buffer = new ByteArrayOutputStream();
						int nRead;
						byte[] data = new byte[1024];
						while ((nRead = is.read(data)) != -1) {
							buffer.write(data, 0, nRead);
						}
						is.close();
						buffer.flush();
						documentByte = buffer.toByteArray();

					} catch (FileNotFoundException e) {
						log.error("RestMostController::downloadMostDocument => Unable to fetch claim : " + e);
						System.err.println(e);
						throw new ApplicationException("error fetching document");
					} catch (IOException e) {
						log.error("RestMostController::downloadMostDocument => Unable to fetch claim : " + e);
						throw new ApplicationException("error fetching document");
					}

					attachment = new MimeBodyPart();

					ByteArrayDataSource ds = new ByteArrayDataSource(documentByte, "application/pdf");

					attachment.setDataHandler(new DataHandler(ds));
					fileName = "Document-" + documentIndex.getDocId() + ".pdf";
					attachment.setFileName(fileName);

					attachment.setDisposition(Part.ATTACHMENT);
					multipart.addBodyPart(attachment);

				}
			}
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error sending email");
		}
		List<NotificationTemplate> notificationTemplates = tnCompService.getNotificationTemplates();
		for (NotificationTemplate notificationTemplate : notificationTemplates) {
			if (notificationTemplate.getNoteTemplateType().equals("EMAIL")
					&& notificationTemplate.getNoteTemplateName().equals("DCN Notification")) {
				claim.setNotificationTemplate(notificationTemplate);
				break;
			}
		}
		if (null != claim.getNotificationTemplate()
				&& StringUtils.isNotEmpty(claim.getNotificationTemplate().getSubject())) {
			subject = empName + " " + claim.getNotificationTemplate().getSubject() + " " + claim.getDocketNo();
		}
		User user = adminService.getUser(claim.getMediator(), null);
		String mName = "";
		if (null != claim.getMediator() && null != user) {
			if (null != user.getFirstName()) {
				mName += user.getFirstName();
			}
			if (null != user.getLastName()) {
				mName += " " + user.getLastName();
			}
		}
		claim.setMediatorName(mName);
		subject = subject + " (" + mName + ")";
		/*
		 * if(StringUtils.isNotEmpty(user.getEmail())){ emailId = user.getEmail();
		 * EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart);
		 * 
		 * }
		 */

		for (ScheduleNotification notificationGroup : notifications) {
			if (StringUtils.isEmpty(notificationGroup.getMailService())) {
				notificationGroup.setMailService("");
			}
			if (notificationGroup.getIsSelected()) {
				selectedNotificationGroup.add(notificationGroup.getRole());
			}
		}

		// EmailUtil.sendDCNVelocityEmail("@tn.gov", subject, claim, multipart);
		if (selectedNotificationGroup.contains("Employee")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getEmail())
					&& claim.getEmployee().getServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getEmail();
				EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Employee Attorney")) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getAttorneyEmail())
					&& claim.getEmployee().getEmpAttyServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getAttorneyEmail();
				EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if ((selectedNotificationGroup.contains("Employee Attorney Contact"))) {
			if (StringUtils.isNotEmpty(claim.getEmployee().getContactEmail())
					&& claim.getEmployee().getEmpAttyCTServiceBy().equals("Email")) {

				emailId = claim.getEmployee().getContactEmail();
				EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Subsequent Injury Fund Attorney")
				|| selectedNotificationGroup.contains("Second Injury Fund Attorney")) {
			if (StringUtils.isNotEmpty(claim.getSifAttyEmail())) {

				emailId = claim.getSifAttyEmail();
				EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		if (selectedNotificationGroup.contains("Ombudsman")) {
			if (StringUtils.isNotEmpty(claim.getOmbudsmanEmail())) {

				emailId = claim.getOmbudsmanEmail();
				EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

			}
		}

		List<Employer> employers = getAllEmployers(claim.getClaimEmployerDetails());
		for (Employer employer : employers) {

			emailId = null;

			if (selectedNotificationGroup.contains("Employer")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getEmail())
						&& employer.getEmplServiceBy().equals("Email")) {

					emailId = employer.getEmail();
					EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getAttorneyEmail())
						&& employer.getAttorneyServiceBy().equals("Email")) {

					emailId = employer.getAttorneyEmail();
					EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Attorney Contact")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getContactEmail())
						&& employer.getAttorneyCTServiceBy().equals("Email")) {

					emailId = employer.getContactEmail();
					EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer Carrier")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getInsEmail())
						&& employer.getInsServiceBy().equals("Email")) {

					emailId = employer.getInsEmail();
					EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}
			emailId = null;

			if (selectedNotificationGroup.contains("Employer TPA")) {
				if (null != employer && StringUtils.isNotEmpty(employer.getTpaEmail())
						&& employer.getTpaServiceBy().equals("Email")) {

					emailId = employer.getTpaEmail();
					EmailUtil.sendDCNVelocityEmail(emailId, subject, claim, multipart, webroot);

				}
			}

		}

		/*
		 * try { tnCompService.createNotificationTransaction(TnCompUtil.
		 * getFileUploadNotification(attachment, claim.getClaimId())); } catch
		 * (SQLException e) { // TODO Auto-generated catch block //e.printStackTrace();
		 * }
		 */

		// EmailUtil.sendMailWithAttachments("@tn.gov","test mail", "TNComp - DCN",
		// attachFiles);
	}

	private List<Employer> loadDCNAIObject(Claim claim, DCNReport dcnReport) throws ApplicationException {
		DCNAIEntity dcnAIEntity = dao.getDCNAIByClaimId(claim.getClaimId());
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		dcnReport.setAdditionalIssuesIncluded(dcnAIEntity.getAdditionalIssuesIncluded());
		dcnReport.setAttachedPBD(dcnAIEntity.getAttachedPBD());
		dcnReport.setAttachedWageStatement(dcnAIEntity.getAttachedWageStatement());
		dcnReport.setAttachedMedicalRecords(dcnAIEntity.getAttachedMedicalRecords());
		dcnReport.setAttachedAdditionalIssues(dcnAIEntity.getAttachedAdditionalIssues());
		dcnReport.setAttachedDefensesRaised(dcnAIEntity.getAttachedDefensesRaised());

		dcnReport.setAttachedPositionStatements(dcnAIEntity.getAttachedPositionStatements());
		dcnReport.setAttachedAffidavits(dcnAIEntity.getAttachedAffidavits());
		dcnReport.setAttachedDepositions(dcnAIEntity.getAttachedDepositions());
		dcnReport.setAttachedStateForms(dcnAIEntity.getAttachedStateForms());
		dcnReport.setAttachedPersonelRecords(dcnAIEntity.getAttachedPersonelRecords());
		dcnReport.setAttachedStipParties(dcnAIEntity.getAttachedStipParties());
		dcnReport.setAttachedOthersComments(dcnAIEntity.getAttachedOthersComments());

		dcnReport.setAttachedOthers(dcnAIEntity.getAttachedOthers());
		dcnReport.setDcnPagesAmount(dcnAIEntity.getDcnPagesAmount());

		dcnReport.setDcnSentDate(dcnAIEntity.getDcnSentDate() != null ? claim.getDcnRecDate() : StringUtils.EMPTY);
		try {
			dcnReport.setDcnAISentOutDate(claim.getDcnRecDate() != null
					? new SimpleDateFormat("MM-dd-yyyy hh:mm a").parse(claim.getDcnRecDate())
					: null);
		} catch (java.text.ParseException e1) {
			// TODO Auto-generated catch block
			// e1.printStackTrace();
			throw new ApplicationException("invalid dcn received date");
		}
		dcnReport.setDcnSentDateDay(null);
		dcnReport.setDcnSentDateMonth(StringUtils.EMPTY);
		dcnReport.setDcnSentDateYear(null);
		Calendar cal = Calendar.getInstance();
		if (claim.getDcnRecDate() != null) {
			try {
				cal.setTime(new SimpleDateFormat("MM-dd-yyyy hh:mm a").parse(claim.getDcnRecDate()));
			} catch (java.text.ParseException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException(e.getMessage());
			}
			/*
			 * int year = cal.get(Calendar.YEAR); System.out.println(year); int month =
			 * cal.get(Calendar.MONTH); System.out.println(month); int day =
			 * cal.get(Calendar.DAY_OF_MONTH); System.out.println(day); String montheee =
			 * cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault());
			 * System.out.println(montheee);
			 */
			dcnReport.setDcnSentDateDay(cal.get(Calendar.DAY_OF_MONTH));
			dcnReport.setDcnSentDateMonth(cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault()));
			dcnReport.setDcnSentDateYear(cal.get(Calendar.YEAR));
		}

		if (claim.getDcnRecDate() != null) {
			try {
				dcnReport.setDcnReceivedDateDate(
						new SimpleDateFormat("MM-dd-yyyy hh:mm a").parse(claim.getDcnRecDate()));
			} catch (java.text.ParseException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("invalid dcn received date");
			}
		}

		String employerAttorneyNames = "";
		List<Employer> employerList = new ArrayList<Employer>();
		String emplServiceSentTo = "";
		String emplAttorneyServiceSentTo = "";
		String emplAttorneyCTServiceSentTo = "";
		String emplInsServiceSentTo = "";
		String emplTPAServiceSentTo = "";
		for (Employer employer : dcnReport.getEmployers()) {
			emplServiceSentTo = "";
			emplAttorneyServiceSentTo = "";
			emplAttorneyCTServiceSentTo = "";
			emplInsServiceSentTo = "";
			emplTPAServiceSentTo = "";

			if (StringUtils.isNotEmpty(employerAttorneyNames)) {
				employerAttorneyNames += " ,  ";
			}

			employerAttorneyNames += employer.getAttorneyName();

			if (null != employer.getEmplServiceBy()) {

				if (employer.getEmplServiceBy().equals("Mail")) {
					emplServiceSentTo = employer.getAddress() + " " + employer.getAddress2() + " " + employer.getCity()
							+ " - " + employer.getEmplZip() + " " + employer.getState();
				} else if (employer.getEmplServiceBy().equals("Fax")) {
					emplServiceSentTo = employer.getEmpFaxNo();
				} else if (employer.getEmplServiceBy().equals("Email")) {
					emplServiceSentTo = employer.getEmail();
				}
			}
			if (null != employer.getAttorneyServiceBy()) {
				if (employer.getAttorneyServiceBy().equals("Mail")) {
					if (StringUtils.isNotEmpty(employer.getAttorneyAddress1())) {
						emplAttorneyServiceSentTo = employer.getAttorneyAddress1() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getAttorneyAddress2())) {
						emplAttorneyServiceSentTo += employer.getAttorneyAddress2() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getAttorneyCity())) {
						emplAttorneyServiceSentTo += employer.getAttorneyCity() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getAttorneyZip())) {
						emplAttorneyServiceSentTo += employer.getAttorneyZip() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getAttorneyState())) {
						emplAttorneyServiceSentTo += employer.getAttorneyState() + " ";
					}

				} else if (employer.getAttorneyServiceBy().equals("Fax")) {
					if (StringUtils.isNotEmpty(employer.getAttorneyFaxNo())) {
						emplAttorneyServiceSentTo = employer.getAttorneyFaxNo();
					}

				} else if (employer.getAttorneyServiceBy().equals("Email")) {
					if (StringUtils.isNotEmpty(employer.getAttorneyEmail())) {
						emplAttorneyServiceSentTo = employer.getAttorneyEmail();
					}

				}
			}

			if (null != employer.getAttorneyCTServiceBy()) {
				if (employer.getAttorneyCTServiceBy().equals("Fax")) {
					if (StringUtils.isNotEmpty(employer.getContactFaxNo())) {
						emplAttorneyCTServiceSentTo = employer.getContactFaxNo();
					}

				} else if (employer.getAttorneyCTServiceBy().equals("Email")) {
					if (StringUtils.isNotEmpty(employer.getContactEmail())) {
						emplAttorneyCTServiceSentTo = employer.getContactEmail();
					}

				}
			}
			if (null != employer.getInsServiceBy()) {
				if (employer.getInsServiceBy().equals("Mail")) {

					if (StringUtils.isNotEmpty(employer.getInsAddress())) {
						emplInsServiceSentTo = employer.getInsAddress() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getInsAddress2())) {
						emplInsServiceSentTo += employer.getInsAddress2() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getInsCity())) {
						emplInsServiceSentTo += employer.getInsCity() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getInsZip())) {
						emplInsServiceSentTo += employer.getInsZip() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getInsState())) {
						emplInsServiceSentTo += employer.getInsState() + " ";
					}

				} else if (employer.getInsServiceBy().equals("Fax")) {
					if (StringUtils.isNotEmpty(employer.getInsFaxNo())) {
						emplInsServiceSentTo = employer.getInsFaxNo();
					}
				} else if (employer.getInsServiceBy().equals("Email")) {
					if (StringUtils.isNotEmpty(employer.getInsEmail())) {
						emplInsServiceSentTo = employer.getInsEmail();
					}
				}
			}
			if (null != employer.getTpaServiceBy()) {
				if (employer.getTpaServiceBy().equals("Mail")) {

					if (StringUtils.isNotEmpty(employer.getTpaAddress())) {
						emplTPAServiceSentTo = employer.getTpaAddress() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getTpaAddress2())) {
						emplTPAServiceSentTo += employer.getTpaAddress2() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getTpaCity())) {
						emplTPAServiceSentTo += employer.getTpaCity() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getTpaZip())) {
						emplTPAServiceSentTo += employer.getTpaZip() + " ";
					}
					if (StringUtils.isNotEmpty(employer.getTpaState())) {
						emplTPAServiceSentTo += employer.getTpaState() + " ";
					}

				} else if (employer.getTpaServiceBy().equals("Fax")) {
					if (StringUtils.isNotEmpty(employer.getTpaFaxNo())) {
						emplTPAServiceSentTo = employer.getTpaFaxNo();
					}
				} else if (employer.getTpaServiceBy().equals("Email")) {
					if (StringUtils.isNotEmpty(employer.getTpaEmail())) {
						emplTPAServiceSentTo = employer.getTpaEmail();
					}

				}
			}
			employer.setEmplServiceSentTo(emplServiceSentTo);
			employer.setAttorneyServiceSentTo(emplAttorneyServiceSentTo);
			employer.setAttorneyCTServiceSentTo(emplAttorneyCTServiceSentTo);
			employer.setInsuranceServiceSentTo(emplInsServiceSentTo);
			employer.setTpaServiceSentTo(emplTPAServiceSentTo);
			employerList.add(employer);

		}

		dcnReport.setEmployerAttorneyNames(employerAttorneyNames);
		List<PartyAdditionalIssuesInclusion> partyAIList = getDCNAIPartyListByDCNAIId(dcnAIEntity.getDcnAIId());
		dcnReport.setPartyAIList(partyAIList);
		return employerList;
	}

	private JasperPrint fillJasperReportWithSubReport(DCNReport dcnReport, JasperDesign reportName,
			JasperDesign subReport1, JasperDesign subReport2, String subReportName, String subReportName1,
			String tnSealImg, List<Employer> employerList) throws JRException {

		JasperReport jasperReport = JasperCompileManager.compileReport(reportName);
		JasperReport subjasperReport = JasperCompileManager.compileReport(subReport1);
		JasperReport subjasperReport1 = JasperCompileManager.compileReport(subReport2);
		List<DCNReport> dataList = new ArrayList<DCNReport>();

		dcnReport.setEmployers(employerList);

		dataList.add(dcnReport);

		Map<String, Object> dataParamsMap = new HashMap<String, Object>();
		dataParamsMap.put("isSubreportParameterForDCNAI", dcnReport.getAdditionalIssuesIncluded());
		dataParamsMap.put("dcnAIPath", reportName);
		dataParamsMap.put("employerPath", subReportName.replaceAll("jrxml", "jasper"));
		dataParamsMap.put("dcnAIPartyPath", subReportName1.replaceAll("jrxml", "jasper"));
		dataParamsMap.put("tnSealImg", tnSealImg);
		dataParamsMap.put("employerList", employerList);
		dataParamsMap.put("subreportParameter", subjasperReport);
		dataParamsMap.put("subreportParameterForDCNAI", subjasperReport1);

		JRBeanCollectionDataSource beanColDataSource = new JRBeanCollectionDataSource(dataList);

		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, dataParamsMap, beanColDataSource);

		return jasperPrint;
	}

	@Override
	public Claim generateDCNAI(Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub

		List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
		JasperPrint jasperPrint = null;
		DCNReport dcnReport = loadDCNReportObject(claim);

		try {

			String path = System.getProperty("jboss.server.base.dir");
			// URL f = getClass().getClassLoader().getResource("/templates/dcn.jrxml");
			InputStream f = getClass().getClassLoader().getResourceAsStream("resources/dcn.jrxml");
			JasperDesign fjasperDesign = JRXmlLoader.load(f);

			// URL f = getClass().getClassLoader().getResource("dcn.jrxml");
			// URL tnSealImg =
			// getClass().getClassLoader().getResource("/templates/TN_seal_tn-small.gif");
			// URL tnSealImg =
			// getClass().getClassLoader().getResource("TN_seal_tn-small.gif");
			String tnSealImg = getClass().getClassLoader().getResource("resources/images/TN_seal_tn-small.gif")
					.toString();
			jasperPrint = fillJasperReportreport(dcnReport, fjasperDesign, tnSealImg);

			byte[] dcnByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
			claim.setDcnbyteArray(dcnByteArray);

			jasperPrints.add(jasperPrint);

			List<Employer> employerList = loadDCNAIObject(claim, dcnReport);
			// f = getClass().getClassLoader().getResource("/templates/dcnai.jrxml");

			f = getClass().getClassLoader().getResourceAsStream("resources/dcnai.jrxml");
			fjasperDesign = JRXmlLoader.load(f);
			// f = getClass().getClassLoader().getResource("dcnai.jrxml");

			// URL f1 =
			// getClass().getClassLoader().getResource("/templates/employer.jrxml");
			// URL f1 = getClass().getClassLoader().getResource("employer.jrxml");
			InputStream f1 = getClass().getClassLoader().getResourceAsStream("resources/employer.jrxml");
			JasperDesign f1jasperDesign = JRXmlLoader.load(f1);
			String f1path = getClass().getClassLoader().getResource("resources/employer.jrxml").toString();

			// URL f2 =
			// getClass().getClassLoader().getResource("/templates/dcnAIParty.jrxml");
			// URL f2 = getClass().getClassLoader().getResource("dcnAIParty.jrxml");
			InputStream f2 = getClass().getClassLoader().getResourceAsStream("resources/dcnAIParty.jrxml");
			JasperDesign f2jasperDesign = JRXmlLoader.load(f2);
			String f2path = getClass().getClassLoader().getResource("resources/dcnAIParty.jrxml").toString();
			jasperPrint = this.fillJasperReportWithSubReport(dcnReport, fjasperDesign, f1jasperDesign, f2jasperDesign,
					f1path, f2path, tnSealImg, employerList);

			byte[] dcnaiByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
			claim.setDcnaibyteArray(dcnaiByteArray);
			jasperPrints.add(jasperPrint);

			if (!dcnReport.getUefSelected()) {
				// f = new File("/TNComp/DCNPage2CoverLetter.jrxml");
				// f =
				// getClass().getClassLoader().getResource("/templates/DCNPage2CoverLetter.jrxml");
				f = getClass().getClassLoader().getResourceAsStream("resources/DCNPage2CoverLetter.jrxml");
				fjasperDesign = JRXmlLoader.load(f);
				// f = getClass().getClassLoader().getResource("DCNPage2CoverLetter.jrxml");
				jasperPrint = fillJasperReportreport(dcnReport, fjasperDesign, tnSealImg);
				jasperPrints.add(jasperPrint);
			}
			if (dcnReport.getUefSelected()) {

				// f =
				// getClass().getClassLoader().getResource("/templates/DCNPage2UEFCoverLetter.jrxml");
				f = getClass().getClassLoader().getResourceAsStream("resources/DCNPage2UEFCoverLetter.jrxml");
				fjasperDesign = JRXmlLoader.load(f);
				// f =
				// Thread.currentThread().getContextClassLoader().getResource("/templates/DCNPage2UEFCoverLetter.jrxml");

				// f = getClass().getClassLoader().getResource("DCNPage2UEFCoverLetter.jrxml");
				jasperPrint = fillJasperReportreport(dcnReport, fjasperDesign, tnSealImg);
				jasperPrints.add(jasperPrint);
			}

			// Create new FileOutputStream or you can use Http Servlet
			// Response.getOutputStream() to get Servlet output stream
			// Or if you want bytes create ByteArrayOutputStream
			ByteArrayOutputStream byteArrayOutStream = new ByteArrayOutputStream();

			byte[] bytesreport = exportCombineJasperPrintReport(jasperPrints, byteArrayOutStream);

			claim.setCombineReport(bytesreport);

		} catch (JRException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error while generating dcn");
		} /*
			 * catch (IOException e) { // TODO Auto-generated catch block
			 * //e.printStackTrace(); }
			 */

		return claim;
	}

	@Override
	public List<DocumentIndex> getAllMostDocuments(Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub

		// Claim claim = getClaim(claimId, "Edit");
		List<ClaimEmployerDetail> claimEmployerDetails = claim.getClaimEmployerDetails();
		List<DocumentIndex> documentIndexies = new ArrayList<DocumentIndex>();
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;
		// Setup the auth
		HttpClient clientGet = this.setupSquare9Auth();
		// Get a license
		String token = this.getSquare9License();

		if (null != token) {

			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/lists/4");
			String envSmartUrl = dao.getParamValue("smart.search.url");
			String smartDatabase = dao.getParamValue("smart.search.database");
			String smartMostArchive = dao.getParamValue("smart.search.most.archive");

			String smartMostArchiveSearch = dao.getParamValue("smart.search.most.archive.search");
			String smartMostArchiveSearchPrompt = dao.getParamValue("smart.search.most.archive.search.prompt");

			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMostArchive
					+ "/searches?Token=" + token + "&format=json";

			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103/searches?Token="+
			// token +"&format=json");
			getter = new HttpGet(url);
			// getter = new
			// HttpGet("http://localhost:8081/square9api/api/dbs/16/archives/78/searches?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			content = null;

			String hashValue = "";
			try {
				response = clientGet.execute(getter);

				BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
				String result = "";

				while ((result = br.readLine()) != null) {
					JSONArray ja = new JSONArray(result);
					for (int i = 0; i < ja.length(); i++) {
						Integer idValue = (Integer) ja.getJSONObject(i).get("Id");
						if (idValue.equals(Integer.parseInt(smartMostArchiveSearch))) {
							hashValue = ja.getJSONObject(i).getString("Hash");
							break;
						}
					}
					// hashValue = new JSONArray(result).getJSONObject(1).getString("Hash");

					/*
					 * for(int i=0;i<arrayObj.length();i++){ JSONObject obj =
					 * arrayObj.getJSONObject(i); hashValue = (String) obj.get("Hash");
					 * System.out.println("jsonObject****"+hashValue);
					 * 
					 * 
					 * }
					 */
				}
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				// System.out.println("content****"+content);

			} catch (ClientProtocolException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			}
			String page = "1";
			String rows = "500";
			for (ClaimEmployerDetail claimEmployerDetail : claimEmployerDetails) {
				String criteria = "%7B%22" + smartMostArchiveSearchPrompt + "%22%3A%22" + claimEmployerDetail.getRfaId()
						+ "%22%7D";// %7B%224996%3A%22%3A%2220160100001%22%7D
				// String jsonObj = "{\""
				// getter = new
				// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
				// token +"&format=json");
				// getter = new
				// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
				// token +"&format=json");
				// getter = new
				// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78?Token="+
				// token +"&format=json&type=fields");

				// url =envSmartUrl + "/square9api/api/dbs/"+ smartDatabase
				// +"/searches/"+smartMostArchiveSearch+"/archive/"+ smartMostArchive+
				// "/documents?SearchCriteria="+criteria+"&SecureId="+hashValue +"&Token="+
				// token +"&format=json";

				// url =envSmartUrl + "/square9api/api/dbs/"+ smartDatabase
				// +"/searches/"+smartMostArchiveSearch+"/archive/"+ smartMostArchive+
				// "/documents?page=1&RecordsPerPage=500&SecureId="+hashValue +"&Token="+ token
				// +"&format=json";

				url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/searches/" + smartMostArchiveSearch
						+ "/archive/" + smartMostArchive + "/documents?page=" + page + "&RecordsPerPage=" + rows
						+ "&SearchCriteria=" + criteria + "&SecureId=" + hashValue + "&Token=" + token + "&format=json";
				getter = new HttpGet(url);

				// getter = new
				// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/18/searches/277/archive/138/documents?SearchCriteria=%7B%224996%3A%22%3A%2220160100001%22%7D&SecureId=b974814b3cc19e8fef77a398c9e84e078e00834670b42476961b06f7066b7713&Token=9206d9c6-264d-41ae-9790-29f212061f42&format=json");

				// getter = new
				// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
				// getter = new
				// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
				// token +"&format=json");
				content = null;
				Integer docId = 0;

				try {
					response = clientGet.execute(getter);
					// content = new JSONObject( EntityUtils.toString(response.getEntity()));
					// System.out.println("content****"+content);
					BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
					String result = "";

					Object object = null;
					JSONArray arrayObj = null;
					JSONArray arrayObj1 = null;
					JSONArray arrayObj2 = null;

					JSONObject jsonObject = null;
					DocumentIndex documentIndex = null;
					arrayObj = (JSONArray) object;
					Integer id;
					HashMap fieldHM = new HashMap();
					while ((result = br.readLine()) != null) {
						// output = result.replace("[", "").replace("]", "");
						// arrayObj = new JSONArray(result);
						jsonObject = new JSONObject(result);
						arrayObj2 = jsonObject.getJSONArray("Fields");
						for (int k = 0; k < arrayObj2.length(); k++) {
							JSONObject fieldObj = arrayObj2.getJSONObject(k);
							fieldHM.put(((String) fieldObj.get("Name")).trim(), (Integer) fieldObj.get("ID"));
						}
						arrayObj = jsonObject.getJSONArray("Docs");

						for (int i = 0; i < arrayObj.length(); i++) {
							JSONObject obj = arrayObj.getJSONObject(i);
							documentIndex = new DocumentIndex();
							documentIndex.setDocHash((String) obj.get("Hash"));

							documentIndex.setDocId(((Integer) obj.get("Id")).toString());
							documentIndex.setDocIdInt(((Integer) obj.get("Id")));
							arrayObj1 = obj.getJSONArray("Fields");
							for (int j = 0; j < arrayObj1.length(); j++) {
								if (null != arrayObj1.getJSONObject(j)) {
									JSONObject obj1 = arrayObj1.getJSONObject(j);
									id = (Integer) obj1.get("ID");

									if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_NBR")).intValue()) {
										documentIndex.setStateFileNumberId(id);
										documentIndex.setStateFileNumberValue((String) obj1.get("VAL"));
									} else if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_YR")).intValue()) {
										documentIndex.setStateFileYearId(id);
										documentIndex.setStateFileYearValue((String) obj1.get("VAL"));
									}

									else if (id.intValue() == ((Integer) fieldHM.get("DOCKET NUMBER")).intValue()) {
										documentIndex.setDocketNumberId(id);
										documentIndex.setDocketNumberValue(
												!obj1.get("VAL").equals("null") ? (String) obj1.get("VAL") : "");
									} else if (id.intValue() == ((Integer) fieldHM.get("FORM_TYPE")).intValue()) {
										documentIndex.setFormTypeId(id);
										documentIndex.setFormTypeValue((String) obj1.get("VAL"));
									} else if (id.intValue() == ((Integer) fieldHM.get("WC TYPE")).intValue()) {
										documentIndex.setWcTypeId(id);
										documentIndex.setWcTypeValue((String) obj1.get("VAL"));
									} else if (id.intValue() == ((Integer) fieldHM.get("USER_NAME")).intValue()) {
										documentIndex.setUserNameId(id);
										documentIndex.setUserNameValue((String) obj1.get("VAL"));
									} else if (id.intValue() == ((Integer) fieldHM.get("DTE_OF_INJR")).intValue()) {
										documentIndex.setDateOfInjuryId(id);
										documentIndex.setDateOfInjuryValue((String) obj1.get("VAL"));

										DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
										DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
										if (StringUtils.isNotEmpty(documentIndex.getDateOfInjuryValue())) {

											Date d = format1.parse(documentIndex.getDateOfInjuryValue());
											documentIndex.setDateOfInjuryValueDT(d);
											documentIndex.setDateOfInjuryValue(format.format(d));
										} else {
											documentIndex.setDateOfInjuryValue("");
										}
									}

									else if (id.intValue() == ((Integer) fieldHM.get("RCV_DTE")).intValue()) {
										documentIndex.setReceiveDateId(id);
										documentIndex.setReceivedDateValue((String) obj1.get("VAL"));

										DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
										DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
										if (StringUtils.isNotEmpty(documentIndex.getReceivedDateValue())) {

											Date d = format1.parse(documentIndex.getReceivedDateValue());
											documentIndex.setReceivedDateValueDT(d);
											documentIndex.setReceivedDateValue(format.format(d));
										} else {
											documentIndex.setReceivedDateValue("");
										}
									}

									else if (id.intValue() == ((Integer) fieldHM.get("RFA_ID")).intValue()) {
										documentIndex.setRfaId(id);
										documentIndex.setRfaValue((String) obj1.get("VAL"));
									} else if (id.intValue() == ((Integer) fieldHM.get("WC SUB_TYP")).intValue()) {
										documentIndex.setWcSubTypeId(id);
										documentIndex.setWcSubTypeValue((String) obj1.get("VAL"));
									} else if (id.intValue() == ((Integer) fieldHM.get("SSN")).intValue()) {
										documentIndex.setSsnId(id);
										documentIndex.setSsnValue((String) obj1.get("VAL"));
									} else if (id.intValue() == ((Integer) fieldHM.get("DISASSOCIATE")).intValue()) {
										documentIndex.setDisassociateId(id);
										documentIndex.setDisassociateValue((String) obj1.get("VAL"));
									}

								}
							}

							/*
							 * for(ClaimEmployerDetail claimEmployerDetail: claimEmployerDetails){
							 * if(claimEmployerDetail.getStateFileNumber().equals(documentIndex.
							 * getStateFileNumberValue()) &&
							 * claimEmployerDetail.getStateFileYr().equals(documentIndex.
							 * getStateFileYearValue()) &&
							 * claimEmployerDetail.getRfaId().toString().equals(documentIndex.getRfaValue())
							 * && StringUtils.isNotEmpty(documentIndex.getDisassociateValue()) &&
							 * documentIndex.getDisassociateValue().equals("NO")){
							 */
							if (StringUtils.isEmpty(documentIndex.getDisassociateValue())
									|| (StringUtils.isNotEmpty(documentIndex.getDisassociateValue())
											&& documentIndex.getDisassociateValue().equals("NO"))) {
								documentIndexies.add(documentIndex);
							}

							/*
							 * break; } }
							 */

						}

					}
					if (documentIndexies.size() > 1) {
						Collections.sort(documentIndexies, DocumentIndex.ReceivedDateComparator);
					}
					// content = new JSONObject( EntityUtils.toString(response.getEntity()));
					// System.out.println("content****"+content);

				} catch (ClientProtocolException e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
					throw new ApplicationException("Smart Search Server down.", e);
				} catch (JSONException e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
					throw new ApplicationException("Smart Search Server down.", e);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
					throw new ApplicationException("Smart Search Server down.", e);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
					throw new ApplicationException("Smart Search Server down.", e);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
					throw new ApplicationException("Smart Search Server down.", e);
				}

			}

			releaseSquare9License(token, clientGet);
		} else {

		}

		return documentIndexies;
	}

	private void releaseSquare9License(String token, HttpClient clientGet) throws ApplicationException {
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String url = envSmartUrl + "/square9api/api/licenses/" + token;
		HttpDelete licDelete = new HttpDelete(url);
		clientGet.equals(licDelete);
	}

	@Override
	public List<DocumentIndex> getAllDocuments(Claim claim) throws ApplicationException {

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");

		String smartMainArchive = dao.getParamValue("smart.search.main.archive");

		String smartMainArchiveSearch = dao.getParamValue("smart.search.main.archive.search");
		String smartMainArchiveSearchPrompt = dao.getParamValue("smart.search.main.archive.search.prompt");
		/*
		 * try { this.findAppointments(); } catch (Exception e) { // TODO Auto-generated
		 * catch block //e.printStackTrace(); } return new ArrayList<DocumentIndex>();
		 */

		// Claim claim = getClaim(claimId, "Edit");
		List<ClaimEmployerDetail> claimEmployerDetails = claim.getClaimEmployerDetails();
		List<DocumentIndex> documentIndexies = new ArrayList<DocumentIndex>();
		String token = null;
		HttpResponse response = null;
		HttpGet getter = null;

		HttpClient clientGet = setupSquare9Auth();

		// Get a license

		token = this.getSquare9License();

		// Get a license

		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/lists/4");
		String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMainArchive
				+ "/searches?Token=" + token + "&format=json";
		// getter = new
		// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
		// token +"&format=json");
		getter = new HttpGet(url);
		// getter = new
		// HttpGet("http://localhost:8081/square9api/api/dbs/16/archives/78/searches?Token="+
		// token +"&format=json");
		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
		// token +"&format=json");

		String hashValue = "";
		try {
			response = clientGet.execute(getter);

			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			String result = "";

			while ((result = br.readLine()) != null) {
				JSONArray ja = new JSONArray(result);
				for (int i = 0; i < ja.length(); i++) {
					Integer idValue = (Integer) ja.getJSONObject(i).get("Id");
					if (idValue.equals(Integer.parseInt(smartMainArchiveSearch))) {
						hashValue = ja.getJSONObject(i).getString("Hash");
						break;
					}
				}
				// hashValue = new JSONArray(result).getJSONObject(11).getString("Hash");

			}
			// content = new JSONObject( EntityUtils.toString(response.getEntity()));
			// System.out.println("content****"+content);

		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}
		String page = "1";
		String rows = "500";
		String criteria = "";
		for (ClaimEmployerDetail claimEmployerDetail : claimEmployerDetails) {
			// String criteria =
			// "%7B%22"+smartMainArchiveSearchPrompt+"%22%3A%22"+claim.getDocketNo()+"%22%7D";//%7B%224996%3A%22%3A%2220160100001%22%7D
			// criteria =
			// "%7B%22"+"5008"+"%22%3A%22"+"2012155148"+"%22%7D";//%7B%224996%3A%22%3A%2220160100001%22%7D
			// //2017214287
			criteria = "%7B%22" + smartMainArchiveSearchPrompt + "%22%3A%22" + claimEmployerDetail.getRfaId()
					+ "%22%7D";
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78?Token="+
			// token +"&format=json&type=fields");

			// url =envSmartUrl + "/square9api/api/dbs/"+ smartDatabase
			// +"/searches/"+smartMainArchiveSearch+"/archive/"+ smartMainArchive+
			// "/documents?page=1&RecordsPerPage=500&SecureId="+hashValue +"&Token="+ token
			// +"&format=json";
			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/searches/" + smartMainArchiveSearch
					+ "/archive/" + smartMainArchive + "/documents?page=" + page + "&RecordsPerPage=" + rows
					+ "&SearchCriteria=" + criteria + "&SecureId=" + hashValue + "&Token=" + token + "&format=json";

			getter = new HttpGet(url);
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");

			try {
				response = clientGet.execute(getter);
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				// System.out.println("content****"+content);
				BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
				String result = "";

				Object object = null;
				JSONArray arrayObj = null;
				JSONArray arrayObj1 = null;
				JSONArray arrayObj2 = null;

				JSONObject jsonObject = null;
				DocumentIndex documentIndex = null;
				arrayObj = (JSONArray) object;
				Integer id;
				HashMap fieldHM = new HashMap();
				while ((result = br.readLine()) != null) {
					// output = result.replace("[", "").replace("]", "");
					// arrayObj = new JSONArray(result);
					jsonObject = new JSONObject(result);
					arrayObj2 = jsonObject.getJSONArray("Fields");
					for (int k = 0; k < arrayObj2.length(); k++) {
						JSONObject fieldObj = arrayObj2.getJSONObject(k);
						fieldHM.put(((String) fieldObj.get("Name")).trim(), (Integer) fieldObj.get("ID"));
					}
					arrayObj = jsonObject.getJSONArray("Docs");
					// hashValue = (String)jsonObject.get("Hash");
					// ystem.out.println("jsonObject****"+hashValue);
					for (int i = 0; i < arrayObj.length(); i++) {
						JSONObject obj = arrayObj.getJSONObject(i);
						documentIndex = new DocumentIndex();
						documentIndex.setDocHash((String) obj.get("Hash"));

						documentIndex.setDocId(((Integer) obj.get("Id")).toString());
						documentIndex.setDocIdInt(((Integer) obj.get("Id")));
						arrayObj1 = obj.getJSONArray("Fields");
						for (int j = 0; j < arrayObj1.length(); j++) {
							if (null != arrayObj1.getJSONObject(j)) {
								JSONObject obj1 = arrayObj1.getJSONObject(j);
								id = (Integer) obj1.get("ID");

								if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_NBR")).intValue()) {
									documentIndex.setStateFileNumberId(id);
									documentIndex.setStateFileNumberValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_YR")).intValue()) {
									documentIndex.setStateFileYearId(id);
									documentIndex.setStateFileYearValue((String) obj1.get("VAL"));
								}

								else if (id.intValue() == ((Integer) fieldHM.get("DOCKET NUMBER")).intValue()) {
									documentIndex.setDocketNumberId(id);
									documentIndex.setDocketNumberValue(
											!obj1.get("VAL").equals("null") ? (String) obj1.get("VAL") : "");
								} else if (id.intValue() == ((Integer) fieldHM.get("FORM_TYPE")).intValue()) {
									documentIndex.setFormTypeId(id);
									documentIndex.setFormTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("WC TYPE")).intValue()) {
									documentIndex.setWcTypeId(id);
									documentIndex.setWcTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("DTE_OF_INJR")).intValue()) {
									documentIndex.setDateOfInjuryId(id);
									documentIndex.setDateOfInjuryValue((String) obj1.get("VAL"));
									DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
									DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
									if (StringUtils.isNotEmpty(documentIndex.getDateOfInjuryValue())) {

										Date d = format1.parse(documentIndex.getDateOfInjuryValue());
										documentIndex.setDateOfInjuryValueDT(d);
										documentIndex.setDateOfInjuryValue(format.format(d));
									} else {
										documentIndex.setDateOfInjuryValue("");
									}
								} else if (id.intValue() == ((Integer) fieldHM.get("RFA_ID")).intValue()) {
									documentIndex.setRfaId(id);
									documentIndex.setRfaValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("WC SUB_TYP")).intValue()) {
									documentIndex.setWcSubTypeId(id);
									documentIndex.setWcSubTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("SSN")).intValue()) {
									documentIndex.setSsnId(id);
									documentIndex.setSsnValue((String) obj1.get("VAL"));
								}

							}
						}

						/*
						 * for(ClaimEmployerDetail claimEmployerDetail: claimEmployerDetails){
						 * if(claimEmployerDetail.getStateFileNumber().equals(documentIndex.
						 * getStateFileNumberValue()) &&
						 * claimEmployerDetail.getStateFileYr().equals(documentIndex.
						 * getStateFileYearValue()) &&
						 * claimEmployerDetail.getRfaId().toString().equals(documentIndex.getRfaValue())
						 * && StringUtils.isNotEmpty(documentIndex.getDisassociateValue()) &&
						 * documentIndex.getDisassociateValue().equals("NO")){
						 */
						if (StringUtils.isEmpty(documentIndex.getDisassociateValue())
								|| (StringUtils.isNotEmpty(documentIndex.getDisassociateValue())
										&& documentIndex.getDisassociateValue().equals("NO"))) {
							documentIndexies.add(documentIndex);
						}
						/*
						 * break; } }
						 */

					}

				}
				if (documentIndexies.size() > 1) {
					Collections.sort(documentIndexies, DocumentIndex.ReceivedDateComparator);
				}
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				// System.out.println("content****"+content);

			} catch (ClientProtocolException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			}

		}

		// release your license.
		releaseSquare9License(token, clientGet);

		// EmailUtil.sendMeetingInvite();

		return documentIndexies;
	}

	@Override
	public List<TNCompStaticValue> getWCTypes() throws ApplicationException {
		// TODO Auto-generated method stub
		return tnCompService.getWCTypeStaticValues();
	}

	@Override
	public List<TNCompStaticValue> getWCSubTypes() throws ApplicationException {
		// TODO Auto-generated method stub
		return tnCompService.getWCSubTypeStaticValues();
	}

	@Override
	public DocumentIndex saveCourtAttachmentIndex(DocumentIndex documentIndex) throws ApplicationException {
		// TODO Auto-generated method stub
		InputStream s9File = null;
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		HttpClient clientGet = null;
		String token = null;
		StringEntity entity;
		try {
			clientGet = setupSquare9Auth();

			// Get a license

			token = this.getSquare9License();

			if (documentIndex.getDisassociateValue().equals("YES")) {
				entity = new StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":195,\"VAL\":\"YES\"}]}}");
				Claim claim = new Claim();
				Long claimId = dao.getClaimFromDocketNo(documentIndex.getDocketNumberValue());
				claim.setClaimId(claimId);

				dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(
						createClaimSummary(claim, documentIndex.getWcTypeValue(), documentIndex.getWcSubTypeValue(),
								"Attachment Disassociated", documentIndex.getUserNameValue())));

			} else {
				entity = new StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":195,\"VAL\":\"NO\"}]}}");

			}

			// Send it
			// HttpPost indexPost = new
			// HttpPost("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/101?token="
			// + token);

			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/api/dbs/16/archives/103/documents/"+documentIndex.getDocId()+"/save?token="
			// + token+"&SecureId="+documentIndex.getDocHash()+"&format=json");
			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartCourtArchive
					+ "/documents/" + documentIndex.getDocId() + "/save?token=" + token + "&SecureId="
					+ documentIndex.getDocHash() + "&format=json";
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/104/documents/"+documentIndex.getDocId()+"/save?token="
			// + token+"&SecureId="+documentIndex.getDocHash()+"&format=json");
			HttpPost indexPost = new HttpPost(url);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(entity);
			HttpResponse indexResponse = clientGet.execute(indexPost);
			BufferedReader br = new BufferedReader(new InputStreamReader((indexResponse.getEntity().getContent())));
			String result = "";

			// Object object=null;
			// JSONArray arrayObj=(JSONArray) object;

			while ((result = br.readLine()) != null) {

			}
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		releaseSquare9License(token, clientGet);

		return documentIndex;

	}

	@Override
	public DocumentIndex saveCourtAttachmentIndexSuperRole(DocumentIndex documentIndex) throws ApplicationException {
		// TODO Auto-generated method stub
		InputStream s9File = null;
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		HttpClient clientGet = null;
		String token = null;
		StringEntity entity;
		try {
			clientGet = setupSquare9Auth();

			// Get a license

			token = this.getSquare9License();
			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String receivedDate = "";
			String dateOfInjury = "";
			if (null != documentIndex.getReceivedDateValue()) {
				df = new SimpleDateFormat("MM-dd-yyyy");
				Date recDate = null;
				try {
					recDate = df.parse(documentIndex.getReceivedDateValue());
				} catch (java.text.ParseException e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
				}
				Date injDate = null;
				try {
					injDate = df.parse(documentIndex.getDateOfInjuryValue());
				} catch (java.text.ParseException e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
				}
				df = new SimpleDateFormat("MM/dd/yyyy");
				receivedDate = df.format(recDate);

				dateOfInjury = df.format(injDate);
				entity = new StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":195,\"VAL\":\""
						+ documentIndex.getDisassociateValue() + "\"}" + ",{\"ID\":63,\"VAL\":\"" + receivedDate + "\"}"
						+ ",{\"ID\":58,\"VAL\":\"" + documentIndex.getStateFileYearValue() + "\"}"
						+ ",{\"ID\":60,\"VAL\":\"" + documentIndex.getStateFileNumberValue() + "\"}"
						+ ",{\"ID\":67,\"VAL\":\"" + documentIndex.getRfaValue() + "\"}" + ",{\"ID\":28,\"VAL\":\""
						+ dateOfInjury + "\"}" + ",{\"ID\":129,\"VAL\":\"" + documentIndex.getWcTypeValue() + "\"}"
						+ ",{\"ID\":56,\"VAL\":\"" + documentIndex.getWcSubTypeValue() + "\"}" + "]}}");
				log.info(entity.toString());
			} else {
				df = new SimpleDateFormat("MM-dd-yyyy");
				Date injDate = null;
				try {
					injDate = df.parse(documentIndex.getDateOfInjuryValue());
				} catch (java.text.ParseException e) {
					// TODO Auto-generated catch block
					// e.printStackTrace();
				}
				df = new SimpleDateFormat("MM/dd/yyyy");

				entity = new StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":195,\"VAL\":\""
						+ documentIndex.getDisassociateValue() + "\"}" + ",{\"ID\":58,\"VAL\":\""
						+ documentIndex.getStateFileYearValue() + "\"}" + ",{\"ID\":60,\"VAL\":\""
						+ documentIndex.getStateFileNumberValue() + "\"}" + ",{\"ID\":67,\"VAL\":\""
						+ documentIndex.getRfaValue() + "\"}" + ",{\"ID\":28,\"VAL\":\"" + dateOfInjury + "\"}"
						+ ",{\"ID\":129,\"VAL\":\"" + documentIndex.getWcTypeValue() + "\"}" + ",{\"ID\":56,\"VAL\":\""
						+ documentIndex.getWcSubTypeValue() + "\"}" + "]}}");

				log.info(entity.toString());

			}

			if (documentIndex.getDisassociateValue().equals("YES")) {
				Claim claim = new Claim();
				Long claimId = dao.getClaimFromDocketNo(documentIndex.getDocketNumberValue());
				claim.setClaimId(claimId);

				dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(
						createClaimSummary(claim, documentIndex.getWcTypeValue(), documentIndex.getWcSubTypeValue(),
								"Attachment Disassociated", documentIndex.getUserNameValue())));

			}

			// Send it
			// HttpPost indexPost = new
			// HttpPost("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/101?token="
			// + token);

			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/api/dbs/16/archives/103/documents/"+documentIndex.getDocId()+"/save?token="
			// + token+"&SecureId="+documentIndex.getDocHash()+"&format=json");
			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartCourtArchive
					+ "/documents/" + documentIndex.getDocId() + "/save?token=" + token + "&SecureId="
					+ documentIndex.getDocHash() + "&format=json";
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/104/documents/"+documentIndex.getDocId()+"/save?token="
			// + token+"&SecureId="+documentIndex.getDocHash()+"&format=json");
			HttpPost indexPost = new HttpPost(url);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(entity);
			HttpResponse indexResponse = clientGet.execute(indexPost);
			BufferedReader br = new BufferedReader(new InputStreamReader((indexResponse.getEntity().getContent())));
			String result = "";

			// Object object=null;
			// JSONArray arrayObj=(JSONArray) object;

			while ((result = br.readLine()) != null) {

			}
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		releaseSquare9License(token, clientGet);

		return documentIndex;

	}

	@Override
	public Attachment getNewExternalDocument(ExternalUserRequestDocketAccess extDocketRequest)
			throws ApplicationException {

		Attachment attachment = new Attachment();
		if (!(externalUserService
				.getExternalUserRequestDocket(extDocketRequest.getUserId(), extDocketRequest.getDocketNo(), "Edit")
				.getIsGrantedAccess())) {
			throw new ApplicationException("The user doesn't have access to docket documents.");
		}
		attachment.setDocketNo(extDocketRequest.getDocketNo());

		return attachment;
	}

	@Override
	public List<DocumentIndex> getAllExternalDocuments(ExternalUserRequestDocketAccess extDocketRequest)
			throws ApplicationException {
		// TODO Auto-generated method stub
		Long claimId = dao.getClaimFromDocketNo(extDocketRequest.getDocketNo());
		Claim claim = getClaim(claimId.toString(), "Edit");
		List<ClaimEmployerDetail> claimEmployerDetails = claim.getClaimEmployerDetails();

		List<ExternalWCType> wcTypeList = tnCompService.getExternalWCTypeListForDownload();
		List<String> wcTypeDescList = new ArrayList<String>();
		for (int i = 0; i < wcTypeList.size(); i++) {
			wcTypeDescList.add(wcTypeList.get(i).getWcTypeDesc());
		}

		List<ExternalWCSubType> wcSubTypeList = tnCompService.getExternalWCSubTypeListForDownload();

		List<String> wcSubTypeDescList = new ArrayList<String>();
		for (int i = 0; i < wcSubTypeList.size(); i++) {
			wcSubTypeDescList.add(wcSubTypeList.get(i).getWcSubTypeDesc());
		}

		List<DocumentIndex> documentIndexies = new ArrayList<DocumentIndex>();
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;
		// Setup the auth
		HttpClient clientGet = this.setupSquare9Auth();
		// Get a license
		String token = this.getSquare9License();
		if (!(externalUserService
				.getExternalUserRequestDocket(extDocketRequest.getUserId(), extDocketRequest.getDocketNo(), "Edit")
				.getIsGrantedAccess())) {
			throw new ApplicationException("The user doesn't have access to docket documents.");
		}
		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/lists/4");
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		String smartCourtArchiveSearch = dao.getParamValue("smart.search.court.archive.search");
		String smartCourtArchiveSearchPrompt = dao.getParamValue("smart.search.court.archive.search.prompt");

		String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartCourtArchive
				+ "/searches?Token=" + token + "&format=json";

		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/lists/4");
		getter = new HttpGet(url);
		// getter = new
		// HttpGet("http://localhost:8081/square9api/api/dbs/16/archives/78/searches?Token="+
		// token +"&format=json");
		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
		// token +"&format=json");
		content = null;

		String hashValue = "";
		try {
			response = clientGet.execute(getter);

			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			String result = "";

			while ((result = br.readLine()) != null) {
				JSONArray ja = new JSONArray(result);
				for (int i = 0; i < ja.length(); i++) {
					Integer idValue = (Integer) ja.getJSONObject(i).get("Id");
					if (idValue.equals(Integer.parseInt(smartCourtArchiveSearch))) {
						hashValue = ja.getJSONObject(i).getString("Hash");
						break;
					}
				}
				// hashValue = new JSONArray(result).getJSONObject(1).getString("Hash");

				/*
				 * for(int i=0;i<arrayObj.length();i++){ JSONObject obj =
				 * arrayObj.getJSONObject(i); hashValue = (String) obj.get("Hash");
				 * System.out.println("jsonObject****"+hashValue);
				 * 
				 * 
				 * }
				 */
			}
			// content = new JSONObject( EntityUtils.toString(response.getEntity()));
			// System.out.println("content****"+content);

		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		String page = "1";
		String rows = "500";
		for (ClaimEmployerDetail claimEmployerDetail : claimEmployerDetails) {
			String criteria = "%7B%22" + smartCourtArchiveSearchPrompt + "%22%3A%22" + claimEmployerDetail.getRfaId()
					+ "%22%7D";// %7B%224996%3A%22%3A%2220160100001%22%7D

			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78?Token="+
			// token +"&format=json&type=fields");

			// url =envSmartUrl + "/square9api/api/dbs/"+ smartDatabase
			// +"/searches/"+smartCourtArchiveSearch+"/archive/"+ smartCourtArchive+
			// "/documents?page=1&RecordsPerPage=500&SecureId="+hashValue +"&Token="+ token
			// +"&format=json";

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/searches/" + smartCourtArchiveSearch
					+ "/archive/" + smartCourtArchive + "/documents?page=" + page + "&RecordsPerPage=" + rows
					+ "&SearchCriteria=" + criteria + "&SecureId=" + hashValue + "&Token=" + token + "&format=json";

			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/searches/111/archive/104/documents?SecureId="+hashValue
			// +"&Token="+ token +"&format=json");
			getter = new HttpGet(url);
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			content = null;
			Integer docId = 0;

			try {
				response = clientGet.execute(getter);
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				// System.out.println("content****"+content);
				BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
				String result = "";

				Object object = null;
				JSONArray arrayObj = null;
				JSONArray arrayObj1 = null;
				JSONArray arrayObj2 = null;

				JSONObject jsonObject = null;
				DocumentIndex documentIndex = null;
				arrayObj = (JSONArray) object;
				Integer id;
				HashMap fieldHM = new HashMap();
				while ((result = br.readLine()) != null) {
					// output = result.replace("[", "").replace("]", "");
					// arrayObj = new JSONArray(result);
					jsonObject = new JSONObject(result);
					arrayObj2 = jsonObject.getJSONArray("Fields");
					for (int k = 0; k < arrayObj2.length(); k++) {
						JSONObject fieldObj = arrayObj2.getJSONObject(k);
						fieldHM.put(((String) fieldObj.get("Name")).trim(), (Integer) fieldObj.get("ID"));
					}
					arrayObj = jsonObject.getJSONArray("Docs");

					for (int i = 0; i < arrayObj.length(); i++) {
						JSONObject obj = arrayObj.getJSONObject(i);
						documentIndex = new DocumentIndex();
						documentIndex.setDocHash((String) obj.get("Hash"));

						documentIndex.setDocId(((Integer) obj.get("Id")).toString());
						documentIndex.setDocIdInt(((Integer) obj.get("Id")));
						arrayObj1 = obj.getJSONArray("Fields");
						for (int j = 0; j < arrayObj1.length(); j++) {
							if (null != arrayObj1.getJSONObject(j)) {
								JSONObject obj1 = arrayObj1.getJSONObject(j);
								id = (Integer) obj1.get("ID");

								if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_NBR")).intValue()) {
									documentIndex.setStateFileNumberId(id);
									documentIndex.setStateFileNumberValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_YR")).intValue()) {
									documentIndex.setStateFileYearId(id);
									documentIndex.setStateFileYearValue((String) obj1.get("VAL"));
								}

								else if (id.intValue() == ((Integer) fieldHM.get("DOCKET NUMBER")).intValue()) {
									documentIndex.setDocketNumberId(id);
									documentIndex.setDocketNumberValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("FORM_TYPE")).intValue()) {
									documentIndex.setFormTypeId(id);
									documentIndex.setFormTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("WC TYPE")).intValue()) {
									documentIndex.setWcTypeId(id);
									documentIndex.setWcTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("DTE_OF_INJR")).intValue()) {
									documentIndex.setDateOfInjuryId(id);
									documentIndex.setDateOfInjuryValue((String) obj1.get("VAL"));
									DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
									DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
									if (StringUtils.isNotEmpty(documentIndex.getDateOfInjuryValue())) {

										Date d = format1.parse(documentIndex.getDateOfInjuryValue());
										documentIndex.setDateOfInjuryValueDT(d);
										documentIndex.setDateOfInjuryValue(format.format(d));
									} else {
										documentIndex.setDateOfInjuryValue("");
									}
								} else if (id.intValue() == ((Integer) fieldHM.get("USER_NAME")).intValue()) {
									documentIndex.setUserNameId(id);
									documentIndex.setUserNameValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("RCV_DTE")).intValue()) {
									documentIndex.setReceiveDateId(id);
									documentIndex.setReceivedDateValue((String) obj1.get("VAL"));

									DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
									DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
									if (StringUtils.isNotEmpty(documentIndex.getReceivedDateValue())) {

										Date d = format1.parse(documentIndex.getReceivedDateValue());
										documentIndex.setReceivedDateValueDT(d);
										documentIndex.setReceivedDateValue(format.format(d));
									} else {
										documentIndex.setReceivedDateValue("");
									}
								}

								else if (id.intValue() == ((Integer) fieldHM.get("RFA_ID")).intValue()) {
									documentIndex.setRfaId(id);
									documentIndex.setRfaValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("WC SUB_TYP")).intValue()) {
									documentIndex.setWcSubTypeId(id);
									documentIndex.setWcSubTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("SSN")).intValue()) {
									documentIndex.setSsnId(id);
									documentIndex.setSsnValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("DISASSOCIATE")).intValue()) {
									documentIndex.setDisassociateId(id);
									documentIndex.setDisassociateValue((String) obj1.get("VAL"));
								}

							}
						}
						/*
						 * for(ClaimEmployerDetail claimEmployerDetail: claimEmployerDetails){
						 * if(claimEmployerDetail.getStateFileNumber().equals(documentIndex.
						 * getStateFileNumberValue()) &&
						 * claimEmployerDetail.getStateFileYr().equals(documentIndex.
						 * getStateFileYearValue()) &&
						 * claimEmployerDetail.getRfaId().toString().equals(documentIndex.getRfaValue())
						 * && StringUtils.isNotEmpty(documentIndex.getDisassociateValue()) &&
						 * documentIndex.getDisassociateValue().equals("NO")){
						 */
						if (StringUtils.isEmpty(documentIndex.getDisassociateValue())
								|| (StringUtils.isNotEmpty(documentIndex.getDisassociateValue())
										&& documentIndex.getDisassociateValue().equals("NO"))) {
							if (wcTypeDescList.contains(documentIndex.getWcTypeValue())
									&& (documentIndex.getWcSubTypeValue().equals("")
											|| documentIndex.getWcSubTypeValue() == null
											|| wcSubTypeDescList.contains(documentIndex.getWcSubTypeValue()))) {
								documentIndexies.add(documentIndex);
								/* break; */
							}
						}
						/*
						 * } }
						 */

					}

				}
				if (documentIndexies.size() > 1) {
					Collections.sort(documentIndexies, DocumentIndex.ReceivedDateComparator);
				}

				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				// System.out.println("content****"+content);

			} catch (ClientProtocolException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			}

		}

		releaseSquare9License(token, clientGet);

		return documentIndexies;
	}

	@Override
	public List<DocumentIndex> getAllCourtDocuments(Claim claim) throws ApplicationException {
		// TODO Auto-generated method stub

		// Claim claim = getClaim(claimId, "Edit");
		List<ClaimEmployerDetail> claimEmployerDetails = claim.getClaimEmployerDetails();
		List<DocumentIndex> documentIndexies = new ArrayList<DocumentIndex>();
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;
		// Setup the auth
		HttpClient clientGet = this.setupSquare9Auth();
		// Get a license
		String token = this.getSquare9License();

		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/lists/4");
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		String smartCourtArchiveSearch = dao.getParamValue("smart.search.court.archive.search");
		String smartCourtArchiveSearchPrompt = dao.getParamValue("smart.search.court.archive.search.prompt");

		String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartCourtArchive
				+ "/searches?Token=" + token + "&format=json";

		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/lists/4");
		getter = new HttpGet(url);
		// getter = new
		// HttpGet("http://localhost:8081/square9api/api/dbs/16/archives/78/searches?Token="+
		// token +"&format=json");
		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
		// getter = new
		// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
		// token +"&format=json");
		content = null;

		String hashValue = "";
		try {
			response = clientGet.execute(getter);

			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			String result = "";

			while ((result = br.readLine()) != null) {
				JSONArray ja = new JSONArray(result);
				for (int i = 0; i < ja.length(); i++) {
					Integer idValue = (Integer) ja.getJSONObject(i).get("Id");
					if (idValue.equals(Integer.parseInt(smartCourtArchiveSearch))) {
						hashValue = ja.getJSONObject(i).getString("Hash");
						break;
					}
				}
				// hashValue = new JSONArray(result).getJSONObject(1).getString("Hash");

				/*
				 * for(int i=0;i<arrayObj.length();i++){ JSONObject obj =
				 * arrayObj.getJSONObject(i); hashValue = (String) obj.get("Hash");
				 * System.out.println("jsonObject****"+hashValue);
				 * 
				 * 
				 * }
				 */
			}
			// content = new JSONObject( EntityUtils.toString(response.getEntity()));
			// System.out.println("content****"+content);

		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		String page = "1";
		String rows = "500";
		for (ClaimEmployerDetail claimEmployerDetail : claimEmployerDetails) {
			String criteria = "%7B%22" + smartCourtArchiveSearchPrompt + "%22%3A%22" + claimEmployerDetail.getRfaId()
					+ "%22%7D";// %7B%224996%3A%22%3A%2220160100001%22%7D

			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/searches?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78?Token="+
			// token +"&format=json&type=fields");

			// url =envSmartUrl + "/square9api/api/dbs/"+ smartDatabase
			// +"/searches/"+smartCourtArchiveSearch+"/archive/"+ smartCourtArchive+
			// "/documents?page=1&RecordsPerPage=500&SecureId="+hashValue +"&Token="+ token
			// +"&format=json";
			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/searches/" + smartCourtArchiveSearch
					+ "/archive/" + smartCourtArchive + "/documents?page=" + page + "&RecordsPerPage=" + rows
					+ "&SearchCriteria=" + criteria + "&SecureId=" + hashValue + "&Token=" + token + "&format=json";

			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/searches/111/archive/104/documents?SecureId="+hashValue
			// +"&Token="+ token +"&format=json");
			getter = new HttpGet(url);
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			content = null;
			Integer docId = 0;

			try {
				response = clientGet.execute(getter);
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				// System.out.println("content****"+content);
				BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
				String result = "";

				Object object = null;
				JSONArray arrayObj = null;
				JSONArray arrayObj1 = null;
				JSONArray arrayObj2 = null;

				JSONObject jsonObject = null;
				DocumentIndex documentIndex = null;
				arrayObj = (JSONArray) object;
				Integer id;
				HashMap fieldHM = new HashMap();
				while ((result = br.readLine()) != null) {
					// output = result.replace("[", "").replace("]", "");
					// arrayObj = new JSONArray(result);
					jsonObject = new JSONObject(result);
					arrayObj2 = jsonObject.getJSONArray("Fields");
					for (int k = 0; k < arrayObj2.length(); k++) {
						JSONObject fieldObj = arrayObj2.getJSONObject(k);
						fieldHM.put(((String) fieldObj.get("Name")).trim(), (Integer) fieldObj.get("ID"));
					}
					arrayObj = jsonObject.getJSONArray("Docs");

					for (int i = 0; i < arrayObj.length(); i++) {
						JSONObject obj = arrayObj.getJSONObject(i);
						documentIndex = new DocumentIndex();
						documentIndex.setDocHash((String) obj.get("Hash"));

						documentIndex.setDocId(((Integer) obj.get("Id")).toString());
						documentIndex.setDocIdInt(((Integer) obj.get("Id")));
						arrayObj1 = obj.getJSONArray("Fields");
						for (int j = 0; j < arrayObj1.length(); j++) {
							if (null != arrayObj1.getJSONObject(j)) {
								JSONObject obj1 = arrayObj1.getJSONObject(j);
								id = (Integer) obj1.get("ID");

								if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_NBR")).intValue()) {
									documentIndex.setStateFileNumberId(id);
									documentIndex.setStateFileNumberValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("ST_FILE_YR")).intValue()) {
									documentIndex.setStateFileYearId(id);
									documentIndex.setStateFileYearValue((String) obj1.get("VAL"));
								}

								else if (id.intValue() == ((Integer) fieldHM.get("DOCKET NUMBER")).intValue()) {
									documentIndex.setDocketNumberId(id);
									documentIndex.setDocketNumberValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("FORM_TYPE")).intValue()) {
									documentIndex.setFormTypeId(id);
									documentIndex.setFormTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("WC TYPE")).intValue()) {
									documentIndex.setWcTypeId(id);
									documentIndex.setWcTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("DTE_OF_INJR")).intValue()) {
									documentIndex.setDateOfInjuryId(id);
									documentIndex.setDateOfInjuryValue((String) obj1.get("VAL"));
									DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
									DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
									if (StringUtils.isNotEmpty(documentIndex.getDateOfInjuryValue())) {

										Date d = format1.parse(documentIndex.getDateOfInjuryValue());
										documentIndex.setDateOfInjuryValueDT(d);
										documentIndex.setDateOfInjuryValue(format.format(d));
									} else {
										documentIndex.setDateOfInjuryValue("");
									}
								} else if (id.intValue() == ((Integer) fieldHM.get("USER_NAME")).intValue()) {
									documentIndex.setUserNameId(id);
									documentIndex.setUserNameValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("RCV_DTE")).intValue()) {
									documentIndex.setReceiveDateId(id);
									documentIndex.setReceivedDateValue((String) obj1.get("VAL"));

									DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
									DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
									if (StringUtils.isNotEmpty(documentIndex.getReceivedDateValue())) {

										Date d = format1.parse(documentIndex.getReceivedDateValue());
										documentIndex.setReceivedDateValueDT(d);
										documentIndex.setReceivedDateValue(format.format(d));
									} else {
										documentIndex.setReceivedDateValue("");
									}
								}

								else if (id.intValue() == ((Integer) fieldHM.get("RFA_ID")).intValue()) {
									documentIndex.setRfaId(id);
									documentIndex.setRfaValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("WC SUB_TYP")).intValue()) {
									documentIndex.setWcSubTypeId(id);
									documentIndex.setWcSubTypeValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("SSN")).intValue()) {
									documentIndex.setSsnId(id);
									documentIndex.setSsnValue((String) obj1.get("VAL"));
								} else if (id.intValue() == ((Integer) fieldHM.get("DISASSOCIATE")).intValue()) {
									documentIndex.setDisassociateId(id);
									documentIndex.setDisassociateValue((String) obj1.get("VAL"));
								}

							}
						}

						/*
						 * for(ClaimEmployerDetail claimEmployerDetail: claimEmployerDetails){
						 * if(claimEmployerDetail.getStateFileNumber().equals(documentIndex.
						 * getStateFileNumberValue()) &&
						 * claimEmployerDetail.getStateFileYr().equals(documentIndex.
						 * getStateFileYearValue()) &&
						 * claimEmployerDetail.getRfaId().toString().equals(documentIndex.getRfaValue())
						 * && StringUtils.isNotEmpty(documentIndex.getDisassociateValue()) &&
						 * documentIndex.getDisassociateValue().equals("NO")){
						 */
						if (StringUtils.isEmpty(documentIndex.getDisassociateValue())
								|| (StringUtils.isNotEmpty(documentIndex.getDisassociateValue())
										&& documentIndex.getDisassociateValue().equals("NO"))) {
							documentIndexies.add(documentIndex);
						}
						/*
						 * break; } }
						 */

					}

				}
				if (documentIndexies.size() > 1) {
					Collections.sort(documentIndexies, DocumentIndex.ReceivedDateComparator);
				}
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				// System.out.println("content****"+content);

			} catch (ClientProtocolException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
				throw new ApplicationException("Smart Search Server down.", e);
			}

		}

		releaseSquare9License(token, clientGet);

		return documentIndexies;
	}

	@Override
	public DocumentIndex deletePagesAttachment(DocumentIndex documentIndex) throws ApplicationException {
		HttpClient clientGet = null;
		String token = null;
		StringEntity entity;
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartMostArchive = dao.getParamValue("smart.search.most.archive");

		String smartMostArchiveSearch = dao.getParamValue("smart.search.most.archive.search");

		try {
			clientGet = setupSquare9Auth();

			// Get a license

			token = this.getSquare9License();
			List<String> sdelPages = new ArrayList<String>();
			if (null != documentIndex.getDeletePages()) {
				String[] delPagescommas = documentIndex.getDeletePages().split(",");

				for (int i = 0; i < delPagescommas.length; i++) {

					// String[] delPageshypen = delPagescommas[i].split("-");

					// for(int j=0;j<delPageshypen.length;j++){
					String cdelPageshypen = delPagescommas[i];
					sdelPages.add("RequestedPages=" + cdelPageshypen);
					// }
				}

			}

			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMostArchive
					+ "/documents/" + documentIndex.getDocId() + "/DELETEPAGES?token=" + token + "&SecureId="
					+ documentIndex.getDocHash();
			// String url =
			// "https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103/documents/"+documentIndex.getDocId()+"/DELETEPAGES?token="
			// + token+"&SecureId="+documentIndex.getDocHash();
			String pagesurl = "";
			for (int i = 0; i < sdelPages.size(); i++) {
				pagesurl += sdelPages.get(i);
				if (i < sdelPages.size() - 1) {
					pagesurl += "&";
				}

			}
			url = url + "&" + pagesurl;
			HttpGet indexPost = new HttpGet(url);
			indexPost.addHeader("content-type", "application/json");

			HttpResponse indexResponse = clientGet.execute(indexPost);
			BufferedReader br = new BufferedReader(new InputStreamReader((indexResponse.getEntity().getContent())));
			String result = "";

			while ((result = br.readLine()) != null) {

			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		releaseSquare9License(token, clientGet);

		return documentIndex;

	}

	@Override
	public InputStream downloadMostDocument(String docId, String hash) throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		InputStream s9File = null;
		HttpGet getter = null;
		JSONObject content = null;
		HttpClient clientGet = null;
		String token = null;
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartMostArchive = dao.getParamValue("smart.search.most.archive");

		String smartMostArchiveSearch = dao.getParamValue("smart.search.most.archive.search");
		try {
			clientGet = setupSquare9Auth();
			// Get a license
			token = this.getSquare9License();
			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMostArchive
					+ "/documents/" + docId + "/File?SecureId=" + hash + "&Token=" + token;
			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103/documents/"+docId+"/File?SecureId="+hash+"&Token="+
			// token +"");
			getter = new HttpGet(url);
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs/16/archives/78/documents/"+docId+"/Copy?DestinationArchive=101&SecureID="+hashValue+"&Token="+
			// token +"");

			/*
			 * BufferedWriter bufWriter = new BufferedWriter(new FileWriter(
			 * "C:/work/pdf/destination.pdf"));
			 */

			try {
				response = clientGet.execute(getter);
				// System.out.println("jsonObject****"+response.getEntity());
				s9File = response.getEntity().getContent();
				// bufReader = new BufferedReader(new
				// InputStreamReader((response.getEntity().getContent())));
				/*
				 * InputStream s9File =response.getEntity().getContent(); Path path =
				 * FileSystems.getDefault().getPath("c:\\work\\pdf\\destination.pdf");
				 * Files.copy(s9File, path, StandardCopyOption.REPLACE_EXISTING);
				 * 
				 * s9File.close();
				 */
				/*
				 * byte[] buffer = new byte[1024]; int bytesRead; //read from is to buffer
				 * while((bytesRead = s9File.read(buffer)) !=-1){ os.write(buffer, 0,
				 * bytesRead); } s9File.close(); //flush OutputStream to write any buffered data
				 * to file os.flush(); os.close();
				 */
				/*
				 * while ((result = bufReader.readLine()) != null) {
				 * 
				 * bufWriter.write(result); bufWriter.newLine(); bufWriter.flush(); }
				 */

			} catch (FileNotFoundException e) {
				// e.printStackTrace();
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		releaseSquare9License(token, clientGet);
		return s9File;
	}

	@Override
	public InputStream downloadClaimsDocument(int statefile, int statefileyear, String fileType)
			throws ApplicationException {
		HttpResponse response = null;
		InputStream s9File = null;
		JSONObject content = null;
		HttpClient clientGet = null;
		String token = null;
		String url;
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartClaimsArchive = dao.getParamValue("smart.search.claim.archive");
		String smartClaimsArchiveSearch = dao.getParamValue("smart.search.claim.archive.search");

		try {
			clientGet = setupSquare9Auth();
			token = this.getSquare9License();
			String hashval = getHash(envSmartUrl, smartDatabase, smartClaimsArchiveSearch, token);
			Map<String, String> map = getDocId(envSmartUrl, smartDatabase, token, hashval, statefile, statefileyear, fileType);
			try {
				url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartClaimsArchive
						+ "/documents/" + map.get("docId") + "/File?SecureId=" +  map.get("hash") + "&token=" + token;
				HttpGet get = new HttpGet(url);
				HttpResponse execute = clientGet.execute(get);
				s9File = execute.getEntity().getContent();
			} catch (FileNotFoundException e) {
			}
		} catch (Exception e) {
			throw new ApplicationException("Smart Search Server down.", e);
		}
		releaseSquare9License(token, clientGet);
		return s9File;
	}

	@Override
	public String moveDocument(DocumentIndex documentIndex, String module, String claimId) throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartMostArchive = dao.getParamValue("smart.search.most.archive");

		String smartMainArchive = dao.getParamValue("smart.search.main.archive");

		/*
		 * List<DocumentIndex> documentIndexs = getAllDocuments(claimId);
		 * for(DocumentIndex docIndex: documentIndexs){
		 * if(docIndex.getDocId().equals(documentIndex.getDocId())){ documentIndex =
		 * docIndex; break; } }
		 */
		Attachment attachment = new Attachment();
		attachment.setClaimId(Long.parseLong(claimId));
		attachment.setDocketNo(documentIndex.getDocketNumberValue());
		attachment.setStateFileNumber(documentIndex.getStateFileNumberValue());
		attachment.setStateFileYear(documentIndex.getStateFileYearValue());
		attachment.setRfaId(documentIndex.getRfaValue());
		attachment.setWcTypeDesc(documentIndex.getWcTypeValue());
		attachment.setWcSubTypeDesc(documentIndex.getWcSubTypeValue());
		attachment.setFormTypeDesc(documentIndex.getFormTypeValue());
		attachment.setWcDescription("");
		attachment.setDocId(documentIndex.getDocId());
		attachment.setDocHash(documentIndex.getDocHash());
		attachment.setUpdatedModule(module);
		attachment.setPurpose("DCN");
		attachment.setSsn(documentIndex.getSsnValue());

		try {

			HttpClient clientGet = setupSquare9Auth();
			String token = this.getSquare9License();
			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMainArchive
					+ "/documents/" + documentIndex.getDocId() + "/Move?DestinationArchive=" + smartMostArchive
					+ "&SecureID=" + documentIndex.getDocHash() + "&Token=" + token;

			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/documents/"+documentIndex.getDocId()+"/Move?DestinationArchive=103&SecureID="+documentIndex.getDocHash()+"&Token="+
			// token);
			getter = new HttpGet(url);

			String result = "";

			try {
				response = clientGet.execute(getter);
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));

				JSONObject jsonObject = null;
				while ((result = br.readLine()) != null) {
					// output = result.replace("[", "").replace("]", "");
					// arrayObj = new JSONArray(result);
					// jsonObject = new JSONObject(result);
					// System.out.println("jsonObject ****"+jsonObject);
				}

			} catch (FileNotFoundException e) {
				throw new ApplicationException("Smart Search Server down.", e);
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		// TODO
		// this.getAllMostDocuments(claim);

		return "success";
	}

	// @Override
	private String copyDocument(DocumentIndex documentIndex, String module, String claimId)
			throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartMostArchive = dao.getParamValue("smart.search.most.archive");

		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		/*
		 * List<DocumentIndex> documentIndexs = getAllDocuments(claimId);
		 * for(DocumentIndex docIndex: documentIndexs){
		 * if(docIndex.getDocId().equals(documentIndex.getDocId())){ documentIndex =
		 * docIndex; break; } }
		 */
		Attachment attachment = new Attachment();
		attachment.setClaimId(Long.parseLong(claimId));
		attachment.setDocketNo(documentIndex.getDocketNumberValue());
		attachment.setStateFileNumber(documentIndex.getStateFileNumberValue());
		attachment.setStateFileYear(documentIndex.getStateFileYearValue());
		attachment.setRfaId(documentIndex.getRfaValue());
		attachment.setWcTypeDesc(documentIndex.getWcTypeValue());
		attachment.setWcSubTypeDesc(documentIndex.getWcSubTypeValue());
		attachment.setFormTypeDesc(documentIndex.getFormTypeValue());
		attachment.setWcDescription("");
		attachment.setDocId(documentIndex.getDocId());
		attachment.setDocHash(documentIndex.getDocHash());
		attachment.setUpdatedModule(module);
		attachment.setPurpose("DCN");
		attachment.setSsn(documentIndex.getSsnValue());

		try {

			HttpClient clientGet = setupSquare9Auth();
			String token = this.getSquare9License();
			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMostArchive
					+ "/documents/" + documentIndex.getDocId() + "/Copy?DestinationArchive=" + smartCourtArchive
					+ "&SecureID=" + documentIndex.getDocHash() + "&Token=" + token;

			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/documents/"+documentIndex.getDocId()+"/Move?DestinationArchive=103&SecureID="+documentIndex.getDocHash()+"&Token="+
			// token);
			getter = new HttpGet(url);

			String result = "";

			try {
				response = clientGet.execute(getter);
				// content = new JSONObject( EntityUtils.toString(response.getEntity()));
				BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));

				JSONObject jsonObject = null;
				while ((result = br.readLine()) != null) {
					// output = result.replace("[", "").replace("]", "");
					// arrayObj = new JSONArray(result);
					// jsonObject = new JSONObject(result);
					// System.out.println("jsonObject ****"+jsonObject);
				}

			} catch (FileNotFoundException e) {
				// e.printStackTrace();
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		// EmailUtil.sendMeetingInvite();

		// this.getAllMostDocuments(claimId);
		// this.createAttachment(attachment, Long.parseLong(claimId));

		return "success";
	}

	@Override
	public InputStream downloadDocument(String docId, String hash) throws ApplicationException {
		// TODO Auto-generated method stub
		InputStream s9File = null;
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");

		String smartMainArchive = dao.getParamValue("smart.search.main.archive");

		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMainArchive
					+ "/documents/" + docId + "/File?SecureId=" + hash + "&Token=" + token;

			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/78/documents/"+docId+"/File?SecureId="+hash+"&Token="+
			// token +"");
			getter = new HttpGet(url);
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs/16/archives/78/documents/"+docId+"/Copy?DestinationArchive=101&SecureID="+hashValue+"&Token="+
			// token +"");

			/*
			 * BufferedWriter bufWriter = new BufferedWriter(new FileWriter(
			 * "C:/work/pdf/destination.pdf"));
			 */

			// OutputStream os = new FileOutputStream("C:/work/pdf/destination.pdf");

			try {
				response = clientGet.execute(getter);
				// System.out.println("jsonObject****"+response.getEntity());
				s9File = response.getEntity().getContent();
				// bufReader = new BufferedReader(new
				// InputStreamReader((response.getEntity().getContent())));
				/*
				 * InputStream s9File =response.getEntity().getContent(); Path path =
				 * FileSystems.getDefault().getPath("c:\\work\\pdf\\destination.pdf");
				 * Files.copy(s9File, path, StandardCopyOption.REPLACE_EXISTING);
				 * 
				 * s9File.close();
				 */
				/*
				 * byte[] buffer = new byte[1024]; int bytesRead; //read from is to buffer
				 * while((bytesRead = s9File.read(buffer)) !=-1){ os.write(buffer, 0,
				 * bytesRead); } s9File.close(); //flush OutputStream to write any buffered data
				 * to file os.flush(); os.close();
				 */

				/*
				 * while ((result = bufReader.readLine()) != null) {
				 * 
				 * bufWriter.write(result); bufWriter.newLine(); bufWriter.flush(); }
				 */

			} catch (FileNotFoundException e) {
				// e.printStackTrace();
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		return s9File;
	}

	@Override
	public DocumentIndex saveAttachmentIndex(DocumentIndex documentIndex) throws ApplicationException {
		// TODO Auto-generated method stub
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartMostArchive = dao.getParamValue("smart.search.most.archive");

		HttpClient clientGet = null;
		String token = null;
		StringEntity entity;
		try {
			clientGet = setupSquare9Auth();

			// Get a license

			token = this.getSquare9License();

			if (documentIndex.getDisassociateValue().equals("YES")) {
				entity = new StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":195,\"VAL\":\"YES\"}]}}");
				Claim claim = new Claim();
				Long claimId = dao.getClaimFromDocketNo(documentIndex.getDocketNumberValue());
				claim.setClaimId(claimId);

				dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(
						createClaimSummary(claim, documentIndex.getWcTypeValue(), documentIndex.getWcSubTypeValue(),
								"Attachment Disassociated", documentIndex.getUserNameValue())));

			} else {
				entity = new StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":195,\"VAL\":\"NO\"}]}}");

			}

			// Send it
			// HttpPost indexPost = new
			// HttpPost("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/101?token="
			// + token);

			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/api/dbs/16/archives/103/documents/"+documentIndex.getDocId()+"/save?token="
			// + token+"&SecureId="+documentIndex.getDocHash()+"&format=json");
			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartMostArchive
					+ "/documents/" + documentIndex.getDocId() + "/save?token=" + token + "&SecureId="
					+ documentIndex.getDocHash() + "&format=json";
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103/documents/"+documentIndex.getDocId()+"/save?token="
			// + token+"&SecureId="+documentIndex.getDocHash()+"&format=json");
			HttpPost indexPost = new HttpPost(url);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(entity);
			HttpResponse indexResponse = clientGet.execute(indexPost);
			BufferedReader br = new BufferedReader(new InputStreamReader((indexResponse.getEntity().getContent())));
			String result = "";

			// Object object=null;
			// JSONArray arrayObj=(JSONArray) object;

			while ((result = br.readLine()) != null) {

			}
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		releaseSquare9License(token, clientGet);

		return documentIndex;

	}

	@Override
	public InputStream downloadCourtDocument(String docId, String hash) throws ApplicationException {
		// TODO Auto-generated method stub
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;
		HttpClient clientGet = null;
		String token = null;
		InputStream s9File = null;
		try {

			clientGet = setupSquare9Auth();

			// Get a license

			token = this.getSquare9License();

			String envSmartUrl = dao.getParamValue("smart.search.url");
			String smartDatabase = dao.getParamValue("smart.search.database");
			String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

			String smartMostArchiveSearch = dao.getParamValue("smart.search.most.archive.search");

			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartCourtArchive
					+ "/documents/" + docId + "/File?SecureId=" + hash + "&Token=" + token;

			// getter = new
			// HttpGet("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/104/documents/"+docId+"/File?SecureId="+hash+"&Token="+
			// token +"");
			getter = new HttpGet(url);
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs?format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives?Token="+
			// token +"&format=json");
			// getter = new
			// HttpGet("http://sstest.tdlwd.tn.gov/square9api/api//dbs/16/archives/78/documents/"+docId+"/Copy?DestinationArchive=101&SecureID="+hashValue+"&Token="+
			// token +"");

			/*
			 * BufferedWriter bufWriter = new BufferedWriter(new FileWriter(
			 * "C:/work/pdf/destination.pdf"));
			 */

			// OutputStream os = new FileOutputStream("C:/work/pdf/destination.pdf");

			try {
				response = clientGet.execute(getter);
				// System.out.println("jsonObject****"+response.getEntity());
				s9File = response.getEntity().getContent();
				// bufReader = new BufferedReader(new
				// InputStreamReader((response.getEntity().getContent())));
				/*
				 * InputStream s9File =response.getEntity().getContent(); Path path =
				 * FileSystems.getDefault().getPath("c:\\work\\pdf\\destination.pdf");
				 * Files.copy(s9File, path, StandardCopyOption.REPLACE_EXISTING);
				 * 
				 * s9File.close();
				 */
				/*
				 * byte[] buffer = new byte[1024]; int bytesRead; //read from is to buffer
				 * while((bytesRead = s9File.read(buffer)) !=-1){ os.write(buffer, 0,
				 * bytesRead); } s9File.close(); //flush OutputStream to write any buffered data
				 * to file os.flush(); os.close();
				 */
				/*
				 * while ((result = bufReader.readLine()) != null) {
				 * 
				 * bufWriter.write(result); bufWriter.newLine(); bufWriter.flush(); }
				 */

			} catch (FileNotFoundException e) {
				// e.printStackTrace();
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		releaseSquare9License(token, clientGet);
		return s9File;
	}

	@Override
	public DocumentIndex deletePagesCourtAttachment(DocumentIndex documentIndex) throws ApplicationException {
		HttpClient clientGet = null;
		String token = null;
		StringEntity entity;
		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartCourtArchive = dao.getParamValue("smart.search.court.archive");

		try {
			clientGet = setupSquare9Auth();

			// Get a license

			token = this.getSquare9License();
			List<String> sdelPages = new ArrayList<String>();
			if (null != documentIndex.getDeletePages()) {
				String[] delPagescommas = documentIndex.getDeletePages().split(",");

				for (int i = 0; i < delPagescommas.length; i++) {

					// String[] delPageshypen = delPagescommas[i].split("-");

					// for(int j=0;j<delPageshypen.length;j++){
					String cdelPageshypen = delPagescommas[i];
					sdelPages.add("RequestedPages=" + cdelPageshypen);
					// }
				}

			}

			String url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartCourtArchive
					+ "/documents/" + documentIndex.getDocId() + "/DELETEPAGES?token=" + token + "&SecureId="
					+ documentIndex.getDocHash();
			// String url =
			// "https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/104/documents/"+documentIndex.getDocId()+"/DELETEPAGES?token="
			// + token+"&SecureId="+documentIndex.getDocHash();
			String pagesurl = "";
			for (int i = 0; i < sdelPages.size(); i++) {
				pagesurl += sdelPages.get(i);
				if (i < sdelPages.size() - 1) {
					pagesurl += "&";
				}

			}
			url = url + "&" + pagesurl;
			HttpGet indexPost = new HttpGet(url);
			indexPost.addHeader("content-type", "application/json");

			HttpResponse indexResponse = clientGet.execute(indexPost);
			BufferedReader br = new BufferedReader(new InputStreamReader((indexResponse.getEntity().getContent())));
			String result = "";

			while ((result = br.readLine()) != null) {

			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server down.", e);
		}

		releaseSquare9License(token, clientGet);

		return documentIndex;

	}

	@Override
	public List<Claim> getMostADWorkList(AdvanceSearch advanceSearch) throws ApplicationException {

		return dao.getMostADWorkList(advanceSearch);
	}

	@Override
	public List<ClaimForCSV> getMostADWorkListForCSV(AdvanceSearch advanceSearch) throws ApplicationException {

		List<ClaimForCSV> claimCSVList = ClaimsMapper.claimForCSVListMapper(dao.getMostADWorkList(advanceSearch));
		return claimCSVList;
	}

	private char getListDelimeterChar() {
		DecimalFormat decFormat = new DecimalFormat();
		DecimalFormatSymbols decSymbols = decFormat.getDecimalFormatSymbols();
		if (decSymbols.getDecimalSeparator() == ('.')) {
			return ',';
		} else {
			return ';';
		}
	}

	@Override
	public File createCsvFileFromClaimList(List<Claim> claims) throws ApplicationException {
		Collections.sort(claims);
		List<ClaimForCSV> claimCSVList = ClaimsMapper.claimForCSVListMapper(claims);
		File file = new File("claim_list.csv");
		CsvMapper mapper = new CsvMapper();
		CsvSchema schema = CsvSchema.builder().addColumn("docketNo", ColumnType.STRING)
				.addColumn("employeeFirstName", ColumnType.STRING).addColumn("employeeLastName", ColumnType.STRING)
				.addColumn("docketStatusDesc", ColumnType.STRING).addColumn("mostStatusDesc", ColumnType.STRING)
				.addColumn("mediatorName", ColumnType.STRING).addColumn("pbdRecDate", ColumnType.STRING)
				.addColumn("dcnRecDate", ColumnType.STRING).addColumn("trialCtAssignedJudgeName", ColumnType.STRING)
				.build();
		mapper.enable(JsonGenerator.Feature.IGNORE_UNKNOWN);
		ObjectWriter writer = mapper
				.writer(schema.withLineSeparator("\r").withHeader().withColumnSeparator(getListDelimeterChar()));
		try {
			writer.writeValue(file, claimCSVList);
		} catch (IOException e) {
			log.error("Error while creating claim list file", e);
			throw new ApplicationException("Error while creating claim list file", e);
		}
		return file;
	}

	@Override
	public File createCsvFileWithClaimList(List<ClaimForCSV> claims) throws ApplicationException {
		Collections.sort(claims);
		File file = new File("claim_list.csv");
		CsvMapper mapper = new CsvMapper();
		CsvSchema schema = CsvSchema.builder().addColumn("docketNo", ColumnType.STRING)
				.addColumn("employeeFirstName", ColumnType.STRING).addColumn("employeeLastName", ColumnType.STRING)
				.addColumn("docketStatusDesc", ColumnType.STRING).addColumn("mostStatusDesc", ColumnType.STRING)
				.addColumn("mediatorName", ColumnType.STRING).addColumn("pbdRecDate", ColumnType.STRING)
				.addColumn("dcnRecDate", ColumnType.STRING).addColumn("trialCtAssignedJudgeName", ColumnType.STRING)
				.build();
		mapper.enable(JsonGenerator.Feature.IGNORE_UNKNOWN);
		ObjectWriter writer = mapper
				.writer(schema.withLineSeparator("\r").withHeader().withColumnSeparator(getListDelimeterChar()));
		try {
			writer.writeValue(file, claims);
		} catch (IOException e) {
			log.error("Error while creating claim list file", e);
			throw new ApplicationException("Error while creating claim list file", e);
		}
		return file;
	}

	@Override
	public File createCsvFileWithClaimSummaryList(List<ClaimSummaryForCSV> claimSummaryForCSVList)
			throws ApplicationException {
		File file = new File("claim_summary_list.csv");
		CsvMapper mapper = new CsvMapper();
		CsvSchema schema = CsvSchema.builder().addColumn("eventDate", ColumnType.STRING)
				.addColumn("eventDescription", ColumnType.STRING).addColumn("eventDetail", ColumnType.STRING).build();
		mapper.enable(JsonGenerator.Feature.IGNORE_UNKNOWN);
		ObjectWriter writer = mapper
				.writer(schema.withLineSeparator("\r").withHeader().withColumnSeparator(getListDelimeterChar()));
		try {
			writer.writeValue(file, claimSummaryForCSVList);
		} catch (IOException e) {
			log.error("Error in createCsvFileWithClaimSummaryList while creating claim summary list file", e);
			throw new ApplicationException(
					"Error in createCsvFileWithClaimSummaryList while creating claim summarylist file", e);
		}
		return file;
	}

	@Override
	public byte[] generateClaimSummaryReport(List<ClaimSummaryForCSV> claimSummaryForCSVList, String claimId)
			throws ApplicationException {

		List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
		JasperPrint jasperPrint = null;
		byte[] bytesreport = null;
		try {

			InputStream f = getClass().getClassLoader().getResourceAsStream("resources/claimSummaryReport.jrxml");
			JasperDesign fjasperDesign = JRXmlLoader.load(f);

			String tnSealImg = getClass().getClassLoader().getResource("resources/images/TN_seal_tn-small.gif")
					.toString();

			jasperPrint = fillJasperClaimSummaryReport(claimSummaryForCSVList, claimId, fjasperDesign, tnSealImg);

			byte[] dcnByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
			// claimForCSV.setClaimForCSVbyteArray(dcnByteArray);

			jasperPrints.add(jasperPrint);

			// Create new FileOutputStream or you can use Http Servlet
			// Response.getOutputStream() to get Servlet output stream
			// Or if you want bytes create ByteArrayOutputStream
			ByteArrayOutputStream byteArrayOutStream = new ByteArrayOutputStream();

			bytesreport = exportCombineJasperPrintReport(jasperPrints, byteArrayOutStream);

		} catch (JRException e) {

			// e.printStackTrace();
			throw new ApplicationException("error while generating claim report");
		}

		return bytesreport;
	}

	private JasperPrint fillJasperClaimSummaryReport(List<ClaimSummaryForCSV> claimSummaryCSVList, String claimId,
			JasperDesign fjasperDesign, String tnSealImg) throws JRException, ApplicationException {
		JasperReport jasperReport = JasperCompileManager.compileReport(fjasperDesign);

		Claim claim = new Claim();
		try {
			claim = getClaim(claimId, "Edit");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("error while generating claim report");
		}
		ClaimSummaryForReport claimSummaryForReport = new ClaimSummaryForReport();
		claimSummaryForReport.setClaimId(claim.getClaimId());
		claimSummaryForReport.setDocketNo(claim.getDocketNo());
		claimSummaryForReport.setClaimSummaryCSVList(claimSummaryCSVList);

		List<ClaimSummaryForReport> dataList = new ArrayList<ClaimSummaryForReport>();
		dataList.add(claimSummaryForReport);

		Map<String, Object> dataParamsMap = new HashMap<String, Object>();
		dataParamsMap.put("tnSealImg", tnSealImg);
		dataParamsMap.put("claimSummaryCSVList", claimSummaryCSVList);

		JRBeanCollectionDataSource beanColDataSource = new JRBeanCollectionDataSource(dataList);
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, dataParamsMap, beanColDataSource);
		return jasperPrint;

	}

	@Override
	public byte[] generateClaimSummaryReportByDocketNo(List<ClaimSummaryForCSV> claimSummaryForCSVList, String docketNo)
			throws ApplicationException {

		List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
		JasperPrint jasperPrint = null;
		byte[] bytesreport = null;
		try {

			InputStream f = getClass().getClassLoader().getResourceAsStream("resources/claimSummaryReport.jrxml");
			JasperDesign fjasperDesign = JRXmlLoader.load(f);

			String tnSealImg = getClass().getClassLoader().getResource("resources/images/TN_seal_tn-small.gif")
					.toString();

			jasperPrint = fillJasperClaimSummaryReportByDocketNo(claimSummaryForCSVList, docketNo, fjasperDesign,
					tnSealImg);

			byte[] dcnByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
			// claimForCSV.setClaimForCSVbyteArray(dcnByteArray);

			jasperPrints.add(jasperPrint);

			// Create new FileOutputStream or you can use Http Servlet
			// Response.getOutputStream() to get Servlet output stream
			// Or if you want bytes create ByteArrayOutputStream
			ByteArrayOutputStream byteArrayOutStream = new ByteArrayOutputStream();

			bytesreport = exportCombineJasperPrintReport(jasperPrints, byteArrayOutStream);

		} catch (JRException e) {

			// e.printStackTrace();
			throw new ApplicationException("error while generating claim report");
		}

		return bytesreport;
	}

	private JasperPrint fillJasperClaimSummaryReportByDocketNo(List<ClaimSummaryForCSV> claimSummaryCSVList,
			String docketNo, JasperDesign fjasperDesign, String tnSealImg) throws JRException {
		JasperReport jasperReport = JasperCompileManager.compileReport(fjasperDesign);

		ClaimSummaryForReport claimSummaryForReport = new ClaimSummaryForReport();
		claimSummaryForReport.setDocketNo(docketNo);
		claimSummaryForReport.setClaimSummaryCSVList(claimSummaryCSVList);

		List<ClaimSummaryForReport> dataList = new ArrayList<ClaimSummaryForReport>();
		dataList.add(claimSummaryForReport);

		Map<String, Object> dataParamsMap = new HashMap<String, Object>();
		dataParamsMap.put("tnSealImg", tnSealImg);
		dataParamsMap.put("claimSummaryCSVList", claimSummaryCSVList);

		JRBeanCollectionDataSource beanColDataSource = new JRBeanCollectionDataSource(dataList);
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, dataParamsMap, beanColDataSource);
		return jasperPrint;

	}

	@Override
	public List<ABMotion> getMotions(Long claimId, Long scheduleId) throws ApplicationException {
		return decisionService.getMotions(claimId, scheduleId);

	}

	@Override
	public List<ABMotionBrief> getMotionBriefs(Long claimId, Long scheduleId, Long motionId)
			throws ApplicationException {
		return decisionService.getMotionBriefs(claimId, scheduleId, motionId);

	}

	@Override
	public List<OralArgument> getOralArguments(Long claimId, Long motionId) throws ApplicationException {
		return decisionService.getOralArguments(claimId, motionId);
	}

	@Override
	public List<OralArgumentHistory> getOralArgumentHistoryList(Long oralArgmentId) throws ApplicationException {

		return decisionService.getOralArgumentHistoryList(oralArgmentId);
	}

	@Override
	public List<DocketInfo> getAllDockets(String oralArgumentdate) throws ApplicationException {

		return decisionService.getAllDockets(oralArgumentdate);
	}

	public List<OralArgument> getAllOralArguments(String oralArgumentdate) throws ApplicationException {
		return decisionService.getAllOralArguments(oralArgumentdate);
	}

	@Override
	public boolean validateExternalEmployee(ExternalUser extUser)
			throws ApplicationException, SerialException, SQLException {
		return dao.validateExternalEmployee(ExternalUserMapper.userExternalEntityMapper(extUser));
	}

	@Override
	public boolean validateExternalEmployer(ExternalUser extUser)
			throws ApplicationException, SerialException, SQLException {
		return dao.validateExternalEmployer(ExternalUserMapper.userExternalEntityMapper(extUser));
	}

	@Override
	public boolean validateExternalAttorney(ExternalUser extUser)
			throws ApplicationException, SerialException, SQLException {
		return dao.validateExternalAttorney(ExternalUserMapper.userExternalEntityMapper(extUser));
	}

	@Override
	public List<String> getStateHolidaysList() throws ApplicationException {
		List<Holidays> stateHolidayList = new ArrayList<Holidays>();
		TNStateHolidays tnStateHoliday = new TNStateHolidays();

		List<Date> stateHolidaysList = new ArrayList<Date>();
		List<String> stateHolidaysListString = new ArrayList<String>();
		/*
		 * System.out.println("Hello"); System.out.println(new Date());
		 * System.out.println(new Date().getYear()+1900);
		 */
		Date currDate = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(currDate);
		int day = cal.get(Calendar.DATE);
		String month = cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault());
		int year = cal.get(Calendar.YEAR);

		stateHolidayList = tnStateHoliday.getHolidayList(year);
		// stateHolidayList.get(0).getHolidayDte();

		// System.out.println(Arrays.toString(stateHolidayList.toArray()));
		Date date1 = null;
		String date2 = null;
		for (int i = 0; i < stateHolidayList.size(); i++) {
			// System.out.println(stateHolidayList.get(i).getHolidayDte() + " " +
			// stateHolidayList.get(i).getHolidayName());

			try {
				date1 = new SimpleDateFormat("MM/dd/yyyy").parse(stateHolidayList.get(i).getHolidayDte());
				date2 = new SimpleDateFormat("MM-dd-yyyy").format(date1);
				stateHolidaysList.add(date1);
				stateHolidaysListString.add(date2);
				// System.out.println(date1);
			} catch (java.text.ParseException e1) {
				// TODO Auto-generated catch block
				//// e1.printStackTrace();
				throw new ApplicationException("invalid state holiday date");
			}
		}

		return stateHolidaysListString;

	}

	public List<String> getStateHolidaysListForYear(int year) throws ApplicationException {
		List<Holidays> stateHolidayList = new ArrayList<Holidays>();
		TNStateHolidays tnStateHoliday = new TNStateHolidays();

		List<Date> stateHolidaysList = new ArrayList<Date>();
		List<String> stateHolidaysListString = new ArrayList<String>();
		/*
		 * System.out.println("Hello"); System.out.println(new Date());
		 * System.out.println(new Date().getYear()+1900);
		 */
		/*
		 * Date currDate = new Date(); Calendar cal = Calendar.getInstance();
		 * cal.setTime(currDate); int day = cal.get(Calendar.DATE); String month =
		 * cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault()); int
		 * year = cal.get(Calendar.YEAR);
		 */

		stateHolidayList = tnStateHoliday.getHolidayList(year);
		// stateHolidayList.get(0).getHolidayDte();

		// System.out.println(Arrays.toString(stateHolidayList.toArray()));
		Date date1 = null;
		String date2 = null;
		for (int i = 0; i < stateHolidayList.size(); i++) {
			// System.out.println(stateHolidayList.get(i).getHolidayDte() + " " +
			// stateHolidayList.get(i).getHolidayName());

			try {
				date1 = new SimpleDateFormat("MM/dd/yyyy").parse(stateHolidayList.get(i).getHolidayDte());
				date2 = new SimpleDateFormat("MM-dd-yyyy").format(date1);
				stateHolidaysList.add(date1);
				stateHolidaysListString.add(date2);
				// System.out.println(date1);
			} catch (java.text.ParseException e1) {
				// TODO Auto-generated catch block
				//// e1.printStackTrace();
				throw new ApplicationException("invalid state holiday date");
			}
		}

		return stateHolidaysListString;

	}

	@Override
	public Claim getClaimFromDocketNo(String docketNo) throws ApplicationException {
		Long claimId = dao.getAllClaimsFromDocketNo(docketNo);
		Claim claim = getClaim(claimId.toString(), "Edit");
		return claim;
	}

	@Override
	public String uploadMostNewDocumentWithIndexFields(Attachment worklistFormAtt, String transModule)
			throws ApplicationException {
		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;
		String receivedDate = "";
		DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
		try {
			String envSmartUrl = dao.getParamValue("smart.search.url");
			String smartDatabase = dao.getParamValue("smart.search.database");
			// String smartMostArchive= dao.getParamValue("smart.search.mostNew.archive");

			// String smartSearchMainArchive=
			// dao.getParamValue("smart.search.main.archive"); //41
			String smartSearchPendingArchive = dao.getParamValue("smart.search.pending.archive"); // 40
			// String smartMostArchive= "40";
			uploadDocumentByMostNew(worklistFormAtt, envSmartUrl, smartDatabase, smartSearchPendingArchive);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "success";
	}

	private void uploadDocumentByMostNew(Attachment attachement, String envSmartUrl, String smartDatabase,
			String smartArchive) throws ApplicationException {

		JSONObject content;
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			byte b[] = new byte[1000];

			// String pdfFileName = "C:/work/pdf/destination.pdf"; //Static test file
			// InputStream inputStream = new FileInputStream(pdfFileName);

			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);
			try (FileOutputStream fos = new FileOutputStream(tempFile)) {
				fos.write(attachement.getAttachmentContent());
			} catch (Exception e) {
				throw new ApplicationException("Error while uploading the document ");
			}
			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
			// builder.addPart("File", new FileBody(new File(pdfFileName)));
			// b = attachement.getAttachmentContent();
			/*
			 * ContentBody cd = new InputStreamBody(new
			 * ByteArrayInputStream(attachement.getAttachmentContent()),
			 * attachement.getUploadedFile().getFileName());
			 * 
			 * builder.addPart("File", cd);
			 */
			// builder.setMode(HttpMultipartMode.BROWSER_COMPATIBLE);
			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, "most.pdf");
			// builder.addTextBody("text", message, ContentType.DEFAULT_BINARY);
			// builder.addPart("File", tempFile);
			// builder.addPart("File", new
			// InputStreamBody(attachement.getUploadedFile().getInputstream(),attachement.getUploadedFile().getFileName()));
			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			// We need the server's file name, so get that out of the data returned.
			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = attachement.getDateOfInjuryStr();
			String receivedDate = attachement.getReceivedDate();

			String uName = "";

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + attachement.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + attachement.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + attachement.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + attachement.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ attachement.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + attachement.getWcTypeDesc() + "\"}" + ",{\"name\":56,\"value\":\""
					+ attachement.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ attachement.getFormTypeDesc() + "\"}" + ",{\"name\":218,\"value\":\"" + attachement.getRequestId()
					+ "\"}"
					// + ",{\"name\":196,\"value\":\""+ attachement.getLoginUserName() + "\"}"
					+ ",{\"name\":63,\"value\":\"" + receivedDate + "\"}"
//						+ ",{\"name\":195,\"value\":\"NO\"}" 
					+ "],\"files\":[{\"name\":\"" + fileNameString + "\"}]}";
			// StringEntity stringentity = new
			// StringEntity("{\"IndexData\":{\"IndexFields\":[{\"ID\":159,\"VAL\":\"NO\"}],\"files\":[{\"name\":\""+
			// fileNameString + "\"}]}");
			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103?token="
			// + token);
			HttpPost indexPost = new HttpPost(url);
			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/square9api/api/dbs/16/archives/103?token=" +
			// token);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");

		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}

		/*
		 * transModule="Most "+ transModule;
		 * dao.createCaseSummaryRecord(ClaimsMapper.claimSummaryEntityMapper(
		 * createClaimSummary(claim, attachement.getWcTypeDesc(),
		 * attachement.getWcSubTypeDesc(), transModule+" Attachment",
		 * attachement.getLoginUserId())));
		 * 
		 * sendMostFileUploadNotification(attachement, claim, transModule);
		 */

	}

	@Override
	public String uploadExtUserRegistration(ExternalUser cmurExtUser) throws ApplicationException {

		HttpResponse response = null;
		HttpGet getter = null;
		JSONObject content = null;

		String envSmartUrl = dao.getParamValue("smart.search.url");
		String smartDatabase = dao.getParamValue("smart.search.database");
		String smartMostArchive = dao.getParamValue("smart.search.most.archive");

		uploadExtUserRegistr(cmurExtUser, envSmartUrl, smartDatabase, smartMostArchive);

		return "success";
	}

	private void uploadExtUserRegistr(ExternalUser cmurExtUser, String envSmartUrl, String smartDatabase,
			String smartArchive) throws ApplicationException {
		JSONObject content;
		File tempFile = null;
		try {

			HttpClient clientGet = setupSquare9Auth();

			// Get a license

			String token = this.getSquare9License();

			String url = envSmartUrl + "/square9api/api/files";
			HttpPost httpPost = new HttpPost(url);

			byte b[] = new byte[1000];

			// String pdfFileName = "C:/work/pdf/destination.pdf"; //Static test file
			// InputStream inputStream = new FileInputStream(pdfFileName);

			// temp code
			Attachment attachement = new Attachment();
			attachement.setDocketNo("SGF123");
			attachement.setStateFileNumber("202020");
			attachement.setStateFileNumber("1999");
			attachement.setRfaId("1065");
			attachement.setSsn("123456789");
			// end temp code
			attachement.setAttachmentContent(cmurExtUser.toString().getBytes());
			tempFile = TnCompUtil.createTempFile("test", ".pdf", null);
			try (FileOutputStream fos = new FileOutputStream(tempFile)) {
				fos.write(attachement.getAttachmentContent());
			} catch (Exception e) {
				throw new ApplicationException("Error while uploading the document ");
			}
			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
			builder.addBinaryBody("File", tempFile, ContentType.DEFAULT_BINARY, "most.pdf");
			HttpEntity entity = builder.build();
			httpPost.setEntity(entity);
			HttpResponse fileResponse = clientGet.execute(httpPost);

			// We need the server's file name, so get that out of the data returned.
			content = new JSONObject(EntityUtils.toString(fileResponse.getEntity()));
			JSONArray fileArray = content.getJSONArray("files");
			JSONObject fileElement = (JSONObject) fileArray.get(0);
			String fileNameString = fileElement.getString("name");

			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			String dateofInjury = attachement.getDateOfInjuryStr();
			String receivedDate = attachement.getReceivedDate();

			String uName = "";

			String jsonObj = "{\"fields\":[" + "{\"name\":26,\"value\":\"" + attachement.getDocketNo() + "\"}"
					+ ",{\"name\":58,\"value\":\"" + attachement.getStateFileYear() + "\"}"
					+ ",{\"name\":60,\"value\":\"" + attachement.getStateFileNumber() + "\"}"
					+ ",{\"name\":67,\"value\":\"" + attachement.getRfaId() + "\"}" + ",{\"name\":121,\"value\":\""
					+ attachement.getSsn() + "\"}" + ",{\"name\":28,\"value\":\"" + dateofInjury + "\"}"
					+ ",{\"name\":129,\"value\":\"" + attachement.getWcTypeDesc() + "\"}" + ",{\"name\":56,\"value\":\""
					+ attachement.getWcSubTypeDesc() + "\"}" + ",{\"name\":32,\"value\":\""
					+ attachement.getFormTypeDesc() + "\"}" + ",{\"name\":218,\"value\":\"" + attachement.getRequestId()
					+ "\"}" + ",{\"name\":63,\"value\":\"" + receivedDate + "\"}" + "],\"files\":[{\"name\":\""
					+ fileNameString + "\"}]}";

			StringEntity stringentity = new StringEntity(jsonObj);

			url = envSmartUrl + "/square9api/api/dbs/" + smartDatabase + "/archives/" + smartArchive + "?token="
					+ token;
			// HttpPost indexPost = new
			// HttpPost("https://sstest.tdlwd.tn.gov/square9api/api/dbs/16/archives/103?token="
			// + token);
			HttpPost indexPost = new HttpPost(url);
			// HttpPost indexPost = new
			// HttpPost("http://localhost:8081/square9api/api/dbs/16/archives/103?token=" +
			// token);
			indexPost.addHeader("content-type", "application/json");
			indexPost.setEntity(stringentity);
			HttpResponse indexResponse = clientGet.execute(indexPost);

			InputStream s9File = indexResponse.getEntity().getContent();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			throw new ApplicationException("Smart Search Server Down. File Not Uploaded to Smart Server");

		} finally {
			if (tempFile != null && tempFile.exists()) {
				tempFile.delete();
			}
		}

	}

}
