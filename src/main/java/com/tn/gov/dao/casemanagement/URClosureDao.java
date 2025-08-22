package com.tn.gov.dao.casemanagement;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.URClosureDetails;
import com.tn.gov.model.casemanagement.URClosureMain;
import com.tn.gov.model.casemanagement.URClosureWorkList;

public interface URClosureDao {

	List<URClosureWorkList> getSearchList(URClosureMain urClosureMain) throws ApplicationException;
	URClosureDetails  getCaseManagementClosureDetails(URClosureMain urClosureMain)throws ApplicationException;
	
	URClosureWorkList  getURClosureUtilizationReview(URClosureMain urClosureMain)throws ApplicationException;
     URClosureWorkList getURClosureConcurrentReview(URClosureMain urClosureMain) throws ApplicationException;
     URClosureWorkList getURClosurePreAdmissionReview(URClosureMain urClosureMain) throws ApplicationException;
     URClosureWorkList getURClosureRetrospectiveReview(URClosureMain urClosureMain) throws ApplicationException;
	URClosureWorkList getURClosureChiropracticReview(URClosureMain urClosureMain) throws ApplicationException;
	URClosureWorkList getURClosurePhysicalTheraphyReview(URClosureMain urClosureMain) throws ApplicationException;
	URClosureWorkList getURClosureTreatments(URClosureMain urClosureMain)throws ApplicationException;
}
