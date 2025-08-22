package com.tn.gov.model.casemanagement;

import java.io.Serializable;

public class CMNotificationInsurerClaim implements Serializable {

	private static final long serialVersionUID = 1L;

	private String insurerCarrierName;
	private String insurerCarrierAddress;
	private  Long carrierId;

	public Long getCarrierId() {
		return carrierId;
	}

	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	public String getInsurerCarrierName() {
		return insurerCarrierName;
	}

	public void setInsurerCarrierName(String insurerCarrierName) {
		this.insurerCarrierName = insurerCarrierName;
	}

	public String getInsurerCarrierAddress() {
		return insurerCarrierAddress;
	}

	public void setInsurerCarrierAddress(String insurerCarrierAddress) {
		this.insurerCarrierAddress = insurerCarrierAddress;
	}

}