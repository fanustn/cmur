package com.tn.gov.model;

import java.io.Serializable;
import java.util.List;

public class DocketInfo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String docketNo;
	
	private Long claimId;

	

	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	

	

	
	


	
	
	

}
