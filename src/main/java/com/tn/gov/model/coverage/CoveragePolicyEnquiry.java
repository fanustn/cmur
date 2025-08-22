package com.tn.gov.model.coverage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


import com.tn.gov.model.EmployerAddress;
import com.tn.gov.model.EmployerMaster;


public class CoveragePolicyEnquiry implements Serializable {

	private static final long serialVersionUID = 1L;

	private String dbaNameReported;	

	private Long coverageTranNumber;
	
	private Long covEntityId ;	
	private String fein;
	private Long locationId;

	private Long emprId;
	private Long emprAddrId;
	private String emprName;
	private List<EmployerMaster> emprList = new ArrayList<EmployerMaster>();
	private List<EmployerAddress> emprAddressList = new ArrayList<EmployerAddress>();
	private String emprAddress1;
	private String emprAddress2;
	private String emprStateCode;
	private String emprStateName;
	private Long emprCountyCode;
	private String emprCountyName;
	private String emprCity;
	private Integer emprZip1;
	private Integer emprZip2;
	
	private String ssn;
	
	private String action;

	private String error;
	private Boolean success;
	
	private Date policyEffBeginDate;
	private Integer policyEffBeginYear;
	private String policyEffBeginDateStr;

	private String policyNumber;
	private Date policyExprEndDate;
	private Long coverageEmprId;
	private Long coverageEmprAddrId;
	private Long relatedEmprId;


	public Long getCoverageEmprId() {
		return coverageEmprId;
	}


	public String getPolicyEffBeginDateStr() {
		return policyEffBeginDateStr;
	}


	public void setPolicyEffBeginDateStr(String policyEffBeginDateStr) {
		this.policyEffBeginDateStr = policyEffBeginDateStr;
	}


	public void setCoverageEmprId(Long coverageEmprId) {
		this.coverageEmprId = coverageEmprId;
	}


	public Long getCoverageEmprAddrId() {
		return coverageEmprAddrId;
	}


	public void setCoverageEmprAddrId(Long coverageEmprAddrId) {
		this.coverageEmprAddrId = coverageEmprAddrId;
	}


	public Date getPolicyExprEndDate() {
		return policyExprEndDate;
	}


	public void setPolicyExprEndDate(Date policyExprEndDate) {
		this.policyExprEndDate = policyExprEndDate;
	}


	public String getDbaNameReported() {
		return dbaNameReported;
	}


	public void setDbaNameReported(String dbaNameReported) {
		this.dbaNameReported = dbaNameReported;
	}


	public Long getCoverageTranNumber() {
		return coverageTranNumber;
	}


	public void setCoverageTranNumber(Long coverageTranNumber) {
		this.coverageTranNumber = coverageTranNumber;
	}


	public Long getCovEntityId() {
		return covEntityId;
	}


	public void setCovEntityId(Long covEntityId) {
		this.covEntityId = covEntityId;
	}


	public String getFein() {
		return fein;
	}


	public void setFein(String fein) {
		this.fein = fein;
	}


	public Long getLocationId() {
		return locationId;
	}


	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}


	public Integer getPolicyEffBeginYear() {
		return policyEffBeginYear;
	}


	public void setPolicyEffBeginYear(Integer policyEffBeginYear) {
		this.policyEffBeginYear = policyEffBeginYear;
	}


	public Long getEmprId() {
		return emprId;
	}


	public void setEmprId(Long emprId) {
		this.emprId = emprId;
	}


	public Long getEmprAddrId() {
		return emprAddrId;
	}


	public void setEmprAddrId(Long emprAddrId) {
		this.emprAddrId = emprAddrId;
	}


	public String getEmprName() {
		return emprName;
	}


	public void setEmprName(String emprName) {
		this.emprName = emprName;
	}


	public List<EmployerMaster> getEmprList() {
		return emprList;
	}


	public void setEmprList(List<EmployerMaster> emprList) {
		this.emprList = emprList;
	}


	public List<EmployerAddress> getEmprAddressList() {
		return emprAddressList;
	}


	public void setEmprAddressList(List<EmployerAddress> emprAddressList) {
		this.emprAddressList = emprAddressList;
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


	public String getEmprStateName() {
		return emprStateName;
	}


	public void setEmprStateName(String emprStateName) {
		this.emprStateName = emprStateName;
	}


	public Long getEmprCountyCode() {
		return emprCountyCode;
	}


	public void setEmprCountyCode(Long emprCountyCode) {
		this.emprCountyCode = emprCountyCode;
	}


	public String getEmprCountyName() {
		return emprCountyName;
	}


	public void setEmprCountyName(String emprCountyName) {
		this.emprCountyName = emprCountyName;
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


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	public String getError() {
		return error;
	}


	public void setError(String error) {
		this.error = error;
	}


	public Boolean getSuccess() {
		return success;
	}


	public void setSuccess(Boolean success) {
		this.success = success;
	}


	public Date getPolicyEffBeginDate() {
		return policyEffBeginDate;
	}


	public void setPolicyEffBeginDate(Date policyEffBeginDate) {
		this.policyEffBeginDate = policyEffBeginDate;
	}


	public String getPolicyNumber() {
		return policyNumber;
	}


	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}


	public Long getRelatedEmprId() {
		return relatedEmprId;
	}


	public void setRelatedEmprId(Long relatedEmprId) {
		this.relatedEmprId = relatedEmprId;
	}

	public String getSsn() {
		return ssn;
	}


	public void setSsn(String ssn) {
		this.ssn = ssn;
	}


	@Override
	public String toString() {
		return "CoveragePolicyEnquiry [dbaNameReported=" + dbaNameReported + ", coverageTranNumber="
				+ coverageTranNumber + ", covEntityId=" + covEntityId + ", fein=" + fein + ", locationId=" + locationId
				+ ", emprId=" + emprId + ", emprAddrId=" + emprAddrId + ", emprName=" + emprName + ", emprList="
				+ emprList + ", emprAddressList=" + emprAddressList + ", emprAddress1=" + emprAddress1
				+ ", emprAddress2=" + emprAddress2 + ", emprStateCode=" + emprStateCode + ", emprStateName="
				+ emprStateName + ", emprCountyCode=" + emprCountyCode + ", emprCountyName=" + emprCountyName
				+ ", emprCity=" + emprCity + ", emprZip1=" + emprZip1 + ", emprZip2=" + emprZip2 + ", action=" + action
				+ ", error=" + error + ", success=" + success + ", policyEffBeginDate=" + policyEffBeginDate
				+ ", policyEffBeginYear=" + policyEffBeginYear + ", policyNumber=" + policyNumber
				+ ", policyExprEndDate=" + policyExprEndDate + ", coverageEmprId=" + coverageEmprId
				+ ", coverageEmprAddrId=" + coverageEmprAddrId + ", relatedEmprId=" + relatedEmprId 
				+ "]";
	}
	
	
	

}
