package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.ActionEntity;
import com.tn.gov.entity.RoleEntity;
import com.tn.gov.model.Action;
import com.tn.gov.model.Role;

public class RoleActionMapper {
	private static DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
	private static final Logger log = LogManager.getLogger(RoleActionMapper.class);

	public static Role mapRoleEntityToRole(RoleEntity roleEntity) {
		Role role = new Role();
		role.setRoleId(roleEntity.getRoleId());
		role.setModuleId(roleEntity.getModuleId());
		role.setRoleName(roleEntity.getRoleName());
		role.setCreateBy(roleEntity.getCreateBy());
		role.setLastUpdateBy(roleEntity.getLastUpdateBy());
		if (roleEntity.getCreateDate() != null) {
			role.setCreateDate(format.format(roleEntity.getCreateDate()));
		}
		if (roleEntity.getLastUpdateDate() != null) {
			role.setLastUpdateDate(format.format(roleEntity.getLastUpdateDate()));
		}
		return role;
	}

	public static List<Role> mapRoleList(List<RoleEntity> list) {
		List<Role> roles = new ArrayList<Role>();
		for (RoleEntity roleEntity : list) {
			roles.add(mapRoleEntityToRole(roleEntity));
		}
		return roles;
	}

	public static Action mapActionEntityToAction(ActionEntity actionEntity, Long roleId) {
		Action action = new Action();
		action.setActionId(actionEntity.getActionId());
		action.setActionName(actionEntity.getActionName());
		action.setModuleId(actionEntity.getModuleId());
		action.setSelected(roleId != null);
		action.setCreateBy(actionEntity.getCreateBy());
		action.setLastUpdateBy(actionEntity.getLastUpdateBy());
		if (actionEntity.getCreateDate() != null) {
			action.setCreateDate(format.format(actionEntity.getCreateDate()));
		}
		if (actionEntity.getLastUpdateDate() != null) {
			action.setLastUpdateDate(format.format(actionEntity.getLastUpdateDate()));
		}
		return action;
	}

	public static List<Action> mapActionList(List<ActionEntity> actionList, Long roleId) {
		List<Action> list = new ArrayList<Action>();
		for (ActionEntity actionEntity : actionList) {
			list.add(mapActionEntityToAction(actionEntity, roleId));
		}
		return list;
	}
	
	public static List<Action> mapActionEntitytoModel(List<ActionEntity> actionListEntity) {
		List<Action> actionList = new ArrayList<Action>();
		for(ActionEntity entity: actionListEntity) {
			actionList.add(mapActionEntityToAction(entity));
		}
		return actionList;
	}
	public static Action mapActionEntityToAction(ActionEntity entity) {
		Action action = new Action();
		BeanUtils.copyProperties(entity, action);
		return action;
	}
	

	public static RoleEntity mapRoleToEntity(Role role) {
		RoleEntity entity = new RoleEntity();
		entity.setRoleId(role.getRoleId());
		entity.setModuleId(role.getModuleId());
		entity.setRoleName(role.getRoleName());
		entity.setCreateBy(role.getCreateBy());
		entity.setLastUpdateBy(role.getLastUpdateBy());
		try {
			if (StringUtils.isNotBlank((role.getCreateDate()))) {
				entity.setCreateDate(format.parse(role.getCreateDate()));
			}
			if (StringUtils.isNotBlank((role.getLastUpdateDate()))) {
				entity.setLastUpdateDate(format.parse(role.getLastUpdateDate()));
			}
		} catch (ParseException e) {
			log.error("Unable to parse action date: " + e);
		}
		return entity;
	}

	public static ActionEntity mapActionToEntity(Action action) {
		ActionEntity entity = new ActionEntity();
		entity.setActionId(action.getActionId());
		entity.setActionName(action.getActionName());
		entity.setModuleId(action.getModuleId());
		entity.setCreateBy(action.getCreateBy());
		entity.setLastUpdateBy(action.getLastUpdateBy());
		try {
			if (StringUtils.isNotBlank((action.getCreateDate()))) {
				entity.setCreateDate(format.parse(action.getCreateDate()));
			}
			if (StringUtils.isNotBlank((action.getLastUpdateDate()))) {
				entity.setLastUpdateDate(format.parse(action.getLastUpdateDate()));
			}
		} catch (ParseException e) {
			log.error("Unable to parse action date: " + e);
		}
		return entity;
	}

}
