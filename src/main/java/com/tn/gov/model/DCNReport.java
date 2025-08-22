package com.tn.gov.model;

import java.awt.Image;
import java.io.Serializable;
import java.sql.Blob;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DCNReport implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String dateOfInjuries;
	private String employeeName;
	
	private String employerNames;
	private String dcnReceivedDate;
	
	
	List<Employer> employers = new ArrayList<Employer>();
	private String employerAttorneyNames;
	
	private String additionalEmployerNames;
	
	private String additionalCarrierNames;
	private String additionalSFN;
	private String additionalDateOfInjury;
	
	private String additionalRFANos;
	private String docketNo;
	
	private String stateFileNumbers;
	 
	private String secondInjuryFundAttorney;
	private String ombudsman;
	private String rfaNo;
	private String carrierNames;
	private String mediatorName;
	private String mediatorPhoneNumber;
	
	private String bodyPartInjured;
	

	private Boolean wageStatementFiled;

	private Boolean dcnTempMedicalBenefits;
	
	private Boolean dcnPermMedicalBenefits;

	private String compensationRate;

	private String averageWeeklyWage;

	private Integer medicalRecordsExchanged;

	private Boolean disputedIssueMedicalBenefits;

	private Boolean disputedIssueTempDisblBenefits;

	private Boolean disputedIssueCompensability;

	private Boolean disputedIssueOther;

	private Integer disputedIssueOtherPageNumber;
	
	private Boolean disputedIssueJurisdication;
	
	private Boolean disputedIssuePermDisblBenefits;

	private String defenses;

	private Boolean defensesAdditionalSheets;

	private Integer defensesAdditionalSheetsNumber;
	
	private Long dcnId;
	
	private Boolean additionalIssuesIncluded;

	private String party1Name;

	private String party1Date;

	private Integer party1PageAmount;

	private String party2Name;

	private String party2Date;

	private Integer party2PageAmount;

	private String party3Name;

	private String party3Date;

	private Integer party3PageAmount;

	private Boolean attachedPBD;

	private Boolean attachedWageStatement;

	private Boolean attachedMedicalRecords;

	private Boolean attachedAdditionalIssues;

	private Boolean attachedDefensesRaised;

	private Boolean attachedOthers;
	
	private String attachedOthersComments;
	
	private Boolean attachedPositionStatements;
	
	private Boolean attachedDepositions;
	
	private Boolean attachedStateForms;
	
	private Boolean attachedPersonelRecords;
	
	private Boolean attachedStipParties;
	
	private Boolean attachedAffidavits;
	
	
	
	private Integer dcnPagesAmount;

	private String dcnSentDate;
	private Integer dcnSentDateDay;
	private String dcnSentDateMonth;
	private Integer dcnSentDateYear;
	
	private String employeeAttorneyName;
	
	private String employeeServiceBy;
	
	private String employeeAttorneyServiceBy;
	
	private String employeeAttorneyContactName;
	
	private String employeeAttyContactServiceBy;
	
	private String employeeServieSentTo;
	private String employeeAttorneyServiceSentTo;
	private String employeeAttorneyCTServiceSentTo;
	private String sfaServiceSentTo;
	private String ombudsmanServiceSentTo;
	
	private Date dcnSentOutDate;
	private String dcnSentOutDateString;
	private Date dcnAISentOutDate;
	private String dcnAISentDate;
	private Integer dcnAISentDateDay;
	private String dcnAISentDateMonth;
	private Integer dcnAISentDateYear;
	
	
	private Date dcnReceivedDateDate;
	
	private PartyAdditionalIssuesInclusion partyAI = new PartyAdditionalIssuesInclusion();
	private List<PartyAdditionalIssuesInclusion> partyAIList = new ArrayList<PartyAdditionalIssuesInclusion> ();
	private List<PartyAdditionalIssuesDates> partyAIDatesList = new ArrayList<PartyAdditionalIssuesDates> ();
	
	private Boolean uefSelected = false;

	private Image sigImage;
	
	private String sigImgStr;
	private byte[] signatureImg;
	
	
	private String bureauWebsite = "Bureau's website";
	private String ombudsmanEmail = "WC.Ombudsman@tn.gov";
	private String courtClerkEmail = "WC.CourtClerk@tn.gov";
	private String cWCClaimsWebpage = "www.tn.gov/workerscomp";
	
	
	public String getDcnSentOutDateString() {
		return dcnSentOutDateString;
	}


	public void setDcnSentOutDateString(String dcnSentOutDateString) {
		this.dcnSentOutDateString = dcnSentOutDateString;
	}


	public Date getDcnAISentOutDate() {
		return dcnAISentOutDate;
	}


	public void setDcnAISentOutDate(Date dcnAISentOutDate) {
		this.dcnAISentOutDate = dcnAISentOutDate;
	}


	public String getDcnAISentDate() {
		return dcnAISentDate;
	}


	public String getOmbudsman() {
		return ombudsman;
	}


	public void setOmbudsman(String ombudsman) {
		this.ombudsman = ombudsman;
	}


	public String getOmbudsmanServiceSentTo() {
		return ombudsmanServiceSentTo;
	}


	public void setOmbudsmanServiceSentTo(String ombudsmanServiceSentTo) {
		this.ombudsmanServiceSentTo = ombudsmanServiceSentTo;
	}


	public void setDcnAISentDate(String dcnAISentDate) {
		this.dcnAISentDate = dcnAISentDate;
	}


	public Integer getDcnAISentDateDay() {
		return dcnAISentDateDay;
	}


	public void setDcnAISentDateDay(Integer dcnAISentDateDay) {
		this.dcnAISentDateDay = dcnAISentDateDay;
	}


	public String getDcnAISentDateMonth() {
		return dcnAISentDateMonth;
	}


	public void setDcnAISentDateMonth(String dcnAISentDateMonth) {
		this.dcnAISentDateMonth = dcnAISentDateMonth;
	}


	public Integer getDcnAISentDateYear() {
		return dcnAISentDateYear;
	}


	public void setDcnAISentDateYear(Integer dcnAISentDateYear) {
		this.dcnAISentDateYear = dcnAISentDateYear;
	}


	public Date getDcnReceivedDateDate() {
		return dcnReceivedDateDate;
	}


	public void setDcnReceivedDateDate(Date dcnReceivedDateDate) {
		this.dcnReceivedDateDate = dcnReceivedDateDate;
	}


	public String getMediatorPhoneNumber() {
		return mediatorPhoneNumber;
	}


	public void setMediatorPhoneNumber(String mediatorPhoneNumber) {
		this.mediatorPhoneNumber = mediatorPhoneNumber;
	}


	public String getBureauWebsite() {
		return bureauWebsite;
	}


	public void setBureauWebsite(String bureauWebsite) {
		this.bureauWebsite = bureauWebsite;
	}


	public String getOmbudsmanEmail() {
		return ombudsmanEmail;
	}


	public void setOmbudsmanEmail(String ombudsmanEmail) {
		this.ombudsmanEmail = ombudsmanEmail;
	}



	

	public Date getDcnSentOutDate() {
		return dcnSentOutDate;
	}


	public void setDcnSentOutDate(Date dcnSentOutDate) {
		this.dcnSentOutDate = dcnSentOutDate;
	}


	public String getAdditionalDateOfInjury() {
		return additionalDateOfInjury;
	}


	public void setAdditionalDateOfInjury(String additionalDateOfInjury) {
		this.additionalDateOfInjury = additionalDateOfInjury;
	}


	public String getDateOfInjuries() {
		return dateOfInjuries;
	}


	public String getDcnReceivedDate() {
		return dcnReceivedDate;
	}


	public void setDcnReceivedDate(String dcnReceivedDate) {
		this.dcnReceivedDate = dcnReceivedDate;
	}


	public void setDateOfInjuries(String dateOfInjuries) {
		this.dateOfInjuries = dateOfInjuries;
	}


	public byte[] getSignatureImg() {
		return signatureImg;
	}


	public void setSignatureImg(byte[] signatureImg) {
		this.signatureImg = signatureImg;
	}


	public Boolean getUefSelected() {
		return uefSelected;
	}


	public void setUefSelected(Boolean uefSelected) {
		this.uefSelected = uefSelected;
	}





	public Image getSigImage() {
		return sigImage;
	}





	public void setSigImage(Image sigImage) {
		this.sigImage = sigImage;
	}





	public String getSigImgStr() {
		return sigImgStr;
	}





	public void setSigImgStr(String sigImgStr) {
		this.sigImgStr = sigImgStr;
	}





	public Integer getDcnSentDateDay() {
		return dcnSentDateDay;
	}





	public void setDcnSentDateDay(Integer dcnSentDateDay) {
		this.dcnSentDateDay = dcnSentDateDay;
	}





	public String getDcnSentDateMonth() {
		return dcnSentDateMonth;
	}





	public void setDcnSentDateMonth(String dcnSentDateMonth) {
		this.dcnSentDateMonth = dcnSentDateMonth;
	}





	public Integer getDcnSentDateYear() {
		return dcnSentDateYear;
	}





	public void setDcnSentDateYear(Integer dcnSentDateYear) {
		this.dcnSentDateYear = dcnSentDateYear;
	}





	public PartyAdditionalIssuesInclusion getPartyAI() {
		return partyAI;
	}





	public void setPartyAI(PartyAdditionalIssuesInclusion partyAI) {
		this.partyAI = partyAI;
	}





	public List<PartyAdditionalIssuesInclusion> getPartyAIList() {
		return partyAIList;
	}





	public void setPartyAIList(List<PartyAdditionalIssuesInclusion> partyAIList) {
		this.partyAIList = partyAIList;
	}





	public List<PartyAdditionalIssuesDates> getPartyAIDatesList() {
		return partyAIDatesList;
	}





	public void setPartyAIDatesList(
			List<PartyAdditionalIssuesDates> partyAIDatesList) {
		this.partyAIDatesList = partyAIDatesList;
	}





	public String getEmployeeServieSentTo() {
		return employeeServieSentTo;
	}





	public void setEmployeeServieSentTo(String employeeServieSentTo) {
		this.employeeServieSentTo = employeeServieSentTo;
	}





	public String getEmployeeAttorneyServiceSentTo() {
		return employeeAttorneyServiceSentTo;
	}





	public void setEmployeeAttorneyServiceSentTo(
			String employeeAttorneyServiceSentTo) {
		this.employeeAttorneyServiceSentTo = employeeAttorneyServiceSentTo;
	}





	public String getEmployeeAttorneyCTServiceSentTo() {
		return employeeAttorneyCTServiceSentTo;
	}





	public void setEmployeeAttorneyCTServiceSentTo(
			String employeeAttorneyCTServiceSentTo) {
		this.employeeAttorneyCTServiceSentTo = employeeAttorneyCTServiceSentTo;
	}





	public String getSfaServiceSentTo() {
		return sfaServiceSentTo;
	}





	public void setSfaServiceSentTo(String sfaServiceSentTo) {
		this.sfaServiceSentTo = sfaServiceSentTo;
	}





	public String getEmployeeAttorneyContactName() {
		return employeeAttorneyContactName;
	}





	public void setEmployeeAttorneyContactName(String employeeAttorneyContactName) {
		this.employeeAttorneyContactName = employeeAttorneyContactName;
	}





	public List<Employer> getEmployers() {
		return employers;
	}





	public void setEmployers(List<Employer> employers) {
		this.employers = employers;
	}





	public String getEmployeeAttorneyName() {
		return employeeAttorneyName;
	}





	public void setEmployeeAttorneyName(String employeeAttorneyName) {
		this.employeeAttorneyName = employeeAttorneyName;
	}





	public String getEmployeeServiceBy() {
		return employeeServiceBy;
	}





	public void setEmployeeServiceBy(String employeeServiceBy) {
		this.employeeServiceBy = employeeServiceBy;
	}





	public String getEmployeeAttorneyServiceBy() {
		return employeeAttorneyServiceBy;
	}





	public void setEmployeeAttorneyServiceBy(String employeeAttorneyServiceBy) {
		this.employeeAttorneyServiceBy = employeeAttorneyServiceBy;
	}





	public String getEmployeeAttyContactServiceBy() {
		return employeeAttyContactServiceBy;
	}





	public void setEmployeeAttyContactServiceBy(String employeeAttyContactServiceBy) {
		this.employeeAttyContactServiceBy = employeeAttyContactServiceBy;
	}





	public Boolean getAdditionalIssuesIncluded() {
		return additionalIssuesIncluded;
	}





	public void setAdditionalIssuesIncluded(Boolean additionalIssuesIncluded) {
		this.additionalIssuesIncluded = additionalIssuesIncluded;
	}





	public String getParty1Name() {
		return party1Name;
	}





	public void setParty1Name(String party1Name) {
		this.party1Name = party1Name;
	}





	public String getParty1Date() {
		return party1Date;
	}





	public void setParty1Date(String party1Date) {
		this.party1Date = party1Date;
	}





	public Integer getParty1PageAmount() {
		return party1PageAmount;
	}





	public void setParty1PageAmount(Integer party1PageAmount) {
		this.party1PageAmount = party1PageAmount;
	}





	public String getParty2Name() {
		return party2Name;
	}





	public void setParty2Name(String party2Name) {
		this.party2Name = party2Name;
	}





	public String getParty2Date() {
		return party2Date;
	}





	public void setParty2Date(String party2Date) {
		this.party2Date = party2Date;
	}





	public Integer getParty2PageAmount() {
		return party2PageAmount;
	}





	public void setParty2PageAmount(Integer party2PageAmount) {
		this.party2PageAmount = party2PageAmount;
	}





	public String getParty3Name() {
		return party3Name;
	}





	public void setParty3Name(String party3Name) {
		this.party3Name = party3Name;
	}





	public String getParty3Date() {
		return party3Date;
	}





	public void setParty3Date(String party3Date) {
		this.party3Date = party3Date;
	}





	public Integer getParty3PageAmount() {
		return party3PageAmount;
	}





	public void setParty3PageAmount(Integer party3PageAmount) {
		this.party3PageAmount = party3PageAmount;
	}





	public Boolean getAttachedPBD() {
		return attachedPBD;
	}





	public void setAttachedPBD(Boolean attachedPBD) {
		this.attachedPBD = attachedPBD;
	}





	public Boolean getAttachedWageStatement() {
		return attachedWageStatement;
	}





	public void setAttachedWageStatement(Boolean attachedWageStatement) {
		this.attachedWageStatement = attachedWageStatement;
	}





	public Boolean getAttachedMedicalRecords() {
		return attachedMedicalRecords;
	}





	public void setAttachedMedicalRecords(Boolean attachedMedicalRecords) {
		this.attachedMedicalRecords = attachedMedicalRecords;
	}





	public Boolean getAttachedAdditionalIssues() {
		return attachedAdditionalIssues;
	}





	public void setAttachedAdditionalIssues(Boolean attachedAdditionalIssues) {
		this.attachedAdditionalIssues = attachedAdditionalIssues;
	}





	public Boolean getAttachedDefensesRaised() {
		return attachedDefensesRaised;
	}





	public void setAttachedDefensesRaised(Boolean attachedDefensesRaised) {
		this.attachedDefensesRaised = attachedDefensesRaised;
	}





	public Boolean getAttachedOthers() {
		return attachedOthers;
	}





	public void setAttachedOthers(Boolean attachedOthers) {
		this.attachedOthers = attachedOthers;
	}





	public String getAttachedOthersComments() {
		return attachedOthersComments;
	}





	public void setAttachedOthersComments(String attachedOthersComments) {
		this.attachedOthersComments = attachedOthersComments;
	}





	public Boolean getAttachedPositionStatements() {
		return attachedPositionStatements;
	}





	public void setAttachedPositionStatements(Boolean attachedPositionStatements) {
		this.attachedPositionStatements = attachedPositionStatements;
	}





	public Boolean getAttachedDepositions() {
		return attachedDepositions;
	}





	public void setAttachedDepositions(Boolean attachedDepositions) {
		this.attachedDepositions = attachedDepositions;
	}





	public Boolean getAttachedStateForms() {
		return attachedStateForms;
	}





	public void setAttachedStateForms(Boolean attachedStateForms) {
		this.attachedStateForms = attachedStateForms;
	}





	public Boolean getAttachedPersonelRecords() {
		return attachedPersonelRecords;
	}





	public void setAttachedPersonelRecords(Boolean attachedPersonelRecords) {
		this.attachedPersonelRecords = attachedPersonelRecords;
	}





	public Boolean getAttachedStipParties() {
		return attachedStipParties;
	}





	public void setAttachedStipParties(Boolean attachedStipParties) {
		this.attachedStipParties = attachedStipParties;
	}





	public Boolean getAttachedAffidavits() {
		return attachedAffidavits;
	}





	public void setAttachedAffidavits(Boolean attachedAffidavits) {
		this.attachedAffidavits = attachedAffidavits;
	}





	public Integer getDcnPagesAmount() {
		return dcnPagesAmount;
	}





	public void setDcnPagesAmount(Integer dcnPagesAmount) {
		this.dcnPagesAmount = dcnPagesAmount;
	}





	public String getDcnSentDate() {
		return dcnSentDate;
	}





	public void setDcnSentDate(String dcnSentDate) {
		this.dcnSentDate = dcnSentDate;
	}





	public String getAdditionalSFN() {
		return additionalSFN;
	}





	public void setAdditionalSFN(String additionalSFN) {
		this.additionalSFN = additionalSFN;
	}





	public String getAdditionalRFANos() {
		return additionalRFANos;
	}





	public void setAdditionalRFANos(String additionalRFANos) {
		this.additionalRFANos = additionalRFANos;
	}





	public String getMediatorName() {
		return mediatorName;
	}





	public void setMediatorName(String mediatorName) {
		this.mediatorName = mediatorName;
	}





	public String getAdditionalEmployerNames() {
		return additionalEmployerNames;
	}





	public void setAdditionalEmployerNames(String additionalEmployerNames) {
		this.additionalEmployerNames = additionalEmployerNames;
	}





	public String getAdditionalCarrierNames() {
		return additionalCarrierNames;
	}





	public void setAdditionalCarrierNames(String additionalCarrierNames) {
		this.additionalCarrierNames = additionalCarrierNames;
	}





	public Long getDcnId() {
		return dcnId;
	}





	public void setDcnId(Long dcnId) {
		this.dcnId = dcnId;
	}





	public String getBodyPartInjured() {
		return bodyPartInjured;
	}





	public void setBodyPartInjured(String bodyPartInjured) {
		this.bodyPartInjured = bodyPartInjured;
	}





	public Boolean getWageStatementFiled() {
		return wageStatementFiled;
	}





	public void setWageStatementFiled(Boolean wageStatementFiled) {
		this.wageStatementFiled = wageStatementFiled;
	}




	public String getEmployerAttorneyNames() {
		return employerAttorneyNames;
	}





	public void setEmployerAttorneyNames(String employerAttorneyNames) {
		this.employerAttorneyNames = employerAttorneyNames;
	}





	public Boolean getDcnTempMedicalBenefits() {
		return dcnTempMedicalBenefits;
	}





	public void setDcnTempMedicalBenefits(Boolean dcnTempMedicalBenefits) {
		this.dcnTempMedicalBenefits = dcnTempMedicalBenefits;
	}





	public Boolean getDcnPermMedicalBenefits() {
		return dcnPermMedicalBenefits;
	}





	public void setDcnPermMedicalBenefits(Boolean dcnPermMedicalBenefits) {
		this.dcnPermMedicalBenefits = dcnPermMedicalBenefits;
	}





	public String getCompensationRate() {
		return compensationRate;
	}





	public void setCompensationRate(String compensationRate) {
		this.compensationRate = compensationRate;
	}





	public String getAverageWeeklyWage() {
		return averageWeeklyWage;
	}





	public void setAverageWeeklyWage(String averageWeeklyWage) {
		this.averageWeeklyWage = averageWeeklyWage;
	}





	public Integer getMedicalRecordsExchanged() {
		return medicalRecordsExchanged;
	}





	public void setMedicalRecordsExchanged(Integer medicalRecordsExchanged) {
		this.medicalRecordsExchanged = medicalRecordsExchanged;
	}





	public Boolean getDisputedIssueMedicalBenefits() {
		return disputedIssueMedicalBenefits;
	}





	public void setDisputedIssueMedicalBenefits(Boolean disputedIssueMedicalBenefits) {
		this.disputedIssueMedicalBenefits = disputedIssueMedicalBenefits;
	}





	public Boolean getDisputedIssueTempDisblBenefits() {
		return disputedIssueTempDisblBenefits;
	}





	public void setDisputedIssueTempDisblBenefits(
			Boolean disputedIssueTempDisblBenefits) {
		this.disputedIssueTempDisblBenefits = disputedIssueTempDisblBenefits;
	}





	public Boolean getDisputedIssueCompensability() {
		return disputedIssueCompensability;
	}





	public void setDisputedIssueCompensability(Boolean disputedIssueCompensability) {
		this.disputedIssueCompensability = disputedIssueCompensability;
	}





	public Boolean getDisputedIssueOther() {
		return disputedIssueOther;
	}





	public void setDisputedIssueOther(Boolean disputedIssueOther) {
		this.disputedIssueOther = disputedIssueOther;
	}





	public Integer getDisputedIssueOtherPageNumber() {
		return disputedIssueOtherPageNumber;
	}





	public void setDisputedIssueOtherPageNumber(Integer disputedIssueOtherPageNumber) {
		this.disputedIssueOtherPageNumber = disputedIssueOtherPageNumber;
	}





	public Boolean getDisputedIssueJurisdication() {
		return disputedIssueJurisdication;
	}





	public void setDisputedIssueJurisdication(Boolean disputedIssueJurisdication) {
		this.disputedIssueJurisdication = disputedIssueJurisdication;
	}





	public Boolean getDisputedIssuePermDisblBenefits() {
		return disputedIssuePermDisblBenefits;
	}





	public void setDisputedIssuePermDisblBenefits(
			Boolean disputedIssuePermDisblBenefits) {
		this.disputedIssuePermDisblBenefits = disputedIssuePermDisblBenefits;
	}





	public String getDefenses() {
		return defenses;
	}





	public void setDefenses(String defenses) {
		this.defenses = defenses;
	}





	public Boolean getDefensesAdditionalSheets() {
		return defensesAdditionalSheets;
	}





	public void setDefensesAdditionalSheets(Boolean defensesAdditionalSheets) {
		this.defensesAdditionalSheets = defensesAdditionalSheets;
	}





	public Integer getDefensesAdditionalSheetsNumber() {
		return defensesAdditionalSheetsNumber;
	}





	public void setDefensesAdditionalSheetsNumber(
			Integer defensesAdditionalSheetsNumber) {
		this.defensesAdditionalSheetsNumber = defensesAdditionalSheetsNumber;
	}





	public String getCarrierNames() {
		return carrierNames;
	}





	public void setCarrierNames(String carrierNames) {
		this.carrierNames = carrierNames;
	}





	public String getSecondInjuryFundAttorney() {
		return secondInjuryFundAttorney;
	}





	public void setSecondInjuryFundAttorney(String secondInjuryFundAttorney) {
		this.secondInjuryFundAttorney = secondInjuryFundAttorney;
	}





	public String getEmployeeName() {
		return employeeName;
	}


	


	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}





	public String getEmployerNames() {
		return employerNames;
	}


	public void setEmployerNames(String employerNames) {
		this.employerNames = employerNames;
	}


	public String getDocketNo() {
		return docketNo;
	}


	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}


	public String getStateFileNumbers() {
		return stateFileNumbers;
	}


	public void setStateFileNumbers(String stateFileNumbers) {
		this.stateFileNumbers = stateFileNumbers;
	}


	public String getRfaNo() {
		return rfaNo;
	}


	public void setRfaNo(String rfaNo) {
		this.rfaNo = rfaNo;
	}


	public String getCourtClerkEmail() {
		return courtClerkEmail;
	}


	public void setCourtClerkEmail(String courtClerkEmail) {
		this.courtClerkEmail = courtClerkEmail;
	}


	public String getcWCClaimsWebpage() {
		return cWCClaimsWebpage;
	}


	public void setcWCClaimsWebpage(String cWCClaimsWebpage) {
		this.cWCClaimsWebpage = cWCClaimsWebpage;
	}

	





}
