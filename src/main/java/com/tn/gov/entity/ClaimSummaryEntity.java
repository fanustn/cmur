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

@Entity(name = "ClaimSummaryEntity")
@Table(name = "TNC_MAIN_CLM_SUMM_MSTR")
public class ClaimSummaryEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = 2273662764927283940L;

	@Id
	@Column(name = "CLM_SUMM_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CLM_SUMM_MSTR_SEQ")
	@SequenceGenerator(name = "CLM_SUMM_MSTR_SEQ", sequenceName = "CLM_SUMM_MSTR_SEQ", allocationSize = 1, initialValue = 1)
	private Long claimSummaryId;

	@Column(name = "CLM_ID")
	private Long claimId;
	
	@Column(name = "EVNT_DTE")
	private Date eventDate;
	
    @Column(name = "EVNT_DESC")
	private String eventDescription;
    
	@Column(name = "EVNT_DTL")
	private String eventDetail;
	
	@Transient
	private String action;

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public Long getClaimSummaryId() {
		return claimSummaryId;
	}

	public void setClaimSummaryId(Long claimSummaryId) {
		this.claimSummaryId = claimSummaryId;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public Date getEventDate() {
		return eventDate;
	}

	public void setEventDate(Date eventDate) {
		this.eventDate = eventDate;
	}

	public String getEventDescription() {
		return eventDescription;
	}

	public void setEventDescription(String eventDescription) {
		this.eventDescription = eventDescription;
	}

	public String getEventDetail() {
		return eventDetail;
	}

	public void setEventDetail(String eventDetail) {
		this.eventDetail = eventDetail;
	}

	@Override
	public String toString() {
		return "ClaimSummaryEntity [claimSummaryId=" + claimSummaryId
				+ ", claimId=" + claimId + ", eventDate=" + eventDate
				+ ", eventDescription=" + eventDescription + ", eventDetail="
				+ eventDetail + ", action=" + action + "]";
	}



}