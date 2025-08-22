package com.tn.gov.dao;

import java.util.List;
import java.util.Map;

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
import com.tn.gov.model.BannerAlertModel;
import com.tn.gov.model.Module;
import com.tn.gov.model.Role;
import com.tn.gov.model.SecurityQuestion;
import com.tn.gov.model.User;

public interface UserDao {
	UserEntity authenticateUser(String userId, String password) throws ApplicationException;
	void forgotPassword(UserEntity userEntity) throws ApplicationException;
	void forgotUserId(String email) throws ApplicationException;
	List<UserEntity> getUserList(String userId) throws ApplicationException;
	List<ExternalUserEntity> getExternalUserList() throws ApplicationException; 
	List<UserEntity> getLegalAssistantList(String mgrId) throws ApplicationException;
	UserEntity findByUserId(String userId) throws ApplicationException;
	UserEntity findActiveUserId(String userId) throws ApplicationException;
	void createOrUpdateUser(UserEntity userEntity,User user) throws ApplicationException;
	void updatePasswordAndQuestions(User user) throws ApplicationException;

	List<LocationEntity> getLocationList() throws ApplicationException;	
	List<ModuleEntity> getModuleList(String userId) throws ApplicationException;	
	List<Module> getModulesRolesByUserId(String userId) throws ApplicationException;
	public List<Module> getMudlRolesByUserId(String userId) throws ApplicationException;
	ModuleEntity findByModuleId(Long id) throws ApplicationException;
	
	RoleEntity findByRoleId (Long roleId) throws ApplicationException;
	RoleEntity createRole (RoleEntity roleEntity) throws ApplicationException;
	List<RoleEntity> getAllRolesInModule(Long moduleId) throws ApplicationException;
	List<RoleEntity> getRolesList(String userId) throws ApplicationException;
	RoleEntity updateRole(RoleEntity roleEntity) throws ApplicationException;
	LocationEntity findByLocationId(String id) throws ApplicationException;
	
	List<ActionEntity> getActionList(Long moduleId) throws ApplicationException;
	ActionEntity findActionById(Integer actionId) throws ApplicationException;
	void createRoleActionMapping(Long roleId, Integer actionId, String createdBy, String lastUpdateBy) throws ApplicationException;
	List<ActionEntity> getActionsByRoleId(Long roleId) throws ApplicationException;
	void deleteActionMapping(Long roleId, Integer actionId) throws ApplicationException;
	
	List<User> getUsersByRoleId(String roleId) throws ApplicationException;	
	Map<Module, Role> getAssignedRolesForUser (String userId) throws ApplicationException;
	void saveUserLogoutTime(String userId) throws ApplicationException;
	List<SecurityQuestion> getSecurityQuestions() throws ApplicationException;
	List<ConferenceRoomEntity> getConferenceRoomList() throws ApplicationException;	
	List<AdminDaysEntity> getAdminDaysList() throws ApplicationException;
/*	AdminDaysEntity getAdminDays(String adminDaysId) throws ApplicationException;
*/	String getAssignedRole(String userId, String module) throws ApplicationException;
	String getAssignedRoleByModuleID(String userId, String module) throws ApplicationException;
	
	Long getAssignedRoleIdByModuleName(String userId, Long moduleName) throws ApplicationException;
	AdminDaysEntity updateAdminDaysEntity(AdminDaysEntity adminDaysEntity) throws ApplicationException;
	
	List<String> getAllActions(String roleName, String module) throws ApplicationException;
	void updatePasswordAndQuestionsLogin(User user) throws ApplicationException;
	List<User> getAllMediatorUsersByRoleId(String roleId) throws ApplicationException;
	
	ExternalUserEntity findByExternalUserId(String userId) throws ApplicationException;
	
	void createOrUpdateExternalUser(ExternalUserEntity externalUserEntity,User user) throws ApplicationException;
	
	BannerAlertEntity getBannerAlert() throws ApplicationException;
	
	BannerAlertEntity saveBannerAlertDetails(BannerAlertEntity bannerDetailsEntity) throws ApplicationException;
	List<BannerAlertEntity> getBannerList() throws ApplicationException;
	
	public String getUserFullNameByUserId(String userId);
	BannerAlertEntity findBannerById(Long alertId) throws ApplicationException;
	
}
