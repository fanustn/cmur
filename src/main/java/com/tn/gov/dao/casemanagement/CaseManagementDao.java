 package com.tn.gov.dao.casemanagement;

import java.util.List;
import java.util.Map;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.entity.CMNotificationEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.model.StateMaster;
import com.tn.gov.model.casemanagement.CMCodesInquiry;
import com.tn.gov.model.casemanagement.CMNotificationClaimHandler;
import com.tn.gov.model.casemanagement.CMNotificationInsurerClaim;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.model.casemanagement.CMNotificationSearchForm;
import com.tn.gov.model.casemanagement.CMNotificationWorkList;
import com.tn.gov.model.casemanagement.CMRegStatus;
import com.tn.gov.model.casemanagement.CMStatusOverride;
import com.tn.gov.model.casemanagement.Notifications;
import com.tn.gov.model.casemanagement.CMRegistration;
import com.tn.gov.entity.cm.CMThresholdEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.entity.cm.URNotificationDetailsEntity;
import com.tn.gov.entity.cm.URNotificationEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;

public interface CaseManagementDao {

	List<Notifications> getNotificationsEntity(Notifications notificationsEntity) throws ApplicationException;
	List<EmployerMasterEntity> getDoingBusinessAsByEmployerMasterEntity(String claimantSsn) throws ApplicationException;

	List<String> getCarrierNamesByCarrierMasterEntity(String carrierFein) throws ApplicationException;


	List<CMNotificationWorkList> getCMNotificationWorkListSearch(CMNotificationSearchForm cmNotificationSearchForm) throws ApplicationException;
	
	List<CMIndividualRegisterEntity> getCaseManagerNamesByIndividualRegisterEntity(String carrierFein) throws ApplicationException;
	List<CMRegistration> getCMRegistrationSearchEntity(CMRegistration request) throws ApplicationException;
	List<CMRegistration> getCMRegistrationDetails(String request) throws ApplicationException;
	List<CMRegistration> getCMRegistrationSave(CMRegistration request) throws ApplicationException;



	
	CMStatusOverride fetchCMPRegDetails() throws ApplicationException;
	void updateCMPRegStatus(CMRegStatus regStatus) throws ApplicationException;

	CMStatusOverride fetchCMARegDetails() throws ApplicationException;
	void updateCMARegStatus(CMRegStatus regStatus) throws ApplicationException;

	CMStatusOverride fetchURPRegDetails() throws ApplicationException;
	void updateURPRegStatus(CMRegStatus regStatus) throws ApplicationException;

	
	List<CMCodesInquiry> fetchCodesInquiry(CMCodesInquiry codesInq) throws ApplicationException;
	
	List<CMPrvrRegistrationEntity> fetchPrvrReg(CMPrvrRegistrationEntity request) throws ApplicationException;
	CMPrvrRegistrationEntity savePrvrReg(CMPrvrRegistrationEntity request) throws ApplicationException;

	CMNotificationWorkList saveOrUpdateCMNotification(CMNotificationWorkList cmNotificationWorkForm)throws ApplicationException;
	
	InjuryEntity createOrUpdateInjury(InjuryEntity injuryEntity) throws ApplicationException;
	
	ClaimantMasterEntity createOrUpdateClaimantMaster(ClaimantMasterEntity claimantMasterEntity) throws ApplicationException;
	
	void createOrUpdateCMNotificationEntity(CMNotificationEntity cmNotificationEntity) throws ApplicationException;

	void createOrUpdateCMIndividualRegisterEntity(CMIndividualRegisterEntity cmIndividualRegisterEntity) throws ApplicationException;
	
	void createOrUpdateCMPrvrRegistrationEntity(CMPrvrRegistrationEntity cmIndividualRegisterEntity) throws ApplicationException;
	
	void createOrUpdateCMAdditionalDetailsEntity(CMAdditionalDetailsEntity cmAdditionalDetailsEntity) throws ApplicationException;
	
	List<CMTreatingFacilityEntity> fetchTreatingFacility(CMTreatingFacilityEntity request) throws ApplicationException;
	
	CMTreatingFacilityEntity saveTreatingFacilit(CMTreatingFacilityEntity request) throws ApplicationException;
	
	List<CMMediCarePrvrEntity> fetchMediCarePrvr(CMMediCarePrvrEntity request) throws ApplicationException;
	
	CMMediCarePrvrEntity saveMediCarePrvr(CMMediCarePrvrEntity request) throws ApplicationException;

	Map<String, String> fetchSplCodeList() throws ApplicationException;
		
	void createOrUpdateURPrvrRegistrationEntity(URPrvrRegistrationHEntity urPrvrRegistrationEntity) throws ApplicationException;

	void createOrUpdateURNotificationEntity(URNotificationEntity urNotificationEntity,URNotificationDetailsEntity urNotificationDetailsEntity) throws ApplicationException;

	 List<CMPrvrRegistrationEntity> getCMProviderNameANdIds(Long cmNotificationId) throws ApplicationException;
	 
	 List<CMNotificationInsurerClaim> getInsurerCarrierDetails(String insurerClaimId) throws ApplicationException; 
	 List<CMNotificationClaimHandler> getClaimHandlerDetails(String insurerClaimId) throws ApplicationException;	
	 
	 List<CMThresholdEntity> getCMInstitutedReasonsDropdown(String insurerClaimId) throws ApplicationException;
	 List<CMThresholdEntity> getCMInstitutedReasonsByNoteId(String cmNoteId) throws ApplicationException;
	List<StateMasterEntity> getStateList()throws ApplicationException;

}
