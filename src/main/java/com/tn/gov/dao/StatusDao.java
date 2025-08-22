package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.StatusEntity;
import com.tn.gov.exception.ApplicationException;

public interface StatusDao {

	
	List<StatusEntity> getStatusList() throws ApplicationException;	
}
