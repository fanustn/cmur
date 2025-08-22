package com.tn.gov.dao.casemanagement;

import com.tn.gov.entity.cm.CmClosureD2Entity;
import com.tn.gov.exception.ApplicationException;

public interface CMClosureD2Dao {
	CmClosureD2Entity createOrUpdateClosureDignosis(CmClosureD2Entity cmClosureD2Entity) throws ApplicationException;

}