package com.tn.gov.dao.casemanagement;

import com.tn.gov.entity.CMCloseHeaderEntity;
import com.tn.gov.exception.ApplicationException;

public interface CMClosureHeaderDao {
	CMCloseHeaderEntity createOrUpdateClosureHeader(CMCloseHeaderEntity cmCloseHeaderEntity) throws ApplicationException;

}