package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "DCNEntity")
@Table(name = "TNC_CT_DCN_MSTR")
public class DCNEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = -5700203895920965623L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "DCN_MSTR_SEQ")
	@SequenceGenerator(name = "DCN_MSTR_SEQ", sequenceName = "DCN_MSTR_SEQ", allocationSize = 1)
	@Column(name = "DCN_ID")
	private Long dcnId;
	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "BODY_PART_INJR")
	private String bodyPartInjured;
	@Column(name = "WGE_STMT_FILE")
	private Boolean wageStatementFiled;
	@Column(name = "DCN_TEMP_MED_BENE")
	private Boolean dcnTempMedicalBenefit;
	@Column(name = "COMP_RATE")
	private Double compensationRate;
	@Column(name = "AVG_WKLY_WGE")
	private Double averageWeeklyWage;
	@Column(name = "MED_RCD_EXCH")
	private Integer medicalRecordsExchanged;
	@Column(name = "DSPT_ISS_MED_BENE")
	private Boolean disputedIssueMedicalBenefits;
	@Column(name = "DSPT_ISS_TEMP_DSBL_BENE")
	private Boolean disputedIssueTempDisblBenefits;
	@Column(name = "DSPT_ISS_COMP")
	private Boolean disputedIssueCompensability;
	@Column(name = "DSPT_ISS_OTHR")
	private Boolean disputedIssueOther;
	@Column(name = "DSPT_ISS_OTHR_NBR")
	private Integer disputedIssueOtherPageNumber;
	@Column(name = "DFNS")
	private String defenses;
	@Column(name = "DFNS_ADDL_SHEET")
	private Boolean defensesAdditionalSheets;
	@Column(name = "DFNS_ADDL_SHEET_NBR")
	private Integer defensesAdditionalSheetsNumber;

	@Column(name = "DCN_PERM_MED_BENE")
	private Boolean dcnPermMedicalBenefit;
	@Column(name = "DSPT_ISS_JUR")
	private Boolean disputedIssueJurisdication;
	@Column(name = "DSPT_ISS_PERM_DSBL_BENE")
	private Boolean disputedIssuePermDisblBenefits;
	@Column(name = "UEF_CLMNT")
	private Boolean uefClaimant;
	/*@Column(name = "CHCKLST_01_BFT")
	private Boolean checklist01BenefitsJurisdiction;
	@Column(name = "CHCKLST_02_BFT_EXMT")
	private Boolean checklist02EmployerExempt;
	@Column(name = "CHCKLST_03_INJ")
	private Boolean checklist03InjuryOrigin;
	@Column(name = "CHCKLST_031_INJ_IDI")
	private Boolean checklist031InjuryIdiopatic;
	@Column(name = "CHCKLST_032_INJ_PRE")
	private Boolean checklist032InjuryPreExisted;
	@Column(name = "CHCKLST_04_TIME")
	private Boolean checklist04InjuryTime;
	@Column(name = "CHCKLST_041_DVTN")
	private Boolean checklist041WorkDeviation;
	@Column(name = "CHCKLST_042_CNTR")
	private Boolean checklist042IsContractor;
	@Column(name = "CHCKLST_05_DTE")
	private Boolean checklist05InjuryDate;
	@Column(name = "CHCKLST_06_OBLG")
	private Boolean checklist06BenefitsObligated;
	@Column(name = "CHCKLST_07_NTCE")
	private Boolean checklist07NoticeProvided;
	@Column(name = "CHCKLST_08_PNL_PHSN")
	private Boolean checklist08ObligatedPanelOfPhysicians;
	@Column(name = "CHCKLST_27_PNL_PHSN_LAW")
	private Boolean checklist27PanelOfPhysiciansLaw;
	@Column(name = "CHCKLST_09_ALT_PNL_PHSN")
	private Boolean checklist09AnotherPanelOfPhysicians;
	@Column(name = "CHCKLST_10_MED_EXP")
	private Boolean checklist10PastMedicalExpenses;
	@Column(name = "CHCKLST_11_ADD_MED")
	private Boolean checklist11AdditionalMedicalCare;
	@Column(name = "CHCKLST_12_ALT_PHSN")
	private Boolean checklist12AnotherPhysician;
	@Column(name = "CHCKLST_13_TMP_TOT_DSBL")
	private Boolean checklist13TempTotalDisability;
	@Column(name = "CHCKLST_14_TMP_PRT_DSBL")
	private Boolean checklist14TempPartialDisability;
	@Column(name = "CHCKLST_15_COMP_RTE_CRCT")
	private Boolean checklist15CompensationRateCorrect;
	@Column(name = "CHCKLST_16_RSN_DENY")
	private Boolean checklist16ReasonDeny;
	@Column(name = "CHCKLST_161_STA_LIM")
	private Boolean checklist161StatuteLimitations;
	@Column(name = "CHCKLST_162_INTX")
	private Boolean checklist162Intoxication;
	@Column(name = "CHCKLST_163_WFL_MSCT")
	private Boolean checklist163WillfulMisconduct;
	@Column(name = "CHCKLST_164_INTL_MISRP")
	private Boolean checklist164IntentionalMisrepresentation;
	@Column(name = "CHCKLST_165_PRTN_NWORK")
	private Boolean checklist165NonWorkParticipation;
	@Column(name = "CHCKLST_17_ADD_PMNT")
	private Boolean checklist17AdditionalCarePay;
	@Column(name = "CHCKLST_18_RESP_INTR")
	private Boolean checklist18ResponseInterrogatories;
	@Column(name = "CHCKLST_19_DEPOS")
	private Boolean checklist19Deposition;
	@Column(name = "CHCKLST_20_AUTH_MED_REC")
	private Boolean checklist20AuthorizationMedicalRecords;
	@Column(name = "CHCKLST_21_DEPOS_WITNS")
	private Boolean checklist21DepositionWitnesses;
	@Column(name = "CHCKLST_22_MED_DEPOS")
	private Boolean checklist22MedicalDepositions;
	@Column(name = "CHCKLST_23_INDT_MED_EVAL")
	private Boolean checklist23IndependentMedicalEvaluation;
	@Column(name = "CHCKLST_24_EMPL_REC")
	private Boolean checklist24EmploymentRecords;
	@Column(name = "CHCKLST_25_AUTH_REC_PREV")
	private Boolean checklist25AuthorizationPreviousEmployers;
	@Column(name = "CHCKLST_26_LIM_DISC")
	private Boolean checklist26LimitingDiscovery;*/


	public Long getDcnId() {
		return dcnId;
	}

	public Boolean getUefClaimant() {
		return uefClaimant;
	}

	public void setUefClaimant(Boolean uefClaimant) {
		this.uefClaimant = uefClaimant;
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

	
	public Boolean getDcnTempMedicalBenefit() {
		return dcnTempMedicalBenefit;
	}

	public void setDcnTempMedicalBenefit(Boolean dcnTempMedicalBenefit) {
		this.dcnTempMedicalBenefit = dcnTempMedicalBenefit;
	}

	public Boolean getDcnPermMedicalBenefit() {
		return dcnPermMedicalBenefit;
	}

	public void setDcnPermMedicalBenefit(Boolean dcnPermMedicalBenefit) {
		this.dcnPermMedicalBenefit = dcnPermMedicalBenefit;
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
	
	

/*	public Boolean getChecklist01BenefitsJurisdiction() {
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
	}*/

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	@Override
	public String toString() {
		return "DCNEntity [dcnId=" + dcnId + ", claimId=" + claimId
				+ ", bodyPartInjured=" + bodyPartInjured
				+ ", wageStatementFiled=" + wageStatementFiled
				+ ", dcnTempMedicalBenefit=" + dcnTempMedicalBenefit
				+ ", dcnPermMedicalBenefit=" + dcnPermMedicalBenefit
				+ ", compensationRate=" + compensationRate
				+ ", averageWeeklyWage=" + averageWeeklyWage
				+ ", medicalRecordsExchanged=" + medicalRecordsExchanged
				+ ", disputedIssueJurisdication=" + disputedIssueJurisdication
				+ ", disputedIssueMedicalBenefits="
				+ disputedIssueMedicalBenefits
				+ ", disputedIssueTempDisblBenefits="
				+ disputedIssueTempDisblBenefits
				+ ", disputedIssuePermDisblBenefits="
				+ disputedIssuePermDisblBenefits
				+ ", disputedIssueCompensability="
				+ disputedIssueCompensability + ", disputedIssueOther="
				+ disputedIssueOther + ", disputedIssueOtherPageNumber="
				+ disputedIssueOtherPageNumber + ", defenses=" + defenses
				+ ", defensesAdditionalSheets=" + defensesAdditionalSheets
				+ ", defensesAdditionalSheetsNumber="
				+ defensesAdditionalSheetsNumber + "]";
	}

	

	

}
