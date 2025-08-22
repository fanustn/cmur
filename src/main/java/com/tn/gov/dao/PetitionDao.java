package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.PetitionEntity;
import com.tn.gov.exception.ApplicationException;

public interface PetitionDao {
	
	List<PetitionEntity> getPetitionList() throws ApplicationException;	

}
