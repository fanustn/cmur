package com.tn.gov.service.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMURNotificationMain;
import com.tn.gov.model.casemanagement.CMURNotificationWorkList;

public interface CMURNotificationService {
	
	List<CMURNotificationWorkList> getCMURNotificationSearchList(CMURNotificationMain cmurNotification) throws ApplicationException;
	CMURNotificationWorkList saveOrUpdateURNotification(CMURNotificationWorkList cmurNotificationWorkList) throws ApplicationException;;
	CMURNotificationWorkList saveOrUpdateCMURProviderInformation(CMURNotificationWorkList cmurNotificationWorkList)  throws ApplicationException;
}
