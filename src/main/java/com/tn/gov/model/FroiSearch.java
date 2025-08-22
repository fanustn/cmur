package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

public class FroiSearch implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	private Long claimTransNumber;
	
	private Long stFileNumber;
	
	private Integer stFileYr;
	
	private Date dtOfInjury;
	
	private Long ssn;
	private String securityId;
	
	private String employeeFirstName;
	
	private String employeeLastName;
	
	private String employeeMiddleName;
	
	private String claimEmployerName;
	private Long employerId;
	private Long addressId;
	
	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}

	public Long getAddressId() {
		return addressId;
	}

	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}

	public String getClaimEmployerName() {
		return claimEmployerName;
	}

	public void setClaimEmployerName(String claimEmployerName) {
		this.claimEmployerName = claimEmployerName;
	}

	public Long getClaimTransNumber() {
		return claimTransNumber;
	}

	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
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

	public String getSecurityId() {
		return securityId;
	}

	public void setSecurityId(String securityId) {
		this.securityId = securityId;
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

	public String getEmployeeMiddleName() {
		return employeeMiddleName;
	}

	public void setEmployeeMiddleName(String employeeMiddleName) {
		this.employeeMiddleName = employeeMiddleName;
	}
	
	
}
