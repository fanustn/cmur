package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.OmbudsmanEntity;
import com.tn.gov.entity.SIFAttorneyEntity;
import com.tn.gov.exception.ApplicationException;

public interface SIFAttorneyDao {

	
	List<SIFAttorneyEntity> getSIFAttorneyList() throws ApplicationException;

	List<OmbudsmanEntity> getOmbudsmanList() throws ApplicationException;	
}
