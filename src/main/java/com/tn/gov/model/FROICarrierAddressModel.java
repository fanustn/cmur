package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class FROICarrierAddressModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	private Long carrierId;

	private Long carrierAddressId;
	private String state;
	private String city;
	private String street1;
	private String street2;
	private Integer zip1;
	private Integer zip2;
	
	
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public String toString() {
		return "FROICarrierAddressModel [carrierId=" + carrierId + ", carrierAddressId=" + carrierAddressId + ", state="
				+ state + ", city=" + city + ", street1=" + street1 + ", street2=" + street2 + ", zip1=" + zip1
				+ ", zip2=" + zip2 + "]";
	}
	

}
