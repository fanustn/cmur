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

@Entity(name="AttorneyEntity")
@Table(name="TNC_CT_ATTY_MSTR")
public class AttorneyEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="ATTY_MSTR_SEQ")
	@SequenceGenerator(name="ATTY_MSTR_SEQ", sequenceName="ATTY_MSTR_SEQ", allocationSize=1)
	@Column(name = "ATTY_ID")
	private Long attorneyId;
	@Column(name = "ATTY_NME", length = 60)
	private String attorneyName;
	@Column(name = "EMAIL", length = 100)
	private String attorneyEmail;
	@Column(name = "BPR", length = 40)
	private String bpr;
	@Column(name = "ATTY_HME_PHNE_NBR", length = 20)
	private String attorneyHomePhoneNo;
	@Column(name = "ATTY_FAX_NBR", length = 20)
	private String attorneyfaxNo;
	@Column(name = "ATTY_CELL_PHNE_NBR", length = 20)
	private String attorneyMobilePhoneNo;
	@Column(name = "ATTY_WRK_PHNE_NBR", length = 20)
	private String attorneyWorkPhoneNo;
	@Column(name = "CNTCT_NME", length = 60)
	private String contactPerson;
	@Column(name = "CNTCT_EMAIL", length = 100)
	private String contactEmail;
	@Column(name = "CNTCT_HME_PHNE_NBR", length = 20)
	private String contactHomePhoneNo;
	@Column(name = "CNTCT_FAX_NBR", length = 20)
	private String contactfaxNo;
	@Column(name = "CNTCT_CELL_PHNE_NBR", length = 20)
	private String contactMobilePhoneNo;
	@Column(name = "CNTCT_WRK_PHNE_NBR", length = 20)
	private String contactWorkPhoneNo;
	@Column(name = "ADDR1", length = 100)
	private String address1;
	@Column(name = "ADDR2", length = 100)
	private String address2;
	@Column(name = "CTY", length = 100)
	private String city;
	@Column(name = "ST", length = 100)
	private String state;
	@Column(name = "ZIP", length = 100)
	private String zip;
	@Column(name = "ZIP2", length = 100)
	private String zip2;
	@Column(name = "CNTY", length = 100)
	private String county;
	@Column(name = "STA")
	private Boolean stateAttorney;
	@Column(name = "ATTY_SERV_BY", length = 5)
	private String attorneyServiceBy;
	@Column(name = "CNTCT_SERV_BY", length = 5)
	private String attorneyContactServiceBy;
	@Column(name = "ATTY_IS_CLOS")
	private Boolean attyIsClosed;
	@Column(name = "ATTY_CLOS_DTE")
	private Date attyClsDate;
	@Column(name = "ATTY_CLOS_RSN", length = 100)
	private String attyClsReason;
	@Column(name = "ATTY_NOTE_SPNSH")
	private Boolean attyNoteInSpanish;
	
	@Transient
	private String action;
	
	
	
	
	public Boolean getAttyIsClosed() {
		return attyIsClosed;
	}

	public void setAttyIsClosed(Boolean attyIsClosed) {
		this.attyIsClosed = attyIsClosed;
	}

	public Date getAttyClsDate() {
		return attyClsDate;
	}

	public void setAttyClsDate(Date attyClsDate) {
		this.attyClsDate = attyClsDate;
	}

	public String getAttyClsReason() {
		return attyClsReason;
	}

	public void setAttyClsReason(String attyClsReason) {
		this.attyClsReason = attyClsReason;
	}

	public Boolean getStateAttorney() {
		return stateAttorney;
	}



	public String getAttorneyServiceBy() {
		return attorneyServiceBy;
	}

	public void setAttorneyServiceBy(String attorneyServiceBy) {
		this.attorneyServiceBy = attorneyServiceBy;
	}

	public String getAttorneyContactServiceBy() {
		return attorneyContactServiceBy;
	}

	public void setAttorneyContactServiceBy(String attorneyContactServiceBy) {
		this.attorneyContactServiceBy = attorneyContactServiceBy;
	}

	public String getZip2() {
		return zip2;
	}

	public void setZip2(String zip2) {
		this.zip2 = zip2;
	}

	public String getContactHomePhoneNo() {
		return contactHomePhoneNo;
	}

	public void setContactHomePhoneNo(String contactHomePhoneNo) {
		this.contactHomePhoneNo = contactHomePhoneNo;
	}

	public String getContactfaxNo() {
		return contactfaxNo;
	}

	public void setContactfaxNo(String contactfaxNo) {
		this.contactfaxNo = contactfaxNo;
	}

	public String getContactMobilePhoneNo() {
		return contactMobilePhoneNo;
	}

	public void setContactMobilePhoneNo(String contactMobilePhoneNo) {
		this.contactMobilePhoneNo = contactMobilePhoneNo;
	}

	public String getContactWorkPhoneNo() {
		return contactWorkPhoneNo;
	}

	public void setContactWorkPhoneNo(String contactWorkPhoneNo) {
		this.contactWorkPhoneNo = contactWorkPhoneNo;
	}

	

	public Long getAttorneyId() {
		return attorneyId;
	}

	public void setAttorneyId(Long attorneyId) {
		this.attorneyId = attorneyId;
	}

	public String getAttorneyName() {
		return attorneyName;
	}

	public void setAttorneyName(String attorneyName) {
		this.attorneyName = attorneyName;
	}

	public String getAttorneyEmail() {
		return attorneyEmail;
	}

	public void setAttorneyEmail(String attorneyEmail) {
		this.attorneyEmail = attorneyEmail;
	}

	public String getBpr() {
		return bpr;
	}

	public void setBpr(String bpr) {
		this.bpr = bpr;
	}



	public String getAttorneyHomePhoneNo() {
		return attorneyHomePhoneNo;
	}

	public void setAttorneyHomePhoneNo(String attorneyHomePhoneNo) {
		this.attorneyHomePhoneNo = attorneyHomePhoneNo;
	}

	public String getAttorneyfaxNo() {
		return attorneyfaxNo;
	}

	public void setAttorneyfaxNo(String attorneyfaxNo) {
		this.attorneyfaxNo = attorneyfaxNo;
	}

	public String getAttorneyMobilePhoneNo() {
		return attorneyMobilePhoneNo;
	}

	public void setAttorneyMobilePhoneNo(String attorneyMobilePhoneNo) {
		this.attorneyMobilePhoneNo = attorneyMobilePhoneNo;
	}

	public String getAttorneyWorkPhoneNo() {
		return attorneyWorkPhoneNo;
	}

	public void setAttorneyWorkPhoneNo(String attorneyWorkPhoneNo) {
		this.attorneyWorkPhoneNo = attorneyWorkPhoneNo;
	}



	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public Boolean isStateAttorney() {
		return stateAttorney;
	}

	public void setStateAttorney(Boolean stateAttorney) {
		this.stateAttorney = stateAttorney;
	}

	public Boolean getAttyNoteInSpanish() {
		return attyNoteInSpanish;
	}

	public void setAttyNoteInSpanish(Boolean attyNoteInSpanish) {
		this.attyNoteInSpanish = attyNoteInSpanish;
	}

	@Override
	public String toString() {
		return "AttorneyEntity [attorneyId=" + attorneyId + ", attorneyName="
				+ attorneyName + ", attorneyEmail=" + attorneyEmail + ", bpr="
				+ bpr + ", attorneyHomePhoneNo=" + attorneyHomePhoneNo
				+ ", attorneyfaxNo=" + attorneyfaxNo
				+ ", attorneyMobilePhoneNo=" + attorneyMobilePhoneNo
				+ ", attorneyWorkPhoneNo=" + attorneyWorkPhoneNo
				+ ", contactPerson=" + contactPerson + ", contactEmail="
				+ contactEmail + ", contactHomePhoneNo=" + contactHomePhoneNo
				+ ", contactfaxNo=" + contactfaxNo + ", contactMobilePhoneNo="
				+ contactMobilePhoneNo + ", contactWorkPhoneNo="
				+ contactWorkPhoneNo + ", address1=" + address1 + ", address2="
				+ address2 + ", city=" + city + ", state=" + state + ", zip="
				+ zip + ", zip2=" + zip2 + ", county=" + county
				+ ", stateAttorney=" + stateAttorney + ", attorneyServiceBy="
				+ attorneyServiceBy + ", attorneyContactServiceBy="
				+ attorneyContactServiceBy + ", attyisClosed=" + attyIsClosed
				+ ", attyClsDate=" + attyClsDate + ", attyClsReason="
				+ attyClsReason + ", attyNoteInSpanish=" + attyNoteInSpanish + ", action=" + action + "]";
	}

	
	
}
