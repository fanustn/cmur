package com.tn.gov.service;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.entity.AdminDaysEntity;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.Action;
import com.tn.gov.model.AdminDays;
import com.tn.gov.model.ConferenceRoom;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.model.ExternalUserRequestDocketAccessHistory;
import com.tn.gov.model.Location;
import com.tn.gov.model.Module;
import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.Role;
import com.tn.gov.model.SecurityQuestion;
import com.tn.gov.model.User;

public interface ExternalUserService {
	ExternalUser authenticateUser(String userId, String password) throws ApplicationException;
	void forgotPassword(ExternalUser externalUser) throws ApplicationException, SerialException, SQLException;
	void forgotUserId(String email) throws ApplicationException;
	ExternalUser getExternalUser(String userId, String action) throws ApplicationException;	
	void updatePasswordAndQuestions(ExternalUser externalUser) throws ApplicationException;
	
	void saveExternalUserLogoutTime(String userId) throws ApplicationException;
	
	ExternalUser createOrUpdateExternalUser(ExternalUser externalUser) throws ApplicationException, SerialException, SQLException;
	ExternalUserRequestDocketAccess getExternalUserRequestDocket(String userId,
			String docketNo, String action) throws ApplicationException;
	ExternalUserRequestDocketAccess createOrUpdateExternalUserRequestDocketAccess(
			ExternalUserRequestDocketAccess externalUserRequestDocketAccess)
			throws ApplicationException, SerialException, SQLException;
	List<ExternalUserRequestDocketAccess> getExtDocketAccessRequestList(
			String userId) throws ApplicationException;
	void saveExternalUserLogoutTimeIPAddress(String userId, String ipAddress)
			throws ApplicationException;
	void saveExternalUserLoginTimeIPAddress(String userId, String ipAddress)
			throws ApplicationException;

	ExternalUser registerUser(ExternalUser user) throws ApplicationException, SerialException, SQLException;
	ExternalUserRequestDocketAccess createOrUpdateDocketAccess(ExternalUserRequestDocketAccess user) throws ApplicationException, SerialException, SQLException;
	boolean isValidEmployer(String fein) throws ApplicationException,SQLException;
	boolean isValidEmployee(String ssn,String dob) throws ApplicationException,SQLException;
	boolean isValidAttorney(String bpr) throws ApplicationException,SQLException;
	boolean isValidLA(String bpr) throws ApplicationException;
	boolean isValidSIFAttorney(String sifAttorneyId) throws ApplicationException;
	boolean isValidOmbudsman(String ombudsmanId) throws ApplicationException;
	boolean isValidINS(String name, String adjName) throws ApplicationException;
	boolean isValidTPA(String name, String adjName) throws ApplicationException;
	boolean isValidCaseMgr(Long ssn,String cmRegNbr) throws ApplicationException;
	boolean isValidCMProvider(String regNo) throws ApplicationException;
	boolean isValidURProvider(String regNo) throws ApplicationException;
	List<ExternalUserRequestDocketAccess> getAccessRequests(String moduleStatus, String statusType) throws ApplicationException;
	ExternalUser getUserDetails(String userId) throws ApplicationException;
	ExternalUserRequestDocketAccess getAccessReqDetails(Long accessReqId) throws ApplicationException;
	boolean hasGrantDocktAcsPermission(String userId, Long accessReqId, String moduleName, String permissionName) throws ApplicationException;
	List<ExternalUserRequestDocketAccessHistory> getDocketAccessHistoryList(Long accessReqId) throws ApplicationException;
	boolean checkIsGrantedAccess(String userId) throws ApplicationException;
	
}
