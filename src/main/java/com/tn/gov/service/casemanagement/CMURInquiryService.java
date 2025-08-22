package com.tn.gov.service.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;
import com.tn.gov.model.casemanagement.CMURInquiryMain;

public interface CMURInquiryService {

	List<CMURInquiryMain> getCMURInquirySearchList(CMURInquiryMain cmurInquiry) throws ApplicationException;

	List<CMClosureWorkList> getSearchList(CMClosureMain cmClosureMain) throws ApplicationException;
		
}

