package com.tn.gov.service;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.sql.rowset.serial.SerialException;
import org.apache.logging.log4j.LogManager;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.fasterxml.jackson.dataformat.csv.CsvSchema.ColumnType;
import com.tn.gov.dao.ClaimsDao;
import com.tn.gov.dao.TNCompDao;
import com.tn.gov.dao.UserDao;
import com.tn.gov.entity.ActionEntity;
import com.tn.gov.entity.RoleEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.mapper.AdminDaysMapper;
import com.tn.gov.mapper.ConferenceRoomMapper;
import com.tn.gov.mapper.ExternalUserMapper;
import com.tn.gov.mapper.LocationMapper;
import com.tn.gov.mapper.ModuleMapper;
import com.tn.gov.mapper.NotificationTemplateMapper;
import com.tn.gov.mapper.RoleActionMapper;
import com.tn.gov.mapper.UserMapper;
import com.tn.gov.model.Action;
import com.tn.gov.model.AdminDays;
import com.tn.gov.model.BannerAlertModel;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ConferenceRoom;
import com.tn.gov.model.Location;
import com.tn.gov.model.Module;
import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.Role;
import com.tn.gov.model.SecurityQuestion;
import com.tn.gov.model.User;
import com.tn.gov.util.MessagesUtil;

@Service("userService")
@Transactional
public class AdminServiceImpl implements AdminService {
	private final static Logger log = LogManager.getLogger(AdminServiceImpl.class);
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	@Autowired
	private UserDao dao;
	@Autowired
	private MessagesUtil messagesUtil;
	
	@Autowired
    private ClaimsDao claimsDao;
	
	@Autowired
	private TNCompDao tnCompDao;

	public User authenticateUser(String userId, String password) throws ApplicationException {
		return UserMapper.userMapper(dao.authenticateUser(userId, password));
	}

	public void forgotPassword(User user) throws ApplicationException, SerialException, SQLException {
		dao.forgotPassword(UserMapper.userEntityMapper(user));
	}

	public void forgotUserId(String email) throws ApplicationException {
		dao.forgotUserId(email);
	}

	
	@Override
	public String getParamValue(String paramName) throws ApplicationException {
		return claimsDao.getParamValue(paramName);		
	}
	
	
	@Override
	public void saveUserLogoutTime(String userId) throws ApplicationException {
		dao.saveUserLogoutTime(userId);		
	}

	public List<User> getUserList(String userId) throws ApplicationException {
		return UserMapper.userListMapper(dao.getUserList(userId));
	}
	
	public List<User> getExternalUserList() throws ApplicationException {
		return ExternalUserMapper.externalUserListMapper(dao.getExternalUserList());
	}
	public List<User> getLegalAssistantList(String mgrId) throws ApplicationException {
		return UserMapper.userListMapper(dao.getLegalAssistantList(mgrId));
	}

	public List<User> getUsersByRoleId(String roleId) throws ApplicationException {
		return dao.getUsersByRoleId(roleId);
	}
	
	
	public List<User> getAllMediatorUsersByRoleId(String roleId) throws ApplicationException {
		return dao.getAllMediatorUsersByRoleId(roleId);
	}
	
	public User getUser(String userId, String action) throws ApplicationException {
		User user = null;

		if ("New".equalsIgnoreCase(action)) {
			user = new User();
			user.setAction("New");
			user.setStatus("A");
			user.setActInactDate(format.format(new Date()));
		} else {
			user = UserMapper.userMapper(dao.findByUserId(userId));
			user.setAction("Edit");
		}

		if (action != null) {
			user.setLocations(getLocationList());
			if(action.equals("User")){
				user.setModules(getMudlRolesByUserId(userId));
			}else{
				user.setModules(getModulesRolesByUserId(userId));
			}
			
		
			
		}

		return user;
	}
	
	public User getExternalUser(String userId, String action) throws ApplicationException {
		User user = null;

		if ("New".equalsIgnoreCase(action)) {
			user = new User();
			user.setAction("New");
			user.setStatus("A");
			user.setActInactDate(format.format(new Date()));
		} else {
			user = UserMapper.externalUserMapper(dao.findByExternalUserId(userId));
			user.setAction("Edit");
		}

		if (action != null) {
			user.setLocations(getLocationList());
			if(action.equals("User")){
				user.setModules(getMudlRolesByUserId(userId));
			}else{
				user.setModules(getModulesRolesByUserId(userId));
			}
			
		}

		return user;
	}

	public User createOrUpdateUser(User user) throws ApplicationException, SerialException, SQLException {
		dao.createOrUpdateUser(UserMapper.userEntityMapper(user), user);
		//User successUser = new User();
		user.setSuccess(true);
		return user;
	}
	
	public User createOrUpdateExternalUser(User user) throws ApplicationException, SerialException, SQLException {
		dao.createOrUpdateExternalUser(UserMapper.externalUserEntityMapper(user), user);
		//User successUser = new User();
		user.setSuccess(true);
		return user;
	}

	public void updatePasswordAndQuestions(User user) throws ApplicationException {
		dao.updatePasswordAndQuestions(user);
	}
	
	
	public void updatePasswordAndQuestionsLogin(User user) throws ApplicationException {
		dao.updatePasswordAndQuestionsLogin(user);
	}

	public List<Location> getLocationList() throws ApplicationException {
		return LocationMapper.locationListMapper(dao.getLocationList());
	}
	
	public List<ConferenceRoom> getConferenceRoomsList() throws ApplicationException {
		return ConferenceRoomMapper.conferenceRoomListMapper(dao.getConferenceRoomList());
	}
	
	public Location getLocation(Long id) throws ApplicationException {
		return LocationMapper.locationMapper(dao.findByLocationId(id.toString()));
	}

	public List<Module> getModulesRolesByUserId(String userId) throws ApplicationException {
		return dao.getModulesRolesByUserId(userId);
	}
	
	public List<Module> getMudlRolesByUserId(String userId) throws ApplicationException {
		return dao.getMudlRolesByUserId(userId);
	}

	public List<Module> getModuleList(String userId) throws ApplicationException {
		return ModuleMapper.mapListOfModules(dao.getModuleList(userId));
	}

	public Module getModule(Long id) throws ApplicationException {
		return ModuleMapper.mapEntityToModule(dao.findByModuleId(id));
	}

	@Override
	public Role findByRoleId(Long roleId) throws ApplicationException {
		Role role = new Role();
		role = RoleActionMapper.mapRoleEntityToRole(dao.findByRoleId(roleId));
		role.setModule(getModule(role.getModuleId()).getModuleName());
		return role;
	}

	@Override
	public List<Action> getActionsForRole(Long roleId) throws ApplicationException {
		Long moduleId = dao.findByRoleId(roleId).getModuleId();
		List<ActionEntity> actionEntities = dao.getActionsByRoleId(roleId);
		List<Action> allActions = getActionList(moduleId);
		if (actionEntities != null && actionEntities.size() > 0) {
			List<Action> roleActions = RoleActionMapper.mapActionList(actionEntities, roleId);
			for (Action existingAction : allActions) {
				for (Action roleAction : roleActions) {
					if (existingAction.getActionId().equals(roleAction.getActionId())) {
						existingAction.setSelected(true);
					}
				}
			}
		}
		return allActions;
	}

	@Override
	public Role createRole(Role role) throws ApplicationException {
		String roleExistsName = setOfActionsExistsInModule(role);
		if (StringUtils.isBlank(roleExistsName)) {
			try {
				Role successRole = RoleActionMapper.mapRoleEntityToRole(dao.createRole(RoleActionMapper.mapRoleToEntity(role)));
				if (role.getActionList() != null && role.getActionList().size() > 0) {
					for (Action action : role.getActionList()) {
						if (action.getSelected()) {
							dao.createRoleActionMapping(successRole.getRoleId(), action.getActionId(),
									role.getCreateBy(), role.getLastUpdateBy());
						}
					}
				}
				return successRole;
			} catch (ApplicationException e) {
				log.error("Role was not created - ", e);
				Role errorRole = new Role();
				errorRole.setError(e.getMessage());
				return errorRole;
			}
		} else {
			throw new ApplicationException(messagesUtil.message("adm.role.dupl.error") + " " + roleExistsName);
		}
	}

	@Override
	public Role updateRole(Role role) throws ApplicationException {
		String roleExistsName = setOfActionsExistsInModule(role);
		if (StringUtils.isBlank(roleExistsName)) {
			try {
				Role successRole = RoleActionMapper.mapRoleEntityToRole(dao.updateRole(RoleActionMapper.mapRoleToEntity(role)));
				List<ActionEntity> actionEntities = dao.getActionsByRoleId(role.getRoleId());
				if (actionEntities != null && actionEntities.size() > 0) {
					for (ActionEntity actionEntity : actionEntities) {
						dao.deleteActionMapping(successRole.getRoleId(), actionEntity.getActionId());
					}
				}
				if (role.getActionList() != null && role.getActionList().size() > 0) {
					for (Action action : role.getActionList()) {
						if (action.getSelected()) {
							dao.createRoleActionMapping(successRole.getRoleId(), action.getActionId(), role.getCreateBy(), 
									role.getLastUpdateBy());
						}
					}
				}
				return successRole;
			} catch (ApplicationException e) {
				log.error("Role was not updated - ", e);
				Role errorRole = new Role();
				errorRole.setError(e.getMessage());
				return errorRole;
			}
		} else {
			log.error("Role with the same set of actions already exists - " + roleExistsName);
			throw new ApplicationException(messagesUtil.message("adm.role.dupl.error") + " " + roleExistsName);
		}
	}

	@Override
	public List<Role> getRolesList(String userId) throws ApplicationException {
		List<Role> list = new ArrayList<Role>();
		list = RoleActionMapper.mapRoleList(dao.getRolesList(userId));
		for (Role role : list) {
			role.setModule(getModule(role.getModuleId()).getModuleName());
			role.setAssignedActionList(getActionNamesAsString(role.getRoleId()));
		}
		return list;
	}

	@Override
	public Action findActionById(Integer actionId) throws ApplicationException {
		return RoleActionMapper.mapActionEntityToAction(dao.findActionById(actionId), null);
	}

	@Override
	public List<Action> getActionList(Long moduleId) throws ApplicationException {
		return RoleActionMapper.mapActionList(dao.getActionList(moduleId), null);
	}

	public String setOfActionsExistsInModule(Role newRole) throws ApplicationException {
		List<ActionEntity> actionsToSave = new ArrayList<ActionEntity>();
		if (newRole.getActionList() != null && newRole.getActionList().size() > 0) {
			for (Action action : newRole.getActionList()) {
				if (action.getSelected()) {
					actionsToSave.add(RoleActionMapper.mapActionToEntity(action));
				}
			}
		}
		if (actionsToSave.size() > 0) {
			Collections.sort(actionsToSave);
			List<RoleEntity> allRolesInModule = dao.getAllRolesInModule(newRole.getModuleId());
			for (RoleEntity entity : allRolesInModule) {
				
				List<ActionEntity> existingActions = dao.getActionsByRoleId(entity.getRoleId());
				Collections.sort(existingActions);
				if (Arrays.equals(actionsToSave.toArray(), existingActions.toArray())) {
					return entity.getRoleName();
				}
			}
		} else {
			log.error("Cannot save role with no actions");
			throw new ApplicationException(messagesUtil.message("adm.role.noact.error"));
		}
		return null;
	}
	
	@Override
	public List<Action> getActionsForUser(String userId, Long moduleId) throws ApplicationException{
		Long role = dao.getAssignedRoleIdByModuleName(userId, moduleId);
		List<ActionEntity> actionEntities = dao.getActionsByRoleId(role);
		List<Action> roleActions = RoleActionMapper.mapActionEntitytoModel(actionEntities);
		return roleActions;
	}
	

	private String getActionNamesAsString(Long roleId) throws ApplicationException {
		List<String> names = new ArrayList<String>();
		List<ActionEntity> assignedActions = dao.getActionsByRoleId(roleId);
		for (ActionEntity entity : assignedActions) {
			names.add(entity.getActionName());
		}
		return names.size() > 0 ? StringUtils.join(names, ";\n") : "[No actions]";
	}

	public File createCsvFileWithRoleList(List<Role> roles) throws ApplicationException {
		Collections.sort(roles);
		File file = new File("role_list.csv");
		CsvMapper mapper = new CsvMapper();
		CsvSchema schema = CsvSchema.builder()
				.addColumn("roleName")
				.addColumn("module")
				.addColumn("assignedActionList")
				.build();
		mapper.enable(JsonGenerator.Feature.IGNORE_UNKNOWN);
		ObjectWriter writer = mapper.writer(schema.withLineSeparator("\r").withHeader()
				.withColumnSeparator(getListDelimeterChar()));
		try {
			writer.writeValue(file, roles);
		} catch (IOException e) {
			log.error("Error while creating role list file", e);
			throw new ApplicationException("Error while creating role list file", e);
		}
		return file;
	}

	public File createCsvFileWithUserList(List<User> users) throws ApplicationException {
		Collections.sort(users);
		File file = new File("user_list.csv");
		CsvMapper mapper = new CsvMapper();
		CsvSchema schema = CsvSchema.builder()
				.addColumn("userId", ColumnType.STRING)
				.addColumn("lastName")
				.addColumn("firstName")
				.addColumn("location")
				.addColumn("email")
				.addColumn("status")
				.build();
		mapper.enable(JsonGenerator.Feature.IGNORE_UNKNOWN);
		ObjectWriter writer = mapper.writer(schema.withLineSeparator("\r").withHeader()
				.withColumnSeparator(getListDelimeterChar()));
		try {
			writer.writeValue(file, users);
		} catch (IOException e) {
			log.error("Error while creating user list file", e);
			throw new ApplicationException("Error while creating user list file", e);
		}
		return file;
	}
	

	@Override
	public boolean hasPermission(String userId, String moduleName, String permissionName) throws ApplicationException {
		for (Map.Entry<Module, Role> entry : dao.getAssignedRolesForUser(userId).entrySet()) {
			if (StringUtils.equalsIgnoreCase(entry.getKey().getModuleName(), moduleName)) {
				List<ActionEntity> actionEntities = dao.getActionsByRoleId(entry.getValue().getRoleId());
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
	public boolean hasMostSavePermission(String userId, String claimId, String moduleName, String permissionName) throws ApplicationException {
		List<Claim> claimListForUser = claimsDao.getClaimsListForUser(userId, "1", "docket");
		for (Map.Entry<Module, Role> entry : dao.getAssignedRolesForUser(userId).entrySet()) {
			if (StringUtils.equalsIgnoreCase(entry.getKey().getModuleName(), moduleName)) {
				List<ActionEntity> actionEntities = dao.getActionsByRoleId(entry.getValue().getRoleId());
				for (ActionEntity action : actionEntities) {
					if (StringUtils.equalsIgnoreCase(action.getActionName(), permissionName)) {
						if ( claimId.equalsIgnoreCase("new")) {
							return true;
						} else {
							for ( Claim claim : claimListForUser ) {
								if(claim.getClaimId().equals(new Long(claimId))){
									return true;
								}
							}
						}
						//return true;
					}
				}
			}
		}
		return false;
	}

	@Override
	public List<SecurityQuestion> getSecurityQuestions() throws ApplicationException {	
		return dao.getSecurityQuestions();
	}

	private char getListDelimeterChar() {
		DecimalFormat decFormat = new DecimalFormat();
		DecimalFormatSymbols decSymbols = decFormat.getDecimalFormatSymbols();
		if (decSymbols.getDecimalSeparator() == ('.')) {
			return ',';
		} else {
			return ';';
		}
	}
	
	@Override
	public NotificationTemplate openTemplate(Long noteTemplateId)
			throws ApplicationException {
		NotificationTemplate noteTemplate = null;
		List<NotificationTemplate> notificationTemplates = getNotificationTemplates();
		for(NotificationTemplate notificationTemplate: notificationTemplates){
			if(notificationTemplate.getNoteTemplateId() == noteTemplateId){
				noteTemplate = notificationTemplate;
				break;
			}
		}
		// TODO Auto-generated method stub
		return noteTemplate;
	}
	
	@Override
	public List<NotificationTemplate> getNotificationTemplates()
			throws ApplicationException {
		// TODO Auto-generated method stub
		return NotificationTemplateMapper.mapNotificationTemplaeEntities(tnCompDao.getNotificationTemplateEntities());
	}
	
	@Override
	public NotificationTemplate updateNotificationTemplate(NotificationTemplate notificationTemplate) throws ApplicationException {
	
		
			try {
				tnCompDao.updateNotificationTemplateEntity(NotificationTemplateMapper.mapNotificationTemplate(notificationTemplate));
			} catch (ApplicationException e) {
				log.error("Template was not updated - ", e);
				NotificationTemplate errorNotificationTemplate = new NotificationTemplate();
				return errorNotificationTemplate;
				//errorNotificationTemplate.setError(e.getMessage());
				
			}
			return notificationTemplate;
	}

	@Override
	public List<AdminDays> getAdminDaysList() throws ApplicationException {
		return AdminDaysMapper.mapAdminDaysEntities(dao.getAdminDaysList());
	}
	
	@Override
	public AdminDays getAdminDays(Long adminDaysId) throws ApplicationException {
		AdminDays adminDays = null;
		List<AdminDays> adminDaysList = getAdminDaysList();
		for(AdminDays adminDay: adminDaysList){
			if(adminDay.getAdminDaysId() == adminDaysId){
				adminDays = adminDay;
				break;
			}
		}
		return adminDays;
	}
	
	@Override
	public AdminDays updateAdminDays(AdminDays adminDays) throws ApplicationException {
		try {
			dao.updateAdminDaysEntity(AdminDaysMapper.adminDaysEntityMapper(adminDays));
		} catch (ApplicationException e) {
			log.error("Error while updating AdminDays ", e);
			AdminDays errorAdminDays = new AdminDays();
			return errorAdminDays;			
		}
		return adminDays;
	}

	@Override
	public String getAssignedRole(String userId, String module)
			throws ApplicationException {
		return dao.getAssignedRole(userId, module);
		
	}
	
	public String getAssignedRoleByModuleID(String userId, String module)
			throws ApplicationException {
		return dao.getAssignedRoleByModuleID(userId, module);
		
	}
	
	
	public List<String> getAllActions(String roleName, String module)
			throws ApplicationException{
		return dao.getAllActions(roleName, module);
		
	}
	
	@Override
	public BannerAlertModel getBannerAlert() throws ApplicationException {
		BannerAlertModel bannerAlert= AdminDaysMapper.mapBannerAlertEntities(dao.getBannerAlert());
		return bannerAlert;
	}
	
	@Override
	public BannerAlertModel saveBannerAlertDetails(BannerAlertModel bannerDetails) throws ApplicationException {
		return UserMapper.bannerMapper(dao.saveBannerAlertDetails(AdminDaysMapper.mapBannerAlertModelToEntity(bannerDetails)));
	}
	
	public List<BannerAlertModel> getBannerList() throws ApplicationException {
		return UserMapper.bannerListMapper(dao.getBannerList());
	}
	
	@Override
	public BannerAlertModel findBannerById(Long alertId) throws ApplicationException {
		return UserMapper.bannerMapper(dao.findBannerById(alertId));
	}
	
}
