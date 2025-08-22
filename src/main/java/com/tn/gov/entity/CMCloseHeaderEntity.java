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

@Entity(name = "CMCloseHeaderEntity")
@Table(name = "TNC_CUT_CM_CLOS_H")
public class CMCloseHeaderEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CUT_CM_CLOS_H_SEQ")
	@SequenceGenerator(name = "TNC_CUT_CM_CLOS_H_SEQ", sequenceName = "TNC_CUT_CM_CLOS_H_SEQ", allocationSize = 1)
	@Column(name = "CM_CLOS_ID", nullable = false)
	private Long cmClosureId;

	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;

	@Column(name = "CM_NOTE_ID")
	private Long cmNoteId;

	@Column(name = "CLOS_ID")
	private Long closureId;

	@Column(name = "CM_PRVR_RGST_ID")
	private Long cmPrvrRgstId;

	@Column(name = "NBR_OF_WKS_OPN")
	private Long nbrOfWksOpn;

	@Column(name = "DTE_CSE_CLOS")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateCseClosure;

	@Column(name = "MED_SVGS_AMT")
	private BigDecimal medSvgsAmount;

	@Column(name = "IDMTY_SVGS_AMT")
	private BigDecimal idmtySvgsAmount;

	@Column(name = "ASGN_COST")
	private BigDecimal assnCost;

	@Column(name = "RTW_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date rtwDate;

	@Column(name = "CMNT")
	private String comment;

	@Column(name = "DTE_ST_RCV")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateStReceived;

	@Column(name = "MED_SVGS_CMNT")
	private String medSvgsComment;

	@Column(name = "IDMTY_SVGS_CMNT")
	private String idmtySvgsComment;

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

	@Column(name = "CLOS_CDE")
	private String closureCode;

	@Column(name = "PHYS_THERP_IND")
	private Integer physicalTherpInd;

	@Column(name = "CNFRM_NBR")
	private Integer conformationNbr;
	

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getCmClosureId() {
		return cmClosureId;
	}

	public void setCmClosureId(Long cmClosureId) {
		this.cmClosureId = cmClosureId;
	}

	public Long getCmNoteId() {
		return cmNoteId;
	}

	public void setCmNoteId(Long cmNoteId) {
		this.cmNoteId = cmNoteId;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public Long getClosureId() {
		return closureId;
	}

	public void setClosureId(Long closureId) {
		this.closureId = closureId;
	}

	public Long getCmPrvrRgstId() {
		return cmPrvrRgstId;
	}

	public void setCmPrvrRgstId(Long cmPrvrRgstId) {
		this.cmPrvrRgstId = cmPrvrRgstId;
	}

	public Long getNbrOfWksOpn() {
		return nbrOfWksOpn;
	}

	public void setNbrOfWksOpn(Long nbrOfWksOpn) {
		this.nbrOfWksOpn = nbrOfWksOpn;
	}

	public Date getDateCseClosure() {
		return dateCseClosure;
	}

	public void setDateCseClosure(Date dateCseClosure) {
		this.dateCseClosure = dateCseClosure;
	}

	public BigDecimal getMedSvgsAmount() {
		return medSvgsAmount;
	}

	public void setMedSvgsAmount(BigDecimal medSvgsAmount) {
		this.medSvgsAmount = medSvgsAmount;
	}

	public BigDecimal getIdmtySvgsAmount() {
		return idmtySvgsAmount;
	}

	public void setIdmtySvgsAmount(BigDecimal idmtySvgsAmount) {
		this.idmtySvgsAmount = idmtySvgsAmount;
	}

	public BigDecimal getAssnCost() {
		return assnCost;
	}

	public void setAssnCost(BigDecimal assnCost) {
		this.assnCost = assnCost;
	}

	public Date getRtwDate() {
		return rtwDate;
	}

	public void setRtwDate(Date rtwDate) {
		this.rtwDate = rtwDate;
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

	public String getMedSvgsComment() {
		return medSvgsComment;
	}

	public void setMedSvgsComment(String medSvgsComment) {
		this.medSvgsComment = medSvgsComment;
	}

	public String getIdmtySvgsComment() {
		return idmtySvgsComment;
	}

	public void setIdmtySvgsComment(String idmtySvgsComment) {
		this.idmtySvgsComment = idmtySvgsComment;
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

	public String getClosureCode() {
		return closureCode;
	}

	public void setClosureCode(String closureCode) {
		this.closureCode = closureCode;
	}

	public Integer getPhysicalTherpInd() {
		return physicalTherpInd;
	}

	public void setPhysicalTherpInd(Integer physicalTherpInd) {
		this.physicalTherpInd = physicalTherpInd;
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

	public Integer getConformationNbr() {
		return conformationNbr;
	}

	public void setConformationNbr(Integer conformationNbr) {
		this.conformationNbr = conformationNbr;
	}

	

}
