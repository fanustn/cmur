package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "PortalFormLogEntity") // TNC_CUT_PORTAL_FORM_LOG
@Table(name = "TNC_CUT_PORTAL_FORM_LOG")
public class PortalFormLogEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	/* @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CLT_ADDL_MTC_DETS_SEQ")
	@SequenceGenerator(name = "TNC_CLT_ADDL_MTC_DETS_SEQ", sequenceName = "TNC_CLT_ADDL_MTC_DETS_SEQ", allocationSize = 1) */

	@Column(name = "FORM_LOG_ID")
	private Long formLogId;

	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;

	@Column(name = "FORM_TYP")
	private String formType;

	@Column(name = "FORM_TRAN_NBR")
	private Long formTranNum;

	@Column(name = "CNFRM_NBR")
	private String conformNum;

	@Column(name = "CNFRM_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date conformationDate;

	@Column(name = "CNFRM_TME")
	private String conformationTime;

	@Column(name = "INV_CNFRM_NBR")
	private String invConformNum;

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getFormLogId() {
		return formLogId;
	}

	public void setFormLogId(Long formLogId) {
		this.formLogId = formLogId;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public Long getFormTranNum() {
		return formTranNum;
	}

	public void setFormTranNum(Long formTranNum) {
		this.formTranNum = formTranNum;
	}

	public String getConformNum() {
		return conformNum;
	}

	public void setConformNum(String conformNum) {
		this.conformNum = conformNum;
	}

	public Date getConformationDate() {
		return conformationDate;
	}

	public void setConformationDate(Date conformationDate) {
		this.conformationDate = conformationDate;
	}

	public String getConformationTime() {
		return conformationTime;
	}

	public void setConformationTime(String conformationTime) {
		this.conformationTime = conformationTime;
	}

	public String getInvConformNum() {
		return invConformNum;
	}

	public void setInvConformNum(String invConformNum) {
		this.invConformNum = invConformNum;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
		this.success = success;
	}
}
