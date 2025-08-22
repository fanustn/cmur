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

@Entity(name = "LawSuitEntity")
@Table(name = "TNC_CLT_LAWST")
public class NoticeOfLawsuitEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_LAWST_SEQ")
	//@SequenceGenerator(name="TNC_CLT_LAWST_SEQ", sequenceName="TNC_CLT_LAWST_SEQ", allocationSize=1)
	@Column(name = "LAWST_ID", nullable = false)
	private Long lawsuitId;
	
	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;
	
	@Column(name = "DSBL_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date disableDate;

	@Column(name = "PTTN")
	private String petitioner;

	@Column(name = "MTTR_DSPT")
	private String mttrDspt;

	@Column(name = "LAWST_FILE_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date lawSuitFileDate;

	@Column(name = "CNTY")
	private Long county;
	
	@Column(name = "CT_ID")
	private Long ctId;
	
	@Column(name = "DCKT_NBR")
	private String docketNumber;
	
	@Column(name = "ATTY_ID")
	private Long attorneyId;
	
	@Column(name = "ATTY_FIRM_ID")
	private Long attorneyFirmId;
	
	@Column(name = "C28_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date c28Date;
	
	@Column(name = "DTE_SEC_INJR_SMNS_RCV")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateSecInjurySMNSReceived;
	
	@Column(name = "SEC_INJR_FUND_ATTY")
	private Long sifAttorneyId;
	
	@Column(name = "DTE_SMNS_FILE_CT")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateSMNSFileCt;
	
	@Column(name = "CMPLN_DOCS_RCV")
	private Integer complnDocsRcvd;
	
	@Column(name = "ST_RCV_DTE")
	private Date stRcvDt;
	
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

	public Long getLawsuitId() {
		return lawsuitId;
	}

	public void setLawsuitId(Long lawsuitId) {
		this.lawsuitId = lawsuitId;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public Date getDisableDate() {
		return disableDate;
	}

	public void setDisableDate(Date disableDate) {
		this.disableDate = disableDate;
	}

	

	/**
	 * @return the petitioner
	 */
	public String getPetitioner() {
		return petitioner;
	}

	/**
	 * @param petitioner the petitioner to set
	 */
	public void setPetitioner(String petitioner) {
		this.petitioner = petitioner;
	}

	public String getMttrDspt() {
		return mttrDspt;
	}

	public void setMttrDspt(String mttrDspt) {
		this.mttrDspt = mttrDspt;
	}

	public Date getLawSuitFileDate() {
		return lawSuitFileDate;
	}

	public void setLawSuitFileDate(Date lawSuitFileDate) {
		this.lawSuitFileDate = lawSuitFileDate;
	}

	public Long getCounty() {
		return county;
	}

	public void setCounty(Long county) {
		this.county = county;
	}

	public Long getCtId() {
		return ctId;
	}

	public void setCtId(Long ctId) {
		this.ctId = ctId;
	}

	public String getDocketNumber() {
		return docketNumber;
	}

	public void setDocketNumber(String docketNumber) {
		this.docketNumber = docketNumber;
	}

	public Long getAttorneyId() {
		return attorneyId;
	}

	public void setAttorneyId(Long attorneyId) {
		this.attorneyId = attorneyId;
	}

	public Long getAttorneyFirmId() {
		return attorneyFirmId;
	}

	public void setAttorneyFirmId(Long attorneyFirmId) {
		this.attorneyFirmId = attorneyFirmId;
	}

	public Date getC28Date() {
		return c28Date;
	}

	public void setC28Date(Date c28Date) {
		this.c28Date = c28Date;
	}

	public Date getDateSecInjurySMNSReceived() {
		return dateSecInjurySMNSReceived;
	}

	public void setDateSecInjurySMNSReceived(Date dateSecInjurySMNSReceived) {
		this.dateSecInjurySMNSReceived = dateSecInjurySMNSReceived;
	}

	/**
	 * @return the complnDocsRcvd
	 */
	public Integer getComplnDocsRcvd() {
		return complnDocsRcvd;
	}

	/**
	 * @param complnDocsRcvd the complnDocsRcvd to set
	 */
	public void setComplnDocsRcvd(Integer complnDocsRcvd) {
		this.complnDocsRcvd = complnDocsRcvd;
	}

	/**
	 * @return the stRcvDt
	 */
	public Date getStRcvDt() {
		return stRcvDt;
	}

	/**
	 * @param stRcvDt the stRcvDt to set
	 */
	public void setStRcvDt(Date stRcvDt) {
		this.stRcvDt = stRcvDt;
	}

	public Long getSifAttorneyId() {
		return sifAttorneyId;
	}

	public void setSifAttorneyId(Long sifAttorneyId) {
		this.sifAttorneyId = sifAttorneyId;
	}

	public Date getDateSMNSFileCt() {
		return dateSMNSFileCt;
	}

	public void setDateSMNSFileCt(Date dateSMNSFileCt) {
		this.dateSMNSFileCt = dateSMNSFileCt;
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
