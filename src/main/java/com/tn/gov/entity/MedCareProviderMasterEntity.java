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

@Entity(name="MedCareProviderMasterEntity")
@Table(name="TNC_CUT_CM_MED_CARE_PROV")
public class MedCareProviderMasterEntity implements Serializable {
	
	private static final long serialVersionUID = 8775248638578971292L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CUT_CM_MED_CARE_SEQ")
	@SequenceGenerator(name="TNC_CUT_CM_MED_CARE_SEQ", sequenceName="TNC_CUT_CM_MED_CARE_SEQ", allocationSize=1)
	@Column(name = "MED_CARE_ID")
	private Long medCareId;
	
	
	@Column(name = "MED_CARE_FRST_NME")
	private String medCareFirstName;
	
	@Column(name = "MED_CARE_MID_INI")
	private String medCareMiddleInitial;
	@Column(name = "MED_CARE_LAST_NME")
	private String medCareLastName;
	@Column(name = "LIC_NBR")
	private Long licenseNumber;

	@Column(name = "CNTY_OF_INJR")
	private Long countyOfInjury;
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	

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


	@Column(name = "SPCL_CDE")
	private String specialityCode;

	@Column(name = "CNTY_CDE")
	private Long countyCode;
	
	@Column(name = "STR1")
	private String street1;
	@Column(name = "STR2")
	private String street2;
	@Column(name = "CTY_NME")
	private String city;
	@Column(name = "ST_CDE")
	private String stateCode;

	@Column(name = "ZIP1")
	private Long zip1;
	@Column(name = "ZIP2")
	private Long zip2;

	@Column(name = "EXP_DTE")
	private Date expirationDate;
	@Column(name = "ORG_LIC_ISS_DTE")
	private Date originalLicenseIssueDate;
	
	
	@Column(name = "VLDT")
	private Integer validated;


	@Column(name = "FILE_NBR")
	private String fileNumber;
	@Column(name = "OUT_CTRY_ADDR")
	private String outOfCountryAddress;

	@Column(name = "EXTRN_IND")
	private Integer externalIndictor;
	
	@Transient
	private String action;

	public Long getCountyOfInjury() {
		return countyOfInjury;
	}

	public void setCountyOfInjury(Long countyOfInjury) {
		this.countyOfInjury = countyOfInjury;
	}

	public Long getMedCareId() {
		return medCareId;
	}

	public void setMedCareId(Long medCareId) {
		this.medCareId = medCareId;
	}

	public String getMedCareFirstName() {
		return medCareFirstName;
	}

	public void setMedCareFirstName(String medCareFirstName) {
		this.medCareFirstName = medCareFirstName;
	}

	public String getMedCareMiddleInitial() {
		return medCareMiddleInitial;
	}

	public void setMedCareMiddleInitial(String medCareMiddleInitial) {
		this.medCareMiddleInitial = medCareMiddleInitial;
	}

	public String getMedCareLastName() {
		return medCareLastName;
	}

	public void setMedCareLastName(String medCareLastName) {
		this.medCareLastName = medCareLastName;
	}

	public Long getLicenseNumber() {
		return licenseNumber;
	}

	public void setLicenseNumber(Long licenseNumber) {
		this.licenseNumber = licenseNumber;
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

	public String getSpecialityCode() {
		return specialityCode;
	}

	public void setSpecialityCode(String specialityCode) {
		this.specialityCode = specialityCode;
	}

	public Long getCountyCode() {
		return countyCode;
	}

	public void setCountyCode(Long countyCode) {
		this.countyCode = countyCode;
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

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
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

	public Date getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	public Date getOriginalLicenseIssueDate() {
		return originalLicenseIssueDate;
	}

	public void setOriginalLicenseIssueDate(Date originalLicenseIssueDate) {
		this.originalLicenseIssueDate = originalLicenseIssueDate;
	}

	public Integer getValidated() {
		return validated;
	}

	public void setValidated(Integer validated) {
		this.validated = validated;
	}

	public String getFileNumber() {
		return fileNumber;
	}

	public void setFileNumber(String fileNumber) {
		this.fileNumber = fileNumber;
	}

	public String getOutOfCountryAddress() {
		return outOfCountryAddress;
	}

	public void setOutOfCountryAddress(String outOfCountryAddress) {
		this.outOfCountryAddress = outOfCountryAddress;
	}

	public Integer getExternalIndictor() {
		return externalIndictor;
	}

	public void setExternalIndictor(Integer externalIndictor) {
		this.externalIndictor = externalIndictor;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((city == null) ? 0 : city.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((countyCode == null) ? 0 : countyCode.hashCode());
		result = prime * result + ((countyOfInjury == null) ? 0 : countyOfInjury.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((expirationDate == null) ? 0 : expirationDate.hashCode());
		result = prime * result + ((externalIndictor == null) ? 0 : externalIndictor.hashCode());
		result = prime * result + ((fileNumber == null) ? 0 : fileNumber.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((licenseNumber == null) ? 0 : licenseNumber.hashCode());
		result = prime * result + ((medCareFirstName == null) ? 0 : medCareFirstName.hashCode());
		result = prime * result + ((medCareId == null) ? 0 : medCareId.hashCode());
		result = prime * result + ((medCareLastName == null) ? 0 : medCareLastName.hashCode());
		result = prime * result + ((medCareMiddleInitial == null) ? 0 : medCareMiddleInitial.hashCode());
		result = prime * result + ((originalLicenseIssueDate == null) ? 0 : originalLicenseIssueDate.hashCode());
		result = prime * result + ((outOfCountryAddress == null) ? 0 : outOfCountryAddress.hashCode());
		result = prime * result + ((specialityCode == null) ? 0 : specialityCode.hashCode());
		result = prime * result + ((stateCode == null) ? 0 : stateCode.hashCode());
		result = prime * result + ((street1 == null) ? 0 : street1.hashCode());
		result = prime * result + ((street2 == null) ? 0 : street2.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((validated == null) ? 0 : validated.hashCode());
		result = prime * result + ((zip1 == null) ? 0 : zip1.hashCode());
		result = prime * result + ((zip2 == null) ? 0 : zip2.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MedCareProviderMasterEntity other = (MedCareProviderMasterEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (city == null) {
			if (other.city != null)
				return false;
		} else if (!city.equals(other.city))
			return false;
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;
		if (countyCode == null) {
			if (other.countyCode != null)
				return false;
		} else if (!countyCode.equals(other.countyCode))
			return false;
		if (countyOfInjury == null) {
			if (other.countyOfInjury != null)
				return false;
		} else if (!countyOfInjury.equals(other.countyOfInjury))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (expirationDate == null) {
			if (other.expirationDate != null)
				return false;
		} else if (!expirationDate.equals(other.expirationDate))
			return false;
		if (externalIndictor == null) {
			if (other.externalIndictor != null)
				return false;
		} else if (!externalIndictor.equals(other.externalIndictor))
			return false;
		if (fileNumber == null) {
			if (other.fileNumber != null)
				return false;
		} else if (!fileNumber.equals(other.fileNumber))
			return false;
		if (lastUpdatedBy == null) {
			if (other.lastUpdatedBy != null)
				return false;
		} else if (!lastUpdatedBy.equals(other.lastUpdatedBy))
			return false;
		if (lastUpdatedDate == null) {
			if (other.lastUpdatedDate != null)
				return false;
		} else if (!lastUpdatedDate.equals(other.lastUpdatedDate))
			return false;
		if (licenseNumber == null) {
			if (other.licenseNumber != null)
				return false;
		} else if (!licenseNumber.equals(other.licenseNumber))
			return false;
		if (medCareFirstName == null) {
			if (other.medCareFirstName != null)
				return false;
		} else if (!medCareFirstName.equals(other.medCareFirstName))
			return false;
		if (medCareId == null) {
			if (other.medCareId != null)
				return false;
		} else if (!medCareId.equals(other.medCareId))
			return false;
		if (medCareLastName == null) {
			if (other.medCareLastName != null)
				return false;
		} else if (!medCareLastName.equals(other.medCareLastName))
			return false;
		if (medCareMiddleInitial == null) {
			if (other.medCareMiddleInitial != null)
				return false;
		} else if (!medCareMiddleInitial.equals(other.medCareMiddleInitial))
			return false;
		if (originalLicenseIssueDate == null) {
			if (other.originalLicenseIssueDate != null)
				return false;
		} else if (!originalLicenseIssueDate.equals(other.originalLicenseIssueDate))
			return false;
		if (outOfCountryAddress == null) {
			if (other.outOfCountryAddress != null)
				return false;
		} else if (!outOfCountryAddress.equals(other.outOfCountryAddress))
			return false;
		if (specialityCode == null) {
			if (other.specialityCode != null)
				return false;
		} else if (!specialityCode.equals(other.specialityCode))
			return false;
		if (stateCode == null) {
			if (other.stateCode != null)
				return false;
		} else if (!stateCode.equals(other.stateCode))
			return false;
		if (street1 == null) {
			if (other.street1 != null)
				return false;
		} else if (!street1.equals(other.street1))
			return false;
		if (street2 == null) {
			if (other.street2 != null)
				return false;
		} else if (!street2.equals(other.street2))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		if (validated == null) {
			if (other.validated != null)
				return false;
		} else if (!validated.equals(other.validated))
			return false;
		if (zip1 == null) {
			if (other.zip1 != null)
				return false;
		} else if (!zip1.equals(other.zip1))
			return false;
		if (zip2 == null) {
			if (other.zip2 != null)
				return false;
		} else if (!zip2.equals(other.zip2))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "MedCareProviderMasterEntity [medCareId=" + medCareId + ", medCareFirstName=" + medCareFirstName
				+ ", medCareMiddleInitial=" + medCareMiddleInitial + ", medCareLastName=" + medCareLastName
				+ ", licenseNumber=" + licenseNumber + ", countyOfInjury=" + countyOfInjury + ", closeDate=" + closeDate
				+ ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", specialityCode=" + specialityCode + ", countyCode=" + countyCode
				+ ", street1=" + street1 + ", street2=" + street2 + ", city=" + city + ", stateCode=" + stateCode
				+ ", zip1=" + zip1 + ", zip2=" + zip2 + ", expirationDate=" + expirationDate
				+ ", originalLicenseIssueDate=" + originalLicenseIssueDate + ", validated=" + validated
				+ ", fileNumber=" + fileNumber + ", outOfCountryAddress=" + outOfCountryAddress + ", externalIndictor="
				+ externalIndictor + ", action=" + action + "]";
	}


}
