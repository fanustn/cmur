package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "DecisionHistoryEntity")
@Table(name = "TNC_TC_DCSN_HST")
public class DecisionHistoryEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775969146378979212L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "DCSN_HST_SEQ")
	@SequenceGenerator(name = "DCSN_HST_SEQ", sequenceName = "DCSN_HST_SEQ", allocationSize = 1)
	@Column(name = "TC_DCSN_HST_ID", length = 15)
	private Long decisionHistoryId;
	
	@Column(name = "TC_DCSN_ID", length = 15)
	private Long decisionId;
	
	@Column(name = "SCHD_ID", length = 15)
	private Long scheduleId;
	
	@Column(name = "CLM_ID", length = 15)
	private Long claimId;
	@Column(name = "DCSN_TYP_ID", length = 2)
	private Long decisionTypeId;
	@Column(name = "DCSN_DTE")
	private Date decisionDate;
	@Column(name = "DCSN_NOTE", length = 200)
	private String decisionNote;
	@Column(name = "DCSN_SVE_DTE")
	private Date decisionSaveDate;
	@Column(name = "ACK_NOTE", length = 200)
	private String acknowledgeNote;
	@Column(name = "ACK_DTE")
	private Date acknowledgeDate;
	
	@Transient
	private String action;

	public Date getDecisionSaveDate() {
		return decisionSaveDate;
	}

	public void setDecisionSaveDate(Date decisionSaveDate) {
		this.decisionSaveDate = decisionSaveDate;
	}


	public Date getAcknowledgeDate() {
		return acknowledgeDate;
	}

	public void setAcknowledgeDate(Date acknowledgeDate) {
		this.acknowledgeDate = acknowledgeDate;
	}

	public Long getDecisionHistoryId() {
		return decisionHistoryId;
	}

	public void setDecisionHistoryId(Long decisionHistoryId) {
		this.decisionHistoryId = decisionHistoryId;
	}

	public String getAcknowledgeNote() {
		return acknowledgeNote;
	}

	public void setAcknowledgeNote(String acknowledgeNote) {
		this.acknowledgeNote = acknowledgeNote;
	}


	public Long getDecisionId() {
		return decisionId;
	}

	public void setDecisionId(Long decisionId) {
		this.decisionId = decisionId;
	}


	public Long getScheduleId() {
		return scheduleId;
	}


	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}


	public Long getClaimId() {
		return claimId;
	}


	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}


	public Long getDecisionTypeId() {
		return decisionTypeId;
	}


	public void setDecisionTypeId(Long decisionTypeId) {
		this.decisionTypeId = decisionTypeId;
	}


	public Date getDecisionDate() {
		return decisionDate;
	}


	public void setDecisionDate(Date decisionDate) {
		this.decisionDate = decisionDate;
	}


	public String getDecisionNote() {
		return decisionNote;
	}


	public void setDecisionNote(String decisionNote) {
		this.decisionNote = decisionNote;
	}



	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	@Override
	public String toString() {
		return "DecisionHistoryEntity [decisionHistoryId=" + decisionHistoryId
				+ ", decisionId=" + decisionId + ", scheduleId=" + scheduleId
				+ ", claimId=" + claimId + ", decisionTypeId=" + decisionTypeId
				+ ", decisionDate=" + decisionDate + ", decisionNote="
				+ decisionNote + ", decisionSaveDate=" + decisionSaveDate
				+ ", acknowledgeNote=" + acknowledgeNote + ", acknowledgeDate="
				+ acknowledgeDate + ", action=" + action + "]";
	}

	
	
	
}
