package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.NotificationTransaction;

public interface CourtDao {
	List<NotificationTransaction> getNotificationList(String claimId) throws ApplicationException;	
}
