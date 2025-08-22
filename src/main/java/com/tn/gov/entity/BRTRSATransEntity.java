package com.tn.gov.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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

@Entity(name = "BRTRSATransEntity")
@Table(name = "TNC_BRT_RSA_TRANS")
public class BRTRSATransEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BRT_RSA_TRANS_SEQ")
	@SequenceGenerator(name="TNC_BRT_RSA_TRANS_SEQ", sequenceName="TNC_BRT_RSA_TRANS_SEQ", allocationSize=1)
	@Column(name = "RSA_ID", nullable = false)
	private Long rsaId;
	
	@Column(name = "RSA_TYP", nullable = false)
	private Long rsaType;
	
	@Column(name = "RSA_STA", nullable = false)
	private Long rsaStatus;
	
	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;
	
	@Column(name = "RFA_ID")
	private Long rfaId;
	
	@Column(name = "EMPL_REP_BY_ATTY")
	private Long employeeRepByAtty;
		
	@Column(name = "EMPL_ATTY_ID")
	private Long empAttyId;
	
	@Column(name = "ATTY_FEE")
	private BigDecimal attorneyFee;
	
	@Column(name = "EMPR_REP_BY_ATTY")
	private Long employerRepByAtty;
	
	@Column(name = "EMPR_ATTY_ID")
	private Long employerAttorneyId;
		
	@Column(name = "DTE_RQST")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateRequested;
	
	@Column(name = "DTE_RVW")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateRvw;
	
	@Column(name = "PARTC")
	private String partc;
	
	@Column(name = "CMNT")
	private String comment;
	
	@Column(name = "DTE_RCV")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateReceived;
	
	@Column(name = "STFF_ID")
	private String staffId;	
	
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
	
	@Column(name = "RSN_ID")
	private Long reasonId;
	
	@Column(name = "ADJ_NME")
	private String adjName;
	
	@Column(name = "ST_EMP_CLM")
	private Long stEmpClaim;
	
	@Column(name = "LOC")
	private String location;
	
	@Column(name = "JUDG_NME")
	private String judgeName;
	
	@Column(name = "COURT_FEE_PD")
	private Integer courtFeePaid;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_PAID")
	private Date datePaid;
	
	@Column(name = "PMT_AMT")
	private BigDecimal paymentAmount;
	
	@Column(name = "TPA_ADJ_NME")
	private String tpaAdjName;
	
	@Column(name = "DTE_APPRVD")
	private Date dateApproved;

	@Column(name = "APPRV_TYP")
	private String approvalType;

	@Column(name = "APPRV_TIME")
	private String approvalTime;
	
	@Column(name = "APPRV_AMPM")
	private String approvalAMPM;
	
	@Column(name = "APPRV_TME_ZNE")
	private String approvalTimeZone;
	
	@Transient
	private String action;
	
	@Transient
	private String success;

	public Long getRsaId() {
		return rsaId;
	}

	public void setRsaId(Long rsaId) {
		this.rsaId = rsaId;
	}

	public Long getRsaType() {
		return rsaType;
	}

	public void setRsaType(Long rsaType) {
		this.rsaType = rsaType;
	}

	public Long getRsaStatus() {
		return rsaStatus;
	}

	public void setRsaStatus(Long rsaStatus) {
		this.rsaStatus = rsaStatus;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public Long getRfaId() {
		return rfaId;
	}

	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}

	public Long getEmployeeRepByAtty() {
		return employeeRepByAtty;
	}

	public void setEmployeeRepByAtty(Long employeeRepByAtty) {
		this.employeeRepByAtty = employeeRepByAtty;
	}

	public Long getEmpAttyId() {
		return empAttyId;
	}

	public void setEmpAttyId(Long empAttyId) {
		this.empAttyId = empAttyId;
	}

	public Long getEmployerRepByAtty() {
		return employerRepByAtty;
	}

	public void setEmployerRepByAtty(Long employerRepByAtty) {
		this.employerRepByAtty = employerRepByAtty;
	}

	public Long getEmployerAttorneyId() {
		return employerAttorneyId;
	}

	public void setEmployerAttorneyId(Long employerAttorneyId) {
		this.employerAttorneyId = employerAttorneyId;
	}

	public Date getDateRequested() {
		return dateRequested;
	}

	public void setDateRequested(Date dateRequested) {
		this.dateRequested = dateRequested;
	}

	public Date getDateRvw() {
		return dateRvw;
	}

	public void setDateRvw(Date dateRvw) {
		this.dateRvw = dateRvw;
	}

	public String getPartc() {
		return partc;
	}

	public void setPartc(String partc) {
		this.partc = partc;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Date getDateReceived() {
		return dateReceived;
	}

	public void setDateReceived(Date dateReceived) {
		this.dateReceived = dateReceived;
	}

	public String getStaffId() {
		return staffId;
	}

	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}

	public Long getReasonId() {
		return reasonId;
	}

	public void setReasonId(Long reasonId) {
		this.reasonId = reasonId;
	}

	public String getAdjName() {
		return adjName;
	}

	public void setAdjName(String adjName) {
		this.adjName = adjName;
	}

	public Long getStEmpClaim() {
		return stEmpClaim;
	}

	public void setStEmpClaim(Long stEmpClaim) {
		this.stEmpClaim = stEmpClaim;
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

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getJudgeName() {
		return judgeName;
	}

	public void setJudgeName(String judgeName) {
		this.judgeName = judgeName;
	}

	public Integer getCourtFeePaid() {
		return courtFeePaid;
	}

	public void setCourtFeePaid(Integer courtFeePaid) {
		this.courtFeePaid = courtFeePaid;
	}

	public Date getDatePaid() {
		return datePaid;
	}

	public void setDatePaid(Date datePaid) {
		this.datePaid = datePaid;
	}

	public BigDecimal getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(BigDecimal paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public String getTpaAdjName() {
		return tpaAdjName;
	}

	public void setTpaAdjName(String tpaAdjName) {
		this.tpaAdjName = tpaAdjName;
	}

	public Date getDateApproved() {
		return dateApproved;
	}

	public void setDateApproved(Date dateApproved) {
		this.dateApproved = dateApproved;
	}

	public String getApprovalType() {
		return approvalType;
	}

	public void setApprovalType(String approvalType) {
		this.approvalType = approvalType;
	}

	public String getApprovalTime() {
		return approvalTime;
	}

	public void setApprovalTime(String approvalTime) {
		this.approvalTime = approvalTime;
	}

	public String getApprovalAMPM() {
		return approvalAMPM;
	}

	public void setApprovalAMPM(String approvalAMPM) {
		this.approvalAMPM = approvalAMPM;
	}

	public String getApprovalTimeZone() {
		return approvalTimeZone;
	}

	public void setApprovalTimeZone(String approvalTimeZone) {
		this.approvalTimeZone = approvalTimeZone;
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

	public BigDecimal getAttorneyFee() {
		return attorneyFee;
	}

	public void setAttorneyFee(BigDecimal attorneyFee) {
		this.attorneyFee = attorneyFee;
	}


	

}
