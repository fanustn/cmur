package com.tn.gov.model.coverage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.tn.gov.model.coverage.CarrierAddress;
import com.tn.gov.model.EmployerAddress;
import com.tn.gov.model.EmployerMaster;

/**
 * @author cg10934
 *
 */
public class CoverageEnquiryDetails implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String policyNumber;
	private Date policyEffBeginDate;
	private Date policyExprEndDate;
	private String carrierName;
	private String street1;
	private String street2;
	private String cityName;
	private String stateName;
	private Integer zip1;
	private Integer zip2;
	private String renewalNumber;
	private Long employerId;
	private Long coveragePolicyTranNumber;
	private String employerName;
	private String applicationType;
	private Date stReceivedDate;
	private Long fileTranNumber;
	private Long coverageTranNumber;
	public String getPolicyNumber() {
		return policyNumber;
	}
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}
	public Date getPolicyEffBeginDate() {
		return policyEffBeginDate;
	}
	public void setPolicyEffBeginDate(Date policyEffBeginDate) {
		this.policyEffBeginDate = policyEffBeginDate;
	}
	public Date getPolicyExprEndDate() {
		return policyExprEndDate;
	}
	public void setPolicyExprEndDate(Date policyExprEndDate) {
		this.policyExprEndDate = policyExprEndDate;
	}
	public String getCarrierName() {
		return carrierName;
	}
	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}
	public String getStreet1() {
		return street1;
	}
	public void setStreet1(String street1) {
		this.street1 = street1;
	}
	public String getStreet2() {
		return street2;
	}
	public void setStreet2(String street2) {
		this.street2 = street2;
	}
	public String getCityName() {
		return cityName;
	}
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}
	public Integer getZip1() {
		return zip1;
	}
	public void setZip1(Integer zip1) {
		this.zip1 = zip1;
	}
	public Integer getZip2() {
		return zip2;
	}
	public void setZip2(Integer zip2) {
		this.zip2 = zip2;
	}
	public String getRenewalNumber() {
		return renewalNumber;
	}
	public void setRenewalNumber(String renewalNumber) {
		this.renewalNumber = renewalNumber;
	}
	public Long getEmployerId() {
		return employerId;
	}
	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}
	public Long getCoveragePolicyTranNumber() {
		return coveragePolicyTranNumber;
	}
	public void setCoveragePolicyTranNumber(Long coveragePolicyTranNumber) {
		this.coveragePolicyTranNumber = coveragePolicyTranNumber;
	}
	public String getEmployerName() {
		return employerName;
	}
	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}
	public String getApplicationType() {
		return applicationType;
	}
	public void setApplicationType(String applicationType) {
		this.applicationType = applicationType;
	}
	public Date getStReceivedDate() {
		return stReceivedDate;
	}
	public void setStReceivedDate(Date stReceivedDate) {
		this.stReceivedDate = stReceivedDate;
	}
	public Long getFileTranNumber() {
		return fileTranNumber;
	}
	public void setFileTranNumber(Long fileTranNumber) {
		this.fileTranNumber = fileTranNumber;
	}
	public Long getCoverageTranNumber() {
		return coverageTranNumber;
	}
	public void setCoverageTranNumber(Long coverageTranNumber) {
		this.coverageTranNumber = coverageTranNumber;
	}
	@Override
	public String toString() {
		return "CoverageEnquiryDetails [policyNumber=" + policyNumber + ", policyEffBeginDate=" + policyEffBeginDate
				+ ", policyExprEndDate=" + policyExprEndDate + ", carrierName=" + carrierName + ", street1=" + street1
				+ ", street2=" + street2 + ", cityName=" + cityName + ", stateName=" + stateName + ", zip1=" + zip1
				+ ", zip2=" + zip2 + ", renewalNumber=" + renewalNumber + ", employerId=" + employerId
				+ ", coveragePolicyTranNumber=" + coveragePolicyTranNumber + ", employerName=" + employerName
				+ ", applicationType=" + applicationType + ", stReceivedDate=" + stReceivedDate + ", fileTranNumber="
				+ fileTranNumber + ", coverageTranNumber=" + coverageTranNumber + "]";
	}
	
	
	

}
