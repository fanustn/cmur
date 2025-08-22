package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.NotificationTemplateEntity;
import com.tn.gov.entity.NotificationTransactionEntity;
import com.tn.gov.entity.TNCompStaticValueEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalWCSubType;
import com.tn.gov.model.ExternalWCType;
import com.tn.gov.model.FormType;
import com.tn.gov.model.NotificationTransaction;
import com.tn.gov.model.WCSubType;
import com.tn.gov.model.WCType;

public interface TNCompDao {

	List<NotificationTemplateEntity> getNotificationTemplateEntities() throws ApplicationException;
	NotificationTemplateEntity getNotificationTemplateEntityById(Long id) throws ApplicationException;
	NotificationTemplateEntity updateNotificationTemplateEntity(NotificationTemplateEntity template) throws ApplicationException;
	void createNotificationTransactionEntity(NotificationTransactionEntity notificationTransactionEntity,NotificationTransaction notificationTransaction) throws ApplicationException;
	List<TNCompStaticValueEntity> getTNCompStaticValueEntities() throws ApplicationException;
	List<FormType> getFormTypeList(String moduleName) throws ApplicationException;
	List<WCType> getWCTypeList(Long formTypeId) throws ApplicationException;
	List<WCSubType> getWCSubTypeList(Long wcTypeId) throws ApplicationException;
	List<WCSubType> getWCSubTypeListComplete()
			throws ApplicationException;
	List<ExternalWCSubType> getExternalWCSubTypeList(Long wcTypeId)
			throws ApplicationException;
	List<ExternalWCSubType> getExternalWCSubTypeListForUpload(Long wcTypeId)
			throws ApplicationException;
	List<ExternalWCSubType> getExternalWCSubTypeListForDownload()
			throws ApplicationException;
	List<ExternalWCType> getExternalWCTypeList(Long formTypeId)
			throws ApplicationException;
	List<ExternalWCType> getExternalWCTypeListForUpload(Long formTypeId)
			throws ApplicationException;
	List<ExternalWCType> getExternalWCTypeListForDownload()
			throws ApplicationException;

}
