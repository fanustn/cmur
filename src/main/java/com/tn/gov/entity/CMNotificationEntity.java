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

@Entity(name = "CMNotificationEntity") //tnc_cut_cm_notification_h
@Table(name = "TNC_CUT_CM_NOTIFICATION_H")
public class CMNotificationEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CUT_CM_NOTIFICATION_H_SEQ")
	@SequenceGenerator(name="TNC_CUT_CM_NOTIFICATION_H_SEQ", sequenceName="TNC_CUT_CM_NOTIFICATION_H_SEQ", allocationSize=1)
	@Column(name = "CM_NOTE_ID", nullable = false)
	private Long cmNotificationId;
	
	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;
	
	@Column(name = "CM_PRVR_RGST_ID")
	private Long cmPrvrRgstId;
	
	@Column(name = "CM_INDV_RGST_ID")
	private Long cmIndvRgstId;
	
	@Column(name = "REF_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date refDate;
	
	@Column(name = "DTE_FCE_MTG")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateFceMtg;

	@Column(name = "CMNT")
	private String comment;
	
	
	@Column(name = "DTE_ST_RCV")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateStReceived;


	
	
	@Column(name = "USERID")
	private String userId;
	
	
	@Column(name = "THRLD_CMNT")
	private String thresholdComments;
	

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

	public Long getCmNotificationId() {
		return cmNotificationId;
	}

	public void setCmNotificationId(Long cmNotificationId) {
		this.cmNotificationId = cmNotificationId;
	}
	
	public String getThresholdComments() {
		return thresholdComments;
	}

	public void setThresholdComments(String thresholdComments) {
		this.thresholdComments = thresholdComments;
	}


	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public Long getCmPrvrRgstId() {
		return cmPrvrRgstId;
	}

	public void setCmPrvrRgstId(Long cmPrvrRgstId) {
		this.cmPrvrRgstId = cmPrvrRgstId;
	}

	public Long getCmIndvRgstId() {
		return cmIndvRgstId;
	}

	public void setCmIndvRgstId(Long cmIndvRgstId) {
		this.cmIndvRgstId = cmIndvRgstId;
	}

	public Date getRefDate() {
		return refDate;
	}

	public void setRefDate(Date refDate) {
		this.refDate = refDate;
	}

	public Date getDateFceMtg() {
		return dateFceMtg;
	}

	public void setDateFceMtg(Date dateFceMtg) {
		this.dateFceMtg = dateFceMtg;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Date getDateStReceived() {
		return dateStReceived;
	}

	public void setDateStReceived(Date dateStReceived) {
		this.dateStReceived = dateStReceived;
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
