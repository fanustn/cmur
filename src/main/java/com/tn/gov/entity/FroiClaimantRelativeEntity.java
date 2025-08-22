package com.tn.gov.entity;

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

@Entity(name = "FroiClaimantRelativeEntity")
@Table(name = "TNC_CLT_CLMNT_RNT_DTL")
public class FroiClaimantRelativeEntity {

	
	
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_CLMNT_RNT_DTL_SEQ")
	//@SequenceGenerator(name="TNC_CLT_CLMNT_RNT_DTL_SEQ", sequenceName="TNC_CLT_CLMNT_RNT_DTL_SEQ", allocationSize=1)
	@Column(name = "CLMNT_RLT_ID")
	private Long claimantRelativeId;
	
	@Column(name = "CLM_TRAN_NBR")
	private Long claimtransNumber;
	
	
	@Column(name = "RLT_NME")
	private String relativeName;
	
	
	@Column(name = "RLT_ADDR_1")
	private String relativeAddress1;
	@Column(name = "RLT_ADDR_2")
	private String relativeAddress2;
	@Column(name = "RLT_CTY")
	private String relativeCity;
	@Column(name = "RLT_ST_ID")
	private String relativeStateId;

	@Column(name = "RLT_ZIP1")
	private Integer zip1;
	@Column(name = "RLT_ZIP2")
	private Integer zip2;

	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;
	 
	@Temporal(TemporalType.DATE)
    @Column(name = "DTE_CRTE", nullable = false, updatable=false)
    private Date createdDate;

	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "DTE_LAST_UPDT", nullable = false)
    private Date lastUpdatedDate;
    
    @Transient
	private String action;
	
	@Transient
	private String success;
	
	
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

	public Long getClaimantRelativeId() {
		return claimantRelativeId;
	}

	public void setClaimantRelativeId(Long claimantRelativeId) {
		this.claimantRelativeId = claimantRelativeId;
	}

	public Long getClaimtransNumber() {
		return claimtransNumber;
	}

	public void setClaimtransNumber(Long claimtransNumber) {
		this.claimtransNumber = claimtransNumber;
	}

	public String getRelativeName() {
		return relativeName;
	}

	public void setRelativeName(String relativeName) {
		this.relativeName = relativeName;
	}

	public String getRelativeAddress1() {
		return relativeAddress1;
	}

	public void setRelativeAddress1(String relativeAddress1) {
		this.relativeAddress1 = relativeAddress1;
	}

	public String getRelativeAddress2() {
		return relativeAddress2;
	}

	public void setRelativeAddress2(String relativeAddress2) {
		this.relativeAddress2 = relativeAddress2;
	}

	public String getRelativeCity() {
		return relativeCity;
	}

	public void setRelativeCity(String relativeCity) {
		this.relativeCity = relativeCity;
	}

	public String getRelativeStateId() {
		return relativeStateId;
	}

	public void setRelativeStateId(String relativeStateId) {
		this.relativeStateId = relativeStateId;
	}

	public Integer getZip1() {
		return zip1;
	}

	public void setZip1(Integer zip1) {
		this.zip1 = zip1;
	}

	public Integer getZip2() {
		return zip2;
	}

	public void setZip2(Integer zip2) {
		this.zip2 = zip2;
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

    
    

}
