package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "AppealsBoardOpinionEntity")
@Table(name = "TNC_AB_OPNN_MSTR")
public class AppealsBoardOpinionEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775969786378979213L;

	@EmbeddedId
	private AppealsBoardOpinionPKEntity appealsBoardOpinionPKId;
	
	@Column(name = "OPNN_DTE")
	private Date opinionDate;
	
	@Column(name = "OPNN_SBMT_DTE")
	private Date opinionSubmittedDate;
	
	@Column(name = "OPNN_NOTE", length = 200)
	private String opinionNote;
	
	@Column(name = "STA_CDE", length = 5)
	private String statusCode;

	@Column(name = "OPNN_DCSN_TYP_ID", length = 2)
	private Long opinionDecisionTypeId;
	
	@Column(name = "OPNN_SUPPL_DCSN_INFO_ID", length = 2)
	private Long opinionSupplementalDecisionInfoId;
	
	@Transient
	private String action;
	
	public AppealsBoardOpinionPKEntity getAppealsBoardOpinionPKId() {
		return appealsBoardOpinionPKId;
	}

	public void setAppealsBoardOpinionPKId(
			AppealsBoardOpinionPKEntity appealsBoardOpinionPKId) {
		this.appealsBoardOpinionPKId = appealsBoardOpinionPKId;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public Long getOpinionDecisionTypeId() {
		return opinionDecisionTypeId;
	}

	public void setOpinionDecisionTypeId(Long opinionDecisionTypeId) {
		this.opinionDecisionTypeId = opinionDecisionTypeId;
	}

	public Long getOpinionSupplementalDecisionInfoId() {
		return opinionSupplementalDecisionInfoId;
	}

	public void setOpinionSupplementalDecisionInfoId(
			Long opinionSupplementalDecisionInfoId) {
		this.opinionSupplementalDecisionInfoId = opinionSupplementalDecisionInfoId;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public Date getOpinionDate() {
		return opinionDate;
	}

	public void setOpinionDate(Date opinionDate) {
		this.opinionDate = opinionDate;
	}

	public Date getOpinionSubmittedDate() {
		return opinionSubmittedDate;
	}

	public void setOpinionSubmittedDate(Date opinionSubmittedDate) {
		this.opinionSubmittedDate = opinionSubmittedDate;
	}

	public String getOpinionNote() {
		return opinionNote;
	}

	public void setOpinionNote(String opinionNote) {
		this.opinionNote = opinionNote;
	}
	
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "AppealsBoardOpinionEntity [appealsBoardOpinionPKId="
				+ appealsBoardOpinionPKId + ", opinionDate=" + opinionDate
				+ ", opinionSubmittedDate=" + opinionSubmittedDate
				+ ", opinionNote=" + opinionNote + ", statusCode=" + statusCode
				+ ", opinionDecisionTypeId=" + opinionDecisionTypeId
				+ ", opinionSupplementalDecisionInfoId="
				+ opinionSupplementalDecisionInfoId + ", action=" + action
				+ "]";
	}

	
	
}
