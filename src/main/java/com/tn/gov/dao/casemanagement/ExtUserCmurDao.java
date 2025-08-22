 package com.tn.gov.dao.casemanagement;

import java.util.List;

import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.ExtUserRqstCmurAccessMstrEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMURDocketAccess;

public interface ExtUserCmurDao {

	List<CMURDocketAccess> fetchRequestDocketAccessList(String cmURInd) throws ApplicationException;
	CMURDocketAccess fetchRequestDocketAccess(Long requestId) throws ApplicationException;
	ExternalUserRequestDocketAccessEntity saveRequestDocketAccess(ExternalUserRequestDocketAccessEntity request) throws ApplicationException;
	CMIndividualRegisterEntity createOrUpdateCMIndividualRegisterEntity(
			CMIndividualRegisterEntity cMIndividualRegisterEntity) throws ApplicationException;
	CMPrvrRegistrationEntity createOrUpdatePrvrRegstrationEntity(CMPrvrRegistrationEntity cMPrvrRegistrationEntity)
			throws ApplicationException;
	URPrvrRegistrationHEntity createOrUpdateURPrvrRegistrationEntity(
			URPrvrRegistrationHEntity uRPrvrRegistrationHEntity) throws ApplicationException;
	void createOrUpdateCmurAccess(ExtUserRqstCmurAccessMstrEntity userReqEntity) throws ApplicationException;
	
}
