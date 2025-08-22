package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


public class FroiSelfInsuredEmployerAddress implements Serializable {

	private static final long serialVersionUID = 8758279192L;


	private Long emprId;

	private Long emprAddrId;
	private String emprAddrStr1;
	private String emprAddrStr2;
	private String emprAddrCity;
	private String emprAddrState;
	private String emprStateName;
	private Integer emprAddrZip1;
	private Integer emprAddrZip2;
	private Long emprAddrCounty;
	private String emprCountyName;
	private String emprPhone;
	
	public Long getEmprId() {
		return emprId;
	}
	public void setEmprId(Long emprId) {
		this.emprId = emprId;
	}
	public Long getEmprAddrId() {
		return emprAddrId;
	}
	public void setEmprAddrId(Long emprAddrId) {
		this.emprAddrId = emprAddrId;
	}
	public String getEmprAddrStr1() {
		return emprAddrStr1;
	}
	public void setEmprAddrStr1(String emprAddrStr1) {
		this.emprAddrStr1 = emprAddrStr1;
	}
	public String getEmprAddrStr2() {
		return emprAddrStr2;
	}
	public void setEmprAddrStr2(String emprAddrStr2) {
		this.emprAddrStr2 = emprAddrStr2;
	}
	public String getEmprAddrCity() {
		return emprAddrCity;
	}
	public void setEmprAddrCity(String emprAddrCity) {
		this.emprAddrCity = emprAddrCity;
	}
	public String getEmprAddrState() {
		return emprAddrState;
	}
	public void setEmprAddrState(String emprAddrState) {
		this.emprAddrState = emprAddrState;
	}
	public String getEmprStateName() {
		return emprStateName;
	}
	public void setEmprStateName(String emprStateName) {
		this.emprStateName = emprStateName;
	}
	public Integer getEmprAddrZip1() {
		return emprAddrZip1;
	}
	public void setEmprAddrZip1(Integer emprAddrZip1) {
		this.emprAddrZip1 = emprAddrZip1;
	}
	public Integer getEmprAddrZip2() {
		return emprAddrZip2;
	}
	public void setEmprAddrZip2(Integer emprAddrZip2) {
		this.emprAddrZip2 = emprAddrZip2;
	}
	public Long getEmprAddrCounty() {
		return emprAddrCounty;
	}
	public void setEmprAddrCounty(Long emprAddrCounty) {
		this.emprAddrCounty = emprAddrCounty;
	}
	public String getEmprCountyName() {
		return emprCountyName;
	}
	public void setEmprCountyName(String emprCountyName) {
		this.emprCountyName = emprCountyName;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getEmprPhone() {
		return emprPhone;
	}
	public void setEmprPhone(String emprPhone) {
		this.emprPhone = emprPhone;
	}

	
	
}
