package com.tn.gov.dao.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMURNotificationMain;
import com.tn.gov.model.casemanagement.CMURNotificationWorkList;

public interface CMURNotificationDao {

	List<CMURNotificationWorkList> getCMURNotificationSearchList(CMURNotificationMain cmrNotificationMain) throws ApplicationException;
	void saveOrUpdateURNotification(CMURNotificationWorkList cmURNotificationWorkList) throws ApplicationException;
	
}
