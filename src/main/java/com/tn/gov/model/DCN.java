package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

public class DCN implements Serializable {

	private static final long serialVersionUID = 5607097292181447470L;

	private Long dcnId;
	
	private Long claimId;

	private String bodyPartInjured;

	private Boolean wageStatementFiled;

	private Boolean dcnTempMedicalBenefits;
	
	private Boolean dcnPermMedicalBenefits;
	
	private Double compensationRate;

	private Double averageWeeklyWage;

	private Integer medicalRecordsExchanged;

	private Boolean disputedIssueMedicalBenefits;

	private Boolean disputedIssueTempDisblBenefits;

	private Boolean disputedIssueCompensability;

/*	private Boolean disputedIssueAvgWeeklyWage;*/

	private Boolean disputedIssueOther;

	private Integer disputedIssueOtherPageNumber;
	
	private Boolean disputedIssueJurisdication;
	
	private Boolean disputedIssuePermDisblBenefits;

	private String defenses;

	private Boolean defensesAdditionalSheets;

	private Integer defensesAdditionalSheetsNumber;
	
	private Boolean uefClaimant;

/*	private Boolean checklist01BenefitsJurisdiction;

	private Boolean checklist02EmployerExempt;

	private Boolean checklist03InjuryOrigin;

	private Boolean checklist031InjuryIdiopatic;

	private Boolean checklist032InjuryPreExisted;

	private Boolean checklist04InjuryTime;

	private Boolean checklist041WorkDeviation;

	private Boolean checklist042IsContractor;

	private Boolean checklist05InjuryDate;

	private Boolean checklist06BenefitsObligated;

	private Boolean checklist07NoticeProvided;

	private Boolean checklist08ObligatedPanelOfPhysicians;

	private Boolean checklist27PanelOfPhysiciansLaw;

	private Boolean checklist09AnotherPanelOfPhysicians;

	private Boolean checklist10PastMedicalExpenses;

	private Boolean checklist11AdditionalMedicalCare;

	private Boolean checklist12AnotherPhysician;

	private Boolean checklist13TempTotalDisability;

	private Boolean checklist14TempPartialDisability;

	private Boolean checklist15CompensationRateCorrect;

	private Boolean checklist16ReasonDeny;

	private Boolean checklist161StatuteLimitations;

	private Boolean checklist162Intoxication;

	private Boolean checklist163WillfulMisconduct;

	private Boolean checklist164IntentionalMisrepresentation;

	private Boolean checklist165NonWorkParticipation;

	private Boolean checklist17AdditionalCarePay;

	private Boolean checklist18ResponseInterrogatories;

	private Boolean checklist19Deposition;

	private Boolean checklist20AuthorizationMedicalRecords;

	private Boolean checklist21DepositionWitnesses;

	private Boolean checklist22MedicalDepositions;

	private Boolean checklist23IndependentMedicalEvaluation;

	private Boolean checklist24EmploymentRecords;

	private Boolean checklist25AuthorizationPreviousEmployers;

	private Boolean checklist26LimitingDiscovery;*/
	
	private Date createDate;

    private Date lastUpdateDate;

	private String createBy;

	private String lastUpdateBy;
	
	private String error;
	
	

	public Boolean getUefClaimant() {
		return uefClaimant;
	}

	public void setUefClaimant(Boolean uefClaimant) {
		this.uefClaimant = uefClaimant;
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

	public Double getCompensationRate() {
		return compensationRate;
	}

	public void setCompensationRate(Double compensationRate) {
		this.compensationRate = compensationRate;
	}

	public Double getAverageWeeklyWage() {
		return averageWeeklyWage;
	}

	public void setAverageWeeklyWage(Double averageWeeklyWage) {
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

	public void setDisputedIssueTempDisblBenefits(Boolean disputedIssueTempDisblBenefits) {
		this.disputedIssueTempDisblBenefits = disputedIssueTempDisblBenefits;
	}

	public Boolean getDisputedIssueCompensability() {
		return disputedIssueCompensability;
	}

	public void setDisputedIssueCompensability(Boolean disputedIssueCompensability) {
		this.disputedIssueCompensability = disputedIssueCompensability;
	}

	
	
	/*public Boolean getDisputedIssueAvgWeeklyWage() {
		return disputedIssueAvgWeeklyWage;
	}

	public void setDisputedIssueAvgWeeklyWage(Boolean disputedIssueAvgWeeklyWage) {
		this.disputedIssueAvgWeeklyWage = disputedIssueAvgWeeklyWage;
	}*/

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

	public void setDefensesAdditionalSheetsNumber(Integer defensesAdditionalSheetsNumber) {
		this.defensesAdditionalSheetsNumber = defensesAdditionalSheetsNumber;
	}

	/*public Boolean getChecklist01BenefitsJurisdiction() {
		return checklist01BenefitsJurisdiction;
	}

	public void setChecklist01BenefitsJurisdiction(Boolean checklist01BenefitsJurisdiction) {
		this.checklist01BenefitsJurisdiction = checklist01BenefitsJurisdiction;
	}

	public Boolean getChecklist02EmployerExempt() {
		return checklist02EmployerExempt;
	}

	public void setChecklist02EmployerExempt(Boolean checklist02EmployerExempt) {
		this.checklist02EmployerExempt = checklist02EmployerExempt;
	}

	public Boolean getChecklist03InjuryOrigin() {
		return checklist03InjuryOrigin;
	}

	public void setChecklist03InjuryOrigin(Boolean checklist03InjuryOrigin) {
		this.checklist03InjuryOrigin = checklist03InjuryOrigin;
	}

	public Boolean getChecklist031InjuryIdiopatic() {
		return checklist031InjuryIdiopatic;
	}

	public void setChecklist031InjuryIdiopatic(Boolean checklist031InjuryIdiopatic) {
		this.checklist031InjuryIdiopatic = checklist031InjuryIdiopatic;
	}

	public Boolean getChecklist032InjuryPreExisted() {
		return checklist032InjuryPreExisted;
	}

	public void setChecklist032InjuryPreExisted(Boolean checklist032InjuryPreExisted) {
		this.checklist032InjuryPreExisted = checklist032InjuryPreExisted;
	}

	public Boolean getChecklist04InjuryTime() {
		return checklist04InjuryTime;
	}

	public void setChecklist04InjuryTime(Boolean checklist04InjuryTime) {
		this.checklist04InjuryTime = checklist04InjuryTime;
	}

	public Boolean getChecklist041WorkDeviation() {
		return checklist041WorkDeviation;
	}

	public void setChecklist041WorkDeviation(Boolean checklist041WorkDeviation) {
		this.checklist041WorkDeviation = checklist041WorkDeviation;
	}

	public Boolean getChecklist042IsContractor() {
		return checklist042IsContractor;
	}

	public void setChecklist042IsContractor(Boolean checklist042IsContractor) {
		this.checklist042IsContractor = checklist042IsContractor;
	}

	public Boolean getChecklist05InjuryDate() {
		return checklist05InjuryDate;
	}

	public void setChecklist05InjuryDate(Boolean checklist05InjuryDate) {
		this.checklist05InjuryDate = checklist05InjuryDate;
	}

	public Boolean getChecklist06BenefitsObligated() {
		return checklist06BenefitsObligated;
	}

	public void setChecklist06BenefitsObligated(Boolean checklist06BenefitsObligated) {
		this.checklist06BenefitsObligated = checklist06BenefitsObligated;
	}

	public Boolean getChecklist07NoticeProvided() {
		return checklist07NoticeProvided;
	}

	public void setChecklist07NoticeProvided(Boolean checklist07NoticeProvided) {
		this.checklist07NoticeProvided = checklist07NoticeProvided;
	}

	public Boolean getChecklist08ObligatedPanelOfPhysicians() {
		return checklist08ObligatedPanelOfPhysicians;
	}

	public void setChecklist08ObligatedPanelOfPhysicians(Boolean checklist08ObligatedPanelOfPhysicians) {
		this.checklist08ObligatedPanelOfPhysicians = checklist08ObligatedPanelOfPhysicians;
	}

	public Boolean getChecklist27PanelOfPhysiciansLaw() {
		return checklist27PanelOfPhysiciansLaw;
	}

	public void setChecklist27PanelOfPhysiciansLaw(Boolean checklist27PanelOfPhysiciansLaw) {
		this.checklist27PanelOfPhysiciansLaw = checklist27PanelOfPhysiciansLaw;
	}

	public Boolean getChecklist09AnotherPanelOfPhysicians() {
		return checklist09AnotherPanelOfPhysicians;
	}

	public void setChecklist09AnotherPanelOfPhysicians(Boolean checklist09AnotherPanelOfPhysicians) {
		this.checklist09AnotherPanelOfPhysicians = checklist09AnotherPanelOfPhysicians;
	}

	public Boolean getChecklist10PastMedicalExpenses() {
		return checklist10PastMedicalExpenses;
	}

	public void setChecklist10PastMedicalExpenses(Boolean checklist10PastMedicalExpenses) {
		this.checklist10PastMedicalExpenses = checklist10PastMedicalExpenses;
	}

	public Boolean getChecklist11AdditionalMedicalCare() {
		return checklist11AdditionalMedicalCare;
	}

	public void setChecklist11AdditionalMedicalCare(Boolean checklist11AdditionalMedicalCare) {
		this.checklist11AdditionalMedicalCare = checklist11AdditionalMedicalCare;
	}

	public Boolean getChecklist12AnotherPhysician() {
		return checklist12AnotherPhysician;
	}

	public void setChecklist12AnotherPhysician(Boolean checklist12AnotherPhysician) {
		this.checklist12AnotherPhysician = checklist12AnotherPhysician;
	}

	public Boolean getChecklist13TempTotalDisability() {
		return checklist13TempTotalDisability;
	}

	public void setChecklist13TempTotalDisability(Boolean checklist13TempTotalDisability) {
		this.checklist13TempTotalDisability = checklist13TempTotalDisability;
	}

	public Boolean getChecklist14TempPartialDisability() {
		return checklist14TempPartialDisability;
	}

	public void setChecklist14TempPartialDisability(Boolean checklist14TempPartialDisability) {
		this.checklist14TempPartialDisability = checklist14TempPartialDisability;
	}

	public Boolean getChecklist15CompensationRateCorrect() {
		return checklist15CompensationRateCorrect;
	}

	public void setChecklist15CompensationRateCorrect(Boolean checklist15CompensationRateCorrect) {
		this.checklist15CompensationRateCorrect = checklist15CompensationRateCorrect;
	}

	public Boolean getChecklist16ReasonDeny() {
		return checklist16ReasonDeny;
	}

	public void setChecklist16ReasonDeny(Boolean checklist16ReasonDeny) {
		this.checklist16ReasonDeny = checklist16ReasonDeny;
	}

	public Boolean getChecklist161StatuteLimitations() {
		return checklist161StatuteLimitations;
	}

	public void setChecklist161StatuteLimitations(Boolean checklist161StatuteLimitations) {
		this.checklist161StatuteLimitations = checklist161StatuteLimitations;
	}

	public Boolean getChecklist162Intoxication() {
		return checklist162Intoxication;
	}

	public void setChecklist162Intoxication(Boolean checklist162Intoxication) {
		this.checklist162Intoxication = checklist162Intoxication;
	}

	public Boolean getChecklist163WillfulMisconduct() {
		return checklist163WillfulMisconduct;
	}

	public void setChecklist163WillfulMisconduct(Boolean checklist163WillfulMisconduct) {
		this.checklist163WillfulMisconduct = checklist163WillfulMisconduct;
	}

	public Boolean getChecklist164IntentionalMisrepresentation() {
		return checklist164IntentionalMisrepresentation;
	}

	public void setChecklist164IntentionalMisrepresentation(Boolean checklist164IntentionalMisrepresentation) {
		this.checklist164IntentionalMisrepresentation = checklist164IntentionalMisrepresentation;
	}

	public Boolean getChecklist165NonWorkParticipation() {
		return checklist165NonWorkParticipation;
	}

	public void setChecklist165NonWorkParticipation(Boolean checklist165NonWorkParticipation) {
		this.checklist165NonWorkParticipation = checklist165NonWorkParticipation;
	}

	public Boolean getChecklist17AdditionalCarePay() {
		return checklist17AdditionalCarePay;
	}

	public void setChecklist17AdditionalCarePay(Boolean checklist17AdditionalCarePay) {
		this.checklist17AdditionalCarePay = checklist17AdditionalCarePay;
	}

	public Boolean getChecklist18ResponseInterrogatories() {
		return checklist18ResponseInterrogatories;
	}

	public void setChecklist18ResponseInterrogatories(Boolean checklist18ResponseInterrogatories) {
		this.checklist18ResponseInterrogatories = checklist18ResponseInterrogatories;
	}

	public Boolean getChecklist19Deposition() {
		return checklist19Deposition;
	}

	public void setChecklist19Deposition(Boolean checklist19Deposition) {
		this.checklist19Deposition = checklist19Deposition;
	}

	public Boolean getChecklist20AuthorizationMedicalRecords() {
		return checklist20AuthorizationMedicalRecords;
	}

	public void setChecklist20AuthorizationMedicalRecords(Boolean checklist20AuthorizationMedicalRecords) {
		this.checklist20AuthorizationMedicalRecords = checklist20AuthorizationMedicalRecords;
	}

	public Boolean getChecklist21DepositionWitnesses() {
		return checklist21DepositionWitnesses;
	}

	public void setChecklist21DepositionWitnesses(Boolean checklist21DepositionWitnesses) {
		this.checklist21DepositionWitnesses = checklist21DepositionWitnesses;
	}

	public Boolean getChecklist22MedicalDepositions() {
		return checklist22MedicalDepositions;
	}

	public void setChecklist22MedicalDepositions(Boolean checklist22MedicalDepositions) {
		this.checklist22MedicalDepositions = checklist22MedicalDepositions;
	}

	public Boolean getChecklist23IndependentMedicalEvaluation() {
		return checklist23IndependentMedicalEvaluation;
	}

	public void setChecklist23IndependentMedicalEvaluation(Boolean checklist23IndependentMedicalEvaluation) {
		this.checklist23IndependentMedicalEvaluation = checklist23IndependentMedicalEvaluation;
	}

	public Boolean getChecklist24EmploymentRecords() {
		return checklist24EmploymentRecords;
	}

	public void setChecklist24EmploymentRecords(Boolean checklist24EmploymentRecords) {
		this.checklist24EmploymentRecords = checklist24EmploymentRecords;
	}

	public Boolean getChecklist25AuthorizationPreviousEmployers() {
		return checklist25AuthorizationPreviousEmployers;
	}

	public void setChecklist25AuthorizationPreviousEmployers(Boolean checklist25AuthorizationPreviousEmployers) {
		this.checklist25AuthorizationPreviousEmployers = checklist25AuthorizationPreviousEmployers;
	}

	public Boolean getChecklist26LimitingDiscovery() {
		return checklist26LimitingDiscovery;
	}

	public void setChecklist26LimitingDiscovery(Boolean checklist26LimitingDiscovery) {
		this.checklist26LimitingDiscovery = checklist26LimitingDiscovery;
	}
*/
	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getLastUpdateBy() {
		return lastUpdateBy;
	}

	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	@Override
	public String toString() {
		return "DCN [dcnId=" + dcnId + ", claimId=" + claimId
				+ ", bodyPartInjured=" + bodyPartInjured
				+ ", wageStatementFiled=" + wageStatementFiled
				+ ", dcnTempMedicalBenefits=" + dcnTempMedicalBenefits
				+ ", dcnPermMedicalBenefits=" + dcnPermMedicalBenefits
				+ ", compensationRate=" + compensationRate
				+ ", averageWeeklyWage=" + averageWeeklyWage
				+ ", medicalRecordsExchanged=" + medicalRecordsExchanged
				+ ", disputedIssueMedicalBenefits="
				+ disputedIssueMedicalBenefits
				+ ", disputedIssueTempDisblBenefits="
				+ disputedIssueTempDisblBenefits
				+ ", disputedIssueCompensability="
				+ disputedIssueCompensability + ", disputedIssueOther="
				+ disputedIssueOther + ", disputedIssueOtherPageNumber="
				+ disputedIssueOtherPageNumber
				+ ", disputedIssueJurisdication=" + disputedIssueJurisdication
				+ ", disputedIssuePermDisblBenefits="
				+ disputedIssuePermDisblBenefits + ", defenses=" + defenses
				+ ", defensesAdditionalSheets=" + defensesAdditionalSheets
				+ ", defensesAdditionalSheetsNumber="
				+ defensesAdditionalSheetsNumber + ", createDate=" + createDate
				+ ", lastUpdateDate=" + lastUpdateDate + ", createBy=" + createBy
				+ ", lastUpdateBy=" + lastUpdateBy + ", error=" + error + "]";
	}


	
	
}
