package com.tn.gov.model;

import java.io.Serializable;

import javax.persistence.Transient;

public class FroiSelfInsured implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5648579974635514148L;

	private long clmTranNbr;
	
	private String selfInsdInd;
	
	private String emplrFein;
	
	private Long selfInsdEmprId;
	
	private String selfInsdEmprNme;
	
	private String emplrAddress1;
	
	private String emplrAddress2;
	
	private String emplrCity;
	
	private Integer emplrZip1;
	
	private Integer emplrZip2;
	
	private Long  selfInsdEmprAddrId;
	
	private Integer emplrCounty;
	
	private String emplrState;
		
	private String emplrPhone;
	
	private boolean success;
	private String error;
	@Transient
	private String action;


	public long getClmTranNbr() {
		return clmTranNbr;
	}

	public void setClmTranNbr(long clmTranNbr) {
		this.clmTranNbr = clmTranNbr;
	}

	public String getSelfInsdInd() {
		return selfInsdInd;
	}

	public void setSelfInsdInd(String selfInsdInd) {
		this.selfInsdInd = selfInsdInd;
	}

	public String getEmplrFein() {
		return emplrFein;
	}

	public void setEmplrFein(String emplrFein) {
		this.emplrFein = emplrFein;
	}

	public Long getSelfInsdEmprId() {
		return selfInsdEmprId;
	}

	public void setSelfInsdEmprId(Long selfInsdEmprId) {
		this.selfInsdEmprId = selfInsdEmprId;
	}

	public String getSelfInsdEmprNme() {
		return selfInsdEmprNme;
	}

	public void setSelfInsdEmprNme(String selfInsdEmprNme) {
		this.selfInsdEmprNme = selfInsdEmprNme;
	}

	public String getEmplrAddress1() {
		return emplrAddress1;
	}

	public void setEmplrAddress1(String emplrAddress1) {
		this.emplrAddress1 = emplrAddress1;
	}

	public String getEmplrAddress2() {
		return emplrAddress2;
	}

	public void setEmplrAddress2(String emplrAddress2) {
		this.emplrAddress2 = emplrAddress2;
	}

	public String getEmplrCity() {
		return emplrCity;
	}

	public void setEmplrCity(String emplrCity) {
		this.emplrCity = emplrCity;
	}

	

	public Long getSelfInsdEmprAddrId() {
		return selfInsdEmprAddrId;
	}

	public void setSelfInsdEmprAddrId(Long selfInsdEmprAddrId) {
		this.selfInsdEmprAddrId = selfInsdEmprAddrId;
	}

	

	public Integer getEmplrZip1() {
		return emplrZip1;
	}

	public void setEmplrZip1(Integer emplrZip1) {
		this.emplrZip1 = emplrZip1;
	}

	public Integer getEmplrZip2() {
		return emplrZip2;
	}

	public void setEmplrZip2(Integer emplrZip2) {
		this.emplrZip2 = emplrZip2;
	}

	public Integer getEmplrCounty() {
		return emplrCounty;
	}

	public void setEmplrCounty(Integer emplrCounty) {
		this.emplrCounty = emplrCounty;
	}

	public String getEmplrState() {
		return emplrState;
	}

	public void setEmplrState(String emplrState) {
		this.emplrState = emplrState;
	}

	public String getEmplrPhone() {
		return emplrPhone;
	}

	public void setEmplrPhone(String emplrPhone) {
		this.emplrPhone = emplrPhone;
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
