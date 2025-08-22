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

@Entity(name="TPAEntity")
@Table(name="TNC_CT_TPA_MSTR")
public class TPAEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TPA_MSTR_SEQ")
	@SequenceGenerator(name="TPA_MSTR_SEQ", sequenceName="TPA_MSTR_SEQ", allocationSize=1)
	@Column(name = "TPA_ID", length = 10)
	private Long tpaId;
	@Column(name = "TPA_NME", length = 60)
	private String tpaName;
	@Column(name = "EMAIL", length = 100)
	private String tpaEmail;
	@Column(name = "ADDR", length = 60)
	private String tpaAddress;
	@Column(name = "ADDR2", length = 60)
	private String tpaAddress2;
	@Column(name = "CTY", length = 40)
	private String tpaCity;
	@Column(name = "CNTY", length = 40)
	private String county;
	@Column(name = "ST", length = 2)
	private String tpaState;	
	@Column(name = "ZIP", length = 9)
	private String tpaZip;
	@Column(name = "ZIP2", length = 9)
	private String tpaZip2;
	@Column(name = "HME_PHNE_NBR", length = 20)
	private String homePhoneNo;
	@Column(name = "FAX_NBR", length = 20)
	private String faxNo;
	@Column(name = "CELL_PHNE_NBR", length = 20)
	private String mobilePhoneNo;
	@Column(name = "WRK_PHNE_NBR", length = 20)
	private String workPhoneNo;
	@Column(name = "SERV_BY", length = 5)
	private String serviceBy;
	@Column(name = "ADJ_NME", length = 60)
	private String adjusterName;
	@Column(name = "TPA_IS_CLOS")
	private Boolean tpaIsClosed;
	@Column(name = "TPA_CLOS_DTE")
	private Date tpaClsDate;
	@Column(name = "TPA_CLOS_RSN", length = 100)
	private String tpaClsReason;
	//@Temporal(TemporalType.DATE)
    // @Column(name = "CRTE_DTE", nullable = false, updatable=false)
    // private Date createdDate;
	//@Column(name = "CRTE_BY", nullable = false, updatable=false)
	//private String createdBy;
	//@Column(name = "LAST_UPDT_BY")
	//private String lastUpdatedBy;	
    //@Temporal(TemporalType.DATE)
    //@Column(name = "LAST_UPDT_DTE")
    //private Date lastUpdatedDate;
	
	@Transient
	private String action;
	
	public Boolean getTpaIsClosed() {
		return tpaIsClosed;
	}



	public void setTpaIsClosed(Boolean tpaIsClosed) {
		this.tpaIsClosed = tpaIsClosed;
	}



	public Date getTpaClsDate() {
		return tpaClsDate;
	}



	public void setTpaClsDate(Date tpaClsDate) {
		this.tpaClsDate = tpaClsDate;
	}



	public String getTpaClsReason() {
		return tpaClsReason;
	}



	public void setTpaClsReason(String tpaClsReason) {
		this.tpaClsReason = tpaClsReason;
	}	
	
	public String getAdjusterName() {
		return adjusterName;
	}



	public void setAdjusterName(String adjusterName) {
		this.adjusterName = adjusterName;
	}


	public String getServiceBy() {
		return serviceBy;
	}



	public void setServiceBy(String serviceBy) {
		this.serviceBy = serviceBy;
	}



	public Long getTpaId() {
		return tpaId;
	}



	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}



	public String getTpaName() {
		return tpaName;
	}



	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}



	public String getTpaEmail() {
		return tpaEmail;
	}



	public void setTpaEmail(String tpaEmail) {
		this.tpaEmail = tpaEmail;
	}



	public String getTpaAddress() {
		return tpaAddress;
	}



	public void setTpaAddress(String tpaAddress) {
		this.tpaAddress = tpaAddress;
	}



	public String getTpaAddress2() {
		return tpaAddress2;
	}



	public void setTpaAddress2(String tpaAddress2) {
		this.tpaAddress2 = tpaAddress2;
	}



	public String getTpaCity() {
		return tpaCity;
	}



	public void setTpaCity(String tpaCity) {
		this.tpaCity = tpaCity;
	}



	public String getCounty() {
		return county;
	}



	public void setCounty(String county) {
		this.county = county;
	}



	public String getTpaState() {
		return tpaState;
	}



	public void setTpaState(String tpaState) {
		this.tpaState = tpaState;
	}



	public String getTpaZip() {
		return tpaZip;
	}



	public void setTpaZip(String tpaZip) {
		this.tpaZip = tpaZip;
	}



	public String getTpaZip2() {
		return tpaZip2;
	}



	public void setTpaZip2(String tpaZip2) {
		this.tpaZip2 = tpaZip2;
	}



	public String getHomePhoneNo() {
		return homePhoneNo;
	}



	public void setHomePhoneNo(String homePhoneNo) {
		this.homePhoneNo = homePhoneNo;
	}



	public String getFaxNo() {
		return faxNo;
	}



	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}



	public String getMobilePhoneNo() {
		return mobilePhoneNo;
	}



	public void setMobilePhoneNo(String mobilePhoneNo) {
		this.mobilePhoneNo = mobilePhoneNo;
	}



	public String getWorkPhoneNo() {
		return workPhoneNo;
	}



	public void setWorkPhoneNo(String workPhoneNo) {
		this.workPhoneNo = workPhoneNo;
	}


	/*
	public Date getCreatedDate() {
		return createdDate;
	}



	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}



	public String getCreatedBy() {
		return createdBy;
	}



	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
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

*/

	public String getAction() {
		return action;
	}



	public void setAction(String action) {
		this.action = action;
	}



	@Override
	public String toString() {
		return "TPAEntity [tpaId=" + tpaId + ", tpaName=" + tpaName
				+ ", tpaEmail=" + tpaEmail + ", tpaAddress=" + tpaAddress
				+ ", tpaAddress2=" + tpaAddress2 + ", tpaCity=" + tpaCity
				+ ", county=" + county + ", tpaState=" + tpaState + ", tpaZip="
				+ tpaZip + ", tpaZip2=" + tpaZip2 + ", homePhoneNo="
				+ homePhoneNo + ", faxNo=" + faxNo + ", mobilePhoneNo="
				+ mobilePhoneNo + ", workPhoneNo=" + workPhoneNo
				+ ", serviceBy=" + serviceBy + ", adjusterName=" + adjusterName 
				+ ", action=" + action + "]";
	}




	
	
	
}
