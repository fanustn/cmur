package com.tn.gov.model.casemanagement;

import java.io.Serializable;

public class CMNotificationClaimHandler implements Serializable {

	private static final long serialVersionUID = 1L;

	private String claimHandlerName;
	private String claimHandlerAddress;
	private Long thirdPartyId;

	public String getClaimHandlerName() {
		return claimHandlerName;
	}

	public void setClaimHandlerName(String claimHandlerName) {
		this.claimHandlerName = claimHandlerName;
	}

	public Long getThirdPartyId() {
		return thirdPartyId;
	}

	public void setThirdPartyId(Long thirdPartyId) {
		this.thirdPartyId = thirdPartyId;
	}

	public String getClaimHandlerAddress() {
		return claimHandlerAddress;
	}

	public void setClaimHandlerAddress(String claimHandlerAddress) {
		this.claimHandlerAddress = claimHandlerAddress;
	}

}