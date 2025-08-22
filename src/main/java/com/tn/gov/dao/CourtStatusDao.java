package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.CourtStatusEntity;
import com.tn.gov.exception.ApplicationException;

public interface CourtStatusDao {
	
	List<CourtStatusEntity> getCourtStatusList() throws ApplicationException;	

}
