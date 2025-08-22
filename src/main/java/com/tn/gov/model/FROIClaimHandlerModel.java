package com.tn.gov.model;

import java.io.Serializable;

public class FROIClaimHandlerModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	
	private Long tpaId;
	private String tpaName;
	private String tpaFein;
	public Long getTpaId() {
		return tpaId;
	}
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public String toString() {
		return "FROIClaimHandlerModel [tpaId=" + tpaId + ", tpaName=" + tpaName + ", tpaFein=" + tpaFein + "]";
	}
	


}
