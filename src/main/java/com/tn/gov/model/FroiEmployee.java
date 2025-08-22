package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class FroiEmployee implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long claimTransNumber;
	
	private String empTOIFirstName;
	private String empTOILastName;
	private String empTOIMiddleInit;
	private String mailingAddress1;
	private String mailingAddress2;
	private String city;
	private String stateCode;
	private Integer zip;
	private Integer zip4;
	private Integer countyCode;
	private Long phoneNumber;
	
	private Long claimantId;
	private String empSsn;
	private String empPresentFirstName;
	private String empPresentLastName;
	private String empPresentMiddleInit;
	private Integer gender;
	private Date dateOfBirth;
	private Integer age;
	private Integer maritalStatus;
	private Date dateOfHire;
	private String occupation;
	private String department;
	private String employmentStatusCode;
	private String employmentClassCode;
	
	private boolean success;
	private String error;
	private String action;
	
	
	public Long getClaimTransNumber() {
		return claimTransNumber;
	}
	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
	}
	public String getEmpTOIFirstName() {
		return empTOIFirstName;
	}
	public void setEmpTOIFirstName(String empTOIFirstName) {
		this.empTOIFirstName = empTOIFirstName;
	}
	public String getEmpTOILastName() {
		return empTOILastName;
	}
	public void setEmpTOILastName(String empTOILastName) {
		this.empTOILastName = empTOILastName;
	}
	public String getEmpTOIMiddleInit() {
		return empTOIMiddleInit;
	}
	public void setEmpTOIMiddleInit(String empTOIMiddleInit) {
		this.empTOIMiddleInit = empTOIMiddleInit;
	}
	public String getMailingAddress1() {
		return mailingAddress1;
	}
	public void setMailingAddress1(String mailingAddress1) {
		this.mailingAddress1 = mailingAddress1;
	}
	public String getMailingAddress2() {
		return mailingAddress2;
	}
	public void setMailingAddress2(String mailingAddress2) {
		this.mailingAddress2 = mailingAddress2;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	public Integer getZip() {
		return zip;
	}
	public void setZip(Integer zip) {
		this.zip = zip;
	}

	
	
	public Integer getZip4() {
		return zip4;
	}
	public void setZip4(Integer zip4) {
		this.zip4 = zip4;
	}
	public Integer getCountyCode() {
		return countyCode;
	}
	public void setCountyCode(Integer countyCode) {
		this.countyCode = countyCode;
	}
	
	public Long getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getEmpPresentFirstName() {
		return empPresentFirstName;
	}
	public void setEmpPresentFirstName(String empPresentFirstName) {
		this.empPresentFirstName = empPresentFirstName;
	}
	public String getEmpPresentLastName() {
		return empPresentLastName;
	}
	public void setEmpPresentLastName(String empPresentLastName) {
		this.empPresentLastName = empPresentLastName;
	}
	public String getEmpPresentMiddleInit() {
		return empPresentMiddleInit;
	}
	public void setEmpPresentMiddleInit(String empPresentMiddleInit) {
		this.empPresentMiddleInit = empPresentMiddleInit;
	}
	
	public Integer getGender() {
		return gender;
	}
	public void setGender(Integer gender) {
		this.gender = gender;
	}
	public Date getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public Integer getMaritalStatus() {
		return maritalStatus;
	}
	public void setMaritalStatus(Integer maritalStatus) {
		this.maritalStatus = maritalStatus;
	}
	public Date getDateOfHire() {
		return dateOfHire;
	}
	public void setDateOfHire(Date dateOfHire) {
		this.dateOfHire = dateOfHire;
	}
	public String getOccupation() {
		return occupation;
	}
	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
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
	
	public Long getClaimantId() {
		return claimantId;
	}
	public void setClaimantId(Long claimantId) {
		this.claimantId = claimantId;
	}
	
	public String getEmpSsn() {
		return empSsn;
	}
	public void setEmpSsn(String empSsn) {
		this.empSsn = empSsn;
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
