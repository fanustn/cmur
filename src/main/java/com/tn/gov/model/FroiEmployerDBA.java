package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

public class FroiEmployerDBA implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long emprId;
	private String emprName;
	private String fein;
	private Long rltEmprId;
	
	private Long addrId;
	private String cityName;
	private String addrStr1;
	private String addrStr2;
	private Integer locId;
	private String locName;
	private String stateCode;
	private Integer cntyCode;
	private String phoneNumber;
	private Integer zip;
	private Integer zip4;
	
	private String stateName;
	private String countyName;
	private Date addressCloseDate;
	private Boolean isSave;
	
	
	
	public Boolean getIsSave() {
		return isSave;
	}
	public void setIsSave(Boolean isSave) {
		this.isSave = isSave;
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
	public Date getAddressCloseDate() {
		return addressCloseDate;
	}
	public void setAddressCloseDate(Date addressCloseDate) {
		this.addressCloseDate = addressCloseDate;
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
	public Long getEmprId() {
		return emprId;
	}
	public void setEmprId(Long emprId) {
		this.emprId = emprId;
	}
	public String getEmprName() {
		return emprName;
	}
	public void setEmprName(String emprName) {
		this.emprName = emprName;
	}
	
	public String getFein() {
		return fein;
	}
	public void setFein(String fein) {
		this.fein = fein;
	}
	public Long getRltEmprId() {
		return rltEmprId;
	}
	public void setRltEmprId(Long rltEmprId) {
		this.rltEmprId = rltEmprId;
	}
	public Long getAddrId() {
		return addrId;
	}
	public void setAddrId(Long addrId) {
		this.addrId = addrId;
	}
	public String getCityName() {
		return cityName;
	}
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}
	public String getAddrStr1() {
		return addrStr1;
	}
	public void setAddrStr1(String addrStr1) {
		this.addrStr1 = addrStr1;
	}
	public String getAddrStr2() {
		return addrStr2;
	}
	public void setAddrStr2(String addrStr2) {
		this.addrStr2 = addrStr2;
	}
	public Integer getLocId() {
		return locId;
	}
	public void setLocId(Integer locId) {
		this.locId = locId;
	}
	public String getLocName() {
		return locName;
	}
	public void setLocName(String locName) {
		this.locName = locName;
	}
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	public Integer getCntyCode() {
		return cntyCode;
	}
	public void setCntyCode(Integer cntyCode) {
		this.cntyCode = cntyCode;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	
	

}
