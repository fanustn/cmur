package com.tn.gov.dao;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.entity.ActionEntity;
import com.tn.gov.entity.AttorneyEntity;
import com.tn.gov.entity.EmployeeEntity;
import com.tn.gov.entity.EmployerEntity;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.ExternalUserLoginDetailsEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessHistoryEntity;
import com.tn.gov.entity.InsuranceEntity;
import com.tn.gov.entity.OmbudsmanEntity;
import com.tn.gov.entity.SIFAttorneyEntity;
import com.tn.gov.entity.TPAEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.ExtUserRqstCmurAccessMstrEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.model.Module;
import com.tn.gov.model.Role;
import com.tn.gov.model.SecurityQuestion;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.SecurityUtil;
import com.tn.gov.util.TnCompUtil;
import com.tn.gov.util.UserStatus;

@Repository("externalUserDao")
@Transactional
public class ExternalUserDaoImpl extends CustomHibernateDaoSupport implements ExternalUserDao {
//	private static final Integer MAX_FAILED_LOGIN_ATTEMPT_NO = 5;
//	private static final String USER_LOCKED_STATUS = "L";
	private static final String USER_ACTIVE_STATUS = "A";
//	private static final Logger log = Logger.getLogger(ExternalUserDaoImpl.class);
	private static final Logger log = LogManager.getLogger(ExternalUserDaoImpl.class);
	private SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yy");
	public static final String DEFAULT_PDWD="LetmeL0g1n";
//	private static final int PWD_EXPIRTY_DAYS=90;

	@Autowired
	private MessagesUtil messageUtil;

	@Autowired
    private ClaimsDao claimsDao;


	@SuppressWarnings("unchecked")
	public ExternalUserEntity authenticateUser(String userId, String password) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession =null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			List<ExternalUserEntity> userList = (List<ExternalUserEntity>) newSession
					.createCriteria(ExternalUserEntity.class)
					.add(Restrictions.eq("userId", userId))
					.add(Restrictions.eq("password", SecurityUtil.encrypt(password)))
					/*.add(Restrictions.eq("status", USER_ACTIVE_STATUS))*/
					/*.add(Restrictions.or(Restrictions.lt("loginAttempt", MAX_FAILED_LOGIN_ATTEMPT_NO),
							Restrictions.isNull("loginAttempt")))
					.add(Restrictions.or(Restrictions.lt("forgotPasswordAttempt", MAX_FAILED_LOGIN_ATTEMPT_NO),
							Restrictions.isNull("forgotPasswordAttempt")))*/
					.list();

			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
				/*userEntity.setLoginAttempt(0);
				userEntity.setForgotPasswordAttempt(0);*/
				//updateUser(userEntity, newSession);
				//Check whether user reset password date is past 90 days
				/*int days = daysBetween(userEntity.getPwdResetDate(), new Date());	*/			
				/*if(days > PWD_EXPIRTY_DAYS){
					throw new ApplicationException(messageUtil.message("auth.user.pwd.past.90"));
				}
				
				if(password.equals(DEFAULT_PDWD)){
					throw new ApplicationException(messageUtil.message("auth.user.reset.pwd"));
				}*/
			} else {
				userList = newSession.createQuery("from ExternalUserEntity where userId=:userId").setString("userId", userId).list();
				if (userList != null && userList.size() > 0) {
					String errorMessage = messageUtil.message("Invalid Credentials");
					userEntity = userList.get(0);
					/*userEntity
							.setLoginAttempt((userEntity.getLoginAttempt() == null ? 1 : userEntity.getLoginAttempt() + 1));*/
					/*if (userEntity.getLoginAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO 
							|| userEntity.getForgotPasswordAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO) {
						userEntity.setStatus(USER_LOCKED_STATUS);
						userEntity.setActInactDate(new Date());
						errorMessage = messageUtil.message("auth.user.locked");
					}*/
					//updateUser(userEntity, newSession);
					throw new ApplicationException(errorMessage);
				} else {
					throw new ApplicationException(messageUtil.message("Invalid Credentials"));
				}
			}
			newSession.getTransaction().commit();
		} catch (ApplicationException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("UserDaoImpl::authenticateUser => Unable to authenticate user: " + ex);
			throw new ApplicationException(messageUtil.message("Invalid Credentials"), ex);
		} finally{
			closeSession(newSession);
		}
		return userEntity;
	}
	
	@SuppressWarnings("unchecked")
	public ExternalUserEntity authenticateUserPassword(String userId, String password) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession =null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			List<ExternalUserEntity> userList = (List<ExternalUserEntity>) newSession
					.createCriteria(ExternalUserEntity.class)
					.add(Restrictions.eq("userId", userId))
					.add(Restrictions.eq("password", SecurityUtil.encrypt(password)))
					/*.add(Restrictions.eq("status", USER_ACTIVE_STATUS))*/
					/*.add(Restrictions.or(Restrictions.lt("loginAttempt", MAX_FAILED_LOGIN_ATTEMPT_NO),
							Restrictions.isNull("loginAttempt")))
					.add(Restrictions.or(Restrictions.lt("forgotPasswordAttempt", MAX_FAILED_LOGIN_ATTEMPT_NO),
							Restrictions.isNull("forgotPasswordAttempt")))*/
					.list();

			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
				/*userEntity.setLoginAttempt(0);
				userEntity.setForgotPasswordAttempt(0);*/
				//updateUser(userEntity, newSession);
				//Check whether user reset password date is past 90 days
				/*int days = daysBetween(userEntity.getPwdResetDate(), new Date());	*/			
				/*if(days > PWD_EXPIRTY_DAYS){
					throw new ApplicationException(messageUtil.message("auth.user.pwd.past.90"));
				}
				
				if(password.equals(DEFAULT_PDWD)){
					throw new ApplicationException(messageUtil.message("auth.user.reset.pwd"));
				}*/
			} 
			/*else {
				userList = newSession.createQuery("from ExternalUserEntity where userId=:userId").setString("userId", userId).list();
				if (userList != null && userList.size() > 0) {
					String errorMessage = messageUtil.message("auth.user.pwd.error");
					userEntity = userList.get(0);
					userEntity
							.setLoginAttempt((userEntity.getLoginAttempt() == null ? 1 : userEntity.getLoginAttempt() + 1));
					if (userEntity.getLoginAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO 
							|| userEntity.getForgotPasswordAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO) {
						userEntity.setStatus(USER_LOCKED_STATUS);
						userEntity.setActInactDate(new Date());
						errorMessage = messageUtil.message("auth.user.locked");
					}
					//updateUser(userEntity, newSession);
					throw new ApplicationException(errorMessage);
				} else {
					throw new ApplicationException(messageUtil.message("auth.user.not.found"));
				}
			}*/
			newSession.getTransaction().commit();
		} catch (ApplicationException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("UserDaoImpl::authenticateUser => Unable to authenticate user: " + ex);
			throw new ApplicationException(messageUtil.message("auth.user.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userEntity;
	}

	private int daysBetween(Date d1, Date d2){
        return (int)( (d2.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24));
	}
	
	public void createOrUpdateExternalUser(ExternalUserEntity userEntity,ExternalUser user) throws ApplicationException {
		String mailBody = "Hello "+ userEntity.getUserId() + ", <BR>Here is your credentials for TnComp : <BR>" 
							+ "User Id is : " + userEntity.getUserId() + "<BR>" 
							+ "Please use this userId to login to the application. <BR>Thanks!";
		Session newSession = null;
		try {
			log.info("ExternalUserDaoImpl::createOrUpdateExternalUser => UserEntity data=" + userEntity.toString());
			Date newDate = new Date();
			//userEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(userEntity.getAction())) {
				if (isUserExist(userEntity.getUserId()) != null) {
					throw new ApplicationException(messageUtil.formattedMessage("adm.user.exists", userEntity.getUserId()));
				}
				userEntity.setPassword(SecurityUtil.encrypt(userEntity.getPassword())); 
				/*userEntity.setPwdResetDate(newDate);*/
				userEntity.setCreateDate(newDate);
				userEntity.setLastUpdateDate(newDate);
				
				newSession.saveOrUpdate(userEntity);
				EmailUtil.sendMail(userEntity.getEmail(), mailBody, "TNComp - New External User Account");
			} else {
				userEntity.setLastUpdateDate(newDate);
				
				newSession.saveOrUpdate(userEntity);
				//newSession.getTransaction().commit();
				
//				updateUser(userEntity, newSession);
			}
			
			newSession.getTransaction().commit();
		} catch (ApplicationException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::createOrUpdateExternalUser => Unable to create/update user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		} finally{
			closeSession(newSession);
		}
	}
	
	@Override
	public void createOrUpdateExternalUserRequestDocketAccess(ExternalUserRequestDocketAccessEntity userReqEntity,ExternalUserRequestDocketAccess userReq) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("UserDaoImpl::createOrUpdateUser => UserEntity data=" + userReqEntity.toString());
			Date newDate = new Date();
			//userEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(userReqEntity.getAction())) {
				if(!claimsDao.validateDocketNumber(userReqEntity)){
					throw new ApplicationException(messageUtil.formattedMessage("Invalid Docket Number", userReqEntity.getDocketNo()));	
				} else {
				
					if (checkIfDocReqUserIdDocketNumberExists(userReqEntity.getUserId(), userReqEntity.getDocketNo()) != null) {
						throw new ApplicationException("request already exists for user "+ userReqEntity.getUserId() + " and docket " + userReqEntity.getDocketNo());
					} else {
	
					
					userReqEntity.setCreateDate(newDate);
					userReqEntity.setLastUpdateDate(newDate);
					
					newSession.saveOrUpdate(userReqEntity);
					}
				}
			} else {
				userReqEntity.setLastUpdateDate(newDate);
				
				newSession.saveOrUpdate(userReqEntity);
				//newSession.getTransaction().commit();
				
//				updateUser(userEntity, newSession);
			}
			
			newSession.getTransaction().commit();
		} catch (ApplicationException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("UserDaoImpl::createOrUpdateUser => Unable to create/update user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		} finally{
			closeSession(newSession);
		}
	}
	
	public String getSaltString() {
        String SALTCHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 10) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;

    }

	public void forgotPassword(ExternalUserEntity userEntity) throws ApplicationException {
		String subject = "TNComp - Here is your password";
		String default_pswd = getSaltString();
		String body="Hello "+ userEntity.getUserId() + ", <BR>Here is your password for TnComp : " + default_pswd + " <BR>Please reset your password asap. <BR>Thanks!";
		ExternalUserEntity newUserEntity = isActiveUserExist(userEntity.getUserId());
		if(newUserEntity == null){
			String errorMessage = "User account is locked, contact system adminitrator to unlock the account";
			throw new ApplicationException(errorMessage);
		} else {
			if(userEntity.getEmail().equalsIgnoreCase(newUserEntity.getEmail()) &&
				userEntity.getSecQuestion1() == newUserEntity.getSecQuestion1() &&
				userEntity.getSecQuestion1Ans().equalsIgnoreCase(newUserEntity.getSecQuestion1Ans()) &&
				userEntity.getSecQuestion2() == newUserEntity.getSecQuestion2() &&
				userEntity.getSecQuestion2Ans().equalsIgnoreCase(newUserEntity.getSecQuestion2Ans()) &&
				userEntity.getSecQuestion3() == newUserEntity.getSecQuestion3() &&
				userEntity.getSecQuestion3Ans().equalsIgnoreCase(newUserEntity.getSecQuestion3Ans())){
					updateUserPassword(userEntity.getUserId(), default_pswd);
					EmailUtil.sendMail(userEntity.getEmail(), body, subject);
				} else {
					String errorMessage = messageUtil.message("auth.user.forgot.error");
					/*newUserEntity.setForgotPasswordAttempt((newUserEntity.getForgotPasswordAttempt() == null ? 
							1 : newUserEntity.getForgotPasswordAttempt() + 1));*/
					//TODO:send email to supervisor/admin after 2 failed attempts about suspicious acctivity
					/*if (newUserEntity.getForgotPasswordAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO) {
						newUserEntity.setStatus(USER_LOCKED_STATUS);
						newUserEntity.setActInactDate(new Date());
						//TODO:send email to supervisor/admin about locking
						errorMessage=messageUtil.message("auth.user.locked");
					}*/
					Session newSession=null;
					try {
						newSession = getSession();	
					newSession.beginTransaction();
					updateUser(newUserEntity, newSession);
					newSession.getTransaction().commit();
					}catch(Exception ex){
						log.error("UserDaoImpl::forgotPassword => Unable to update user " + ex);
					} finally {
						closeSession(newSession);
					}
					throw new ApplicationException(errorMessage);
				}
		}
	}

	public void forgotUserId(String email) throws ApplicationException {
		ExternalUserEntity newUserEntity = isActiveUserExist(email);
		if (newUserEntity != null) {
			String subject = "TNComp - Here is your userId";
			String body="Hello "+ newUserEntity.getUserId() + ", <BR>Here is your userId for TnComp : "+newUserEntity.getUserId()+" <BR>Please use this userId to login to the application. <BR>Thanks!";			
			EmailUtil.sendMail(newUserEntity.getEmail(), body, subject);
		} else {
			throw new ApplicationException(messageUtil.message("Invalid Credentials"));
		}
	}

	public void updatePasswordAndQuestions(ExternalUser user) throws ApplicationException {
		Session newSession = null;
		try {
			
			ExternalUserEntity extUser = authenticateUserPassword(user.getUserId(), user.getCurrPassword());
			if(extUser != null){
				StringBuilder sbSQL=new StringBuilder("Update TNC_MAIN_EXTRN_USER_MSTR set EXTRN_USER_PSWD=:password,PSWD_RSET_DTE=SYSDATE ");
				if(user.getEmail()!=null && user.getEmail().trim().length()>0) {
					sbSQL.append(",EMAIL=:email, SEC_QST_1=:qstn1, SEC_QST_1_ANSR=:qstn1ans, SEC_QST_2=:qstn2, ");
					sbSQL.append("SEC_QST_2_ANSR=:qstn2ans, SEC_QST_3=:qstn3, SEC_QST_3_ANSR=:qstn3ans ");
				}
				sbSQL.append("where EXTRN_USER_ID=:userId and EXTRN_USER_PSWD=:currPassword and STA='A'");
				newSession=getSession();
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery(sbSQL.toString());
				query.setParameter("password", SecurityUtil.encrypt(user.getPassword()));
				if(user.getEmail()!=null && user.getEmail().trim().length()>0) {
				query.setParameter("email", user.getEmail());
				query.setParameter("qstn1", user.getSecQuestion1Id());
				query.setParameter("qstn1ans", user.getSecQuestion1Ans());
				query.setParameter("qstn2", user.getSecQuestion2Id());
				query.setParameter("qstn2ans", user.getSecQuestion2Ans());
				query.setParameter("qstn3", user.getSecQuestion3Id());
				query.setParameter("qstn3ans", user.getSecQuestion3Ans());
				}
				query.setParameter("userId", user.getUserId());
				query.setParameter("currPassword", SecurityUtil.encrypt(user.getCurrPassword()));
				query.executeUpdate();
				newSession.getTransaction().commit();
			} else {
				log.error("UserDaoImpl::updatePasswordAndQuestions => Unable to update user Invalid password");
				throw new ApplicationException(messageUtil.message("adm.user.save.error") + " Invalid password ");
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::updatePasswordAndQuestions => Unable to update user " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		} finally{
			closeSession(newSession);
		}
	}

	private void updateUserPassword(String userId, String password) throws ApplicationException {
		Session newSession= null;
		try {
			StringBuilder sbSQL=new StringBuilder("Update TNC_MAIN_EXTRN_USER_MSTR set EXTRN_USER_PSWD=:password,LOGIN_ATMPT=0, PSWD_RSET_DTE=SYSDATE ");
			sbSQL.append(" where EXTRN_USER_ID=:userId and STA='A'");
			newSession=getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbSQL.toString());
			query.setParameter("password", SecurityUtil.encrypt(password));
			query.setParameter("userId", userId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("UserDaoImpl::updateUser => Unable to update user " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		} finally{
			closeSession(newSession);
		}
	}

	private void updateUser(ExternalUserEntity userEntity, Session newSession) throws ApplicationException {
		try {
			/*if (USER_ACTIVE_STATUS.equals(userEntity.getStatus()) && userEntity.getAction() != null) {
				userEntity.setLoginAttempt(0);
				userEntity.setForgotPasswordAttempt(0);
			}*/
			StringBuilder sbSQL = new StringBuilder("Update TNC_MAIN_EXTRN_USER_MSTR set  "
					+ " FRST_NME=:firstName, MID_INIT=:midInitial , LAST_NME=:lastName,  EMAIL=:email, ");
			sbSQL.append("  LAST_UPDT_DTE=:updateDate,  LAST_UPDT_BY=:updateBy, PHNE_NBR=:phone ");
			sbSQL.append(" , ADDR1=:address1, ADDR2=:address2, CTY=:city, CNTY=:county, ST=:state, ZIP=:zip, ZIP2=:zip2 ");
			/*if (userEntity.getActInactDate() != null) {
				sbSQL.append(" , ACTVINACTV_DTE='").append(sdf.format(userEntity.getActInactDate())).append("'");
			}
			if (userEntity.getLoginAttempt() != null) {
				sbSQL.append(" , LOGIN_ATMPT='").append(userEntity.getLoginAttempt()).append("'");
			}
			if (userEntity.getForgotPasswordAttempt() != null) {
				sbSQL.append(" , FORGOT_PSWD_ATMPT='").append(userEntity.getForgotPasswordAttempt()).append("'");
			}*/
			
			if (userEntity.getDob() != null) {
				sbSQL.append(" , DOB='").append(sdf.format(userEntity.getDob())).append("'");
			}
			
			if (userEntity.getSsn() != null) {
				sbSQL.append(" , SSN='").append(userEntity.getSsn()).append("'");
			}
			if (userEntity.getFein() != null) {
				sbSQL.append(" , FEIN='").append(userEntity.getFein()).append("'");
			}
			if (userEntity.getInsuranceName() != null) {
				sbSQL.append(" , INS_NME='").append(userEntity.getInsuranceName()).append("'");
			}
			if (userEntity.getInsuranceAdjusterName() != null) {
				sbSQL.append(" , INS_ADJ_NME='").append(userEntity.getInsuranceAdjusterName()).append("'");
			}
			if (userEntity.getTpaName() != null) {
				sbSQL.append(" , TPA_NME='").append(userEntity.getTpaName()).append("'");
			}
			if (userEntity.getTpaAdjusterName() != null) {
				sbSQL.append(" , TPA_ADJ_NME='").append(userEntity.getTpaAdjusterName()).append("'");
			}
			
			sbSQL.append(" where EXTRN_USER_ID=:userId and EXTRN_STFF_ID=:staffId");

			Query query = newSession.createSQLQuery(sbSQL.toString());
			query.setParameter("firstName", userEntity.getFirstName());
			query.setParameter("midInitial", userEntity.getMiddleInit());
			query.setParameter("lastName", userEntity.getLastName());
			query.setParameter("email", userEntity.getEmail());
			/*query.setParameter("status", userEntity.getStatus());*/
			query.setParameter("updateDate", userEntity.getLastUpdateDate());
			query.setParameter("updateBy", userEntity.getLastUpdateBy());
			query.setParameter("phone", userEntity.getPhoneNo());
			query.setParameter("address1", userEntity.getAddress1());
			query.setParameter("address2", userEntity.getAddress2());
			query.setParameter("city", userEntity.getCity());
			query.setParameter("county", userEntity.getCounty());
			query.setParameter("state", userEntity.getState());
			query.setParameter("zip", userEntity.getZip());
			query.setParameter("zip2", userEntity.getZip2());
			
			query.setParameter("userId", userEntity.getUserId());
			query.setParameter("staffId", userEntity.getStaffId());
			query.executeUpdate();
		} catch (Exception ex) {
			log.error("UserDaoImpl::updateUser => Unable to update user " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		}
	}

	@SuppressWarnings("unchecked")
	private ExternalUserEntity isActiveUserExist(String userIdorEmail) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession= null;
		try {
			List<ExternalUserEntity> userList = null;
			newSession=getSession();
			newSession.beginTransaction();
			if (userIdorEmail.contains("@") && userIdorEmail.contains(".")) {
				log.info("ExternalUserDaoImpl::isActiveUserExist => user email: " + userIdorEmail);
				userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
						.add(Restrictions.eq("email", userIdorEmail))					
						.add(Restrictions.eq("status", "A"))
						.list();
			} else {
				log.info("ExternalUserDaoImpl::isActiveUserExist => user id: " + userIdorEmail);
				userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
						.add(Restrictions.eq("userId", userIdorEmail))					
					.add(Restrictions.eq("status", "A"))
					.list();
			}

			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
			}
			if(null != userEntity){
				if(null == userEntity.getSecQuestion1Ans()){
					userEntity.setSecQuestion1Ans("");
				}
				if(null == userEntity.getSecQuestion2Ans()){
					userEntity.setSecQuestion2Ans("");
				}
				if(null == userEntity.getSecQuestion3Ans()){
					userEntity.setSecQuestion3Ans("");
				}
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("UserDaoImpl::isActiveUserExist => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return userEntity;
	}
	
	@SuppressWarnings("unchecked")
	private ExternalUserEntity isUserExist(String userIdorEmail) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession= null;
		try {
			List<ExternalUserEntity> userList = null;
			newSession=getSession();
			newSession.beginTransaction();
			if (userIdorEmail.contains("@") && userIdorEmail.contains(".")) {
				log.info("ExternalUserDaoImpl::isUserExist => user email: " + userIdorEmail);
				userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
						.add(Restrictions.eq("email", userIdorEmail))					
						/*.add(Restrictions.eq("status", "A"))*/
						.list();
			} else {
				log.info("ExternalUserDaoImpl::isUserExist => user id: " + userIdorEmail);
				userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
						.add(Restrictions.eq("userId", userIdorEmail))					
					/*.add(Restrictions.eq("status", "A"))*/
					.list();
			}

			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
			}
			if(null != userEntity){
				if(null == userEntity.getSecQuestion1Ans()){
					userEntity.setSecQuestion1Ans("");
				}
				if(null == userEntity.getSecQuestion2Ans()){
					userEntity.setSecQuestion2Ans("");
				}
				if(null == userEntity.getSecQuestion3Ans()){
					userEntity.setSecQuestion3Ans("");
				}
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("UserDaoImpl::isUserExist => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return userEntity;
	}

	@SuppressWarnings("unchecked")
	public ExternalUserEntity findByUserId(String userId) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession = null;
		try {
			log.info("ExternalUserDaoImpl::findByUserId => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ExternalUserEntity> userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
					.add(Restrictions.eq("userId", userId))					
					.list();
			newSession.getTransaction().commit();
			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("adm.user.not.exist::"+userId));
			}
			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::findByUserId => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userEntity;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public ExternalUserRequestDocketAccessEntity findByUserIdDocketNumber(String userId, String docketNo) throws ApplicationException {
		ExternalUserRequestDocketAccessEntity userReqEntity = null;
		Session newSession = null;
		try {
			log.info("ExternalUserDaoImpl::findByUserIdDocketNumber => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ExternalUserRequestDocketAccessEntity> userReqList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
					.add(Restrictions.eq("userId", userId))	
					.add(Restrictions.eq("docketNo", docketNo))	
					.list();
			newSession.getTransaction().commit();
			if (userReqList != null && userReqList.size() > 0) {
				userReqEntity = userReqList.get(0);
			} else {
				throw new ApplicationException("docket request doesn't exists, please save docket request first");
			}
			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::findByUserIdDocketNumber => Unable to fetch user: " + ex);
			throw new ApplicationException("docket request doesn't exists, please save docket request first");
		} finally{
			closeSession(newSession);
		}
		return userReqEntity;
	}
	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<ExternalUserRequestDocketAccessEntity> getExtDocketAccessRequestList(String userId) throws ApplicationException {
		List<ExternalUserRequestDocketAccessEntity> userReqList = new ArrayList<ExternalUserRequestDocketAccessEntity> ();
		Session newSession = null;
		try {
			log.info("ExternalUserDaoImpl::findByUserIdDocketNumber => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			userReqList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
					.add(Restrictions.eq("userId", userId))	
					.list();

			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::findByUserIdDocketNumber => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userReqList;
	}
	
	public ExternalUserRequestDocketAccessEntity checkIfDocReqUserIdDocketNumberExists(String userId, String docketNo) throws ApplicationException {
		ExternalUserRequestDocketAccessEntity userReqEntity = null;
		Session newSession = null;
		try {
			log.info("ExternalUserDaoImpl::findByUserIdDocketNumber => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ExternalUserRequestDocketAccessEntity> userReqList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
					.add(Restrictions.eq("userId", userId))	
					.add(Restrictions.eq("docketNo", docketNo))	
					.list();
			newSession.getTransaction().commit();
			if (userReqList != null && userReqList.size() > 0) {
				userReqEntity = userReqList.get(0);
			} else {
				return null;
			}
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::findByUserIdDocketNumber => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userReqEntity;
	}

	@SuppressWarnings("unchecked")
	public ExternalUserEntity findActiveUserId(String userId) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::findActiveUserId => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ExternalUserEntity> userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
					.add(Restrictions.eq("userId", userId))
					.add(Restrictions.eq("status", "A"))
					.list();
			newSession.getTransaction().commit();
			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("adm.user.not.exist"));
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::findActiveUserId => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userEntity;
	}

	//need to change
	@SuppressWarnings("unchecked")
	public List<ExternalUserEntity> getUserList(String userId) throws ApplicationException {
		List<ExternalUserEntity> userList = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getUserList => user id: " + userId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT DISTINCT U.USER_ID, U.FRST_NME, U.LAST_NME, U.EMAIL,L.CTY, U.STA , U.ACTVINACTV_DTE "+
			"FROM TNC_MAIN_USER_MSTR U "+
			"LEFT OUTER JOIN TNC_MAIN_LOC_MSTR L ON L.LOC_ID=U.LOC_ID "+
			"INNER JOIN TNC_MAIN_USER_MDUL_ROLE_MSTR M ON M.USER_ID=U.USER_ID "+
			"AND MDUL_ID in ( SELECT MDUL_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID='");
			sbQuery.append(userId).append("')");
			userList = new ArrayList<ExternalUserEntity>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> userObjects = (List<Object[]>) query.list();

			for (Object[] object : userObjects) {
				ExternalUserEntity userEntity = new ExternalUserEntity();
				userEntity.setUserId(TnCompUtil.nullCheck(object[0]));
				userEntity.setFirstName(TnCompUtil.nullCheck(object[1]));
				userEntity.setLastName(TnCompUtil.nullCheck(object[2]));
				userEntity.setEmail(TnCompUtil.nullCheck(object[3]));
				userEntity.setStatus(UserStatus.getStatus(TnCompUtil.nullCheck(object[5])));
				userEntity.setActInactDate(object[6] != null ? (Date)object[6] : null);
				userList.add(userEntity);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("UserDaoImpl::getUserList => Unable to fetch users: " + ex);
			throw new ApplicationException(messageUtil.message("adm.users.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userList;
	}
	
	
	@Override
	public void saveExternalUserLogoutTime(String userId) throws ApplicationException {
		ExternalUserEntity userEntity = findByUserId(userId);
		if (userEntity != null) {
			Session newSession = getSession();
			try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("update TNC_MAIN_EXTRN_USER_MSTR set LOGOUT = :logoutTime where EXTRN_USER_ID = :userId")
				.setTimestamp("logoutTime", new Date())
				.setString("userId", userId);
			query.executeUpdate();
			newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot set logout time", e);
				throw new ApplicationException(e.getMessage());
			} finally {
				closeSession(newSession);
			}
		}
	}
	
	
	@Override
	public void saveExternalUserLoginTimeIPAddress(String userId, String ipAddress) throws ApplicationException {
		ExternalUserLoginDetailsEntity userEntity = new ExternalUserLoginDetailsEntity();;
		if (userEntity != null) {
			Session newSession = getSession();
			try {
			newSession.beginTransaction();
			userEntity.setUserId(userId);
			userEntity.setLoginTime(new Date());
			userEntity.setIpAddress(ipAddress);
			userEntity.setCreateDate(new Date());
			userEntity.setLastUpdateDate(new Date());
			userEntity.setCreateBy(userId);
			userEntity.setLastUpdateBy(userId);
			
			newSession.saveOrUpdate(userEntity);
			
			newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot set login time and ip address", e);
				throw new ApplicationException(e.getMessage());
			} finally {
				closeSession(newSession);
			}
		}
	}
	
	@Override
	public void saveExternalUserLogoutTimeIPAddress(String userId, String ipAddress) throws ApplicationException {
		ExternalUserLoginDetailsEntity userEntity = new ExternalUserLoginDetailsEntity();;
		if (userEntity != null) {
			Session newSession = getSession();
			try {
			newSession.beginTransaction();
			
			userEntity.setUserId(userId);
			userEntity.setLogoutTime(new Date());
			userEntity.setIpAddress(ipAddress);
			userEntity.setCreateDate(new Date());
			userEntity.setLastUpdateDate(new Date());
			userEntity.setCreateBy(userId);
			userEntity.setLastUpdateBy(userId);
			
			newSession.saveOrUpdate(userEntity);
			
			newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot set logout time and ip address", e);
				throw new ApplicationException(e.getMessage());
			} finally {
				closeSession(newSession);
			}
		}
	}
	
	//Pani Added
	
	public void registerUser(ExternalUserEntity userEntity,ExternalUser user) throws ApplicationException {
		String mailBody = "Hello "+ userEntity.getUserId() + ", <BR>Here are your credentials for External Access : <BR>" 
							+ "User Id is : " + userEntity.getUserId() + "<BR>" 
							+ "User Password is : " + user.getPassword() + " <BR>Please log back into TNComp to request access for a particular docket number.  <BR>"
									+ "Please do not reply to this auto-generated email.  You may contact me directly at Penny.Patterson-Shrum@tn.gov or 615-253-4507.<BR>Thanks!";
		String mailBody2 = "Hello UserId" + ", <BR>Here are your credentials for External Access : <BR>" 
				+ "User Id is : " + userEntity.getUserId() + "<BR>" 
				+ "User Password is : " + user.getPassword() + " <BR>Please log back into TNComp to begin CMUR processes.  <BR>"
						+ "Please do not reply to this auto-generated email.  You may contact me directly at wccase.management@tn.gov.<BR>Thanks!";
		Session newSession = null;
		try {
			log.info("ExternalUserDaoImpl::createOrUpdateExtUser => ExternalUserEntity data=" + userEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if (isUserExist(userEntity.getUserId()) != null) {
					throw new ApplicationException(messageUtil.formattedMessage("adm.user.exists", userEntity.getUserId()));
				}
				userEntity.setPassword(SecurityUtil.encrypt(user.getPassword())); 				
				userEntity.setCreateDate(newDate);
				userEntity.setLastUpdateDate(newDate);				
				userEntity.setStatus(USER_ACTIVE_STATUS);
				userEntity.setActInactDate(newDate);
				newSession.save(userEntity);
				if (user.getRoleName().equalsIgnoreCase("CM/CMA")  || user.getRoleName().equalsIgnoreCase("CM Provider") || user.getRoleName().equalsIgnoreCase("UR Provider")) {
					EmailUtil.sendMail(userEntity.getEmail(), mailBody2, "External Access - New User Account");
				} else {
					EmailUtil.sendMail(userEntity.getEmail(), mailBody, "External Access - New User Account");
				}
			
			newSession.getTransaction().commit();
		} catch (ApplicationException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::createOrUpdateUser => Unable to create/update user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.save.error"), ex);
		} finally{
			closeSession(newSession);
		}
	}
	

	@SuppressWarnings("unchecked")
	@Override
	public List<SecurityQuestion> getSecurityQuestions() throws ApplicationException {
		List<SecurityQuestion> questions = new ArrayList<SecurityQuestion>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
		Query query = newSession.createSQLQuery("select q.QST_ID, q.QST_TXT  from TNC_MAIN_SEC_QST_MSTR q");
		List<Object[]> resultRows = (List<Object[]>) query.list();
		for (Object[] result : resultRows) {
			SecurityQuestion question = new SecurityQuestion();
			question.setQuestionId(StringUtils.isNotBlank(result[0].toString()) ? Long.parseLong(result[0].toString()) : null);
			question.setText(StringUtils.isNotBlank(result[1].toString()) ? result[1].toString() : null);
			questions.add(question);
		}
		newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot fetch list of security questions", e);
			throw new ApplicationException("Cannot fetch list of security questions", e);
		} finally {
			closeSession(newSession);
		}
		return questions;
	}
	
/*
	@SuppressWarnings("unchecked")
	private ExternalUserEntity isUserExist(String userIdorEmail) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession= null;
		try {
			List<ExternalUserEntity> userList = null;
			newSession=getSession();
			
			if (userIdorEmail.contains("@") && userIdorEmail.contains(".")) {
				log.info("ExternalUserDaoImpl::isUserExist => user email: " + userIdorEmail);
				userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
						.add(Restrictions.eq("email", userIdorEmail))					
						.add(Restrictions.eq("status", "A"))
						.list();
			} else {
				log.info("ExternalUserDaoImpl::isUserExist => user id: " + userIdorEmail);
				userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
						.add(Restrictions.eq("userId", userIdorEmail))					
					.add(Restrictions.eq("status", "A"))
					.list();
			}

			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
			}
			if(null != userEntity){
				if(null == userEntity.getSecQuestion1Ans()){
					userEntity.setSecQuestion1Ans("");
				}
				if(null == userEntity.getSecQuestion2Ans()){
					userEntity.setSecQuestion2Ans("");
				}
				if(null == userEntity.getSecQuestion3Ans()){
					userEntity.setSecQuestion3Ans("");
				}
			}
			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isUserExist => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return userEntity;
	}
	*/
	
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
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return emailId;
	}
	
	@SuppressWarnings("unchecked")
	public boolean isValidEmployer(String fein) throws ApplicationException {		
		
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<EmployerEntity> employerList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isValidEmployer => user fein: " + fein);
				employerList = (List<EmployerEntity>) newSession.createCriteria(EmployerEntity.class)
							    .add(Restrictions.like("fein", fein+"%",MatchMode.EXACT)).list();

			if (employerList != null && employerList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidEmployer => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	@SuppressWarnings("unchecked")
	public boolean isValidEmployee(String ssn,String dob) throws ApplicationException {
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<EmployeeEntity> employeeList = null;
			newSession=getSession();	
			newSession.beginTransaction();
			SimpleDateFormat sf = new SimpleDateFormat("MM-dd-yyyy");
			
				log.info("ExternalUserDaoImpl::isValidEmployee => user ssn: " + ssn);
				employeeList = (List<EmployeeEntity>) newSession.createCriteria(EmployeeEntity.class)
						.add(Restrictions.eq("ssn", ssn))					
						.add(Restrictions.eq("dob", sf.parse(dob)))						
						.list();		

			if (employeeList != null && employeeList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidEmployee => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	
	@SuppressWarnings("unchecked")
	public boolean isValidAttorney(String bpr) throws ApplicationException {
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<AttorneyEntity> attorneyList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isValidAttorney => user BPR#: " + bpr);
				attorneyList = (List<AttorneyEntity>) newSession.createCriteria(AttorneyEntity.class)
								.add(Restrictions.like("bpr", bpr+"%",MatchMode.EXACT)).list();

			if (attorneyList != null && attorneyList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidAttorney => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	@SuppressWarnings("unchecked")
	public boolean isValidLA(String bpr) throws ApplicationException {
		
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<AttorneyEntity> attorneyList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isvalidLA => user BPR#: " + bpr);
				attorneyList = (List<AttorneyEntity>) newSession.createCriteria(AttorneyEntity.class)
						.add(Restrictions.like("bpr", bpr+"%",MatchMode.EXACT)).list();						

			if (attorneyList != null && attorneyList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isvalidLA => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	@SuppressWarnings("unchecked")
	public boolean isValidSIFAttorney(String sifAttorneyId) throws ApplicationException {
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<SIFAttorneyEntity> attorneyList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isvalidSIFAttorney => user SIF Attorney Id: " + sifAttorneyId);
				attorneyList = (List<SIFAttorneyEntity>) newSession.createCriteria(SIFAttorneyEntity.class)
						        .add(Restrictions.like("sifAttorneyId", sifAttorneyId+"%",MatchMode.EXACT)).list();

			if (attorneyList != null && attorneyList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isvalidSIFAttorney => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	
	
	@SuppressWarnings("unchecked")
	public boolean isValidOmbudsman(String ombudsmanId) throws ApplicationException {
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<OmbudsmanEntity> ombudsmanList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isValidOmbudsman => user OmbudsmanId: " + ombudsmanId);
				ombudsmanList = (List<OmbudsmanEntity>) newSession.createCriteria(OmbudsmanEntity.class)
						        .add(Restrictions.like("ombudsmanId", ombudsmanId+"%",MatchMode.EXACT)).list();

			if (ombudsmanList != null && ombudsmanList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidOmbudsman => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	
	@SuppressWarnings("unchecked")
	public boolean isValidINS(String insName,String insAdjName) throws ApplicationException {
			
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<InsuranceEntity> insList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isValidINS => user insName: " + insName);
				insList = (List<InsuranceEntity>) newSession.createCriteria(InsuranceEntity.class)
						.add(Restrictions.eq("insuranceName", insName.toUpperCase().trim()))						
						.list();		

			if (insList != null && insList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidINS => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	
	@SuppressWarnings("unchecked")
	public boolean isValidCaseMgr(Long ssn,String cmRegNbr) throws ApplicationException {
			
		Session newSession= null;		
		boolean isValid=false;
		
		try {
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT A.CM_INDV_RGST_ID "
					+ " FROM TNC_CUT_CM_INDV_RGST_H A " );
			StringBuilder sbQueryWhere = new StringBuilder();
			if (null != cmRegNbr) {
				sbQueryWhere.append("A.RGST_NBR = '" + cmRegNbr + "' ");
			}
			if (null != ssn) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(" A.SSN LIKE '%" + ssn + "%' ");
			}
			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" WHERE ");
				sbQuery.append(sbQueryWhere);
			}
			newSession=getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> sdfObjects = (List<Object[]>) query.list();				
				
			if(sdfObjects != null && sdfObjects.size() > 0){
				isValid = true;
			}
			
//				log.info("ExternalUserDaoImpl::isValidCaseMgr => user cmRegNbr: " + cmRegNbr);

		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidCaseMgr => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
		
	}
	
	@SuppressWarnings("unchecked")
	public boolean isValidCMProvider(String regNo) throws ApplicationException {
			
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<CMPrvrRegistrationEntity> cmPvdrList = null;
			newSession=getSession();		
			Criteria criteria = newSession.createCriteria(CMPrvrRegistrationEntity.class);		
			if(regNo != null) {
				criteria = criteria.add(Restrictions.eq("registrationNbr", regNo));
			}
			
			cmPvdrList = criteria.list();
			
			if(cmPvdrList != null && cmPvdrList.size() > 0){
				isValid = true;
			}
			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidCMProvider => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	
	@SuppressWarnings("unchecked")
	public boolean isValidURProvider(String regNo) throws ApplicationException {
			
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<URPrvrRegistrationHEntity> urPvdrList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isValidURProvider => user regNo: " + regNo);
				urPvdrList = (List<URPrvrRegistrationHEntity>) newSession.createCriteria(URPrvrRegistrationHEntity.class)
						.add(Restrictions.eq("urRegistrationNbr", regNo))
						.list();		

			if (urPvdrList != null && urPvdrList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidURProvider => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	
	@SuppressWarnings("unchecked")
	public boolean isValidTPA(String tpaName,String tpaAdjName) throws ApplicationException {
		Session newSession= null;		
		boolean isValid=false;		
		try {
			List<TPAEntity> tpaList = null;
			newSession=getSession();	
			newSession.beginTransaction();
				log.info("ExternalUserDaoImpl::isValidTPA => user insName: " + tpaName);
				tpaList = (List<TPAEntity>) newSession.createCriteria(TPAEntity.class)
						.add(Restrictions.eq("tpaName", tpaName.toUpperCase().trim()))					
						.list();		

			if (tpaList != null && tpaList.size() > 0) {
				isValid = true;
			}			
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::isValidTPA => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return isValid;
	}
	
	@SuppressWarnings("unchecked")
	public List<ExternalUserRequestDocketAccessEntity> getExtUserReqDocketAccessList(String moduleStatus, String statusType) throws ApplicationException {
						
		Session newSession= null;		
		List<ExternalUserRequestDocketAccessEntity> newAccessList = null;
		try {			
			newSession=getSession();
			newSession.beginTransaction();
			if(statusType.equalsIgnoreCase("EAR")){
				newAccessList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)										
						.list();		
			}else if(statusType.equalsIgnoreCase("NEAR")){		
				newAccessList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
						.add(Restrictions.eq("isGrantedAccess", false))
						.add(Restrictions.isNull("accessGrantDate"))
						.add(Restrictions.isNull("accessRemoveDate"))
						.list();		
			}else if(statusType.equalsIgnoreCase("AEAR")){	
				newAccessList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
						.add(Restrictions.eq("isGrantedAccess", true))
						.add(Restrictions.isNull("accessRemoveDate"))
						.list();		
				
			}else if(statusType.equalsIgnoreCase("REAR")){	
				newAccessList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
						.add(Restrictions.eq("isGrantedAccess", false))
						.add(Restrictions.isNotNull("accessRemoveDate"))
						.list();		
			}
			newSession.getTransaction().commit();
			if (newAccessList != null && newAccessList.size() > 0) {
				return newAccessList;
			}			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::getExtUserReqDocketAccessList => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("ext.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return newAccessList;
		
	}
		
	@SuppressWarnings("unchecked")
	public ExternalUserRequestDocketAccess getAccessReqDetails(Long accessReqId) throws ApplicationException {
		ExternalUserRequestDocketAccessEntity extUserReqDocketAccessEntity = null;		
		Session newSession = null;
		ExternalUserRequestDocketAccess user;
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		
		try {
			log.info("ExternalUserDaoImpl::getAccessReqDetails => accessReqId: " + accessReqId);
			newSession = getSession();		
			newSession.beginTransaction();
			List<ExternalUserRequestDocketAccessEntity> extUserReqDocketAccessList = (List<ExternalUserRequestDocketAccessEntity>) newSession.createCriteria(ExternalUserRequestDocketAccessEntity.class)
					.add(Restrictions.eq("requestAccessId", accessReqId)).list();
			newSession.getTransaction().commit();
			if (extUserReqDocketAccessList != null && extUserReqDocketAccessList.size() > 0) {
				extUserReqDocketAccessEntity = extUserReqDocketAccessList.get(0);
				user=new ExternalUserRequestDocketAccess();
				//validate the user with the case.				
				if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Employer") 
						&& !isValidEmployerForCase(extUserReqDocketAccessEntity)){					
					user.setIsAccessEligible(false);
				
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Employee") 
						&& !isValidEmployeeForCase(extUserReqDocketAccessEntity)){
					user.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Attorney") 
						&& !isValidAttorneyForCase(extUserReqDocketAccessEntity)){
					user.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Legal Assistant") 
						&& !isValidAttorneyForCase(extUserReqDocketAccessEntity)){
					user.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("SIF Attorney") 
						&& !isValidSIFAttorneyForCase(extUserReqDocketAccessEntity)){
					user.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Insurance Carrier") 
						&& !isValidINSForCase(extUserReqDocketAccessEntity)){
					user.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("TPA") 
						&& !isValidTPAForCase(extUserReqDocketAccessEntity)){
					user.setIsAccessEligible(false);
				}else if(extUserReqDocketAccessEntity.getRoleName().equalsIgnoreCase("Ombudsman") 
						&& !isValidOmbudsmanForCase(extUserReqDocketAccessEntity)){
					user.setIsAccessEligible(false);
				}else{
					user.setIsAccessEligible(true);
				}
				
				user.setRequestAccessId(extUserReqDocketAccessEntity.getRequestAccessId());
		    	user.setUserId(extUserReqDocketAccessEntity.getUserId());
		    	user.setDocketNo(extUserReqDocketAccessEntity.getDocketNo());
		    	user.setIsGrantedAccess(extUserReqDocketAccessEntity.getApprovalNote() == null
		    			&& extUserReqDocketAccessEntity.getRejectionNote() == null ? null : extUserReqDocketAccessEntity.getIsGrantedAccess());
		    	user.setRoleName(extUserReqDocketAccessEntity.getRoleName());
		    	user.setRequestAccessNote(extUserReqDocketAccessEntity.getRequestAccessNote());
		    	user.setApprovalNote(extUserReqDocketAccessEntity.getApprovalNote());
		    	user.setRejectionNote(extUserReqDocketAccessEntity.getRejectionNote());
		    	if(extUserReqDocketAccessEntity.getAccessGrantDate()!=null){
					user.setAccessGrantDate(format.format(extUserReqDocketAccessEntity.getAccessGrantDate()));
				}
		    	
		    	if(extUserReqDocketAccessEntity.getAccessRemoveDate()!=null){
					user.setAccessRemoveDate(format.format(extUserReqDocketAccessEntity.getAccessRemoveDate()));
				}
		    	else{
		    		user.setAccessRemoveDate(format.format(new Date()));
		    	}
				user.setCreateDate(extUserReqDocketAccessEntity.getCreateDate());
				
			} else {
				throw new ApplicationException(messageUtil.message("ext.dcktreq.not.exist"));
			}
			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::getAccessReqDetails => Unable to fetch user details: " + ex);
			throw new ApplicationException("Error while fetch user details", ex);
		} finally {
			closeSession(newSession);
		}
		return user;
	}
	
	@SuppressWarnings("unchecked")
	public ExternalUser getUserDetails(String userId) throws ApplicationException {
		ExternalUserEntity externalUserEntity = null;		
		Session newSession = null;
		ExternalUser user;
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		
		try {
			log.info("ExternalUserDaoImpl::getUserDetails => userId: " + userId);
			newSession = getSession();		
			newSession.beginTransaction();
			List<ExternalUserEntity> userList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
					.add(Restrictions.eq("userId", userId)).list();
			newSession.getTransaction().commit();
			if (userList != null && userList.size() > 0) {
				externalUserEntity = userList.get(0);
				user=new ExternalUser();
												
				user.setFirstName(externalUserEntity.getFirstName());
				user.setMiddleInit(externalUserEntity.getMiddleInit());
				user.setLastName(externalUserEntity.getLastName());
				user.setEmail(externalUserEntity.getEmail());
				user.setPhoneNo(externalUserEntity.getPhoneNo());
				user.setSifAttorneyId(externalUserEntity.getSifAttorneyId());
				user.setOmbudsmanId(externalUserEntity.getOmbudsmanId());
				user.setTpaName(externalUserEntity.getTpaName());
				user.setTpaAdjusterName(externalUserEntity.getTpaAdjusterName());
				user.setInsuranceName(externalUserEntity.getInsuranceName());
				user.setInsuranceAdjusterName(externalUserEntity.getInsuranceAdjusterName());
				user.setFein(externalUserEntity.getFein());
				user.setBpr(externalUserEntity.getBpr());
				user.setSsn(externalUserEntity.getSsn());
				if(externalUserEntity.getDob() !=null){
					user.setDob(format.format(externalUserEntity.getDob()));
				}
				user.setAddress1(externalUserEntity.getAddress1());
				user.setAddress2(externalUserEntity.getAddress2());
				user.setCity(externalUserEntity.getCity());
				user.setState(externalUserEntity.getState());
				user.setCounty(externalUserEntity.getCounty());
				user.setZip(externalUserEntity.getZip());
				user.setZip2(externalUserEntity.getZip2());
				
			} else {
				throw new ApplicationException(messageUtil.message("ext.user.not.exist"));
			}
			
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::getUserDetails => Unable to fetch user details: " + ex);
			throw new ApplicationException("Error while fetch user details", ex);
		} finally {
			closeSession(newSession);
		}
		return user;
	}
	
	@Override
	public void createOrUpdateDocketAccess(ExternalUserRequestDocketAccessEntity docketAccessEntity)
			throws ApplicationException {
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
			newSession = getSession();
			newSession.beginTransaction();
			docketAccessEntity.setLastUpdateDate(newDate);
			if(docketAccessEntity.getCreateDate() == null){
				docketAccessEntity.setCreateDate(newDate);
			}
			newSession.saveOrUpdate(docketAccessEntity);
			//updateDcktAccess(docketAccessEntity);			
			if (docketAccessEntity.getIsGrantedAccess() && docketAccessEntity.getAccessGrantDate() != null) {				
				EmailUtil.sendMail(getUserEmail(docketAccessEntity.getUserId()), mailBodyApproved, "Docket Access Request");
			}else if(!docketAccessEntity.getIsGrantedAccess() && docketAccessEntity.getAccessRemoveDate() != null){
				EmailUtil.sendMail(getUserEmail(docketAccessEntity.getUserId()), mailBodyRemoved, "Docket Access Request");
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"ExternalUserDaoImpl::createOrUpdateDocketAccess => Unable to create/update docket access: " + ex);
			throw new ApplicationException(messageUtil.message("ext.dcktreq.save.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}
	
	/*@SuppressWarnings("unchecked")
	public ExternalUserEntity authenticateUser(String userId, String password) throws ApplicationException {
		ExternalUserEntity userEntity = null;
		Session newSession =null;
		try {
			newSession = getSession();
			List<ExternalUserEntity> userList = (List<ExternalUserEntity>) newSession
					.createCriteria(ExternalUserEntity.class)
					.add(Restrictions.eq("userId", userId))
					.add(Restrictions.eq("password", SecurityUtil.encrypt(password)))
					.add(Restrictions.eq("status", USER_ACTIVE_STATUS))
					.add(Restrictions.or(Restrictions.lt("loginAttempt", MAX_FAILED_LOGIN_ATTEMPT_NO),
							Restrictions.isNull("loginAttempt")))
					.add(Restrictions.or(Restrictions.lt("forgotPasswordAttempt", MAX_FAILED_LOGIN_ATTEMPT_NO),
							Restrictions.isNull("forgotPasswordAttempt")))
					.list();

			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
				userEntity.setLoginAttempt(0);
				userEntity.setForgotPasswordAttempt(0);
				updateUser(userEntity, newSession);				
			} 
		} catch (ApplicationException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("ExternalUserDaoImpl::authenticateUser => Unable to authenticate user: " + ex);
			throw new ApplicationException(messageUtil.message("auth.user.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userEntity;
	}*/
	
/*	private int daysBetween(Date d1, Date d2){
        return (int)( (d2.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24));
	}
	
	private void updateUser(ExternalUserEntity userEntity, Session newSession) throws ApplicationException {
		try {
			if (USER_ACTIVE_STATUS.equals(userEntity.getStatus()) && userEntity.getAction() != null) {
				userEntity.setLoginAttempt(0);
				userEntity.setForgotPasswordAttempt(0);
			}
			StringBuilder sbSQL = new StringBuilder("Update TNC_MAIN_EXTRN_USER_MSTR set  "
					+ " FRST_NME=:firstName,  LAST_NME=:lastName,  EMAIL=:email, ");
			sbSQL.append("STA=:status, LAST_UPDT_DTE=:updateDate,  LAST_UPDT_BY=:updateBy, PHNE_NBR=:phone ");
			if (userEntity.getActInactDate() != null) {
				sbSQL.append(" , ACTVINACTV_DTE='").append(sdf.format(userEntity.getActInactDate())).append("'");
			}
			if (userEntity.getLoginAttempt() != null) {
				sbSQL.append(" , LOGIN_ATMPT='").append(userEntity.getLoginAttempt()).append("'");
			}
			if (userEntity.getForgotPasswordAttempt() != null) {
				sbSQL.append(" , FORGOT_PSWD_ATMPT='").append(userEntity.getForgotPasswordAttempt()).append("'");
			}			
			sbSQL.append(" where EXTRN_USER_ID=:userId and EXTRN_STFF_ID=:staffId");

			Query query = newSession.createSQLQuery(sbSQL.toString());
			query.setParameter("firstName", userEntity.getFirstName());
			query.setParameter("lastName", userEntity.getLastName());
			query.setParameter("email", userEntity.getEmail());
			query.setParameter("status", userEntity.getStatus());
			query.setParameter("updateDate", userEntity.getLastUpdateDate());
			query.setParameter("updateBy", userEntity.getLastUpdateBy());
			query.setParameter("phone", userEntity.getPhoneNo());
			query.setParameter("userId", userEntity.getUserId());
			query.setParameter("staffId", userEntity.getStaffId());
			query.executeUpdate();
		} catch (Exception ex) {
			log.error("UserDaoImpl::updateUser => Unable to update user " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		}
	}
	*/
	@SuppressWarnings("unchecked")
	public List<ExternalUserRequestDocketAccess> getAccesReqsByUser(String userId) throws ApplicationException {
		Session newSession = getSession();
		List<ExternalUserRequestDocketAccess> list = new ArrayList<ExternalUserRequestDocketAccess>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from ExternalUserRequestDocketAccessEntity where EXTRN_USER_ID=:userId");
			query.setParameter("userId", userId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ExternalUserDaoImpl::getAccesReqsByUser => Unable to fetch ExternalUserRequests ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.petition.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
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
	public Map<Module, Role> getAssignedRolesForUser (String userId) throws ApplicationException {
		Map<Module, Role> assignedRoles = new HashMap<Module, Role>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select umr.MDUL_ID, um.MDUL_NME, umr.ROLE_ID, ur.ROLE_NME "
					+ "from TNC_MAIN_USER_MDUL_ROLE_MSTR umr "
					+ "join TNC_MAIN_MDUL_MSTR um on umr.MDUL_ID = um.MDUL_ID "
					+ "join TNC_MAIN_ROLE_MSTR ur on umr.ROLE_ID = ur.ROLE_ID "
					+ "where umr.ROLE_ID <> -1  and  umr.USER_ID = :userId")
					.setString("userId", userId);
			List<Object[]> resultArray = (List<Object[]>)query.list();
			for (Object[] resultRow : resultArray) {
				Role assignedRole = new Role();
				Module module = new Module();
				module.setModuleId(Long.parseLong(TnCompUtil.nullCheck(resultRow[0])));
				module.setModuleName(TnCompUtil.nullCheck(resultRow[1]));
				assignedRole.setRoleId(Long.parseLong(TnCompUtil.nullCheck(resultRow[2])));
				assignedRole.setRoleName(TnCompUtil.nullCheck(resultRow[3]));
				assignedRoles.put(module, assignedRole);
			}
			newSession.getTransaction().commit();
		}  catch (Exception e) {
			log.error("Cannot get roles for moduleId - " , e);
			throw new ApplicationException("Cannot get roles for moduleId - ", e);
		} finally {
			closeSession(newSession);	
		}
		return assignedRoles;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<ActionEntity> getActionsByRoleId(Long roleId) throws ApplicationException {
		List<ActionEntity> actionEntities = new ArrayList<ActionEntity>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select a.* " 
									+ " from  TNC_MAIN_ACTN_MSTR a "
									+ " join TNC_MAIN_ROLE_ACTN_MSTR ar on ar.ACTN_ID = a.ACTN_ID "
					+ " and ar.ROLE_ID = :roleId"
					)
					.addEntity(ActionEntity.class)
					.setLong("roleId", roleId);
			actionEntities = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot get actions for roleId - " + roleId, e);
			throw new ApplicationException("Cannot get actions for roleId - " + roleId, e);
		} finally {
			closeSession(newSession);
		}
		return actionEntities;
	}
	
	
	@Override
	public List<ExternalUserRequestDocketAccessHistoryEntity> getDocketAccessHistoryList(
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
			throw new ApplicationException(messageUtil.message("dockt.hstacs.list.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	@SuppressWarnings("unchecked")
	public boolean checkIsGrantedAccess(String userId) throws ApplicationException {
		Session newSession = getSession();
		List<ExtUserRqstCmurAccessMstrEntity> list = new ArrayList<ExtUserRqstCmurAccessMstrEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from ExtUserRqstCmurAccessMstrEntity where EXTRN_USER_ID=:userId");
			query.setParameter("userId", userId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ExternalUserDaoImpl::getAccesReqsByUser => Unable to fetch ExternalUserRequests ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.petition.error"));
		} finally {
			closeSession(newSession);
		}
		if (list.isEmpty()){
			return false;
		}else {
			return true;
		}
	}


}
