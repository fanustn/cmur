package com.tn.gov.service;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.Action;
import com.tn.gov.model.AdminDays;
import com.tn.gov.model.BannerAlertModel;
import com.tn.gov.model.ConferenceRoom;
import com.tn.gov.model.Location;
import com.tn.gov.model.Module;
import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.Role;
import com.tn.gov.model.SecurityQuestion;
import com.tn.gov.model.User;

public interface AdminService {
	User authenticateUser(String userId, String password) throws ApplicationException;
	void forgotPassword(User user) throws ApplicationException, SerialException, SQLException;
	void forgotUserId(String email) throws ApplicationException;
	List<User> getUserList(String userId) throws ApplicationException;
	List<User> getExternalUserList() throws ApplicationException; 
	List<User> getLegalAssistantList(String mgrId) throws ApplicationException;
	User getUser(String userId, String action) throws ApplicationException;	
	User createOrUpdateUser(User user) throws ApplicationException, SerialException, SQLException;;
	void updatePasswordAndQuestions(User user) throws ApplicationException;
	
	List<Location> getLocationList() throws ApplicationException;
	Location getLocation(Long id) throws ApplicationException;
	
	List<ConferenceRoom> getConferenceRoomsList() throws ApplicationException;
	
	List<Module> getModuleList(String userId) throws ApplicationException;
	Module getModule(Long moduleId) throws ApplicationException;
	List<Module> getModulesRolesByUserId(String userId) throws ApplicationException;
	

	
	Role findByRoleId (Long roleId) throws ApplicationException;
	Role createRole (Role role) throws ApplicationException;
	List<Role> getRolesList(String userId) throws ApplicationException;
	Role updateRole(Role role) throws ApplicationException;
	
	Action findActionById (Integer actionId) throws ApplicationException;
	List<Action> getActionList(Long moduleId) throws ApplicationException;
	List<Action> getActionsForRole(Long roleId) throws ApplicationException;
	String setOfActionsExistsInModule (Role newRole) throws ApplicationException;
	
	File createCsvFileWithRoleList(List<Role> roles) throws ApplicationException;
	File createCsvFileWithUserList(List<User> users) throws ApplicationException;
	
	List<User> getUsersByRoleId(String roleId) throws ApplicationException;	
	boolean hasPermission(String userId, String moduleName, String permissionName) throws ApplicationException;
	boolean hasMostSavePermission(String userId, String claimId, String moduleName, String permissionName) throws ApplicationException;
	void saveUserLogoutTime(String userId) throws ApplicationException;
	List<SecurityQuestion> getSecurityQuestions() throws ApplicationException;
	List<NotificationTemplate> getNotificationTemplates() throws ApplicationException;
	public NotificationTemplate openTemplate(Long noteTemplateName) throws ApplicationException;
	NotificationTemplate updateNotificationTemplate(NotificationTemplate notificationTemplate) throws ApplicationException;
	List<AdminDays> getAdminDaysList() throws ApplicationException;
	AdminDays getAdminDays(Long adminDaysId) throws ApplicationException;
	AdminDays updateAdminDays(AdminDays adminDays) throws ApplicationException;
	String getAssignedRole(String userId, String module) throws ApplicationException;
	List<String> getAllActions(String roleName, String module) throws ApplicationException;
	void updatePasswordAndQuestionsLogin(User user) throws ApplicationException;
	List<User> getAllMediatorUsersByRoleId(String roleId) throws ApplicationException;
	String getParamValue(String paramName) throws ApplicationException;
	String getAssignedRoleByModuleID(String userId, String module) throws ApplicationException; 
	User getExternalUser(String userId, String action) throws ApplicationException;
	
	User createOrUpdateExternalUser(User user) throws ApplicationException, SerialException, SQLException;
	
	BannerAlertModel getBannerAlert() throws ApplicationException;
	
	List<Action> getActionsForUser(String userId, Long moduleName) throws ApplicationException;
	
	BannerAlertModel saveBannerAlertDetails(BannerAlertModel bannerDetails) throws ApplicationException;
	List<BannerAlertModel> getBannerList() throws ApplicationException;
	BannerAlertModel findBannerById(Long alertId) throws ApplicationException;
}
