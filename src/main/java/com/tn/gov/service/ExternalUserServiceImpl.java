package com.tn.gov.service;

//import java.io.File;
//import java.io.IOException;
import java.sql.SQLException;
import java.text.DateFormat;
//import java.text.DecimalFormat;
//import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import javax.sql.rowset.serial.SerialException;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
//import com.fasterxml.jackson.core.JsonGenerator;
//import com.fasterxml.jackson.databind.ObjectWriter;
//import com.fasterxml.jackson.dataformat.csv.CsvMapper;
//import com.fasterxml.jackson.dataformat.csv.CsvSchema;
//import com.fasterxml.jackson.dataformat.csv.CsvSchema.ColumnType;
import com.tn.gov.dao.ClaimsDao;
import com.tn.gov.dao.ExternalUserDao;
import com.tn.gov.dao.casemanagement.ExtUserCmurDao;
import com.tn.gov.dao.TNCompDao;
import com.tn.gov.dao.UserDao;
import com.tn.gov.entity.ActionEntity;
//import com.tn.gov.entity.AdminDaysEntity;
//import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
//import com.tn.gov.entity.RoleEntity;
import com.tn.gov.entity.cm.ExtUserRqstCmurAccessMstrEntity;
import com.tn.gov.exception.ApplicationException;
//import com.tn.gov.mapper.AdminDaysMapper;
//import com.tn.gov.mapper.ConferenceRoomMapper;
import com.tn.gov.mapper.ExternalUserMapper;
import com.tn.gov.mapper.ExternalUserRequestDocketAccessHistoryMapper;
import com.tn.gov.mapper.ExternalUserRequestDocketAccessMapper;
//import com.tn.gov.mapper.LocationMapper;
//import com.tn.gov.mapper.ModuleMapper;
//import com.tn.gov.mapper.NotificationTemplateMapper;
//import com.tn.gov.mapper.RoleActionMapper;
//import com.tn.gov.mapper.UserMapper;
import com.tn.gov.mapper.casemanagement.ExternalUserCmurMapper;
//import com.tn.gov.model.Action;
//import com.tn.gov.model.AdminDays;
import com.tn.gov.model.Claim;
//import com.tn.gov.model.ConferenceRoom;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.model.ExternalUserRequestDocketAccessHistory;
//import com.tn.gov.model.Location;
import com.tn.gov.model.Module;
//import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.Role;
//import com.tn.gov.model.SecurityQuestion;
//import com.tn.gov.model.User;
import com.tn.gov.util.MessagesUtil;

@Service("externalUserService")
@Transactional
public class ExternalUserServiceImpl implements ExternalUserService {
	private final static Logger log = LogManager.getLogger(ExternalUserServiceImpl.class);
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	/*
	 * @Autowired private UserDao dao;
	 * 
	 * @Autowired private MessagesUtil messagesUtil;
	 */
	
	/* 7.31.25
	 * @Autowired private ClaimsDao claimsDao;
	 */
	
	/*7.31.25
	 * @Autowired private ClaimsService claimsService;
	 */
	private final ClaimsService claimsService;
	private final ExtUserCmurDao extUserCmurDao;
	private final ExternalUserDao externalUserDao;
	private final TNCompDao tnCompDao;
	private final UserDao dao;
	private final MessagesUtil messagesUtil;
	@Autowired
	public ExternalUserServiceImpl(@Lazy ClaimsService claimsService, ExtUserCmurDao extUserCmurDao, ExternalUserDao externalUserDao, TNCompDao tnCompDao, UserDao dao, MessagesUtil messagesUtil) {
		this.claimsService = claimsService;
		this.externalUserDao = externalUserDao;
		this.dao = dao;
		this.extUserCmurDao = extUserCmurDao;
		this.tnCompDao = tnCompDao;
		this.messagesUtil = messagesUtil;
	}
	/*
	 * @Autowired private TNCompDao tnCompDao;
	 * 
	 * @Autowired private ExternalUserDao externalUserDao;
	 * 
	 * @Autowired private ExtUserCmurDao extUserCmurDao;
	 */

	public ExternalUser authenticateUser(String userId, String password) throws ApplicationException {
		return ExternalUserMapper.userExternalmapper(externalUserDao.authenticateUser(userId, password));
	}

	public void forgotPassword(ExternalUser user) throws ApplicationException, SerialException, SQLException {
		externalUserDao.forgotPassword(ExternalUserMapper.userExternalEntityMapper(user));
	}

	public void forgotUserId(String email) throws ApplicationException {
		externalUserDao.forgotUserId(email);
	}

	@Override
	public void saveExternalUserLogoutTime(String userId) throws ApplicationException {
		externalUserDao.saveExternalUserLogoutTime(userId);		
	}

	@Override
	public void saveExternalUserLoginTimeIPAddress(String userId, String ipAddress) throws ApplicationException {
		externalUserDao.saveExternalUserLoginTimeIPAddress(userId,ipAddress);		
	}
	
	@Override
	public void saveExternalUserLogoutTimeIPAddress(String userId, String ipAddress) throws ApplicationException {
		externalUserDao.saveExternalUserLogoutTimeIPAddress(userId,ipAddress);		
	}

	public ExternalUser getExternalUser(String userId, String action) throws ApplicationException {
		ExternalUser user = null;

		if ("New".equalsIgnoreCase(action)) {
			user = new ExternalUser();
			user.setAction("New");
			user.setStatus("A");
			user.setActInactDate(format.format(new Date()));
		} else {
			user = ExternalUserMapper.userExternalmapper(externalUserDao.findByUserId(userId));
			user.setAction("Edit");
		}
		
		
		return user;
	}
	
	@Override
	public ExternalUserRequestDocketAccess getExternalUserRequestDocket(String userId, String docketNo, String action) throws ApplicationException {
		ExternalUserRequestDocketAccess extReqDoc = null;

		if ("New".equalsIgnoreCase(action)) {
			extReqDoc = new ExternalUserRequestDocketAccess();
			extReqDoc.setUserId(userId);
			extReqDoc.setAction("New");
			extReqDoc.setIsGrantedAccess(false);
		} else {
			extReqDoc = ExternalUserRequestDocketAccessMapper.userRequestExternalmapper(externalUserDao.findByUserIdDocketNumber(userId, docketNo));
			
			Claim claim = claimsService.getClaimFromDocketNo(extReqDoc.getDocketNo());
			extReqDoc.setDcnSubmittedDate(claim.getDcnRecDate());
			if(claim.getDcnRecDate() != null) {
				try {
					extReqDoc.setDcnSubmittedDateDT(format.parse(claim.getDcnRecDate()));
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
				}
			}
			extReqDoc.setDocketEmployeeName((StringUtils.isNotEmpty(claim.getEmployee().getFirstName()) ? claim.getEmployee().getFirstName() : " ")
					+ " " + (StringUtils.isNotEmpty(claim.getEmployee().getLastName()) ? claim.getEmployee().getLastName() : " "));

			extReqDoc.setAction("Edit");
		}
		return extReqDoc;
	}

	@Override
	public List<ExternalUserRequestDocketAccess> getExtDocketAccessRequestList(String userId) throws ApplicationException {
		
		List<ExternalUserRequestDocketAccess> extrnUserRequestDocketAccessList = ExternalUserRequestDocketAccessMapper.userListMapper(externalUserDao.getExtDocketAccessRequestList(userId));
		for(ExternalUserRequestDocketAccess docketReq : extrnUserRequestDocketAccessList){
			Claim claim = claimsService.getClaimFromDocketNo(docketReq.getDocketNo());
			docketReq.setDcnSubmittedDate(claim.getDcnRecDate());
			if(claim.getDcnRecDate() != null) {
				try {
					docketReq.setDcnSubmittedDateDT(format.parse(claim.getDcnRecDate()));
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
				}
			}
			docketReq.setDocketEmployeeName((StringUtils.isNotEmpty(claim.getEmployee().getFirstName()) ? claim.getEmployee().getFirstName() : " ")
					+ " " + (StringUtils.isNotEmpty(claim.getEmployee().getLastName()) ? claim.getEmployee().getLastName() : " "));
		}
		
		return extrnUserRequestDocketAccessList;
	}	
	
	
	
	public ExternalUser createOrUpdateExternalUser(ExternalUser externalUser) throws ApplicationException, SerialException, SQLException {
		externalUserDao.createOrUpdateExternalUser(ExternalUserMapper.userExternalEntityMapper(externalUser), externalUser);
		externalUser.setSuccess(true);
		return externalUser;
	}
	
	@Override
	public ExternalUserRequestDocketAccess createOrUpdateExternalUserRequestDocketAccess(ExternalUserRequestDocketAccess externalUserRequestDocketAccess) throws ApplicationException, SerialException, SQLException {
		externalUserDao.createOrUpdateExternalUserRequestDocketAccess(ExternalUserRequestDocketAccessMapper.userRequestEntityMapper(externalUserRequestDocketAccess), externalUserRequestDocketAccess);
		externalUserRequestDocketAccess.setSuccess(true);
		return externalUserRequestDocketAccess;
	}
	

	public void updatePasswordAndQuestions(ExternalUser externalUser) throws ApplicationException {
		externalUserDao.updatePasswordAndQuestions(externalUser);
	}

@Override
	public ExternalUser registerUser(ExternalUser user)
			throws ApplicationException, SerialException, SQLException {
		
	externalUserDao.registerUser(ExternalUserMapper.userExternalEntityMapper(user), user);
	
	if (user.getRoleName().equalsIgnoreCase("CM/CMA")  || user.getRoleName().equalsIgnoreCase("CM Provider") || user.getRoleName().equalsIgnoreCase("UR Provider")) {
		ExtUserRqstCmurAccessMstrEntity entity = ExternalUserCmurMapper.userRequestEntityMapper(user);
		extUserCmurDao.createOrUpdateCmurAccess(entity);
	}
		user.setSuccess(true);
		return user;
		
	}
	
	@Override
	public ExternalUserRequestDocketAccess createOrUpdateDocketAccess(ExternalUserRequestDocketAccess accessReq)
			throws ApplicationException, SerialException, SQLException {
		ExternalUserRequestDocketAccessEntity entity = ExternalUserRequestDocketAccessMapper.userRequestEntityMapper(accessReq);		
		externalUserDao.createOrUpdateDocketAccess(entity);	
		accessReq.setDocketAccessHistoryList(getDocketAccessHistoryList(accessReq.getRequestAccessId()));
		accessReq.setSuccess(true);
		return accessReq;		
	}	
public boolean isValidEmployer(String fein) throws ApplicationException,SQLException {
		return externalUserDao.isValidEmployer(fein);
	}
	public boolean isValidEmployee(String ssn,String dob) throws ApplicationException {
		return externalUserDao.isValidEmployee(ssn,dob);
	}
	public boolean isValidAttorney(String bpr) throws ApplicationException {
		return externalUserDao.isValidAttorney(bpr);
	}
	public boolean isValidLA(String bpr) throws ApplicationException {
		return externalUserDao.isValidLA(bpr);
	}
	public boolean isValidSIFAttorney(String sifAttorneyId) throws ApplicationException {
		return externalUserDao.isValidSIFAttorney(sifAttorneyId);
	}
	public boolean isValidOmbudsman(String ombudsmanId) throws ApplicationException {
		return externalUserDao.isValidOmbudsman(ombudsmanId);
	}
	public boolean isValidINS(String name,String adjName) throws ApplicationException {
		return externalUserDao.isValidINS(name,adjName);
	}
	public boolean isValidTPA(String name,String adjName) throws ApplicationException {
		return externalUserDao.isValidTPA(name,adjName);
	}
	public boolean isValidCaseMgr(Long ssn,String cmRegNbr) throws ApplicationException {
		return externalUserDao.isValidCaseMgr(ssn,cmRegNbr);
	}
	public boolean isValidCMProvider(String regNo) throws ApplicationException {
		return externalUserDao.isValidCMProvider(regNo);
	}
	public boolean isValidURProvider(String regNo) throws ApplicationException {
		return externalUserDao.isValidURProvider(regNo);
	}
	@Override
	public List<ExternalUserRequestDocketAccess> getAccessRequests(String moduleStatus, String statusType) throws ApplicationException  {
		return ExternalUserRequestDocketAccessMapper.userListMapper(externalUserDao.getExtUserReqDocketAccessList(moduleStatus, statusType));
	}
			
	public ExternalUserRequestDocketAccess getAccessReqDetails(Long accessReqId) throws ApplicationException {				
		
		ExternalUserRequestDocketAccess docketAccess= externalUserDao.getAccessReqDetails(accessReqId);
		docketAccess.setDocketAccessHistoryList(getDocketAccessHistoryList(accessReqId));		
		return docketAccess;
	
	}
	
	public ExternalUser getUserDetails(String userId) throws ApplicationException {
		
		return externalUserDao.getUserDetails(userId);
	
	}
	
	@Override
	public boolean hasGrantDocktAcsPermission(String userId, Long accessReqId, String moduleName, String permissionName) throws ApplicationException {
		for (Map.Entry<Module, Role> entry : externalUserDao.getAssignedRolesForUser(userId).entrySet()) {
			if (StringUtils.equalsIgnoreCase(entry.getKey().getModuleName(), moduleName)) {
				List<ActionEntity> actionEntities = externalUserDao.getActionsByRoleId(entry.getValue().getRoleId());
				for (ActionEntity action : actionEntities) {
					if (StringUtils.equalsIgnoreCase(action.getActionName(), permissionName)) {						
							return true;
						 
					}
				}
			}
		}
		return false;
	}
	
	@Override
	public List<ExternalUserRequestDocketAccessHistory> getDocketAccessHistoryList(Long accessReqId)
			throws ApplicationException {
		List<ExternalUserRequestDocketAccessHistory> docketAccessHistoryList = ExternalUserRequestDocketAccessHistoryMapper.userListMapper(externalUserDao.getDocketAccessHistoryList(accessReqId));
		return docketAccessHistoryList;
	}
	
	public boolean checkIsGrantedAccess(String userId) throws ApplicationException {
		return externalUserDao.checkIsGrantedAccess(userId);
	}
	
	
}
