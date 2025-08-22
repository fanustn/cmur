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

@Entity(name = "AnnotationsEntity")
@Table(name = "TNC_BRT_ANNOTATIONS")
public class AnnotationsEntity implements Serializable {

	private static final long serialVersionUID = -13487571428862107L;

	@Id	
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BRT_ANNOTATIONS_SEQ")
	@SequenceGenerator(name="TNC_BRT_ANNOTATIONS_SEQ", sequenceName="TNC_BRT_ANNOTATIONS_SEQ", allocationSize=1)
	@Column(name = "ANNOT_ID", nullable = false)
	private Long annotationId;
	
	@Column(name = "REQUEST_ID", nullable = false)
	private Long requestId;
	
	@Column(name = "ANNOT_TXT")
	private String annotationText;
	
	@Column(name = "REDACTED")
	private Integer redacted;
	
	@Column(name = "CREATED_BY")
	private String createdBy;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;
	
	@Column(name = "LAST_UPDT_BY_USERID")
	private String lastUpdatedByUserid;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;
	
	@Transient
	private String action;
	
	
	public Long getAnnotationId() {
		return annotationId;
	}


	public void setAnnotationId(Long annotationId) {
		this.annotationId = annotationId;
	}


	public Long getRequestId() {
		return requestId;
	}


	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}


	public String getAnnotationText() {
		return annotationText;
	}


	public void setAnnotationText(String annotationText) {
		this.annotationText = annotationText;
	}


	public Integer getRedacted() {
		return redacted;
	}


	public void setRedacted(Integer redacted) {
		this.redacted = redacted;
	}


	public String getCreatedBy() {
		return createdBy;
	}


	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}


	public Date getDateCreated() {
		return dateCreated;
	}


	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
	}


	public String getLastUpdatedByUserid() {
		return lastUpdatedByUserid;
	}


	public void setLastUpdatedByUserid(String lastUpdatedByUserid) {
		this.lastUpdatedByUserid = lastUpdatedByUserid;
	}


	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}


	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	@Override
	public String toString() {
		return "AnnotationsEntity [annotationId=" + annotationId + ", requestId=" + requestId + ", annotationText=" + annotationText 
				+ ", redacted=" + redacted + ", createdBy=" + createdBy + ", dateCreated=" + dateCreated 
				+ ", lastUpdatedByUserid=" + lastUpdatedByUserid  + ", lastUpdatedDate=" + lastUpdatedDate 
				+ ", action=" + action + "]";
	}
}
