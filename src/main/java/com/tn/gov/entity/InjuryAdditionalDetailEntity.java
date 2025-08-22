package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity(name = "InjuryAdditionalDetailEntity")
@Table(name = "TNC_CLT_INJURY_ADDL_DETAILS")
public class InjuryAdditionalDetailEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;
	
	@Column(name = "NAICS_CDE")
	private String naicsCode;
	
	@Column(name = "PLCY_NBR")
	private String policyNumber;
	
	@Column(name = "EFCT_BEG_DTE")
	private Date effectiveBeginningDate;
	
	@Column(name = "EXPR_END_DTE")
	private Date expireEndDate;
	
	@Column(name = "PSTL_INJR_SITE")
	private String pstlInjurySite;
	
	@Column(name = "INIT_TMNT")
	private String initTmnt;
	
	@Column(name = "DTE_RPT_TO_CLM_ADMN")
	private Date dateRptToClaimAdmin;
	
	@Column(name = "NBR_OF_DPND")
	private Integer numberOfDependent;
		
	@Column(name = "EMPLM_STA_CDE")
	private String employmentStatusCode;
	
	@Column(name = "EMPLMT_CLS_CDE")
	private String employmentClassCode;
	
	@Column(name = "HIRE_DTE")
	private Date hireDate;
	
	@Column(name = "SLRY_PD_FOR_COMP")
	private String salaryPDForComp;
	
	@Column(name = "CNCL_EFCT_DTE")
	private Date cancelEffectDate;
		
	@Column(name = "MAX_IMPRV_DTE")
	private Date maxImproveDate;
		
	@Column(name = "RTRN_TO_WRK")
	private String returnToWork;
	
	@Column(name = "DTE_CLMNT_RTN_WRK")
	private Date dateClaimantReturnWork;
	
	@Column(name = "CLM_TYP")
	private String claimType;
	
	@Column(name = "AGMT_TO_COMP_CDE")
	private String agreementToCompCode;
	
	@Column(name = "LTE_RSN_CDE")
	private String lteReasonCode;
	
	@Column(name = "AU_FLG")
	private String auFlag;
	
	@Column(name = "DTE_OF_REP")
	private Date dateOfRep;
	
	@Column(name = "USERID")
	private String userId;
	
	@Column(name = "DTE_CRTE")
	private Date dateCreated;
	
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
		
	@Column(name = "DTE_LAST_UPDT")
	private Date dateLastUpdated;


	public Long getClaimTranNumber() {
		return claimTranNumber;
	}


	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}


	public String getNaicsCode() {
		return naicsCode;
	}


	public void setNaicsCode(String naicsCode) {
		this.naicsCode = naicsCode;
	}


	public String getPolicyNumber() {
		return policyNumber;
	}


	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}


	public Date getEffectiveBeginningDate() {
		return effectiveBeginningDate;
	}


	public void setEffectiveBeginningDate(Date effectiveBeginningDate) {
		this.effectiveBeginningDate = effectiveBeginningDate;
	}


	public Date getExpireEndDate() {
		return expireEndDate;
	}


	public void setExpireEndDate(Date expireEndDate) {
		this.expireEndDate = expireEndDate;
	}


	public String getPstlInjurySite() {
		return pstlInjurySite;
	}


	public void setPstlInjurySite(String pstlInjurySite) {
		this.pstlInjurySite = pstlInjurySite;
	}


	public String getInitTmnt() {
		return initTmnt;
	}


	public void setInitTmnt(String initTmnt) {
		this.initTmnt = initTmnt;
	}


	public Date getDateRptToClaimAdmin() {
		return dateRptToClaimAdmin;
	}


	public void setDateRptToClaimAdmin(Date dateRptToClaimAdmin) {
		this.dateRptToClaimAdmin = dateRptToClaimAdmin;
	}


	public Integer getNumberOfDependent() {
		return numberOfDependent;
	}


	public void setNumberOfDependent(Integer numberOfDependent) {
		this.numberOfDependent = numberOfDependent;
	}


	public String getEmploymentStatusCode() {
		return employmentStatusCode;
	}


	public void setEmploymentStatusCode(String employmentStatusCode) {
		this.employmentStatusCode = employmentStatusCode;
	}


	


	public String getEmploymentClassCode() {
		return employmentClassCode;
	}


	public void setEmploymentClassCode(String employmentClassCode) {
		this.employmentClassCode = employmentClassCode;
	}


	public Date getHireDate() {
		return hireDate;
	}


	public void setHireDate(Date hireDate) {
		this.hireDate = hireDate;
	}


	public String getSalaryPDForComp() {
		return salaryPDForComp;
	}


	public void setSalaryPDForComp(String salaryPDForComp) {
		this.salaryPDForComp = salaryPDForComp;
	}


	public Date getCancelEffectDate() {
		return cancelEffectDate;
	}


	public void setCancelEffectDate(Date cancelEffectDate) {
		this.cancelEffectDate = cancelEffectDate;
	}


	public Date getMaxImproveDate() {
		return maxImproveDate;
	}


	public void setMaxImproveDate(Date maxImproveDate) {
		this.maxImproveDate = maxImproveDate;
	}


	public String getReturnToWork() {
		return returnToWork;
	}


	public void setReturnToWork(String returnToWork) {
		this.returnToWork = returnToWork;
	}


	public Date getDateClaimantReturnWork() {
		return dateClaimantReturnWork;
	}


	public void setDateClaimantReturnWork(Date dateClaimantReturnWork) {
		this.dateClaimantReturnWork = dateClaimantReturnWork;
	}


	public String getClaimType() {
		return claimType;
	}


	public void setClaimType(String claimType) {
		this.claimType = claimType;
	}


	public String getAgreementToCompCode() {
		return agreementToCompCode;
	}


	public void setAgreementToCompCode(String agreementToCompCode) {
		this.agreementToCompCode = agreementToCompCode;
	}


	public String getLteReasonCode() {
		return lteReasonCode;
	}


	public void setLteReasonCode(String lteReasonCode) {
		this.lteReasonCode = lteReasonCode;
	}


	public String getAuFlag() {
		return auFlag;
	}


	public void setAuFlag(String auFlag) {
		this.auFlag = auFlag;
	}


	/**
	 * @return the dateOfRep
	 */
	public Date getDateOfRep() {
		return dateOfRep;
	}


	/**
	 * @param dateOfRep the dateOfRep to set
	 */
	public void setDateOfRep(Date dateOfRep) {
		this.dateOfRep = dateOfRep;
	}


	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId = userId;
	}


	public Date getDateCreated() {
		return dateCreated;
	}


	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
	}


	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}


	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}


	public Date getDateLastUpdated() {
		return dateLastUpdated;
	}


	public void setDateLastUpdated(Date dateLastUpdated) {
		this.dateLastUpdated = dateLastUpdated;
	}


	
	
	
}
