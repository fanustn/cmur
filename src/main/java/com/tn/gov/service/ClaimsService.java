package com.tn.gov.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ABMotion;
import com.tn.gov.model.ABMotionBrief;
import com.tn.gov.model.AdvanceSearch;
import com.tn.gov.model.AppelleeItem;
import com.tn.gov.model.Attachment;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ClaimEmployer;
import com.tn.gov.model.ClaimEmployerDetail;
import com.tn.gov.model.ClaimForCSV;
import com.tn.gov.model.ClaimInjury;
import com.tn.gov.model.ClaimSummary;
import com.tn.gov.model.ClaimSummaryForCSV;
import com.tn.gov.model.CourtStatus;
import com.tn.gov.model.DCN;
import com.tn.gov.model.DCNAI;
import com.tn.gov.model.DocketInfo;
import com.tn.gov.model.DocumentIndex;
import com.tn.gov.model.Employee;
import com.tn.gov.model.Employer;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.model.Ombudsman;
import com.tn.gov.model.OralArgument;
import com.tn.gov.model.OralArgumentHistory;
import com.tn.gov.model.PartyAdditionalIssuesDates;
import com.tn.gov.model.PartyAdditionalIssuesInclusion;
import com.tn.gov.model.Petition;
import com.tn.gov.model.SIFAttorney;
import com.tn.gov.model.ScheduleNotification;
import com.tn.gov.model.TNCompStaticValue;
import com.tn.gov.model.most.WorklistFormEntry;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;

public interface ClaimsService {
	
	List<Claim> getClaimsList(String user) throws ApplicationException;
	List<Claim> getAllClaimsList(String userId, String module,String statusType) throws ApplicationException;
	 List<Claim> getAllUpcomingClaimsList() throws ApplicationException;
	Claim saveClaimMain(Claim claim) throws ApplicationException;
	Claim saveEmployee(Claim claim) throws ApplicationException;
	ClaimInjury saveClaimInjury(ClaimInjury claimInjury) throws ApplicationException;
	ClaimEmployerDetail saveEmployer(ClaimEmployerDetail claimEmployerDetail) throws ApplicationException;
	Claim getClaim(String claimId, String action) throws ApplicationException;
	List<ClaimInjury> getClaimInjuries(String claimId) throws ApplicationException;
	
	Employee getEmployee(String employeeId) throws ApplicationException;

	DCN createDCN(DCN dcn, Long claimId) throws ApplicationException;	
	Long removeClaimInjury(Long claimInjuryId) throws ApplicationException;		
	DCNAI createDCNAI(DCNAI dcnai, Long dcnId) throws ApplicationException;
	void updateDCN(DCN dcn) throws ApplicationException;
	void updateDCNAI(DCNAI dcnai) throws ApplicationException;

	DCN getDCNByClaimId(Long claimId) throws ApplicationException;
	DCNAI getDCNAIByClaimId(Long claimId) throws ApplicationException;
	 List<ScheduleNotification> getScheduleNotifications(Claim claim)
				throws ApplicationException;
	
	List<Attachment> getAttachmentsList(Long claimId) throws ApplicationException;
	Attachment createAttachment(Attachment attachment, Long claimId) throws ApplicationException;
	
	List<String> getCounties();
	List<String> getStates();
	List<SIFAttorney> getSIFAttorneys()  throws ApplicationException;
	List<Ombudsman> getOmbudsmanList()  throws ApplicationException;
	List<String> getAllAttorneysBPR() throws ApplicationException;
	Employer getAttorneyByBPRForEmployer(String bpr) throws ApplicationException;
	Employee getAttorneyByBPRForEmployee(String bpr) throws ApplicationException;
	Employer getEmployerByFein(String fein) throws ApplicationException;
	Employer getInsuranceByFein(String fein) throws ApplicationException;
	List<String> getAllEmployersFein() throws ApplicationException;
	List<String> getAllInsuranceFein() throws ApplicationException;
	List<Claim> getClaimsListForUser(String userId, String status, String statusType) throws ApplicationException;
	List<ClaimEmployer> loadInjuryDetail(List<ClaimInjury> claimInjuries) throws ApplicationException;
	void saveClaimInjuryDetails(String claimId, Long employeeId, Long rfaId,  List<ClaimEmployer> claimEmployers) throws ApplicationException;
	
	 ClaimEmployerDetail editClaimEmployerDetails(ClaimEmployerDetail claimEmployerDetail) throws ApplicationException;
	 Claim generateDCN(Claim claim) throws ApplicationException;
	 List<Petition> getPetitions() throws ApplicationException;
	 List<CourtStatus> getCourtStatus() throws ApplicationException;
	 public List<Employer> getAllEmployers(
             List<ClaimEmployerDetail> claimEmployerDetails)
             throws ApplicationException ;
	Long removeEmployerDetails(Long rfaId)
			throws ApplicationException;
	public void sendDCNNotification(Claim claim)
			throws ApplicationException;
	public void sendDCNAINotification(Claim claim)
			throws ApplicationException;
	PartyAdditionalIssuesInclusion createDCNAIParty(PartyAdditionalIssuesInclusion partyAdditionalIssuesInclusion, Long dcnAIId) throws ApplicationException;
	void updateDCNAIParty(PartyAdditionalIssuesInclusion partyAdditionalIssuesInclusion) throws ApplicationException;
	List<PartyAdditionalIssuesInclusion> getDCNAIPartyListByDCNAIId(Long dcnAIId) throws ApplicationException;
	Long removeDCNAIParty(Long partyId) throws ApplicationException;
	PartyAdditionalIssuesDates createDCNAIPartyDates(PartyAdditionalIssuesDates partyAdditionalIssuesDates, Long partyId) throws ApplicationException;
	void updateDCNAIPartyDates(PartyAdditionalIssuesDates partyAdditionalIssuesDates) throws ApplicationException;
	List<PartyAdditionalIssuesDates> getDCNAIPartyDatesListByPartyId(Long partyId) throws ApplicationException;
	Long removeDCNAIPartyDates(Long partyDatesId) throws ApplicationException;
String uploadDocumentWithIndexFields(Attachment attachement, Claim claim,String transModule) throws ApplicationException ;



String uploadMostNewDocumentWithIndexFields(Attachment worklistFormEntry,String transModule) throws ApplicationException ;
String uploadCourtDocumentWithIndexFields(Attachment attachement, Claim claim) throws ApplicationException ;
String uploadAppealCourtDocketWithIndexFields(Attachment attachement, Claim claim) throws ApplicationException ;
String uploadMotionCourtDocumentWithIndexFields(ABMotion abMotion, Claim claim) throws ApplicationException ;
String uploadMotionBriefCourtDocumentWithIndexFields(ABMotionBrief abMotionBrief, Claim claim) throws ApplicationException ;
public void sendMostFileUploadNotification(Attachment attachment, Claim claim, String module)
		throws ApplicationException ;
Claim generateDCNAI(Claim claim) throws ApplicationException;
public List<DocumentIndex> getAllMostDocuments(Claim claim) throws ApplicationException;
public List<DocumentIndex> getAllDocuments(Claim claim) throws ApplicationException;
List<TNCompStaticValue> getWCTypes()  throws ApplicationException;
List<TNCompStaticValue> getWCSubTypes()  throws ApplicationException;
DocumentIndex saveCourtAttachmentIndex(DocumentIndex documentIndex) throws ApplicationException;
DocumentIndex deletePagesAttachment(DocumentIndex documentIndex) throws ApplicationException;
InputStream downloadMostDocument(String docId, String hash) throws ApplicationException;
String moveDocument(DocumentIndex documetnIndex, String module, String claimId) throws ApplicationException;
InputStream  downloadDocument(String docId, String hash) throws ApplicationException;
DocumentIndex saveAttachmentIndex(DocumentIndex documentIndex) throws ApplicationException;
public List<DocumentIndex> getAllCourtDocuments(Claim claim) throws ApplicationException;
InputStream downloadCourtDocument(String docId, String hash) throws ApplicationException;
DocumentIndex deletePagesCourtAttachment(DocumentIndex documentIndex) throws ApplicationException;
List<Claim> getMostADWorkList(AdvanceSearch advanceSearch) throws ApplicationException;
List<ABMotion> getMotions(Long claimId, Long scheduleId) throws ApplicationException;
List<ABMotionBrief> getMotionBriefs(Long claimId, Long scheduleId, Long motionId) throws ApplicationException;
List<OralArgument> getOralArguments(Long claimId, Long motionId) throws ApplicationException;
List<OralArgumentHistory> getOralArgumentHistoryList(Long oralArgmentId) throws ApplicationException;
List<DocketInfo> getAllDockets(String oralArgumentdate) throws ApplicationException;
List<OralArgument> getAllOralArguments(String oralArgumentdate) throws ApplicationException;
List<AppelleeItem> getAppelleeItems(Claim claim)
		throws ApplicationException;
void saveDCNSentOutDate(Claim claim) throws ApplicationException;
void saveAppealCourtDocketNotification(Attachment attachment, Claim claim)
		throws ApplicationException;
File createCsvFileWithClaimList(List<ClaimForCSV> claimsList) throws ApplicationException;
List<ClaimForCSV> getMostADWorkListForCSV(AdvanceSearch advanceSearch)
		throws ApplicationException;
byte[] generateClaimReport(List<ClaimForCSV> claimCSVList)
		throws ApplicationException;
File createCsvFileFromClaimList(List<Claim> claims) throws ApplicationException;
byte[] generateClaimReportFromClaimList(List<Claim> claimList)
		throws ApplicationException;
		
boolean validateExternalEmployee(ExternalUser extUser)
		throws ApplicationException, SerialException, SQLException;
boolean validateExternalEmployer(ExternalUser extUser)
		throws ApplicationException, SerialException, SQLException;
boolean validateExternalAttorney(ExternalUser extUser)
		throws ApplicationException, SerialException, SQLException;
List<DocumentIndex> getAllExternalDocuments(
		ExternalUserRequestDocketAccess extDocketRequest)
		throws ApplicationException;
Attachment getNewExternalDocument(
		ExternalUserRequestDocketAccess extDocketRequest)
		throws ApplicationException;
String uploadExternalDocumentWithIndexFields(Attachment attachement)
		throws ApplicationException;
void sendExternalFileUploadNotification(Attachment attachment, Claim claim,
		String module) throws ApplicationException;
void sendWithoutUploadDocumentByMost(Attachment attachment, Claim claim,
		String transModule)throws ApplicationException ;
List<ClaimSummary> getClaimSummaryList(Long claimId)
		throws ApplicationException;
File createCsvFileWithClaimSummaryList(List<ClaimSummaryForCSV> claimSummaryForCSVList)
		throws ApplicationException;
List<ClaimSummaryForCSV> getClaimSummaryForCSVList(Long claimId)
		throws ApplicationException;
byte[] generateClaimSummaryReport(
		List<ClaimSummaryForCSV> claimSummaryForCSVList, String claimId)
		throws ApplicationException;
List<String> getStateHolidaysList() throws ApplicationException;
List<ClaimSummary> getClaimSummaryListByDocketNo(String docketNo) throws ApplicationException;
List<ClaimSummaryForCSV> getClaimSummaryForCSVListByDocketNo(String docketNo) throws ApplicationException;
byte[] generateClaimSummaryReportByDocketNo(List<ClaimSummaryForCSV> claimSummaryForCSVList, String docketNo)
		throws ApplicationException;
ABMotion saveABMotion(ABMotion abMotion) throws ApplicationException;
ABMotionBrief saveABMotionBrief(ABMotionBrief abMotionBrief) throws ApplicationException;
List<Claim> getAllExternalDocumentClaimsList() throws ApplicationException;
String uploadCourtNotificationDocumentWithIndexFields(Attachment attachement, Claim claim) throws ApplicationException;
Claim getClaimFromDocketNo(String docketNo) throws ApplicationException;

DocumentIndex saveCourtAttachmentIndexSuperRole(DocumentIndex documentIndex) throws ApplicationException;
List<ClaimSummary> getCreateClaimSummaryList(Long claimSourceId, Long claimTargetId) throws ApplicationException;
Boolean moveClaimSummaryAttachmentsAndRFA(Long claimSourceId, Long claimTargetId) throws ApplicationException;
List<Claim> getClaimsFromDocketNoPbdDate(String docketNo, String pbdRecDate) throws ApplicationException;
public byte[] exportCombineJasperPrintReport(List<JasperPrint> jasperPrints,
		ByteArrayOutputStream byteArrayOutStream)throws JRException;
String uploadExtUserRegistration(ExternalUser cmurExtUser) throws ApplicationException;
InputStream downloadClaimsDocument(int statefile,int statefileyear, String fileType) throws ApplicationException;
}
