package com.tn.gov.service.casemanagement;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.dao.casemanagement.CaseManagementDao;
import com.tn.gov.dao.casemanagement.ExtUserCmurDao;
import com.tn.gov.dao.most.WorklistFormEntryDao;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.mapper.EmployerMasterMapper;
import com.tn.gov.mapper.casemanagement.ExternalUserCmurMapper;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ScheduleNotification;
import com.tn.gov.model.StatusDescriptionMaster;
import com.tn.gov.model.casemanagement.CMExtUserDocUpload;
import com.tn.gov.model.casemanagement.CMURDocketAccess;
import com.tn.gov.model.most.Settlement;
import com.tn.gov.service.ClaimsService;

@Service("ExtUserCmurPortalService")
@Transactional
public class ExtUserCmurPortalServiceImpl implements ExtUserCmurPortalService {
	
	/*
	 * @Autowired private CaseManagementDao caseManagementDao;
	 * 
	 * @Autowired private ExtUserCmurDao extUserCmurDao;
	 * 
	 * @Autowired private ClaimsService claimsService;
	 * 
	 * @Autowired private WorklistFormEntryDao worklistFormEntryDao;
	 */
	
	private final CaseManagementDao caseManagementDao;
	private final ExtUserCmurDao extUserCmurDao;
	private final ClaimsService claimsService;
	private final WorklistFormEntryDao worklistFormEntryDao;
	
	public ExtUserCmurPortalServiceImpl (CaseManagementDao caseManagementDao, ExtUserCmurDao extUserCmurDao,
			ClaimsService claimsService, WorklistFormEntryDao worklistFormEntryDao) {
		this.caseManagementDao = caseManagementDao;
		this.extUserCmurDao = extUserCmurDao;
		this.claimsService = claimsService;
		this.worklistFormEntryDao = worklistFormEntryDao;
	}
	
	@Override
	public CMPrvrRegistrationEntity getNewPvdrRgst() throws ApplicationException {		
		return new CMPrvrRegistrationEntity();
	}
	
	@Override
	public ExternalUser saveCmaRegst(ExternalUser cmurExtUser) throws ApplicationException {	
		if (cmurExtUser.getCurrCMProvCoRegNo() == null || cmurExtUser.getCurrCMProvCoRegNo().contentEquals("")) {
			throw new ApplicationException("ExtUserCmurPortalServiceImpl::saveCmaRegst => CM Provider Company Id is missing: ");
		}
		extUserCmurDao.createOrUpdateCMIndividualRegisterEntity(ExternalUserCmurMapper.cmaRegstEntityMapper(cmurExtUser)); 
		return cmurExtUser;
	}
	
	@Override
	public ExternalUser saveUrpRegst(ExternalUser cmurExtUser) throws ApplicationException { 
		extUserCmurDao.createOrUpdateURPrvrRegistrationEntity(ExternalUserCmurMapper.urpRegstEntityMapper(cmurExtUser));	 
		return cmurExtUser;
	}

	@Override
	public ExternalUser saveCmpRegst(ExternalUser cmurExtUser) throws ApplicationException {
		extUserCmurDao.createOrUpdatePrvrRegstrationEntity(ExternalUserCmurMapper.cmpRegstEntityMapper(cmurExtUser));
		return cmurExtUser;
	}
	
	@Override
	public List<CMURDocketAccess> fetchRequestDocketAccessList(String cmURInd) throws ApplicationException {
		return extUserCmurDao.fetchRequestDocketAccessList(cmURInd);
	}

	@Override
	public CMURDocketAccess fetchRequestDocketAccess(Long requestId) throws ApplicationException {
		return extUserCmurDao.fetchRequestDocketAccess(requestId);
	}

	@Override
	public ExternalUserRequestDocketAccessEntity saveRequestDocketAccess(ExternalUserRequestDocketAccessEntity request) throws ApplicationException {
		return extUserCmurDao.saveRequestDocketAccess(request);
	}
	
	@Override
	public String uploadRegistration(ExternalUser cmurExtUser) throws ApplicationException {	
		String result = claimsService.uploadExtUserRegistration(cmurExtUser);		
		    return result;
	}
	
	@Override
	public String uploadCMDocuments(CMExtUserDocUpload cMExtUserDocUpload) throws ApplicationException {	
		//String result = claimsService.uploadCMDocuments(cMExtUserDocUpload);		
		   // return result;
		return "finish this";
	}
	
	@Override
	public List<StatusDescriptionMaster> getDocTypeList(String columnName, String tableName) throws ApplicationException {
		List<StatusDescriptionMaster> statusDescriptionMasterList = EmployerMasterMapper.statusDescriptionMasterListMapper(worklistFormEntryDao.getServiceByList(columnName, tableName));
		return statusDescriptionMasterList;
	}
	
	@Override
	public CMExtUserDocUpload getNewCmDocUpload() throws ApplicationException {		
		return new CMExtUserDocUpload();
	}
	
}
