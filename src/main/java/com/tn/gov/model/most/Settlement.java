package com.tn.gov.model.most;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class Settlement implements Serializable {

	private static final long serialVersionUID = 3160730986478072682L;
	
	private Long rsaId;
	private String approvalLocation;
	private String approvalType;
	private String nameOfJudge;
	private Long employeeAttorneyId;
	private String employeeAttyName;
	private Long employerAttorneyId;
	private String employerAttyName;
	private String carrierAdjusterName;
	private String tpaAdjusterName;
	private BigDecimal paymentAmount;
	private Date datePaid;
	private Date dateApproved;
	private String approvalTime;
	private String approvalAMPM;
	private String approvalTimeZone;
	private Integer courtFeePaid;
	private String error;	
	private Boolean success;
	private String action;
	
	public Long getRsaId() {
		return rsaId;
	}

	public void setRsaId(Long rsaId) {
		this.rsaId = rsaId;
	}

	public String getApprovalLocation() {
		return approvalLocation;
	}

	public void setApprovalLocation(String approvalLocation) {
		this.approvalLocation = approvalLocation;
	}

	public String getApprovalType() {
		return approvalType;
	}

	public void setApprovalType(String approvalType) {
		this.approvalType = approvalType;
	}

	public String getNameOfJudge() {
		return nameOfJudge;
	}

	public void setNameOfJudge(String nameOfJudge) {
		this.nameOfJudge = nameOfJudge;
	}
		
	public Long getEmployeeAttorneyId() {
		return employeeAttorneyId;
	}

	public void setEmployeeAttorneyId(Long employeeAttorneyId) {
		this.employeeAttorneyId = employeeAttorneyId;
	}

	public String getEmployeeAttyName() {
		return employeeAttyName;
	}

	public void setEmployeeAttyName(String employeeAttyName) {
		this.employeeAttyName = employeeAttyName;
	}

	public Long getEmployerAttorneyId() {
		return employerAttorneyId;
	}

	public void setEmployerAttorneyId(Long employerAttorneyId) {
		this.employerAttorneyId = employerAttorneyId;
	}

	public String getEmployerAttyName() {
		return employerAttyName;
	}

	public void setEmployerAttyName(String employerAttyName) {
		this.employerAttyName = employerAttyName;
	}

	public String getCarrierAdjusterName() {
		return carrierAdjusterName;
	}

	public void setCarrierAdjusterName(String carrierAdjusterName) {
		this.carrierAdjusterName = carrierAdjusterName;
	}

	public String getTpaAdjusterName() {
		return tpaAdjusterName;
	}

	public void setTpaAdjusterName(String tpaAdjusterName) {
		this.tpaAdjusterName = tpaAdjusterName;
	}

	public BigDecimal getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(BigDecimal paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public Date getDatePaid() {
		return datePaid;
	}

	public void setDatePaid(Date datePaid) {
		this.datePaid = datePaid;
	}

	public Date getDateApproved() {
		return dateApproved;
	}

	public void setDateApproved(Date dateApproved) {
		this.dateApproved = dateApproved;
	}

	public String getApprovalTime() {
		return approvalTime;
	}

	public void setApprovalTime(String approvalTime) {
		this.approvalTime = approvalTime;
	}

	public String getApprovalAMPM() {
		return approvalAMPM;
	}

	public void setApprovalAMPM(String approvalAMPM) {
		this.approvalAMPM = approvalAMPM;
	}

	public String getApprovalTimeZone() {
		return approvalTimeZone;
	}

	public void setApprovalTimeZone(String approvalTimeZone) {
		this.approvalTimeZone = approvalTimeZone;
	}

	public Integer getCourtFeePaid() {
		return courtFeePaid;
	}

	public void setCourtFeePaid(Integer courtFeePaid) {
		this.courtFeePaid = courtFeePaid;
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

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "Settlement [rsaId=" + rsaId + ", approvalLocation=" + approvalLocation 
				+ ", approvalType=" + approvalType + ", nameOfJudge=" + nameOfJudge 
				+ ", employeeAttorneyId=" + employeeAttorneyId + ", employeeAttyName=" + employeeAttyName 
				+ ", employerAttorneyId=" + employerAttorneyId + ", employerAttyName=" + employerAttyName 
				+ ", carrierAdjusterName=" + carrierAdjusterName 
				+ ", tpaAdjusterName=" + tpaAdjusterName
				+ ", paymentAmount=" + paymentAmount + ", datePaid=" + datePaid + ", dateApproved=" + dateApproved   
				+ ", approvalTime=" + approvalTime + ", approvalAMPM=" + approvalAMPM + ", approvalTimeZone=" + approvalTimeZone 
				+ ", courtFeePaid=" + courtFeePaid + ", error=" + error + ", success=" + success + ", action=" + action + "]";
	}
}
