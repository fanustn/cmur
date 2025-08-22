package com.tn.gov.dao.most;


import java.util.List;

import com.tn.gov.entity.AttorneyMasterEntity;
import com.tn.gov.entity.BRTAsgnToSpecialistEntity;
import com.tn.gov.entity.BRTRFATransEntity;
import com.tn.gov.entity.BRTRSATransEntity;
import com.tn.gov.entity.EmployeeEntity;
import com.tn.gov.entity.EmployerEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.NotificationTemplateEntity;
import com.tn.gov.entity.OmbudsmanEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.TPAEntity;
import com.tn.gov.entity.most.AdjusterEntity;
import com.tn.gov.entity.most.AllReqWorklistKeysEntity;
import com.tn.gov.entity.most.AnnotationsEntity;
import com.tn.gov.entity.most.AreaOfficeMasterEntity;
import com.tn.gov.entity.most.FormsEventSummaryEntity;
import com.tn.gov.entity.most.StaffMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.User;
import com.tn.gov.model.coverage.CoverageEnquiryDetails;
import com.tn.gov.model.coverage.CoveragePolicyEnquiry;
import com.tn.gov.model.most.WorklistFormEntry;

public interface WorklistFormEntryDao {

	AllReqWorklistKeysEntity getWorklistKeysById(Long requestId) throws ApplicationException;
	AllReqWorklistKeysEntity getWorklistKeysBySSN(Long requestId) throws ApplicationException;
	AnnotationsEntity getAnnotationByRequestId(Long requestId) throws ApplicationException;
	AllReqWorklistKeysEntity createOrUpdateWorklistKKeys(AllReqWorklistKeysEntity worklistKeysEntity)
			throws ApplicationException;
	AnnotationsEntity createOrUpdateAnnotations(AnnotationsEntity annotationsEntity) throws ApplicationException;
	List<StatusDescriptionMasterEntity> getApplicationStatusList(String columnName) throws ApplicationException;
	List<AnnotationsEntity> getAnnotationsList(Long requestId) throws ApplicationException;
	List<FormsEventSummaryEntity> getSummaryEventList(Long requestId) throws ApplicationException;
	BRTRFATransEntity getRFAEntryByRfaID(Long rfaId) throws ApplicationException;
	BRTRFATransEntity getRFAEntryByClaimTranNbr(Long claimTranNbr) throws ApplicationException;
	AttorneyMasterEntity getClaimantAttorneyById(Long attyId) throws ApplicationException;
	BRTRFATransEntity createOrUpdateRFATrans(BRTRFATransEntity brtRFATransEntity) throws ApplicationException;
	FormsEventSummaryEntity createEventSummary(FormsEventSummaryEntity eventSummaryEntity) throws ApplicationException;
	List<WorklistFormEntry> getRequestWorklist(String userId) throws ApplicationException;
	List<User> getMediatorList() throws ApplicationException;
	List<NotificationTemplateEntity> getMostNotificationTemplateList() throws ApplicationException;
	
	BRTAsgnToSpecialistEntity getAssignedSpecialistByRFA(Long rfaId) throws ApplicationException;
	BRTAsgnToSpecialistEntity createOrUpdateAssgnSpecialist(BRTAsgnToSpecialistEntity brtAsgnToSpecialistEntity)
			throws ApplicationException;
	List<StatusDescriptionMasterEntity> getServiceByList(String columnName, String tableName)
			throws ApplicationException;
	EmployeeEntity getEmployeeEntityBySSN(WorklistFormEntry worklistFormEntry) throws ApplicationException;
	EmployeeEntity getEmployeeEntityByName(WorklistFormEntry worklistFormEntry) throws ApplicationException;
	CoverageEnquiryDetails getCoverageDetails(CoveragePolicyEnquiry coveragePolicy) throws ApplicationException;
	BRTRSATransEntity createOrUpdateRSATrans(BRTRSATransEntity brtRSATransEntity) throws ApplicationException;
	BRTRSATransEntity getRSAEntryByClaimTranNbr(Long claimTranNbr) throws ApplicationException;
	BRTRSATransEntity getRSAEntryByRsaID(Long rsaId) throws ApplicationException;
	List<StaffMasterEntity> getSpecialistList() throws ApplicationException;
	InjuryEntity createOrUpdateInjury(InjuryEntity injuryEntity) throws ApplicationException;
	List<WorklistFormEntry> getRequestListByWorklist(String assignedWorklist) throws ApplicationException;
	List<WorklistFormEntry> getRequestListByStatus(Long statusOpenClosed) throws ApplicationException;
	List<EmployerEntity> getEmployerListByName(String employerName) throws ApplicationException;
	List<EmployerEntity> getEmployerMasterListByName(String employerName) throws ApplicationException;
	EmployerEntity getEmployerById(Long employerId) throws ApplicationException;
	List<StatusDescriptionMasterEntity> getApplicationStatusList2(String columnName) throws ApplicationException;
	List<AreaOfficeMasterEntity> getAreaOfficeList() throws ApplicationException;
	List<OmbudsmanEntity> getOmbudsmanList() throws ApplicationException;
	List<TPAEntity> getTPAList() throws ApplicationException;
	TPAEntity getTPAById(Long tpaId) throws ApplicationException;
	TPAEntity saveOrUpdateTPA(TPAEntity tpaEntity) throws ApplicationException;
	AdjusterEntity getAdjusterById(Long adjId) throws ApplicationException;
	AdjusterEntity saveOrUpdateAdjuster(AdjusterEntity adjusterEntity) throws ApplicationException;
	
	
}
