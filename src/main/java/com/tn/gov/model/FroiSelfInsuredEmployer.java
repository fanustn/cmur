package com.tn.gov.model;

import java.io.Serializable;

public class FroiSelfInsuredEmployer implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Integer emprId;
	private String emprName;
	private String fein;
	private Integer rltEmprId;
	public Integer getEmprId() {
		return emprId;
	}
	public void setEmprId(Integer emprId) {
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
	public Integer getRltEmprId() {
		return rltEmprId;
	}
	public void setRltEmprId(Integer rltEmprId) {
		this.rltEmprId = rltEmprId;
	}
	
	
	
	
	
	

}
