package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;

public class FroiMain implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	private Long claimTransNumber;
	
	private Long stFileNumber;
	
	private Integer stFileYr;
	
	private Date dtOfInjury;
	private Date dob;
	
	private Long ssn;
	private String securityId;
	private String maskedSSN;
	
	private String employeeFirstName;
	
	private String employeeMiddleName;
	
	private String employeeLastName;
	
	private Integer ediFlag;
	
	private String claimSource;
	
	private String insuredName;
	
	private String insurerClaimNumber;
	
	private Date receivedDate;
	
	private Integer ctnGinInd;
	
	private Integer coalMnerInd;
	
	private String c20FormSta;
	private String clmSta;
	private String mdul_id;

	private boolean success;
	private String error;
	@Transient
	private String action;
	
	private String claimantFirstName;
	
	private String claimantMiddleName;
	
	private String claimantLastName;
	
	private Long noteLogId;
	
	
	
	
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getClaimantFirstName() {
		return claimantFirstName;
	}
	public void setClaimantFirstName(String claimantFirstName) {
		this.claimantFirstName = claimantFirstName;
	}
	public String getClaimantMiddleName() {
		return claimantMiddleName;
	}
	public void setClaimantMiddleName(String claimantMiddleName) {
		this.claimantMiddleName = claimantMiddleName;
	}
	public String getClaimantLastName() {
		return claimantLastName;
	}
	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}
	public String getEmployeeMiddleName() {
		return employeeMiddleName;
	}
	public void setEmployeeMiddleName(String employeeMiddleName) {
		this.employeeMiddleName = employeeMiddleName;
	}
	public String getEmployeeFirstName() {
		return employeeFirstName;
	}
	public void setEmployeeFirstName(String employeeFirstName) {
		this.employeeFirstName = employeeFirstName;
	}
	public String getEmployeeLastName() {
		return employeeLastName;
	}
	public void setEmployeeLastName(String employeeLastName) {
		this.employeeLastName = employeeLastName;
	}
	public Long getClaimTransNumber() {
		return claimTransNumber;
	}
	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
	}
	
	
	
	public String getSecurityId() {
		return securityId;
	}
	public void setSecurityId(String securityId) {
		this.securityId = securityId;
	}
	public Long getStFileNumber() {
		return stFileNumber;
	}
	public void setStFileNumber(Long stFileNumber) {
		this.stFileNumber = stFileNumber;
	}
	
	
	
	public Integer getStFileYr() {
		return stFileYr;
	}
	public void setStFileYr(Integer stFileYr) {
		this.stFileYr = stFileYr;
	}
	public Date getDtOfInjury() {
		return dtOfInjury;
	}
	public void setDtOfInjury(Date dtOfInjury) {
		this.dtOfInjury = dtOfInjury;
	}
	public Long getSsn() {
		return ssn;
	}
	public void setSsn(Long ssn) {
		this.ssn = ssn;
	}
	public Integer getEdiFlag() {
		return ediFlag;
	}
	public void setEdiFlag(Integer ediFlag) {
		this.ediFlag = ediFlag;
	}
	public String getClaimSource() {
		return claimSource;
	}
	public void setClaimSource(String claimSource) {
		this.claimSource = claimSource;
	}
	public String getInsuredName() {
		return insuredName;
	}
	public void setInsuredName(String insuredName) {
		this.insuredName = insuredName;
	}
	public String getInsurerClaimNumber() {
		return insurerClaimNumber;
	}
	public void setInsurerClaimNumber(String insurerClaimNumber) {
		this.insurerClaimNumber = insurerClaimNumber;
	}
	public Date getReceivedDate() {
		return receivedDate;
	}
	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}
	public Integer getCtnGinInd() {
		return ctnGinInd;
	}
	public void setCtnGinInd(Integer ctnGinInd) {
		this.ctnGinInd = ctnGinInd;
	}
	public Integer getCoalMnerInd() {
		return coalMnerInd;
	}
	public void setCoalMnerInd(Integer coalMnerInd) {
		this.coalMnerInd = coalMnerInd;
	}
	public String getC20FormSta() {
		return c20FormSta;
	}
	public void setC20FormSta(String c20FormSta) {
		this.c20FormSta = c20FormSta;
	}
	public String getClmSta() {
		return clmSta;
	}
	public void setClmSta(String clmSta) {
		this.clmSta = clmSta;
	}
	public String getMdul_id() {
		return mdul_id;
	}
	public void setMdul_id(String mdul_id) {
		this.mdul_id = mdul_id;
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
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	public String getMaskedSSN() {
		//commented maskedSSN
	/*	if(null != ssn){
			String ssnStr = ssn.toString();
			if(null != ssnStr && ssnStr.length() == 9){
				maskedSSN = "***-**-" + ssnStr.substring((ssnStr.length())-4);
			}else if(null != ssnStr && (ssnStr.length() != 9)){
				maskedSSN =ssnStr;
			}else{
				maskedSSN ="";
			}
	    
		}else{
			maskedSSN ="";
		}*/
		
		if(null != ssn){
			 maskedSSN = ssn.toString();
		
		}else{
			maskedSSN ="";
		}
	
		return maskedSSN;
	}
	public void setMaskedSSN(String maskedSSN) {
		this.maskedSSN = maskedSSN;
	}
	public Long getNoteLogId() {
		return noteLogId;
	}
	public void setNoteLogId(Long noteLogId) {
		this.noteLogId = noteLogId;
	}
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "FroiMain [claimTransNumber=" + claimTransNumber + ", stFileNumber=" + stFileNumber + ", stFileYr="
				+ stFileYr + ", dtOfInjury=" + dtOfInjury + ", ssn=" + ssn + ", maskedSSN=" + maskedSSN
				+ ", employeeFirstName=" + employeeFirstName + ", employeeMiddleName=" + employeeMiddleName
				+ ", employeeLastName=" + employeeLastName + ", ediFlag=" + ediFlag + ", claimSource=" + claimSource
				+ ", insuredName=" + insuredName + ", insurerClaimNumber=" + insurerClaimNumber + ", receivedDate="
				+ receivedDate + ", ctnGinInd=" + ctnGinInd + ", coalMnerInd=" + coalMnerInd + ", c20FormSta="
				+ c20FormSta + ", clmSta=" + clmSta + ", mdul_id=" + mdul_id + ", success=" + success + ", error="
				+ error + ", action=" + action + ", claimantFirstName=" + claimantFirstName + ", claimantMiddleName="
				+ claimantMiddleName + ", claimantLastName=" + claimantLastName + "]";
	}
	

}
