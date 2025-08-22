package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;

import com.tn.gov.entity.NotificationTemplateEntity;
import com.tn.gov.model.NotificationTemplate;

public class NotificationTemplateMapper {
	
	public static List<NotificationTemplate> mapNotificationTemplaeEntities(List<NotificationTemplateEntity> entities) {
		List<NotificationTemplate> notificationTemplates = new ArrayList<NotificationTemplate>();
		for (NotificationTemplateEntity entity : entities) {
			notificationTemplates.add(mapNotificationTemplateEntity(entity));
		}
		return notificationTemplates;
	}

	public static NotificationTemplate mapNotificationTemplateEntity(NotificationTemplateEntity entity) {
		NotificationTemplate notificationTemplate = new NotificationTemplate();
		notificationTemplate.setNoteTemplateId(entity.getNoteTemplateId());
		notificationTemplate.setNoteTemplateName(entity.getNoteTemplateName());
		notificationTemplate.setHeader(entity.getHeader());
		notificationTemplate.setContent(entity.getContent());
		notificationTemplate.setFooter(entity.getFooter());
		notificationTemplate.setNoteTemplateType(entity.getNoteTemplateType());
		notificationTemplate.setCreateBy(entity.getCreateBy());
		notificationTemplate.setCreateDate(entity.getCreateDate());
		notificationTemplate.setLastUpdateBy(entity.getLastUpdateBy());
		notificationTemplate.setLastUpdateDate(entity.getLastUpdateDate());
		notificationTemplate.setSubject(entity.getSubject());
		return notificationTemplate;
	}
	
	public static NotificationTemplateEntity mapNotificationTemplate(NotificationTemplate entity) {
		NotificationTemplateEntity notificationTemplateentity = new NotificationTemplateEntity();
		notificationTemplateentity.setNoteTemplateId(entity.getNoteTemplateId());
		notificationTemplateentity.setNoteTemplateName(entity.getNoteTemplateName());
		notificationTemplateentity.setHeader(entity.getHeader());
		notificationTemplateentity.setContent(entity.getContent());
		notificationTemplateentity.setFooter(entity.getFooter());
		notificationTemplateentity.setNoteTemplateType(entity.getNoteTemplateType());
		notificationTemplateentity.setCreateBy(entity.getCreateBy());
		notificationTemplateentity.setCreateDate(entity.getCreateDate());
		notificationTemplateentity.setLastUpdateBy(entity.getLastUpdateBy());
		notificationTemplateentity.setLastUpdateDate(entity.getLastUpdateDate());
		notificationTemplateentity.setSubject(entity.getSubject());
		return notificationTemplateentity;
	}


}
