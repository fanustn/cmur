package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class FROICarrierModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	
	private String carrierFein;
	private Long carrierId;
	private String carrierName;
	public String getCarrierFein() {
		return carrierFein;
	}
	public void setCarrierFein(String carrierFein) {
		this.carrierFein = carrierFein;
	}
	public Long getCarrierId() {
		return carrierId;
	}
	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}
	public String getCarrierName() {
		return carrierName;
	}
	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public String toString() {
		return "FROICarrierModel [carrierFein=" + carrierFein + ", carrierId=" + carrierId + ", carrierName="
				+ carrierName + "]";
	}
	


}
