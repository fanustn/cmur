package com.tn.gov.dao;

//import java.awt.Graphics;
import java.awt.image.BufferedImage;
//import java.awt.image.DataBufferByte;
//import java.awt.image.WritableRaster;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
//import java.io.InputStream;
import java.math.BigDecimal;
//import java.math.BigInteger;
//import java.sql.Blob;
//import java.sql.Clob;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
//import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
//import javax.swing.ImageIcon;
import javax.xml.bind.DatatypeConverter;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
//import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import com.tn.gov.entity.ActionEntity;
import com.tn.gov.entity.AdminDaysEntity;
import com.tn.gov.entity.BannerAlertEntity;
import com.tn.gov.entity.ConferenceRoomEntity;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.LocationEntity;
import com.tn.gov.entity.ModuleEntity;
import com.tn.gov.entity.RoleEntity;
import com.tn.gov.entity.UserEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.Claim;
//import com.tn.gov.model.KeyFieldUpdtClaimant;
import com.tn.gov.model.Module;
import com.tn.gov.model.Role;
import com.tn.gov.model.SecurityQuestion;
import com.tn.gov.model.User;
import com.tn.gov.service.ClaimsService;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.SecurityUtil;
import com.tn.gov.util.TnCompUtil;
import com.tn.gov.util.UserStatus;

@Repository("userDao")
@Transactional
public class UserDaoImpl extends CustomHibernateDaoSupport implements UserDao {
	private static final Integer MAX_FAILED_LOGIN_ATTEMPT_NO = 5;
	private static final String USER_LOCKED_STATUS = "L";
	private static final String USER_ACTIVE_STATUS = "A";
	private static final String USER_INACTIVE_STATUS = "I";
	private static final Logger log = LogManager.getLogger(UserDaoImpl.class);
	private SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yy");
	public static final String DEFAULT_PDWD="Letme1n";
	private static final int PWD_EXPIRTY_DAYS=90;

	@Autowired
	private MessagesUtil messageUtil;

	@Autowired
	private ClaimsService claimsService;
	
	@SuppressWarnings("unchecked")
	public UserEntity authenticateUser(String userId, String password) throws ApplicationException {
		UserEntity userEntity = null;
		Session newSession =null;
		
		try {
			newSession = getSession();
			newSession.beginTransaction();
			List<UserEntity> userList = (List<UserEntity>) newSession
					.createCriteria(UserEntity.class)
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
				int daysInactive = 0;
				if(userEntity.getInactiveDate()!=null){
					daysInactive = daysBetween(userEntity.getInactiveDate(),new Date());
					if(daysInactive>=0){
						userEntity.setStatus(USER_INACTIVE_STATUS);
						userEntity.setActInactDate(new Date());	
					}
				}
				updateUser(userEntity, newSession);
				newSession.getTransaction().commit();
				//Check whether user reset password date is past 90 days
				int days = daysBetween(userEntity.getPwdResetDate(), new Date());				
				if(days > PWD_EXPIRTY_DAYS){
					throw new ApplicationException(messageUtil.message("Password expired"));
				}
				
				if(userEntity.getInactiveDate()!=null){
					if(daysInactive>=0){
						/*userEntity.setStatus(USER_INACTIVE_STATUS);
						userEntity.setActInactDate(new Date());					
						updateUser(userEntity, newSession);
						if (!tx.wasCommitted())
						    tx.commit();*/
						//newSession.getTransaction().commit();	
						throw new ApplicationException(messageUtil.message("auth.user.inactive"));				
					}
				}
				
				if(password.equals(DEFAULT_PDWD)){
					userEntity.setResetPwdFlag(true);
				}
				insertLoginEntry(userId);
			} else {
				userList = newSession.createQuery("from UserEntity where userId=:userId").setString("userId", userId).list();
				if (userList != null && userList.size() > 0) {
					String errorMessage = messageUtil.message("Invalid Credentials");
					userEntity = userList.get(0);
					if(userEntity.getStatus().equalsIgnoreCase("C")){
						errorMessage = messageUtil.message("Invalid Credentials");
						throw new ApplicationException(errorMessage);
					}
					if(userEntity.getStatus().equalsIgnoreCase("I")){
						errorMessage = messageUtil.message("Invalid Credentials");
						throw new ApplicationException(errorMessage);
					}
					userEntity
							.setLoginAttempt((userEntity.getLoginAttempt() == null ? 1 : userEntity.getLoginAttempt() + 1));
					if (userEntity.getLoginAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO 
							|| userEntity.getForgotPasswordAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO) {
						userEntity.setStatus(USER_LOCKED_STATUS);
						userEntity.setActInactDate(new Date());
						errorMessage = messageUtil.message("Account Locked");
					}
					updateUser(userEntity, newSession);
					newSession.getTransaction().commit();
					throw new ApplicationException(errorMessage);
				} else {
					throw new ApplicationException(messageUtil.message("Invalid Credentials"));
				}
			}
			//newSession.getTransaction().commit();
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
	
	public UserEntity authenticateUserPassword(String userId, String password) throws ApplicationException {
		UserEntity userEntity = null;
		Session newSession =null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			List<UserEntity> userList = (List<UserEntity>) newSession
					.createCriteria(UserEntity.class)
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
				//Check whether user reset password date is past 90 days
				int days = daysBetween(userEntity.getPwdResetDate(), new Date());				
				
			}
			/*else {
				userList = newSession.createQuery("from UserEntity where userId=:userId").setString("userId", userId).list();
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
					updateUser(userEntity, newSession);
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
	
	public void createOrUpdateUser(UserEntity userEntity,User user) throws ApplicationException {
		String mailBody = "Hello "+ userEntity.getUserId() + ", <BR>Here are your credentials for TnComp : <BR>" 
							+ "User Id is : " + userEntity.getUserId() + "<BR>" 
							+ "User Password is : " + DEFAULT_PDWD + " <BR>Please reset your password asap. <BR>Thanks!";
		Session newSession = null;
		try {
			log.info("UserDaoImpl::createOrUpdateUser => UserEntity data=" + userEntity.toString());
			Date newDate = new Date();
			//userEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(userEntity.getAction())) {
				if (isUserExist(userEntity.getUserId()) != null) {
					throw new ApplicationException(messageUtil.formattedMessage("adm.user.exists", userEntity.getUserId()));
				}
				userEntity.setPassword(SecurityUtil.encrypt(DEFAULT_PDWD)); // default password
				userEntity.setPwdResetDate(newDate);
				userEntity.setCreateDate(newDate);
				userEntity.setLastUpdateDate(newDate);
				//userEntity.setSignImg(Hibernate.getLobCreator(newSession).createClob(user.getSigImg()));
				/*Clob clob = new javax.sql.rowset.serial.SerialClob(user.getSigImg().toCharArray());
				clob.setString(1, user.getSigImg());
				userEntity.setSignImg(clob);*/
				//user.setSignImg(new javax.sql.rowset.serial.SerialClob(user.getSigImg().toCharArray()));
				newSession.saveOrUpdate(userEntity);
				EmailUtil.sendMail(userEntity.getEmail(), mailBody, "TNComp - New User Account");
			} else {
				userEntity.setPwdResetDate(newDate);
				userEntity.setLastUpdateDate(newDate);

				byte[] imagedata = DatatypeConverter.parseBase64Binary(userEntity.getConvertSigString().substring(userEntity.getConvertSigString().indexOf(",") + 1));
				BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(imagedata));
				File filen = new File("img_s.png");
				ImageIO.write(bufferedImage, "png", filen);
				
				byte[] bFile = new byte[(int) filen.length()];
				try (FileInputStream fileInputStream = new FileInputStream(filen)) {
					fileInputStream.read(bFile);
				    //fileInputStream.close();
				} catch (Exception ex) {
					log.error("UserDaoImpl::createOrUpdateUser => Unable to create/update user: " + ex);
					throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
				} 
			    userEntity.setSignatureImg(bFile);
			    
				newSession.saveOrUpdate(userEntity);
				
			}
			if (userEntity.isNewRole()) {
				insertOrUpdateModules(userEntity, newSession);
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
	
	public void createOrUpdateExternalUser(ExternalUserEntity externalUserEntity,User user) throws ApplicationException {
		String mailBody = "Hello "+ externalUserEntity.getUserId() + ", <BR>Here are your credentials for TnComp : <BR>" 
				+ "User Id is : " + externalUserEntity.getUserId() + "<BR>" 
				+ "User Password is : " + DEFAULT_PDWD + " <BR>Please reset your password asap. <BR>Thanks!";
		Session newSession = null;
		try {
			log.info("UserDaoImpl::createOrUpdateExternalUser => UserEntity data=" + externalUserEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(externalUserEntity.getAction())) {
				if (isUserExist(externalUserEntity.getUserId()) != null) {
					throw new ApplicationException(messageUtil.formattedMessage("adm.user.exists", externalUserEntity.getUserId()));
				}
				externalUserEntity.setPassword(SecurityUtil.encrypt(DEFAULT_PDWD)); // default password
				externalUserEntity.setPwdResetDate(newDate);
				externalUserEntity.setCreateDate(newDate);
				externalUserEntity.setLastUpdateDate(newDate);
				newSession.saveOrUpdate(externalUserEntity);
				EmailUtil.sendMail(externalUserEntity.getEmail(), mailBody, "TNComp - New External User Account");
				
			} else {
				externalUserEntity.setLastUpdateDate(newDate);
				newSession.saveOrUpdate(externalUserEntity);
			}
			
			newSession.getTransaction().commit();
		} catch (ApplicationException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("UserDaoImpl::createOrUpdateExternalUser => Unable to create/update user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		} finally{
			closeSession(newSession);
		}
	}

	public void forgotPassword(UserEntity userEntity) throws ApplicationException {
		String subject = "TNComp - Here is your password";
		String body="Hello "+ userEntity.getUserId() + ", <BR>Here is your password for TnComp : " + DEFAULT_PDWD + " <BR>Please reset your password asap. <BR>Thanks!";
		UserEntity newUserEntity = isActiveUserExist(userEntity.getUserId());
		if(newUserEntity == null){
			String errorMessage = "User account is Closed or Locked, contact system adminitrator to unlock the account";
			throw new ApplicationException(errorMessage);
		} else {
			if(userEntity.getEmail().equalsIgnoreCase(newUserEntity.getEmail()) &&
				userEntity.getSecQuestion1() == newUserEntity.getSecQuestion1() &&
				userEntity.getSecQuestion1Ans().equalsIgnoreCase(newUserEntity.getSecQuestion1Ans()) &&
				userEntity.getSecQuestion2() == newUserEntity.getSecQuestion2() &&
				userEntity.getSecQuestion2Ans().equalsIgnoreCase(newUserEntity.getSecQuestion2Ans()) &&
				userEntity.getSecQuestion3() == newUserEntity.getSecQuestion3() &&
				userEntity.getSecQuestion3Ans().equalsIgnoreCase(newUserEntity.getSecQuestion3Ans())){
					updateUserPassword(userEntity.getUserId());
					EmailUtil.sendMail(userEntity.getEmail(), body, subject);
				} else {
					String errorMessage = messageUtil.message("auth.user.forgot.error");
					newUserEntity.setForgotPasswordAttempt((newUserEntity.getForgotPasswordAttempt() == null ? 
							1 : newUserEntity.getForgotPasswordAttempt() + 1));
					//TODO:send email to supervisor/admin after 2 failed attempts about suspicious activity
					if (newUserEntity.getForgotPasswordAttempt() >= MAX_FAILED_LOGIN_ATTEMPT_NO) {
						newUserEntity.setStatus(USER_LOCKED_STATUS);
						newUserEntity.setActInactDate(new Date());
						//TODO:send email to supervisor/admin about locking
						errorMessage=messageUtil.message("auth.user.locked");
					}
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
		UserEntity newUserEntity = isActiveUserExist(email);
		if (newUserEntity != null) {
			String subject = "TNComp - Here is your UserId";
			String body="Hello "+ newUserEntity.getUserId() + ", <BR>Here is your userId for TnComp : "+newUserEntity.getUserId()+" <BR>Please use this userId to login to the application. <BR>Thanks!";			
			EmailUtil.sendMail(newUserEntity.getEmail(), body, subject);
		} else {
			throw new ApplicationException(messageUtil.message("Invalid Credentials"));
		}
	}

	public void updatePasswordAndQuestions(User user) throws ApplicationException {
		Session newSession = null;
		try {
			UserEntity savedUser = authenticateUserPassword(user.getUserId(), user.getCurrPassword());
			if(savedUser != null) {
				StringBuilder sbSQL=new StringBuilder("Update TNC_MAIN_USER_MSTR set USER_PSWD=:password,PSWD_RSET_DTE=SYSDATE ");
				if(user.getEmail()!=null && user.getEmail().trim().length()>0) {
					sbSQL.append(",EMAIL=:email, SEC_QST_1=:qstn1, SEC_QST_1_ANSR=:qstn1ans, SEC_QST_2=:qstn2, ");
					sbSQL.append("SEC_QST_2_ANSR=:qstn2ans, SEC_QST_3=:qstn3, SEC_QST_3_ANSR=:qstn3ans ");
				}
				sbSQL.append("where USER_ID=:userId and USER_PSWD=:currPassword and STA='A'");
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
			}
			else {
				log.error("UserDaoImpl::updatePasswordAndQuestions => Unable to update user Invalid Password" );
				throw new ApplicationException(messageUtil.message("adm.user.save.error") + " Invalid Password ");
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::updatePasswordAndQuestions => Unable to update user " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error")+ ex.getMessage());
		} finally{
			closeSession(newSession);
		}
	}

	
	public void updatePasswordAndQuestionsLogin(User user) throws ApplicationException {
		Session newSession = null;
		try {
			UserEntity savedUser = authenticateUserPassword(user.getUserId(), user.getCurrPassword());
			if(savedUser != null) {
				StringBuilder sbSQL=new StringBuilder("Update TNC_MAIN_USER_MSTR set USER_PSWD=:password,PSWD_RSET_DTE=SYSDATE ");
				
					sbSQL.append(", SEC_QST_1=:qstn1, SEC_QST_1_ANSR=:qstn1ans, SEC_QST_2=:qstn2, ");
					sbSQL.append("SEC_QST_2_ANSR=:qstn2ans, SEC_QST_3=:qstn3, SEC_QST_3_ANSR=:qstn3ans ");
				
				sbSQL.append("where USER_ID=:userId and USER_PSWD=:currPassword and STA='A'");
				newSession=getSession();
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery(sbSQL.toString());
				query.setParameter("password", SecurityUtil.encrypt(user.getPassword()));
				
				query.setParameter("qstn1", user.getSecQuestion1Id());
				query.setParameter("qstn1ans", user.getSecQuestion1Ans());
				query.setParameter("qstn2", user.getSecQuestion2Id());
				query.setParameter("qstn2ans", user.getSecQuestion2Ans());
				query.setParameter("qstn3", user.getSecQuestion3Id());
				query.setParameter("qstn3ans", user.getSecQuestion3Ans());
				
				query.setParameter("userId", user.getUserId());
				query.setParameter("currPassword", SecurityUtil.encrypt(user.getCurrPassword()));
				query.executeUpdate();
				newSession.getTransaction().commit();
			}
			else {
				log.error("UserDaoImpl::updatePasswordAndQuestions => Unable to update user Invalid Password" );
				throw new ApplicationException(messageUtil.message("adm.user.save.error") + " Invalid Password ");
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::updatePasswordAndQuestions => Unable to update user " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error")+ ex.getMessage());
		} finally{
			closeSession(newSession);
		}
	}
	private void updateUserPassword(String userId) throws ApplicationException {
		Session newSession= null;
		try {
			StringBuilder sbSQL=new StringBuilder("Update TNC_MAIN_USER_MSTR set USER_PSWD=:password,LOGIN_ATMPT=0, PSWD_RSET_DTE=SYSDATE ");
			sbSQL.append(" where USER_ID=:userId and STA='A'");
			newSession=getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbSQL.toString());
			query.setParameter("password", SecurityUtil.encrypt(DEFAULT_PDWD));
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

	private void updateUser(UserEntity userEntity, Session newSession) throws ApplicationException {
		try {
			if (USER_ACTIVE_STATUS.equals(userEntity.getStatus()) && userEntity.getAction() != null) {
				userEntity.setLoginAttempt(0);
				userEntity.setForgotPasswordAttempt(0);
			}
			StringBuilder sbSQL = new StringBuilder("Update TNC_MAIN_USER_MSTR set  "
					+ " FRST_NME=:firstName,  LAST_NME=:lastName,  EMAIL=:email, ");
			sbSQL.append("STA=:status, LAST_UPDT_DTE=:updateDate,  LAST_UPDT_BY=:updateBy, PHNE_NBR=:phone ");
			if (userEntity.getLocationId() != null) {
				sbSQL.append(" , LOC_ID=").append(userEntity.getLocationId());
			}
			if (userEntity.getActInactDate() != null) {
				sbSQL.append(" , ACTVINACTV_DTE='").append(sdf.format(userEntity.getActInactDate())).append("'");
			}
			if (userEntity.getLoginAttempt() != null) {
				sbSQL.append(" , LOGIN_ATMPT='").append(userEntity.getLoginAttempt()).append("'");
			}
			if (userEntity.getForgotPasswordAttempt() != null) {
				sbSQL.append(" , FORGOT_PSWD_ATMPT='").append(userEntity.getForgotPasswordAttempt()).append("'");
			}
			/*if (userEntity.getSignImg() != null) {
				sbSQL.append(" , SIG_IMG2 =").append("utl_raw.cast_to_raw('").append(userEntity.getSignImg()).append("')");
			}*/
			/*if (userEntity.getSignatureImg() != null) {
				sbSQL.append(" , SIGN_IMG =").append("utl_raw.cast_to_raw('").append(userEntity.getSignatureImg()).append("')");
			}*/
			sbSQL.append(" where USER_ID=:userId and STFF_ID=:staffId");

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

	private void insertOrUpdateModules(UserEntity userEntity, Session newSession) throws ApplicationException {
		Map<String, String> availableRolesModules = new HashMap<String, String>();
		try {
			List<Module> modules = userEntity.getModules();
			if (modules == null || modules.size() == 0) {
				return;
			}
			Date newDate = new Date();
			Query query = null;
			for (Module module : modules) {
				if (isUserModuleExist(userEntity.getUserId(), module.getModuleId())) {
					query=newSession.createSQLQuery("Update TNC_MAIN_USER_MDUL_ROLE_MSTR set ROLE_ID=:roleId,LAST_UPDT_DTE=:updateDate,LAST_UPDT_BY=:updateBy, MGR_ID=:managerId  "
									+ "where USER_ID=:userId and MDUL_ID=:moduleId");
				} else {
					query=newSession.createSQLQuery("INSERT INTO TNC_MAIN_USER_MDUL_ROLE_MSTR(USER_ID,MDUL_ID,ROLE_ID, CRTE_DTE,CRTE_BY,"
									+ "LAST_UPDT_DTE,LAST_UPDT_BY,MGR_ID) values(:userId,:moduleId,:roleId,:createDate,:createBy,:updateDate,:updateBy,:managerId)");
					query.setParameter("createDate", sdf.format(newDate));
					query.setParameter("createBy", userEntity.getCreateBy());
				}
				query.setParameter("roleId", module.getRoleId());
				query.setParameter("userId", userEntity.getUserId());
				query.setParameter("moduleId", module.getModuleId());
				query.setParameter("updateDate", sdf.format(newDate));
				query.setParameter("updateBy", userEntity.getLastUpdateBy());
				query.setParameter("managerId", module.getManagerId());
				query.executeUpdate();
				if (module.getRoleId() > -1) {
					availableRolesModules.put(module.getModuleName(), findByRoleId(module.getRoleId()).getRoleName());
				}				
			}			
		} catch (Exception ex) {
			log.error("UserDaoImpl::insertOrUpdateModules => Unable to insert or update user modules " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.modules"), ex);
		}
		if (availableRolesModules.size() > 0) {
			StringBuilder msgBody = new StringBuilder("Hello "+ userEntity.getUserId() + ", <BR>Your account is now assigned to following roles: <BR>"); 
			for (Map.Entry<String, String> entry : availableRolesModules.entrySet()) {
				msgBody.append(entry.getValue()).append(" in ").append(entry.getKey()).append("<BR>");
			}
			msgBody.append("Thanks!");
			EmailUtil.sendMail(userEntity.getEmail(), msgBody.toString(), "TNComp - New Role Assignment");
		}
	}

	@SuppressWarnings("unchecked")
	private boolean isUserModuleExist(String userId, Long moduleId) throws ApplicationException {
		boolean recordExist = false;
		Session newSession= null;
		try {
			log.info("UserDaoImpl::isUserModuleExist => user id: " + userId + "-" + moduleId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT M.MDUL_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR M "+
			"WHERE M.USER_ID='").append(userId).append("' AND M.MDUL_ID=").append(moduleId);
			newSession=getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> moduleObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			if (moduleObjects != null && moduleObjects.size() > 0) {
				recordExist = true;
			}
			
		} catch (Exception ex) {
			log.error("UserDaoImpl::isUserModuleExist => Unable to check user modules " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.check.modules"), ex);
		} finally{
			closeSession(newSession);
		}
		return recordExist;
	}

	@SuppressWarnings("unchecked")
	private UserEntity isActiveUserExist(String userIdorEmail) throws ApplicationException {
		UserEntity userEntity = null;
		Session newSession= null;
		try {
			List<UserEntity> userList = null;
			newSession=getSession();
			newSession.beginTransaction();
			if (userIdorEmail.contains("@") && userIdorEmail.contains(".")) {
				log.info("UserDaoImpl::isActiveUserExist => user email: " + userIdorEmail);
				userList = (List<UserEntity>) newSession.createCriteria(UserEntity.class)
						.add(Restrictions.eq("email", userIdorEmail))					
						.add(Restrictions.eq("status", "A"))
						.list();
			} else {
				log.info("UserDaoImpl::isActiveUserExist => user id: " + userIdorEmail);
				userList = (List<UserEntity>) newSession.createCriteria(UserEntity.class)
						.add(Restrictions.eq("userId", userIdorEmail))					
					.add(Restrictions.eq("status", "A"))
					.list();
			}
			newSession.getTransaction().commit();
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
			log.error("UserDaoImpl::isActiveUserExist => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return userEntity;
	}
	
	@SuppressWarnings("unchecked")
	private UserEntity isUserExist(String userIdorEmail) throws ApplicationException {
		UserEntity userEntity = null;
		Session newSession= null;
		try {
			List<UserEntity> userList = null;
			newSession=getSession();
			newSession.beginTransaction();
			if (userIdorEmail.contains("@") && userIdorEmail.contains(".")) {
				log.info("UserDaoImpl::isUserExist => user email: " + userIdorEmail);
				userList = (List<UserEntity>) newSession.createCriteria(UserEntity.class)
						.add(Restrictions.eq("email", userIdorEmail))					
						/*.add(Restrictions.eq("status", "A"))*/
						.list();
			} else {
				log.info("UserDaoImpl::isUserExist => user id: " + userIdorEmail);
				userList = (List<UserEntity>) newSession.createCriteria(UserEntity.class)
						.add(Restrictions.eq("userId", userIdorEmail))					
					/*.add(Restrictions.eq("status", "A"))*/
					.list();
			}
			newSession.getTransaction().commit();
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
			log.error("UserDaoImpl::isUserExist => Unable to fetch user: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		return userEntity;
	}

	@SuppressWarnings("unchecked")
	public UserEntity findByUserId(String userId) throws ApplicationException {
		UserEntity userEntity = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::findByUserId => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			List<UserEntity> userList = (List<UserEntity>) newSession.createCriteria(UserEntity.class)
					.add(Restrictions.eq("userId", userId))					
					.list();
			newSession.getTransaction().commit();
			if (userList != null && userList.size() > 0) {
				userEntity = userList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("adm.user.not.exist::"+userId));
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::findByUserId => Unable to fetch user: " + userId +" Exception:" + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userEntity;
	}
	@SuppressWarnings("unchecked")
	public ExternalUserEntity findByExternalUserId(String userId) throws ApplicationException {
		ExternalUserEntity externalUserEntity = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::findByUserId => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ExternalUserEntity> externalUserList = (List<ExternalUserEntity>) newSession.createCriteria(ExternalUserEntity.class)
					.add(Restrictions.eq("userId", userId))					
					.list();
			newSession.getTransaction().commit();
			if (externalUserList != null && externalUserList.size() > 0) {
				externalUserEntity = externalUserList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("adm.user.not.exist::"+userId));
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::findByExternalUserId => Unable to fetch user: " + userId +" Exception:" + ex);
			throw new ApplicationException(messageUtil.message("adm.user.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return externalUserEntity;
	}
	@SuppressWarnings("unchecked")
	public UserEntity findActiveUserId(String userId) throws ApplicationException {
		UserEntity userEntity = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::findActiveUserId => user id: " + userId);
			newSession = getSession();
			newSession.beginTransaction();
			List<UserEntity> userList = (List<UserEntity>) newSession.createCriteria(UserEntity.class)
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

	@SuppressWarnings("unchecked")
	public List<UserEntity> getUserList(String userId) throws ApplicationException {
		List<UserEntity> userList = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getUserList => user id: " + userId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT DISTINCT U.USER_ID, U.FRST_NME, U.LAST_NME, U.EMAIL,L.CTY, U.STA, U.ACTVINACTV_DTE "+
			"FROM TNC_MAIN_USER_MSTR U "+
			"LEFT OUTER JOIN TNC_MAIN_LOC_MSTR L ON L.LOC_ID=U.LOC_ID "+
			"INNER JOIN TNC_MAIN_USER_MDUL_ROLE_MSTR M ON M.USER_ID=U.USER_ID "+
			"AND MDUL_ID in ( SELECT MDUL_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID='");
			sbQuery.append(userId).append("')");
			userList = new ArrayList<UserEntity>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> userObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : userObjects) {
				UserEntity userEntity = new UserEntity();
				userEntity.setUserId(TnCompUtil.nullCheck(object[0]));
				userEntity.setFirstName(TnCompUtil.nullCheck(object[1]));
				userEntity.setLastName(TnCompUtil.nullCheck(object[2]));
				userEntity.setEmail(TnCompUtil.nullCheck(object[3]));
				userEntity.setLocation(TnCompUtil.nullCheck(object[4]));
				userEntity.setStatus(UserStatus.getStatus(TnCompUtil.nullCheck(object[5])));
				userEntity.setActInactDate(object[6] != null ? (Date)object[6] : null);
				userList.add(userEntity);
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::getUserList => Unable to fetch users: " + ex);
			throw new ApplicationException(messageUtil.message("adm.users.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return userList;
	}
	
	public List<ExternalUserEntity> getExternalUserList() throws ApplicationException {
		List<ExternalUserEntity> externalUserList = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getExternalUserList => ");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT * FROM TNC_MAIN_EXTRN_USER_MSTR");
			externalUserList = new ArrayList<ExternalUserEntity>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> userObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : userObjects) {
				ExternalUserEntity externalUserEntity = new ExternalUserEntity();
				externalUserEntity.setUserId(TnCompUtil.nullCheck(object[1]));
				externalUserEntity.setFirstName(TnCompUtil.nullCheck(object[3]));
				externalUserEntity.setLastName(TnCompUtil.nullCheck(object[5]));
				externalUserEntity.setEmail(TnCompUtil.nullCheck(object[6]));
				externalUserEntity.setCity(TnCompUtil.nullCheck(object[10]));
				externalUserEntity.setStatus(UserStatus.getStatus(TnCompUtil.nullCheck(object[35])));
			
				externalUserList.add(externalUserEntity);
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::getExternalUserList => Unable to fetch users: " + ex);
			throw new ApplicationException(messageUtil.message("adm.users.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return externalUserList;
	}
	
	@SuppressWarnings("unchecked")
	public List<UserEntity> getLegalAssistantList(String mgrId) throws ApplicationException {
		List<UserEntity> legalAssistantList = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getLegalAssistantList => mgr id: " + mgrId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT DISTINCT U.USER_ID, U.FRST_NME, U.LAST_NME, U.EMAIL, U.STA, U.ACTVINACTV_DTE "+
			"FROM TNC_MAIN_USER_MSTR U "+
			"WHERE U.USER_ID in ( SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MGR_ID='");
			sbQuery.append(mgrId).append("')");
			legalAssistantList = new ArrayList<UserEntity>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> userObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : userObjects) {
				UserEntity userEntity = new UserEntity();
				userEntity.setUserId(TnCompUtil.nullCheck(object[0]));
				userEntity.setFirstName(TnCompUtil.nullCheck(object[1]));
				userEntity.setLastName(TnCompUtil.nullCheck(object[2]));
				userEntity.setEmail(TnCompUtil.nullCheck(object[3]));
				userEntity.setStatus(UserStatus.getStatus(TnCompUtil.nullCheck(object[4])));
				userEntity.setActInactDate(object[5] != null ? (Date)object[5] : null);
				legalAssistantList.add(userEntity);
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::getLegalAssistantList => Unable to fetch users: " + ex);
			throw new ApplicationException(messageUtil.message("adm.users.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return legalAssistantList;
	}

	@SuppressWarnings("unchecked")
	public List<LocationEntity> getLocationList() throws ApplicationException {
		List<LocationEntity> locationList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			locationList = (List<LocationEntity>) newSession.createQuery("from LocationEntity").list();
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("UserDaoImpl::getLocationList => Unable to fetch locations: " + ex);
			throw new ApplicationException(messageUtil.message("adm.loc.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return locationList;
	}
	
	
	@SuppressWarnings("unchecked")
	public List<ConferenceRoomEntity> getConferenceRoomList() throws ApplicationException {
		List<ConferenceRoomEntity> conferenceRoomList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			conferenceRoomList = (List<ConferenceRoomEntity>) newSession.createQuery("from ConferenceRoomEntity").list();
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("UserDaoImpl::getConferenceRoomList => Unable to fetch conference rooms: " + ex);
			throw new ApplicationException(messageUtil.message("adm.loc.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return conferenceRoomList;
	}

	@SuppressWarnings({ "unchecked" })
	public List<User> getUsersByRoleId(String roleId) throws ApplicationException {
		List<User> users = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getUsersByRoleId => roleId: " + roleId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT U.USER_ID, U.FRST_NME, U.LAST_NME,U.EMAIL FROM TNC_MAIN_USER_MDUL_ROLE_MSTR M "+
			"INNER JOIN TNC_MAIN_USER_MSTR U ON M.USER_ID=U.USER_ID "+
			"WHERE M.ROLE_ID=");
			sbQuery.append(roleId).append(" ORDER BY U.FRST_NME, U.LAST_NME ");
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> userObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			users = new ArrayList<User>();
			
			for (Object[] object : userObjects) {
				User user = new User();
				user.setUserId(TnCompUtil.nullCheck(object[0]));
				user.setFirstName(TnCompUtil.nullCheck(object[1]));
				user.setLastName(TnCompUtil.nullCheck(object[2]));	
				user.setEmail(TnCompUtil.nullCheck(object[3]));
				users.add(user);
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::getUsersByRoleId => Unable to fetch modules, roles by userId: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.role.error"), ex);
		} finally {
			closeSession(newSession);
		}		
		return users;
	}
	
	
	@SuppressWarnings({ "unchecked" })
	public List<User> getAllMediatorUsersByRoleId(String roleId) throws ApplicationException {
		List<User> users = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getUsersByRoleId => roleId: " + roleId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT U.USER_ID, U.FRST_NME, U.LAST_NME,U.EMAIL FROM TNC_MAIN_USER_MDUL_ROLE_MSTR M "+
			"INNER JOIN TNC_MAIN_USER_MSTR U ON M.USER_ID=U.USER_ID "+
			"WHERE M.ROLE_ID IN (");
			sbQuery.append(roleId).append(") ORDER BY U.FRST_NME, U.LAST_NME   ");
			/*sbQuery.append("UNION (SELECT U2.USER_ID, U2.FRST_NME, U2.LAST_NME,U2.EMAIL FROM TNC_MAIN_USER_MSTR U2 " +
			" WHERE U2.USER_ID IN ((SELECT U3.USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR M1 "+
			"INNER JOIN TNC_MAIN_USER_MSTR U3 ON M1.USER_ID=U3.USER_ID AND U3.STA='A' "+
			"WHERE M1.ROLE_ID= "+roleId+ " ) UNION (SELECT U4.USER_ID FROM TNC_MAIN_USER_MSTR U4 WHERE"
					+ "U4.USER_ID IN (SELECT U5.USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR M2 "+
			"INNER JOIN TNC_MAIN_USER_MSTR U5 ON M2.USER_ID=U5.USER_ID AND U5.STA='A' "+
			"WHERE M0.ROLE_ID= "+roleId
					+ ") "
					+ ")" 
			+ ") ORDER BY U2.FRST_NME, U2.LAST_NME ) ");*/
			
			
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> userObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			users = new ArrayList<User>();
			
			for (Object[] object : userObjects) {
				User user = new User();
				user.setUserId(TnCompUtil.nullCheck(object[0]));
				user.setFirstName(TnCompUtil.nullCheck(object[1]));
				user.setLastName(TnCompUtil.nullCheck(object[2]));	
				user.setEmail(TnCompUtil.nullCheck(object[3]));
				users.add(user);
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::getUsersByRoleId => Unable to fetch modules, roles by userId: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.role.error"), ex);
		} finally {
			closeSession(newSession);
		}		
		return users;
	}

	@SuppressWarnings({ "unchecked" })
	public List<Module> getModulesRolesByUserId(String userId) throws ApplicationException {
		List<Module> modules = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getModulesRolesByUserId => user id: " + userId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT R.ROLE_ID, R.ROLE_NME, M.MDUL_ID,M.ROLE_ID AS SELECTED_ROLE,U.MDUL_NME,U.MDUL_LINK, M.MGR_ID,U.MDUL_DISPLAY FROM TNC_MAIN_USER_MDUL_ROLE_MSTR M "+
			"INNER JOIN TNC_MAIN_ROLE_MSTR R ON r.MDUL_ID=m.MDUL_ID "+
			"INNER JOIN TNC_MAIN_MDUL_MSTR U ON M.MDUL_ID=U.MDUL_ID "+
			"WHERE M.USER_ID='");
			sbQuery.append(userId).append("' ORDER BY M.MDUL_ID ASC");
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> roleObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			Long prevModuleId = -1L;
			Long curModuleId = -1L;
			List<Role> roleList = null;
			String moduleName = null;
			String moduleLink = null;
			String managerId = null;
			String moduleFlag = null;
			Long roleId = -1L;
			modules = new ArrayList<Module>();
			Iterator iterator = roleObjects.iterator();
		      while(iterator.hasNext()) {
		    	 Object[] obj= (Object[])iterator.next();
		    	if(obj[1].equals("COURT CLERK"))
		         iterator.remove();
		      }

			for (Object[] object : roleObjects) {
				Role role = new Role();
				if (TnCompUtil.nullCheck(object[0]).length() > 0) {
					role.setRoleId(Long.parseLong(object[0].toString()));
				}
				role.setRoleName(object[1].toString());
				if (TnCompUtil.nullCheck(object[2]).length() > 0) {
					curModuleId = Long.parseLong(object[2].toString());
				}
				
				if (curModuleId != prevModuleId) {
					
					if (roleList != null && roleList.size() > 0) {
						Module module = new Module();
						module.setModuleId(prevModuleId);
						module.setRoleId(roleId);
						module.setModuleName(moduleName);
						module.setModuleFlag(moduleFlag);
						if(moduleName.equalsIgnoreCase("MOST-DCN")){
							module.setModuleStatus("1");
							module.setStatusType("docket");
							
						}else{
							module.setModuleStatus("2");
							module.setStatusType("docket");
							
						}
						module.setLink(moduleLink);
						module.setRoles(roleList);
						module.setManagerId(managerId);
						modules.add(module);
					}
					prevModuleId = curModuleId;
					roleList = new ArrayList<Role>();
					roleList.add(role);
				} else {
					roleList.add(role);
				}

				if (TnCompUtil.nullCheck(object[3]).length() > 0) {
					roleId = Long.parseLong(object[3].toString());
				}
				moduleName = TnCompUtil.nullCheck(object[4]);
				moduleLink = TnCompUtil.nullCheck(object[5]);
				managerId = TnCompUtil.nullCheck(object[6]);
				moduleFlag = TnCompUtil.nullCheck(object[7]);
			}
			if (roleList != null && roleList.size() > 0) {
				Module module = new Module();
				module.setModuleId(prevModuleId);
				module.setRoleId(roleId);
				module.setModuleName(moduleName);
				module.setModuleFlag(moduleFlag);
				if(moduleName.equalsIgnoreCase("MOST-DCN")){
					module.setModuleStatus("1");
					module.setStatusType("docket");
				}else{
					module.setModuleStatus("2");
					module.setStatusType("docket");
				}
				module.setLink(moduleLink);
				module.setRoles(roleList);
				module.setManagerId(managerId);
				modules.add(module);
			}
		
		} catch (Exception ex) {
			log.error("UserDaoImpl::getModulesRolesByUserId => Unable to fetch modules, roles by userId: " + ex);
			throw new ApplicationException(messageUtil.message("adm.module.role.error"), ex);
		} finally{
			closeSession(newSession);
		}
		setHeadlines(modules, userId); // Temporary -Fix this after user approval
		return modules;
	}
	
	
	@SuppressWarnings({ "unchecked" })
	public List<Module> getMudlRolesByUserId(String userId) throws ApplicationException {
		List<Module> modules = null;
		Session newSession = null;
		try {
			log.info("UserDaoImpl::getModulesRolesByUserId => user id: " + userId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT R.ROLE_ID, R.ROLE_NME, M.MDUL_ID,M.ROLE_ID AS SELECTED_ROLE,U.MDUL_NME,U.MDUL_LINK, M.MGR_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR M "+
			"INNER JOIN TNC_MAIN_ROLE_MSTR R ON r.ROLE_ID=m.ROLE_ID "+
			"INNER JOIN TNC_MAIN_MDUL_MSTR U ON M.MDUL_ID=U.MDUL_ID "+
			"WHERE M.USER_ID='");
			sbQuery.append(userId).append("' ORDER BY M.MDUL_ID ASC");
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> roleObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			Long prevModuleId = -1L;
			Long curModuleId = -1L;
			List<Role> roleList = null;
			String moduleName = null;
			String moduleLink = null;
			String managerId = null;
			Long roleId = -1L;
			modules = new ArrayList<Module>();

			for (Object[] object : roleObjects) {
				Role role = new Role();
				if (TnCompUtil.nullCheck(object[0]).length() > 0) {
					role.setRoleId(Long.parseLong(object[0].toString()));
				}
				role.setRoleName(object[1].toString());
				if (TnCompUtil.nullCheck(object[2]).length() > 0) {
					curModuleId = Long.parseLong(object[2].toString());
				}

				if (curModuleId != prevModuleId) {
					if (roleList != null && roleList.size() > 0) {
						Module module = new Module();
						module.setModuleId(prevModuleId);
						module.setRoleId(roleId);
						module.setModuleName(moduleName);
						if(moduleName.equalsIgnoreCase("MOST-DCN")){
							module.setModuleStatus("1");
							module.setStatusType("docket");
						}else{
							module.setModuleStatus("2");
							module.setStatusType("docket");
						}
						module.setLink(moduleLink);
						module.setRoles(roleList);
						module.setManagerId(managerId);
						modules.add(module);
					}
					prevModuleId = curModuleId;
					roleList = new ArrayList<Role>();
					roleList.add(role);
				} else {
					roleList.add(role);
				}

				if (TnCompUtil.nullCheck(object[3]).length() > 0) {
					roleId = Long.parseLong(object[3].toString());
				}
				moduleName = TnCompUtil.nullCheck(object[4]);
				moduleLink = TnCompUtil.nullCheck(object[5]);
				managerId = TnCompUtil.nullCheck(object[6]);
			}
			if (roleList != null && roleList.size() > 0) {
				Module module = new Module();
				module.setModuleId(prevModuleId);
				module.setRoleId(roleId);
				module.setModuleName(moduleName);
				if(moduleName.equalsIgnoreCase("MOST-DCN")){
					module.setModuleStatus("1");
					module.setStatusType("docket");
				}else{
					module.setModuleStatus("2");
					module.setStatusType("docket");
				}
				module.setLink(moduleLink);
				module.setRoles(roleList);
				module.setManagerId(managerId);
				modules.add(module);
			}
		} catch (Exception ex) {
			log.error("UserDaoImpl::getModulesRolesByUserId => Unable to fetch modules, roles by userId: " + ex);
			throw new ApplicationException(messageUtil.message("adm.module.role.error"), ex);
		} finally{
			closeSession(newSession);
		}
		setHeadlines(modules, userId); // Temporary -Fix this after user approval
		return modules;
	}

	private void setHeadlines(List<Module> modules, String userId) throws ApplicationException {
		for (Module module : modules) {
			String assignedRole = getAssignedRole(userId, module.getModuleName());
			if(null == assignedRole){
				assignedRole = "";
			}
			module.setAssignedRole(assignedRole);
			if ("Admin".equalsIgnoreCase(module.getModuleName())) {
				//module.setHeadline1("No of users created after your last login: " + getNumberOfUsersCreatedAfterLastLogin(userId));
				//module.setHeadline2("No of roles created after your last login: " + getNumberOfRolesCreatedAfterLastLogin(userId));
				//module.setHeadline3("No of users locked after your last login: " + getNumberOfUsersLockedAfterLastLogin(userId));
				
			
			} else if ("Courts".equalsIgnoreCase(module.getModuleName())) {
				//module.setHeadline2("DCN Pg1 In Process: " + getNumberOfDCNPageInProcess(userId));
				//module.setHeadline2("DCN AI Submitted: " + getNumberOfDCNPageInProcess(userId));
				//module.setHeadline1("Cases past 60 days mark: ?");
				//module.setHeadline2("Cases need your attention: ?");
				
				/*if(assignedRole.equalsIgnoreCase("TC Judge") || assignedRole.equalsIgnoreCase("Legal Assistant")){
					
					List<AdminDaysEntity> adminDays = getAdminDaysList();
					int showCauseAdminDays =0;
					for(AdminDaysEntity admD : adminDays){
						if(admD.getAdminDaysName().equalsIgnoreCase("Show Cause Period")){
							showCauseAdminDays = admD.getAdminDaysCount().intValue();
							break;
						}
					}
					
					module.setModuleStatusHeadline1("Trial");
					module.setStatusTypeHeadline1("SCNP");
					module.setHeadline1("Show Cause - Required: " + getShowCauseNotificationClaims(userId, assignedRole, showCauseAdminDays));
				
				} else {*/
					module.setModuleStatusHeadline1("Trial");
					module.setStatusTypeHeadline1("DRV");
					module.setHeadline1("DCN Received: " + getClaims(userId, module.getModuleName(), module.getStatusTypeHeadline1(), module.getAssignedRole()));
				
				/*}*/
			
					
					module.setModuleStatusHeadline2("Trial");
					module.setStatusTypeHeadline2("TCJA");
					module.setHeadline2("TC Judge Assigned: " + getClaims(userId, module.getModuleName(), module.getStatusTypeHeadline2(), module.getAssignedRole()));
				
					
				
				module.setModuleStatusHeadline3("Trial");
				module.setStatusTypeHeadline3("SCHD");
				module.setHeadline3("Hearings Scheduled Today: " + getClaims(userId, assignedRole));
				
				module.setModuleStatusHeadline4("4");
				module.setStatusTypeHeadline4("REOP");
				module.setHeadline4("Docket ReOpened: " + getClaimsReOpen(userId, module.getStatusTypeHeadline4(), module.getModuleStatusHeadline4()));
				
				module.setModuleStatusHeadline5("Trial");
				module.setStatusTypeHeadline5("NEAR");
				module.setHeadline5("External Access Requests: " + getDocketRequests(module.getModuleName(), module.getStatusTypeHeadline5()));
				
				if(assignedRole.equalsIgnoreCase("Court Clerk") || assignedRole.equalsIgnoreCase("TC Judge") || assignedRole.equalsIgnoreCase("Legal Assistant")){
					
					List<AdminDaysEntity> adminDays = getAdminDaysList();
					int showCauseAdminDays =0;
					for(AdminDaysEntity admD : adminDays){
						if(admD.getAdminDaysName().equalsIgnoreCase("Show Cause Period")){
							showCauseAdminDays = admD.getAdminDaysCount().intValue();
							break;
						}
					}
					
					module.setModuleStatusHeadline6("Trial");
					module.setStatusTypeHeadline6("SCNP");
					module.setHeadline6("Show Cause - Required: " + getShowCauseNotificationClaims(userId, assignedRole, showCauseAdminDays));
				
				} 
			} else if("Appeals".equalsIgnoreCase(module.getModuleName())){				
				module.setModuleStatusHeadline1("3");
				module.setStatusTypeHeadline1("ARAB");
				module.setHeadline1("Appeals In Appeals Board: " + getClaims(userId, module.getModuleName(), module.getStatusTypeHeadline1(), module.getAssignedRole()));
				
				module.setModuleStatusHeadline2("3");
				module.setStatusTypeHeadline2("ARSC");
				module.setHeadline2("Appeals In Supreme Court: " + getClaims("", module.getModuleName(), module.getStatusTypeHeadline2(), module.getAssignedRole()));
				
				module.setModuleStatusHeadline3("3");
				module.setStatusTypeHeadline3("OPNN");
				module.setHeadline3("Opinions Completed: " + getClaims(userId, module.getModuleName(), module.getStatusTypeHeadline3(), module.getAssignedRole()));
				
				module.setModuleStatusHeadline4("3");
				module.setStatusTypeHeadline4("SCHD");
				module.setHeadline4("Oral Arguments Scheduled Today: " + getClaims(userId, module.getModuleName(), module.getStatusTypeHeadline4(), module.getAssignedRole()));
				
			} else if ("MOST-DCN".equalsIgnoreCase(module.getModuleName())) {
				module.setModuleStatusHeadline1("DP1IP");
				module.setStatusTypeHeadline1("MOST");
				module.setHeadline1("DCN Pg1 In Process: " + getClaims(userId, module.getModuleStatusHeadline1(), module.getStatusTypeHeadline1()));
				module.setModuleStatusHeadline2("DAIIP");
				
				module.setStatusTypeHeadline2("MOST");
				module.setHeadline2("DCN AI In Process: " + getClaims(userId, module.getModuleStatusHeadline2(),  module.getStatusTypeHeadline2()));
				
				module.setModuleStatusHeadline3("DIP");
				module.setStatusTypeHeadline3("Docket");
				module.setHeadline3("DCN In Process: " + getClaims(userId, module.getModuleStatusHeadline3(), module.getStatusTypeHeadline3()));
				
				
				module.setModuleStatusHeadline4("DKTC");
				module.setStatusTypeHeadline4("Docket");
				module.setHeadline4("Docket Closed: " + getClaims(userId, module.getModuleStatusHeadline4(), module.getStatusTypeHeadline4()));
				
				module.setModuleStatusHeadline5("DAIPD");
				module.setStatusTypeHeadline5("MOST");
				module.setHeadline5("Final DCNs Due: " + getClaimsCount(userId, module.getModuleStatusHeadline5(), module.getStatusTypeHeadline5()));
			}
		}
	}
	
	
	private int getClaimsCount(String userId, String status, String statusType) throws ApplicationException {
		List<Claim> claimsList = claimsService.getClaimsListForUser(userId, status, statusType);
		return claimsList.size();
	}
	
	private boolean checkMostUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("MOST-DCN") && StringUtils.isNotBlank(role) && (role.equals("Mediator") || role.equals("Staff"));
	}
	
	private boolean checkMostSupervisor(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("MOST-DC") && StringUtils.isNotBlank(role) && role.equals("Supervisor");
	}
	
	private boolean checkMostDirector(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("MOST-DCN") && StringUtils.isNotBlank(role) && role.equals("Director");
	}
	
	private boolean checkMostSearchViewUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Most-DCN") && StringUtils.isNotBlank(role) && role.equals("Search and View");
	}
	
	private int getClaims(String userId, String status, String statusType) throws ApplicationException {
		int count = 0;
			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				StringBuilder sb = new StringBuilder();
				sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
				//sb.append( "where CRTE_BY = '"+userId+"'"); 
				sb.append( "where ");
				String role = getAssignedRole(userId, "MOST-DCN");
				if(checkMostUser("MOST-DCN", role)){					
					sb.append("( CRTE_BY = '"+userId+"' OR MED = '"+userId+"') AND ");
				} else if(checkMostSupervisor("MOST-DCN", role)){
					sb.append("(( CRTE_BY IN ((SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"') UNION (SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = '"+userId+"')))  OR (MED IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"'))) AND ");
				} else if(checkMostDirector("MOST-DCN", role)){
					sb.append("(( CRTE_BY IN ((SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"')) UNION (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"') UNION (SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = '"+userId+"')))  OR MED IN ( (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID IN (SELECT USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND MGR_ID = '"+userId+"')))) AND ");
				} else {
					/*if(StringUtils.isNotEmpty(userId)){
						//sb.append( " CRTE_BY = '"+userId+"' OR" ); 
					}*/
				}
				if(StringUtils.isNotEmpty(statusType) && statusType.equalsIgnoreCase("MOST")){
					sb.append( "  MOST_STA_CDE = '"+status.trim()+"'");
					}else if(StringUtils.isNotEmpty(statusType) && statusType.equals("Trial")){
						sb.append( "  TRIAL_STA_CDE = '"+status.trim()+"'");
						}else {
							 sb.append( "  DCKT_STA_CDE = '"+status.trim()+"'");
							  
						}				
			
				Query query = newSession.createSQLQuery(sb.toString());
					
						
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				//newSession.close();
				closeSession(newSession);
			}
		return count;
	}
	
	private boolean checkTCJudgeUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Courts") && StringUtils.isNotBlank(role) && role.equals("TC Judge");
	}
	
	private boolean checkTCJudgeLAUser(String module, String role) {
		return StringUtils.isNotBlank(module) && module.equalsIgnoreCase("Courts") && StringUtils.isNotBlank(role) &&  role.equals("Legal Assistant");
	}
	
	private int getClaimsReOpen(String userId, String status, String statusType) throws ApplicationException {
		int count = 0;
		Session newSession = getSession();		
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
			//sb.append( "where CRTE_BY = '"+userId+"'"); 
			sb.append( "where ");
			String role = getAssignedRole(userId, "Courts");
			if(checkTCJudgeUser("Courts", role)){

				sb.append(" ( TRIAL_CT_ASGN_JUD = '"+userId+"') AND ");
			} else if(checkTCJudgeLAUser("Courts", role)){


				sb.append("  TRIAL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID = '"+userId+"' AND MDUL_ID = 3) AND ");
			}
			if(StringUtils.isNotEmpty(statusType) && statusType.equalsIgnoreCase("MOST")){
				sb.append( "  MOST_STA_CDE = '"+status.trim()+"'");
				}else if(StringUtils.isNotEmpty(statusType) && statusType.equals("Trial")){
					sb.append( "  TRIAL_STA_CDE = '"+status.trim()+"'");
					}else {
						 sb.append( "  DCKT_STA_CDE = '"+status.trim()+"'");
						  
					}				
		
			Query query = newSession.createSQLQuery(sb.toString());
				
					
			count = ((BigDecimal) query.uniqueResult()).intValue();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot get count of new claims", e);
		} finally {
			//newSession.close();
			closeSession(newSession);
		}
		return count;
	}
	
	
	private int getShowCauseNotificationClaims(String userId, String assignedRole, int showCauseNotificationDays) throws ApplicationException {
		
		int count = 0;

			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				StringBuilder sb = new StringBuilder();
				sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
				//sb.append( "where CRTE_BY = '"+userId+"'"); 
				sb.append( "where ");
				/*sb.append( "  TRIAL_STA_CDE = 'TCJA' and");*/
				if(StringUtils.isNotEmpty(userId) && StringUtils.isNotEmpty(assignedRole)){
					if(assignedRole.equalsIgnoreCase("TC Judge")){
						sb.append( " TRIAL_CT_ASGN_JUD = '"+userId+"' and ");
						
					} else if(assignedRole.equalsIgnoreCase("Legal Assistant")) {
					sb.append( " TRIAL_CT_ASGN_JUD  =  "
							+ "(select MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR where MDUL_ID = 3 and USER_ID = '"+userId+"') and ");
					}
				}
			sb.append("   DCKT_STA_CDE IS NOT NULL AND DCKT_STA_CDE != 'DKTC'  AND (DCN_RCV_DTE+"+showCauseNotificationDays+") < (sysdate) and CLM_ID  NOT IN (SELECT UNIQUE CLM_ID FROM TNC_CT_SCHD_MSTR WHERE HEAR_TYP_ID IN (2,3,6,7,10)) ");
				Query query = newSession.createSQLQuery(sb.toString());
					
						
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of show cause notification claims", e);
			} finally {
				//newSession.close();
				closeSession(newSession);
			}
		return count;
	}

	private int getClaims(String userId, String assignedRole) throws ApplicationException {
		
		int count = 0;

			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				StringBuilder sb = new StringBuilder();
				sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
				//sb.append( "where CRTE_BY = '"+userId+"'"); 
				sb.append( "where ");
				sb.append( "  DCKT_STA_CDE IN ('TCIP','ABIP','REOP')");
				if(StringUtils.isNotEmpty(userId) && StringUtils.isNotEmpty(assignedRole)){
					if(assignedRole.equals("TC Judge") || assignedRole.equals("Legal Assistant")){
					sb.append( " and CLM_ID IN "
							+ "(select (CLM_ID) from TNC_CT_SCHD_MSTR where TRUNC(STRT_TME) = TRUNC(sysdate) AND SCHD_STA_CDE IN ('SCHD', 'RSCHD')) "
							+ " AND TRIAL_CT_ASGN_JUD IN (( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE USER_ID = '"+userId+"' AND MDUL_ID = 3) UNION ((SELECT UNIQUE USER_ID FROM TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE MDUL_ID = 2 AND USER_ID = '"+userId+"')))"); 
					} else {
					sb.append( " and CLM_ID IN "
							+ "(select (CLM_ID) from TNC_CT_SCHD_MSTR where TRUNC(STRT_TME) = TRUNC(sysdate) AND SCHD_STA_CDE IN ('SCHD', 'RSCHD')) ");
					}
				}
			
				Query query = newSession.createSQLQuery(sb.toString());
					
						
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				//newSession.close();
				closeSession(newSession);
			}
		return count;
	}


	private int getDocketRequests(String status, String statusType) throws ApplicationException {
	
	int count = 0;

		Session newSession = getSession();		
		try {
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("select count(DCKT_NBR) from TNC_RQST_DCKT_ACCESS_MSTR WHERE IS_GRNT_ACCESS='0' AND ACCESS_GRNT_DTE IS NULL AND ACCESS_RMV_DTE IS NULL");				
			Query query = newSession.createSQLQuery(sb.toString());				
			List<BigDecimal> obj = query.list();
			 for (BigDecimal bigDec : obj) {
	                if (bigDec != null) {
	                    count = bigDec.intValue();
	                }
	            }
			 newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot get count of new claims", e);
		} finally {
			//newSession.close();
			closeSession(newSession);
		}
	return count;
}
	
	private int getClaims(String userId, String module, String status, String assignedRole) throws ApplicationException {
		
		int count = 0;

			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				StringBuilder sb = new StringBuilder();
				sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
				//sb.append( "where CRTE_BY = '"+userId+"'"); 
				sb.append( "where ");
				if(StringUtils.isNotEmpty(status) && status.equalsIgnoreCase("MOST")){
					sb.append( "  MOST_STA_CDE = '"+status.trim()+"'");
					}else if(StringUtils.isNotEmpty(module) && (module.equals("Courts"))){
						  /*if(status.equals("EAR")){
							  sb.append(" DCKT_NBR in (SELECT DCKT_NBR from TNC_RQST_DCKT_ACCESS_MSTR)");
							  
						  }else{*/ 
							sb.append( "  TRIAL_STA_CDE = '"+status.trim()+"' AND DCKT_STA_CDE != 'DKTC' ");
						  //}
						}else {
							  if(status.equals("ARAB")){								 
								  //sb.append( "  DCKT_STA_CDE = ANY ('ABIP','REOP')");
								  sb.append("  DCKT_STA_CDE = ANY ('ABIP','REOP') AND CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS' AND SCHD_ID IN (SELECT SCHD_ID FROM TNC_TC_DCSN_MSTR  "
									  		+ "WHERE TC_DCSN_ID IN (SELECT TC_DCSN_ID FROM TNC_TC_DCSN_DTL_MSTR WHERE APPL_PLC = 'Appeals Board') ))");
								  //sb.append(" AND TRIAL_STA_CDE IS NOT NULL");	  
							  }else if (status.equals("OPNN")){
								  sb.append("  DCKT_STA_CDE = ANY ('ABIP','REOP') AND CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS' AND SCHD_ID IN (SELECT SCHD_ID FROM TNC_TC_DCSN_MSTR  "
									  		+ "WHERE TC_DCSN_ID IN (SELECT TC_DCSN_ID FROM TNC_AB_OPNN_MSTR GROUP BY TC_DCSN_ID  HAVING COUNT(TC_DCSN_ID) = 3) ))");
							  }else if (status.equals("SCHD")){
								  sb.append("  DCKT_STA_CDE = ANY ('ABIP','REOP') AND CLM_ID IN "
											+ "(select (CLM_ID) from TNC_AB_ORL_ARG_MSTR where TRUNC(STRT_TME) = TRUNC(sysdate)) AND CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS')"); 
							  }else if (status.equals("ARSC")){
								  sb.append("  DCKT_STA_CDE = ANY ('ABIP','REOP') AND CLM_ID IN (SELECT (CLM_ID) FROM TNC_CT_SCHD_MSTR  WHERE SCHD_STA_CDE = 'ARS' AND SCHD_ID IN (SELECT SCHD_ID FROM TNC_TC_DCSN_MSTR  "
									  		+ "WHERE TC_DCSN_ID IN (SELECT TC_DCSN_ID FROM TNC_TC_DCSN_DTL_MSTR WHERE APPL_PLC = 'TN Supreme Court') ))");
							  }else{
								  sb.append( "  DCKT_STA_CDE = '"+status.trim()+"'");
							  }
							}
				if(StringUtils.isNotEmpty(userId) && StringUtils.isNotEmpty(module) &&  module.equalsIgnoreCase("MOST-DCN")){
					sb.append( " and CRTE_BY = '"+userId+"'"); 
				}else if(StringUtils.isNotEmpty(userId) && StringUtils.isNotEmpty(module) &&  module.equals("Courts") && StringUtils.isNotEmpty(assignedRole)){
					if(assignedRole.equals("TC Judge")){
						sb.append( " and  ((TRIAL_CT_ASGN_JUD = '"+userId+"' AND DCKT_STA_CDE != 'REOP') OR (TRIAL_CT_RE_ASGN_JUD = "
								+ "'"+userId+"' AND DCKT_STA_CDE = 'REOP'))"); 
					}else if(assignedRole.equals("Legal Assistant")){
						sb.append( " and  ((TRIAL_CT_ASGN_JUD = "
								+ "( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE  MDUL_ID = 3 and USER_ID = '"+userId+"')"
										+ " AND DCKT_STA_CDE != 'REOP') OR (TRIAL_CT_RE_ASGN_JUD = "
										+ " ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE  MDUL_ID = 3 and USER_ID = '"+userId+"') "
												+ " AND DCKT_STA_CDE = 'REOP'))"); 
					}
					
				}else {
					if(assignedRole.equals("AB Judge") && status.equals("ARAB")){
						sb.append( " and  APPL_CT_ASGN_JUD = '"+userId+"'"); 
					}else if(assignedRole.equals("Legal Assistant") && status.equals("ARAB")){
						sb.append( " and  APPL_CT_ASGN_JUD = ( SELECT MGR_ID from TNC_MAIN_USER_MDUL_ROLE_MSTR WHERE  MDUL_ID = 4 and USER_ID = '"+userId+"')"); 
					}
				}
			
				Query query = newSession.createSQLQuery(sb.toString());
					
						
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				//newSession.close();
				closeSession(newSession);
			}
		return count;
	}
	
	
	private int getNumberOfDCNAIInProcess(String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				StringBuilder sb = new StringBuilder();
				sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
					
				sb.append("where MOST_STA_CDE = 'DAIIP' and CRTE_BY =  ?");
				Query query = newSession.createSQLQuery(sb.toString());
				query = query.setParameter(0, userId);
						
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				//newSession.close();
				closeSession(newSession);
			}
		}
		return count;
	}
	
	
	private int getNumberOfDCNPageInProcess (String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				StringBuilder sb = new StringBuilder();
				sb.append("select count(CLM_ID) from TNC_CT_CLM_MSTR ");
				sb.append("where MOST_STA_CDE = 'DP1IP' and CRTE_BY =  ?");
				Query query = newSession.createSQLQuery(sb.toString());
				query = query.setParameter(0, userId);
					
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				//newSession.close();
				closeSession(newSession);
			}
		}
		return count;
	}
	
	
	private int getNumberOfUsersCreatedAfterLastLogin (String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery("select count(USER_ID) from TNC_MAIN_USER_MSTR "
						+ "where CRTE_DTE > :userLogout")
						.setTimestamp("userLogout", userEntity.getLogoutTime());
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new users", e);
			} finally {
				closeSession(newSession);
			}
		}
		return count;
	}
	
	private int getNumberOfUsersLockedAfterLastLogin (String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
		Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery("select count(USER_ID) from TNC_MAIN_USER_MSTR "
						+ "where STA = 'L' and ACTVINACTV_DTE > :userLogout")
						.setTimestamp("userLogout", userEntity.getLogoutTime());
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of locked users", e);
			} finally {
				closeSession(newSession);
			}
		}
		return count;
	}
	
	private int getNumberOfRolesCreatedAfterLastLogin (String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
		Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery("select count(ROLE_ID) from TNC_MAIN_ROLE_MSTR "
						+ "where CRTE_DTE > :userLogout")
						.setTimestamp("userLogout", userEntity.getLogoutTime());
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new roles", e);
			} finally {
				closeSession(newSession);
			}
		}
		return count;
	}
	
	private int getNumberOfClaimsCreatedAfterLastLogin (String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery("select count(CLM_ID) from TNC_CT_CLM_MSTR "
						+ "where CRTE_DTE > :userLogout")
						.setTimestamp("userLogout", userEntity.getLogoutTime());
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				closeSession(newSession);
			}
		}
		return count;
	}
	
	private int getNumberOfClaimsSubmittedAfterLastLogin (String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery("select count(CLM_ID) from TNC_CT_CLM_MSTR "
						+ "where PBD_RCV_DTE > :userLogout and DCKT_STA_CDE = 'DS'")
						.setTimestamp("userLogout", userEntity.getLogoutTime());
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				closeSession(newSession);
			}
		}
		return count;
	}
	
	private int getNumberOfClaimsUpdatedAfterLastLogin (String userId) throws ApplicationException {
		int count = 0;
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null && userEntity.getLogoutTime() != null) {
			Session newSession = getSession();		
			try {
				newSession.beginTransaction();
				Query query = newSession.createSQLQuery("select count(claim.CLM_ID) from TNC_CT_CLM_MSTR claim  "
						+ "join TNC_CT_DCN_MSTR dcn on claim.CLM_ID = dcn.CLM_ID "
						+ "join TNC_CT_DCN_AI_MSTR dcnai on claim.CLM_ID = dcnai.CLM_ID "
						+ "where claim.LAST_UPDT_DTE > :userLogout "
						+ "or dcn.LAST_UPDT_DTE > :userLogout "
						+ "or dcnai.LAST_UPDT_DTE > :userLogout")
						.setTimestamp("userLogout", userEntity.getLogoutTime());
				count = ((BigDecimal) query.uniqueResult()).intValue();
				newSession.getTransaction().commit();
			} catch (Exception e) {
				log.error("Cannot get count of new claims", e);
			} finally {
				closeSession(newSession);
			}
		}
		return count;
	}

	public ModuleEntity findByModuleId(Long id) throws ApplicationException {
		ModuleEntity moduleEntity = new ModuleEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			moduleEntity = (ModuleEntity) newSession.get(ModuleEntity.class, id);
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot find module for id - " + id, e);
			throw new ApplicationException("Cannot find module for id - " + id, e);
		} finally {
			closeSession(newSession);
		}
		return moduleEntity;
	}

	@SuppressWarnings("unchecked")
	public List<ModuleEntity> getModuleList(String userId) throws ApplicationException {
		List<ModuleEntity> moduleList = new ArrayList<ModuleEntity>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select m.*   "
									+ " from  TNC_MAIN_MDUL_MSTR m  "
									+ " join TNC_MAIN_USER_MDUL_ROLE_MSTR umr on umr.MDUL_ID = m.MDUL_ID "
									+ " and umr.USER_ID = :userId")
					.addEntity(ModuleEntity.class)
					.setString("userId", userId);
			moduleList = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot get module list", e);
			throw new ApplicationException("Cannot get module list", e);
		} finally {
			closeSession(newSession);
		}
		return moduleList;
	}

	@SuppressWarnings("unchecked")
	public List<RoleEntity> getRolesList(String userId) throws ApplicationException {
		List<RoleEntity> rolesList = new ArrayList<RoleEntity>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select r.*   "
									+ " from  TNC_MAIN_ROLE_MSTR r  "
									+ " join TNC_MAIN_USER_MDUL_ROLE_MSTR umr on umr.MDUL_ID = r.MDUL_ID "
									+ " and umr.USER_ID = :userId")
					.addEntity(RoleEntity.class)
					.setString("userId", userId);
			rolesList = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot get role list", e);
			throw new ApplicationException("Cannot get role list", e);
		} finally {
			closeSession(newSession);
		}
		return rolesList;
	}

	public RoleEntity createRole(RoleEntity roleEntity) throws ApplicationException {
		Session newSession = getSession();
		try {
			roleEntity.setCreateDate(new Date());
			roleEntity.setLastUpdateDate(new Date());
			newSession.beginTransaction();
			newSession.save(roleEntity);
			newSession.getTransaction().commit();
		} catch (ConstraintViolationException e) {
			log.error("Error while creating a role", e);
			throw new ApplicationException(messageUtil.message("adm.role.save.error"), e);
		} catch (Exception e) {
			log.error("Error while creating a role", e);
			throw new ApplicationException(e.getMessage(), e);
		} finally {
			closeSession(newSession);
		}
		return roleEntity;
	}

	public RoleEntity updateRole(RoleEntity roleEntity) throws ApplicationException {
		Session newSession = getSession();
		try {
			if(null != findByRoleId(roleEntity.getRoleId())){
				roleEntity.setLastUpdateDate(new Date());
				newSession.beginTransaction();
				newSession.saveOrUpdate(roleEntity);
				newSession.getTransaction().commit();
			}
			
		} catch (Exception e) {
			log.error("Error while updating a role", e);
			throw new ApplicationException(messageUtil.message("adm.role.upd.error"), e);
		} finally {
			closeSession(newSession);
		}
		return roleEntity;
	}

	public RoleEntity findByRoleId(Long roleId) throws ApplicationException {
		RoleEntity roleEntity = new RoleEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			roleEntity = (RoleEntity) newSession.get(RoleEntity.class, roleId);
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot find role for id - " + roleId, e);
			throw new ApplicationException("Cannot find role for id - " + roleId, e);
		} finally {
			closeSession(newSession);
		}
		return roleEntity;
	}

	public LocationEntity findByLocationId(String id) throws ApplicationException {
		LocationEntity locationEntity = new LocationEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			locationEntity = (LocationEntity) newSession.get(LocationEntity.class, Long.parseLong(id));
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot find location for id - " + id, e);
			throw new ApplicationException("Cannot find location for id - " + id, e);
		} finally {
			closeSession(newSession);
		}
		return locationEntity;
	}

	public ConferenceRoomEntity findByConferenceRoomId(String id) throws ApplicationException {
		ConferenceRoomEntity conferenceRoomEntity = new ConferenceRoomEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			conferenceRoomEntity = (ConferenceRoomEntity) newSession.get(ConferenceRoomEntity.class, Long.parseLong(id));
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot find conference Room for id - " + id, e);
			throw new ApplicationException("Cannot find conference Room for id - " + id, e);
		} finally {
			closeSession(newSession);
		}
		return conferenceRoomEntity;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<ActionEntity> getActionList(Long moduleId) throws ApplicationException {
		List<ActionEntity> actionList = new ArrayList<ActionEntity>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			actionList = (List<ActionEntity>)newSession.createQuery("FROM ActionEntity "
					+ " where moduleId=:moduleId")
					.setLong("moduleId", moduleId)
					.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot get action list", e);
			throw new ApplicationException("Cannot get action list", e);
		} finally {
			closeSession(newSession);
		}
		return actionList;
	}

	@Override
	public ActionEntity findActionById(Integer actionId) throws ApplicationException {
		ActionEntity actionEntity = new ActionEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			actionEntity = (ActionEntity) newSession.get(ActionEntity.class, actionId);
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot find action for id - " + actionId, e);
			throw new ApplicationException("Cannot find action for id - " + actionId, e);
		} finally {
			closeSession(newSession);
		}
		return actionEntity;
	}

	@Override
	public void createRoleActionMapping(Long roleId, Integer actionId, String createdBy, String lastUpdateBy) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("insert into TNC_MAIN_ROLE_ACTN_MSTR "
									+ "(ROLE_ID, ACTN_ID, CRTE_DTE, LAST_UPDT_DTE, CRTE_BY, LAST_UPDT_BY) "
									+ "values (:roleId, :actionId, :createdDate, :updatedDate, :createdBy, :lastUpdateBy)")
					.setLong("roleId", roleId)
					.setInteger("actionId", actionId)
					.setDate("createdDate", new Date())
					.setDate("updatedDate", new Date())
					.setString("createdBy", createdBy)
					.setString("lastUpdateBy", lastUpdateBy);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot save action mapping for roleId - " + roleId, e);
			throw new ApplicationException("Cannot save action mapping for roleId - " + roleId, e);
		} finally {
			closeSession(newSession);
	}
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
	public void deleteActionMapping(Long roleId, Integer actionId) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("delete from TNC_MAIN_ROLE_ACTN_MSTR "
									+ " where ROLE_ID=:roleId and ACTN_ID=:actionId")
					.setLong("roleId", roleId)
					.setInteger("actionId", actionId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot delete action mapping for roleId - " + roleId, e);
			throw new ApplicationException("Cannot delete action mapping for roleId - " + roleId, e);
		} finally {
			closeSession(newSession);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<RoleEntity> getAllRolesInModule(Long moduleId) throws ApplicationException {
		List<RoleEntity> rolesList = new ArrayList<RoleEntity>();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select r.*   "
									+ " from  TNC_MAIN_ROLE_MSTR r  "
									+ " where r.MDUL_ID = :moduleId")
					.addEntity(RoleEntity.class)
					.setLong("moduleId", moduleId);
			rolesList = query.list();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot get roles for moduleId - " + moduleId, e);
			throw new ApplicationException("Cannot get roles for moduleId - " + moduleId, e);
		} finally {
			closeSession(newSession);
		}
		return rolesList;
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
	public String getAssignedRole(String userId, String module) throws ApplicationException {
		
		Session newSession = getSession();
		String role = null;
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select ur.ROLE_NME "
					+ "from TNC_MAIN_USER_MDUL_ROLE_MSTR umr "
					+ "join TNC_MAIN_MDUL_MSTR um on umr.MDUL_ID = um.MDUL_ID "
					+ "join TNC_MAIN_ROLE_MSTR ur on umr.ROLE_ID = ur.ROLE_ID "
					+ "where umr.ROLE_ID <> -1  and  umr.USER_ID = :userId and um.MDUL_NME = :module")
					.setString("userId", userId)
					.setString("module", module);
		
			List<String> resultArray = (List<String>) query.list();
			for (String resultRow : resultArray) {
				role = TnCompUtil.nullCheck(resultRow);
			}
			newSession.getTransaction().commit();
		}  catch (Exception e) {
			log.error("Cannot get roles for moduleId - " , e);
			throw new ApplicationException("Cannot get roles for moduleId - ", e);
		} finally {
			closeSession(newSession);	
		}
		return role;
	}
	
	
	@SuppressWarnings("unchecked")
	public String getAssignedRoleByModuleID(String userId, String module) throws ApplicationException {
		
		Session newSession = getSession();
		String role = null;
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select ur.ROLE_NME "
					+ "from TNC_MAIN_USER_MDUL_ROLE_MSTR umr "
					+ "join TNC_MAIN_MDUL_MSTR um on umr.MDUL_ID = um.MDUL_ID "
					+ "join TNC_MAIN_ROLE_MSTR ur on umr.ROLE_ID = ur.ROLE_ID "
					+ "where umr.ROLE_ID <> -1  and  umr.USER_ID = :userId and um.MDUL_ID = :module")
					.setString("userId", userId)
					.setString("module", module);
		
			List<String> resultArray = (List<String>) query.list();
			for (String resultRow : resultArray) {
				role = TnCompUtil.nullCheck(resultRow);
			}
			newSession.getTransaction().commit();
		}  catch (Exception e) {
			log.error("Cannot get roles for moduleId - " , e);
			throw new ApplicationException("Cannot get roles for moduleId - ", e);
		} finally {
			closeSession(newSession);	
		}
		return role;
	}

	@Override
	public void saveUserLogoutTime(String userId) throws ApplicationException {
		UserEntity userEntity = findByUserId(userId);
		if (userEntity != null) {
			Session newSession = getSession();
			try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("update TNC_MAIN_USER_MSTR set LOGOUT = :logoutTime where USER_ID = :userId")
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

	@SuppressWarnings("unchecked")
	@Override
	public List<SecurityQuestion> getSecurityQuestions() throws ApplicationException {
		List<SecurityQuestion> questions = new ArrayList<SecurityQuestion>();
		Session newSession = getSession();
		String queryInj = "select q.QST_ID, q.QST_TXT  from TNC_MAIN_SEC_QST_MSTR q";
		try {
			newSession.beginTransaction();
		Query query = newSession.createSQLQuery(queryInj);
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
	
	@SuppressWarnings("unchecked")
	@Override
	public List<AdminDaysEntity> getAdminDaysList() throws ApplicationException {
		List<AdminDaysEntity> adminDaysList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			adminDaysList = (List<AdminDaysEntity>) newSession.createQuery("from AdminDaysEntity").list();
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("UserDaoImpl::getAdminDaysList => Unable to fetch Admin Days: " + ex);
			throw new ApplicationException(messageUtil.message("adm.loc.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return adminDaysList;
	}
	
	
	/*@SuppressWarnings("unchecked")
	@Override
	public AdminDaysEntity getAdminDays(String adminDaysId) throws ApplicationException {
		AdminDaysEntity adminDaysEntity = null;
		Session newSession = null;
		try {
			newSession = getSession();
			List<AdminDaysEntity> adminDaysList = (List<AdminDaysEntity>) newSession.createCriteria(AdminDaysEntity.class)
					.add(Restrictions.eq("adminDaysId", adminDaysId))					
					.list();

			if (adminDaysList != null && adminDaysList.size() > 0) {
				adminDaysEntity = adminDaysList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("adm.user.not.exist"));
			}
			//adminDays = newSession.createQuery("from AdminDaysEntity").list();
		} catch (Exception ex) {
			log.error("UserDaoImpl::getAdminDaysList => Unable to fetch Admin Days: " + ex);
			throw new ApplicationException(messageUtil.message("adm.loc.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return adminDaysEntity;
	}
	*/

	@Override
	public AdminDaysEntity updateAdminDaysEntity(AdminDaysEntity adminDaysEntity) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("update AdminDaysEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy ," +  " adminDaysName = :adminDaysName, " +
					 " adminDaysCount = :adminDaysCount " +
					" where adminDaysId = :adminDaysId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", adminDaysEntity.getLastUpdateBy());
			query.setParameter("adminDaysName", adminDaysEntity.getAdminDaysName());
			query.setParameter("adminDaysCount", adminDaysEntity.getAdminDaysCount());
			query.setParameter("adminDaysId", adminDaysEntity.getAdminDaysId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while updating the Admin Days", e);
			throw new ApplicationException(messageUtil.message("claim.dcn.save.error"), e);
		} finally {
			closeSession(newSession);
		}
	return adminDaysEntity;
	}
	@SuppressWarnings("unchecked")
	public List<String> getAllActions(String roleName, String module) throws ApplicationException {
		
		Session newSession = getSession();
		List<String> resultActions = null;
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("SELECT ACTN.ACTN_NME  "
					+ "FROM TNC_MAIN_ROLE_ACTN_MSTR ROLE_ACTN "
					+ "INNER JOIN TNC_MAIN_ACTN_MSTR ACTN ON ACTN.ACTN_ID = ROLE_ACTN.ACTN_ID "
					+ "INNER JOIN TNC_MAIN_ROLE_MSTR ROLE ON ROLE.ROLE_ID = ROLE_ACTN.ROLE_ID "
					+ "INNER JOIN TNC_MAIN_MDUL_MSTR MDUL ON MDUL.MDUL_ID = ROLE.MDUL_ID "
					+ "WHERE ROLE.ROLE_NME=  :roleName AND MDUL.MDUL_NME = :module")
					.setString("roleName", roleName)
					.setString("module", module);
		
			resultActions = (List<String>) query.list();
			
			newSession.getTransaction().commit();
		}  catch (Exception e) {
			log.error("Cannot get roles for moduleId - " , e);
			throw new ApplicationException("Cannot get roles for moduleId - ", e);
		} finally {
			closeSession(newSession);	
		}
		return resultActions;
	}

	//06/21/22 SGF b5146 adding HHMM to banner selection criteria
	@SuppressWarnings("unchecked")
	public BannerAlertEntity getBannerAlert() throws ApplicationException{
		Session newSession = getSession();
		List<String> bannerAlertList = new ArrayList<String>();;
		BannerAlertEntity entity = new BannerAlertEntity();
		try {
			Query query = newSession.createSQLQuery(" select ba.ALERT_MESSAGE from TNC_BANNER_ALERT ba "
					+ " where to_date(sysdate, 'DD/MM/YYYY') between TO_DATE(ba.START_DTE, 'DD/MM/YYYY') and TO_DATE(ba.END_DTE,'DD/MM/YYYY') "
					+ " and ((to_char(sysdate, 'HH24MI') > ba.start_Time) and (to_char(sysdate, 'HH24MI') < ba.end_Time))"
					+ " and ba.ALERT_FLAG ='Y' ");
			bannerAlertList = query.list();
			if(!bannerAlertList.isEmpty()) {
				entity.setAlertMessage(bannerAlertList.get(0));
				entity.setAlertFlag('Y');
	//06/20/2022  SGF  b5146  filling in the start/end times being returned
				entity.setStartTime(bannerAlertList.get(0));
				entity.setEndTime(bannerAlertList.get(0));
			}
		}  catch (Exception e) {
			log.error("Cannot get BannerAlert - " , e);
			throw new ApplicationException("Cannot get BannerAlert - ", e);
		} finally {
			closeSession(newSession);	
		}
		return entity;
	}

	@SuppressWarnings("unchecked")
	public Long getAssignedRoleIdByModuleName(String userId, Long moduleId) throws ApplicationException {
		
		Session newSession = getSession();
		Long role = null;
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select ur.ROLE_ID "
					+ "from TNC_MAIN_USER_MDUL_ROLE_MSTR umr "
					+ "join TNC_MAIN_MDUL_MSTR um on umr.MDUL_ID = um.MDUL_ID "
					+ "join TNC_MAIN_ROLE_MSTR ur on umr.ROLE_ID = ur.ROLE_ID "
					+ "where umr.ROLE_ID <> -1  and  umr.USER_ID = :userId and um.MDUL_ID = :module")
					.setString("userId", userId)
					.setLong("module", moduleId);
			List<BigDecimal> nums = new ArrayList<BigDecimal>();
			nums = query.list();
			for(BigDecimal bd: nums) {
				role = bd.longValue();
			}
			newSession.getTransaction().commit();
		}  catch (Exception e) {
			log.error("Cannot get role for moduleName - " , e);
			throw new ApplicationException("Cannot get role for moduleName - ", e);
		} finally {
			closeSession(newSession);	
		}
		return role;
	}
	
	@Override
    public BannerAlertEntity saveBannerAlertDetails(BannerAlertEntity bannerDetailsEntity) throws ApplicationException{
        Session newSession = getSession();
        try {
        	if (null == bannerDetailsEntity.getAlertId()){
        		bannerDetailsEntity.setCrteDte(new Date());
        	}
			//	if(null != findBannerById(bannerDetailsEntity.getAlertId())){
			//		bannerDetailsEntity.setLastUpdatedDate(new Date());
			//		newSession.beginTransaction();
			//		newSession.saveOrUpdate(bannerDetailsEntity);
			//		newSession.getTransaction().commit();
			//}
			//else {
			//	bannerDetailsEntity.setCrteDte(new Date());
				bannerDetailsEntity.setLastUpdatedDate(new Date());
				newSession.beginTransaction();
				newSession.saveOrUpdate(bannerDetailsEntity);
				newSession.getTransaction().commit();
			//}
            return bannerDetailsEntity;
        }  catch (Exception e) {
            log.error("Cannot save bannerDetails - " , e);
            throw new ApplicationException("Cannot save bannerDetails - ", e);
        } finally {
            closeSession(newSession);   
        }
	}
	
	@SuppressWarnings("unchecked")
	public List<BannerAlertEntity> getBannerList() throws ApplicationException {
		List<BannerAlertEntity> bannerList = null;
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select *   "
									+ " from TNC_BANNER_ALERT ")
									.addEntity(BannerAlertEntity.class);
			bannerList = query.list();
			newSession.getTransaction().commit();		
			log.info("UserDaoImpl::getBannerList  ");
			
		} catch (Exception ex) {
			log.error("UserDaoImpl::getBannerList => Unable to fetch banners: " + ex);
			throw new ApplicationException(messageUtil.message("adm.users.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return bannerList;
	}
	
	@Override
	public BannerAlertEntity findBannerById(Long alertId) throws ApplicationException {
		BannerAlertEntity bannerAlertEntity = new BannerAlertEntity();
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			bannerAlertEntity = (BannerAlertEntity) newSession.get(BannerAlertEntity.class, alertId);
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Cannot find banner alert for id - " + alertId, e);
			throw new ApplicationException("Cannot find action for id - " + alertId, e);
		} finally {
			closeSession(newSession);
		}
		return bannerAlertEntity;
	}
	
	private static final String SQL_INSER_USER_LOGIN = 
			" Insert into tnc_main_user_login_mstr (USER_ID, LOGIN_DTE, CRTE_DTE, CRTE_BY) " + 
			" VALUES(:userId, sysdate, sysdate, :userId)  ";
	
	private void insertLoginEntry(String userId) {

		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			
			Query query = newSession.createSQLQuery(SQL_INSER_USER_LOGIN);
			query.setParameter("userId", userId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while inserting data into User Login Master " , e);
		} finally {
			closeSession(newSession);
		}
	}
	
	private final String SQL_GET_FULLNAME_BY_USERID = 
			"SELECT CONCAT(CONCAT(USR.FRST_NME, ' '), USR.LAST_NME) from TNC_MAIN_USER_MSTR USR WHERE UPPER(USER_ID) = :usrId";
	@Override
	public String getUserFullNameByUserId(String userId)  {
		Session newSession= null;
		try {
			newSession=getSession();
			Query query = newSession.createSQLQuery(SQL_GET_FULLNAME_BY_USERID);
			query.setString("usrId", userId.toUpperCase());
			List<Object> moduleObjects = (List<Object>) query.list();
			if (!CollectionUtils.isEmpty(moduleObjects)) {
				return  TnCompUtil.nullCheck(moduleObjects.get(0));
			}
			
		} catch (Exception ex) {
			log.error("UserDaoImpl::isUserModuleExist => Unable to check user modules " + ex);
		} finally{
			closeSession(newSession);
		}
		return "";
	}
}

