package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Transient;

public class FroiClaimHandler implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	private Long claimTransNumber;
	
	private Long tpaId;
	private Long tpaAddressId;
	private String tpaName;
	private String tpaFein;
	private String state;
	private String city;
	private String street1;
	private String street2;
	private Integer zip1;
	private Integer zip2;
	
	private String userId;
    private String createdDate;
	private String lastUpdatedBy;
    private String lastUpdatedDate;
    private List<FROIClaimHandlerModel> froiClaimHandlerList = new ArrayList<FROIClaimHandlerModel> ();
    private List<FROIClaimHandlerAddressModel> froiClaimHandlerAddressList = new ArrayList<FROIClaimHandlerAddressModel> ();
	private Long relatedTpaId;

	private String county;
	
	private boolean success;
	private String error;
	@Transient
	private String action;
	
	
	public String getCounty() {
		return county;
	}
	public void setCounty(String county) {
		this.county = county;
	}
	public Long getClaimTransNumber() {
		return claimTransNumber;
	}
	public Long getRelatedTpaId() {
		return relatedTpaId;
	}
	public void setRelatedTpaId(Long relatedTpaId) {
		this.relatedTpaId = relatedTpaId;
	}
	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
	}
	public Long getTpaId() {
		return tpaId;
	}
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}
	public Long getTpaAddressId() {
		return tpaAddressId;
	}
	public void setTpaAddressId(Long tpaAddressId) {
		this.tpaAddressId = tpaAddressId;
	}
	public String getTpaName() {
		return tpaName;
	}
	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}
	public String getTpaFein() {
		return tpaFein;
	}
	public void setTpaFein(String tpaFein) {
		this.tpaFein = tpaFein;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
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
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	public String getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	public void setLastUpdatedDate(String lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public List<FROIClaimHandlerModel> getFroiClaimHandlerList() {
		return froiClaimHandlerList;
	}
	public void setFroiClaimHandlerList(List<FROIClaimHandlerModel> froiClaimHandlerList) {
		this.froiClaimHandlerList = froiClaimHandlerList;
	}
	public List<FROIClaimHandlerAddressModel> getFroiClaimHandlerAddressList() {
		return froiClaimHandlerAddressList;
	}
	public void setFroiClaimHandlerAddressList(List<FROIClaimHandlerAddressModel> froiClaimHandlerAddressList) {
		this.froiClaimHandlerAddressList = froiClaimHandlerAddressList;
	}
	@Override
	public String toString() {
		return "FroiClaimHandler [claimTransNumber=" + claimTransNumber + ", tpaId=" + tpaId + ", tpaAddressId="
				+ tpaAddressId + ", tpaName=" + tpaName + ", tpaFein=" + tpaFein + ", state=" + state + ", city=" + city
				+ ", street1=" + street1 + ", street2=" + street2 + ", zip1=" + zip1 + ", zip2=" + zip2 + ", userId="
				+ userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", froiClaimHandlerList=" + froiClaimHandlerList + ", froiClaimHandlerAddressList="
				+ froiClaimHandlerAddressList + ", relatedTpaId=" + relatedTpaId + ", county=" + county + ", success="
				+ success + ", error=" + error + ", action=" + action + "]";
	}
	
	


}
