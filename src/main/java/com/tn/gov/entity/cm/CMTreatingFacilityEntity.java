package com.tn.gov.entity.cm;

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

@Entity(name = "CMTreatingFacilityEntity")
@Table(name = "TNC_CUT_UR_TREATING_FACILITY")
public class CMTreatingFacilityEntity implements Serializable {

	private static final long serialVersionUID = 1321943350054925L;

	@Id
	@Column(name = "FAC_ID")
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CUT_UR_TREAT_FAC_SEQ")
	//@SequenceGenerator(name = "TNC_CUT_UR_TREAT_FAC_SEQ", sequenceName = "TNC_CUT_UR_TREAT_FAC_SEQ", allocationSize = 1, initialValue = 1)
	private Long facilityId;

	@Column(name = "FAC_NME", length = 90)
	private String facilityName;

	@Column(name = "STR_LINE_1", length = 30)
	private String street1;

	@Column(name = "STR_LINE_2", length = 30)
	private String street2;

	@Column(name = "CTY", length = 30)
	private String city;

	@Column(name = "STATE")
	private String state;

	@Column(name = "ZIP_1")
	private Long zip1;

	@Column(name = "ZIP_2")
	private Long zip2;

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
	private Long vldt;

	@Column(name = "FAC_CDE", length = 3)
	private String facilityCode;

	@Column(name = "CNTY_CDE")
	private Long cntyCode;

	@Column(name = "EXTRN_IND")
	private Long externalInd;

	@Column(name = "LIC_NBR")
	private Long licenseNbr;

	@Column(name = "PROF_CDE")
	private Long profCode;
	
	@Transient
	private String action;

	public Long getFacilityId() {
		return facilityId;
	}

	public void setFacilityId(Long facilityId) {
		this.facilityId = facilityId;
	}

	public String getFacilityName() {
		return facilityName;
	}

	public void setFacilityName(String facilityName) {
		this.facilityName = facilityName;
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

	public Long getVldt() {
		return vldt;
	}

	public void setVldt(Long vldt) {
		this.vldt = vldt;
	}

	public String getFacilityCode() {
		return facilityCode;
	}

	public void setFacilityCode(String facilityCode) {
		this.facilityCode = facilityCode;
	}

	public Long getCntyCode() {
		return cntyCode;
	}

	public void setCntyCode(Long cntyCode) {
		this.cntyCode = cntyCode;
	}

	public Long getExternalInd() {
		return externalInd;
	}

	public void setExternalInd(Long externalInd) {
		this.externalInd = externalInd;
	}

	public Long getLicenseNbr() {
		return licenseNbr;
	}

	public void setLicenseNbr(Long licenseNbr) {
		this.licenseNbr = licenseNbr;
	}

	public Long getProfCode() {
		return profCode;
	}

	public void setProfCode(Long profCode) {
		this.profCode = profCode;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "CMTreatingFacilityEntity [facilityId=" + facilityId + ", facilityName=" + facilityName + ", street1="
				+ street1 + ", street2=" + street2 + ", city=" + city + ", state=" + state + ", zip1=" + zip1
				+ ", zip2=" + zip2 + ", closeDate=" + closeDate + ", userId=" + userId + ", dateCreated=" + dateCreated
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", vldt=" + vldt
				+ ", facilityCode=" + facilityCode + ", cntyCode=" + cntyCode + ", externalInd=" + externalInd
				+ ", licenseNbr=" + licenseNbr + ", profCode=" + profCode + ", action=" + action + "]";
	}
	
	
	
}
