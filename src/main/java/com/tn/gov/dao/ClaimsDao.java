package com.tn.gov.dao;

import java.util.Date;
import java.util.List;

import com.tn.gov.entity.AttachmentEntity;
import com.tn.gov.entity.AttorneyEntity;
import com.tn.gov.entity.ClaimEmployerEntity;
import com.tn.gov.entity.ClaimEntity;
import com.tn.gov.entity.ClaimInjuryEntity;
import com.tn.gov.entity.ClaimSummaryEntity;
import com.tn.gov.entity.DCNAIEntity;
import com.tn.gov.entity.DCNEntity;
import com.tn.gov.entity.EmployeeEntity;
import com.tn.gov.entity.EmployerEntity;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.InsuranceEntity;
import com.tn.gov.entity.PartyAdditionalIssuesDatesEntity;
import com.tn.gov.entity.PartyAdditionalIssuesInclusionEntity;
import com.tn.gov.entity.TPAEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.AdvanceSearch;
import com.tn.gov.model.Attachment;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ClaimEmployer;
import com.tn.gov.model.ClaimEmployerDetail;
import com.tn.gov.model.ClaimInjury;
import com.tn.gov.model.ExternalUser;

public interface ClaimsDao {
	List<Claim> getClaimsList(String status) throws ApplicationException;	
	List<Claim> getAllClaimsList(String userId, String module, String statusType) throws ApplicationException;
	List<Claim> getAllUpcomingClaimsList() throws ApplicationException;
	ClaimEntity createOrUpdateClaim(ClaimEntity claimEntity) throws ApplicationException;
	EmployeeEntity createOrUpdateEmployee(EmployeeEntity employeeEntity) throws ApplicationException;
	ClaimInjuryEntity createOrUpdateClaimInjury(ClaimInjuryEntity claimInjuryEntity) throws ApplicationException;
	EmployerEntity createOrUpdateEmployer(EmployerEntity employerEntity) throws ApplicationException;
	AttorneyEntity createOrUpdateAttorney(AttorneyEntity attorneyEntity) throws ApplicationException;
	InsuranceEntity createOrUpdateInsurance(InsuranceEntity insuranceEntity) throws ApplicationException;
	TPAEntity createOrUpdateTPA(TPAEntity tpaEntity) throws ApplicationException;
	ClaimEntity getClaim(String claimId) throws ApplicationException;
	List<ClaimInjuryEntity> getClaimInjuries(String claimId) throws ApplicationException;
	List<ClaimEmployerEntity> getClaimEmployers(String claimId) throws ApplicationException;
	EmployeeEntity getEmployee(Long employeeId) throws ApplicationException;
	EmployerEntity getEmployer(String employerId) throws ApplicationException;
	EmployerEntity getEmployer(ClaimEmployerDetail claimemployerDetail) throws ApplicationException;
	ClaimEmployerDetail getClaimEmployerDetail(ClaimEmployerDetail claimemployerDetail) throws ApplicationException;
	AttorneyEntity getAttorney(ClaimEmployerDetail claimemployerDetail) throws ApplicationException;
	AttorneyEntity getAttorney(Long attorneyId) throws ApplicationException;
	InsuranceEntity getInsurance(String insuranceId) throws ApplicationException;
	InsuranceEntity getInsurance(ClaimEmployerDetail claimemployerDetail) throws ApplicationException;
	
	TPAEntity getTPA(ClaimEmployerDetail claimemployerDetail) throws ApplicationException;
	Long removeClaimInjury(Long claimInjuryId) throws ApplicationException;		

	DCNEntity createDCN(DCNEntity entity, Long claimId) throws ApplicationException;	
	DCNAIEntity createDCNAI(DCNAIEntity entity, Long dcnId) throws ApplicationException;
	void updateDCN(DCNEntity entity) throws ApplicationException;	
	void updateDCNAI(DCNAIEntity entity) throws ApplicationException;

	DCNEntity getDCNByClaimId(Long claimId) throws ApplicationException;
	DCNAIEntity getDCNAIByClaimId(Long claimId) throws ApplicationException;
	List<AttachmentEntity> getAttachmentsList(Long claimId) throws ApplicationException;
	AttachmentEntity createAttachment(Attachment attachment) throws ApplicationException;
	
	List<String> getAllAttorneysBPR() throws ApplicationException;
	AttorneyEntity getAttorneyByBPR(String bpr) throws ApplicationException;
	List<String> getAllInsuranceFein() throws ApplicationException;
	List<String> getAllEmployersFein() throws ApplicationException;
	List<Claim> getClaimsListForUser(String userId, String status, String statusType) throws ApplicationException;
	List<ClaimEmployerDetail> getClaimEmployerDetails(String claimId) throws ApplicationException;
	List<ClaimEmployer> loadInjuryDetail(List<ClaimInjury> claimInjuries) throws ApplicationException;
	void saveClaimInjuryDetails(String claimId, Long employeeId, Long rfaId, List<ClaimEmployerEntity> claimEmployerEntities) throws Exception;
	void saveClaimInjuryDetail(ClaimEmployerEntity claimEmployerEntity) throws ApplicationException;
	List<ClaimEmployerDetail> getClaimEmployerDetailsForReport(String claimId)
			throws ApplicationException;
	Long removeEmployerDetails(Long rfaId)
			throws ApplicationException;
	
	PartyAdditionalIssuesInclusionEntity createDCNAIParty(PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntity, Long dcnAIId) throws ApplicationException;
	void updateDCNAIParty(PartyAdditionalIssuesInclusionEntity entity) throws ApplicationException;
	List<PartyAdditionalIssuesInclusionEntity> getDCNAIPartyListByDCNAIId(Long dcnAIId) throws ApplicationException;
	Long removeDCNAIParty(Long partyId) throws ApplicationException;
	
	PartyAdditionalIssuesDatesEntity createDCNAIPartyDates(PartyAdditionalIssuesDatesEntity partyAdditionalIssuesDatesEntity, Long partyId) throws ApplicationException;
	void updateDCNAIPartyDates(PartyAdditionalIssuesDatesEntity entity) throws ApplicationException;
	List<PartyAdditionalIssuesDatesEntity> getDCNAIPartyDatesListByPartyId(Long partyId) throws ApplicationException;
	Long removeDCNAIPartyDates(Long partyDatesId) throws ApplicationException;
	void updateClaimStatus(ClaimEntity claimEntity) throws ApplicationException;
	void saveDCNSentOutDate(Date dcnSentOutDate, Long claimId) throws ApplicationException;
	void saveDCNAISentOutDate(Date dcnAISentOutDate, Long claimId) throws ApplicationException;
	List<Claim> getMostADWorkList(AdvanceSearch advanceSearch) throws ApplicationException;
	 void updateClaimAppealSubmittedDate(ClaimEntity claimEntity) throws ApplicationException;
	 List<Claim> getAllClaimsListForEmailScheduler() throws ApplicationException;
	boolean validateExternalAttorney(ExternalUserEntity extUser)
			throws ApplicationException;
	boolean validateExternalEmployer(ExternalUserEntity extUser)
			throws ApplicationException;
	boolean validateExternalEmployee(ExternalUserEntity extUser)
			throws ApplicationException;
	boolean validateDocketNumber(
			ExternalUserRequestDocketAccessEntity extUserDocReq)
			throws ApplicationException;
	Long getClaimFromDocketNo(String docketNo)
			throws ApplicationException;
	void createCaseSummaryRecord(ClaimSummaryEntity claimSummaryEntity)
			throws ApplicationException;
	List<ClaimSummaryEntity> getClaimSummaryEntityList(Long claimId)
			throws ApplicationException;
	String getParamValue(String paramName) throws ApplicationException;
	List<Claim> getAllExternalDocumentClaimsList() throws ApplicationException;
	Long getAllClaimsFromDocketNo(String docketNo) throws ApplicationException;
	List<ClaimEntity> getClaimsFromDocketNoPbdDate(String docketNo, String pbdRecDate) throws ApplicationException;
	void updateClaimInjuryDetailsRFA(String claimSourceId, String claimTargetId, Long rfaId)
			throws ApplicationException;
	List<ClaimSummaryEntity> getClaimSummaryEntityListAsc(Long claimId) throws ApplicationException;
}
