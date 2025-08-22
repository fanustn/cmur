package com.tn.gov.service.casemanagement;

import java.util.List;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.StatusDescriptionMaster;
import com.tn.gov.model.casemanagement.CMExtUserDocUpload;
import com.tn.gov.model.casemanagement.CMURDocketAccess;

public interface ExtUserCmurPortalService {

	ExternalUser saveCmaRegst(ExternalUser cmurExtUser) throws ApplicationException;

	ExternalUser saveUrpRegst(ExternalUser cmurExtUser) throws ApplicationException;

	ExternalUser saveCmpRegst(ExternalUser cmurExtUser) throws ApplicationException;

	List<CMURDocketAccess> fetchRequestDocketAccessList(String cmURInd)  throws ApplicationException;

	CMURDocketAccess fetchRequestDocketAccess(Long requestId) throws ApplicationException;

	ExternalUserRequestDocketAccessEntity saveRequestDocketAccess(ExternalUserRequestDocketAccessEntity request) throws ApplicationException;

	public String uploadRegistration(ExternalUser cmurExtUser) throws ApplicationException;

	List<StatusDescriptionMaster> getDocTypeList(String columnName, String tableName) throws ApplicationException;

	CMExtUserDocUpload getNewCmDocUpload() throws ApplicationException;

	String uploadCMDocuments(CMExtUserDocUpload cMExtUserDocUpload) throws ApplicationException;

	CMPrvrRegistrationEntity getNewPvdrRgst() throws ApplicationException;
	

}
