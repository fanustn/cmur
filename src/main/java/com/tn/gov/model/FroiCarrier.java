package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Transient;

public class FroiCarrier implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	private Long claimTransNumber;
	
	private String carrierFein;
	private Long carrierId;
	private Long carrierAddressId;
	private String carrierName;
	private String state;
	private String city;
	private String street1;
	private String street2;
	private Integer zip1;
	private Integer zip2;
	
	private String county;
	
	private String userId;
    private String createdDate;
	private String lastUpdatedBy;
    private String lastUpdatedDate;
	private Long relatedCarrierId;

    private List<FROICarrierModel> froiCarrierList = new ArrayList<FROICarrierModel> ();
    private List<FROICarrierAddressModel> froiCarrierAddressList = new ArrayList<FROICarrierAddressModel> ();
    
    private boolean success;
	private String error;
	@Transient
	private String action;
	public Long getClaimTransNumber() {
		return claimTransNumber;
	}
	public List<FROICarrierModel> getFroiCarrierList() {
		return froiCarrierList;
	}
	public Long getRelatedCarrierId() {
		return relatedCarrierId;
	}
	public String getCounty() {
		return county;
	}
	public void setCounty(String county) {
		this.county = county;
	}
	public void setRelatedCarrierId(Long relatedCarrierId) {
		this.relatedCarrierId = relatedCarrierId;
	}
	public void setFroiCarrierList(List<FROICarrierModel> froiCarrierList) {
		this.froiCarrierList = froiCarrierList;
	}
	public List<FROICarrierAddressModel> getFroiCarrierAddressList() {
		return froiCarrierAddressList;
	}
	public void setFroiCarrierAddressList(List<FROICarrierAddressModel> froiCarrierAddressList) {
		this.froiCarrierAddressList = froiCarrierAddressList;
	}
	public String getCarrierFein() {
		return carrierFein;
	}
	public void setCarrierFein(String carrierFein) {
		this.carrierFein = carrierFein;
	}
	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
	}
	public Long getCarrierId() {
		return carrierId;
	}
	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}
	public Long getCarrierAddressId() {
		return carrierAddressId;
	}
	public void setCarrierAddressId(Long carrierAddressId) {
		this.carrierAddressId = carrierAddressId;
	}
	public String getCarrierName() {
		return carrierName;
	}
	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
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
	@Override
	public String toString() {
		return "FroiCarrier [claimTransNumber=" + claimTransNumber + ", carrierFein=" + carrierFein + ", carrierId="
				+ carrierId + ", carrierAddressId=" + carrierAddressId + ", carrierName=" + carrierName + ", state="
				+ state + ", city=" + city + ", street1=" + street1 + ", street2=" + street2 + ", zip1=" + zip1
				+ ", zip2=" + zip2 + ", county=" + county + ", userId=" + userId + ", createdDate=" + createdDate
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", relatedCarrierId="
				+ relatedCarrierId + ", froiCarrierList=" + froiCarrierList + ", froiCarrierAddressList="
				+ froiCarrierAddressList + ", success=" + success + ", error=" + error + ", action=" + action + "]";
	}
	
	


}
