package com.tn.gov.dao.casemanagement;

import com.tn.gov.entity.cm.CmClosureD1Entity;
import com.tn.gov.exception.ApplicationException;

public interface CMClosureD1Dao {
	CmClosureD1Entity createOrUpdateClosureDignosis(CmClosureD1Entity cmClosureD1Entity) throws ApplicationException;

}