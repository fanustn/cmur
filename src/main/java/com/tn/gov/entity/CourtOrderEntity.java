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

@Entity(name = "CourtOrderEntity")
@Table(name = "TNC_CLT_CT_ORDER")
public class CourtOrderEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	//@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CLT_CT_ORDER_SEQ")
	//@SequenceGenerator(name = "TNC_CLT_CT_ORDER_SEQ", sequenceName = "TNC_CLT_CT_ORDER_SEQ", allocationSize = 1)
	@Column(name = "CT_ORDR_ID", nullable = false)
	private Long courtOrderId;

	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;

	@Column(name = "CT_APPRV_ORDR_IND")
	private Long ctApprovalOrderInd;

	@Column(name = "EMPR_ID")
	private Long employerId;

	@Column(name = "CLMNT_ID", nullable = false)
	private Long claimantId;

	@Column(name = "INJR_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date injuryDate;

	@Column(name = "CARR_ID")
	private Long carrierId;

	@Column(name = "CARR_ADDR_ID")
	private Long carrierAddrId;

	@Column(name = "TPA_ID")
	private Long tpaId;

	@Column(name = "CARR_ATTY_ID")
	private Long carrierAttorneyId;

	@Column(name = "CT_ORDR_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date courtOrderDate;

	@Column(name = "DSMSS_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dismissDate;

	@Column(name = "DSMSS_TYP")
	private Integer dismissType;

	@Column(name = "ST_RCV_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date stReceiveDate;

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

	@Column(name = "PERM_TOT_DSBL")
	private Long permTotalDisable;

	@Column(name = "DCKT_NBR")
	private String docketNumber;	

	@Transient
	private String action;	

	public Long getCourtOrderId() {
		return courtOrderId;
	}

	public void setCourtOrderId(Long courtOrderId) {
		this.courtOrderId = courtOrderId;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public Long getCtApprovalOrderInd() {
		return ctApprovalOrderInd;
	}

	public void setCtApprovalOrderInd(Long ctApprovalOrderInd) {
		this.ctApprovalOrderInd = ctApprovalOrderInd;
	}

	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}

	public Long getClaimantId() {
		return claimantId;
	}

	public void setClaimantId(Long claimantId) {
		this.claimantId = claimantId;
	}

	public Date getInjuryDate() {
		return injuryDate;
	}

	public void setInjuryDate(Date injuryDate) {
		this.injuryDate = injuryDate;
	}

	public Long getCarrierId() {
		return carrierId;
	}

	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	public Long getCarrierAddrId() {
		return carrierAddrId;
	}

	public void setCarrierAddrId(Long carrierAddrId) {
		this.carrierAddrId = carrierAddrId;
	}

	public Long getTpaId() {
		return tpaId;
	}

	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}

	public Long getCarrierAttorneyId() {
		return carrierAttorneyId;
	}

	public void setCarrierAttorneyId(Long carrierAttorneyId) {
		this.carrierAttorneyId = carrierAttorneyId;
	}

	public Date getCourtOrderDate() {
		return courtOrderDate;
	}

	public void setCourtOrderDate(Date courtOrderDate) {
		this.courtOrderDate = courtOrderDate;
	}

	public Date getDismissDate() {
		return dismissDate;
	}

	public void setDismissDate(Date dismissDate) {
		this.dismissDate = dismissDate;
	}

	public Integer getDismissType() {
		return dismissType;
	}

	public void setDismissType(Integer dismissType) {
		this.dismissType = dismissType;
	}

	public Date getStReceiveDate() {
		return stReceiveDate;
	}

	public void setStReceiveDate(Date stReceiveDate) {
		this.stReceiveDate = stReceiveDate;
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

	public Long getPermTotalDisable() {
		return permTotalDisable;
	}

	public void setPermTotalDisable(Long permTotalDisable) {
		this.permTotalDisable = permTotalDisable;
	}

	/**
	 * @return the docketNumber
	 */
	public String getDocketNumber() {
		return docketNumber;
	}

	/**
	 * @param docketNumber the docketNumber to set
	 */
	public void setDocketNumber(String docketNumber) {
		this.docketNumber = docketNumber;
	}	

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "CourtOrderEntity [courtOrderId=" + courtOrderId + ", claimTranNumber=" + claimTranNumber
				+ ", ctApprovalOrderInd=" + ctApprovalOrderInd + ", employerId=" + employerId + ", claimantId="
				+ claimantId + ", injuryDate=" + injuryDate + ", carrierId=" + carrierId + ", carrierAddrId="
				+ carrierAddrId + ", tpaId=" + tpaId + ", carrierAttorneyId=" + carrierAttorneyId + ", courtOrderDate="
				+ courtOrderDate + ", dismissDate=" + dismissDate + ", dismissType=" + dismissType + ", stReceiveDate="
				+ stReceiveDate + ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy="
				+ lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", permTotalDisable=" + permTotalDisable
				+ ", docketNumber=" + docketNumber + ",  action="
				+ action + "]";
	}

}
