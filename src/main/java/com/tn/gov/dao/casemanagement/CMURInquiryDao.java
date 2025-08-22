package com.tn.gov.dao.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;
import com.tn.gov.model.casemanagement.CMURInquiryMain;

public interface CMURInquiryDao {

	List<CMClosureWorkList> getSearchList(CMClosureMain cmClosureMain) throws ApplicationException;

	List<CMURInquiryMain> getCMURInquirySearchList(CMURInquiryMain cmurInquiry) throws ApplicationException;
	
}
