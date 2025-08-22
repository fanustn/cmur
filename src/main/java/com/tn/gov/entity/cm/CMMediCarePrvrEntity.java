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

@Entity(name = "CMMediCarePrvrEntity")
@Table(name = "TNC_CUT_CM_MED_CARE_PROV")
public class CMMediCarePrvrEntity implements Serializable {

	private static final long serialVersionUID = 4573843350054925L;

	@Id
	@Column(name = "MED_CARE_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CUT_CM_MED_CARE_SEQ")
	@SequenceGenerator(name = "TNC_CUT_CM_MED_CARE_SEQ", sequenceName = "TNC_CUT_CM_MED_CARE_SEQ", allocationSize = 1, initialValue = 1)
	private Long medCareId;

	@Column(name = "MED_CARE_FRST_NME", length = 30)
	private String firstName;

	@Column(name = "MED_CARE_MID_INI", length = 1)
	private String middleName;

	@Column(name = "MED_CARE_LAST_NME", length = 30)
	private String lastName;

	@Column(name = "LIC_NBR")
	private Long licenseNbr;	

	@Column(name = "CNTY_OF_INJR")
	private Long cntyOfInjr;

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

	@Column(name = "SPCL_CDE", length= 3)
	private String spclCode;

	@Column(name = "CNTY_CDE")
	private Long cntyCode;

	@Column(name = "STR1", length = 60)
	private String street1;

	@Column(name = "STR2", length = 60)
	private String street2;

	@Column(name = "CTY_NME", length = 30)
	private String city;

	@Column(name = "ST_CDE")
	private String state;

	@Column(name = "ZIP1")
	private Long zip1;

	@Column(name = "ZIP2")
	private Long zip2;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "EXP_DTE")
	private Date expDate;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ORG_LIC_ISS_DTE")
	private Date licenseDate;
	
	@Column(name = "VLDT")
	private Long vldt;

	@Column(name = "FILE_NBR", length = 10)
	private String fileNbr;

	@Column(name = "OUT_CTRY_ADDR", length = 35)
	private String outCtryAddress;

	@Column(name = "EXTRN_IND")
	private Long externalInd;
	
	@Transient
	private String action;

	public Long getMedCareId() {
		return medCareId;
	}

	public void setMedCareId(Long medCareId) {
		this.medCareId = medCareId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Long getLicenseNbr() {
		return licenseNbr;
	}

	public void setLicenseNbr(Long licenseNbr) {
		this.licenseNbr = licenseNbr;
	}

	public Long getCntyOfInjr() {
		return cntyOfInjr;
	}

	public void setCntyOfInjr(Long cntyOfInjr) {
		this.cntyOfInjr = cntyOfInjr;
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

	public String getSpclCode() {
		return spclCode;
	}

	public void setSpclCode(String spclCode) {
		this.spclCode = spclCode;
	}

	public Long getCntyCode() {
		return cntyCode;
	}

	public void setCntyCode(Long cntyCode) {
		this.cntyCode = cntyCode;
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

	public Date getExpDate() {
		return expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Date getLicenseDate() {
		return licenseDate;
	}

	public void setLicenseDate(Date licenseDate) {
		this.licenseDate = licenseDate;
	}

	public Long getVldt() {
		return vldt;
	}

	public void setVldt(Long vldt) {
		this.vldt = vldt;
	}

	public String getFileNbr() {
		return fileNbr;
	}

	public void setFileNbr(String fileNbr) {
		this.fileNbr = fileNbr;
	}

	public String getOutCtryAddress() {
		return outCtryAddress;
	}

	public void setOutCtryAddress(String outCtryAddress) {
		this.outCtryAddress = outCtryAddress;
	}

	public Long getExternalInd() {
		return externalInd;
	}

	public void setExternalInd(Long externalInd) {
		this.externalInd = externalInd;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "CMMediCarePrvrEntity [medCareId=" + medCareId + ", firstName=" + firstName + ", middleName="
				+ middleName + ", lastName=" + lastName + ", licenseNbr=" + licenseNbr + ", cntyOfInjr=" + cntyOfInjr
				+ ", closeDate=" + closeDate + ", userId=" + userId + ", dateCreated=" + dateCreated
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", spclCode=" + spclCode
				+ ", cntyCode=" + cntyCode + ", street1=" + street1 + ", street2=" + street2 + ", city=" + city
				+ ", state=" + state + ", zip1=" + zip1 + ", zip2=" + zip2 + ", expDate=" + expDate + ", licenseDate="
				+ licenseDate + ", vldt=" + vldt + ", fileNbr=" + fileNbr + ", outCtryAddress=" + outCtryAddress
				+ ", externalInd=" + externalInd + ", action=" + action + "]";
	}

	
}
