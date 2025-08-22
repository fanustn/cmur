package com.tn.gov.service.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;

public interface CMClosureService {

	List<CMClosureWorkList> getSearchList(CMClosureMain claimsHistoryInquiry) throws ApplicationException;
	CMClosureWorkList saveOrUpdateCMClousure(CMClosureWorkList cmClosureWorkList) throws ApplicationException;
	CMClosureWorkList saveOrUpdateCMClousurePhysician(CMClosureWorkList cmClosureWorkList) throws ApplicationException;
	CMClosureWorkList saveOrUpdateCMClousureCaseManagement(CMClosureWorkList cmClosureWorkList) throws ApplicationException;
	CMClosureWorkList saveOrUpdateCMClousureDiagnosis(CMClosureWorkList cmClosureWorkList) throws ApplicationException;
	CMClosureWorkList saveOrUpdateCMClousureSaving(CMClosureWorkList cmClosureWorkList) throws ApplicationException;
	CMClosureWorkList saveOrUpdateCMClosureDetails(CMClosureWorkList cmClosureWorkList) throws ApplicationException;
	
	Long getNewSequencecmCloseHeaderEntity()  throws ApplicationException;

}
