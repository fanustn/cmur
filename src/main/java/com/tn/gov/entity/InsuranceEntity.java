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
import javax.persistence.Transient;

@Entity(name="InsuranceEntity")
@Table(name="TNC_CT_INS_MSTR")
public class InsuranceEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 8775967166378971292L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="INS_MSTR_SEQ")
	@SequenceGenerator(name="INS_MSTR_SEQ", sequenceName="INS_MSTR_SEQ", allocationSize=1)
	@Column(name = "INS_ID", length = 10)
	private Long insuranceId;
	@Column(name = "INS_NME", length = 60)
	private String insuranceName;
	@Column(name = "EMAIL", length = 100)
	private String insEmail;
	@Column(name = "ADDR", length = 60)
	private String insAddress;
	@Column(name = "ADDR2", length = 60)
	private String insAddress2;
	@Column(name = "CTY", length = 40)
	private String insCity;
	@Column(name = "CNTY", length = 40)
	private String county;
	@Column(name = "ST", length = 2)
	private String insState;	
	@Column(name = "ZIP", length = 9)
	private String insZip;
	@Column(name = "ZIP2", length = 4)
	private String insZip2;
	@Column(name = "HME_PHNE_NBR", length = 20)
	private String homePhoneNo;
	@Column(name = "FAX_NBR", length = 20)
	private String faxNo;
	@Column(name = "CELL_PHNE_NBR", length = 20)
	private String mobilePhoneNo;
	@Column(name = "WRK_PHNE_NBR", length = 20)
	private String workPhoneNo;
	@Column(name = "ADJ_NME", length = 60)
	private String adjusterName;
	@Column(name = "SERV_BY", length = 5)
	private String serviceBy;
	@Column(name = "INS_IS_CLOS")
	private Boolean insIsClosed;

	@Column(name = "INS_CLOS_DTE")
	private Date insClsDate;
	@Column(name = "INS_CLOS_RSN", length = 100)
	private String insClsReason;
	
	@Transient
	private String action;

	
	public Boolean getInsIsClosed() {
		return insIsClosed;
	}


	public void setInsIsClosed(Boolean insIsClosed) {
		this.insIsClosed = insIsClosed;
	}


	public Date getInsClsDate() {
		return insClsDate;
	}


	public void setInsClsDate(Date insClsDate) {
		this.insClsDate = insClsDate;
	}


	public String getInsClsReason() {
		return insClsReason;
	}


	public void setInsClsReason(String insClsReason) {
		this.insClsReason = insClsReason;
	}



	


	public String getServiceBy() {
		return serviceBy;
	}


	public void setServiceBy(String serviceBy) {
		this.serviceBy = serviceBy;
	}


	public Long getInsuranceId() {
		return insuranceId;
	}


	public void setInsuranceId(Long insuranceId) {
		this.insuranceId = insuranceId;
	}


	public String getInsuranceName() {
		return insuranceName;
	}


	public void setInsuranceName(String insuranceName) {
		this.insuranceName = insuranceName;
	}


	public String getInsEmail() {
		return insEmail;
	}


	public void setInsEmail(String insEmail) {
		this.insEmail = insEmail;
	}


	public String getInsAddress() {
		return insAddress;
	}


	public void setInsAddress(String insAddress) {
		this.insAddress = insAddress;
	}


	public String getInsAddress2() {
		return insAddress2;
	}


	public void setInsAddress2(String insAddress2) {
		this.insAddress2 = insAddress2;
	}


	public String getInsCity() {
		return insCity;
	}


	public void setInsCity(String insCity) {
		this.insCity = insCity;
	}


	public String getCounty() {
		return county;
	}


	public void setCounty(String county) {
		this.county = county;
	}


	public String getInsState() {
		return insState;
	}


	public void setInsState(String insState) {
		this.insState = insState;
	}


	public String getInsZip() {
		return insZip;
	}


	public void setInsZip(String insZip) {
		this.insZip = insZip;
	}


	public String getInsZip2() {
		return insZip2;
	}


	public void setInsZip2(String insZip2) {
		this.insZip2 = insZip2;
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


	public String getAdjusterName() {
		return adjusterName;
	}


	public void setAdjusterName(String adjusterName) {
		this.adjusterName = adjusterName;
	}


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	@Override
	public String toString() {
		return "InsuranceEntity [insuranceId=" + insuranceId
				+ ", insuranceName=" + insuranceName + ", insEmail=" + insEmail
				+ ", insAddress=" + insAddress + ", insAddress2=" + insAddress2
				+ ", insCity=" + insCity + ", county=" + county + ", insState="
				+ insState + ", insZip=" + insZip + ", insZip2=" + insZip2
				+ ", homePhoneNo=" + homePhoneNo + ", faxNo=" + faxNo
				+ ", mobilePhoneNo=" + mobilePhoneNo + ", workPhoneNo="
				+ workPhoneNo + ", adjusterName=" + adjusterName
				+ ", serviceBy=" + serviceBy + ", insIsClosed=" + insIsClosed
				+ ", insClsDate=" + insClsDate + ", insClsReason="
				+ insClsReason + ", action=" + action + "]";
	}


		
	
}
