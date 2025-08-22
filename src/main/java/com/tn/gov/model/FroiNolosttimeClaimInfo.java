package com.tn.gov.model;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Transient;

public class FroiNolosttimeClaimInfo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long claimTransNumber;
	
	private BigDecimal totalMedicalExpensesPaid;
	
	private BigDecimal numberOfDayLost;
	
	private boolean success;
	private String error;
	@Transient
	private String action;
	
	public Long getClaimTransNumber() {
		return claimTransNumber;
	}
	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
	}
	public BigDecimal getTotalMedicalExpensesPaid() {
		return totalMedicalExpensesPaid;
	}
	public void setTotalMedicalExpensesPaid(BigDecimal totalMedicalExpensesPaid) {
		this.totalMedicalExpensesPaid = totalMedicalExpensesPaid;
	}
	
	
	
	public BigDecimal getNumberOfDayLost() {
		return numberOfDayLost;
	}
	public void setNumberOfDayLost(BigDecimal numberOfDayLost) {
		this.numberOfDayLost = numberOfDayLost;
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
	
	

}
