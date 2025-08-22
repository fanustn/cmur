package com.tn.gov.model.casemanagement;

import java.io.Serializable;

public class CMURInquiryMain implements Serializable {

	private static final long serialVersionUID = 80543592L;

	private Long formTranNumber;
	private String portalConfNumber;
	private Long formLogId;
	private String formType;
	private Long claimTranNumber;

	public Long getFormTranNumber() {
		return formTranNumber;
	}

	public void setFormTranNumber(Long formTranNumber) {
		this.formTranNumber = formTranNumber;
	}

	public String getPortalConfNumber() {
		return portalConfNumber;
	}

	public void setPortalConfNumber(String portalConfNumber) {
		this.portalConfNumber = portalConfNumber;
	}

	public Long getFormLogId() {
		return formLogId;
	}

	public void setFormLogId(Long formLogId) {
		this.formLogId = formLogId;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

}
