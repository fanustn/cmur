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

@Entity(name = "URNotificationEntity") 
@Table(name = "TNC_CUT_UR_NOTIFICATION_H")
public class URNotificationEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CLT_ADDL_MTC_DETS_SEQ")
	//@SequenceGenerator(name = "TNC_CLT_ADDL_MTC_DETS_SEQ", sequenceName = "TNC_CLT_ADDL_MTC_DETS_SEQ", allocationSize = 1)
	@Column(name = "UR_NOTE_ID", nullable = false)
	private Long urNotificationId;

	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;

	@Column(name = "UR_RGST_ID")
	private Long urPrvrRgstId;

	@Column(name = "UR_PRVR_CNTCT_PERS")
	private String prvrCntctPerson;

	@Column(name = "DTE_INIT")
	@Temporal(TemporalType.TIMESTAMP)
	private Date initDate;

//	@Column(name = "DTE_FCE_MTG")
//	@Temporal(TemporalType.TIMESTAMP)
//	private Date dateFceMtg;

	@Column(name = "CMNT")
	private String comment;

	@Column(name = "DTE_ST_RCV")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateStReceived;

	@Column(name = "THRLD_CMNT")
	private String thresholdComments;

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

	public Long getUrNotificationId() {
		return urNotificationId;
	}

	public void setUrNotificationId(Long urNotificationId) {
		this.urNotificationId = urNotificationId;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public Long getUrPrvrRgstId() {
		return urPrvrRgstId;
	}

	public void setUrPrvrRgstId(Long urPrvrRgstId) {
		this.urPrvrRgstId = urPrvrRgstId;
	}

	public String getPrvrCntctPerson() {
		return prvrCntctPerson;
	}

	public void setPrvrCntctPerson(String prvrCntctPerson) {
		this.prvrCntctPerson = prvrCntctPerson;
	}

	public Date getInitDate() {
		return initDate;
	}

	public void setInitDate(Date initDate) {
		this.initDate = initDate;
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

	public String getThresholdComments() {
		return thresholdComments;
	}

	public void setThresholdComments(String thresholdComments) {
		this.thresholdComments = thresholdComments;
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
