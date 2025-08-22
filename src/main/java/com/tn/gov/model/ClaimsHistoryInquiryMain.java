package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.lang.StringUtils;


public class ClaimsHistoryInquiryMain implements Serializable {

	private static final long serialVersionUID = 8054592L;

	private Long claimTranNumber;
	private Long stateFileNumber;
	private Integer stateFileYear;
	private Date dateOfInjury;
	private String dateOfInjurySt;
	private String dob;
	private String injuryEmployeeSsn;
	private Long emprAddrId;
	private String clmEmprNme;
	private String fein;
	
	private String emprAddress1;
	private String emprAddress2;
	private String emprStateCode;
	private Long emprCountyCode;
	private String emprCity;
	private Integer emprZip1;
	private Integer emprZip2;
	
	private Long injuryClaimantId;

	private String injuryEmployeeFirstName;
	private String injuryEmployeeMiddleInitital;
	private String injuryEmployeeLastName;
	private Long claimantId;
	
	private String claimantFirstName;
	private String claimantMiddleInitial;
	private String claimantLastName;
	private String claimantAddress1;
	private String claimantAddress2;
	private String claimantCity;
	private String claimantStateCode;
	private Integer claimantZip1;	
	private Integer claimantZip2;
	private Integer claimantCounty;
	private String claimStatus;
	private String claimSource;
	private String insurerClaimNumber;
	private Long employerId;
	private Integer ediFlag;
	private String insuredName;
	private String selfInsuredInd;
	private String securityId;
	private String maskedSSN;
	
	private Integer selected;
	private boolean success;
	private String error;
	
	private String mergeMessage = "This Claim has been merged to Claim Transaction Number # ";
	private Long mergedClaimTranNumber;
	private Long finalMergedClaimTranNumber;
	private String finalMergeMessage = "This Claim has been finally merged to Claim Transaction Number # ";
	private String finalMergeMessageSFN = " and  SFN/SFY: ";

	private Long finalMergedSFN;
	private Integer finalMergedSFY;
	
	
	public String getFinalMergeMessageSFN() {
		return finalMergeMessageSFN;
	}
	public void setFinalMergeMessageSFN(String finalMergeMessageSFN) {
		this.finalMergeMessageSFN = finalMergeMessageSFN;
	}
	public Long getFinalMergedSFN() {
		return finalMergedSFN;
	}
	public void setFinalMergedSFN(Long finalMergedSFN) {
		this.finalMergedSFN = finalMergedSFN;
	}
	public Integer getFinalMergedSFY() {
		return finalMergedSFY;
	}
	public void setFinalMergedSFY(Integer finalMergedSFY) {
		this.finalMergedSFY = finalMergedSFY;
	}
	public String getFinalMergeMessage() {
		return finalMergeMessage;
	}
	public void setFinalMergeMessage(String finalMergeMessage) {
		this.finalMergeMessage = finalMergeMessage;
	}
	public Long getMergedClaimTranNumber() {
		return mergedClaimTranNumber;
	}
	public void setMergedClaimTranNumber(Long mergedClaimTranNumber) {
		this.mergedClaimTranNumber = mergedClaimTranNumber;
	}
	public String getMergeMessage() {
		return mergeMessage;
	}
	public void setMergeMessage(String mergeMessage) {
		this.mergeMessage = mergeMessage;
	}
	public Long getFinalMergedClaimTranNumber() {
		return finalMergedClaimTranNumber;
	}
	public void setFinalMergedClaimTranNumber(Long finalMergedClaimTranNumber) {
		this.finalMergedClaimTranNumber = finalMergedClaimTranNumber;
	}
	public Integer getSelected() {
		return selected;
	}
	public void setSelected(Integer selected) {
		this.selected = selected;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public Long getClaimTranNumber() {
		return claimTranNumber;
	}
	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}
	public Long getStateFileNumber() {
		return stateFileNumber;
	}
	public void setStateFileNumber(Long stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}
	public Integer getStateFileYear() {
		return stateFileYear;
	}
	public void setStateFileYear(Integer stateFileYear) {
		this.stateFileYear = stateFileYear;
	}
	public Date getDateOfInjury() {
		return dateOfInjury;
	}
	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}
	public String getDateOfInjurySt() {
		return dateOfInjurySt;
	}
	public void setDateOfInjurySt(String dateOfInjurySt) {
		this.dateOfInjurySt = dateOfInjurySt;
	}
	public String getInjuryEmployeeSsn() {
		return injuryEmployeeSsn;
	}
	public void setInjuryEmployeeSsn(String injuryEmployeeSsn) {
		this.injuryEmployeeSsn = injuryEmployeeSsn;
	}
	public Long getEmprAddrId() {
		return emprAddrId;
	}
	public void setEmprAddrId(Long emprAddrId) {
		this.emprAddrId = emprAddrId;
	}
	public String getClmEmprNme() {
		return clmEmprNme;
	}
	public void setClmEmprNme(String clmEmprNme) {
		this.clmEmprNme = clmEmprNme;
	}
	public String getFein() {
		return fein;
	}
	public void setFein(String fein) {
		this.fein = fein;
	}
	public String getEmprAddress1() {
		return emprAddress1;
	}
	public void setEmprAddress1(String emprAddress1) {
		this.emprAddress1 = emprAddress1;
	}
	public String getEmprAddress2() {
		return emprAddress2;
	}
	public void setEmprAddress2(String emprAddress2) {
		this.emprAddress2 = emprAddress2;
	}
	public String getEmprStateCode() {
		return emprStateCode;
	}
	public void setEmprStateCode(String emprStateCode) {
		this.emprStateCode = emprStateCode;
	}
	public Long getEmprCountyCode() {
		return emprCountyCode;
	}
	public void setEmprCountyCode(Long emprCountyCode) {
		this.emprCountyCode = emprCountyCode;
	}
	public String getEmprCity() {
		return emprCity;
	}
	public void setEmprCity(String emprCity) {
		this.emprCity = emprCity;
	}
	public Integer getEmprZip1() {
		return emprZip1;
	}
	public void setEmprZip1(Integer emprZip1) {
		this.emprZip1 = emprZip1;
	}
	public Integer getEmprZip2() {
		return emprZip2;
	}
	public void setEmprZip2(Integer emprZip2) {
		this.emprZip2 = emprZip2;
	}
	public Long getInjuryClaimantId() {
		return injuryClaimantId;
	}
	public void setInjuryClaimantId(Long injuryClaimantId) {
		this.injuryClaimantId = injuryClaimantId;
	}
	public String getInjuryEmployeeFirstName() {
		return injuryEmployeeFirstName;
	}
	public void setInjuryEmployeeFirstName(String injuryEmployeeFirstName) {
		this.injuryEmployeeFirstName = injuryEmployeeFirstName;
	}
	public String getInjuryEmployeeMiddleInitital() {
		return injuryEmployeeMiddleInitital;
	}
	public void setInjuryEmployeeMiddleInitital(String injuryEmployeeMiddleInitital) {
		this.injuryEmployeeMiddleInitital = injuryEmployeeMiddleInitital;
	}
	public String getInjuryEmployeeLastName() {
		return injuryEmployeeLastName;
	}
	public void setInjuryEmployeeLastName(String injuryEmployeeLastName) {
		this.injuryEmployeeLastName = injuryEmployeeLastName;
	}
	public Long getClaimantId() {
		return claimantId;
	}
	public void setClaimantId(Long claimantId) {
		this.claimantId = claimantId;
	}
	public String getClaimantFirstName() {
		return claimantFirstName;
	}
	public void setClaimantFirstName(String claimantFirstName) {
		this.claimantFirstName = claimantFirstName;
	}
	public String getClaimantMiddleInitial() {
		return claimantMiddleInitial;
	}
	public void setClaimantMiddleInitial(String claimantMiddleInitial) {
		this.claimantMiddleInitial = claimantMiddleInitial;
	}
	public String getClaimantLastName() {
		return claimantLastName;
	}
	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}
	public String getClaimantAddress1() {
		return claimantAddress1;
	}
	public void setClaimantAddress1(String claimantAddress1) {
		this.claimantAddress1 = claimantAddress1;
	}
	public String getClaimantAddress2() {
		return claimantAddress2;
	}
	public void setClaimantAddress2(String claimantAddress2) {
		this.claimantAddress2 = claimantAddress2;
	}
	public String getClaimantCity() {
		return claimantCity;
	}
	public void setClaimantCity(String claimantCity) {
		this.claimantCity = claimantCity;
	}
	public String getClaimantStateCode() {
		return claimantStateCode;
	}
	public void setClaimantStateCode(String claimantStateCode) {
		this.claimantStateCode = claimantStateCode;
	}
	public Integer getClaimantZip1() {
		return claimantZip1;
	}
	public void setClaimantZip1(Integer claimantZip1) {
		this.claimantZip1 = claimantZip1;
	}
	public Integer getClaimantZip2() {
		return claimantZip2;
	}
	public void setClaimantZip2(Integer claimantZip2) {
		this.claimantZip2 = claimantZip2;
	}
	public Integer getClaimantCounty() {
		return claimantCounty;
	}
	public void setClaimantCounty(Integer claimantCounty) {
		this.claimantCounty = claimantCounty;
	}
	public String getClaimStatus() {
		return claimStatus;
	}
	public void setClaimStatus(String claimStatus) {
		this.claimStatus = claimStatus;
	}
	public String getClaimSource() {
		return claimSource;
	}
	public void setClaimSource(String claimSource) {
		this.claimSource = claimSource;
	}
	public String getInsurerClaimNumber() {
		return insurerClaimNumber;
	}
	public void setInsurerClaimNumber(String insurerClaimNumber) {
		this.insurerClaimNumber = insurerClaimNumber;
	}
	public Long getEmployerId() {
		return employerId;
	}
	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}
	public Integer getEdiFlag() {
		return ediFlag;
	}
	public void setEdiFlag(Integer ediFlag) {
		this.ediFlag = ediFlag;
	}
	public String getInsuredName() {
		return insuredName;
	}
	public void setInsuredName(String insuredName) {
		this.insuredName = insuredName;
	}
	public String getSelfInsuredInd() {
		return selfInsuredInd;
	}
	public void setSelfInsuredInd(String selfInsuredInd) {
		this.selfInsuredInd = selfInsuredInd;
	}
	public String getSecurityId() {
		return securityId;
	}
	public void setSecurityId(String securityId) {
		this.securityId = securityId;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((claimSource == null) ? 0 : claimSource.hashCode());
		result = prime * result + ((claimStatus == null) ? 0 : claimStatus.hashCode());
		result = prime * result + ((claimTranNumber == null) ? 0 : claimTranNumber.hashCode());
		result = prime * result + ((claimantAddress1 == null) ? 0 : claimantAddress1.hashCode());
		result = prime * result + ((claimantAddress2 == null) ? 0 : claimantAddress2.hashCode());
		result = prime * result + ((claimantCity == null) ? 0 : claimantCity.hashCode());
		result = prime * result + ((claimantCounty == null) ? 0 : claimantCounty.hashCode());
		result = prime * result + ((claimantFirstName == null) ? 0 : claimantFirstName.hashCode());
		result = prime * result + ((claimantId == null) ? 0 : claimantId.hashCode());
		result = prime * result + ((claimantLastName == null) ? 0 : claimantLastName.hashCode());
		result = prime * result + ((claimantMiddleInitial == null) ? 0 : claimantMiddleInitial.hashCode());
		result = prime * result + ((claimantStateCode == null) ? 0 : claimantStateCode.hashCode());
		result = prime * result + ((claimantZip1 == null) ? 0 : claimantZip1.hashCode());
		result = prime * result + ((claimantZip2 == null) ? 0 : claimantZip2.hashCode());
		result = prime * result + ((clmEmprNme == null) ? 0 : clmEmprNme.hashCode());
		result = prime * result + ((dateOfInjury == null) ? 0 : dateOfInjury.hashCode());
		result = prime * result + ((dateOfInjurySt == null) ? 0 : dateOfInjurySt.hashCode());
		result = prime * result + ((ediFlag == null) ? 0 : ediFlag.hashCode());
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((emprAddrId == null) ? 0 : emprAddrId.hashCode());
		result = prime * result + ((emprAddress1 == null) ? 0 : emprAddress1.hashCode());
		result = prime * result + ((emprAddress2 == null) ? 0 : emprAddress2.hashCode());
		result = prime * result + ((emprCity == null) ? 0 : emprCity.hashCode());
		result = prime * result + ((emprCountyCode == null) ? 0 : emprCountyCode.hashCode());
		result = prime * result + ((emprStateCode == null) ? 0 : emprStateCode.hashCode());
		result = prime * result + ((emprZip1 == null) ? 0 : emprZip1.hashCode());
		result = prime * result + ((emprZip2 == null) ? 0 : emprZip2.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((fein == null) ? 0 : fein.hashCode());
		result = prime * result + ((finalMergeMessage == null) ? 0 : finalMergeMessage.hashCode());
		result = prime * result + ((finalMergedClaimTranNumber == null) ? 0 : finalMergedClaimTranNumber.hashCode());
		result = prime * result + ((finalMergedSFN == null) ? 0 : finalMergedSFN.hashCode());
		result = prime * result + ((finalMergedSFY == null) ? 0 : finalMergedSFY.hashCode());
		result = prime * result + ((injuryClaimantId == null) ? 0 : injuryClaimantId.hashCode());
		result = prime * result + ((injuryEmployeeFirstName == null) ? 0 : injuryEmployeeFirstName.hashCode());
		result = prime * result + ((injuryEmployeeLastName == null) ? 0 : injuryEmployeeLastName.hashCode());
		result = prime * result
				+ ((injuryEmployeeMiddleInitital == null) ? 0 : injuryEmployeeMiddleInitital.hashCode());
		result = prime * result + ((injuryEmployeeSsn == null) ? 0 : injuryEmployeeSsn.hashCode());
		result = prime * result + ((insuredName == null) ? 0 : insuredName.hashCode());
		result = prime * result + ((insurerClaimNumber == null) ? 0 : insurerClaimNumber.hashCode());
		result = prime * result + ((maskedSSN == null) ? 0 : maskedSSN.hashCode());
		result = prime * result + ((mergeMessage == null) ? 0 : mergeMessage.hashCode());
		result = prime * result + ((mergedClaimTranNumber == null) ? 0 : mergedClaimTranNumber.hashCode());
		result = prime * result + ((selected == null) ? 0 : selected.hashCode());
		result = prime * result + ((selfInsuredInd == null) ? 0 : selfInsuredInd.hashCode());
		result = prime * result + ((securityId == null) ? 0 : securityId.hashCode());
		result = prime * result + ((stateFileNumber == null) ? 0 : stateFileNumber.hashCode());
		result = prime * result + ((stateFileYear == null) ? 0 : stateFileYear.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ClaimsHistoryInquiryMain other = (ClaimsHistoryInquiryMain) obj;
		if (claimSource == null) {
			if (other.claimSource != null)
				return false;
		} else if (!claimSource.equals(other.claimSource))
			return false;
		if (claimStatus == null) {
			if (other.claimStatus != null)
				return false;
		} else if (!claimStatus.equals(other.claimStatus))
			return false;
		if (claimTranNumber == null) {
			if (other.claimTranNumber != null)
				return false;
		} else if (!claimTranNumber.equals(other.claimTranNumber))
			return false;
		if (claimantAddress1 == null) {
			if (other.claimantAddress1 != null)
				return false;
		} else if (!claimantAddress1.equals(other.claimantAddress1))
			return false;
		if (claimantAddress2 == null) {
			if (other.claimantAddress2 != null)
				return false;
		} else if (!claimantAddress2.equals(other.claimantAddress2))
			return false;
		if (claimantCity == null) {
			if (other.claimantCity != null)
				return false;
		} else if (!claimantCity.equals(other.claimantCity))
			return false;
		if (claimantCounty == null) {
			if (other.claimantCounty != null)
				return false;
		} else if (!claimantCounty.equals(other.claimantCounty))
			return false;
		if (claimantFirstName == null) {
			if (other.claimantFirstName != null)
				return false;
		} else if (!claimantFirstName.equals(other.claimantFirstName))
			return false;
		if (claimantId == null) {
			if (other.claimantId != null)
				return false;
		} else if (!claimantId.equals(other.claimantId))
			return false;
		if (claimantLastName == null) {
			if (other.claimantLastName != null)
				return false;
		} else if (!claimantLastName.equals(other.claimantLastName))
			return false;
		if (claimantMiddleInitial == null) {
			if (other.claimantMiddleInitial != null)
				return false;
		} else if (!claimantMiddleInitial.equals(other.claimantMiddleInitial))
			return false;
		if (claimantStateCode == null) {
			if (other.claimantStateCode != null)
				return false;
		} else if (!claimantStateCode.equals(other.claimantStateCode))
			return false;
		if (claimantZip1 == null) {
			if (other.claimantZip1 != null)
				return false;
		} else if (!claimantZip1.equals(other.claimantZip1))
			return false;
		if (claimantZip2 == null) {
			if (other.claimantZip2 != null)
				return false;
		} else if (!claimantZip2.equals(other.claimantZip2))
			return false;
		if (clmEmprNme == null) {
			if (other.clmEmprNme != null)
				return false;
		} else if (!clmEmprNme.equals(other.clmEmprNme))
			return false;
		if (dateOfInjury == null) {
			if (other.dateOfInjury != null)
				return false;
		} else if (!dateOfInjury.equals(other.dateOfInjury))
			return false;
		if (dateOfInjurySt == null) {
			if (other.dateOfInjurySt != null)
				return false;
		} else if (!dateOfInjurySt.equals(other.dateOfInjurySt))
			return false;
		if (ediFlag == null) {
			if (other.ediFlag != null)
				return false;
		} else if (!ediFlag.equals(other.ediFlag))
			return false;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (emprAddrId == null) {
			if (other.emprAddrId != null)
				return false;
		} else if (!emprAddrId.equals(other.emprAddrId))
			return false;
		if (emprAddress1 == null) {
			if (other.emprAddress1 != null)
				return false;
		} else if (!emprAddress1.equals(other.emprAddress1))
			return false;
		if (emprAddress2 == null) {
			if (other.emprAddress2 != null)
				return false;
		} else if (!emprAddress2.equals(other.emprAddress2))
			return false;
		if (emprCity == null) {
			if (other.emprCity != null)
				return false;
		} else if (!emprCity.equals(other.emprCity))
			return false;
		if (emprCountyCode == null) {
			if (other.emprCountyCode != null)
				return false;
		} else if (!emprCountyCode.equals(other.emprCountyCode))
			return false;
		if (emprStateCode == null) {
			if (other.emprStateCode != null)
				return false;
		} else if (!emprStateCode.equals(other.emprStateCode))
			return false;
		if (emprZip1 == null) {
			if (other.emprZip1 != null)
				return false;
		} else if (!emprZip1.equals(other.emprZip1))
			return false;
		if (emprZip2 == null) {
			if (other.emprZip2 != null)
				return false;
		} else if (!emprZip2.equals(other.emprZip2))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (fein == null) {
			if (other.fein != null)
				return false;
		} else if (!fein.equals(other.fein))
			return false;
		if (finalMergeMessage == null) {
			if (other.finalMergeMessage != null)
				return false;
		} else if (!finalMergeMessage.equals(other.finalMergeMessage))
			return false;
		if (finalMergedClaimTranNumber == null) {
			if (other.finalMergedClaimTranNumber != null)
				return false;
		} else if (!finalMergedClaimTranNumber.equals(other.finalMergedClaimTranNumber))
			return false;
		if (finalMergedSFN == null) {
			if (other.finalMergedSFN != null)
				return false;
		} else if (!finalMergedSFN.equals(other.finalMergedSFN))
			return false;
		if (finalMergedSFY == null) {
			if (other.finalMergedSFY != null)
				return false;
		} else if (!finalMergedSFY.equals(other.finalMergedSFY))
			return false;
		if (injuryClaimantId == null) {
			if (other.injuryClaimantId != null)
				return false;
		} else if (!injuryClaimantId.equals(other.injuryClaimantId))
			return false;
		if (injuryEmployeeFirstName == null) {
			if (other.injuryEmployeeFirstName != null)
				return false;
		} else if (!injuryEmployeeFirstName.equals(other.injuryEmployeeFirstName))
			return false;
		if (injuryEmployeeLastName == null) {
			if (other.injuryEmployeeLastName != null)
				return false;
		} else if (!injuryEmployeeLastName.equals(other.injuryEmployeeLastName))
			return false;
		if (injuryEmployeeMiddleInitital == null) {
			if (other.injuryEmployeeMiddleInitital != null)
				return false;
		} else if (!injuryEmployeeMiddleInitital.equals(other.injuryEmployeeMiddleInitital))
			return false;
		if (injuryEmployeeSsn == null) {
			if (other.injuryEmployeeSsn != null)
				return false;
		} else if (!injuryEmployeeSsn.equals(other.injuryEmployeeSsn))
			return false;
		if (insuredName == null) {
			if (other.insuredName != null)
				return false;
		} else if (!insuredName.equals(other.insuredName))
			return false;
		if (insurerClaimNumber == null) {
			if (other.insurerClaimNumber != null)
				return false;
		} else if (!insurerClaimNumber.equals(other.insurerClaimNumber))
			return false;
		if (maskedSSN == null) {
			if (other.maskedSSN != null)
				return false;
		} else if (!maskedSSN.equals(other.maskedSSN))
			return false;
		if (mergeMessage == null) {
			if (other.mergeMessage != null)
				return false;
		} else if (!mergeMessage.equals(other.mergeMessage))
			return false;
		if (mergedClaimTranNumber == null) {
			if (other.mergedClaimTranNumber != null)
				return false;
		} else if (!mergedClaimTranNumber.equals(other.mergedClaimTranNumber))
			return false;
		if (selected == null) {
			if (other.selected != null)
				return false;
		} else if (!selected.equals(other.selected))
			return false;
		if (selfInsuredInd == null) {
			if (other.selfInsuredInd != null)
				return false;
		} else if (!selfInsuredInd.equals(other.selfInsuredInd))
			return false;
		if (securityId == null) {
			if (other.securityId != null)
				return false;
		} else if (!securityId.equals(other.securityId))
			return false;
		if (stateFileNumber == null) {
			if (other.stateFileNumber != null)
				return false;
		} else if (!stateFileNumber.equals(other.stateFileNumber))
			return false;
		if (stateFileYear == null) {
			if (other.stateFileYear != null)
				return false;
		} else if (!stateFileYear.equals(other.stateFileYear))
			return false;
		if (success != other.success)
			return false;
		return true;
	}
	@Override
	public String toString() {
		return "ClaimsHistoryInquiryMain [claimTranNumber=" + claimTranNumber + ", stateFileNumber=" + stateFileNumber
				+ ", stateFileYear=" + stateFileYear + ", dateOfInjury=" + dateOfInjury + ", dateOfInjurySt="
				+ dateOfInjurySt + ", injuryEmployeeSsn=" + injuryEmployeeSsn + ", emprAddrId=" + emprAddrId
				+ ", clmEmprNme=" + clmEmprNme + ", fein=" + fein + ", emprAddress1=" + emprAddress1 + ", emprAddress2="
				+ emprAddress2 + ", emprStateCode=" + emprStateCode + ", emprCountyCode=" + emprCountyCode
				+ ", emprCity=" + emprCity + ", emprZip1=" + emprZip1 + ", emprZip2=" + emprZip2 + ", injuryClaimantId="
				+ injuryClaimantId + ", injuryEmployeeFirstName=" + injuryEmployeeFirstName
				+ ", injuryEmployeeMiddleInitital=" + injuryEmployeeMiddleInitital + ", injuryEmployeeLastName="
				+ injuryEmployeeLastName + ", claimantId=" + claimantId + ", claimantFirstName=" + claimantFirstName
				+ ", claimantMiddleInitial=" + claimantMiddleInitial + ", claimantLastName=" + claimantLastName
				+ ", claimantAddress1=" + claimantAddress1 + ", claimantAddress2=" + claimantAddress2
				+ ", claimantCity=" + claimantCity + ", claimantStateCode=" + claimantStateCode + ", claimantZip1="
				+ claimantZip1 + ", claimantZip2=" + claimantZip2 + ", claimantCounty=" + claimantCounty
				+ ", claimStatus=" + claimStatus + ", claimSource=" + claimSource + ", insurerClaimNumber="
				+ insurerClaimNumber + ", employerId=" + employerId + ", ediFlag=" + ediFlag + ", insuredName="
				+ insuredName + ", selfInsuredInd=" + selfInsuredInd + ", securityId=" + securityId 
				+ ", maskedSSN=" + maskedSSN + ", selected="
				+ selected + ", success=" + success + ", error=" + error + ", mergeMessage=" + mergeMessage
				+ ", mergedClaimTranNumber=" + mergedClaimTranNumber + ", finalMergedClaimTranNumber="
				+ finalMergedClaimTranNumber + ", finalMergeMessage=" + finalMergeMessage + ", finalMergeMessageSFN="
				+ finalMergeMessageSFN + ", finalMergedSFN=" + finalMergedSFN + ", finalMergedSFY=" + finalMergedSFY
				+ "]";
	}
	
	public String getMaskedSSN() {
	/*	
		if(StringUtils.isNotEmpty(injuryEmployeeSsn)){
		
			if(null != injuryEmployeeSsn && injuryEmployeeSsn.length() == 9){
				maskedSSN = "***-**-" + injuryEmployeeSsn.substring((injuryEmployeeSsn.length())-4);
			}else if(null != injuryEmployeeSsn && (injuryEmployeeSsn.length() != 9)){
				maskedSSN =injuryEmployeeSsn;
			}else{
				maskedSSN ="";
			}
	    
		}else{
			maskedSSN ="";
		}*/
		
		if(null != injuryEmployeeSsn){
			 maskedSSN = injuryEmployeeSsn.toString();
		
		}else{
			maskedSSN ="";
		}
	
		return maskedSSN;
	}
	public void setMaskedSSN(String maskedSSN) {
		this.maskedSSN = maskedSSN;
	}

	
	

}
