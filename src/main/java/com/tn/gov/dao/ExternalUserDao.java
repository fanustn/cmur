package com.tn.gov.dao;

import java.util.List;
import java.util.Map;

import com.tn.gov.entity.ActionEntity;
import com.tn.gov.entity.AdminDaysEntity;
import com.tn.gov.entity.ConferenceRoomEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessHistoryEntity;
import com.tn.gov.entity.LocationEntity;
import com.tn.gov.entity.ModuleEntity;
import com.tn.gov.entity.RoleEntity;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.model.Module;
import com.tn.gov.model.Role;
import com.tn.gov.model.SecurityQuestion;
import com.tn.gov.model.ExternalUser;

public interface ExternalUserDao {
	ExternalUserEntity authenticateUser(String userId, String password) throws ApplicationException;
	void forgotPassword(ExternalUserEntity userEntity) throws ApplicationException;
	void forgotUserId(String email) throws ApplicationException;
	List<ExternalUserEntity> getUserList(String userId) throws ApplicationException;
	ExternalUserEntity findByUserId(String userId) throws ApplicationException;
	ExternalUserEntity findActiveUserId(String userId) throws ApplicationException;
	void createOrUpdateExternalUser(ExternalUserEntity userEntity,ExternalUser user) throws ApplicationException;
	void updatePasswordAndQuestions(ExternalUser user) throws ApplicationException;

		
	void saveExternalUserLogoutTime(String userId) throws ApplicationException;
	ExternalUserRequestDocketAccessEntity findByUserIdDocketNumber(
			String userId, String docketNo) throws ApplicationException;
	void createOrUpdateExternalUserRequestDocketAccess(
			ExternalUserRequestDocketAccessEntity userRequestEntityMapper,
			ExternalUserRequestDocketAccess externalUserRequestDocketAccess) throws ApplicationException;
	List<ExternalUserRequestDocketAccessEntity> getExtDocketAccessRequestList(
			String userId) throws ApplicationException;
	void saveExternalUserLoginTimeIPAddress(String userId, String ipAddress)
			throws ApplicationException;
	void saveExternalUserLogoutTimeIPAddress(String userId, String ipAddress)
			throws ApplicationException;

// Pani Added--- Start

	void registerUser(ExternalUserEntity extUserEntity,ExternalUser user) throws ApplicationException;
	void createOrUpdateDocketAccess(ExternalUserRequestDocketAccessEntity extUserEntity) throws ApplicationException;
	List<SecurityQuestion> getSecurityQuestions() throws ApplicationException;
	boolean isValidEmployer(String fein) throws ApplicationException;
	boolean isValidEmployee(String ssn,String dob) throws ApplicationException;
	boolean isValidAttorney(String bpr) throws ApplicationException;
	boolean isValidLA(String bpr) throws ApplicationException;	
	boolean isValidSIFAttorney(String bpr) throws ApplicationException;	
	boolean isValidOmbudsman(String ombudsmanId) throws ApplicationException;	
	boolean isValidINS(String name,String adjName) throws ApplicationException;
	boolean isValidTPA(String name,String adjName) throws ApplicationException;
	boolean isValidCaseMgr(Long ssn,String cmRegNbr) throws ApplicationException;
	boolean isValidCMProvider(String regNo) throws ApplicationException;
	boolean isValidURProvider(String regNo) throws ApplicationException;
	List<ExternalUserRequestDocketAccessEntity> getExtUserReqDocketAccessList(String moduleStatus, String statusType) throws ApplicationException;
	ExternalUserRequestDocketAccess getAccessReqDetails(Long accessReqId) throws ApplicationException;
	ExternalUser getUserDetails(String userId) throws ApplicationException;
	Map<Module, Role> getAssignedRolesForUser (String userId) throws ApplicationException;
	List<ActionEntity> getActionsByRoleId(Long roleId) throws ApplicationException;
	List<ExternalUserRequestDocketAccessHistoryEntity> getDocketAccessHistoryList(Long accessReqId) throws ApplicationException;			
// Pani Added--- end			
	boolean checkIsGrantedAccess(String userId) throws ApplicationException;		
}
