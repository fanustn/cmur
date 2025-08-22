package com.tn.gov.entity.most;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "AreaOfficeMasterEntity")
@Table(name = "TNC_BRT_AREA_OFFICE_MASTER")
public class AreaOfficeMasterEntity implements Serializable {
	
	private static final long serialVersionUID = 4388043235308358550L;

	@Id	
	@Column(name = "AREA_OFFC_ID", nullable = false)
	private Long areaOfficeId;
	
	@Column(name = "AREA_OFFC_NME", nullable = false)
	private String areaOfficeName;
	
	@Column(name = "STR_1")
	private String street1;
	
	@Column(name = "STR_2")
	private String street2;
	
	@Column(name = "CTY")
	private String city;
	
	@Column(name = "ST")
	private String state;
	
	@Column(name = "ZIP_1")
	private Long zip1;
	
	@Column(name = "ZIP_2")
	private Long zip2;
	
	@Column(name = "CNTY_CDE")
	private Long countyCode;
	
	@Column(name = "PHNE")
	private Long phone;
	
	@Column(name = "FAX")
	private Long fax;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	
	@Column(name = "USERID")
	private String userId;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;
	
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;
	
	@Column(name = "VLDT")
	private Long validated;
	
	@Column(name = "CNFR_RMS")
	private Long conferenceRooms;
	
	@Transient
	private String action;

	public Long getAreaOfficeId() {
		return areaOfficeId;
	}

	public void setAreaOfficeId(Long areaOfficeId) {
		this.areaOfficeId = areaOfficeId;
	}

	public String getAreaOfficeName() {
		return areaOfficeName;
	}

	public void setAreaOfficeName(String areaOfficeName) {
		this.areaOfficeName = areaOfficeName;
	}

	public String getStreet1() {
		return street1;
	}

	public void setStreet1(String street1) {
		this.street1 = street1;
	}

	public String getStreet2() {
		return street2;
	}

	public void setStreet2(String street2) {
		this.street2 = street2;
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

	public Long getZip1() {
		return zip1;
	}

	public void setZip1(Long zip1) {
		this.zip1 = zip1;
	}

	public Long getZip2() {
		return zip2;
	}

	public void setZip2(Long zip2) {
		this.zip2 = zip2;
	}

	public Long getCountyCode() {
		return countyCode;
	}

	public void setCountyCode(Long countyCode) {
		this.countyCode = countyCode;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public Long getFax() {
		return fax;
	}

	public void setFax(Long fax) {
		this.fax = fax;
	}

	public Date getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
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

	public Long getValidated() {
		return validated;
	}

	public void setValidated(Long validated) {
		this.validated = validated;
	}

	public Long getConferenceRooms() {
		return conferenceRooms;
	}

	public void setConferenceRooms(Long conferenceRooms) {
		this.conferenceRooms = conferenceRooms;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}
	
	@Override
	public String toString() {
		return "AreaOfficeMasterEntity [areaOfficeId=" + areaOfficeId + ", areaOfficeName="
				+ areaOfficeName + ", street1=" + street1 + ", street2="
				+ street2 + ", city=" + city + ", state=" + state + ", zip1=" + zip1 + ", zip2=" + zip2 
				+ ", countyCode=" + countyCode + ", phone=" + phone + ", fax=" + fax 
				+ ", closeDate=" + closeDate + ", userId="
				+ userId + ", dateCreated=" + dateCreated
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate 
				+ ", validated=" + validated + ", conferenceRooms=" + conferenceRooms  
				+ ", action=" + action + "]";
	}	

}
