package com.tn.gov.entity.most;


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

@Entity(name = "FormsEventSummaryEntity")
@Table(name = "TNC_BRT_FORMS_EVENT_SUMMARY")
public class FormsEventSummaryEntity implements Serializable {
	
	private static final long serialVersionUID = -392723331690714600L;

	@Id	
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BRT_FORMS_EVENT_SUMM_SEQ")
	@SequenceGenerator(name="TNC_BRT_FORMS_EVENT_SUMM_SEQ", sequenceName="TNC_BRT_FORMS_EVENT_SUMM_SEQ", allocationSize=1)
	@Column(name = "FORM_SUMM_ID", nullable = false)
	private Long formSummaryId;
	
	@Column(name = "REQUEST_ID", nullable = false)
	private Long requestId;
	
	@Column(name = "EVNT_DTE")
	private Date eventDate;
	
    @Column(name = "EVNT_DESC")
	private String eventDescription;
    
	@Column(name = "EVNT_DTL")
	private String eventDetail;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CRTE_DTE")
	private Date dateCreated;
	
	@Column(name = "CRTE_BY")
	private String userId;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "LAST_UPDT_DTE")
	private Date lastUpdatedDate;
	
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	
	@Transient
	private String action;

	public Long getFormSummaryId() {
		return formSummaryId;
	}

	public void setFormSummaryId(Long formSummaryId) {
		this.formSummaryId = formSummaryId;
	}

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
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

	public Date getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "FormsEventSummaryEntity [formSummaryId=" + formSummaryId + ", requestId="
				+ requestId + ", eventDate=" + eventDate + ", eventDescription="
				+ eventDescription + ", eventDetail=" + eventDetail + ", dateCreated=" + dateCreated + ", userId="
				+ userId + ", lastUpdatedDate=" + lastUpdatedDate
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", action=" + action + "]";
	}	

	
}
