package com.tn.gov.dao.casemanagement;

import com.tn.gov.entity.cm.CmClosureD6Entity;
import com.tn.gov.exception.ApplicationException;

public interface CMClosureD6Dao {
	CmClosureD6Entity createOrUpdateCaseManagement(CmClosureD6Entity cmClosureD6Entity) throws ApplicationException;

}