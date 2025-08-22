package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class FroiEmployer implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	private Long claimTransNumber;
	
	private String  fein;
	
	private Long nameDBA;
	
	private String  clmEmprName;
	
	private Long clmEmprAddrId;
	
	private String emprAdd1;
	
	private String emprAdd2;
	
	private String emprCity;
	
	private String emprState;
	
	private Integer emprZip;
	
	private Integer emprZip4;
	
	private Integer emprCounty;
	
	private String emprPhone;
	
	private FroiMain froiMain;
	

	
	
	public FroiMain getFroiMain() {
		return froiMain;
	}

	public void setFroiMain(FroiMain froiMain) {
		this.froiMain = froiMain;
	}

	public String getFein() {
		return fein;
	}

	public void setFein(String fein) {
		this.fein = fein;
	}

	

	public String getClmEmprName() {
		return clmEmprName;
	}

	public void setClmEmprName(String clmEmprName) {
		this.clmEmprName = clmEmprName;
	}

	

	public Long getNameDBA() {
		return nameDBA;
	}

	public void setNameDBA(Long nameDBA) {
		this.nameDBA = nameDBA;
	}

	public Long getClmEmprAddrId() {
		return clmEmprAddrId;
	}

	public void setClmEmprAddrId(Long clmEmprAddrId) {
		this.clmEmprAddrId = clmEmprAddrId;
	}

	public String getEmprAdd1() {
		return emprAdd1;
	}

	public void setEmprAdd1(String emprAdd1) {
		this.emprAdd1 = emprAdd1;
	}

	public String getEmprAdd2() {
		return emprAdd2;
	}

	public void setEmprAdd2(String emprAdd2) {
		this.emprAdd2 = emprAdd2;
	}

	public String getEmprCity() {
		return emprCity;
	}

	public void setEmprCity(String emprCity) {
		this.emprCity = emprCity;
	}

	public String getEmprState() {
		return emprState;
	}

	public void setEmprState(String emprState) {
		this.emprState = emprState;
	}

	public Integer getEmprZip() {
		return emprZip;
	}

	public void setEmprZip(Integer emprZip) {
		this.emprZip = emprZip;
	}

	public Integer getEmprZip4() {
		return emprZip4;
	}

	public void setEmprZip4(Integer emprZip4) {
		this.emprZip4 = emprZip4;
	}

	public Integer getEmprCounty() {
		return emprCounty;
	}

	public void setEmprCounty(Integer emprCounty) {
		this.emprCounty = emprCounty;
	}

	
	public String getEmprPhone() {
		return emprPhone;
	}

	public void setEmprPhone(String emprPhone) {
		this.emprPhone = emprPhone;
	}

	public String getClaimSource() {
		return claimSource;
	}

	public void setClaimSource(String claimSource) {
		this.claimSource = claimSource;
	}

	public String getInsuredName() {
		return insuredName;
	}

	public void setInsuredName(String insuredName) {
		this.insuredName = insuredName;
	}

	public String getInsurerClaimNumber() {
		return insurerClaimNumber;
	}

	public void setInsurerClaimNumber(String insurerClaimNumber) {
		this.insurerClaimNumber = insurerClaimNumber;
	}

	
	private String claimSource;
	
	private String insuredName;
	
	private String insurerClaimNumber;
	
	private boolean success;
	private String error;
	@Transient
	private String action;

	public Long getClaimTransNumber() {
		return claimTransNumber;
	}

	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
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
