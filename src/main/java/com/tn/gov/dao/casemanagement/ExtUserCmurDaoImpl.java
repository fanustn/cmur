 package com.tn.gov.dao.casemanagement;

//import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
//import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
//import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
//import org.springframework.web.multipart.MultipartFile;

import com.tn.gov.UserUtil;
import com.tn.gov.dao.ExternalUserDao;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessHistoryEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.ExtUserRqstCmurAccessMstrEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
//import com.tn.gov.entity.most.AllReqWorklistKeysEntity;
import com.tn.gov.exception.ApplicationException;
//import com.tn.gov.model.Attachment;
//import com.tn.gov.model.ExternalUserRequestDocketAccess;
//import com.tn.gov.model.FormType;
//import com.tn.gov.model.WCSubType;
//import com.tn.gov.model.WCType;
import com.tn.gov.model.casemanagement.CMURDocketAccess;
//import com.tn.gov.model.most.WorklistFormEntry;
//import com.tn.gov.service.casemanagement.ExtUserCmurPortalService;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.MessagesUtil;


@Repository("ExtUserCmurDao")
@Transactional
public class ExtUserCmurDaoImpl extends CustomHibernateDaoSupport implements ExtUserCmurDao {

	private static final Logger log = LogManager.getLogger(ExtUserCmurDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	/*
	 * @Autowired private ExternalUserDao externalUserDao;
	 */
	private final ExternalUserDao externalUserDao;
	
	@Autowired
	public ExtUserCmurDaoImpl (@Lazy ExternalUserDao externalUserDao) {
		this.externalUserDao= externalUserDao;
	}
	
	@Override
	public List<CMURDocketAccess> fetchRequestDocketAccessList(String cmURInd) throws ApplicationException {
		
		Session newSession= null;	
		List<CMURDocketAccess> returnVal = null;
		List<ExternalUserRequestDocketAccessEntity> newAccessList = null;
		try {			
			newSession=getSession();
			newAccessList = (List<ExternalUserRequestDocketAccessEntity>) 
					newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)	
					.add(Restrictions.eq("cmURInd", cmURInd))
					.list();	
			
			if (newAccessList != null && newAccessList.size() > 0) {
				returnVal = new ArrayList<CMURDocketAccess>();
				
				for(ExternalUserRequestDocketAccessEntity entity : newAccessList) {
					CMURDocketAccess da = new CMURDocketAccess();
					da.setEntity(entity);
					da.setUser(externalUserDao.getUserDetails(entity.getUserId()));
					returnVal.add(da);
				}
				return returnVal;
			}			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::getExtUserReqDocketAccessList => Unable to fetch user: " + ex);
			throw new ApplicationException("ExternalUserDaoImpl::getExtUserReqDocketAccessList => Unable to fetch user: ", ex);
		} finally{
			closeSession(newSession);
		}
		return returnVal;
		
	
	}

	@Override
	public CMURDocketAccess fetchRequestDocketAccess(Long requestId) throws ApplicationException {
		CMURDocketAccess returnVal = new CMURDocketAccess();
		
		Session newSession = null;
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		
		try {
			log.info("ExternalUserDaoImpl::getAccessReqDetails => requestId: " + requestId);
			newSession = getSession();	
			ExternalUserRequestDocketAccessEntity extUserReqDocketAccessEntity = null;		
			List<ExternalUserRequestDocketAccessEntity> extUserReqDocketAccessList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
					.add(Restrictions.eq("requestAccessId", requestId)).list();
			if (extUserReqDocketAccessList != null && extUserReqDocketAccessList.size() > 0) {
				extUserReqDocketAccessEntity = extUserReqDocketAccessList.get(0);
				//validate the user with the case.				
				if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Employer") 
						&& !isValidEmployerForCase(extUserReqDocketAccessEntity)){					
					returnVal.setIsAccessEligible(false);
				
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Employee") 
						&& !isValidEmployeeForCase(extUserReqDocketAccessEntity)){
					returnVal.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Attorney") 
						&& !isValidAttorneyForCase(extUserReqDocketAccessEntity)){
					returnVal.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Legal Assistant") 
						&& !isValidAttorneyForCase(extUserReqDocketAccessEntity)){
					returnVal.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("SIF Attorney") 
						&& !isValidSIFAttorneyForCase(extUserReqDocketAccessEntity)){
					returnVal.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Insurance Carrier") 
						&& !isValidINSForCase(extUserReqDocketAccessEntity)){
					returnVal.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("TPA") 
						&& !isValidTPAForCase(extUserReqDocketAccessEntity)){
					returnVal.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Ombudsman") 
						&& !isValidOmbudsmanForCase(extUserReqDocketAccessEntity)){
					returnVal.setIsAccessEligible(false);
				}else{
					returnVal.setIsAccessEligible(true);
				}
				
				
		    	extUserReqDocketAccessEntity.setIsGrantedAccess(extUserReqDocketAccessEntity.getApprovalNote() == null
		    			&& extUserReqDocketAccessEntity.getRejectionNote() == null ? null : extUserReqDocketAccessEntity.getIsGrantedAccess());
				returnVal.setEntity(extUserReqDocketAccessEntity);
		    	
			} else {
				throw new ApplicationException("Request not exists!");
			}
			
			returnVal.setHistory(getDocketAccessHistoryList(requestId));
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::getAccessReqDetails => Unable to fetch user details: " + ex);
			throw new ApplicationException("Error while fetch user details", ex);
		} finally {
			closeSession(newSession);
		}
		return returnVal;
	
		
	}

	@Override
	public ExternalUserRequestDocketAccessEntity saveRequestDocketAccess(ExternalUserRequestDocketAccessEntity docketAccessEntity) throws ApplicationException {

		String mailBodyApproved = "Hello " + docketAccessEntity.getUserId() + ", <BR>The Request to access the Docket Number "
				+ docketAccessEntity.getDocketNo() + " has been Approved. <BR>"
						+ "Please do not reply to this auto-generated email.  You may contact me directly at Penny.Patterson-Shrum@tn.gov or 615-253-4507. <BR>Thanks!";
		String mailBodyRemoved = "Hello " + docketAccessEntity.getUserId() + ", <BR>The Request to access the Docket Number "
				+ docketAccessEntity.getDocketNo() + " has been Removed. <BR>"
						+ "Please do not reply to this auto-generated email.  You may contact me directly at Penny.Patterson-Shrum@tn.gov or 615-253-4507. <BR>Thanks!";
		Session newSession = null;
		try {
			log.info("ExternalUserDaoImpl::createOrUpdateDocketAccess => ExternalUserRequestDocketAccessEntity data="
					+ docketAccessEntity.toString());
			Date newDate = new Date();
			docketAccessEntity.setLastUpdateDate(newDate);
			if(docketAccessEntity.getCreateDate() == null){
				docketAccessEntity.setCreateDate(newDate);
			}

			newSession = getSession();
			newSession.beginTransaction();
			newSession.saveOrUpdate(docketAccessEntity);
			newSession.getTransaction().commit();
			
			if (docketAccessEntity.getIsGrantedAccess() && docketAccessEntity.getAccessGrantDate() != null) {				
				EmailUtil.sendMail(getUserEmail(docketAccessEntity.getUserId()), mailBodyApproved, "Docket Access Request");
			}else if(!docketAccessEntity.getIsGrantedAccess() && docketAccessEntity.getAccessRemoveDate() != null){
				EmailUtil.sendMail(getUserEmail(docketAccessEntity.getUserId()), mailBodyRemoved, "Docket Access Request");
			}
			
		} catch (Exception ex) {
			log.error(
					"ExtUserCmurDaoImpl::saveRequestDocketAccess => Unable to create/update docket access: " + ex);
			throw new ApplicationException("ExtUserCmurDaoImpl::saveRequestDocketAccess => Unable to create/update docket access: ", ex);
		} finally {
			closeSession(newSession);
		}

		return docketAccessEntity;
	}
	

	private boolean isValidEmployerForCase(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
		int count = 0;
		boolean validEmployer=false;
		String docketNumber= docketAccessEntity.getDocketNo();
		String userId = docketAccessEntity.getUserId();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			sb.append("where DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND DCKT_NBR='"+docketNumber+"'");
			sb.append("  AND CLM_ID IN (select CLM_ID FROM TNC_CT_CLM_EMPR_MSTR WHERE EMPR_ID IN "
					+ " (select EMPR_ID FROM TNC_CT_EMPR_MSTR WHERE TRIM(FEIN) IN "
					+ "(select FEIN FROM TNC_MAIN_EXTRN_USER_MSTR WHERE EXTRN_USER_ID='"+userId+"')))");		

			Query query = newSession.createSQLQuery(sb.toString());
			
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
			if(count >0){
				validEmployer = true;
			}
		} catch (Exception e) {
			log.error("Cannot get count of claims for the user", e);
		} finally {
			closeSession(newSession);
		}
		
		return validEmployer;
	}
	
	private boolean isValidEmployeeForCase(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
		int count = 0;
		boolean validEmployer=false;
		String docketNumber= docketAccessEntity.getDocketNo();
		String userId = docketAccessEntity.getUserId();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			sb.append("where DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND DCKT_NBR='"+docketNumber+"'");
			sb.append("  AND EMPL_ID IN (SELECT EMPL_ID FROM TNC_CT_EMPL_MSTR where SSN in  "
					+ " (SELECT SSN FROM TNC_MAIN_EXTRN_USER_MSTR where EXTRN_USER_ID= '"+userId+"')"
							+ " AND DOB IN(SELECT DOB FROM TNC_MAIN_EXTRN_USER_MSTR where EXTRN_USER_ID= '"+userId+"'))");

			Query query = newSession.createSQLQuery(sb.toString());
			
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
			if(count >0){
				validEmployer = true;
			}
		} catch (Exception e) {
			log.error("Cannot get count of cases for the employee", e);
		} finally {
			closeSession(newSession);
		}
		
		return validEmployer;
	}
	
	private boolean isValidAttorneyForCase(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
		int count = 0;
		boolean validAttorney=false;
		String docketNumber= docketAccessEntity.getDocketNo();
		String userId = docketAccessEntity.getUserId();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			sb.append("where DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND DCKT_NBR='"+docketNumber+"'");
			sb.append("  AND ((EMPL_ATTY_ID IN (SELECT ATTY_ID FROM TNC_CT_ATTY_MSTR WHERE BPR IN  "
					+ " (SELECT BPR FROM TNC_MAIN_EXTRN_USER_MSTR where EXTRN_USER_ID= '"+userId+"')))"
					+ " OR (CLM_ID IN (SELECT CLM_ID FROM TNC_CT_CLM_EMPR_MSTR where ATTY_ID IN "
					+ "(SELECT ATTY_ID FROM TNC_CT_ATTY_MSTR WHERE BPR IN  "
					+ "(SELECT BPR FROM TNC_MAIN_EXTRN_USER_MSTR where EXTRN_USER_ID= '"+userId+"')))))");		

			Query query = newSession.createSQLQuery(sb.toString());
			
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
			if(count >0){
				validAttorney = true;
			}
		} catch (Exception e) {
			log.error("Cannot get count of cases for the Attorney", e);
		} finally {
			closeSession(newSession);
		}
		
		return validAttorney;
	}
	private boolean isValidSIFAttorneyForCase(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
		int count = 0;
		boolean validSIFAttorney=false;
		String docketNumber= docketAccessEntity.getDocketNo();
		String userId = docketAccessEntity.getUserId();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			sb.append(" where DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND DCKT_NBR='"+docketNumber+"'");
			sb.append("  AND SIF_ATTY_ID IN (select SIF_ATTY_ID FROM TNC_MAIN_EXTRN_USER_MSTR WHERE EXTRN_USER_ID='"+userId+"')");			

			Query query = newSession.createSQLQuery(sb.toString());
			
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
			if(count >0){
				validSIFAttorney = true;
			}
		} catch (Exception e) {
			log.error("Cannot get count of cases for the Attorney", e);
		} finally {
			closeSession(newSession);
		}
		
		return validSIFAttorney;
	}
	
	private boolean isValidOmbudsmanForCase(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
		int count = 0;
		boolean validOmbudsman=false;
		String docketNumber= docketAccessEntity.getDocketNo();
		String userId = docketAccessEntity.getUserId();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			sb.append(" where DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND DCKT_NBR='"+docketNumber+"'");
			sb.append("  AND OMBUDS_ID IN (select OMBUDS_ID FROM TNC_MAIN_EXTRN_USER_MSTR WHERE EXTRN_USER_ID='"+userId+"')");			

			Query query = newSession.createSQLQuery(sb.toString());
			
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
			if(count >0){
				validOmbudsman = true;
			}
		} catch (Exception e) {
			log.error("Cannot get count of cases for the Ombudsman", e);
		} finally {
			closeSession(newSession);
		}
		
		return validOmbudsman;
	}
	
	private boolean isValidTPAForCase(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
		int count = 0;
		boolean validTPA=false;
		String docketNumber= docketAccessEntity.getDocketNo();
		String userId = docketAccessEntity.getUserId();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			sb.append("where DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND DCKT_NBR='"+docketNumber+"'");
			sb.append("  AND CLM_ID IN (select CLM_ID FROM TNC_CT_CLM_EMPR_MSTR WHERE TPA_ID IN "
					+ " (select TPA_ID FROM TNC_CT_TPA_MSTR WHERE TPA_NME IN "
					+ "(select UPPER(TPA_NME) FROM TNC_MAIN_EXTRN_USER_MSTR WHERE EXTRN_USER_ID='"+userId+"')))");	

			Query query = newSession.createSQLQuery(sb.toString());
			
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
			if(count >0){
				validTPA = true;
			}
		} catch (Exception e) {
			log.error("Cannot get count of claims for the user", e);
		} finally {
			closeSession(newSession);
		}
		
		return validTPA;
	}
	private boolean isValidINSForCase(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
		int count = 0;
		boolean validINS=false;
		String docketNumber= docketAccessEntity.getDocketNo();
		String userId = docketAccessEntity.getUserId();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			sb.append("where DCKT_STA_CDE = ANY ('TCIP','ABIP','REOP') AND DCKT_NBR='"+docketNumber+"'");
			sb.append("  AND CLM_ID IN (select CLM_ID FROM TNC_CT_CLM_EMPR_MSTR WHERE INS_ID IN "
					+ " (select INS_ID FROM TNC_CT_INS_MSTR WHERE INS_NME IN "
					+ "(select UPPER(INS_NME) FROM TNC_MAIN_EXTRN_USER_MSTR WHERE EXTRN_USER_ID='"+userId+"')))");		

			Query query = newSession.createSQLQuery(sb.toString());
			
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
			if(count >0){
				validINS = true;
			}
		} catch (Exception e) {
			log.error("Cannot get count of claims for the user", e);
		} finally {
			closeSession(newSession);
		}
		
		return validINS;
	}
	

	@SuppressWarnings("unchecked")
	private String getUserEmail(String userId) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession= null;
		String emailId=null;
		try {
			List<ExternalUserEntity> userList = null;
			newSession=getSession();		
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::getUserEmail => user id: " + userId);
				userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
						.add(Restrictions.eq("userId", userId))						
						.list();			

			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
				emailId=userEntity.getEmail();
			}
			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::emailId => Unable to get emailId: " + ex);
			throw new ApplicationException("ExternalUserDaoImpl::emailId => Unable to get emailId: ", ex);
		} finally{
			closeSession(newSession);
		}
		
		return emailId;
	}
	
	private List<ExternalUserRequestDocketAccessHistoryEntity> getDocketAccessHistoryList(
			Long accessReqId) throws ApplicationException {
	
		Session newSession = getSession();
	
		List<ExternalUserRequestDocketAccessHistoryEntity> list = new ArrayList<ExternalUserRequestDocketAccessHistoryEntity>();
		
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from ExternalUserRequestDocketAccessHistoryEntity S where S.requestAccessId = :requestAccessId order by S.requestAccessHstId desc ");
			query.setParameter("requestAccessId", accessReqId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ExternalUserDaoImpl::getDocketAccessHistoryList => Unable to fetch docket access history list ", e);
			throw new ApplicationException("ExternalUserDaoImpl::getDocketAccessHistoryList => Unable to fetch docket access history list ");
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	
	@Override
	public CMIndividualRegisterEntity createOrUpdateCMIndividualRegisterEntity(CMIndividualRegisterEntity cMIndividualRegisterEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("ExternalUserDaoImpl::createOrUpdateCMIndividualRegisterEntity => CMIndividualRegisterEntity data=" + cMIndividualRegisterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(cMIndividualRegisterEntity.getAction())) {
				cMIndividualRegisterEntity.setDateCreated(newDate);
				cMIndividualRegisterEntity.setLastUpdatedDate(newDate);
				cMIndividualRegisterEntity.setUserId(UserUtil.getUserId());
			} else {
				cMIndividualRegisterEntity.setLastUpdatedDate(newDate);
			}
			cMIndividualRegisterEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(cMIndividualRegisterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::createOrUpdateCMIndividualRegisterEntity => Unable to create/update CMIndividualRegisterEntity : " + ex);
			throw new ApplicationException(messageUtil.message("cMIndividualRegisterEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cMIndividualRegisterEntity;
	}
	
	@Override
	public CMPrvrRegistrationEntity createOrUpdatePrvrRegstrationEntity(CMPrvrRegistrationEntity cMPrvrRegistrationEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("ExternalUserDaoImpl::createOrUpdatePrvrRegstrationEntity => CMPrvrRegistrationEntity data=" + cMPrvrRegistrationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(cMPrvrRegistrationEntity.getAction())) {
				cMPrvrRegistrationEntity.setDateCreated(newDate);
				cMPrvrRegistrationEntity.setLastUpdatedDate(newDate);
				cMPrvrRegistrationEntity.setUserId(UserUtil.getUserId());
			} else {
				cMPrvrRegistrationEntity.setLastUpdatedDate(newDate);
			}
			cMPrvrRegistrationEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(cMPrvrRegistrationEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::createOrUpdateCMIndividualRegisterEntity => Unable to create/update CMIndividualRegisterEntity : " + ex);
			throw new ApplicationException(messageUtil.message("cMIndividualRegisterEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cMPrvrRegistrationEntity;
	}
	
	@Override
	public URPrvrRegistrationHEntity createOrUpdateURPrvrRegistrationEntity(URPrvrRegistrationHEntity uRPrvrRegistrationHEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("ExternalUserDaoImpl::createOrUpdateURPrvrRegistrationEntity => URPrvrRegistrationHEntity data=" + uRPrvrRegistrationHEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(uRPrvrRegistrationHEntity.getAction())) {
				uRPrvrRegistrationHEntity.setDateCreated(newDate);
				uRPrvrRegistrationHEntity.setLastUpdatedDate(newDate);
				uRPrvrRegistrationHEntity.setUserId(UserUtil.getUserId());
			} else {
				uRPrvrRegistrationHEntity.setLastUpdatedDate(newDate);
			}
			uRPrvrRegistrationHEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(uRPrvrRegistrationHEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::createOrUpdateCMIndividualRegisterEntity => Unable to create/update CMIndividualRegisterEntity : " + ex);
			throw new ApplicationException(messageUtil.message("cMIndividualRegisterEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return uRPrvrRegistrationHEntity;
	}
	
	@Override
	public void createOrUpdateCmurAccess(ExtUserRqstCmurAccessMstrEntity userReqEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ExtUserCmurDaoImpl::createOrUpdateCmurAccess => userReqEntity data=" + userReqEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(userReqEntity.getAction())) {				
					userReqEntity.setCreatedDate(newDate);
					userReqEntity.setLastUpdatedDate(newDate);												
			} else {
				userReqEntity.setLastUpdatedDate(newDate);
			}
			newSession.saveOrUpdate(userReqEntity);	
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExtUserCmurDaoImpl::createOrUpdateCmurAccess => Unable to create/update userReqEntity: " + ex);
			throw new ApplicationException(messageUtil.message("userReqEntity.save.error"), ex);
		} finally{
			closeSession(newSession);
		}
	}
	
}
