package com.tn.gov.dao.casemanagement;

import com.tn.gov.entity.cm.CmClosureD3Entity;
import com.tn.gov.entity.cm.CmClosureD6Entity;
import com.tn.gov.exception.ApplicationException;

public interface CMClosureD3Dao {
	CmClosureD3Entity createOrUpdateCmClosureSaving(CmClosureD3Entity cmClosureD3Entity) throws ApplicationException;

}