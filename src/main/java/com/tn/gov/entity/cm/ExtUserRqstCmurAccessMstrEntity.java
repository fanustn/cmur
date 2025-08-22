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

@Entity(name = "ExtUserRqstCmurAccessMstrEntity")
@Table(name = "TNC_RQST_CMUR_ACCESS_MSTR")
public class ExtUserRqstCmurAccessMstrEntity implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5616857450768122700L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="EXTRN_RQST_CMUR_ACC_SEQ")
	@SequenceGenerator(name="EXTRN_RQST_CMUR_ACC_SEQ", sequenceName="EXTRN_RQST_CMUR_ACC_SEQ", allocationSize=1)
	@Column(name = "EXTRN_RQST_ACCESS_ID", nullable = false)
	private Long requestCmurAccessId;
	
	@Column(name = "EXTRN_USER_ID", nullable = false)
	private String externalUserId;
	
	@Column(name = "IS_GRNT_ACCESS", nullable = false)
	private Boolean isGrantedAccess;
	
	@Column(name = "ROLE_NME")
	private String roleName;
    
	@Column(name = "RQST_ACCESS_NOTE")
	private String requestAccessNote;
	
	@Column(name = "ACCESS_GRNT_DTE")
	private Date accessGrantDate;
	
	@Column(name = "ACCESS_RMV_DTE")
	private Date accessRemoveDate;
	
	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CRTE_DTE")
	private Date createdDate;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "LAST_UPDT_DTE")
	private Date lastUpdatedDate;
	
	@Column(name = "APPRV_NOTE")
	private String approvalNote;
	
	@Column(name = "RJCT_NOTE")
	private String rejectionNote;
	
	@Transient
	private String action;

	public Long getRequestCmurAccessId() {
		return requestCmurAccessId;
	}

	public void setRequestCmurAccessId(Long requestCmurAccessId) {
		this.requestCmurAccessId = requestCmurAccessId;
	}

	public String getExternalUserId() {
		return externalUserId;
	}

	public void setExternalUserId(String externalUserId) {
		this.externalUserId = externalUserId;
	}

	public Boolean getIsGrantedAccess() {
		return isGrantedAccess;
	}

	public void setIsGrantedAccess(Boolean isGrantedAccess) {
		this.isGrantedAccess = isGrantedAccess;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public String getRequestAccessNote() {
		return requestAccessNote;
	}

	public void setRequestAccessNote(String requestAccessNote) {
		this.requestAccessNote = requestAccessNote;
	}

	public Date getAccessGrantDate() {
		return accessGrantDate;
	}

	public void setAccessGrantDate(Date accessGrantDate) {
		this.accessGrantDate = accessGrantDate;
	}

	public Date getAccessRemoveDate() {
		return accessRemoveDate;
	}

	public void setAccessRemoveDate(Date accessRemoveDate) {
		this.accessRemoveDate = accessRemoveDate;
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

	public String getApprovalNote() {
		return approvalNote;
	}

	public void setApprovalNote(String approvalNote) {
		this.approvalNote = approvalNote;
	}

	public String getRejectionNote() {
		return rejectionNote;
	}

	public void setRejectionNote(String rejectionNote) {
		this.rejectionNote = rejectionNote;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}
	
	@Override
	public String toString() {
		return "ExtUserRqstCmurAccessMstrEntity [requestCmurAccessId=" + requestCmurAccessId 
				+ ", externalUserId=" + externalUserId
				+ ", isGrantedAccess=" + isGrantedAccess + ", roleName=" + roleName
				+ ", requestAccessNote=" + requestAccessNote + ", accessGrantDate=" + accessGrantDate 
				+ ", accessRemoveDate=" + accessRemoveDate + ", userId=" + userId 
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", approvalNote=" + approvalNote 
				+ ", rejectionNote=" + rejectionNote + ", action="	+ action + "]";
	}

}
