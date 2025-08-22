package com.tn.gov.dao;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
//import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
//import com.tn.gov.entity.ActionEntity;
import com.tn.gov.entity.AdminDaysEntity;
import com.tn.gov.entity.AttachmentEntity;
import com.tn.gov.entity.AttorneyEntity;
import com.tn.gov.entity.ClaimEmployerEntity;
import com.tn.gov.entity.ClaimEntity;
//import com.tn.gov.entity.ClaimInjuryDetailEntity;
import com.tn.gov.entity.ClaimInjuryEntity;
import com.tn.gov.entity.ClaimSummaryEntity;
import com.tn.gov.entity.DCNAIEntity;
import com.tn.gov.entity.DCNEntity;
//import com.tn.gov.entity.DecisionTypeEntity;
import com.tn.gov.entity.EmployeeEntity;
import com.tn.gov.entity.EmployerEntity;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.InsuranceEntity;
import com.tn.gov.entity.NotificationEntity;
import com.tn.gov.entity.PartyAdditionalIssuesDatesEntity;
import com.tn.gov.entity.PartyAdditionalIssuesInclusionEntity;
import com.tn.gov.entity.TPAEntity;
//import com.tn.gov.entity.UserEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.mapper.ClaimsMapper;
import com.tn.gov.model.AdvanceSearch;
import com.tn.gov.model.Attachment;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ClaimEmployer;
import com.tn.gov.model.ClaimEmployerDetail;
import com.tn.gov.model.ClaimInjury;
import com.tn.gov.model.Employee;
//import com.tn.gov.model.ExternalUser;
//import com.tn.gov.model.Module;
//import com.tn.gov.model.Role;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("claimsDao")
@Transactional
public class ClaimsDaoImpl extends CustomHibernateDaoSupport implements ClaimsDao {
	
	
	@Autowired
	private UserDao userDao;
	
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static final Logger log = LogManager.getLogger(ClaimsDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
//	private static final String NOTE_CLAIM_SUB = "Claim Submitted";
//	private static final String NOTE_CLAIM_AUCK = "Claim Acknowledged";
//	private static final String NOTE_CLAIM_JUD = "Assigned to Judge";
//	private static final String NOTE_TYPE_SYS = "SYSTEM";
	private static final String NOTE_TYPE_USR = "USER";



	@SuppressWarnings("unchecked")
	public List<Claim> getClaimsList(String user) throws ApplicationException {
		List<Claim> claimsList = null;
		boolean isABJudgeUser = false;
		boolean isABJudgeLAUser = false;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimsList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.DCKT_NBR,  "
					+ "S.STA_DESC AS DOCKETSTATUS,E.FRST_NME,E.LAST_NME, C.LAST_UPDT_DTE,C.DCKT_STA_CDE,C.MOST_STA_CDE,S1.STA_DESC AS MOSTSTATUS, C.TRIAL_STA_CDE, S2.STA_DESC AS TRIALSTATUS, C.PBD_RCV_DTE, C.DCN_RCV_DTE, C.DTE_FRST_APPL_RCV, C.TRIAL_CT_ASGN_JUD,U.FRST_NME AS TCJUDGEFIRSTNAME,U.LAST_NME AS TCJUDGELASTNAME, SUMM.EVNT_DTE, SUMM.EVNT_DESC, C.MED, U2.FRST_NME AS MEDFIRSTNAME,U2.LAST_NME AS MEDLASTNAME  FROM TNC_CT_CLM_MSTR C "
					+ "LEFT OUTER JOIN TNC_CT_EMPL_MSTR E ON E.EMPL_ID=C.EMPL_ID "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S ON S.STA_CDE=C.DCKT_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S1 ON S1.STA_CDE=C.MOST_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S2 ON S2.STA_CDE=C.TRIAL_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U ON U.USER_ID=C.TRIAL_CT_ASGN_JUD "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U2 ON U2.USER_ID=C.MED "
					+ "LEFT OUTER JOIN TNC_MAIN_CLM_SUMM_MSTR SUMM ON C.CLM_ID = SUMM.CLM_ID  "
					+ "  AND SUMM.CLM_SUMM_ID = (SELECT MAX(SUMM2.CLM_SUMM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR SUMM2 WHERE C.CLM_ID=SUMM2.CLM_ID GROUP BY C.CLM_ID) ");

			sbQuery.append(" WHERE ");	
			String role = userDao.getAssignedRole(user, "Appeals");
			
			if(checkABJudgeUser("Appeals", role)){
				isABJudgeUser = true;
			}
			if(checkABJudgeLAUser("Appeals", role)){
				isABJudgeLAUser = true;
			}
			if (user != null && user.trim().length() > 0) {
				if(isABJudgeUser){
					sbQuery.append(" C.APPL_CT_ASGN_JUD = :userId AND  ");
				}else if(isABJudgeLAUser){
					sbQuery.append("  C.APPL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID = :userId AND MDUL_ID = 4) AND ");
				}else{
					sbQuery.append("  C.CRTE_BY = :userId AND");
				}
				
			}else{
				
			}
			sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL AND  C.DTE_FRST_APPL_RCV IS NOT NULL AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')");// AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')
			
			
			claimsList = new ArrayList<Claim>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			if (user != null && user.trim().length() > 0) {
				 query = newSession.createSQLQuery(sbQuery.toString())
						.setString("userId", user);
			}else{
				query = newSession.createSQLQuery(sbQuery.toString());
			}
			
			
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				Claim claim = new Claim();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claim.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				claim.setDocketNo(TnCompUtil.nullCheck(object[1]));
				claim.setDocketStatusDesc(TnCompUtil.nullCheck(object[2]));
				Employee employee = new Employee();
				employee.setFirstName(TnCompUtil.nullCheck(object[3]));
				employee.setLastName(TnCompUtil.nullCheck(object[4]));
				if (object[5] != null) {
					claim.setLastUpdateDate((Date) object[5]);
					//setClaimExpirationStatus(claim);
				}
				claim.setEmployeeFirstName(TnCompUtil.nullCheck(object[3]));
				claim.setEmployeeLastName(TnCompUtil.nullCheck(object[4]));
				claim.setEmployee(employee);
				claim.setDocketStatusCode(TnCompUtil.nullCheck(object[6]));
				claim.setMostStatusCode(TnCompUtil.nullCheck(object[7]));
				claim.setMostStatusDesc(TnCompUtil.nullCheck(object[8]));
				claim.setTcStatusCode(TnCompUtil.nullCheck(object[9]));
				claim.setTcStatusDesc(TnCompUtil.nullCheck(object[10]));
				if(object[11]!=null){
		    		claim.setPbdRecDate(format.format((Date)object[11]));
				}
				if(object[12]!=null){
		    		claim.setDcnRecDate(format.format((Date)object[12]));
				}
				if(object[13]!=null){
		    		claim.setDateFirstAppealReceived(format.format((Date)object[13]));
				}
				claim.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[14]));
				claim.setTrialCtAssignedJudgeName(TnCompUtil.nullCheck(object[15]));
				claim.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName() +" " +TnCompUtil.nullCheck(object[16]));
				if(object[17]!=null){
					claim.setLatestEventDate(format.format((Date)object[17]));
				}
				claim.setLatestEventDescription(TnCompUtil.nullCheck(object[18]));
				
				claim.setMediator(TnCompUtil.nullCheck(object[19]));
				
				claim.setMediatorName(TnCompUtil.nullCheck(object[20]));
				claim.setMediatorName(claim.getMediatorName() +" " +TnCompUtil.nullCheck(object[21]));
				
				
				claimsList.add(claim);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimsList => Unable to fetch claims: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimsList;
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Claim> getAllUpcomingClaimsList() throws ApplicationException {
		List<Claim> claimsList = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimsList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.DCKT_NBR,  "
					+ "S.STA_DESC AS DOCKETSTATUS,E.FRST_NME,E.LAST_NME, C.LAST_UPDT_DTE,C.DCKT_STA_CDE,C.MOST_STA_CDE,S1.STA_DESC AS MOSTSTATUS, C.TRIAL_STA_CDE, S2.STA_DESC AS TRIALSTATUS, C.PBD_RCV_DTE, C.DCN_RCV_DTE, C.DTE_FRST_APPL_RCV, C.TRIAL_CT_ASGN_JUD,U.FRST_NME AS TCJUDGEFIRSTNAME,U.LAST_NME AS TCJUDGELASTNAME, SUMM.EVNT_DTE, SUMM.EVNT_DESC, C.MED, U2.FRST_NME AS MEDFIRSTNAME,U2.LAST_NME AS MEDLASTNAME   FROM TNC_CT_CLM_MSTR C "
					+ "LEFT OUTER JOIN TNC_CT_EMPL_MSTR E ON E.EMPL_ID=C.EMPL_ID "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S ON S.STA_CDE=C.DCKT_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S1 ON S1.STA_CDE=C.MOST_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S2 ON S2.STA_CDE=C.TRIAL_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U ON U.USER_ID=C.TRIAL_CT_ASGN_JUD "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U2 ON U2.USER_ID=C.MED "
					+ "LEFT OUTER JOIN TNC_MAIN_CLM_SUMM_MSTR SUMM ON C.CLM_ID = SUMM.CLM_ID  "
					+ "  AND SUMM.CLM_SUMM_ID = (SELECT MAX(SUMM2.CLM_SUMM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR SUMM2 WHERE C.CLM_ID=SUMM2.CLM_ID GROUP BY C.CLM_ID) ");

			sbQuery.append(" WHERE ");	
			sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL and  C.DCKT_STA_CDE NOT IN  ('DRV','DS','TCDR','AR','ARS','ARAB','ARSC','ARR','ADR','TCADR','TCJA','TCIP','SCHD','RSCHD','ABIP','REOP','DKTC')");
		

			claimsList = new ArrayList<Claim>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				Claim claim = new Claim();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claim.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				claim.setDocketNo(TnCompUtil.nullCheck(object[1]));
				claim.setDocketStatusDesc(TnCompUtil.nullCheck(object[2]));
				Employee employee = new Employee();
				employee.setFirstName(TnCompUtil.nullCheck(object[3]));
				employee.setLastName(TnCompUtil.nullCheck(object[4]));
				if (object[5] != null) {
					claim.setLastUpdateDate((Date) object[5]);
					//setClaimExpirationStatus(claim);
				}
				claim.setEmployeeFirstName(TnCompUtil.nullCheck(object[3]));
				claim.setEmployeeLastName(TnCompUtil.nullCheck(object[4]));
				claim.setEmployee(employee);
				claim.setDocketStatusCode(TnCompUtil.nullCheck(object[6]));
				claim.setMostStatusCode(TnCompUtil.nullCheck(object[7]));
				claim.setMostStatusDesc(TnCompUtil.nullCheck(object[8]));
				claim.setTcStatusCode(TnCompUtil.nullCheck(object[9]));
				claim.setTcStatusDesc(TnCompUtil.nullCheck(object[10]));
				if(object[11]!=null){
		    		claim.setPbdRecDate(format.format((Date)object[11]));
				}
				if(object[12]!=null){
		    		claim.setDcnRecDate(format.format((Date)object[12]));
				}if(object[13]!=null){
		    		claim.setDateFirstAppealReceived(format.format((Date)object[13]));
				}
		    		
				claim.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[14]));
				claim.setTrialCtAssignedJudgeName(TnCompUtil.nullCheck(object[15]));
				claim.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName() +" " +TnCompUtil.nullCheck(object[16]));
				
				
				if(object[17]!=null){
					claim.setLatestEventDate(format.format((Date)object[17]));
				}
				claim.setLatestEventDescription(TnCompUtil.nullCheck(object[18]));
				claim.setMediator(TnCompUtil.nullCheck(object[19]));
				claim.setMediatorName(TnCompUtil.nullCheck(object[20]));
				claim.setMediatorName(claim.getMediatorName() +" " +TnCompUtil.nullCheck(object[21]));
				
				claimsList.add(claim);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimsList => Unable to fetch claims: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimsList;
	}

	@SuppressWarnings("unchecked")
	public List<Claim> getAllExternalDocumentClaimsList() throws ApplicationException {
		List<Claim> claimsList = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimsList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.DCKT_NBR,  "
					+ "S.STA_DESC AS DOCKETSTATUS,E.FRST_NME,E.LAST_NME, C.LAST_UPDT_DTE,C.DCKT_STA_CDE,C.MOST_STA_CDE,S1.STA_DESC AS MOSTSTATUS, C.TRIAL_STA_CDE, S2.STA_DESC AS TRIALSTATUS, C.PBD_RCV_DTE, C.DCN_RCV_DTE, C.DTE_FRST_APPL_RCV, C.TRIAL_CT_ASGN_JUD,U.FRST_NME AS TCJUDGEFIRSTNAME,U.LAST_NME AS TCJUDGELASTNAME, SUMM.EVNT_DTE, SUMM.EVNT_DESC, C.MED, U2.FRST_NME AS MEDFIRSTNAME,U2.LAST_NME AS MEDLASTNAME   FROM TNC_CT_CLM_MSTR C "
					+ "LEFT OUTER JOIN TNC_CT_EMPL_MSTR E ON E.EMPL_ID=C.EMPL_ID "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S ON S.STA_CDE=C.DCKT_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S1 ON S1.STA_CDE=C.MOST_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S2 ON S2.STA_CDE=C.TRIAL_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U ON U.USER_ID=C.TRIAL_CT_ASGN_JUD "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U2 ON U2.USER_ID=C.MED "
					+ "LEFT OUTER JOIN TNC_MAIN_CLM_SUMM_MSTR SUMM ON C.CLM_ID = SUMM.CLM_ID  "
					+ "  AND SUMM.CLM_SUMM_ID = (SELECT MAX(SUMM2.CLM_SUMM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR SUMM2 WHERE C.CLM_ID=SUMM2.CLM_ID GROUP BY C.CLM_ID) ");

			sbQuery.append(" WHERE ");	
			sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL and  C.CLM_ID IN (SELECT UNIQUE(CLM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR WHERE EVNT_DESC LIKE 'External%' AND TRUNC(EVNT_DTE) >= TRUNC(SYSDATE - 30))");
		

			claimsList = new ArrayList<Claim>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				Claim claim = new Claim();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claim.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				claim.setDocketNo(TnCompUtil.nullCheck(object[1]));
				claim.setDocketStatusDesc(TnCompUtil.nullCheck(object[2]));
				Employee employee = new Employee();
				employee.setFirstName(TnCompUtil.nullCheck(object[3]));
				employee.setLastName(TnCompUtil.nullCheck(object[4]));
				if (object[5] != null) {
					claim.setLastUpdateDate((Date) object[5]);
					//setClaimExpirationStatus(claim);
				}
				claim.setEmployeeFirstName(TnCompUtil.nullCheck(object[3]));
				claim.setEmployeeLastName(TnCompUtil.nullCheck(object[4]));
				claim.setEmployee(employee);
				claim.setDocketStatusCode(TnCompUtil.nullCheck(object[6]));
				claim.setMostStatusCode(TnCompUtil.nullCheck(object[7]));
				claim.setMostStatusDesc(TnCompUtil.nullCheck(object[8]));
				claim.setTcStatusCode(TnCompUtil.nullCheck(object[9]));
				claim.setTcStatusDesc(TnCompUtil.nullCheck(object[10]));
				if(object[11]!=null){
		    		claim.setPbdRecDate(format.format((Date)object[11]));
				}
				if(object[12]!=null){
		    		claim.setDcnRecDate(format.format((Date)object[12]));
				}if(object[13]!=null){
		    		claim.setDateFirstAppealReceived(format.format((Date)object[13]));
				}
		    		
				claim.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[14]));
				claim.setTrialCtAssignedJudgeName(TnCompUtil.nullCheck(object[15]));
				claim.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName() +" " +TnCompUtil.nullCheck(object[16]));
				
				
				if(object[17]!=null){
					claim.setLatestEventDate(format.format((Date)object[17]));
				}
				claim.setLatestEventDescription(TnCompUtil.nullCheck(object[18]));
				claim.setMediator(TnCompUtil.nullCheck(object[19]));
				claim.setMediatorName(TnCompUtil.nullCheck(object[20]));
				claim.setMediatorName(claim.getMediatorName() +" " +TnCompUtil.nullCheck(object[21]));
				
				claimsList.add(claim);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getAllExternalDocumentClaimsList => Unable to fetch claims: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimsList;
	}

	
	@SuppressWarnings("unchecked")
	public List<Claim> getAllClaimsList(String userId, String module, String statusType) throws ApplicationException {
		List<Claim> claimsList = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimsList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.DCKT_NBR,  "
					+ "S.STA_DESC AS DOCKETSTATUS,E.FRST_NME,E.LAST_NME, C.LAST_UPDT_DTE,C.DCKT_STA_CDE,C.MOST_STA_CDE,S1.STA_DESC AS MOSTSTATUS, C.TRIAL_STA_CDE, S2.STA_DESC AS TRIALSTATUS, C.PBD_RCV_DTE, C.DCN_RCV_DTE, C.DTE_FRST_APPL_RCV, C.TRIAL_CT_ASGN_JUD,U.FRST_NME AS TCJUDGEFIRSTNAME,U.LAST_NME AS TCJUDGELASTNAME, SUMM.EVNT_DTE, SUMM.EVNT_DESC, C.MED, U2.FRST_NME AS MEDFIRSTNAME,U2.LAST_NME AS MEDLASTNAME   FROM TNC_CT_CLM_MSTR C "
					+ "LEFT OUTER JOIN TNC_CT_EMPL_MSTR E ON E.EMPL_ID=C.EMPL_ID "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S ON S.STA_CDE=C.DCKT_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S1 ON S1.STA_CDE=C.MOST_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S2 ON S2.STA_CDE=C.TRIAL_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U ON U.USER_ID=C.TRIAL_CT_ASGN_JUD "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U2 ON U2.USER_ID=C.MED "
					+ "LEFT OUTER JOIN TNC_MAIN_CLM_SUMM_MSTR SUMM ON C.CLM_ID = SUMM.CLM_ID  "
					+ "  AND SUMM.CLM_SUMM_ID = (SELECT MAX(SUMM2.CLM_SUMM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR SUMM2 WHERE C.CLM_ID=SUMM2.CLM_ID GROUP BY C.CLM_ID) ");
			sbQuery.append(" WHERE ");	
			
			if(StringUtils.isNotEmpty(statusType) && statusType.equals("ALL")){
				if(module.equalsIgnoreCase("Most-DCN")){
					
					
					sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL AND C.DCKT_STA_CDE != 'DKTC' ");
				}else if(module.equals("TC")){
					 
					String role = userDao.getAssignedRole(userId, "Courts");
						
						if(role.equals("Court Clerk")){
							sbQuery.append("   C.DCKT_STA_CDE = ANY ('DRV','DS') AND  C.TRIAL_STA_CDE IS NOT NULL ");
						}else{
							sbQuery.append("   C.DCKT_STA_CDE = ANY ('DRV','DS','TCDR','AR','ARS','ARAB','ARSC','ARR','ADR','TCADR','TCJA','TCIP','SCHD','RSCHD','ABIP','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL ");
						}
					
				}else if(module.equals("AB")){						
					sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL AND  C.DTE_FRST_APPL_RCV IS NOT NULL AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')");		
				}else if(module.equals("4")){
					
				sbQuery.append("  C.DCKT_STA_CDE = 'REOP'");		
				}else{
					sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL");
				}
			}else{
				if(StringUtils.isNotEmpty(module) && StringUtils.isNotEmpty(statusType)){
					if(module.equalsIgnoreCase("MOST-DCN")){
						//sbQuery.append(" C.CRTE_BY = :userId and  C.MOST_STA_CDE = '"+status +"'");
						sbQuery.append("   C.MOST_STA_CDE = '"+statusType +"'");
					}else if(module.equalsIgnoreCase("Trial")){
						if(statusType.equals("SCHD")){
								sbQuery.append(" C.DCKT_STA_CDE IN ('TCIP','ABIP','REOP') AND C.CLM_ID IN "
										+ "(select (CLM_ID) from TNC_CT_SCHD_MSTR where TRUNC(STRT_TME) = TRUNC(sysdate) AND SCHD_STA_CDE IN ('SCHD', 'RSCHD'))");
						} else if(statusType.equalsIgnoreCase("SCNP")) {
							List<AdminDaysEntity> adminDays = userDao.getAdminDaysList();
							int showCauseAdminDays =0;
							for(AdminDaysEntity admD : adminDays){
								if(admD.getAdminDaysName().equalsIgnoreCase("Show Cause Period")){
									showCauseAdminDays = admD.getAdminDaysCount().intValue();
									break;
								}
							}
							String courtRole = userDao.getAssignedRole(userId, "Courts");
							/*sbQuery.append(" C.TRIAL_STA_CDE = 'TCJA' AND ");*/
									/*if(courtRole.equalsIgnoreCase("TC JUDGE")){
										sbQuery.append( " C.TRIAL_CT_ASGN_JUD = '"+userId+"' ");
									} else {
										sbQuery.append( " C.TRIAL_CT_ASGN_JUD  =  "
												+ "(select MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR where MDUL_ID = 3 and USER_ID = '"+userId+"') ");

									}*/
									sbQuery.append("   C.DCKT_STA_CDE IS NOT NULL AND C.DCKT_STA_CDE != 'DKTC'  AND (C.DCN_RCV_DTE+"+showCauseAdminDays+") < (sysdate) AND C.CLM_ID  NOT IN (SELECT UNIQUE CLM_ID FROM TNC_CT_SCHD_MSTR WHERE HEAR_TYP_ID IN (2,3,6,7,10)) ");
							
						} else {
						//sbQuery.append("  C.TRIAL_STA_CDE = '"+status +"'");
						sbQuery.append("  C.TRIAL_STA_CDE = '"+statusType +"' AND C.DCKT_STA_CDE IS NOT NULL AND C.DCKT_STA_CDE != 'DKTC'");
						}
					}else if(module.equals("4")){
						
						sbQuery.append("  C.DCKT_STA_CDE = 'REOP'");		
						}else{
						//sbQuery.append(" C.CRTE_BY = :userId and  C.DCKT_STA_CDE = '"+status +"'");
						if(statusType.equals("ARAB")){
							//sbQuery.append("   C.DCKT_STA_CDE = ANY ('ABIP','REOP') ");
							sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS' AND SCHD_ID IN (SELECT SCHD_ID FROM TNC_TC_DCSN_MSTR  "
									+ "WHERE TC_DCSN_ID IN (SELECT TC_DCSN_ID FROM TNC_TC_DCSN_DTL_MSTR WHERE APPL_PLC = 'Appeals Board')))");
						}else if(statusType.equals("OPNN")){
							sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS' AND SCHD_ID IN (SELECT SCHD_ID FROM TNC_TC_DCSN_MSTR  "
									+ "WHERE TC_DCSN_ID IN (SELECT TC_DCSN_ID FROM TNC_AB_OPNN_MSTR GROUP BY TC_DCSN_ID  HAVING COUNT(TC_DCSN_ID) = 3) ))");
							
						}else if(statusType.equals("SCHD")){
							sbQuery.append(" C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND C.CLM_ID IN "
									+ "(select (CLM_ID) from TNC_AB_ORL_ARG_MSTR where TRUNC(STRT_TME) = TRUNC(sysdate)) AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')");
						}else if(statusType.equals("ARSC")){
							sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS' AND SCHD_ID IN (SELECT SCHD_ID FROM TNC_TC_DCSN_MSTR  "
									+ "WHERE TC_DCSN_ID IN (SELECT TC_DCSN_ID FROM TNC_TC_DCSN_DTL_MSTR WHERE APPL_PLC = 'TN Supreme Court')))");
							
						}else{
							sbQuery.append("   C.DCKT_STA_CDE = '"+statusType +"' AND C.DCKT_STA_CDE IS NOT NULL AND C.DCKT_STA_CDE != 'DKTC' AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')");//C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')
						}
					}
				}
			}
			

			//sbQuery.append(" WHERE C.DCKT_STA_CDE = ANY ('ABIP')");	
		/*	if (status != null && status.trim().length() > 0) {
				//sbQuery.append(" WHERE C.DOCKET_STA_ID >= " + status);
				if(status.equals("1")){
					//sbQuery.append(" WHERE C.DCKT_STA_CDE = ANY ('DP1IP','DP1SO','DIP','DAIIP','DAIS','DCBS','DKTC')");	
					sbQuery.append(" WHERE C.DCKT_STA_CDE IS NOT NULL");
				}else{
					sbQuery.append(" WHERE C.DCKT_STA_CDE = ANY ('DRV','DS','TCDR','AR','ARS','ARAB','ARSC','ARR','ADR','TCADR','TCJA','TCIP','SCHD','RSCHD','ABIP')");	
				}
			}*/
			claimsList = new ArrayList<Claim>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				Claim claim = new Claim();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claim.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				claim.setDocketNo(TnCompUtil.nullCheck(object[1]));
				claim.setDocketStatusDesc(TnCompUtil.nullCheck(object[2]));
				Employee employee = new Employee();
				employee.setFirstName(TnCompUtil.nullCheck(object[3]));
				employee.setLastName(TnCompUtil.nullCheck(object[4]));
				if (object[5] != null) {
					claim.setLastUpdateDate((Date) object[5]);
					//setClaimExpirationStatus(claim);
				}
				claim.setEmployeeFirstName(TnCompUtil.nullCheck(object[3]));
				claim.setEmployeeLastName(TnCompUtil.nullCheck(object[4]));
				claim.setEmployee(employee);
				claim.setDocketStatusCode(TnCompUtil.nullCheck(object[6]));
				claim.setMostStatusCode(TnCompUtil.nullCheck(object[7]));
				claim.setMostStatusDesc(TnCompUtil.nullCheck(object[8]));
				claim.setTcStatusCode(TnCompUtil.nullCheck(object[9]));
				claim.setTcStatusDesc(TnCompUtil.nullCheck(object[10]));
				if(object[11]!=null){
		    		claim.setPbdRecDate(format.format((Date)object[11]));
				}
				if(object[12]!=null){
		    		claim.setDcnRecDate(format.format((Date)object[12]));
				}	if(object[13]!=null){
		    			claim.setDateFirstAppealReceived(format.format((Date)object[13]));
				}
				claim.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[14]));
				claim.setTrialCtAssignedJudgeName(TnCompUtil.nullCheck(object[15]));
				claim.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName() +" " +TnCompUtil.nullCheck(object[16]));
				
				if(object[17]!=null){
					claim.setLatestEventDate(format.format((Date)object[17]));
				}
				claim.setLatestEventDescription(TnCompUtil.nullCheck(object[18]));
				claim.setMediator(TnCompUtil.nullCheck(object[19]));
				claim.setMediatorName(TnCompUtil.nullCheck(object[20]));
				claim.setMediatorName(claim.getMediatorName() +" " +TnCompUtil.nullCheck(object[21]));
				
				claimsList.add(claim);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimsList => Unable to fetch claims: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimsList;
	}

	@Override
	public List<Claim> getAllClaimsListForEmailScheduler() throws ApplicationException {
		List<Claim> claimsList = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimsList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.DCKT_NBR, "
					+ "SD.STA_DESC AS DOCKETSTATUS, E.FRST_NME, E.LAST_NME, C.LAST_UPDT_DTE, C.DCKT_STA_CDE, C.MOST_STA_CDE, SM.STA_DESC AS MOSTSTATUS, C.TRIAL_STA_CDE, ST.STA_DESC AS TRIALSTATUS, C.PBD_RCV_DTE, C.DCN_RCV_DTE, C.DTE_FRST_APPL_RCV, C.TRIAL_CT_ASGN_JUD,U.FRST_NME AS TCJUDGEFIRSTNAME,U.LAST_NME AS TCJUDGELASTNAME, SUMM.EVNT_DTE, SUMM.EVNT_DESC, C.MED, U2.FRST_NME AS MEDFIRSTNAME,U2.LAST_NME AS MEDLASTNAME    FROM TNC_CT_CLM_MSTR C "
					+ " LEFT OUTER JOIN TNC_CT_EMPL_MSTR E ON E.EMPL_ID=C.EMPL_ID "
					+ " LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR SD ON SD.STA_CDE=C.DCKT_STA_CDE "
					+ " LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR SM ON SM.STA_CDE=C.MOST_STA_CDE "
					+ " LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR ST ON ST.STA_CDE=C.TRIAL_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U ON U.USER_ID=C.TRIAL_CT_ASGN_JUD "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U2 ON U2.USER_ID=C.MED "
					+ "LEFT OUTER JOIN TNC_MAIN_CLM_SUMM_MSTR SUMM ON C.CLM_ID = SUMM.CLM_ID  "
					+ "  AND SUMM.CLM_SUMM_ID = (SELECT MAX(SUMM2.CLM_SUMM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR SUMM2 WHERE C.CLM_ID=SUMM2.CLM_ID GROUP BY C.CLM_ID) ");

			sbQuery.append(" WHERE ");	
			sbQuery.append(" C.DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL AND  C.DCKT_STA_CDE IS NOT NULL ");
					

			//sbQuery.append(" WHERE C.DCKT_STA_CDE = ANY ('ABIP')");	
		/*	if (status != null && status.trim().length() > 0) {
				//sbQuery.append(" WHERE C.DOCKET_STA_ID >= " + status);
				if(status.equals("1")){
					//sbQuery.append(" WHERE C.DCKT_STA_CDE = ANY ('DP1IP','DP1SO','DIP','DAIIP','DAIS','DCBS','DKTC')");	
					sbQuery.append(" WHERE C.DCKT_STA_CDE IS NOT NULL");
				}else{
					sbQuery.append(" WHERE C.DCKT_STA_CDE = ANY ('DRV','DS','TCDR','AR','ARS','ARAB','ARSC','ARR','ADR','TCADR','TCJA','TCIP','SCHD','RSCHD','ABIP')");	
				}
			}*/
			claimsList = new ArrayList<Claim>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				Claim claim = new Claim();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claim.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				claim.setDocketNo(TnCompUtil.nullCheck(object[1]));
				claim.setDocketStatusDesc(TnCompUtil.nullCheck(object[2]));
				Employee employee = new Employee();
				employee.setFirstName(TnCompUtil.nullCheck(object[3]));
				employee.setLastName(TnCompUtil.nullCheck(object[4]));
				if (object[5] != null) {
					claim.setLastUpdateDate((Date) object[5]);
					//setClaimExpirationStatus(claim);
				}
				claim.setEmployeeFirstName(TnCompUtil.nullCheck(object[3]));
				claim.setEmployeeLastName(TnCompUtil.nullCheck(object[4]));
				claim.setEmployee(employee);
				claim.setDocketStatusCode(TnCompUtil.nullCheck(object[6]));
				claim.setMostStatusCode(TnCompUtil.nullCheck(object[7]));
				claim.setMostStatusDesc(TnCompUtil.nullCheck(object[8]));
				claim.setTcStatusCode(TnCompUtil.nullCheck(object[9]));
				claim.setTcStatusDesc(TnCompUtil.nullCheck(object[10]));
				if(object[11]!=null){
		    		claim.setPbdRecDate(format.format((Date)object[11]));
				}
				if(object[12]!=null){
		    		claim.setDcnRecDate(format.format((Date)object[12]));
				}	if(object[13]!=null){
		    			claim.setDateFirstAppealReceived(format.format((Date)object[13]));
				}
				claim.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[14]));
				claim.setTrialCtAssignedJudgeName(TnCompUtil.nullCheck(object[15]));
				claim.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName() +" " +TnCompUtil.nullCheck(object[16]));
				
				if(object[17]!=null){
					claim.setLatestEventDate(format.format((Date)object[17]));
				}
				claim.setLatestEventDescription(TnCompUtil.nullCheck(object[18]));
				
				claim.setMediator(TnCompUtil.nullCheck(object[19]));
				claim.setMediatorName(TnCompUtil.nullCheck(object[20]));
				claim.setMediatorName(claim.getMediatorName() +" " +TnCompUtil.nullCheck(object[21]));
				
				claimsList.add(claim);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getAllClaimsListForEmailScheduler => Unable to fetch claims: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimsList;
	}

	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Claim> getClaimsListForUser(String userId, String status, String statusType) throws ApplicationException {
		List<Claim> claimsList = null;
		Session newSession = null;
		boolean isMostUser = false;
		boolean isMostJudge = false;
		boolean isTCJudgeUser = false;
		boolean isTCJudgeLAUser = false;
		boolean isMostSupervisor = false;
		boolean isMostDirector = false;
	
	
		
		try {
			log.info("ClaimsDaoImpl::getClaimsListForUser - " + userId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.DCKT_NBR,  "
					+ "S.STA_DESC AS DOCKETSTATUS,E.FRST_NME,E.LAST_NME, C.LAST_UPDT_DTE,C.DCKT_STA_CDE,C.MOST_STA_CDE,S1.STA_DESC AS MOSTSTATUS, C.TRIAL_STA_CDE, S2.STA_DESC AS TRIALSTATUS, C.PBD_RCV_DTE, C.DCN_RCV_DTE, C.DTE_FRST_APPL_RCV, C.TRIAL_CT_ASGN_JUD,U.FRST_NME AS TCJUDGEFIRSTNAME,U.LAST_NME AS TCJUDGELASTNAME, SUMM.EVNT_DTE, SUMM.EVNT_DESC , C.MED, U2.FRST_NME AS MEDFIRSTNAME,U2.LAST_NME AS MEDLASTNAME, C.DCN_SEND_OUT_DTE  FROM TNC_CT_CLM_MSTR C "
					+ "LEFT OUTER JOIN TNC_CT_EMPL_MSTR E ON E.EMPL_ID=C.EMPL_ID "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S ON S.STA_CDE=C.DCKT_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S1 ON S1.STA_CDE=C.MOST_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S2 ON S2.STA_CDE=C.TRIAL_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U ON U.USER_ID=C.TRIAL_CT_ASGN_JUD "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U2 ON U2.USER_ID=C.MED "
					+ "LEFT OUTER JOIN TNC_MAIN_CLM_SUMM_MSTR SUMM ON C.CLM_ID = SUMM.CLM_ID  "
					+ "  AND SUMM.CLM_SUMM_ID = (SELECT MAX(SUMM2.CLM_SUMM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR SUMM2 WHERE C.CLM_ID=SUMM2.CLM_ID GROUP BY C.CLM_ID) "
					+ " WHERE ");
			if (status != null && status.trim().length() > 0) {
				String module = "";
				String query = "";
				 module = getModule(status, statusType);
				if(statusType.equalsIgnoreCase("REOP") || status.equalsIgnoreCase("REOP")){
					module = "Courts";
				}
				String role = userDao.getAssignedRole(userId, module);
				if(checkMostUser(module, role)){
					isMostUser = true;
					query = "( C.CRTE_BY = :userId OR C.MED = :userId) AND ";
				} else if(checkMostSupervisor(module, role)){
					isMostSupervisor = true;
					query = "(( C.CRTE_BY IN ((SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = :userId) UNION (SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = :userId)))  OR (C.MED IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = :userId))) AND ";
				} else if(checkMostDirector(module, role)){
					isMostDirector = true;
					query = "(( C.CRTE_BY IN ((SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = :userId)) UNION (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = :userId) UNION (SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = :userId)))  OR C.MED IN ( (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = :userId)))) AND ";
				} else if(checkMostSearchViewUser(module,role)){
					query = "  ";
				
				} else if(checkMostJudgeUser(module, role)){
					isMostJudge = true;
					query = "  (C.TRIAL_CT_ASGN_JUD = :userId   OR C.APPL_CT_ASGN_JUD = :userId)) AND ";
				} else if(checkTCJudgeUser(module, role)){

					isTCJudgeUser = true;
					query = " ((( C.TRIAL_CT_ASGN_JUD = :userId) AND C.DCKT_STA_CDE != 'REOP' ) "
							+ " OR ( ( C.TRIAL_CT_RE_ASGN_JUD = :userId) AND C.DCKT_STA_CDE = 'REOP' )) "
							+ " AND ";
				} else if(checkTCJudgeLAUser(module, role)){
					isTCJudgeLAUser = true;


					query = " (( C.TRIAL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID = :userId AND MDUL_ID = 3) AND C.DCKT_STA_CDE != 'REOP' ) "
							+ " OR ( C.TRIAL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID = :userId AND MDUL_ID = 3) AND C.DCKT_STA_CDE = 'REOP' ) ) "
							+ " AND ";
				}else{
					query = "  ";
				}
				sbQuery.append(query);
				if(status.equals("1")){
					
					//sbQuery.append(" C.CRTE_BY = :userId and C.DCKT_STA_CDE IS NOT NULL");
					sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL AND C.DCKT_STA_CDE != 'DKTC'");
				}else if(status.equals("2")){
					//sbQuery.append("  C.DCKT_STA_CDE = ANY ('DRV','DS','TCDR','AR','ARS','ARAB','ARSC','ARR','ADR','TCADR','TCJA','TCIP','SCHD','RSCHD','ABIP')");	
					sbQuery.append("   C.DCKT_STA_CDE = ANY ('DRV','DS','TCDR','AR','ARS','ARAB','ARSC','ARR','ADR','TCADR','TCJA','TCIP','SCHD','RSCHD','ABIP','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL ");
				}else if(status.equals("3")){
					//sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP')");	
					sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL  AND  C.DTE_FRST_APPL_RCV IS NOT NULL");		
				}else if(status.equals("4")){
					sbQuery.append("  C.DCKT_STA_CDE = 'REOP'");		
				}else{
					if(StringUtils.isNotEmpty(statusType)){
						if(statusType.equalsIgnoreCase("Most")){
							//sbQuery.append(" C.CRTE_BY = :userId and  C.MOST_STA_CDE = '"+status +"'");
							sbQuery.append("   C.MOST_STA_CDE = '"+status +"'");
						}else if(statusType.equalsIgnoreCase("Trial")){
							if(status.equals("SCHD")){
								sbQuery.append(" C.DCKT_STA_CDE IN ('TCIP','ABIP','REOP') AND C.CLM_ID IN "
							+ "(select (CLM_ID) from TNC_CT_SCHD_MSTR where TRUNC(STRT_TME) = TRUNC(sysdate)) AND C.TRIAL_CT_ASGN_JUD IN (( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID = '"+userId+"' AND MDUL_ID = 3) UNION ((SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = '"+userId+"'))) ");
							}  else if(status.equalsIgnoreCase("SCNP")) {
								List<AdminDaysEntity> adminDays = userDao.getAdminDaysList();
								int showCauseAdminDays =0;
								for(AdminDaysEntity admD : adminDays){
									if(admD.getAdminDaysName().equalsIgnoreCase("Show Cause Period")){
										showCauseAdminDays = admD.getAdminDaysCount().intValue();
										break;
									}
								}
								String courtRole = userDao.getAssignedRole(userId, "Courts");
								/*sbQuery.append(" C.TRIAL_STA_CDE = 'TCJA' AND ");*/
										/*if(courtRole.equalsIgnoreCase("TC JUDGE")){
											sbQuery.append( " C.TRIAL_CT_ASGN_JUD = '"+userId+"' ");
										} else {
											sbQuery.append( " C.TRIAL_CT_ASGN_JUD  =  "
													+ "(select MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR where MDUL_ID = 3 and USER_ID = '"+userId+"') ");

										}*/
										sbQuery.append("   C.DCKT_STA_CDE IS NOT NULL AND C.DCKT_STA_CDE != 'DKTC'  AND (C.DCN_RCV_DTE+"+showCauseAdminDays+") < (sysdate) AND C.CLM_ID  NOT IN (SELECT UNIQUE CLM_ID FROM TNC_CT_SCHD_MSTR WHERE HEAR_TYP_ID IN (2,3,6,7,10)) ");
								
							} else {
							//sbQuery.append("  C.TRIAL_STA_CDE = '"+status +"'");
							sbQuery.append("  C.TRIAL_STA_CDE = '"+status +"' AND C.DCKT_STA_CDE IS NOT NULL AND C.DCKT_STA_CDE != 'DKTC'");
							}
						}else{
							//sbQuery.append(" C.CRTE_BY = :userId and  C.DCKT_STA_CDE = '"+status +"'");
							if(!status.equalsIgnoreCase("1")){
								sbQuery.append("   C.DCKT_STA_CDE = '"+status +"'");
							}
							
							status = "1";
						}
					}else{
						//sbQuery.append("  C.DCKT_STA_CDE = '"+status +"'");
						sbQuery.append("   C.DCKT_STA_CDE = '"+status +"'");
					}
					
				}
			
			}

			claimsList = new ArrayList<Claim>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query =  null;
			//if(status.equals("1") || (StringUtils.isNotEmpty(statusType) && statusType.equals("Most")) ){
			if(isMostUser || isMostSupervisor || isMostDirector || isMostJudge || isTCJudgeUser || isTCJudgeLAUser) {
				query = newSession.createSQLQuery(sbQuery.toString())
						.setString("userId", userId);
			}else{
				query = newSession.createSQLQuery(sbQuery.toString());
				
			}
			
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				Claim claim = new Claim();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claim.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				claim.setDocketNo(TnCompUtil.nullCheck(object[1]));
			
				
				claim.setDocketStatusDesc(TnCompUtil.nullCheck(object[2]));
				Employee employee = new Employee();
				employee.setFirstName(TnCompUtil.nullCheck(object[3]));
				employee.setLastName(TnCompUtil.nullCheck(object[4]));
				if (object[5] != null) {
					claim.setLastUpdateDate((Date) object[5]);
					//setClaimExpirationStatus(claim);
				}
				claim.setEmployeeFirstName(TnCompUtil.nullCheck(object[3]));
				claim.setEmployeeLastName(TnCompUtil.nullCheck(object[4]));
				claim.setEmployee(employee);
				claim.setDocketStatusCode(TnCompUtil.nullCheck(object[6]));
				claim.setMostStatusCode(TnCompUtil.nullCheck(object[7]));
				claim.setMostStatusDesc(TnCompUtil.nullCheck(object[8]));
				claim.setTcStatusCode(TnCompUtil.nullCheck(object[9]));
				claim.setTcStatusDesc(TnCompUtil.nullCheck(object[10]));
				if(object[11]!=null){
		    		claim.setPbdRecDate(format.format((Date)object[11]));
				}
				if(object[12]!=null){
		    		claim.setDcnRecDate(format.format((Date)object[12]));
				}
				if(object[13]!=null){
		    		claim.setDateFirstAppealReceived(format.format((Date)object[13]));
				}
				claim.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[14]));
				claim.setTrialCtAssignedJudgeName(TnCompUtil.nullCheck(object[15]));
				claim.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName() +" " +TnCompUtil.nullCheck(object[16]));
				
				if(object[17]!=null){
					claim.setLatestEventDate(format.format((Date)object[17]));
				}
				claim.setLatestEventDescription(TnCompUtil.nullCheck(object[18]));
				claim.setMediator(TnCompUtil.nullCheck(object[19]));
				claim.setMediatorName(TnCompUtil.nullCheck(object[20]));
				claim.setMediatorName(claim.getMediatorName() +" " +TnCompUtil.nullCheck(object[21]));
				
				if(object[22]!=null){
		    		claim.setDcnSentOutDate(format.format((Date)object[22]));
				}
				claimsList.add(claim);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimsListForUser => Unable to fetch claims: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimsList;
	}

	private boolean checkMostUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("MOST-DCN") && StringUtils.isNotBlank(role) && (role.equals("Mediator") || role.equals("Staff"));
	}
	
	private boolean checkMostSupervisor(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("MOST-DCN") && StringUtils.isNotBlank(role) && role.equals("Supervisor");
	}
	
	private boolean checkMostDirector(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("MOST-DCN") && StringUtils.isNotBlank(role) && role.equals("Director");
	}
	
	private boolean checkTCJudgeUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Courts") && StringUtils.isNotBlank(role) && role.equals("TC Judge");
	}
	
	private boolean checkMostJudgeUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Most-DCN") && StringUtils.isNotBlank(role) && role.equals("Judge");
	}
	
	private boolean checkMostSearchViewUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Most-DCN") && StringUtils.isNotBlank(role) && role.equals("Search and View");
	}
	
	private boolean checkTCJudgeLAUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Courts") && StringUtils.isNotBlank(role) &&  role.equals("Legal Assistant");
	}
	
	private boolean checkABJudgeUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Appeals") && StringUtils.isNotBlank(role) && role.equals("AB Judge");
	}
	
	private boolean checkABJudgeLAUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Appeals") && StringUtils.isNotBlank(role) &&  role.equals("Legal Assistant");
	}
	
	

	private String getModule(String status, String statusType) {
		String module = "";
		if(status.equals("1") || (StringUtils.isNotEmpty(statusType) && (statusType.equalsIgnoreCase("Most") || statusType.equals("Docket")))){
			module = "MOST-DCN";
		}else if(status.equals("2")|| (StringUtils.isNotEmpty(statusType) && (statusType.equalsIgnoreCase("Trial"))) ){
			module = "Courts";
		}else if(status.equals("3")){
			module = "Appeals";
		}else if(status.equals("4")){
			module = "Docket";
		}
		return module;
	}
	
/*
	public boolean checkIfClaimExists(ClaimEntity claimEntity) throws ApplicationException {
		Session newSession= null;
		
			List<ClaimEntity> claimList = null;
			newSession=getSession();
			claimList = (List<ClaimEntity>) newSession.createCriteria(ClaimEntity.class)
					.add(Restrictions.eq("docketNo", claimEntity.getDocketNo()))					
					.list();
			
		
		return false;
	}*/
	
	
	public ClaimEntity createOrUpdateClaim(ClaimEntity claimEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::createOrUpdateClaimMain => ClaimEntity data=" + claimEntity.toString());
			Date newDate = new Date();
			//claimEntity.setCreateDate(newDate);
			newSession = getSession();
		
			newSession.beginTransaction();
			/*if (2 == claimEntity.getDocketStatusId() && (claimEntity.getPbdRecDate() == null)) {
				claimEntity.setPbdRecDate(newDate);
			}*/

			if ("New".equalsIgnoreCase(claimEntity.getAction())) {
				/*if(checkIfClaimExists(claimEntity)){
					log.error("ClaimsDaoImpl::createOrUpdateClaimMain => Claim with same docket id already exists: ");
					throw new ApplicationException("Claim with same docket id already exists");
				}*/
				claimEntity.setCreateDate(newDate);
				claimEntity.setLastUpdateDate(newDate);
			} else {
				claimEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(claimEntity);
			//saveNotificationEntity(claimEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createOrUpdateClaimMain => Unable to create/update claim: " + ex);
			throw new ApplicationException(messageUtil.message("crt.claim.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimEntity;
	}

	private void saveNotificationEntity(ClaimEntity claimEntity) throws ApplicationException {
		NotificationEntity notificationEntity = new NotificationEntity();
		notificationEntity.setClaimId(claimEntity.getClaimId());
		notificationEntity.setCreateBy(claimEntity.getLastUpdateBy());
		notificationEntity.setLastUpdateBy(claimEntity.getLastUpdateBy());
		notificationEntity.setUserId(claimEntity.getLastUpdateBy());
		notificationEntity.setCreateDate(new Date());
		notificationEntity.setNotificationType(NOTE_TYPE_USR);
	/*	if (2 == claimEntity.getDocketStatusId()) {
			notificationEntity.setDescription(NOTE_CLAIM_SUB);
		} else if (3 == claimEntity.getDocketStatusId()) {
			notificationEntity.setDescription(NOTE_CLAIM_AUCK);
		} else if (4 == claimEntity.getDocketStatusId()) {
			notificationEntity.setDescription(NOTE_CLAIM_JUD);
		}

		if (claimEntity.getDocketStatusId() >= 2) {
			createOrUpdateNotification(notificationEntity);
		}*/
	}

	public NotificationEntity createOrUpdateNotification(NotificationEntity notificationEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("CourtDaoImpl::createOrUpdateSchedule => notificationEntity data=" + notificationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(notificationEntity.getAction())) {
				notificationEntity.setCreateDate(newDate);
				notificationEntity.setLastUpdateDate(newDate);
			} else {
				notificationEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(notificationEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CourtDaoImpl::createOrUpdateSchedule => Unable to create/update notification: " + ex);
			throw new ApplicationException(messageUtil.message("crt.notification.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return notificationEntity;
	}
	
	public ClaimInjuryEntity createOrUpdateClaimInjury(ClaimInjuryEntity claimInjuryEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::createOrUpdateClaimInjury => ClaimInjuryEntity data=" + claimInjuryEntity.toString());
			Date newDate = new Date();
			claimInjuryEntity.setCreateDate(newDate);
			newSession = getSession();
			
			newSession.beginTransaction();
			
			if(claimInjuryEntity.getLastUpdateDate() ==null)
				claimInjuryEntity.setLastUpdateDate(newDate);
			
			newSession.saveOrUpdate(claimInjuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createOrUpdateClaimInjury => Unable to create/update Claim Injury: " + ex);
			throw new ApplicationException(messageUtil.message("crt.claiminjury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimInjuryEntity;
	}

	@SuppressWarnings("unchecked")
	public EmployeeEntity createOrUpdateEmployee(EmployeeEntity employeeEntity) throws ApplicationException {
		Session newSession = null;
		EmployeeEntity empEntity = null;
		if(null != employeeEntity.getEmployeeId()){
			try {
				log.info("ClaimsDaoImpl::createOrUpdateEmployer => employeeid: " + employeeEntity.getEmployeeId());
				newSession = getSession();
				newSession.beginTransaction();

				List<EmployeeEntity> eList = (List<EmployeeEntity>) newSession.createCriteria(EmployeeEntity.class)
						.add(Restrictions.eq("employeeId", employeeEntity.getEmployeeId())).list();

				if (eList != null && eList.size() > 0) {
					empEntity = eList.get(0);
				} 

				newSession.getTransaction().commit();
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::createOrUpdateEmployer => Unable to fetch employer: " + ex);
				throw new ApplicationException("Error while save/update Employee", ex);
			} finally {
				closeSession(newSession);
			}
			}
		if(null == empEntity){
			employeeEntity.setEmployeeId(null);
			employeeEntity.setAction("New");
		}else{
			employeeEntity.setAction("Update");
		}
		try {
			log.info("ClaimsDaoImpl::createOrUpdateEmployee => EmployeeEntity data=" + employeeEntity.toString());
			Date newDate = new Date();
			//employeeEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employeeEntity.getAction())) {
				employeeEntity.setCreateDate(newDate);
				employeeEntity.setLastUpdateDate(newDate);
			} else {
				if(null != empEntity) {
					employeeEntity.setCreateDate(empEntity.getCreateDate());
				}
				employeeEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(employeeEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createOrUpdateEmployee => Unable to create/update employee: " + ex);
			throw new ApplicationException("Error while save/update Employee", ex);
		} finally {
			closeSession(newSession);
		}
		return employeeEntity;
	}

	public EmployerEntity createOrUpdateEmployer(EmployerEntity employerEntity) throws ApplicationException {
		Session newSession = null;
		EmployerEntity empEntity = null;
		if(null != employerEntity.getEmployerId()){
			try {
				log.info("ClaimsDaoImpl::createOrUpdateEmployer => employerid: " + employerEntity.getEmployerId());
				newSession = getSession();
			
				newSession.beginTransaction();
				List<EmployerEntity> eList = (List<EmployerEntity>) newSession.createCriteria(EmployerEntity.class)
						.add(Restrictions.eq("employerId", employerEntity.getEmployerId())).list();

				if (eList != null && eList.size() > 0) {
					empEntity = eList.get(0);
				} 
				newSession.getTransaction().commit();
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::createOrUpdateEmployer => Unable to fetch employer: " + ex);
				throw new ApplicationException("Error while save/update Employer", ex);
			} finally {
				closeSession(newSession);
			}
			}
		if(null == empEntity){
			employerEntity.setEmployerId(null);
			employerEntity.setAction("New");
		}else{
			employerEntity.setAction("Update");
		}
		try {
			log.info("ClaimsDaoImpl::createOrUpdateEmployer => employerEntity data=" + employerEntity.toString());
			Date newDate = new Date();
			//employerEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employerEntity.getAction())) {
				employerEntity.setCreateDate(newDate);
				employerEntity.setLastUpdateDate(newDate);
			} else {
				if(null != empEntity) {
					employerEntity.setCreateDate(empEntity.getCreateDate());
				}
				employerEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(employerEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createOrUpdateEmployer => Unable to create/update employer: " + ex);
			throw new ApplicationException("Error while save/update Employer", ex);
		} finally {
			closeSession(newSession);
		}
		return employerEntity;
	}

	public AttorneyEntity createOrUpdateAttorney(AttorneyEntity attorneyEntity) throws ApplicationException {
		Session newSession = null;
		AttorneyEntity attEntity = null;
		if(null != attorneyEntity.getAttorneyId()){
		try {
			log.info("ClaimsDaoImpl::getAttorney => attorneyId: " + attorneyEntity.getAttorneyId());
			newSession = getSession();
			newSession.beginTransaction();
			List<AttorneyEntity> attorneyList = (List<AttorneyEntity>) newSession.createCriteria(AttorneyEntity.class)
					.add(Restrictions.eq("attorneyId", attorneyEntity.getAttorneyId())).list();

			if (attorneyList != null && attorneyList.size() > 0) {
				attEntity = attorneyList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getAttorney => Unable to fetch attorney: " + ex);
			throw new ApplicationException("Error while save/update Attorney", ex);
		} finally {
			closeSession(newSession);
		}
		}
		if(null == attEntity){
			attorneyEntity.setAttorneyId(null);
			attorneyEntity.setAction("New");
		}else{
			attorneyEntity.setAction("Update");
		}
		try {
			log.info("ClaimsDaoImpl::createOrUpdateAttorney => AttorneyEntity data=" + attorneyEntity.toString());
			Date newDate = new Date();
			
			//attorneyEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(attorneyEntity.getAction())) {
				attorneyEntity.setCreateDate(newDate);
				attorneyEntity.setLastUpdateDate(newDate);
			} else {
				if(null != attEntity) {
					attorneyEntity.setCreateDate(attEntity.getCreateDate());
				}
				attorneyEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(attorneyEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createOrUpdateAttorney => Unable to create/update Attorney: " + ex);
			throw new ApplicationException("Error while save/update Attorney", ex);
		} finally {
			closeSession(newSession);
		}
		return attorneyEntity;
	}

	public InsuranceEntity createOrUpdateInsurance(InsuranceEntity insuranceEntity) throws ApplicationException {
		Session newSession = null;
		InsuranceEntity iEntity = null;
		if(null != insuranceEntity.getInsuranceId()){
			try {
				log.info("ClaimsDaoImpl::createOrUpdateInsurance => insuranceId: " + insuranceEntity.getInsuranceId());
				newSession = getSession();
				newSession.beginTransaction();
				List<InsuranceEntity> iList = (List<InsuranceEntity>) newSession.createCriteria(InsuranceEntity.class)
						.add(Restrictions.eq("insuranceId", insuranceEntity.getInsuranceId())).list();

				if (iList != null && iList.size() > 0) {
					iEntity = iList.get(0);
				} 
				newSession.getTransaction().commit();
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::createOrUpdateEmployer => Unable to fetch insurance: " + ex);
				throw new ApplicationException("Error while save/update Insurance Carrier", ex);
			} finally {
				closeSession(newSession);
			}
			}
		if(null == iEntity){
			insuranceEntity.setInsuranceId(null);
			insuranceEntity.setAction("New");
		}else{
			insuranceEntity.setAction("Update");
		}
		try {
			log.info("ClaimsDaoImpl::createOrUpdateInsurance => InsuranceEntity data=" + insuranceEntity.toString());
			Date newDate = new Date();
			//insuranceEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(insuranceEntity.getAction())) {
				insuranceEntity.setCreateDate(newDate);
				insuranceEntity.setLastUpdateDate(newDate);
			} else {
				if(null != iEntity) {
					insuranceEntity.setCreateDate(iEntity.getCreateDate());
				}
				insuranceEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(insuranceEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createOrUpdateInsurance => Unable to create/update Insurance: " + ex);
			throw new ApplicationException("Error while save/update Insurance Carrier", ex);
		} finally {
			closeSession(newSession);
		}
		return insuranceEntity;
	}

	@SuppressWarnings("unchecked")
	public ClaimEntity getClaim(String claimId) throws ApplicationException {
		ClaimEntity claimEntity = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaim => claimId: " + claimId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ClaimEntity> claimList = (List<ClaimEntity>) newSession.createCriteria(ClaimEntity.class)
					.add(Restrictions.eq("claimId", new Long(claimId))).list();

			if (claimList != null && claimList.size() > 0) {
				claimEntity = claimList.get(0);
				//System.out.println("Entity=" + claimEntity.toString());
			} else {
				throw new ApplicationException(messageUtil.message("crt.claim.not.exist"));
			}
			newSession.getTransaction().commit();
			} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaim => Unable to fetch claim: " + ex);
			throw new ApplicationException("Error while fetch Claim", ex);
		} finally {
			closeSession(newSession);
		}
		return claimEntity;
	}

	@Override
	@SuppressWarnings("unchecked")
	public Long getClaimFromDocketNo(String docketNo) throws ApplicationException {
		ClaimEntity claimEntity = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimFromDocketNo => claimId: " + docketNo);
			newSession = getSession();
			newSession.beginTransaction();
			List<ClaimEntity> claimList = (List<ClaimEntity>) newSession.createCriteria(ClaimEntity.class)
					.add(Restrictions.eq("docketNo", docketNo))
					.add(Restrictions.ne("docketStatusCode", "DKTC")).list();
			newSession.getTransaction().commit();

			if (claimList != null && claimList.size() > 0) {
				claimEntity = claimList.get(0);
				//System.out.println("Entity=" + claimEntity.toString());
			} else {
				//throw new ApplicationException(messageUtil.message("crt.claim.not.exist"));
				throw new ApplicationException(messageUtil.message("ext.claim.not.exist"));
			}
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimFromDocketNo => error retrieving claim: " + ex);
			throw new ApplicationException(messageUtil.message("ext.claim.not.exist"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimEntity.getClaimId();
	}
	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<ClaimEntity> getClaimsFromDocketNoPbdDate(String docketNo, String pbdRecDate) throws ApplicationException {
		//ClaimEntity claimEntity = null;
		Session newSession = null;
		List<ClaimEntity> claimList = null;
		try {
			Date pbdDate = format.parse(pbdRecDate);
			Date pbdMaxDate = new Date(pbdDate.getTime() + TimeUnit.DAYS.toMillis(1));
			log.info("ClaimsDaoImpl::getClaimFromDocketNoPbdDate => docketNo: " + docketNo + " pbdRecDate: " + pbdRecDate);
			newSession = getSession();
			newSession.beginTransaction();
			claimList = (List<ClaimEntity>) newSession.createCriteria(ClaimEntity.class)
					.add(Restrictions.eq("docketNo", docketNo))
					.add(Restrictions.and((Restrictions.ge("pbdRecDate", pbdDate)),(Restrictions.lt("pbdRecDate", pbdMaxDate))))
					.list();
			newSession.getTransaction().commit();

			//if (claimList != null && claimList.size() > 0) {
				//claimEntity = claimList.get(0);
				//System.out.println("Entity=" + claimEntity.toString());
			//} else {
				//throw new ApplicationException(messageUtil.message("crt.claim.not.exist"));
				//throw new ApplicationException(messageUtil.message("claim.not.exist"));
			//}
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimFromDocketNoPbdDate => error retrieving claim: " + ex);
			throw new ApplicationException(messageUtil.message("claim.not.exist"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimList;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public Long getAllClaimsFromDocketNo(String docketNo) throws ApplicationException {
		ClaimEntity claimEntity = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getAllClaimsFromDocketNo => claimId: " + docketNo);
			newSession = getSession();
			newSession.beginTransaction();
			List<ClaimEntity> claimList = (List<ClaimEntity>) newSession.createCriteria(ClaimEntity.class)
					.add(Restrictions.eq("docketNo", docketNo)).list();
			newSession.getTransaction().commit();

			if (claimList != null && claimList.size() > 0) {
				claimEntity = claimList.get(0);
				//System.out.println("Entity=" + claimEntity.toString());
			} else {
				//throw new ApplicationException(messageUtil.message("crt.claim.not.exist"));
				throw new ApplicationException(messageUtil.message("ext.claim.not.exist"));
			}
			} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getAllClaimsFromDocketNo => error retrieving claim: " + docketNo + " " + ex);
			throw new ApplicationException(messageUtil.message("ext.claim.not.exist"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimEntity.getClaimId();
	}

	@SuppressWarnings("unchecked")
	public EmployeeEntity getEmployee(Long employeeId) throws ApplicationException {
		EmployeeEntity employeeEntity = null;
		Session newSession = null;
		Session newWCSSession = null;
		try {
			log.info("ClaimsDaoImpl::getEmployee => employeeId: " + employeeId);
			newSession = getSession();
			newSession.beginTransaction();
			List<EmployeeEntity> employeeList = (List<EmployeeEntity>) newSession.createCriteria(EmployeeEntity.class)
					.add(Restrictions.eq("employeeId", employeeId)).list();

			if (employeeList != null && employeeList.size() > 0) {
				employeeEntity = employeeList.get(0);
				//System.out.println("employeeEntity=" + employeeEntity.toString());
			} /*else {
				throw new ApplicationException(messageUtil.message("crt.employee.not.exist"));
			}*/
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getEmployee => Unable to fetch employee: " + ex);
			throw new ApplicationException("Error while fetch Employee", ex);
		} finally {
			closeSession(newSession);
		}
		
		if(null == employeeEntity){
			try {
				
				newWCSSession = getWCSSession();
				newWCSSession.beginTransaction();
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT CLMNT.CLMNT_ID AS CLMNT_ID,CLMNT.CLMNT_FRST_NME AS CLMNT_FRST_NME, ");
				sbQuery.append("CLMNT.CLMNT_LAST_NME AS CLMNT_LAST_NME, CLMNT.CLMNT_SSN AS CLMNT_SSN,CLMNT.CLMNT_ADDR1 AS CLMNT_ADDR1, ");
				sbQuery.append("CLMNT.CLMNT_CTY AS CLMNT_CTY, CLMNT.CLMNT_ST_CDE AS CLMNT_ST_CDE, ");
				sbQuery.append("CLMNT.CLMNT_ZIP1 AS CLMNT_ZIP1, CLMNT.CLMNT_CNTY AS CLMNT_CNTY, CLMNT.CLMNT_DOB AS CLMNT_DOB, CLMNT.CLMNT_PHNE AS CLMNT_PHNE, ");
				sbQuery.append("CLMNT.CLMNT_MID_INIT AS CLMNT_MID_INIT, CLMNT.CLMNT_ADDR2 AS CLMNT_ADDR2, CLMNT.CLMNT_ZIP2 AS CLMNT_ZIP2 ");
			
		 		sbQuery.append("FROM WCS.WCM261 CLMNT ");
					
				sbQuery.append("WHERE CLMNT.CLMNT_ID  = " + employeeId);
				
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> employeeObjects = (List<Object[]>) query.list();
				String firstName = "";
				String middleInit = "";
				String lastName = "";
				
				List<EmployeeEntity> employeeList = new ArrayList<EmployeeEntity>();
				for (Object[] object : employeeObjects) {
					 employeeEntity = new EmployeeEntity();
					employeeEntity.setEmployeeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					
					
					if(!TnCompUtil.nullCheck(object[1]).equals("")){
						firstName = TnCompUtil.nullCheck(object[1]);
					}
					employeeEntity.setFirstName(firstName);
					
					
					if(!TnCompUtil.nullCheck(object[2]).equals("")){
						lastName = TnCompUtil.nullCheck(object[2]);
					}
					employeeEntity.setLastName(lastName);
					employeeEntity.setSsn(TnCompUtil.nullCheck(object[3]));
					employeeEntity.setAddress1(TnCompUtil.nullCheck(object[4]));
					employeeEntity.setAddress2(TnCompUtil.nullCheck(object[12]));
				
				
					employeeEntity.setCity(TnCompUtil.nullCheck(object[5]));
				
					employeeEntity.setState(TnCompUtil.nullCheck(object[6]));
					
					employeeEntity.setZip(TnCompUtil.nullCheck(object[7]));
					employeeEntity.setCounty(TnCompUtil.nullCheck(object[8]));
					employeeEntity.setDob((Date)object[9]);
					employeeEntity.setWorkPhoneNo(TnCompUtil.nullCheck(object[10]));
					if(!TnCompUtil.nullCheck(object[11]).equals("")){
						middleInit = TnCompUtil.nullCheck(object[11]);
					}
					employeeEntity.setZip2(TnCompUtil.nullCheck(object[13]));
					employeeEntity.setMiddleInit(middleInit);
					employeeList.add(employeeEntity);
				}
				newWCSSession.getTransaction().commit();
				if(CollectionUtils.isNotEmpty(employeeList)){
					employeeEntity = employeeList.get(0);
				}else {
					throw new ApplicationException(messageUtil.message("crt.employee.not.exist"));
				}
					
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getEmployee => Unable to fetch employee: " + ex);
				throw new ApplicationException("Error while fetch Employee", ex);
			} finally {
				closeSession(newWCSSession);
			}
		}
		return employeeEntity;
	}

	@SuppressWarnings("unchecked")
	public EmployerEntity getEmployer(String employerId) throws ApplicationException {
		EmployerEntity employerEntity = null;
		Session newSession = null;
		Session newWCSSession = null;
		try {
			log.info("ClaimsDaoImpl::getEmployer => employerId: " + employerId);
			newSession = getSession();
			newSession.beginTransaction();
			List<EmployerEntity> employerList = (List<EmployerEntity>) newSession.createCriteria(EmployerEntity.class)
					.add(Restrictions.eq("employerId", employerId)).list();
			newSession.getTransaction().commit();

			if (employerList != null && employerList.size() > 0) {
				employerEntity = employerList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("crt.employer.not.exist"));
			}
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getEmployer => Unable to fetch employer: " + ex);
			throw new ApplicationException("Error while fetch Employer", ex);
		} finally {
			closeSession(newSession);
		}
		
		/*if(null == employerEntity){
			try {
				
				newWCSSession = getWCSSession();
				
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT EMPR.EMPR_ID AS EMPR_ID,EMPR.EMPR_NME AS EMPR_NME, ");
				sbQuery.append("CLMNT.CLMNT_LAST_NME AS CLMNT_LAST_NME, CLMNT.CLMNT_SSN AS CLMNT_SSN,CLMNT.CLMNT_ADDR1 AS CLMNT_ADDR1, ");
				sbQuery.append("CLMNT.CLMNT_CTY AS CLMNT_CTY, CLMNT.CLMNT_ST_CDE AS CLMNT_ST_CDE, ");
				sbQuery.append("CLMNT.CLMNT_ZIP1 AS CLMNT_ZIP1, CLMNT.CLMNT_CNTY AS CLMNT_CNTY, CLMNT.CLMNT_DOB AS CLMNT_DOB, CLMNT.CLMNT_PHNE AS CLMNT_PHNE ");
			
		 		sbQuery.append("FROM WCS.WCM056 EMPR ");
		 		sbQuery.append("INNER JOIN WCS.WCM272 INJURY ON INJURY.EMPR_ID = EMPR.EMPR_ID ");
				sbQuery.append("INNER JOIN WCS.WCM057 EMPR_A ON RFATRANS.RFA_ID = RFA.RFA_ID ");
				sbQuery.append("WHERE EMPR.EMPR_ID  = " + employerId);
				sbQuery.append(" AND INJURY.ST_FILE_NBR  = " + claimEmployerDetail.getStateFileNumber());
				sbQuery.append("   AND INJURY.ST_FILE_YR  = " + claimEmployerDetail.getStateFileYr());
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> employeeObjects = (List<Object[]>) query.list();
				String firstName = "";
				String middleInit = "";
				String lastName = "";
				
				List<EmployeeEntity> employeeList = new ArrayList<EmployeeEntity>();
				for (Object[] object : employeeObjects) {
					 employeeEntity = new EmployeeEntity();
					employeeEntity.setEmployeeId(TnCompUtil.nullCheck(object[0]));
					
					
					if(!TnCompUtil.nullCheck(object[1]).equals("")){
						firstName = TnCompUtil.nullCheck(object[1]);
					}
					employeeEntity.setFirstName(firstName);
					
					
					if(!TnCompUtil.nullCheck(object[2]).equals("")){
						lastName = TnCompUtil.nullCheck(object[2]);
					}
					employeeEntity.setLastName(lastName);
					employeeEntity.setSsn(TnCompUtil.nullCheck(object[3]));
					employeeEntity.setAddress(TnCompUtil.nullCheck(object[4]));
				
					employeeEntity.setCity(TnCompUtil.nullCheck(object[5]));
				
					employeeEntity.setState(TnCompUtil.nullCheck(object[6]));
					
					employeeEntity.setZip(TnCompUtil.nullCheck(object[7]));
					employeeEntity.setCounty(TnCompUtil.nullCheck(object[8]));
					employeeEntity.setDob((Date)object[9]);
					employeeEntity.setPhoneNo(TnCompUtil.nullCheck(object[10]));
					employeeList.add(employeeEntity);
				}
				
				if(CollectionUtils.isNotEmpty(employeeList)){
					employeeEntity = employeeList.get(0);
				}else {
					throw new ApplicationException(messageUtil.message("crt.employee.not.exist"));
				}
					
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getEmployee => Unable to fetch employee: " + ex);
				throw new ApplicationException(messageUtil.message("crt.employee.fetch.error"), ex);
			} finally {
				closeSession(newWCSSession);
			}
		}*/
		return employerEntity;
	}

	@SuppressWarnings("unchecked")
	public AttorneyEntity getAttorney(Long attorneyId) throws ApplicationException {
		AttorneyEntity attorneyEntity = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getAttorney => attorneyId: " + attorneyId);
			newSession = getSession();
			newSession.beginTransaction();
			List<AttorneyEntity> attorneyList  = new ArrayList<AttorneyEntity> ();
				attorneyList = (List<AttorneyEntity>) newSession.createCriteria(AttorneyEntity.class)
						.add(Restrictions.eq("attorneyId", attorneyId)).list();

			if (attorneyList != null && attorneyList.size() > 0) {
				attorneyEntity = attorneyList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getAttorney => Unable to fetch attorney: " + ex);
			throw new ApplicationException(messageUtil.message("crt.attorney.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return attorneyEntity;
	}
	
	@SuppressWarnings("unchecked")
	public AttorneyEntity getAttorney(ClaimEmployerDetail claimEmployerDetail) throws ApplicationException {
		AttorneyEntity attorneyEntity = null;
		Session newSession = null;
		Session newWCSSession = null;
		try {
			log.info("ClaimsDaoImpl::getAttorney => attorneyId: " + claimEmployerDetail);
			newSession = getSession();
			newSession.beginTransaction();
			List<AttorneyEntity> attorneyList  = new ArrayList<AttorneyEntity> ();
			if(claimEmployerDetail.getIsUpdated().equalsIgnoreCase("Y")) {
				attorneyList = (List<AttorneyEntity>) newSession.createCriteria(AttorneyEntity.class)
						.add(Restrictions.eq("attorneyId", claimEmployerDetail.getAttorneyId())).list();

			}
			if (attorneyList != null && attorneyList.size() > 0) {
				attorneyEntity = attorneyList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getAttorney => Unable to fetch attorney: " + ex);
			throw new ApplicationException(messageUtil.message("crt.attorney.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		
		if(null == attorneyEntity){
			try {
				
				newWCSSession = getWCSSession();
				newWCSSession.beginTransaction();
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT ATTY.ATTY_ID AS ATTY_ID,ATTY.ATTY_NME AS ATTY_NME, ");
				sbQuery.append("ATTY.ATTY_ADDR1 AS ATTY_ADDR1, ATTY.ATTY_ADDR2 AS ATTY_ADDR2, ");
				sbQuery.append("ATTY.ATTY_CTY AS ATTY_CTY, ATTY.ATTY_ST AS ATTY_ST, ");
				sbQuery.append("ATTY.ATTY_ZIP1 AS ATTY_ZIP1, ATTY.ATTY_CNTY_CDE AS ATTY_CNTY_CDE,ATTY.LIC_NBR AS LIC_NBR,ATTY.ST_ATTY_IND AS ST_ATTY_IND,ATTY.ATTY_ZIP2 AS ATTY_ZIP2 ");
			
		 		sbQuery.append("FROM WCS.WCM264 ATTY ");
					
				sbQuery.append("WHERE ATTY.ATTY_ID  = " + claimEmployerDetail.getAttorneyId());
				
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> attorneyObjects = (List<Object[]>) query.list();
				
				
				List<AttorneyEntity> attorneyList = new ArrayList<AttorneyEntity>();
				for (Object[] object : attorneyObjects) {
					attorneyEntity = new AttorneyEntity();
					 attorneyEntity.setAttorneyId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					
					
					if(!TnCompUtil.nullCheck(object[1]).equals("")){
						
						attorneyEntity.setAttorneyName(TnCompUtil.nullCheck(object[1]));
					}
					attorneyEntity.setAddress1(TnCompUtil.nullCheck(object[2]));
					attorneyEntity.setAddress2(TnCompUtil.nullCheck(object[3]));
					attorneyEntity.setCity(TnCompUtil.nullCheck(object[4]));
					
					attorneyEntity.setState(TnCompUtil.nullCheck(object[5]));
					attorneyEntity.setZip(TnCompUtil.nullCheck(object[6]));
					
					
					
					attorneyEntity.setCounty(TnCompUtil.nullCheck(object[7]));
					attorneyEntity.setBpr(TnCompUtil.nullCheck(object[8]));
					if(TnCompUtil.nullCheck(object[9]).equals("1")){
						attorneyEntity.setStateAttorney(true);
					}else{
						attorneyEntity.setStateAttorney(false);
					}
					attorneyEntity.setZip2(TnCompUtil.nullCheck(object[9]));
					
					attorneyList.add(attorneyEntity);
				}
				newWCSSession.getTransaction().commit();
				
				if(CollectionUtils.isNotEmpty(attorneyList)){
					attorneyEntity = attorneyList.get(0);
				}else{
					attorneyEntity = new AttorneyEntity();
				}
					
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getEmployee => Unable to fetch employee: " + ex);
				throw new ApplicationException("Error while fetch Attorney", ex);
			} finally {
				closeSession(newWCSSession);
			}
		}
		return attorneyEntity;
	}

	@SuppressWarnings("unchecked")
	public InsuranceEntity getInsurance(String insuranceId) throws ApplicationException {
		InsuranceEntity insuranceEntity = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getInsurance => insuranceId: " + insuranceId);
			newSession = getSession();
			newSession.beginTransaction();
			List<InsuranceEntity> insuranceList = (List<InsuranceEntity>) newSession
					.createCriteria(InsuranceEntity.class).add(Restrictions.eq("insuranceId", insuranceId)).list();
			newSession.getTransaction().commit();

			if (insuranceList != null && insuranceList.size() > 0) {
				insuranceEntity = insuranceList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("crt.insurance.not.exist"));
			}
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getInsurance => Unable to fetch insurance: " + ex);
			throw new ApplicationException("Error while fetch Insurance Carrier", ex);
		} finally {
			closeSession(newSession);
		}
		return insuranceEntity;
	}
	
	public void saveDCNSentOutDate(Date dcnSentOutDate, Long claimId) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("update ClaimEntity set dcnSentOutDate = :dcnSentOutDate where claimId = :claimId");
			query.setParameter("dcnSentOutDate", dcnSentOutDate);
			query.setParameter("claimId", claimId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (HibernateException e) {
			log.error("Error while saving DCN sent out date", e);
			throw new ApplicationException("Error while save DCN SentOut Date", e);
		} finally {
			closeSession(newSession);
		}
	}
	
	
	public void saveDCNAISentOutDate(Date dcnAISentOutDate, Long claimId) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("update ClaimEntity set dcnAISentOutDate = :dcnAISentOutDate where claimId = :claimId");
			query.setParameter("dcnAISentOutDate", dcnAISentOutDate);
			query.setParameter("claimId", claimId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (HibernateException e) {
			log.error("Error while saving DCNAI sent out date", e);
			throw new ApplicationException("Error while save DCN AI SentOut Date", e);
		} finally {
			closeSession(newSession);
		}
	}


	public DCNEntity createDCN(DCNEntity entity, Long claimId) throws ApplicationException {
		Session newSession = getSession();
		entity.setCreateDate(new Date());
		entity.setLastUpdateDate(new Date());
		try {
			newSession.beginTransaction();
			newSession.saveOrUpdate(entity);
			Query query = newSession.createQuery("update ClaimEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy, dcnSaveDate = :dcnSaveDate where claimId = :claimId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", entity.getCreateBy());
			query.setParameter("dcnSaveDate", new Date());
			query.setParameter("claimId", claimId);
			//query.setParameter("docketStatusId", 5);
			//query.setParameter("mostStatusId", 11);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (HibernateException e) {
			log.error("Error while creating a DCN", e);
			throw new ApplicationException("Error while save DCN", e);
		} finally {
			closeSession(newSession);
		}
		log.info("DCN created, dcnId is " + entity.getDcnId());
		return entity;
	}

	@Override
	public DCNAIEntity createDCNAI(DCNAIEntity entity, Long dcnId) throws ApplicationException {
		Session newSession = getSession();
		entity.setCreateDate(new Date());
		entity.setLastUpdateDate(new Date());
		try {
			newSession.beginTransaction();
			newSession.saveOrUpdate(entity);
			Query query = newSession.createQuery("update ClaimEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy, dcnAISaveDate = :dcnAISaveDate" + " where claimId = :claimId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", entity.getCreateBy());
			query.setParameter("dcnAISaveDate", new Date());
			//query.setParameter("mostStatusId", 13);
			query.setParameter("claimId", entity.getClaimId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while creating a DCNAI", e);
			throw new ApplicationException("Error while save DCN AI", e);
		} finally {
			closeSession(newSession);
		}
		log.info("DCN Additional Issues created, dcnAIId is " + entity.getDcnAIId());
		return entity;
	}

	
	@Override
	public DCNEntity getDCNByClaimId(Long claimId) throws ApplicationException {
		DCNEntity entity = new DCNEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession
					.createSQLQuery("SELECT dcn.* FROM TNC_CT_DCN_MSTR dcn " + " WHERE dcn.CLM_ID = :claimId")
					.addEntity(DCNEntity.class).setLong("claimId", claimId);
			Object result = query.uniqueResult();
			if (result != null) {
				entity = (DCNEntity) result;
			}
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while getting a DCN", e);
			throw new ApplicationException("Error while fetch DCN by Claim Id", e);
		} finally {
			closeSession(newSession);
		}
		return entity;
	}

	@Override
	public DCNAIEntity getDCNAIByClaimId(Long claimId) throws ApplicationException {
		DCNAIEntity entity = new DCNAIEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession
					.createSQLQuery(
							"SELECT dcnai.* FROM TNC_CT_DCN_AI_MSTR dcnai " + " WHERE dcnai.CLM_ID = :claimId")
					.addEntity(DCNAIEntity.class).setLong("claimId", claimId);
			Object result = query.uniqueResult();
			if (result != null) {
				entity = (DCNAIEntity) result;
			}
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while getting a DCNAI", e);
			throw new ApplicationException("Error while fetch DCN AI by Claim Id", e);
		} finally {
			closeSession(newSession);
		}
		return entity;
	}

	@Override
	public void updateDCN(DCNEntity entity) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			entity.setLastUpdateDate(new Date());
			newSession.update(entity);
			Query query = newSession.createQuery("update ClaimEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy, dcnSaveDate = :dcnSaveDate " + " where claimId = :claimId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", entity.getLastUpdateBy());
			query.setParameter("dcnSaveDate", new Date());
			query.setParameter("claimId", entity.getClaimId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while updating a DCN", e);
			throw new ApplicationException("Error while update DCN ", e);
		} finally {
			closeSession(newSession);
		}
	}

	@Override
	public void updateDCNAI(DCNAIEntity entity) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			entity.setLastUpdateDate(new Date());
			newSession.update(entity);
			Query query = newSession.createQuery("update ClaimEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy, dcnAISaveDate = :dcnAISaveDate " + " where claimId = :claimId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", entity.getLastUpdateBy());
			query.setParameter("dcnAISaveDate", new Date());
			query.setParameter("claimId", entity.getClaimId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while updating a DCNAI", e);
			throw new ApplicationException("Error while update DCN AI", e);
		} finally {
			closeSession(newSession);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AttachmentEntity> getAttachmentsList(Long claimId) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession
					.createSQLQuery("select att.* from TNC_CT_ATCH_MSTR att " + "where att.CLM_ID = :claimId")
					.addEntity(AttachmentEntity.class).setLong("claimId", claimId);
			List<AttachmentEntity> entities = query.list();
			newSession.getTransaction().commit();
			return entities;
		} catch (Exception e) {
			log.error("Error while fetching list of attachments ", e);
			throw new ApplicationException("Error while fetching list of attachments ", e);
		} finally {
			closeSession(newSession);
		}
	}

	@Override
	public AttachmentEntity createAttachment(Attachment attachment) throws ApplicationException {
		AttachmentEntity entity = new AttachmentEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
		
			entity = ClaimsMapper.createEntityFromAttachment(attachment);
			
			newSession.saveOrUpdate(entity);
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while creating an attachment ", e);
			throw new ApplicationException("Error while creating an attachment ", e);
		} finally {
			closeSession(newSession);
		}
		return entity;
	}

	@SuppressWarnings("unchecked")
	public List<String> getAllAttorneysBPR() throws ApplicationException {
		List<String> bprList = new ArrayList<String>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select BPR from TNC_CT_ATTY_MSTR");
			bprList = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while fetching bprs ", e);
			throw new ApplicationException("Error while fetching bprs", e);
		} finally {
			closeSession(newSession);
		}
		return bprList;
	}

	@Override
	public AttorneyEntity getAttorneyByBPR(String bpr) throws ApplicationException {
		AttorneyEntity attorneyEntity = null;
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select * from TNC_CT_ATTY_MSTR where BPR=:bpr")
					.addEntity(AttorneyEntity.class).setString("bpr", bpr);
			attorneyEntity = (AttorneyEntity) query.uniqueResult();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while fetching an attorney ", e);
			throw new ApplicationException("Error while fetching an attorney", e);
		} finally {
			closeSession(newSession);
		}
		return attorneyEntity;
	}

	@SuppressWarnings("unchecked")
	public List<String> getAllEmployersFein() throws ApplicationException {
		List<String> feinList = new ArrayList<String>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select EMPR_ID from TNC_CT_EMPR_MSTR");
			feinList = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while fetching ER feins ", e);
			throw new ApplicationException("Error while fetching ER feins", e);
		} finally {
			closeSession(newSession);
		}
		return feinList;
	}

	@SuppressWarnings("unchecked")
	public List<String> getAllInsuranceFein() throws ApplicationException {
		List<String> feinList = new ArrayList<String>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select INS_ID from TNC_CT_INS_MSTR");
			feinList = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while fetching insurance feins ", e);
			throw new ApplicationException("Error while fetching insurance feins", e);
		} finally {
			closeSession(newSession);
		}
		return feinList;
	}

	private Long getDifferenceDays(Date d1, Date d2) {
		long diff = d2.getTime() - d1.getTime();
		return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
	}

	private void setClaimExpirationStatus(Claim claim) throws ApplicationException {
		if (StringUtils.equalsIgnoreCase(claim.getDocketStatusDesc(), "Open")) {
			if (getDCNAIByClaimId(claim.getClaimId()).getClaimId() != null) {
				if (getDifferenceDays(claim.getLastUpdateDate(), new Date()) > 5) {
					claim.setExpireDays("Expired");
				} else {
					claim.setExpireDays("Will expire in "
							+ String.valueOf(5 - getDifferenceDays(claim.getLastUpdateDate(), new Date())) + " days");
				}
			} else {
				claim.setExpireDays("DCN AI not saved");
			}
		} else {
			claim.setExpireDays(claim.getDocketStatusDesc());
		}
	}

	@Override
	public List<ClaimInjuryEntity> getClaimInjuries(String claimId)
			throws ApplicationException {
		List<ClaimInjuryEntity> claimInjuries = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimInjuries");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_INJR_ID, C.CLM_ID, C.ST_FILE_NBR,  "
					+ "C.ST_FILE_YR,C.RFA_ID, C.CRTE_DTE, C.CRTE_BY, "
					+ " C.LAST_UPDT_BY, C.LAST_UPDT_DTE FROM TNC_CT_CLM_INJR_MSTR C ");
			if (claimId != null) {
				sbQuery.append(" WHERE C.CLM_ID = " + claimId);
			}
			claimInjuries = new ArrayList<ClaimInjuryEntity>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimInjuryObjects = (List<Object[]>) query.list();

			for (Object[] object : claimInjuryObjects) {
				ClaimInjuryEntity claimInjuryEntity = new ClaimInjuryEntity();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claimInjuryEntity.setClaimInjuryId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					claimInjuryEntity.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				claimInjuryEntity.setStateFileNumber(TnCompUtil.nullCheck(object[2]));
				claimInjuryEntity.setStateFileYr(TnCompUtil.nullCheck(object[3]));
				claimInjuryEntity.setRfaId(TnCompUtil.nullCheck(object[4]));
				claimInjuryEntity.setCreateDate((Date)object[5]);
				claimInjuryEntity.setCreateBy(TnCompUtil.nullCheck(object[6]));
				claimInjuryEntity.setLastUpdateBy(TnCompUtil.nullCheck(object[7]));
				
				if (object[8] != null) {
					claimInjuryEntity.setLastUpdateDate((Date)object[8]);
			
				}
			
				claimInjuries.add(claimInjuryEntity);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimInjuries => Unable to fetch Claim Injury: " + ex);
			throw new ApplicationException("Error while fetch Claim Injuries", ex);
		} finally {
			closeSession(newSession);
		}
		return claimInjuries;
	}

	@Override
	public Long removeClaimInjury(Long claimInjuryId)
			throws ApplicationException {
		
		Session newSession = getSession();
		try {
			log.info("ClaimsDaoImpl::removeClaimInjury");
			newSession.beginTransaction();
			
			ClaimInjuryEntity claimInjuryEntity = new ClaimInjuryEntity();
			claimInjuryEntity.setClaimInjuryId(claimInjuryId);
			
	
			newSession.delete(claimInjuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::removeClaimInjury => Unable to delete Claim Injury: " + ex);
			throw new ApplicationException("Error while remove Claim Injuries", ex);
		} finally {
			closeSession(newSession);
		}
		return claimInjuryId;
	}

	@Override
	public Long removeEmployerDetails(Long rfaId)
			throws ApplicationException {
		
		Session newSession = getSession();
		try {
			log.info("ClaimsDaoImpl::removeEmployerDetails");
			newSession.beginTransaction();
			
			/*StringBuilder sbQuery = new StringBuilder();
			String hql = "DELETE FROM TNC_CT_CLM_EMPR_MSTR WHERE RFA_ID =:rfaId";
				
			Query query = newSession.createQuery(hql);
			query.setLong("rfaId", rfaId);
			query.executeUpdate();*/
			ClaimEmployerEntity claimEmployerEntity = new ClaimEmployerEntity();
			claimEmployerEntity.setRfaId(rfaId);
						
			newSession.delete(claimEmployerEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::removeEmployerDetails => Unable to delete Claim Employer Detail: " + ex);
			throw new ApplicationException("Error while remove Claim Employer", ex);
		} finally {
			closeSession(newSession);
		}
		return rfaId;
	}
	
	@Override
	public List<ClaimEmployer> loadInjuryDetail(List<ClaimInjury> claimInjuries)
			throws ApplicationException {
		List<ClaimEmployer> claimInjuryDetails = new ArrayList<ClaimEmployer>();
		
		Session newWCSSession = this.getWCSSession();
		try {
			newWCSSession.beginTransaction();
		for(ClaimInjury cInjury : claimInjuries){
			if(StringUtils.isNotEmpty(cInjury.getStateFileYr()) && StringUtils.isNotEmpty(cInjury.getStateFileNumber())){
			log.info("ClaimsDaoImpl::loadInjuryDetail");
			StringBuilder sbQuery = getSFNQuery(cInjury);
			
			getClaimInjuryDetails(claimInjuryDetails, newWCSSession,
					sbQuery);
			}else{
				log.info("ClaimsDaoImpl::loadInjuryDetail");
				StringBuilder sbQuery = getRFAQuery(cInjury);
				
				getClaimInjuryDetails(claimInjuryDetails, newWCSSession,
						sbQuery);
			}
		}
		newWCSSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::loadInjuryDetail => Unable to fetch Claim Injury Details: " + ex);
			throw new ApplicationException("Error while load Injury Detail", ex);
		} finally {
			closeSession(newWCSSession);
		}
		return claimInjuryDetails;
	}

	@SuppressWarnings("unchecked")
	private void getClaimInjuryDetails(
			List<ClaimEmployer> claimInjuryDetails, Session newWCSSession,
			StringBuilder sbQuery) {
		
	
		

		Query query = newWCSSession.createSQLQuery(sbQuery.toString());
		List<Object[]> claimInjuryObjects = (List<Object[]>) query.list();
		String firstName = "";
		String middleInit = "";
		String lastName = "";
		String rfaCatId = "";
		
		for (Object[] object : claimInjuryObjects) {
			ClaimEmployer claimInjuryDetail = new ClaimEmployer();
			
			claimInjuryDetail.setStateFileNumber(TnCompUtil.nullCheck(object[0]));
			claimInjuryDetail.setStateFileYr(TnCompUtil.nullCheck(object[1]));
			claimInjuryDetail.setRfaId(Long.valueOf(TnCompUtil.nullCheck(object[2])));
			if(!TnCompUtil.nullCheck(object[3]).equals("")){
				firstName = TnCompUtil.nullCheck(object[3]);
			}
			if(!TnCompUtil.nullCheck(object[4]).equals("")){
				middleInit = TnCompUtil.nullCheck(object[4]);
			}
			if(!TnCompUtil.nullCheck(object[5]).equals("")){
				lastName = TnCompUtil.nullCheck(object[5]);
			}
			claimInjuryDetail.setEmployeeName(firstName + " " + middleInit + " " + lastName);
			claimInjuryDetail.setEmployeeSSN(TnCompUtil.nullCheck(object[6]));
			claimInjuryDetail.setEmployerName(TnCompUtil.nullCheck(object[7]));
			claimInjuryDetail.setRfaEntryDate((Date)object[8]);
			if(TnCompUtil.nullCheck(object[10]).equals("1")){
				rfaCatId = "TTD/Meds";
			}else{
				rfaCatId = "BRC";
			}
			claimInjuryDetail.setAsistanceReqestedFor(rfaCatId + " - " + TnCompUtil.nullCheck(object[9]));
			claimInjuryDetail.setClmntId(Long.valueOf(TnCompUtil.nullCheck(object[11])));
			claimInjuryDetail.setEmployerId(Long.valueOf(TnCompUtil.nullCheck(object[12])));
			claimInjuryDetail.setDateOfInjury((Date)object[13]);
			if(!claimInjuryDetails.contains(claimInjuryDetail) /*&& claimInjuryDetail.getStateFileNumber() != null && claimInjuryDetail.getStateFileYr() != null && claimInjuryDetail.getStateFileNumber() != "" && claimInjuryDetail.getStateFileYr() != ""*/){
				claimInjuryDetails.add(claimInjuryDetail);
			}
			
		}
	}

	private StringBuilder getRFAQuery(ClaimInjury cInjury) {
		StringBuilder sbQuery = new StringBuilder();
		sbQuery.append("SELECT INJURY.ST_FILE_NBR AS ST_FILE_NBR, INJURY.ST_FILE_YR AS ST_FILE_YR, ");
		sbQuery.append("RFA.RFA_ID AS RFA_ID,CLMNT.CLMNT_FRST_NME AS CLMNT_FRST_NME,CLMNT.CLMNT_MID_INIT AS CLMNT_MID_INIT, ");
		sbQuery.append("CLMNT.CLMNT_LAST_NME AS CLMNT_LAST_NME, CLMNT.CLMNT_SSN AS CLMNT_SSN,EMPR.EMPR_NME AS EMPR_NME,RFA.DTE_CRTE AS RFA_ENTRY_DATE, ASSTYP.ASST_TYP_DESC AS ASST_TYP_DESC, ");
		sbQuery.append("RFA.RFA_CAT_ID AS RFA_CAT_ID,INJURY.CLMNT_ID AS CLMNT_ID, INJURY.EMPR_ID AS EMPR_ID, INJURY.DTE_OF_INJR AS DTE_OF_INJR ");
		sbQuery.append("FROM WCS.WCM719 RFA ");
		sbQuery.append("INNER JOIN WCS.WCM272 INJURY ON INJURY.CLM_TRAN_NBR = RFA.CLM_TRAN_NBR ");
		sbQuery.append("INNER JOIN WCS.WCM722 RFATRANS ON RFATRANS.RFA_ID = RFA.RFA_ID ");
		sbQuery.append("INNER JOIN WCS.WCM709 ASSTYP ON ASSTYP.ASST_TYP_ID = RFATRANS.ASST_TYP_ID ");
		sbQuery.append("INNER JOIN WCS.WCM261 CLMNT ON CLMNT.CLMNT_ID = INJURY.CLMNT_ID ");
		sbQuery.append("INNER JOIN WCS.WCM056 EMPR ON EMPR.EMPR_ID = INJURY.EMPR_ID ");
		sbQuery.append("WHERE RFA.RFA_ID = " + cInjury.getRfaId());
		return sbQuery;
	}

	private StringBuilder getSFNQuery(ClaimInjury cInjury) {
		StringBuilder sbQuery = new StringBuilder();
		sbQuery.append("SELECT INJURY.ST_FILE_NBR AS ST_FILE_NBR, INJURY.ST_FILE_YR AS ST_FILE_YR, ");
		sbQuery.append("RFA.RFA_ID AS RFA_ID,CLMNT.CLMNT_FRST_NME AS CLMNT_FRST_NME,CLMNT.CLMNT_MID_INIT AS CLMNT_MID_INIT, ");
		sbQuery.append("CLMNT.CLMNT_LAST_NME AS CLMNT_LAST_NME, CLMNT.CLMNT_SSN AS CLMNT_SSN,EMPR.EMPR_NME AS EMPR_NME,RFA.DTE_CRTE AS RFA_ENTRY_DATE, ASSTYP.ASST_TYP_DESC AS ASST_TYP_DESC, ");
		sbQuery.append("RFA.RFA_CAT_ID AS RFA_CAT_ID,INJURY.CLMNT_ID AS CLMNT_ID, INJURY.EMPR_ID AS EMPR_ID, INJURY.DTE_OF_INJR AS DTE_OF_INJR ");
		sbQuery.append("FROM WCS.WCM272 INJURY ");
		sbQuery.append("INNER JOIN WCS.WCM719 RFA ON RFA.CLM_TRAN_NBR = INJURY.CLM_TRAN_NBR ");
		sbQuery.append("INNER JOIN WCS.WCM722 RFATRANS ON RFATRANS.RFA_ID = RFA.RFA_ID ");
		sbQuery.append("INNER JOIN WCS.WCM709 ASSTYP ON ASSTYP.ASST_TYP_ID = RFATRANS.ASST_TYP_ID ");
		sbQuery.append("INNER JOIN WCS.WCM261 CLMNT ON CLMNT.CLMNT_ID = INJURY.CLMNT_ID ");
		sbQuery.append("INNER JOIN WCS.WCM056 EMPR ON EMPR.EMPR_ID = INJURY.EMPR_ID ");
		
		sbQuery.append("WHERE INJURY.ST_FILE_NBR  = " + cInjury.getStateFileNumber());
		sbQuery.append("   AND INJURY.ST_FILE_YR  = " + cInjury.getStateFileYr());
		return sbQuery;
	}

	@Override
	public List<ClaimEmployerEntity> getClaimEmployers(String claimId)
			throws ApplicationException {
		List<ClaimEmployerEntity> claimEmployers = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimEmployers");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.ST_FILE_NBR,  "//C.CLM_EMPR_ID, 
					+ "C.ST_FILE_YR,C.RFA_ID, C.EMPR_ID, C.CRTE_DTE, C.CRTE_BY, "
					+ " C.LAST_UPDT_BY, C.LAST_UPDT_DTE FROM TNC_CT_CLM_INJR_MSTR C ");
			if (claimId != null) {
				sbQuery.append(" WHERE C.CLM_ID = " + claimId);
			}
			claimEmployers = new ArrayList<ClaimEmployerEntity>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimEmployerObjects = (List<Object[]>) query.list();

			for (Object[] object : claimEmployerObjects) {
				ClaimEmployerEntity claimEmployerEntity = new ClaimEmployerEntity();
				/*if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claimEmployerEntity.setClaimEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}*/
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claimEmployerEntity.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				claimEmployerEntity.setStateFileNumber(TnCompUtil.nullCheck(object[1]));
				claimEmployerEntity.setStateFileYr(TnCompUtil.nullCheck(object[2]));
				if(TnCompUtil.nullCheck(object[3]).trim().length() > 0){
					claimEmployerEntity.setRfaId(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				claimEmployerEntity.setEmployerId((long)object[4]);
				claimEmployerEntity.setCreateDate((Date)object[5]);
				claimEmployerEntity.setCreateBy(TnCompUtil.nullCheck(object[6]));
				claimEmployerEntity.setLastUpdateBy(TnCompUtil.nullCheck(object[7]));
				
				if (object[8] != null) {
					claimEmployerEntity.setLastUpdateDate((Date)object[8]);
			
				}
			
				claimEmployers.add(claimEmployerEntity);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimInjuries => Unable to fetch Claim Injury: " + ex);
			throw new ApplicationException("Error while fetch claim Employers", ex);
		} finally {
			closeSession(newSession);
		}
		return claimEmployers;
	}

	@Override
	public void updateClaimInjuryDetailsRFA(String claimSourceId, String claimTargetId, Long rfaId)
		throws ApplicationException {
		
		Query query = null;
		Session newSession = getSession();
		try {
			
			
			newSession.beginTransaction();
			
			query = newSession.createQuery("update ClaimEmployerEntity set claimId = :claimTargetId, lastUpdateDate =:lastUpdateDate  where claimId = :claimSourceId and rfaId = :rfaId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("claimSourceId", new Long(claimSourceId));
			query.setParameter("claimTargetId", new Long(claimTargetId));
			query.setParameter("rfaId", rfaId);
			
			query.executeUpdate();
	
			newSession.getTransaction().commit();
			
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::updateClaimInjuryDetailsRFA => Unable to update Claim Injury Details: " + ex);
			throw new ApplicationException("Error while updating Claim Injury Details", ex);
		} finally {
			
			closeSession(newSession);
			
		
		
		}
			
	}
	
	@Override
	public void saveClaimInjuryDetails(String claimId, Long employeeId, Long rfaId,
			List<ClaimEmployerEntity> claimEmployerEntities)
			throws Exception {
		Query query = null;
		String errorMessage = "";
		String claimEmployerInfo = "";
		Session newWCSSession = getWCSSession();
		List<Long> employeeAttyIds = new ArrayList<Long>();
		Long employeeAttyId = new Long(0);
		try {
			
			newWCSSession.beginTransaction();
			
			StringBuilder sbQuery = new StringBuilder();
		
			sbQuery.append("SELECT RFA.EMP_ATTY_ID ");
		
	 		sbQuery.append("FROM WCS.WCM719 RFA ");
				
			sbQuery.append("WHERE RFA.RFA_ID  = " + rfaId);
			
			 query = newWCSSession.createSQLQuery(sbQuery.toString());
			List<BigDecimal> rfaObjects = (List<BigDecimal>) query.list();
			
		
			for (BigDecimal object : rfaObjects) {
				if(null != object){
					employeeAttyIds.add(new Long(TnCompUtil.nullCheck(object)));
				}
				
				
			}
			
			if(CollectionUtils.isNotEmpty(employeeAttyIds)){
				employeeAttyId = employeeAttyIds.get(0);
			}
			newWCSSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::saveClaimInjuryDetails => Unable to fetch employee: " + ex);
			throw new ApplicationException("", ex);
		} finally {
			closeSession(newWCSSession);
		}
		Session newSession = getSession();
		try {
			
			
			newSession.beginTransaction();
			
			for(ClaimEmployerEntity claimEmployerEntity : claimEmployerEntities){
				claimEmployerInfo = "";
			
				
				if(claimEmployerEntity.getStateFileNumber() == null || claimEmployerEntity.getStateFileNumber() == "" || claimEmployerEntity.getStateFileYr()=="" || claimEmployerEntity.getStateFileNumber().length() == 0 || claimEmployerEntity.getStateFileYr().length()==0||claimEmployerEntity.getStateFileYr()==null){
					log.error("ClaimsDaoImpl::saveClaimInjuryDetails => Unable to fetch Employer Details for invalid State file number and state file year: " );
					throw new ApplicationException(messageUtil.message("claim.rfa.error")+ " "+ claimEmployerEntity.getRfaId());
				}
				Date newDate = new Date();
				
				//newSession = getSession();
				//newSession.beginTransaction();
				
				StringBuilder sbQuery = new StringBuilder();
				
				sbQuery.append("SELECT CLM_ID ");
			
		 		sbQuery.append("FROM TNC_CT_CLM_EMPR_MSTR ");
					
				sbQuery.append("WHERE CLM_ID  = " + new Long(claimId));
				sbQuery.append(" AND RFA_ID  = " + claimEmployerEntity.getRfaId());
				
				 query = newSession.createSQLQuery(sbQuery.toString());
				List<BigDecimal> claimObjects = (List<BigDecimal>) query.list();
				
				if(CollectionUtils.isEmpty(claimObjects)){
					
					claimEmployerEntity.setClaimId(new Long(claimId));
			
					claimEmployerEntity.setCreateDate(newDate);
					claimEmployerEntity.setLastUpdateDate(newDate);
					
					newSession.save(claimEmployerEntity);
					claimEmployerInfo = "State File Number: "+ claimEmployerEntity.getStateFileNumber();
					claimEmployerInfo+= " State File Year:  " + claimEmployerEntity.getStateFileYr();
					claimEmployerInfo+= " RFA # " + claimEmployerEntity.getRfaId();
					
					//newSession.getTransaction().commit();
				
				}else{
					//newSession.beginTransaction();
					if(claimEmployerEntity.getStateFileNumber() == null || claimEmployerEntity.getStateFileNumber() == "" || claimEmployerEntity.getStateFileYr()=="" || claimEmployerEntity.getStateFileNumber().length() == 0 || claimEmployerEntity.getStateFileYr().length()==0||claimEmployerEntity.getStateFileYr()==null){
						log.error("ClaimsDaoImpl::saveClaimInjuryDetails => Unable to fetch Employer Details for invalid State file number and state file year: " );
						throw new ApplicationException(messageUtil.message("claim.rfa.error")+ " "+ claimEmployerEntity.getRfaId());
					}
					//newSession.update(claimInjuryDetailEntity);
					 query = newSession.createQuery("update ClaimEmployerEntity set lastUpdateDate = :lastUpdateDate, "
							 + " employerId = :employerId, " + " insuranceId = :insuranceId, " 	+ " attorneyId = :attorneyId, " + "dateOfInjury = :claimInjuryDate," + " tpaId = :tpaId ," + " isUpdated = :isUpdated "+ " where claimId = :claimId and rfaId = :rfaId");
					query.setParameter("lastUpdateDate", new Date());
					query.setParameter("employerId", claimEmployerEntity.getEmployerId());
					query.setParameter("insuranceId", claimEmployerEntity.getInsuranceId());
					query.setParameter("attorneyId", claimEmployerEntity.getAttorneyId());
					query.setParameter("claimInjuryDate", claimEmployerEntity.getDateOfInjury());
					query.setParameter("tpaId", claimEmployerEntity.getTpaId());
					query.setParameter("isUpdated", claimEmployerEntity.getIsUpdated());
					query.setParameter("claimId", new Long(claimId));
					query.setParameter("rfaId", claimEmployerEntity.getRfaId());
					
					query.executeUpdate();
			
					/*claimInjuryDetailEntity.setClaimId(new Long(claimId));
					
					claimInjuryDetailEntity.setCreateDate(newDate);
					claimInjuryDetailEntity.setLastUpdateDate(newDate);
				
					newSession.update(claimInjuryDetailEntity);*/
			
					//newSession.getTransaction().commit();
				
				}
				//newSession.beginTransaction();
				
				
				 query = newSession.createQuery("update ClaimEntity set employeeId = :employeeId, employeeRfaId= :employeeRfaId, employeeAttorneyId= :employeeAttorneyId, lastUpdateDate = :lastUpdateDate "
						+ " where claimId = :claimId");
				query.setParameter("employeeId", employeeId.toString());
				query.setParameter("employeeRfaId", rfaId.toString());
				query.setParameter("employeeAttorneyId", employeeAttyId.toString());
				query.setParameter("lastUpdateDate", new Date());
			
				query.setParameter("claimId", new Long(claimId));
				query.executeUpdate();
				
				
			}
			newSession.getTransaction().commit();
		} catch (org.hibernate.exception.ConstraintViolationException e) {
			log.error("Error while updating a saveClaimInjuryDetails", e);
			if(StringUtils.isNotBlank(claimEmployerInfo)){
				//throw new org.hibernate.exception.ConstraintViolationException(claimEmployerInfo + " already used by other Claim/Mediation. Please remove this injury Claim", e);
				org.hibernate.exception.ConstraintViolationException ce = (org.hibernate.exception.ConstraintViolationException)e;
				errorMessage = claimEmployerInfo + " already used by other Claim/Mediation. Please remove this injury Claim";
				Throwable t = new Throwable(errorMessage);
				ce.addSuppressed(t);
					throw ce;
				
				
			
				
			}
			
		} finally {
			
				closeSession(newSession);
				
			
			
		}
	
	}
	
	
	
	
	@Override
	public List<ClaimEmployerDetail> getClaimEmployerDetailsForReport(String claimId)
			throws ApplicationException {
		List<ClaimEmployerDetail> claimEmployerDetails = null;
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimEmployerDetails");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.ST_FILE_NBR,   "
					+ "C.ST_FILE_YR,C.RFA_ID, C.EMPR_ID,C.INS_ID,C.ATTY_ID,C.TPA_ID,EMPR.EMPR_NME,ATTY.ATTY_NME,CARR.INS_NME,TPA.TPA_NME,C.IS_UPDT, C.DTE_OF_INJR "
					+ " FROM TNC_CT_CLM_EMPR_MSTR C ");
			sbQuery.append("LEFT JOIN TNC_CT_EMPR_MSTR EMPR ON EMPR.EMPR_ID = C.EMPR_ID ");
	 		sbQuery.append("LEFT JOIN TNC_CT_ATTY_MSTR ATTY ON ATTY.ATTY_ID = C.ATTY_ID ");
			sbQuery.append("LEFT JOIN TNC_CT_INS_MSTR CARR ON CARR.INS_ID = C.INS_ID ");
			sbQuery.append("LEFT JOIN TNC_CT_TPA_MSTR TPA ON TPA.TPA_ID = C.TPA_ID ");
			if (claimId != null) {
				sbQuery.append(" WHERE C.CLM_ID = " + claimId);
			}
			claimEmployerDetails = new ArrayList<ClaimEmployerDetail>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimEmployerDetailObjects = (List<Object[]>) query.list();

			for (Object[] object : claimEmployerDetailObjects) {
				ClaimEmployerDetail claimEmployerDetail = new ClaimEmployerDetail();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claimEmployerDetail.setClaimId(new BigDecimal(TnCompUtil.nullCheck(object[0])).longValue());
				}
				
				claimEmployerDetail.setStateFileNumber(TnCompUtil.nullCheck(object[1]));
				claimEmployerDetail.setStateFileYr(TnCompUtil.nullCheck(object[2]));
				if(!TnCompUtil.nullCheck(object[3]).equals("")){
					claimEmployerDetail.setRfaId(Long.valueOf(TnCompUtil.nullCheck(object[3]).toString()));
				}
				if(!TnCompUtil.nullCheck(object[4]).equals("")){
					claimEmployerDetail.setEmployerId(new BigDecimal(TnCompUtil.nullCheck(object[4])).longValue());
				}else{
					claimEmployerDetail.setEmployerId(null);
				}
				if(!TnCompUtil.nullCheck(object[5]).equals("")){
					claimEmployerDetail.setCarrierid(new BigDecimal(TnCompUtil.nullCheck(object[5])).longValue());
				}else{
					claimEmployerDetail.setCarrierid(null);
				}
				if(!TnCompUtil.nullCheck(object[6]).equals("")){
					claimEmployerDetail.setAttorneyId(new BigDecimal(TnCompUtil.nullCheck(object[6])).longValue());
				}else{
					claimEmployerDetail.setAttorneyId(null);
				}
				if(!TnCompUtil.nullCheck(object[7]).equals("")){
					claimEmployerDetail.setTpaId(new BigDecimal(TnCompUtil.nullCheck(object[7])).longValue());
				}else{
					claimEmployerDetail.setTpaId(null);
				}
				claimEmployerDetail.setEmployerName(TnCompUtil.nullCheck(object[8]).toString());
				claimEmployerDetail.setAttorneyName(TnCompUtil.nullCheck(object[9]).toString());
				claimEmployerDetail.setCarrierName(TnCompUtil.nullCheck(object[10]).toString());
				
				claimEmployerDetail.setTpaName(TnCompUtil.nullCheck(object[11]).toString());
				claimEmployerDetail.setIsUpdated(TnCompUtil.nullCheck(object[12]).toString());
				claimEmployerDetail.setDateOfInjury((Date)object[13]);
				if(claimEmployerDetail.getIsUpdated().equals("")){
					claimEmployerDetail.setIsUpdated("N");
				}
				claimEmployerDetails.add(claimEmployerDetail);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimEmployerDetails => Unable to fetch Claim employer Details: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		Session newWCSSession = null;
		if(CollectionUtils.isNotEmpty(claimEmployerDetails)){
		for(ClaimEmployerDetail claimEmployerDetail:  claimEmployerDetails){
			
			if(null != claimEmployerDetail && StringUtils.isNotEmpty(claimEmployerDetail.getIsUpdated()) && claimEmployerDetail.getIsUpdated().equals("N")){
		try {
			if(claimEmployerDetail.getStateFileNumber() == null || claimEmployerDetail.getStateFileNumber() == "" || claimEmployerDetail.getStateFileYr()=="" || claimEmployerDetail.getStateFileYr()==null){
				continue;
			}
			 newWCSSession = getWCSSession();
			 newWCSSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
		
			sbQuery.append("SELECT distinct EMPR.EMPR_NME AS EMPR_NME,CARRIER.CARR_ID AS CARR_ID,CARRIER.CARR_NME AS CARR_NME, ");
			sbQuery.append("INJURY.TPA_ID AS TPA_ID, TPA.THRD_PARTY_ADM_NME AS  THRD_PARTY_ADM_NME, ");
			sbQuery.append("EMPR.EMPR_ID AS EMPR_ID ");
			
			
	 		sbQuery.append("FROM WCS.WCM272 INJURY ");
	 		sbQuery.append("LEFT JOIN WCS.WCM056 EMPR ON EMPR.EMPR_ID = INJURY.EMPR_ID ");
	 		sbQuery.append("LEFT JOIN WCS.WCM101 CARRIER ON CARRIER.CARR_ID = INJURY.CARR_ID ");
			sbQuery.append("LEFT JOIN WCS.WCM122 TPA ON TPA.THRD_PARTY_ADM_ID = INJURY.TPA_ID ");
			sbQuery.append("LEFT JOIN WCS.WCM719 RFA ON RFA.CLM_TRAN_NBR = INJURY.CLM_TRAN_NBR ");
			sbQuery.append("LEFT JOIN WCS.WCM734 BRTATTY ON BRTATTY.RFA_ID = RFA.RFA_ID ");

			//sbQuery.append("LEFT JOIN WCS.WCM264 ATTY ON ATTY.ATTY_ID =  BRTATTY.ATTY_ID");
			sbQuery.append(" WHERE INJURY.ST_FILE_NBR  = " + claimEmployerDetail.getStateFileNumber());
			sbQuery.append("   AND INJURY.ST_FILE_YR  = " + claimEmployerDetail.getStateFileYr());
			
			Query query = newWCSSession.createSQLQuery(sbQuery.toString());
			List<Object[]> eObjects = (List<Object[]>) query.list();
			
			
			for (Object[] object : eObjects) {
				
				claimEmployerDetail.setEmployerName(TnCompUtil.nullCheck(object[0]));
				if(!TnCompUtil.nullCheck(object[1]).equals("")){
					claimEmployerDetail.setCarrierid(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				
				claimEmployerDetail.setCarrierName(TnCompUtil.nullCheck(object[2]));
				if(!TnCompUtil.nullCheck(object[3]).equals("")){
					claimEmployerDetail.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				
			
				claimEmployerDetail.setTpaName(TnCompUtil.nullCheck(object[4]));
			
				if(!TnCompUtil.nullCheck(object[5]).equals("")){
					claimEmployerDetail.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[5])));
				}
				
				
			
			}
			newWCSSession.getTransaction().commit();	
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimEmployerDetailsForReport => Unable to fetch employee: " + ex);
			throw new ApplicationException(messageUtil.message("crt.employee.fetch.error"), ex);
		} finally {
			closeSession(newWCSSession);
		}
			}
		}
		
		for(ClaimEmployerDetail claimEmployerDetail:  claimEmployerDetails){
			
			if(null != claimEmployerDetail && StringUtils.isNotEmpty(claimEmployerDetail.getIsUpdated()) && claimEmployerDetail.getIsUpdated().equals("N")){
			try {
				if(claimEmployerDetail.getStateFileNumber() == null || claimEmployerDetail.getStateFileNumber() == "" || claimEmployerDetail.getStateFileYr()=="" || claimEmployerDetail.getStateFileYr()==null){
					continue;
				}
				 newWCSSession = getWCSSession();
				 newWCSSession.beginTransaction();
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT ATTY.ATTY_ID AS ATTY_ID, ATTY.ATTY_NME AS ATTY_NME ");
			
		 		sbQuery.append("FROM WCS.WCM272 INJURY ");
		 		sbQuery.append("LEFT JOIN WCS.WCM719 RFA ON RFA.CLM_TRAN_NBR = INJURY.CLM_TRAN_NBR ");
				sbQuery.append("LEFT JOIN WCS.WCM734 BRTATTY ON BRTATTY.RFA_ID = RFA.RFA_ID ");
				sbQuery.append("LEFT JOIN WCS.WCM264 ATTY ON ATTY.ATTY_ID =  BRTATTY.ATTY_ID");
				sbQuery.append(" WHERE RFA.RFA_ID  = " + claimEmployerDetail.getRfaId());
				
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> eObjects = (List<Object[]>) query.list();
				
				
			
				for (Object[] object : eObjects) {
					
					
					if(!TnCompUtil.nullCheck(object[0]).equals("")){
						claimEmployerDetail.setAttorneyId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					}
					if(!TnCompUtil.nullCheck(object[1]).equals("")){
						claimEmployerDetail.setAttorneyName(TnCompUtil.nullCheck(object[1]).substring(0, TnCompUtil.nullCheck(object[1]).length()-2));
					}
					
					
					
					
				
				}
				
				
				newWCSSession.getTransaction().commit();	
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getClaimEmployerDetailsForReport => Unable to fetch employee: " + ex);
				throw new ApplicationException(messageUtil.message("crt.employee.fetch.error"), ex);
			} finally {
				closeSession(newWCSSession);
			}
			}
			}
		
		}
		return claimEmployerDetails;
	}


	@Override
	public List<ClaimEmployerDetail> getClaimEmployerDetails(String claimId)
			throws ApplicationException {
		List<ClaimEmployerDetail> claimEmployerDetails = null;
		Session newSession = null;
		try {
			
			log.info("ClaimsDaoImpl::getClaimEmployerDetails");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.ST_FILE_NBR,   "
					+ "C.ST_FILE_YR,C.RFA_ID, C.EMPR_ID,C.INS_ID,C.ATTY_ID,C.TPA_ID,EMPR.EMPR_NME,ATTY.ATTY_NME,CARR.INS_NME,TPA.TPA_NME,C.IS_UPDT, C.DTE_OF_INJR "
					+ " FROM TNC_CT_CLM_EMPR_MSTR C ");
			sbQuery.append("LEFT JOIN TNC_CT_EMPR_MSTR EMPR ON EMPR.EMPR_ID = C.EMPR_ID ");
	 		sbQuery.append("LEFT JOIN TNC_CT_ATTY_MSTR ATTY ON ATTY.ATTY_ID = C.ATTY_ID ");
			sbQuery.append("LEFT JOIN TNC_CT_INS_MSTR CARR ON CARR.INS_ID = C.INS_ID ");
			sbQuery.append("LEFT JOIN TNC_CT_TPA_MSTR TPA ON TPA.TPA_ID = C.TPA_ID ");
			if (claimId != null) {
				sbQuery.append(" WHERE C.CLM_ID = " + claimId);
			}
			claimEmployerDetails = new ArrayList<ClaimEmployerDetail>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimEmployerDetailObjects = (List<Object[]>) query.list();

			for (Object[] object : claimEmployerDetailObjects) {
				ClaimEmployerDetail claimEmployerDetail = new ClaimEmployerDetail();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claimEmployerDetail.setClaimId(new BigDecimal(TnCompUtil.nullCheck(object[0])).longValue());
				}
				
				claimEmployerDetail.setStateFileNumber(TnCompUtil.nullCheck(object[1]));
				claimEmployerDetail.setStateFileYr(TnCompUtil.nullCheck(object[2]));
				if(!TnCompUtil.nullCheck(object[3]).equals("")){
					claimEmployerDetail.setRfaId(new BigDecimal(TnCompUtil.nullCheck(object[3]).toString()).longValue());
				}
				if(!TnCompUtil.nullCheck(object[4]).equals("")){
					claimEmployerDetail.setEmployerId(new BigDecimal(TnCompUtil.nullCheck(object[4])).longValue());
				}else{
					claimEmployerDetail.setEmployerId(null);
				}
				if(!TnCompUtil.nullCheck(object[5]).equals("")){
					claimEmployerDetail.setCarrierid(new BigDecimal(TnCompUtil.nullCheck(object[5])).longValue());
				}else{
					claimEmployerDetail.setCarrierid(null);
				}
				if(!TnCompUtil.nullCheck(object[6]).equals("")){
					claimEmployerDetail.setAttorneyId(new BigDecimal(TnCompUtil.nullCheck(object[6])).longValue());
				}else{
					claimEmployerDetail.setAttorneyId(null);
				}
				if(!TnCompUtil.nullCheck(object[7]).equals("")){
					claimEmployerDetail.setTpaId(new BigDecimal(TnCompUtil.nullCheck(object[7])).longValue());
				}else{
					claimEmployerDetail.setTpaId(null);
				}
				claimEmployerDetail.setEmployerName(TnCompUtil.nullCheck(object[8]).toString());
				claimEmployerDetail.setAttorneyName(TnCompUtil.nullCheck(object[9]).toString());
				claimEmployerDetail.setCarrierName(TnCompUtil.nullCheck(object[10]).toString());
				
				claimEmployerDetail.setTpaName(TnCompUtil.nullCheck(object[11]).toString());
				claimEmployerDetail.setIsUpdated(TnCompUtil.nullCheck(object[12]).toString());
				claimEmployerDetail.setDateOfInjury((Date)object[13]);
				if(claimEmployerDetail.getIsUpdated().equals("")){
					claimEmployerDetail.setIsUpdated("N");
				}
				claimEmployerDetails.add(claimEmployerDetail);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimEmployerDetails => Unable to fetch Claim employer Details: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		Session newWCSSession = null;
		if(CollectionUtils.isNotEmpty(claimEmployerDetails)){
		for(ClaimEmployerDetail claimEmployerDetail:  claimEmployerDetails){
			if(null != claimEmployerDetail && StringUtils.isNotEmpty(claimEmployerDetail.getIsUpdated()) && claimEmployerDetail.getIsUpdated().equals("N")){
		try {
			if(claimEmployerDetail.getStateFileNumber() == null || claimEmployerDetail.getStateFileNumber() == "" || claimEmployerDetail.getStateFileYr()=="" || claimEmployerDetail.getStateFileYr()==null){
				continue;
			}
			 newWCSSession = getWCSSession();
			 newWCSSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
		
			sbQuery.append("SELECT distinct EMPR.EMPR_NME AS EMPR_NME,CARRIER.CARR_ID AS CARR_ID,CARRIER.CARR_NME AS CARR_NME, ");
			sbQuery.append("INJURY.TPA_ID AS TPA_ID, TPA.THRD_PARTY_ADM_NME AS  THRD_PARTY_ADM_NME, ");
			sbQuery.append("EMPR.EMPR_ID AS EMPR_ID ");
			
			
	 		sbQuery.append("FROM WCS.WCM272 INJURY ");
	 		sbQuery.append("LEFT JOIN WCS.WCM056 EMPR ON EMPR.EMPR_ID = INJURY.EMPR_ID ");
	 		sbQuery.append("LEFT JOIN WCS.WCM101 CARRIER ON CARRIER.CARR_ID = INJURY.CARR_ID ");
			sbQuery.append("LEFT JOIN WCS.WCM122 TPA ON TPA.THRD_PARTY_ADM_ID = INJURY.TPA_ID ");
			sbQuery.append("LEFT JOIN WCS.WCM719 RFA ON RFA.CLM_TRAN_NBR = INJURY.CLM_TRAN_NBR ");
			sbQuery.append("LEFT JOIN WCS.WCM734 BRTATTY ON BRTATTY.RFA_ID = RFA.RFA_ID ");
			
			log.info("StateFileNumber : " + claimEmployerDetail.getStateFileNumber() + " StateFileYr: " +claimEmployerDetail.getStateFileYr());
			//sbQuery.append("LEFT JOIN WCS.WCM264 ATTY ON ATTY.ATTY_ID =  BRTATTY.ATTY_ID");
			if(StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber()) && StringUtils.isNotEmpty(claimEmployerDetail.getStateFileYr())) {
				sbQuery.append(" WHERE INJURY.ST_FILE_NBR  = " + claimEmployerDetail.getStateFileNumber());
				sbQuery.append("   AND INJURY.ST_FILE_YR  = " + claimEmployerDetail.getStateFileYr());
			} else {
				sbQuery.append(" WHERE RFA.RFA_ID  = " + claimEmployerDetail.getRfaId());
			}
			
			
			Query query = newWCSSession.createSQLQuery(sbQuery.toString());
			List<Object[]> eObjects = (List<Object[]>) query.list();
			
			
			for (Object[] object : eObjects) {
				
				claimEmployerDetail.setEmployerName(TnCompUtil.nullCheck(object[0]));
				if(!TnCompUtil.nullCheck(object[1]).equals("")){
					claimEmployerDetail.setCarrierid(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				
				claimEmployerDetail.setCarrierName(TnCompUtil.nullCheck(object[2]));
				if(!TnCompUtil.nullCheck(object[3]).equals("")){
					claimEmployerDetail.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				
			
				claimEmployerDetail.setTpaName(TnCompUtil.nullCheck(object[4]));
			
				if(!TnCompUtil.nullCheck(object[5]).equals("")){
					claimEmployerDetail.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[5])));
				}
				
				
			
			}
			newWCSSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimEmployerDetails => Unable to fetch employee: " + ex);
			throw new ApplicationException(ex.getMessage());
		} finally {
			closeSession(newWCSSession);
		}
			}
		}
		
		for(ClaimEmployerDetail claimEmployerDetail:  claimEmployerDetails){
			if(null != claimEmployerDetail && StringUtils.isNotEmpty(claimEmployerDetail.getIsUpdated()) && claimEmployerDetail.getIsUpdated().equals("N")){
			try {
				if(claimEmployerDetail.getStateFileNumber() == null || claimEmployerDetail.getStateFileNumber() == "" || claimEmployerDetail.getStateFileYr()=="" || claimEmployerDetail.getStateFileYr()==null){
					continue;
				}
				 newWCSSession = getWCSSession();
				 newWCSSession.beginTransaction();
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT ATTY.ATTY_ID AS ATTY_ID, ATTY.ATTY_NME AS ATTY_NME ");
			
		 		sbQuery.append("FROM WCS.WCM272 INJURY ");
		 		sbQuery.append("LEFT JOIN WCS.WCM719 RFA ON RFA.CLM_TRAN_NBR = INJURY.CLM_TRAN_NBR ");
				sbQuery.append("LEFT JOIN WCS.WCM734 BRTATTY ON BRTATTY.RFA_ID = RFA.RFA_ID ");
				sbQuery.append("LEFT JOIN WCS.WCM264 ATTY ON ATTY.ATTY_ID =  BRTATTY.ATTY_ID");
				sbQuery.append(" WHERE RFA.RFA_ID  = " + claimEmployerDetail.getRfaId());
				
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> eObjects = (List<Object[]>) query.list();
				
				
			
				for (Object[] object : eObjects) {
					
					
					if(!TnCompUtil.nullCheck(object[0]).equals("")){
						claimEmployerDetail.setAttorneyId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					}
					if(!TnCompUtil.nullCheck(object[1]).equals("")){
						claimEmployerDetail.setAttorneyName(TnCompUtil.nullCheck(object[1]).substring(0, TnCompUtil.nullCheck(object[1]).length()-2));
					}
					
					
					
					
				
				}
				
				newWCSSession.getTransaction().commit();
					
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getClaimEmployerDetails => Unable to fetch employee: " + ex);
				
				throw new ApplicationException("Error while fetching Claim Employers", ex);
			} finally {
				closeSession(newWCSSession);
			}
			}
			}
		
		 newSession = null;
		try {
			List<ClaimEmployerEntity> claimEmployerEntities = new ArrayList<ClaimEmployerEntity>();
			for(ClaimEmployerDetail claimEmployerDetail : claimEmployerDetails){
				ClaimEmployerEntity claimEmployerEntity = new ClaimEmployerEntity();
				claimEmployerEntity.setClaimId(claimEmployerDetail.getClaimId());
				claimEmployerEntity.setStateFileNumber(claimEmployerDetail.getStateFileNumber());
				claimEmployerEntity.setStateFileYr(claimEmployerDetail.getStateFileYr());
				claimEmployerEntity.setRfaId(claimEmployerDetail.getRfaId());
				claimEmployerEntity.setEmployerId(claimEmployerDetail.getEmployerId());
				claimEmployerEntity.setInsuranceId(claimEmployerDetail.getCarrierid());
				claimEmployerEntity.setAttorneyId(claimEmployerDetail.getAttorneyId());
				claimEmployerEntity.setTpaId(claimEmployerDetail.getTpaId());
				claimEmployerEntity.setIsUpdated(claimEmployerDetail.getIsUpdated());
				claimEmployerEntity.setLastUpdateDate(new Date());
				claimEmployerEntity.setDateOfInjury(claimEmployerDetail.getDateOfInjury());
				claimEmployerEntities.add(claimEmployerEntity);
			}
			
			
			
			for(ClaimEmployerEntity claimEmployerEntity : claimEmployerEntities){
				if(claimEmployerEntity.getStateFileNumber() == null || claimEmployerEntity.getStateFileNumber() == "" || claimEmployerEntity.getStateFileYr()=="" || claimEmployerEntity.getStateFileYr()==null){
					continue;
				}
				Date newDate = new Date();
				
				newSession = getSession();
				newSession.beginTransaction();
				
				StringBuilder sbQuery = new StringBuilder();
				
				sbQuery.append("SELECT CLM_ID ");
			
		 		sbQuery.append("FROM TNC_CT_CLM_EMPR_MSTR ");
					
				sbQuery.append("WHERE CLM_ID  = " + new Long(claimId));
				sbQuery.append(" AND  RFA_ID  = " + claimEmployerEntity.getRfaId());
				
				Query query = newSession.createSQLQuery(sbQuery.toString());
				List<BigDecimal> claimObjects = (List<BigDecimal>) query.list();
				
				if(CollectionUtils.isEmpty(claimObjects)){
				
					claimEmployerEntity.setClaimId(new Long(claimId));
				
					claimEmployerEntity.setCreateDate(newDate);
				
					claimEmployerEntity.setLastUpdateDate(newDate);
				
					newSession.saveOrUpdate(claimEmployerEntity);
			
					newSession.getTransaction().commit();
				}else{
					//newSession.update(claimInjuryDetailEntity);
					 query = newSession.createQuery("update ClaimEmployerEntity set lastUpdateDate = :lastUpdateDate, "
							 + " employerId = :employerId, " + " insuranceId = :insuranceId ," 	+ " attorneyId = :attorneyId, " + " dateOfInjury = :claimInjuryDate, " + " tpaId = :tpaId, " + " isUpdated = :isUpdated "+ " where claimId = :claimId and rfaId = :rfaId");
					query.setParameter("lastUpdateDate", new Date());
					query.setParameter("employerId", claimEmployerEntity.getEmployerId());
					query.setParameter("insuranceId", claimEmployerEntity.getInsuranceId());
					query.setParameter("attorneyId", claimEmployerEntity.getAttorneyId());
					query.setParameter("claimInjuryDate", claimEmployerEntity.getDateOfInjury());
					query.setParameter("tpaId", claimEmployerEntity.getTpaId());
					query.setParameter("isUpdated", claimEmployerEntity.getIsUpdated());
					query.setParameter("claimId", new Long(claimId));
					query.setParameter("rfaId", claimEmployerEntity.getRfaId());
					
					
					query.executeUpdate();
			
					newSession.getTransaction().commit();
				}
			}
			
		} catch (Exception e) {
			log.error("Error while updating a saveClaimInjuryDetails", e);
			throw new ApplicationException("Error while fetching Claim Employers", e);
		} finally {
			closeSession(newSession);
		}
		}
		return claimEmployerDetails;
	}

	@SuppressWarnings("unchecked")
	public EmployerEntity getEmployer(ClaimEmployerDetail claimEmployerDetail) throws ApplicationException {
		EmployerEntity employerEntity = null;
		Session newSession = null;
		Session newWCSSession = null;

		try {
			log.info("ClaimsDaoImpl::getEmployer => employerId: " + claimEmployerDetail.getEmployerId().toString());
			newSession = getSession();
			newSession.beginTransaction();
			List<EmployerEntity>  employerList = new ArrayList<EmployerEntity> ();
			if(claimEmployerDetail.getIsUpdated().equalsIgnoreCase("Y")){
				employerList = (List<EmployerEntity>) newSession.createCriteria(EmployerEntity.class)
					.add(Restrictions.eq("employerId", claimEmployerDetail.getEmployerId())).list();
			}
			if (employerList != null && employerList.size() > 0) {
				employerEntity = employerList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getEmployer => Unable to fetch employer: " + ex);
			throw new ApplicationException(messageUtil.message("crt.employer.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		
		if(null == employerEntity){
			try {
				
				newWCSSession = getWCSSession();
				newWCSSession.beginTransaction();
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT EMPR.EMPR_ID AS EMPR_ID,EMPR.EMPR_NME AS EMPR_NME, ");
				sbQuery.append("EMPR_ADDR.STR1 AS STR1, EMPR_ADDR.STR2 AS STR2, ");
				sbQuery.append("EMPR_ADDR.CTY_NME AS CTY_NME, EMPR_ADDR.ST_CDE AS ST_CDE, ");
				sbQuery.append("EMPR_ADDR.ZIP1 AS ZIP1, EMPR_ADDR.ZIP2 AS ZIP2, EMPR_ADDR.CNTY_CDE AS CNTY_CDE, EMPR_ADDR.PHNE AS PHNE, ");
				sbQuery.append("EMPR_ADDR.FAX AS FAX, EMPR_ADDR.EMAIL AS EMAIL,EMPR.FEIN AS FEIN ");
				
		 		sbQuery.append("FROM WCS.WCM056 EMPR ");
		 		sbQuery.append("INNER JOIN WCS.WCM272 INJURY ON INJURY.EMPR_ID = EMPR.EMPR_ID ");
				sbQuery.append("INNER JOIN WCS.WCM057 EMPR_ADDR ON EMPR_ADDR.ADDR_ID = INJURY.EMPR_ADDR_ID ");
				sbQuery.append("INNER JOIN WCS.WCM719 RFA ON RFA.CLM_TRAN_NBR = INJURY.CLM_TRAN_NBR ");
				sbQuery.append("WHERE EMPR.EMPR_ID  = " + claimEmployerDetail.getEmployerId());
				
				if(StringUtils.isNotEmpty(claimEmployerDetail.getStateFileNumber()) && StringUtils.isNotEmpty(claimEmployerDetail.getStateFileYr())) {
					sbQuery.append(" AND INJURY.ST_FILE_NBR  = " + claimEmployerDetail.getStateFileNumber());
					sbQuery.append("   AND INJURY.ST_FILE_YR  = " + claimEmployerDetail.getStateFileYr());
				} else {
					sbQuery.append(" AND RFA.RFA_ID  = " + claimEmployerDetail.getRfaId());
				}
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> employeeObjects = (List<Object[]>) query.list();
			
			
				
				List<EmployerEntity> employerList = new ArrayList<EmployerEntity>();
				for (Object[] object : employeeObjects) {
					employerEntity = new EmployerEntity();
					employerEntity.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					
					employerEntity.setEmployerName(TnCompUtil.nullCheck(object[1]));
					
					employerEntity.setAddress(TnCompUtil.nullCheck(object[2]));
					employerEntity.setAddress2(TnCompUtil.nullCheck(object[3]));		
					employerEntity.setCity(TnCompUtil.nullCheck(object[4]));
				
					employerEntity.setState(TnCompUtil.nullCheck(object[5]));
					
					employerEntity.setZip(TnCompUtil.nullCheck(object[6]));
					employerEntity.setZip2(TnCompUtil.nullCheck(object[7]));
					employerEntity.setCounty(TnCompUtil.nullCheck(object[8]));
					
					employerEntity.setWorkPhoneNo(TnCompUtil.nullCheck(object[9]));
					employerEntity.setFaxNo(TnCompUtil.nullCheck(object[10]));
					employerEntity.setEmail(TnCompUtil.nullCheck(object[11]));
					employerEntity.setFein(TnCompUtil.nullCheck(object[12]));
					employerList.add(employerEntity);
				}
				newWCSSession.getTransaction().commit();

				if(CollectionUtils.isNotEmpty(employerList)){
					employerEntity = employerList.get(0);
				}else {
					throw new ApplicationException(messageUtil.message("crt.employer.not.exist"));
				}
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getEmployer => Unable to fetch employer: " + ex);
				throw new ApplicationException(messageUtil.message("crt.claim.employer.fetch.error"), ex);
			} finally {
				closeSession(newWCSSession);
			}
		}
		return employerEntity;
	}

	@Override
	public InsuranceEntity getInsurance(ClaimEmployerDetail claimemployerDetail)
			throws ApplicationException {
		InsuranceEntity insuranceEntity = null;
		Session newSession = null;
		Session newWCSSession = null;
		try {
			log.info("ClaimsDaoImpl::getInsurance => insuranceId: " + claimemployerDetail.getCarrierid().toString());
			newSession = getSession();
			newSession.beginTransaction();
			List<InsuranceEntity> insuranceList = new ArrayList<InsuranceEntity>();
			if(claimemployerDetail.getIsUpdated().equalsIgnoreCase("Y")){
				insuranceList = (List<InsuranceEntity>) newSession
					.createCriteria(InsuranceEntity.class)
					.add(Restrictions.eq("insuranceId", claimemployerDetail.getCarrierid()))
					.list();
			}

			if (insuranceList != null && insuranceList.size() > 0) {
				insuranceEntity = insuranceList.get(0);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getInsurance => Unable to fetch insurance: " + ex);
			throw new ApplicationException(messageUtil.message("crt.insurance.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		
		if(null == insuranceEntity){
			try {
				if(claimemployerDetail.getStateFileNumber() == null || claimemployerDetail.getStateFileNumber() == "" || claimemployerDetail.getStateFileYr()=="" || claimemployerDetail.getStateFileYr()==null){
					log.error("ClaimsDaoImpl::getInsurance => Unable to fetch Employer Details for invalid State file number and state file year: " );
					throw new ApplicationException(messageUtil.message("claim.rfa.error"));
				}
				newWCSSession = getWCSSession();
				newWCSSession.beginTransaction();
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT CARR.CARR_ID AS CARR_ID,CARR.CARR_NME AS CARR_NME, ");
				sbQuery.append("CARR_ADDR.STR1 AS STR1, CARR_ADDR.STR2 AS STR2, ");
				sbQuery.append("CARR_ADDR.CTY_NME AS CTY_NME, CARR_ADDR.ST_CDE AS ST_CDE, ");
				sbQuery.append("CARR_ADDR.ZIP1 AS ZIP1, CARR_ADDR.ZIP2 AS ZIP2, CARR_ADDR.CNTY_CDE AS CNTY_CDE, CARR_ADDR.PHNE AS PHNE, ");
				sbQuery.append("CARR_ADDR.FAX AS FAX, CARR_ADDR.EMAIL AS EMAIL");
			
		 		sbQuery.append(" FROM WCS.WCM101 CARR ");
		 		sbQuery.append("INNER JOIN WCS.WCM272 INJURY ON INJURY.CARR_ID = CARR.CARR_ID ");
				sbQuery.append("LEFT JOIN WCS.WCM102 CARR_ADDR ON CARR_ADDR.CARR_ADDR_ID = INJURY.CARR_ADDR_ID ");
				sbQuery.append("WHERE CARR.CARR_ID  = " + claimemployerDetail.getCarrierid());
				sbQuery.append(" AND INJURY.ST_FILE_NBR  = " + claimemployerDetail.getStateFileNumber());
				sbQuery.append("   AND INJURY.ST_FILE_YR  = " + claimemployerDetail.getStateFileYr());
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> insuranceObjects = (List<Object[]>) query.list();
			
			
				
				List<InsuranceEntity> insuranceList = new ArrayList<InsuranceEntity>();
				for (Object[] object : insuranceObjects) {
					insuranceEntity = new InsuranceEntity();
					insuranceEntity.setInsuranceId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					
					insuranceEntity.setInsuranceName(TnCompUtil.nullCheck(object[1]));
					insuranceEntity.setAdjusterName("");
					
					insuranceEntity.setInsAddress(TnCompUtil.nullCheck(object[2]) );
					insuranceEntity.setInsAddress2(TnCompUtil.nullCheck(object[3]));	
					insuranceEntity.setInsCity(TnCompUtil.nullCheck(object[4]));
				
					insuranceEntity.setInsState(TnCompUtil.nullCheck(object[5]));
					
					insuranceEntity.setInsZip(TnCompUtil.nullCheck(object[6]));
					insuranceEntity.setInsZip2(TnCompUtil.nullCheck(object[7]));
					insuranceEntity.setCounty(TnCompUtil.nullCheck(object[8]));
					
					insuranceEntity.setWorkPhoneNo(TnCompUtil.nullCheck(object[9]));
					insuranceEntity.setFaxNo(TnCompUtil.nullCheck(object[10]));
					insuranceEntity.setInsEmail(TnCompUtil.nullCheck(object[11]));
				
					
					insuranceList.add(insuranceEntity);
				}
				
				if(CollectionUtils.isNotEmpty(insuranceList)){
					insuranceEntity = insuranceList.get(0);
				}else{
					insuranceEntity = new InsuranceEntity();
				}
				newWCSSession.getTransaction().commit();
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getInsurance => Unable to fetch employee: " + ex);
				throw new ApplicationException(messageUtil.message("crt.employee.fetch.error"), ex);
			} finally {
				closeSession(newWCSSession);
			}
		}
		return insuranceEntity;
	}

	@Override
	public TPAEntity getTPA(ClaimEmployerDetail claimemployerDetail)
			throws ApplicationException {
		TPAEntity tpaEntity = null;
		Session newSession = null;
		Session newWCSSession = null;
		try {
			log.info("ClaimsDaoImpl::getTPA => TPAiD: " + claimemployerDetail.getTpaId().toString());
			newSession = getSession();
			newSession.beginTransaction();
			List<TPAEntity> tpaList = new ArrayList<TPAEntity> ();
			if(claimemployerDetail.getIsUpdated().equalsIgnoreCase("Y")){
				tpaList = (List<TPAEntity>) newSession
						.createCriteria(TPAEntity.class).add(Restrictions.eq("tpaId", claimemployerDetail.getTpaId())).list();
			}

			if (tpaList != null && tpaList.size() > 0) {
				tpaEntity = tpaList.get(0);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getTPA => Unable to fetch insurance: " + ex);
			throw new ApplicationException(messageUtil.message("crt.tpa.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		
		if(null == tpaEntity){
			try {
				if(claimemployerDetail.getStateFileNumber() == null || claimemployerDetail.getStateFileNumber() == "" || claimemployerDetail.getStateFileYr()=="" || claimemployerDetail.getStateFileYr()==null){
					log.error("ClaimsDaoImpl::getTPA => Unable to fetch Employer Details for invalid State file number and state file year: " );
					throw new ApplicationException(messageUtil.message("claim.rfa.error"));
				}
				newWCSSession = getWCSSession();
				newWCSSession.beginTransaction();
				StringBuilder sbQuery = new StringBuilder();
			
				sbQuery.append("SELECT TPA.THRD_PARTY_ADM_ID AS THRD_PARTY_ADM_ID,TPA.THRD_PARTY_ADM_NME AS THRD_PARTY_ADM_NME, ");
				sbQuery.append("TPA_ADDR.STR1 AS STR1, TPA_ADDR.STR2 AS STR2, ");
				sbQuery.append("TPA_ADDR.CTY_NME AS CTY_NME, TPA_ADDR.ST_CDE AS ST_CDE, ");
				sbQuery.append("TPA_ADDR.ZIP1 AS ZIP1, TPA_ADDR.ZIP2 AS ZIP2, TPA_ADDR.CNTY_CDE AS CNTY_CDE, TPA_ADDR.PHNE AS PHNE, ");
				sbQuery.append("TPA_ADDR.FAX AS FAX, TPA_ADDR.EMAIL AS EMAIL ");
				
			
		 		sbQuery.append("FROM WCS.WCM122 TPA ");
		 		sbQuery.append("INNER JOIN WCS.WCM272 INJURY ON INJURY.TPA_ID = TPA.THRD_PARTY_ADM_ID ");
				sbQuery.append("LEFT JOIN WCS.WCM123 TPA_ADDR ON TPA_ADDR.THRD_PARTY_ADDR_ID = INJURY.TPA_ADDR_ID ");
				sbQuery.append("WHERE TPA.THRD_PARTY_ADM_ID   = " + claimemployerDetail.getTpaId());
				sbQuery.append(" AND INJURY.ST_FILE_NBR  = " + claimemployerDetail.getStateFileNumber());
				sbQuery.append("   AND INJURY.ST_FILE_YR  = " + claimemployerDetail.getStateFileYr());
				Query query = newWCSSession.createSQLQuery(sbQuery.toString());
				List<Object[]> tpaObjects = (List<Object[]>) query.list();
			
			
				
				List<TPAEntity> tpaList = new ArrayList<TPAEntity>();
				for (Object[] object : tpaObjects) {
					tpaEntity = new TPAEntity();
					if(!TnCompUtil.nullCheck(object[0]).equals("")){
						tpaEntity.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					}
					
					
					tpaEntity.setTpaName(TnCompUtil.nullCheck(object[1]));
					
					tpaEntity.setTpaAddress(TnCompUtil.nullCheck(object[2]));
					tpaEntity.setTpaAddress2(TnCompUtil.nullCheck(object[3]));
					tpaEntity.setAdjusterName("");
					tpaEntity.setTpaCity(TnCompUtil.nullCheck(object[4]));
				
					tpaEntity.setTpaState(TnCompUtil.nullCheck(object[5]));
					
					tpaEntity.setTpaZip(TnCompUtil.nullCheck(object[6]));
					tpaEntity.setTpaZip2(TnCompUtil.nullCheck(object[7]));
					tpaEntity.setCounty(TnCompUtil.nullCheck(object[8]));
					
					tpaEntity.setWorkPhoneNo(TnCompUtil.nullCheck(object[9]));
					tpaEntity.setFaxNo(TnCompUtil.nullCheck(object[10]));
					tpaEntity.setTpaEmail(TnCompUtil.nullCheck(object[11]));
					
					tpaList.add(tpaEntity);
				}
				newWCSSession.getTransaction().commit();
				if(CollectionUtils.isNotEmpty(tpaList)){
					tpaEntity = tpaList.get(0);
				}else {
					throw new ApplicationException(messageUtil.message("crt.employee.not.exist"));
				}
					
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::getTPA => Unable to fetch employee: " + ex);
				throw new ApplicationException(messageUtil.message("crt.employee.fetch.error"), ex);
			} finally {
				closeSession(newWCSSession);
			}
		}
		return tpaEntity;
	}

	@Override
	public void saveClaimInjuryDetail(ClaimEmployerEntity claimEmployerEntity)
			throws ApplicationException {
		
		Session newSession = null;
		try{
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createQuery("update ClaimEmployerEntity set employerId = :claimEmployerId, insuranceId= :insuranceId, attorneyId= :attorneyId,tpaId= :tpaId, isUpdated= :isUpdated,lastUpdateDate = :lastUpdateDate "
					+ " where claimId = :claimId and stateFileNumber = :stateFileNumber and stateFileYr = :stateFileYr and rfaId = :rfaId ");
			query.setParameter("claimEmployerId", claimEmployerEntity.getEmployerId());
			query.setParameter("insuranceId", claimEmployerEntity.getInsuranceId());
			query.setParameter("attorneyId", claimEmployerEntity.getAttorneyId());
			query.setParameter("tpaId", claimEmployerEntity.getTpaId());
			query.setParameter("isUpdated", claimEmployerEntity.getIsUpdated());
			query.setParameter("lastUpdateDate", new Date());
		
			query.setParameter("claimId", claimEmployerEntity.getClaimId());
			query.setParameter("stateFileNumber", claimEmployerEntity.getStateFileNumber());
			query.setParameter("stateFileYr", claimEmployerEntity.getStateFileYr());
			query.setParameter("rfaId", claimEmployerEntity.getRfaId());
			query.executeUpdate();
			newSession.getTransaction().commit();
	
	} catch (Exception ex) {
		log.error("ClaimsDaoImpl::saveClaimInjuryDetail => Unable to fetch employee: " + ex);
		throw new ApplicationException(messageUtil.message("crt.employee.fetch.error"), ex);
	} finally {
		closeSession(newSession);
	}
		
	}

	@Override
	public TPAEntity createOrUpdateTPA(TPAEntity tpaEntity)
			throws ApplicationException {
		Session newSession = null;
		TPAEntity tEntity = null;
		if(null != tpaEntity.getTpaId()){
			try {
				log.info("ClaimsDaoImpl::createOrUpdateTpa => tpaid: " + tpaEntity.getTpaId());
				newSession = getSession();
				newSession.beginTransaction();
				List<TPAEntity> tList = (List<TPAEntity>) newSession.createCriteria(TPAEntity.class)
						.add(Restrictions.eq("tpaId", tpaEntity.getTpaId())).list();

				if (tList != null && tList.size() > 0) {
					tEntity = tList.get(0);
				} 
				newSession.getTransaction().commit();
			} catch (Exception ex) {
				log.error("ClaimsDaoImpl::createOrUpdateEmployer => Unable to fetch tpa: " + ex);
				throw new ApplicationException(messageUtil.message("crt.attorney.fetch.error"), ex);
			} finally {
				closeSession(newSession);
			}
			}
		if(null == tEntity){
			tpaEntity.setTpaId(null);
			tpaEntity.setAction("New");
		}else{
			tpaEntity.setAction("Update");
		}
		try {
			log.info("ClaimsDaoImpl::createOrUpdateTPA => tpaEntity data=" + tpaEntity.toString());
			Date newDate = new Date();
			//tpaEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(tpaEntity.getAction())) {
				tpaEntity.setCreateDate(newDate);
				tpaEntity.setLastUpdateDate(newDate);
			} else {
				if(null != tEntity) {
					tpaEntity.setCreateDate(tEntity.getCreateDate());
				}
				tpaEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(tpaEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createOrUpdateInsurance => Unable to create/update tpa: " + ex);
			throw new ApplicationException(messageUtil.message("crt.insurance.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaEntity;
	}

	@Override
	public ClaimEmployerDetail getClaimEmployerDetail(
			ClaimEmployerDetail claimemployerDetail)
			throws ApplicationException {
		Session newSession = null;
		ClaimEmployerDetail claimEmployerDetail1 = null;
		try {
			
			if(claimemployerDetail.getStateFileNumber() == null || claimemployerDetail.getStateFileNumber() == "" || claimemployerDetail.getStateFileYr()=="" || claimemployerDetail.getStateFileYr()==null){
				log.error("ClaimsDaoImpl::getClaimEmployerDetail => Unable to fetch Employer Details for invalid State file number and state file year: " );
				throw new ApplicationException(messageUtil.message("claim.rfa.error"));
			}
			log.info("ClaimsDaoImpl::getClaimsList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.EMPR_ID, C.ATTY_ID,C.INS_ID, C.TPA_ID  "
					+ "FROM TNC_CT_CLM_EMPR_MSTR C ");
				
			
				sbQuery.append(" WHERE C.CLM_ID = " + claimemployerDetail.getClaimId());
				sbQuery.append(" AND C.ST_FILE_NBR = " + claimemployerDetail.getStateFileNumber());
				sbQuery.append(" AND C.ST_FILE_YR = " + claimemployerDetail.getStateFileYr());
				sbQuery.append(" AND C.RFA_ID = " + claimemployerDetail.getRfaId());
			
			List<ClaimEmployerDetail> claimEmployerDetails = new ArrayList<ClaimEmployerDetail>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				 claimEmployerDetail1 = new ClaimEmployerDetail();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claimEmployerDetail1.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					claimEmployerDetail1.setAttorneyId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					claimEmployerDetail1.setCarrierid(Long.parseLong(TnCompUtil.nullCheck(object[2])));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					claimEmployerDetail1.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				claimEmployerDetail1.setClaimId(claimemployerDetail.getClaimId());
				claimEmployerDetail1.setStateFileNumber(claimemployerDetail.getStateFileNumber());
				claimEmployerDetail1.setStateFileYr(claimemployerDetail.getStateFileYr());
				claimEmployerDetail1.setRfaId(claimemployerDetail.getRfaId());
				claimEmployerDetails.add(claimEmployerDetail1);
			}
			if(CollectionUtils.isNotEmpty(claimEmployerDetails)){
				claimemployerDetail = claimEmployerDetails.get(0);
			}else{
				claimemployerDetail = null;
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimEmployerDetail => Unable to fetch claims: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimemployerDetail;
		
	}

	
	public PartyAdditionalIssuesInclusionEntity createDCNAIParty
	(PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntity, Long dcnAIId) throws ApplicationException {
		Session newSession = getSession();
		partyAdditionalIssuesInclusionEntity.setCreateDate(new Date());
		partyAdditionalIssuesInclusionEntity.setLastUpdateDate(new Date());
		try {
			newSession.beginTransaction();
			newSession.save(partyAdditionalIssuesInclusionEntity);
			Query query = newSession.createQuery("update DCNAIEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy " + " where dcnAIId = :dcnAIId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", partyAdditionalIssuesInclusionEntity.getCreateBy());
			query.setParameter("dcnAIId", partyAdditionalIssuesInclusionEntity.getDcnAIId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while creating a DCNAI Party", e);
			throw new ApplicationException(messageUtil.message("claim.dcnai.save.error"), e);
		} finally {
			closeSession(newSession);
		}
		log.info("DCN Additional Issues Party created, PartyId is " + partyAdditionalIssuesInclusionEntity.getPartyId());
		return partyAdditionalIssuesInclusionEntity;
	}
	
	public void updateDCNAIParty(PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntity) throws ApplicationException {
		Session newSession = getSession();
		partyAdditionalIssuesInclusionEntity.setLastUpdateDate(new Date());
		try {
			newSession.beginTransaction();
			newSession.update(partyAdditionalIssuesInclusionEntity);
			Query query = newSession.createQuery("update DCNAIEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy " + " where dcnAIId = :dcnAIId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", partyAdditionalIssuesInclusionEntity.getCreateBy());
			query.setParameter("dcnAIId", partyAdditionalIssuesInclusionEntity.getDcnAIId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while creating a DCNAI Party", e);
			throw new ApplicationException(messageUtil.message("claim.dcnai.save.error"), e);
		} finally {
			closeSession(newSession);
		}
	}
	
	public List<PartyAdditionalIssuesInclusionEntity> getDCNAIPartyListByDCNAIId(Long dcnAIId) throws ApplicationException {
		Session newSession = getSession();
		List<PartyAdditionalIssuesInclusionEntity> list = new ArrayList<PartyAdditionalIssuesInclusionEntity>();
		try {
			newSession.beginTransaction();
						
			Query query = newSession.createQuery("from PartyAdditionalIssuesInclusionEntity P where P.dcnAIId = :dcnAIId");
			query.setParameter("dcnAIId", dcnAIId);
			list = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while getting a DCNAI Party", e);
			throw new ApplicationException(messageUtil.message("claim.dcnai.fetch.error"), e);
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	public Long removeDCNAIParty(Long partyId) throws ApplicationException {
		Session newSession = getSession();
		try {
			log.info("ClaimsDaoImpl::removeDCNAIParty");
			newSession.beginTransaction();
			
			PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntity = new PartyAdditionalIssuesInclusionEntity();
			partyAdditionalIssuesInclusionEntity.setPartyId(partyId);
			
	
			newSession.delete(partyAdditionalIssuesInclusionEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::removeDCNAIParty => Unable to delete PartyAdditionalIssuesInclusionEntity: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return partyId;
	}
	
	
	public Long removeDCNAIPartyDates(Long partyDatesId) throws ApplicationException {
		Session newSession = getSession();
		try {
			log.info("ClaimsDaoImpl::removeDCNAIDates");
			newSession.beginTransaction();
			
			/*PartyAdditionalIssuesDates partyAdditionalIssuesDates = new PartyAdditionalIssuesDates();
			partyAdditionalIssuesDates.setPartyDatesId(partyDatesId);
			
	
			newSession.delete(partyAdditionalIssuesDates);*/
			Query query = newSession.createSQLQuery("delete from TNC_PRTY_ADD_ISS_DTE_MSTR "
					+ " where PRTY_DTE_ID=:partyDatesId")
				.setLong("partyDatesId", partyDatesId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::removeDCNAIDates => Unable to delete partyAdditionalIssuesDates: " + ex);
			throw new ApplicationException(messageUtil.message("claim.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return partyDatesId;
	}
	
	public PartyAdditionalIssuesDatesEntity createDCNAIPartyDates
	(PartyAdditionalIssuesDatesEntity partyAdditionalIssuesDatesEntity, Long partyId) throws ApplicationException {
		Session newSession = getSession();
		partyAdditionalIssuesDatesEntity.setCreateDate(new Date());
		partyAdditionalIssuesDatesEntity.setLastUpdateDate(new Date());
		try {
			newSession.beginTransaction();
			newSession.save(partyAdditionalIssuesDatesEntity);
			Query query = newSession.createQuery("update PartyAdditionalIssuesInclusionEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy " + " where partyId = :partyId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", partyAdditionalIssuesDatesEntity.getCreateBy());
			query.setParameter("partyId", partyAdditionalIssuesDatesEntity.getPartyId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while creating a DCNAI Party Dates", e);
			throw new ApplicationException(messageUtil.message("claim.dcnai.save.error"), e);
		} finally {
			closeSession(newSession);
		}
		log.info("DCN Additional Issues Party Dates created, PartyDatesId is " + partyAdditionalIssuesDatesEntity.getPartyDatesId());
		return partyAdditionalIssuesDatesEntity;
	}
	public void updateDCNAIPartyDates(PartyAdditionalIssuesDatesEntity partyAdditionalIssuesDatesEntity) throws ApplicationException {
		Session newSession = getSession();
		partyAdditionalIssuesDatesEntity.setLastUpdateDate(new Date());
		try {
			newSession.beginTransaction();
			newSession.update(partyAdditionalIssuesDatesEntity);
			Query query = newSession.createQuery("update PartyAdditionalIssuesInclusionEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy " + " where partyId = :partyId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", partyAdditionalIssuesDatesEntity.getCreateBy());
			query.setParameter("partyId", partyAdditionalIssuesDatesEntity.getPartyId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while creating a DCNAI Party Dates", e);
			throw new ApplicationException(messageUtil.message("claim.dcnai.save.error"), e);
		} finally {
			closeSession(newSession);
		}
	}
	public List<PartyAdditionalIssuesDatesEntity> getDCNAIPartyDatesListByPartyId(Long partyId) throws ApplicationException {
		Session newSession = getSession();
		List<PartyAdditionalIssuesDatesEntity> list = new ArrayList<PartyAdditionalIssuesDatesEntity>();
		try {
			newSession.beginTransaction();
						
			Query query = newSession.createQuery("from PartyAdditionalIssuesDatesEntity P where P.partyId = :partyId");
			query.setParameter("partyId", partyId);
			list = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while getting a DCNAI Party Dates", e);
			throw new ApplicationException(messageUtil.message("claim.dcnai.fetch.error"), e);
		} finally {
			closeSession(newSession);
		}
		return list;
	}

	@Override
	public void updateClaimStatus(ClaimEntity claimEntity) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("update ClaimEntity set docketStatusCode = :docketStatusCode,  ");
			if(null != claimEntity.getMostStatusCode()){
				sb.append("mostStatusCode = :mostStatusCode, ");
			}
			sb.append(" lastUpdateDate = :lastUpdateDate ");
			sb.append(" where claimId = :claimId ");
			Query query = newSession.createQuery(sb.toString());
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("docketStatusCode", claimEntity.getDocketStatusCode());
			if(null != claimEntity.getMostStatusCode()){
				query.setParameter("mostStatusCode", claimEntity.getMostStatusCode());
			}
			query.setParameter("claimId", claimEntity.getClaimId());
		
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot update Claim - " + claimEntity.getClaimId(), e);
			throw new ApplicationException("Cannot update Claim - " + claimEntity.getClaimId(), e);
		} finally {
			closeSession(newSession);
	}
	}
	
	
		@Override
	public List<Claim> getMostADWorkList(AdvanceSearch advanceSearch)
			throws ApplicationException {
		List<Claim> claimsList = null;
		Session newSession = null;
		try {
			//log.info("ClaimsDaoImpl::getClaimsListForUser - " + userId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CLM_ID, C.DCKT_NBR,  "
					+ "S.STA_DESC AS DOCKETSTATUS,E.FRST_NME AS EMPLOYEEFIRSTNAME,E.LAST_NME AS EMPLOYEELASTNAME, C.LAST_UPDT_DTE,C.DCKT_STA_CDE,C.MOST_STA_CDE,S1.STA_DESC AS MOSTSTATUS, C.TRIAL_STA_CDE, S2.STA_DESC AS TRIALSTATUS, C.PBD_RCV_DTE, C.DCN_RCV_DTE, C.DTE_FRST_APPL_RCV, C.TRIAL_CT_ASGN_JUD,U.FRST_NME AS TCJUDGEFIRSTNAME,U.LAST_NME AS TCJUDGELASTNAME, SUMM.EVNT_DTE, SUMM.EVNT_DESC, C.MED, U2.FRST_NME AS MEDFIRSTNAME,U2.LAST_NME AS MEDLASTNAME  FROM TNC_CT_CLM_MSTR C "
					+ "LEFT OUTER JOIN TNC_CT_EMPL_MSTR E ON E.EMPL_ID=C.EMPL_ID "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S ON S.STA_CDE=C.DCKT_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S1 ON S1.STA_CDE=C.MOST_STA_CDE "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR S2 ON S2.STA_CDE=C.TRIAL_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U ON U.USER_ID=C.TRIAL_CT_ASGN_JUD "
					+ "LEFT OUTER JOIN TNC_MAIN_USER_MSTR U2 ON U2.USER_ID=C.MED "
					+ "LEFT OUTER JOIN TNC_MAIN_CLM_SUMM_MSTR SUMM ON C.CLM_ID = SUMM.CLM_ID  "
					+ "  AND SUMM.CLM_SUMM_ID = (SELECT MAX(SUMM2.CLM_SUMM_ID) FROM TNC_MAIN_CLM_SUMM_MSTR SUMM2 WHERE C.CLM_ID=SUMM2.CLM_ID GROUP BY C.CLM_ID) "
					+ " WHERE ");
		if(StringUtils.isNotEmpty(advanceSearch.getModuleName())){
			if(advanceSearch.getModuleName().equalsIgnoreCase("Most-DCN")){
				
				
				sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL");
			}else if(advanceSearch.getModuleName().equals("TC")){
					
				sbQuery.append("   C.DCKT_STA_CDE = ANY ('DRV','DS','TCDR','AR','ARS','ARAB','ARSC','ARR','ADR','TCADR','TCJA','TCIP','SCHD','RSCHD','ABIP','DKTC','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL");
			}else if(advanceSearch.getModuleName().equals("AB")){
					
				sbQuery.append("  C.DCKT_STA_CDE = ANY ('ABIP','DKTC','REOP') AND  C.TRIAL_STA_CDE IS NOT NULL AND  C.DTE_FRST_APPL_RCV IS NOT NULL AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')");	
				
				
				if(advanceSearch.getModuleRole().equalsIgnoreCase("SC Clerk")){	
					
					sbQuery.append("  AND C.CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS' AND SCHD_ID IN (SELECT SCHD_ID FROM TNC_TC_DCSN_MSTR  "
						+ "WHERE TC_DCSN_ID IN (SELECT TC_DCSN_ID FROM TNC_TC_DCSN_DTL_MSTR WHERE APPL_PLC = 'TN Supreme Court')))");
				}
			
			}else{
				sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL");
			}
		}else{
				sbQuery.append("  C.DCKT_STA_CDE IS NOT NULL");
			}
			
			if(StringUtils.isNotEmpty(advanceSearch.getLoginUserId()) && StringUtils.isNotEmpty(advanceSearch.getModuleName())){
				if(advanceSearch.getModuleName().equalsIgnoreCase("Most-DCN")){
					advanceSearch.setModuleName("MOST-DCN");
				}else if(advanceSearch.getModuleName().equals("TC")){
					advanceSearch.setModuleName("Courts");
				}else{
					advanceSearch.setModuleName("Appeals");
				}
				String assignedrole = userDao.getAssignedRole(advanceSearch.getLoginUserId(), advanceSearch.getModuleName());
				if(assignedrole.equals("TC Judge")){
					sbQuery.append( " and  TRIAL_CT_ASGN_JUD = '"+advanceSearch.getLoginUserId()+"'"); 
				}else if(advanceSearch.getModuleName().equalsIgnoreCase("Courts") && assignedrole.equals("Legal Assistant")){
					sbQuery.append( " and  TRIAL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE  MDUL_ID = 3 and USER_ID = '"+advanceSearch.getLoginUserId()+"')"); 
				}else if(assignedrole.equals("AB Judge")){
					sbQuery.append( " and  APPL_CT_ASGN_JUD = '"+advanceSearch.getLoginUserId()+"'"); 
				}else if(advanceSearch.getModuleName().equalsIgnoreCase("Appeals") && assignedrole.equals("Legal Assistant")){
					sbQuery.append( " and  APPL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE  MDUL_ID = 4 and USER_ID = '"+advanceSearch.getLoginUserId()+"')"); 
				}else{
					String query0 = "";
					String module = advanceSearch.getModuleName();
					String userId = advanceSearch.getLoginUserId();
					String role = userDao.getAssignedRole(advanceSearch.getLoginUserId(), module);
					if(checkMostUser(module, role)){
						boolean isMostUser = true;
						query0 = " AND ( C.CRTE_BY = '"+userId+"' OR C.MED = '"+userId+"')  ";
					} else if(checkMostSupervisor(module, role)){
						boolean isMostSupervisor = true;
						query0 = " AND (( C.CRTE_BY IN ((SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"') UNION (SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = '"+userId+"')))  OR (C.MED IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"')))  ";
					} else if(checkMostDirector(module, role)){
						boolean isMostDirector = true;
						query0 = " AND (( C.CRTE_BY IN ((SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"')) UNION (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"') UNION (SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = '"+userId+"')))  OR C.MED IN ( (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"'))))  ";
					} else if(checkMostSearchViewUser(module,role)){
						query0 = "  ";
					
					} else if(checkMostJudgeUser(module, role)){
						boolean isMostJudge = true;
						query0 = " AND (C.TRIAL_CT_ASGN_JUD = '"+userId+"'   OR C.APPL_CT_ASGN_JUD = '"+userId+"'))  ";
					} else if(checkTCJudgeUser(module, role)){

						boolean isTCJudgeUser = true;
						query0 = " AND ( C.TRIAL_CT_ASGN_JUD = '"+userId+"')  ";
					} else if(checkTCJudgeLAUser(module, role)){
						boolean isTCJudgeLAUser = true;


						query0 = "  C.TRIAL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID = "+userId+" AND MDUL_ID = 3) AND ";
					}else{
						query0 = "  ";
					}
					sbQuery.append(query0);
					
					//sbQuery.append("  AND C.CRTE_BY =  '"+ advanceSearch.getLoginUserId()+"' ");
				}
			}
			
			if(StringUtils.isNotEmpty(advanceSearch.getDocketStatusCode())){
				sbQuery.append("  AND  C.DCKT_STA_CDE = '"+advanceSearch.getDocketStatusCode() +"'");
			}
			if(StringUtils.isNotEmpty(advanceSearch.getMostStatusCode())){
				sbQuery.append("  AND  C.MOST_STA_CDE = '"+advanceSearch.getMostStatusCode() +"'");
			}
			if(StringUtils.isNotEmpty(advanceSearch.getTcStatusCode())){
				sbQuery.append("  AND  C.TRIAL_STA_CDE = '"+advanceSearch.getTcStatusCode() +"'");
			}
			if(StringUtils.isNotEmpty(advanceSearch.getDocketNo())){
				sbQuery.append(" AND  C.DCKT_NBR = '"+advanceSearch.getDocketNo() +"'");
			}
			if(StringUtils.isNotEmpty(advanceSearch.getPbdRecDateFrom()) && StringUtils.isNotEmpty(advanceSearch.getPbdRecDateTo())){
				sbQuery.append(" AND PBD_RCV_DTE BETWEEN TO_DATE('"+advanceSearch.getPbdRecDateFrom() 
						+"', 'mm-dd-yyyy') AND TO_DATE('"+advanceSearch.getPbdRecDateTo()+ "', 'mm-dd-yyyy')");
			}
			if(StringUtils.isNotEmpty(advanceSearch.getDcnRecDateFrom()) && StringUtils.isNotEmpty(advanceSearch.getDcnRecDateTo())){
				sbQuery.append(" AND DCN_RCV_DTE BETWEEN TO_DATE('"+advanceSearch.getDcnRecDateFrom() 
						+"', 'mm-dd-yyyy') AND TO_DATE('"+advanceSearch.getDcnRecDateTo()+ "', 'mm-dd-yyyy')");
			}
			if(advanceSearch.getTrialCtAssignedJudge() != null && advanceSearch.getTrialCtAssignedJudge().length > 0 && StringUtils.isNotEmpty(advanceSearch.getActAs()) && advanceSearch.getActAs().equals("LGS")){
				String tcJudge = "";
				for(int i=0; i<advanceSearch.getTrialCtAssignedJudge().length; i++){
					
					tcJudge += "'" + advanceSearch.getTrialCtAssignedJudge()[i] + "'";
					if(advanceSearch.getTrialCtAssignedJudge().length > 0 && i < advanceSearch.getTrialCtAssignedJudge().length-1){
						tcJudge += ",";
					}
				}
				sbQuery.append(" AND  C.TRIAL_CT_ASGN_JUD IN ("+tcJudge+")");
			}
			
			if(advanceSearch.getAppealCtAssignedJudge() != null && advanceSearch.getAppealCtAssignedJudge().length > 0 && StringUtils.isNotEmpty(advanceSearch.getActAs()) && advanceSearch.getActAs().equals("LGS")){
				String abJudge = "";
				for(int i=0; i<advanceSearch.getAppealCtAssignedJudge().length; i++){
					
					abJudge += "'" + advanceSearch.getAppealCtAssignedJudge()[i] + "'";
					if(advanceSearch.getAppealCtAssignedJudge().length > 0 && i < advanceSearch.getAppealCtAssignedJudge().length-1){
						abJudge += ",";
					}
				}
				sbQuery.append(" AND  C.APPL_CT_ASGN_JUD IN ("+abJudge+")");
			}
			
			if(StringUtils.isNotEmpty(advanceSearch.getTcAssignedJudgeDatefrom()) && StringUtils.isNotEmpty(advanceSearch.getTcAssignedJudgeDateTo())){
				sbQuery.append(" AND DTE_ASGN_TRIAL_CT_JUD BETWEEN TO_DATE('"+advanceSearch.getTcAssignedJudgeDatefrom() 
						+"', 'mm-dd-yyyy') AND TO_DATE('"+advanceSearch.getTcAssignedJudgeDateTo()+ "', 'mm-dd-yyyy')");
			}
			
			if(StringUtils.isNotEmpty(advanceSearch.getAbAssignedJudgeDatefrom()) && StringUtils.isNotEmpty(advanceSearch.getAbAssignedJudgeDateTo())){
				sbQuery.append(" AND DTE_ASGN_APPL_CT_JUD BETWEEN TO_DATE('"+advanceSearch.getAbAssignedJudgeDatefrom() 
						+"', 'mm-dd-yyyy') AND TO_DATE('"+advanceSearch.getAbAssignedJudgeDateTo()+ "', 'mm-dd-yyyy')");
			}

			claimsList = new ArrayList<Claim>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query =  null;
			/*if(status.equals("1") || (StringUtils.isNotEmpty(statusType) && statusType.equals("Most")) ){
				query = newSession.createSQLQuery(sbQuery.toString())
						.setString("userId", userId);
			}else{*/
				query = newSession.createSQLQuery(sbQuery.toString());
				
			//}
			
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				Claim claim = new Claim();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					claim.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				claim.setDocketNo(TnCompUtil.nullCheck(object[1]));
			
				
				claim.setDocketStatusDesc(TnCompUtil.nullCheck(object[2]));
				Employee employee = new Employee();
				employee.setFirstName(TnCompUtil.nullCheck(object[3]));
				employee.setLastName(TnCompUtil.nullCheck(object[4]));
				if (object[5] != null) {
					claim.setLastUpdateDate((Date) object[5]);
					//setClaimExpirationStatus(claim);
				}
				claim.setEmployeeFirstName(TnCompUtil.nullCheck(object[3]));
				claim.setEmployeeLastName(TnCompUtil.nullCheck(object[4]));
				claim.setEmployee(employee);
				claim.setDocketStatusCode(TnCompUtil.nullCheck(object[6]));
				claim.setMostStatusCode(TnCompUtil.nullCheck(object[7]));
				claim.setMostStatusDesc(TnCompUtil.nullCheck(object[8]));
				claim.setTcStatusCode(TnCompUtil.nullCheck(object[9]));
				claim.setTcStatusDesc(TnCompUtil.nullCheck(object[10]));
				if(null != object[11]){
					claim.setPbdRecDate(format.format((Date)object[11]));
				}
				if(object[12]!=null){
		    		claim.setDcnRecDate(format.format((Date)object[12]));
				}
				if(object[13]!=null){
		    		claim.setDateFirstAppealReceived(format.format((Date)object[13]));
				}
				claim.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[14]));
				claim.setTrialCtAssignedJudgeName(TnCompUtil.nullCheck(object[15]));
				claim.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName() +" " +TnCompUtil.nullCheck(object[16]));
				
				
				if(object[17]!=null){
					claim.setLatestEventDate(format.format((Date)object[17]));
				}
				claim.setLatestEventDescription(TnCompUtil.nullCheck(object[18]));
				claim.setMediator(TnCompUtil.nullCheck(object[19]));
				claim.setMediatorName(TnCompUtil.nullCheck(object[20]));
				claim.setMediatorName(claim.getMediatorName() +" " +TnCompUtil.nullCheck(object[21]));
				
				
				claimsList.add(claim);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::getClaimsListForUser => Unable to fetch claims: " + ex);
			throw new ApplicationException("Error while Fetch Claims - Advance Search", ex);
		} finally {
			closeSession(newSession);
		}
		return claimsList;

	}
	
	@Override
	public void updateClaimAppealSubmittedDate(ClaimEntity claimEntity) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("update ClaimEntity set dateFirstAppealReceived = :dateFirstAppealReceived  ");
			sb.append(" where claimId = :claimId ");
			Query query = newSession.createQuery(sb.toString());
			query.setParameter("dateFirstAppealReceived", claimEntity.getDateFirstAppealReceived());
			query.setParameter("claimId", claimEntity.getClaimId());
		
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot updateClaimAppealSubmittedDate - " + claimEntity.getClaimId(), e);
			throw new ApplicationException("Cannot updateClaimAppealSubmittedDate - " + claimEntity.getClaimId(), e);
		} finally {
			closeSession(newSession);
	}
	}
	
	
	@Override
	public String getParamValue(String paramName) throws ApplicationException {
		Session newSession = getSession();
		String paramValue = "";
		Query query = null;
		try {
			newSession.beginTransaction();
			query = newSession.createQuery("select parmVal from TNCompParamEntity where parmName = :parmName ");
			query.setString("parmName", paramName);
			paramValue =  (String) query.uniqueResult();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while fetching TNComp Param Value ", e);
			throw new ApplicationException("Error while fetching TNComp Param Value", e);
		} finally {
			closeSession(newSession);
		}
		return paramValue;
	}
	
	
	@Override
	public boolean validateExternalEmployee(ExternalUserEntity extUser) throws ApplicationException {
		Session newSession = getSession();
		boolean validEmployee = false;
		try {
			newSession.beginTransaction();

			List<EmployeeEntity> eList = (List<EmployeeEntity>) newSession.createCriteria(EmployeeEntity.class)
					.add(Restrictions.eq("ssn", extUser.getSsn()))
							.add(Restrictions.eq("dob", extUser.getDob())).list();

			if (eList != null && eList.size() > 0) {
				validEmployee = true;
			} 
		
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot validateExternalEmployee - " + extUser.getDob(), e);
			throw new ApplicationException("Cannot validateExternalEmployee - " + extUser.getDob(), e);
		} finally {
			closeSession(newSession);
		}
		return validEmployee;
	}
	
	@Override
	public boolean validateExternalEmployer(ExternalUserEntity extUser) throws ApplicationException {
		Session newSession = getSession();
		boolean validEmployer = false;
		try {
			newSession.beginTransaction();

			List<EmployerEntity> eList = (List<EmployerEntity>) newSession.createCriteria(EmployerEntity.class)
					.add(Restrictions.eq("fein", extUser.getFein()+" ")).list();

			if (eList != null && eList.size() > 0) {
				validEmployer = true;
			} 
		
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot validateExternalEmployer - " + extUser.getFein(), e);
			throw new ApplicationException("Cannot validateExternalEmployer - " + extUser.getFein(), e);
		} finally {
			closeSession(newSession);
		}
		return validEmployer;
	}
	
	@Override
	public boolean validateExternalAttorney(ExternalUserEntity extUser) throws ApplicationException {
		Session newSession = getSession();
		boolean validAttorney = false;
		try {
			newSession.beginTransaction();

			List<AttorneyEntity> eList = (List<AttorneyEntity>) newSession.createCriteria(AttorneyEntity.class)
					.add(Restrictions.eq("bpr", extUser.getBpr())).list();

			if (eList != null && eList.size() > 0) {
				validAttorney = true;
			} 
		
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot validateExternalAttorney - " + extUser.getBpr(), e);
			throw new ApplicationException("Cannot validateExternalAttorney - " + extUser.getBpr(), e);
		} finally {
			closeSession(newSession);
		}
		return validAttorney;
	}

	
	@Override
	public boolean validateDocketNumber(ExternalUserRequestDocketAccessEntity extUserDocReq) throws ApplicationException {
		Session newSession = getSession();
		boolean validDocketNumber = false;
		try {
			newSession.beginTransaction();

			List<ClaimEntity> eList = (List<ClaimEntity>) newSession.createCriteria(ClaimEntity.class)
					.add(Restrictions.eq("docketNo", extUserDocReq.getDocketNo())).list();

			if (eList != null && eList.size() > 0) {
				validDocketNumber = true;
			} 
		
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot validateDocketNumber - " + extUserDocReq.getDocketNo(), e);
			throw new ApplicationException("Cannot validateDocketNumber - " + extUserDocReq.getDocketNo(), e);
		} finally {
			closeSession(newSession);
		}
		return validDocketNumber;
	}

	
	@Override
	public void createCaseSummaryRecord(ClaimSummaryEntity claimSummaryEntity) throws ApplicationException {
		Session newSession = getSession();
		try {
			
			log.info("ClaimsDaoImpl::createCaseSummaryRecord => claimSummaryEntity data=" + claimSummaryEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
		
			newSession.beginTransaction();
			if(claimSummaryEntity.getCreateDate() == null)
				claimSummaryEntity.setCreateDate(newDate);
			if(claimSummaryEntity.getLastUpdateDate() == null)
				claimSummaryEntity.setLastUpdateDate(newDate);
			
			newSession.save(claimSummaryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimsDaoImpl::createCaseSummaryRecord => Unable to create ClaimSummary: " + ex);
			throw new ApplicationException(messageUtil.message("crt.claim.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		
	}
	
	@Override
	public List<ClaimSummaryEntity> getClaimSummaryEntityList(Long claimId)
			throws ApplicationException {
		Session newSession = getSession();
		List<ClaimSummaryEntity> list = new ArrayList<ClaimSummaryEntity>();
		try {
			newSession.beginTransaction();
			list = (List<ClaimSummaryEntity>) newSession.createCriteria(ClaimSummaryEntity.class)
					.add(Restrictions.eq("claimId", claimId))	
					.addOrder(Order.desc("claimSummaryId"))
					.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ClaimsDaoImpl::getClaimSummaryEntityList => Unable to fetch claimSummary list ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	@Override
	public List<ClaimSummaryEntity> getClaimSummaryEntityListAsc(Long claimId)
			throws ApplicationException {
		Session newSession = getSession();
		List<ClaimSummaryEntity> list = new ArrayList<ClaimSummaryEntity>();
		try {
			newSession.beginTransaction();
			list = (List<ClaimSummaryEntity>) newSession.createCriteria(ClaimSummaryEntity.class)
					.add(Restrictions.eq("claimId", claimId))	
					.addOrder(Order.asc("claimSummaryId"))
					.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ClaimsDaoImpl::getClaimSummaryEntityList => Unable to fetch claimSummary list ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}

}
	
