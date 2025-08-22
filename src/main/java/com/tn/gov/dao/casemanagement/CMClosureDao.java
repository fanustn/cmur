package com.tn.gov.dao.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;

public interface CMClosureDao {

	List<CMClosureWorkList> getSearchList(CMClosureMain cmClosureMain) throws ApplicationException;
}
