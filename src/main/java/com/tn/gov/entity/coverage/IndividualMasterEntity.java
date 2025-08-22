package com.tn.gov.entity.coverage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;

import javax.persistence.Id;

import javax.persistence.Table;

import javax.persistence.Transient;

@Entity(name = "IndividualMasterEntity")
@Table(name = "TNC_COT_INDIVIDUAL_MASTER")
public class IndividualMasterEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_COT_INDIVIDUAL_MASTER_SEQ")
	//@SequenceGenerator(name="TNC_COT_INDIVIDUAL_MASTER_SEQ", sequenceName="TNC_COT_INDIVIDUAL_MASTER_SEQ", allocationSize=1)
	@Column(name = "INDV_ID", nullable = false)
	private Long individualId;
	
	@Column(name = "INDV_FRST_NME")
	private String individualFirstName;	
	
	@Column(name = "INDV_MID_INI")
	private String individualMiddleInitial;	
	
	@Column(name = "INDV_LAST_NME")
	private String individualLastName;	

	@Column(name = "SSN", nullable = false)
	private Long ssn;
	
	@Column(name = "STR")
	private String street;	
	
	@Column(name = "CTY_NME")
	private String cityName;	
	
	@Column(name = "ST_CDE")
	private String stateCode;	
	
	@Column(name = "CNTY_CDE")
	private Long countyCode;
	
	@Column(name = "ZIP1")
	private Integer zip1;	
	@Column(name = "ZIP2")
	private Integer zip2;
	
	@Column(name = "PHNE")
	private String phone;	
	@Column(name = "FAX")
	private String fax;	
	@Column(name = "EMAIL")
	private String email;	
	
	@Column(name = "FORM_ID")
	private String formId;	
	
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date createdDate;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;


    @Column(name = "VLDT")
	private Integer validated;
    
	@Transient
	private String action;

	public Long getIndividualId() {
		return individualId;
	}

	public void setIndividualId(Long individualId) {
		this.individualId = individualId;
	}

	public String getIndividualFirstName() {
		return individualFirstName;
	}

	public void setIndividualFirstName(String individualFirstName) {
		this.individualFirstName = individualFirstName;
	}

	public String getIndividualMiddleInitial() {
		return individualMiddleInitial;
	}

	public void setIndividualMiddleInitial(String individualMiddleInitial) {
		this.individualMiddleInitial = individualMiddleInitial;
	}

	public String getIndividualLastName() {
		return individualLastName;
	}

	public void setIndividualLastName(String individualLastName) {
		this.individualLastName = individualLastName;
	}

	public Long getSsn() {
		return ssn;
	}

	public void setSsn(Long ssn) {
		this.ssn = ssn;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public Long getCountyCode() {
		return countyCode;
	}

	public void setCountyCode(Long countyCode) {
		this.countyCode = countyCode;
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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFormId() {
		return formId;
	}

	public void setFormId(String formId) {
		this.formId = formId;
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

	public Integer getValidated() {
		return validated;
	}

	public void setValidated(Integer validated) {
		this.validated = validated;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "IndividualMasterEntity [individualId=" + individualId + ", individualFirstName=" + individualFirstName
				+ ", individualMiddleInitial=" + individualMiddleInitial + ", individualLastName=" + individualLastName
				+ ", ssn=" + ssn + ", street=" + street + ", cityName=" + cityName + ", stateCode=" + stateCode
				+ ", countyCode=" + countyCode + ", zip1=" + zip1 + ", zip2=" + zip2 + ", phone=" + phone + ", fax="
				+ fax + ", email=" + email + ", formId=" + formId + ", closeDate=" + closeDate + ", userId=" + userId
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", validated=" + validated + ", action=" + action + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((cityName == null) ? 0 : cityName.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((countyCode == null) ? 0 : countyCode.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((fax == null) ? 0 : fax.hashCode());
		result = prime * result + ((formId == null) ? 0 : formId.hashCode());
		result = prime * result + ((individualFirstName == null) ? 0 : individualFirstName.hashCode());
		result = prime * result + ((individualId == null) ? 0 : individualId.hashCode());
		result = prime * result + ((individualLastName == null) ? 0 : individualLastName.hashCode());
		result = prime * result + ((individualMiddleInitial == null) ? 0 : individualMiddleInitial.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((phone == null) ? 0 : phone.hashCode());
		result = prime * result + ((ssn == null) ? 0 : ssn.hashCode());
		result = prime * result + ((stateCode == null) ? 0 : stateCode.hashCode());
		result = prime * result + ((street == null) ? 0 : street.hashCode());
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
		IndividualMasterEntity other = (IndividualMasterEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (cityName == null) {
			if (other.cityName != null)
				return false;
		} else if (!cityName.equals(other.cityName))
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
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (fax == null) {
			if (other.fax != null)
				return false;
		} else if (!fax.equals(other.fax))
			return false;
		if (formId == null) {
			if (other.formId != null)
				return false;
		} else if (!formId.equals(other.formId))
			return false;
		if (individualFirstName == null) {
			if (other.individualFirstName != null)
				return false;
		} else if (!individualFirstName.equals(other.individualFirstName))
			return false;
		if (individualId == null) {
			if (other.individualId != null)
				return false;
		} else if (!individualId.equals(other.individualId))
			return false;
		if (individualLastName == null) {
			if (other.individualLastName != null)
				return false;
		} else if (!individualLastName.equals(other.individualLastName))
			return false;
		if (individualMiddleInitial == null) {
			if (other.individualMiddleInitial != null)
				return false;
		} else if (!individualMiddleInitial.equals(other.individualMiddleInitial))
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
		if (phone == null) {
			if (other.phone != null)
				return false;
		} else if (!phone.equals(other.phone))
			return false;
		if (ssn == null) {
			if (other.ssn != null)
				return false;
		} else if (!ssn.equals(other.ssn))
			return false;
		if (stateCode == null) {
			if (other.stateCode != null)
				return false;
		} else if (!stateCode.equals(other.stateCode))
			return false;
		if (street == null) {
			if (other.street != null)
				return false;
		} else if (!street.equals(other.street))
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

	


}
