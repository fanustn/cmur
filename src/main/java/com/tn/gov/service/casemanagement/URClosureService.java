package com.tn.gov.service.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.URClosureDetails;
import com.tn.gov.model.casemanagement.URClosureMain;
import com.tn.gov.model.casemanagement.URClosureWorkList;

public interface URClosureService {

	List<URClosureWorkList> getSearchList(URClosureMain claimsHistoryInquiry) throws ApplicationException;
	URClosureDetails getCaseManagementClosureDetails(URClosureMain claimsHistoryInquiry) throws ApplicationException;
	URClosureWorkList getURClosureUtilizationReview(URClosureMain claimsHistoryInquiry) throws ApplicationException;
	
    URClosureWorkList getURClosureConcurrentReview(URClosureMain urClosureMain) throws ApplicationException;
    URClosureWorkList getURClosurePreAdmissionReview(URClosureMain urClosureMain) throws ApplicationException;
    URClosureWorkList getURClosureRetrospectiveReview(URClosureMain urClosureMain) throws ApplicationException;
	URClosureWorkList getURClosureChiropracticReview(URClosureMain urClosureMain) throws ApplicationException;
	URClosureWorkList getURClosurePhysicalTheraphyReview(URClosureMain urClosureMain) throws ApplicationException;

	URClosureWorkList getURClosureTreatments(URClosureMain urClosureMain) throws ApplicationException;
	
	URClosureWorkList saveOrUpdateUrUtilizationReview(URClosureWorkList urClosureWorkList) throws ApplicationException;
	URClosureWorkList saveOrUpdatePreAdmissionReview(URClosureWorkList urClosureWorkList)  throws ApplicationException;
	URClosureWorkList saveOrUpdateConcurentDEntityReview(URClosureWorkList urClosureWorkList) throws ApplicationException;
	URClosureWorkList saveOrUpdateRetrospectiveDEntityReview(URClosureWorkList urClosureWorkList) throws ApplicationException;
	URClosureWorkList saveOrUpdateChiroDEntityReview(URClosureWorkList urClosureWorkList) throws ApplicationException;
	URClosureWorkList saveOrUpdatePhysicianDEntityReview(URClosureWorkList urClosureWorkList) throws ApplicationException;
	URClosureWorkList saveOrUpdateTreatmentEntityReview(URClosureWorkList urClosureWorkList) throws ApplicationException;
	
	
	

	
	URClosureWorkList saveOrUpdateURClousure(URClosureWorkList urClosureWorkList) throws ApplicationException;


}


