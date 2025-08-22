package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class FROIClaimHandlerAddressModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	
	private Long tpaId;
	private Long tpaAddressId;
	private String state;
	private String city;
	private String street1;
	private String street2;
	private Integer zip1;
	private Integer zip2;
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
		return "FROIClaimHandlerAddressModel [tpaId=" + tpaId + ", tpaAddressId=" + tpaAddressId + ", state=" + state
				+ ", city=" + city + ", street1=" + street1 + ", street2=" + street2 + ", zip1=" + zip1 + ", zip2="
				+ zip2 + ", getTpaId()=" + getTpaId() + ", getTpaAddressId()=" + getTpaAddressId() + ", getState()="
				+ getState() + ", getCity()=" + getCity() + ", getStreet1()=" + getStreet1() + ", getStreet2()="
				+ getStreet2() + ", getZip1()=" + getZip1() + ", getZip2()=" + getZip2() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}
