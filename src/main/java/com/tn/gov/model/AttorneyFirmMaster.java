package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;


public class AttorneyFirmMaster implements Serializable {
	
	private static final long serialVersionUID = 8771785638578971292L;

	private Long firmId;	
	private String firmName;
	private String address1;	
	private String address2;	
	private String city;	
	private String stateCode;	
	private Long countyCode;	
	private Integer zip1;	
	private Integer zip2;	
	private String closeDate;
	private Date closDate;
	private String userId;	
    private String createdDate;	
	private String lastUpdatedBy;   
    private String lastUpdatedDate;   
	private Integer validated;
	
	private String stateName;	
	private String countyName;
	private String action;
	private boolean success;
	private String error;
	
	/**
	 * @return the firmId
	 */
	public Long getFirmId() {
		return firmId;
	}
	/**
	 * @param firmId the firmId to set
	 */
	public void setFirmId(Long firmId) {
		this.firmId = firmId;
	}
	/**
	 * @return the firmName
	 */
	public String getFirmName() {
		return firmName;
	}
	/**
	 * @param firmName the firmName to set
	 */
	public void setFirmName(String firmName) {
		this.firmName = firmName;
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
	 * @return the closeDate
	 */
	public String getCloseDate() {
		return closeDate;
	}
	/**
	 * @param closeDate the closeDate to set
	 */
	public void setCloseDate(String closeDate) {
		this.closeDate = closeDate;
	}
	public Date getClosDate() {
		return closDate;
	}
	public void setClosDate(Date closDate) {
		this.closDate = closDate;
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
	public String getCreatedDate() {
		return createdDate;
	}
	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(String createdDate) {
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
	public String getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	/**
	 * @param lastUpdatedDate the lastUpdatedDate to set
	 */
	public void setLastUpdatedDate(String lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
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
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}
	public String getCountyName() {
		return countyName;
	}
	public void setCountyName(String countyName) {
		this.countyName = countyName;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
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
	@Override
	public String toString() {
		return "AttorneyFirmMaster [firmId=" + firmId + ", firmName=" + firmName + ", address1=" + address1
				+ ", address2=" + address2 + ", city=" + city + ", stateCode=" + stateCode + ", countyCode="
				+ countyCode + ", zip1=" + zip1 + ", zip2=" + zip2 + ", closeDate=" + closeDate + ", userId=" + userId
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", validated=" + validated + ", stateName=" + stateName + ", countyName="
				+ countyName + "]";
	}
	


}
