package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Transient;


public class EmployerAddress implements Serializable {
	
	private static final long serialVersionUID = 8775935638578971292L;

	private Long addressId;	
	private Long employerId;
	private Long relatedEmployerId;	
	private Integer addrType;
	private String address1;
	private String address2;
	private String stateCode;
	private Long countyCode;
	private String countyName;
	private String city;
	private Integer zip1;
	private Integer zip2;
	private String telephone;
	private String fax;
	private String email;
	private String outOfCountryAddress;	
	private Date closeDate;	
	private String userId;
    private Date createdDate;
	private String lastUpdatedBy;
    private Date lastUpdatedDate;
	private Boolean historyFlag;
	private Integer validated;
	private Boolean ediFlag;
	private boolean success;
	private String error;
	private boolean isSelected;	
	private Long locationId;
	private Integer leaseLocation;
	private String locationName;
	private Integer coverageType;
	private Integer numberOfEmployees;
	private String homeOfficeIndicator;	
	private String action;
	/**
	 * @return the addressId
	 */
	public Long getAddressId() {
		return addressId;
	}
	/**
	 * @param addressId the addressId to set
	 */
	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}
	/**
	 * @return the employerId
	 */
	public Long getEmployerId() {
		return employerId;
	}
	/**
	 * @param employerId the employerId to set
	 */
	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}
	/**
	 * @return the relatedEmployerId
	 */
	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}
	/**
	 * @param relatedEmployerId the relatedEmployerId to set
	 */
	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}
	/**
	 * @return the addrType
	 */
	public Integer getAddrType() {
		return addrType;
	}
	/**
	 * @param addrType the addrType to set
	 */
	public void setAddrType(Integer addrType) {
		this.addrType = addrType;
	}
	/**
	 * @return the address1
	 */
	public String getAddress1() {
		return address1;
	}
	/**
	 * @param address1 the address1 to set
	 */
	public void setAddress1(String address1) {
		this.address1 = address1;
	}
	/**
	 * @return the address2
	 */
	public String getAddress2() {
		return address2;
	}
	/**
	 * @param address2 the address2 to set
	 */
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	/**
	 * @return the stateCode
	 */
	public String getStateCode() {
		return stateCode;
	}
	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	/**
	 * @return the countyCode
	 */
	public Long getCountyCode() {
		return countyCode;
	}
	/**
	 * @param countyCode the countyCode to set
	 */
	public void setCountyCode(Long countyCode) {
		this.countyCode = countyCode;
	}
	/**
	 * @return the countyName
	 */
	public String getCountyName() {
		return countyName;
	}
	/**
	 * @param countyName the countyName to set
	 */
	public void setCountyName(String countyName) {
		this.countyName = countyName;
	}
	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}
	/**
	 * @param city the city to set
	 */
	public void setCity(String city) {
		this.city = city;
	}
	/**
	 * @return the zip1
	 */
	public Integer getZip1() {
		return zip1;
	}
	/**
	 * @param zip1 the zip1 to set
	 */
	public void setZip1(Integer zip1) {
		this.zip1 = zip1;
	}
	/**
	 * @return the zip2
	 */
	public Integer getZip2() {
		return zip2;
	}
	/**
	 * @param zip2 the zip2 to set
	 */
	public void setZip2(Integer zip2) {
		this.zip2 = zip2;
	}
	/**
	 * @return the telephone
	 */
	public String getTelephone() {
		return telephone;
	}
	/**
	 * @param telephone the telephone to set
	 */
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	/**
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}
	/**
	 * @param fax the fax to set
	 */
	public void setFax(String fax) {
		this.fax = fax;
	}
	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}
	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}
	/**
	 * @return the outOfCountryAddress
	 */
	public String getOutOfCountryAddress() {
		return outOfCountryAddress;
	}
	/**
	 * @param outOfCountryAddress the outOfCountryAddress to set
	 */
	public void setOutOfCountryAddress(String outOfCountryAddress) {
		this.outOfCountryAddress = outOfCountryAddress;
	}
	/**
	 * @return the closeDate
	 */
	public Date getCloseDate() {
		return closeDate;
	}
	/**
	 * @param closeDate the closeDate to set
	 */
	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}
	/**
	 * @return the createdDate
	 */
	public Date getCreatedDate() {
		return createdDate;
	}
	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	/**
	 * @return the lastUpdatedDate
	 */
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	/**
	 * @param lastUpdatedDate the lastUpdatedDate to set
	 */
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	/**
	 * @return the historyFlag
	 */
	public Boolean getHistoryFlag() {
		return historyFlag;
	}
	/**
	 * @param historyFlag the historyFlag to set
	 */
	public void setHistoryFlag(Boolean historyFlag) {
		this.historyFlag = historyFlag;
	}
	/**
	 * @return the validated
	 */
	public Integer getValidated() {
		return validated;
	}
	/**
	 * @param validated the validated to set
	 */
	public void setValidated(Integer validated) {
		this.validated = validated;
	}
	/**
	 * @return the ediFlag
	 */
	public Boolean getEdiFlag() {
		return ediFlag;
	}
	/**
	 * @param ediFlag the ediFlag to set
	 */
	public void setEdiFlag(Boolean ediFlag) {
		this.ediFlag = ediFlag;
	}
	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}
	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}
	/**
	 * @return the error
	 */
	public String getError() {
		return error;
	}
	/**
	 * @param error the error to set
	 */
	public void setError(String error) {
		this.error = error;
	}
	/**
	 * @return the isSelected
	 */
	public boolean isSelected() {
		return isSelected;
	}
	/**
	 * @param isSelected the isSelected to set
	 */
	public void setSelected(boolean isSelected) {
		this.isSelected = isSelected;
	}
	/**
	 * @return the locationId
	 */
	public Long getLocationId() {
		return locationId;
	}
	/**
	 * @param locationId the locationId to set
	 */
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	/**
	 * @return the leaseLocation
	 */
	public Integer getLeaseLocation() {
		return leaseLocation;
	}
	/**
	 * @param leaseLocation the leaseLocation to set
	 */
	public void setLeaseLocation(Integer leaseLocation) {
		this.leaseLocation = leaseLocation;
	}
	/**
	 * @return the locationName
	 */
	public String getLocationName() {
		return locationName;
	}
	/**
	 * @param locationName the locationName to set
	 */
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}
	/**
	 * @return the coverageType
	 */
	public Integer getCoverageType() {
		return coverageType;
	}
	/**
	 * @param coverageType the coverageType to set
	 */
	public void setCoverageType(Integer coverageType) {
		this.coverageType = coverageType;
	}
	/**
	 * @return the numberOfEmployees
	 */
	public Integer getNumberOfEmployees() {
		return numberOfEmployees;
	}
	/**
	 * @param numberOfEmployees the numberOfEmployees to set
	 */
	public void setNumberOfEmployees(Integer numberOfEmployees) {
		this.numberOfEmployees = numberOfEmployees;
	}
	/**
	 * @return the homeOfficeIndicator
	 */
	public String getHomeOfficeIndicator() {
		return homeOfficeIndicator;
	}
	/**
	 * @param homeOfficeIndicator the homeOfficeIndicator to set
	 */
	public void setHomeOfficeIndicator(String homeOfficeIndicator) {
		this.homeOfficeIndicator = homeOfficeIndicator;
	}
	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}
	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "EmployerAddress [addressId=" + addressId + ", employerId=" + employerId + ", relatedEmployerId="
				+ relatedEmployerId + ", addrType=" + addrType + ", address1=" + address1 + ", address2=" + address2
				+ ", stateCode=" + stateCode + ", countyCode=" + countyCode + ", countyName=" + countyName + ", city="
				+ city + ", zip1=" + zip1 + ", zip2=" + zip2 + ", telephone=" + telephone + ", fax=" + fax + ", email="
				+ email + ", outOfCountryAddress=" + outOfCountryAddress + ", closeDate=" + closeDate + ", userId="
				+ userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", historyFlag=" + historyFlag + ", validated=" + validated + ", ediFlag=" + ediFlag
				+ ", success=" + success + ", error=" + error + ", isSelected=" + isSelected + ", locationId="
				+ locationId + ", leaseLocation=" + leaseLocation + ", locationName=" + locationName + ", coverageType="
				+ coverageType + ", numberOfEmployees=" + numberOfEmployees + ", homeOfficeIndicator="
				+ homeOfficeIndicator + ", action=" + action + "]";
	}	
	
}
