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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "FinalMedicalReportDetailEntity")
@Table(name = "TNC_CLT_FINAL_MEDICAL_RPT_DTL")
public class FinalMedicalReportDetailEntity implements Serializable{
	
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_FNL_MED_RPT_DTL_SEQ")
	//@SequenceGenerator(name="TNC_CLT_FNL_MED_RPT_DTL_SEQ", sequenceName="TNC_CLT_FNL_MED_RPT_DTL_SEQ", allocationSize=1)
	@Column(name = "FNL_MED_RPT_DTL_ID", nullable = false)
	private Long finalMedicalReportDtlId;
	
	
	@Column(name = "FNL_MED_RPT_ID", nullable = false)
	private Long finalMedicalReportId;
	
	@Column(name = "PCT", nullable = false)
	private Double percentage;
	
	@Column(name = "BODY_PART_ID", nullable = false)
	private String bodyPartId;
	
	@Column(name = "SIDE", nullable = false)
	private String side;
	
	
	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date createdDate;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Transient
	private String action;
	
	@Transient
	private String success;

	public Long getFinalMedicalReportDtlId() {
		return finalMedicalReportDtlId;
	}

	public void setFinalMedicalReportDtlId(Long finalMedicalReportDtlId) {
		this.finalMedicalReportDtlId = finalMedicalReportDtlId;
	}

	public Long getFinalMedicalReportId() {
		return finalMedicalReportId;
	}

	public void setFinalMedicalReportId(Long finalMedicalReportId) {
		this.finalMedicalReportId = finalMedicalReportId;
	}

	public Double getPercentage() {
		return percentage;
	}

	public void setPercentage(Double percentage) {
		this.percentage = percentage;
	}

	public String getBodyPartId() {
		return bodyPartId;
	}

	public void setBodyPartId(String bodyPartId) {
		this.bodyPartId = bodyPartId;
	}

	public String getSide() {
		return side;
	}

	public void setSide(String side) {
		this.side = side;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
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

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
		this.success = success;
	}
	

	

}
