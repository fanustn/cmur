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

@Entity(name="SICCodesMasterEntity")
@Table(name="TNC_EMT_SIC_CODES")
public class SICCodesMasterEntity implements Serializable {

	private static final long serialVersionUID = 8775935666378279192L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_SIC_CDE_SEQ")
	@SequenceGenerator(name="TNC_SIC_CDE_SEQ", sequenceName="TNC_SIC_CDE_SEQ", allocationSize=1)
	@Column(name = "CAT_ID", nullable = false)
	private String categoryId;
	
	@Column(name = "SIC_DESC", nullable = false)
	private String categoryDescription;
	
	@Column(name = "NAICS_CDE", nullable = false)
	private String naicsCode;
	
	@Column(name = "SIC_CDE")
	private String sicCode;
	
	
	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;

	 
	public String getNaicsCode() {
		return naicsCode;
	}

	public void setNaicsCode(String naicsCode) {
		this.naicsCode = naicsCode;
	}

	public String getSicCode() {
		return sicCode;
	}

	public void setSicCode(String sicCode) {
		this.sicCode = sicCode;
	}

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
	
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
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

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryDescription() {
		return categoryDescription;
	}

	public void setCategoryDescription(String categoryDescription) {
		this.categoryDescription = categoryDescription;
	}

	@Override
	public String toString() {
		return "SICCategoriesMasterEntity [categoryId=" + categoryId + ", categoryDescription=" + categoryDescription
				+ ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", action=" + action + "]";
	}


}
