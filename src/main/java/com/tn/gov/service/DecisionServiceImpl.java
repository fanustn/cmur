package com.tn.gov.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporterParameter;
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
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.dao.AppealsBoardDecisionDao;
import com.tn.gov.dao.DecisionDao;
import com.tn.gov.dao.ScheduleDao;
import com.tn.gov.entity.ABMotionBriefEntity;
import com.tn.gov.entity.ABMotionEntity;
import com.tn.gov.entity.DecisionDetailEntity;
import com.tn.gov.entity.DecisionEntity;
import com.tn.gov.entity.DecisionTypeEntity;
import com.tn.gov.entity.OralArgumentEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.mapper.ABMotionBriefMapper;
import com.tn.gov.mapper.ABMotionMapper;
import com.tn.gov.mapper.DecisionDetailHistoryMapper;
import com.tn.gov.mapper.DecisionDetailMapper;
import com.tn.gov.mapper.DecisionHistoryMapper;
import com.tn.gov.mapper.DecisionMapper;
import com.tn.gov.mapper.DecisionTypeMapper;
import com.tn.gov.mapper.OralArgumentHistoryMapper;
import com.tn.gov.mapper.OralArgumentMapper;
import com.tn.gov.mapper.ScheduleMapper;
import com.tn.gov.mapper.SupplementalDecisionInfoMapper;
import com.tn.gov.model.ABMotion;
import com.tn.gov.model.ABMotionBrief;
import com.tn.gov.model.AppealsBoardDecision;
import com.tn.gov.model.AppealsBoardOpinion;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ConferenceRoom;
import com.tn.gov.model.Decision;
import com.tn.gov.model.DecisionDetail;
import com.tn.gov.model.DecisionDetailHistory;
import com.tn.gov.model.DecisionHistory;
import com.tn.gov.model.DecisionType;
import com.tn.gov.model.DocketInfo;
import com.tn.gov.model.Location;
import com.tn.gov.model.OralArgument;
import com.tn.gov.model.OralArgumentHistory;
import com.tn.gov.model.Schedule;
import com.tn.gov.model.Status;
import com.tn.gov.model.SupplementalDecisionInfo;
import com.tn.gov.model.User;

@Service("decisionService")
@Transactional
public class DecisionServiceImpl implements DecisionService {
	private static final Logger log = LogManager.getLogger(DecisionServiceImpl.class);
	@Autowired
	private DecisionDao dao;
	@Autowired
	private ScheduleDao scheduleDao;
	
	@Autowired
	private TNCompService tnCompService;
	
	@Autowired
	private ClaimsService claimsService;
	
	@Autowired
	private AdminService adminService;
	
	@Autowired
	private AppealsBoardDecisionDao appealsBoardDecisionDao;
	
	@Override
	public Decision getDecision(Long scheduleId, String action)
			throws ApplicationException {
			Decision decision = null;
			DecisionEntity decisionEntity = null;
			

			if("New".equalsIgnoreCase(action)) {	
				if (scheduleId == null) {
					log.error("You need to select a schedule for making a decision");
					throw new ApplicationException("You need to select a schedule for making a decision");
				}			
				decision = new Decision();
				decision.setAction("New");	
				decision.setScheduleId(scheduleId);
			} else {
				if (scheduleId != null) {
					decisionEntity =dao.findByScheduleId(scheduleId);
					if (decisionEntity != null) {
						decision = DecisionMapper.decisionMapper(decisionEntity);
					}
					List<DecisionTypeEntity> decnTypeEntityList = dao.getDecisionTypes("TC");
					List<DecisionType> decnTypeList = DecisionTypeMapper.mapDecisionTypeEntities(decnTypeEntityList);
					for (DecisionType decnType : decnTypeList) {
						if(decnType.getDecisionTypeId() == decision.getDecisionTypeId()){
							decision.setDecisionTypeDescription(decnType.getDecisionTypeDescription());
							break;
						}
					}
					/*List<DecisionHistory> decisionHistoryList = getDecisionHistoryList(decision.getDecisionId().toString());
					for (DecisionHistory decnHsty : decisionHistoryList){
						for (DecisionType decnType : decnTypeList) {
							if(decnType.getDecisionTypeId() == decnHsty.getDecisionTypeId()){
								decnHsty.setDecisionTypeDescription(decnType.getDecisionTypeDescription());
								break;
							}
						}
					}*/
					decision.setDecnHstyList(getDecisionHistoryList(decision.getDecisionId().toString()));
				}
				decision.setAction("Edit");
			}
			
		return decision;
	}
	
	@Override
	public DecisionDetail getDecisionDetail(String decisionDetailId, String action, Long decisionId)
			throws ApplicationException {
			DecisionDetail decisionDetail = null;

			if("New".equalsIgnoreCase(action)){	
				if (decisionId == null) {
					log.error("You need to select a schedule for making a decision");
					throw new ApplicationException("You need to select a schedule for making a decision");
				}			
				decisionDetail = new DecisionDetail();
				decisionDetail.setDecisionId(decisionId);
				decisionDetail.setAction("New");	
				
			} else {
				
			}
			
		return decisionDetail;
	}

	@Override
	public Schedule createOrUpdateDecision(Schedule schedule)
			throws ApplicationException {
		Decision decision = schedule.getDecision();
		DecisionEntity decisionEntity = dao.createOrUpdateDecision(DecisionMapper.decisionEntityMapper(schedule.getDecision()));
		Decision successDecision = DecisionMapper.decisionMapper(decisionEntity);
		
		List<DecisionTypeEntity> decnTypeEntityList = dao.getDecisionTypes("TC");
		List<DecisionType> decnTypeList = DecisionTypeMapper.mapDecisionTypeEntities(decnTypeEntityList);
		for (DecisionType decnType : decnTypeList) {
			if(decnType.getDecisionTypeId() == successDecision.getDecisionTypeId()){
				successDecision.setDecisionTypeDescription(decnType.getDecisionTypeDescription());
				break;
			}
		}
		Claim claim = schedule.getClaim();
		if(null == claim) {
			claim = claimsService.getClaim(schedule.getClaimId().toString(),"Edit");
		}
				
		
		//claim.setClaimId(schedule.getClaimId());
		successDecision.setSuccess(true);
		if(null == decision.getDecisionId()) {
			decision.setDecisionId(successDecision.getDecisionId());
		}
		decision.setDecisionTypeId(successDecision.getDecisionTypeId());
		decision.setDecisionTypeDescription(successDecision.getDecisionTypeDescription());
		decision.setLastUpdateBy(successDecision.getLastUpdateBy());
		decision.setLastUpdateDate(successDecision.getLastUpdateDate());
		
		decision.setSuccess(true);
		
		
		List<DecisionDetail> decisionDetails = this.getDecisionDetailList(decisionEntity.getDecisionId());
		/*for(DecisionDetail decisionDetail: decisionDetails){
			if(StringUtils.isNotEmpty(decisionDetail.getStatusCode()) && decisionDetail.getStatusCode().equals("AR") && !decisionDetail.getAppealPlace().equalsIgnoreCase("TN Supreme Court")){
				schedule.setStatusCode("AR"); 
				break;
			} else if(StringUtils.isNotEmpty(decisionDetail.getStatusCode()) && decisionDetail.getStatusCode().equals("ARAB")){
				schedule.setStatusCode("ARS");
			}
		}*/
		decision.setDecisionDetails(decisionDetails);
		schedule.setDecision(decision);
		Schedule sucessSchedule = ScheduleMapper.scheduleMapper(scheduleDao.createOrUpdateSchedule(ScheduleMapper.scheduleEntityMapper(schedule)));
		schedule.setLastUpdateBy(sucessSchedule.getLastUpdateBy());
		schedule.setLastUpdateDate(sucessSchedule.getLastUpdateDate());		
		schedule.setSuccess(true);
			
		if( null!= claim && StringUtils.isNotEmpty(claim.getDocketStatusCode()) && claim.getDocketStatusCode().equals("REOP")){
			claim.setDocketStatusCode("REOP");
		}
		else {	
		 if(null!= claim && StringUtils.isNotEmpty(claim.getDocketStatusCode()) && !claim.getDocketStatusCode().equals("ABIP")){
				claim.setDocketStatusCode("TCIP");
			}else{
				claim.setDocketStatusCode("ABIP");
			}
		}
		
		
		
		
		tnCompService.updateClaimStatus(claim);
		return schedule;
	}

	@Override
	public Schedule createOrUpdateDecisionDetail(Schedule schedule)
			throws ApplicationException {
		Decision decision = schedule.getDecision();
		List<Status> statusList = tnCompService.getStatusList();
		DecisionDetail decisionDetail = schedule.getDecision().getDecisionDetail();
		DecisionDetailEntity decisionDetailEntity = dao.createOrUpdateDecisionDetail(DecisionDetailMapper.decisionDetailEntityMapper(decisionDetail));
		DecisionDetail successDecisionDetail = DecisionDetailMapper.decisionDetailMapper(decisionDetailEntity);
		successDecisionDetail.setSuccess(true);
		for (Status status : statusList) {
			if(status.getStatusCode().equals(successDecisionDetail.getStatusCode())){
				successDecisionDetail.setStatus(status.getStatusDescription());
				
				break;
			}
		}
		if(null == decisionDetail.getDecisionDetailId()){
			decisionDetail.setDecisionDetailId(successDecisionDetail.getDecisionDetailId());
		}
		decisionDetail.setLastUpdateBy(successDecisionDetail.getLastUpdateBy());
		decisionDetail.setLastUpdateDate(successDecisionDetail.getLastUpdateDate());
		decisionDetail.setSuccess(true);
		decisionDetail.setStatusCode(successDecisionDetail.getStatusCode());
		decisionDetail.setStatus(successDecisionDetail.getStatus());
		decision.setDecisionDetail(decisionDetail);
		Claim claim = schedule.getClaim();
		if(null == claim) {
			claim = claimsService.getClaim(schedule.getClaimId().toString(),"Edit");
		}
		//claim.setClaimId(schedule.getClaimId());
		
		schedule = createOrUpdateDecision(schedule);
		schedule.setDecision(decision);
		if( null!= claim && StringUtils.isNotEmpty(claim.getDocketStatusCode()) && claim.getDocketStatusCode().equals("REOP")){
			claim.setDocketStatusCode("REOP");
		}
		else {
			if( null!= claim && StringUtils.isNotEmpty(claim.getDocketStatusCode()) && claim.getDocketStatusCode().equals("ABIP")){
				claim.setDocketStatusCode("ABIP");
			}else{
				if(null != successDecisionDetail.getDecisionSubmittedDate()){
					claim.setDocketStatusCode("ABIP");
				}else{
					claim.setDocketStatusCode("TCIP");
				}
			}
		}
		if(null!= claim && null == claim.getDateFirstAppealReceived()) {
			if(null != decisionDetail.getAppealPlace() && decisionDetail.getAppealPlace().equalsIgnoreCase("Appeals Board")){
				claim.setDateFirstAppealReceived(decisionDetail.getDecisionSubmittedDate());
				tnCompService.updateClaimAppealSubmittedDate(claim);
			}
		}
		
		
		tnCompService.updateClaimStatus(claim);
		return schedule;
	}
	
	
	public List<DecisionDetailHistory> getDecisionDetailHistoryList(String decisionDetailId) throws ApplicationException {
		return DecisionDetailHistoryMapper.mapDecisionDetailHistoryEntities(dao.getDecisionDetailHistoryList(decisionDetailId));
	}
	
	
	public List<DecisionHistory> getDecisionHistoryList(String decisionId) throws ApplicationException {
		List<DecisionTypeEntity> decnTypeEntityList = dao.getDecisionTypes("TC");
		List<DecisionType> decnTypeList = DecisionTypeMapper.mapDecisionTypeEntities(decnTypeEntityList);
		List<DecisionHistory> decisionHistoryList = DecisionHistoryMapper.mapDecisionHistoryEntities(dao.getDecisionHistoryList(decisionId));
		for (DecisionHistory decnHsty : decisionHistoryList){
			for (DecisionType decnType : decnTypeList) {
				if(decnType.getDecisionTypeId() == decnHsty.getDecisionTypeId()){
					decnHsty.setDecisionTypeDescription(decnType.getDecisionTypeDescription());
					break;
				}
			}
		}
		return decisionHistoryList;
	}
	public ABMotion  getABMotion(Long scheduleId, String action, Long claimId) throws ApplicationException {
		ABMotion abMotion = null;

		if("New".equalsIgnoreCase(action)){	
			if ( null == claimId ||  null == scheduleId ) {
				log.error("You need to select Docket for Motion");
				throw new ApplicationException("You need to select Docket for Motion");
			}				
			abMotion = new ABMotion();
			abMotion.setIsEdit(false);
			abMotion.setAction("New");						
		} 
		return abMotion;
	}
	
	public OralArgument  getOralArgument(Long scheduleId, String action, Long claimId, Long motionId) throws ApplicationException {
		OralArgument oralArgument = null;

		if("New".equalsIgnoreCase(action)){	
			if ( null == claimId ||  null == scheduleId ||  null == motionId ) {
				log.error("You need to select Motion for Oral Argument");
				throw new ApplicationException("You need to select Motion for Oral Argument");
			}				
			oralArgument = new OralArgument();
			oralArgument.setAction("New");						
		} 
		return oralArgument;
	}
	
	
	public ABMotionBrief  getABMotionBrief(Long scheduleId, String action, Long claimId, Long motionId) throws ApplicationException {
		ABMotionBrief abMotionBrief = null;

		if("New".equalsIgnoreCase(action)){	
			if ( null == claimId ||  null == scheduleId ||  null == motionId ) {
				log.error("You need to select Docket for Motion");
				throw new ApplicationException("You need to select Motion for Brief");
			}				
			abMotionBrief = new ABMotionBrief();
			abMotionBrief.setAction("New");						
		} 
		return abMotionBrief;
	}
	
	
	
	
	@Override
	public Schedule createOrUpdateDecisionDetailList(Schedule schedule)
			throws ApplicationException {
		List<DecisionDetail> decisionDetails = schedule.getDecision().getDecisionDetails();
		List<Status> statusList = tnCompService.getStatusList();
		Decision decision = schedule.getDecision();
		Claim claim = schedule.getClaim();
		if(decisionDetails.size() != 0) {
			for(int i=0; i< decisionDetails.size(); i++) {
				DecisionDetailEntity decisionDetailEntity = dao.createOrUpdateDecisionDetail(DecisionDetailMapper.decisionDetailEntityMapper(decisionDetails.get(i)));
				DecisionDetail successDecisionDetail = DecisionDetailMapper.decisionDetailMapper(decisionDetailEntity);
				for (Status status : statusList) {
					if(status.getStatusCode().equals(successDecisionDetail.getStatusCode())){
						successDecisionDetail.setStatus(status.getStatusDescription());
						
						break;
					}
				}
				successDecisionDetail.setSuccess(true);
				decisionDetails.set(i, successDecisionDetail);
				decision.setDecisionDetails(decisionDetails);
				if(null!= claim && null == claim.getDateFirstAppealReceived()) {
					if(null != successDecisionDetail.getAppealPlace() && successDecisionDetail.getAppealPlace().equalsIgnoreCase("Appeals Board")){
						claim.setDateFirstAppealReceived(successDecisionDetail.getDecisionSubmittedDate());
						tnCompService.updateClaimAppealSubmittedDate(claim);
					}
				}
			}
		}
		
		schedule = createOrUpdateDecision(schedule);
		schedule.setDecision(decision);
		
		return schedule;
	}

	
	@Override
	public List<Decision> getDecisionList(String userId, String string) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DecisionType> getDecisionTypes(String courtType) throws ApplicationException {
		return DecisionTypeMapper.mapDecisionTypeEntities(dao.getDecisionTypes(courtType));
	}
	
	@Override
	public List<DecisionType> getDecisionTypesABSC(String[] courtType) throws ApplicationException {
		return DecisionTypeMapper.mapDecisionTypeEntities(dao.getDecisionTypesABSC(courtType));
	}
	
	@Override
	public List<DecisionDetail> getDecisionDetailList(Long decisionId)
			throws ApplicationException {
		List<DecisionDetail> decisionDetailList = new ArrayList<DecisionDetail> ();
		
		List<Status> statusList = tnCompService.getStatusList();
		decisionDetailList = DecisionDetailMapper.mapDecisionDetailEntities(dao.getDecisionDetailEntityList(decisionId));
		for(DecisionDetail decnDetail : decisionDetailList){
			if(decnDetail.getDecisionId() != null) {
				try {
					DecisionEntity decnEntity = dao.findByDecisionId(decnDetail.getDecisionId());
					Decision decision = DecisionMapper.decisionMapper(decnEntity);
					decnDetail.setDecisionTypeId(decision.getDecisionTypeId());
					List<DecisionTypeEntity> decnTypeEntityList = dao.getDecisionTypes("TC");
					List<DecisionType> decnTypeList = DecisionTypeMapper.mapDecisionTypeEntities(decnTypeEntityList);
					for (DecisionType decnType : decnTypeList) {
						if(decnType.getDecisionTypeId() == decision.getDecisionTypeId()){
							decnDetail.setDecisionTypeDescription(decnType.getDecisionTypeDescription());
							break;
						}
					}
					for (Status status : statusList) {
						if(status.getStatusCode().equals(decnDetail.getStatusCode())){
							decnDetail.setStatus(status.getStatusDescription());
							break;
						}
					}
					
					decnDetail.setDecnDtlHstyList(getDecisionDetailHistoryList(decnDetail.getDecisionDetailId().toString()));
					
				} catch (ApplicationException e) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
					 throw new ApplicationException("error while fetching appeal request details");
				}
			}
		}
		
		return decisionDetailList;
	}
	
	
	public ABMotion createOrUpdateABMotion(ABMotion abMotion) throws ApplicationException {
		ABMotionEntity entity = ABMotionMapper.abMotionEntityMapper(abMotion);
		
		dao.createOrUpdateABMotion(entity);
		
		abMotion.setSuccess("true");

		return abMotion;
	}
	
	public ABMotionBrief createOrUpdateABMotionBrief(ABMotionBrief abMotionBrief) throws ApplicationException {
		ABMotionBriefEntity entity = ABMotionBriefMapper.abMotionBriefEntityMapper(abMotionBrief);
		
		dao.createOrUpdateABMotionBrief(entity);
		
		abMotionBrief.setSuccess("true");

		return abMotionBrief;
	}

	public List<ABMotion> getMotions(Long claimId, Long scheduleId) throws ApplicationException{
		
		return ABMotionMapper.abMotionListMapper(dao.getMotions(claimId, scheduleId));
	
	}
	@Override
public List<ABMotionBrief> getMotionBriefs(Long claimId, Long scheduleId, Long motionId) throws ApplicationException{
		
		return ABMotionBriefMapper.abMotionBriefListMapper(dao.getMotionBriefs(claimId, scheduleId, motionId));
	
	}
@Override
public List<OralArgument> getAllOralArguments(String oralArgumentDate) throws ApplicationException{
	
	return dao.getAllOralArguments(oralArgumentDate);

}

@Override
public List<OralArgument> getOralArguments(Long claimId, Long motionId) throws ApplicationException{
	
	return dao.getOralArguments(claimId,  motionId);

}

@Override
public OralArgument createOrUpdateArgument(OralArgument oralArgument)
		throws ApplicationException {
	
	OralArgumentEntity entity = OralArgumentMapper.oralArgumentEntityMapper(oralArgument);
	
	dao.createOrUpdateOralArgument(entity);
	
	oralArgument.setSuccess(true);
	if(StringUtils.isNotEmpty(oralArgument.getOralArgumentMode()) && !oralArgument.getOralArgumentMode().equals("3")){
	SimpleDateFormat formatter = new SimpleDateFormat("YYYYMMdd'T'HHmmss'Z'");
	
	String startDate = formatter.format(entity.getStartTime());
	
	String conferenceDescription = "";
	List<ConferenceRoom> conferencerooms = adminService.getConferenceRoomsList();
	for(ConferenceRoom cr: conferencerooms){
		if(cr.getConferenceRoomId().longValue() == oralArgument.getClaimId().longValue()){
			conferenceDescription = cr.getConferenceRoomDescription();
			break;
		}
	}
	Location location =  null;
	if(null != oralArgument.getLocationId()){
		 location = adminService.getLocation(oralArgument.getLocationId());
	}
	
	oralArgument.setConferenceDescription(conferenceDescription);
	if(null != location){
		oralArgument.setLocationDescription(location.getCity());
	}else{
		oralArgument.setLocationDescription("");
	}
	
	oralArgument.setStartTimeFormatted(startDate);

	Claim claim = oralArgument.getClaim();
	
	User mediatorUser = adminService.getUser(claim.getMediator(), "Edit");
	String mediatorEmail = mediatorUser.getEmail();
	User tcJudgeUser = adminService.getUser(claim.getTrialCtAssignedJudge(), "Edit");
	String tcJudgeEmail = tcJudgeUser.getEmail();
	//EmailUtil.sendMeetingInvite(schedule, mediatorEmail, tcJudgeEmail);
	}
	return oralArgument;
}

@Override
public List<OralArgumentHistory> getOralArgumentHistoryList(Long oralArgmentId)
		throws ApplicationException {
	List<OralArgumentHistory> oralArgumetnHistoryList = OralArgumentHistoryMapper.mapOralArgumentHistoryEntities(dao.getOralArgumentHistoryList(oralArgmentId));
	
	
	return oralArgumetnHistoryList;
}

@Override
public List<DocketInfo> getAllDockets(String oralArgumentdate)
		throws ApplicationException {
	
	return dao.getAllDockets(oralArgumentdate);
}
public List<SupplementalDecisionInfo> getSupplementalDecisionInfoList() throws ApplicationException {
	return SupplementalDecisionInfoMapper.mapSupplementalDecisionInfoEntities(appealsBoardDecisionDao.getSupplementalDecisionInfoList());

}

@Override
public Schedule generateABJudgeOpinion(Schedule schedule) throws ApplicationException {
	// TODO Auto-generated method stub
	
	
	List<JasperPrint> jasperPrints = new ArrayList<JasperPrint>();
	JasperPrint jasperPrint = null;
		
		try {
			
			String path = System.getProperty("jboss.server.base.dir");
			//URL f = getClass().getClassLoader().getResource("/templates/dcn.jrxml");
			
			
		List<AppealsBoardOpinion> appealsBoardOpinionList = schedule.getAppealsBoardOpinionList();
		AppealsBoardDecision appealsBoardDecision = schedule.getAppealsBoardDecision();
		
		List<DecisionTypeEntity> decnTypeEntityList = dao.getDecisionTypes("AB");
		List<DecisionType> decnTypeList = DecisionTypeMapper.mapDecisionTypeEntities(decnTypeEntityList);
		
		List<SupplementalDecisionInfo> supplementalDecisionInfoList = getSupplementalDecisionInfoList();
		for (DecisionType decnType : decnTypeList) {
			if(decnType.getDecisionTypeId() == appealsBoardDecision.getDecisionTypeId()){
				appealsBoardDecision.setDecisionType(decnType.getDecisionTypeDescription());
				break;
			}
		}
		for (SupplementalDecisionInfo supType : supplementalDecisionInfoList) {
			if(supType.getSupplementalDecisionInfoId() == appealsBoardDecision.getSupplementalDecisionInfoId()){
				appealsBoardDecision.setSupplementalDecisionInfo(supType.getSupplementalDecisionInfoDescription());
				break;
			}
		}
		schedule.setaBDecisionDate(appealsBoardDecision.getDecisionDate());
		schedule.setaBDecisionNote(appealsBoardDecision.getDecisionNote());
		schedule.setaBDecisionType(appealsBoardDecision.getDecisionType());
		schedule.setaBSupplementalDecisionInfo(appealsBoardDecision.getSupplementalDecisionInfo());
		Claim claim = schedule.getClaim();
		//f = getClass().getClassLoader().getResource("/templates/dcnai.jrxml");
		String tnSealImg =  getClass().getClassLoader().getResource("resources/images/TN_seal_tn-small.gif").toString();

		InputStream f = getClass().getClassLoader().getResourceAsStream("resources/appealsOpinionList.jrxml");
		JasperDesign fjasperDesign = JRXmlLoader.load(f);

		InputStream f1 = getClass().getClassLoader().getResourceAsStream("resources/appealsBoardJudgeOpinion.jrxml");
		JasperDesign f1jasperDesign = JRXmlLoader.load(f1);
		String f1path = getClass().getClassLoader().getResource("resources/appealsBoardJudgeOpinion.jrxml").toString();
		
		//InputStream f2 = getClass().getClassLoader().getResourceAsStream("resources/appealsBoardDecision.jrxml");
		//JasperDesign f2jasperDesign = JRXmlLoader.load(f2);
		
		//String f2path = getClass().getClassLoader().getResource("resources/appealsBoardDecision.jrxml").toString();
		
		jasperPrint = this.fillJasperReportWithSubReport(schedule, claim, fjasperDesign, f1jasperDesign, f1path, /*f2jasperDesign, f2path,*/ tnSealImg, appealsBoardOpinionList, appealsBoardDecision);
		
		
		byte[] aBOpinionByteArray = JasperExportManager.exportReportToPdf(jasperPrint);
		schedule.setaBOpinionbyteArray(aBOpinionByteArray);
		jasperPrints.add(jasperPrint);
		
		
		
		//Create new FileOutputStream or you can use Http Servlet Response.getOutputStream() to get Servlet output stream
		// Or if you want bytes create ByteArrayOutputStream
		ByteArrayOutputStream byteArrayOutStream = new ByteArrayOutputStream();









		byte[] bytesreport = exportCompineReportReport(jasperPrints, byteArrayOutStream);





		schedule.setaBOpinionCombineReport(bytesreport);
		
	} catch (JRException e) {
		// TODO Auto-generated catch block
		//e.printStackTrace();
		 throw new ApplicationException("error while generating judge opinion");


	}
	
	
	
	
	    return schedule;
}

private byte[] exportCompineReportReport(List<JasperPrint> jasperPrints,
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





private JasperPrint fillJasperReportWithSubReport(Schedule schedule, Claim claim, JasperDesign reportName, JasperDesign subReport1, String subReportName, /*JasperDesign subReport2, String subReport2Name,*/ String tnSealImg, List<AppealsBoardOpinion> appealsBoardOpinionList, AppealsBoardDecision appealsBoardDecision)
		throws JRException {
	
	 JasperReport jasperReport = JasperCompileManager.compileReport(reportName);
	 JasperReport subjasperReport = JasperCompileManager.compileReport(subReport1);
	 //JasperReport subjasperReport2 = JasperCompileManager.compileReport(subReport2);
	 List<Schedule> dataList = new ArrayList<Schedule>();
	
	
	 dataList.add(schedule);
	
	 Map<String, Object> dataParamsMap=new HashMap<String, Object>();
	 dataParamsMap.put("appealsOpinion", reportName);
	 dataParamsMap.put("appealsBoardJudgeOpinionPath", subReportName.replaceAll("jrxml", "jasper"));
	 //dataParamsMap.put("appealsBoardDecisionPath", subReport2Name.replaceAll("jrxml", "jasper"));
	 dataParamsMap.put("tnSealImg" , tnSealImg);
	 dataParamsMap.put("appealsBoardOpinionList", appealsBoardOpinionList);
	 //dataParamsMap.put("appealsBoardDecision", appealsBoardDecision);
	 dataParamsMap.put("subreportParameter", subjasperReport);
	 //dataParamsMap.put("subreportParameter2", subjasperReport2);

	 JRBeanCollectionDataSource beanColDataSource =
		      new JRBeanCollectionDataSource(dataList);
	
	 JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,dataParamsMap, beanColDataSource);

	
	return jasperPrint;
}




	
}
