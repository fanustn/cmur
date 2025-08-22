package com.tn.gov.dao.casemanagement;

import com.tn.gov.entity.cm.CmClosureD4Entity;
import com.tn.gov.exception.ApplicationException;

public interface CMClosureD4Dao {
	CmClosureD4Entity createOrUpdateClosurePhysician(CmClosureD4Entity cmClosureD4Entity) throws ApplicationException;

}