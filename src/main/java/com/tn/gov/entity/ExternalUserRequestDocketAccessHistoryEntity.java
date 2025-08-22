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

@Entity(name = "ExternalUserRequestDocketAccessHistoryEntity")
@Table(name = "TNC_RQST_DCKT_ACCESS_HST")
public class ExternalUserRequestDocketAccessHistoryEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = 4451662764927283940L;

	@Id
	@Column(name = "EXTRN_RQST_ACCESS_HST_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "EXTRN_RQST_ACCESS_HST_SEQ")
	@SequenceGenerator(name = "EXTRN_RQST_ACCESS_HST_SEQ", sequenceName = "EXTRN_RQST_ACCESS_HST_SEQ", allocationSize = 1, initialValue = 1)
	private Long requestAccessHstId;

	@Column(name = "EXTRN_RQST_ACCESS_ID")
	private Long requestAccessId;
	
	@Column(name = "EXTRN_USER_ID", length = 10)
	private String userId;
	
	
	@Column(name = "DCKT_NBR")
	private String docketNo;
	
	@Column(name = "IS_GRNT_ACCESS")
	private Boolean isGrantedAccess;

    @Column(name = "ROLE_NME")
	private String roleName;
    
	@Column(name = "RQST_ACCESS_NOTE")
	private String requestAccessNote;
	
	@Column(name = "ACCESS_GRNT_DTE")
	private Date accessGrantDate;
	
	@Column(name = "ACCESS_RMV_DTE")
	private Date accessRemoveDate;
	
	@Column(name = "APPRV_NOTE")
	private String approvalNote;
	
	@Column(name = "RJCT_NOTE")
	private String rejectionNote;
	
	@Column(name = "CM_UR_IND")
	private String cmURInd;

	public Long getRequestAccessHstId() {
		return requestAccessHstId;
	}

	public void setRequestAccessHstId(Long requestAccessHstId) {
		this.requestAccessHstId = requestAccessHstId;
	}

	public Long getRequestAccessId() {
		return requestAccessId;
	}

	public void setRequestAccessId(Long requestAccessId) {
		this.requestAccessId = requestAccessId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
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

	public String getCmURInd() {
		return cmURInd;
	}

	public void setCmURInd(String cmURInd) {
		this.cmURInd = cmURInd;
	}

	@Override
	public String toString() {
		return "ExternalUserRequestDocketAccessHistoryEntity [requestAccessHstId=" + requestAccessHstId
				+ ", requestAccessId=" + requestAccessId + ", userId=" + userId + ", docketNo=" + docketNo
				+ ", isGrantedAccess=" + isGrantedAccess + ", roleName=" + roleName + ", requestAccessNote="
				+ requestAccessNote + ", accessGrantDate=" + accessGrantDate + ", accessRemoveDate=" + accessRemoveDate
				+ ", approvalNote=" + approvalNote + ", rejectionNote=" + rejectionNote + "]";
	}

	

	

}