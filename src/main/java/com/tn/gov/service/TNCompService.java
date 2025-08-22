package com.tn.gov.service;

import java.sql.SQLException;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ExternalWCSubType;
import com.tn.gov.model.ExternalWCType;
import com.tn.gov.model.FormType;
import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.NotificationTransaction;
import com.tn.gov.model.Status;
import com.tn.gov.model.TNCompStaticValue;
import com.tn.gov.model.WCSubType;
import com.tn.gov.model.WCType;

public interface TNCompService {
	
	List<NotificationTemplate> getNotificationTemplates() throws ApplicationException;
	void createNotificationTransaction(NotificationTransaction notificationTransaction)throws ApplicationException, SerialException, SQLException;
	List<TNCompStaticValue> getWCTypeStaticValues() throws ApplicationException;
	List<TNCompStaticValue> getWCSubTypeStaticValues() throws ApplicationException;
	List<Status> getStatusList() throws ApplicationException;
	void updateClaimStatus(Claim Claim) throws ApplicationException;
	 List<FormType> getFormTypeList(String moduleName) throws ApplicationException;
	 List<WCType> getWCTypeList(Long formTypeId)
				throws ApplicationException;
	 List<WCSubType> getWCSubTypeList(Long wcTypeId) throws ApplicationException;
	void updateClaimAppealSubmittedDate(Claim claim)
			throws ApplicationException;
	List<WCSubType> getWCSubTypeListComplete()
			throws ApplicationException;
	List<ExternalWCSubType> getExternalWCSubTypeListForUpload(Long wcTypeId)
			throws ApplicationException;
	List<ExternalWCType> getExternalWCTypeList(Long formTypeId)
			throws ApplicationException;
	List<ExternalWCSubType> getExternalWCSubTypeListForDownload()
			throws ApplicationException;
	List<ExternalWCType> getExternalWCTypeListForUpload(Long formTypeId)
			throws ApplicationException;
	List<ExternalWCType> getExternalWCTypeListForDownload()
			throws ApplicationException;

}
