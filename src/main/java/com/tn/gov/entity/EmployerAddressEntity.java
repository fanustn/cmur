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

@Entity(name="EmployerAddressEntity")
@Table(name="TNC_EMT_EMPLOYER_ADDRESS")
public class EmployerAddressEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935638578971292L;
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_EMPR_ADDR_SEQ")
	//@SequenceGenerator(name="TNC_EMPR_ADDR_SEQ", sequenceName="TNC_EMPR_ADDR_SEQ", allocationSize=1)
	@Column(name = "ADDR_ID")
	private Long addressId;
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	@Column(name = "RLT_EMPR_ID")
	private Long relatedEmployerId;
	
	@Column(name = "STR1")
	private String address1;
	@Column(name = "STR2")
	private String address2;
	@Column(name = "ST_CDE")
	private String stateCode;
	@Column(name = "CNTY_CDE")
	private Long countyCode;
	@Column(name = "CTY_NME")
	private String city;
	@Column(name = "ZIP1")
	private Integer zip1;
	@Column(name = "ZIP2")
	private Integer zip2;
	@Column(name = "PHNE")
	private String telephone;
	@Column(name = "FAX")
	private String fax;
	@Column(name = "EMAIL")
	private String email;
	@Column(name = "OUT_CTRY_ADDR")
	private String outOfCountryAddress;
	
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

    
	@Column(name = "HST_FLG")
	private Boolean historyFlag;
	@Column(name = "VLDT")
	private Integer validated;
	@Column(name = "EDI_FLG")
	private Boolean ediFlag;


	@Transient
	private String action;

	@Transient
	private String stateName;
	
	public Long getAddressId() {
		return addressId;
	}


	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}


	public Long getEmployerId() {
		return employerId;
	}


	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}


	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}


	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}


	public String getAddress1() {
		return address1;
	}


	public void setAddress1(String address1) {
		this.address1 = address1;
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


	public String getAddress2() {
		return address2;
	}


	public void setAddress2(String address2) {
		this.address2 = address2;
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


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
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


	public String getTelephone() {
		return telephone;
	}


	public void setTelephone(String telephone) {
		this.telephone = telephone;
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


	public String getOutOfCountryAddress() {
		return outOfCountryAddress;
	}


	public void setOutOfCountryAddress(String outOfCountryAddress) {
		this.outOfCountryAddress = outOfCountryAddress;
	}


	public Date getCloseDate() {
		return closeDate;
	}


	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}


	public Boolean getHistoryFlag() {
		return historyFlag;
	}


	public void setHistoryFlag(Boolean historyFlag) {
		this.historyFlag = historyFlag;
	}


	public Integer getValidated() {
		return validated;
	}


	public void setValidated(Integer validated) {
		this.validated = validated;
	}


	public Boolean getEdiFlag() {
		return ediFlag;
	}


	public void setEdiFlag(Boolean ediFlag) {
		this.ediFlag = ediFlag;
	}


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	public String getStateName() {
		return stateName;
	}


	public void setStateName(String stateName) {
		this.stateName = stateName;
	}


	@Override
	public String toString() {
		return "EmployerAddressEntity [addressId=" + addressId + ", employerId=" + employerId + ", relatedEmployerId="
				+ relatedEmployerId + ", address1=" + address1 + ", address2=" + address2 + ", stateCode=" + stateCode
				+ ", countyCode=" + countyCode + ", city=" + city + ", zip1=" + zip1 + ", zip2=" + zip2 + ", telephone="
				+ telephone + ", fax=" + fax + ", email=" + email + ", outOfCountryAddress=" + outOfCountryAddress
				+ ", closeDate=" + closeDate + ", userId=" + userId + ", createdDate=" + createdDate
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", historyFlag="
				+ historyFlag + ", validated=" + validated + ", ediFlag=" + ediFlag + ", action=" + action + "]";
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((address1 == null) ? 0 : address1.hashCode());
		result = prime * result + ((address2 == null) ? 0 : address2.hashCode());
		result = prime * result + ((addressId == null) ? 0 : addressId.hashCode());
		result = prime * result + ((city == null) ? 0 : city.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((countyCode == null) ? 0 : countyCode.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((ediFlag == null) ? 0 : ediFlag.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((fax == null) ? 0 : fax.hashCode());
		result = prime * result + ((historyFlag == null) ? 0 : historyFlag.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((outOfCountryAddress == null) ? 0 : outOfCountryAddress.hashCode());
		result = prime * result + ((relatedEmployerId == null) ? 0 : relatedEmployerId.hashCode());
		result = prime * result + ((stateCode == null) ? 0 : stateCode.hashCode());
		result = prime * result + ((telephone == null) ? 0 : telephone.hashCode());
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
		EmployerAddressEntity other = (EmployerAddressEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (address1 == null) {
			if (other.address1 != null)
				return false;
		} else if (!address1.equals(other.address1))
			return false;
		if (address2 == null) {
			if (other.address2 != null)
				return false;
		} else if (!address2.equals(other.address2))
			return false;
		if (addressId == null) {
			if (other.addressId != null)
				return false;
		} else if (!addressId.equals(other.addressId))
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
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (ediFlag == null) {
			if (other.ediFlag != null)
				return false;
		} else if (!ediFlag.equals(other.ediFlag))
			return false;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (fax == null) {
			if (other.fax != null)
				return false;
		} else if (!fax.equals(other.fax))
			return false;
		if (historyFlag == null) {
			if (other.historyFlag != null)
				return false;
		} else if (!historyFlag.equals(other.historyFlag))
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
		if (outOfCountryAddress == null) {
			if (other.outOfCountryAddress != null)
				return false;
		} else if (!outOfCountryAddress.equals(other.outOfCountryAddress))
			return false;
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;
		if (stateCode == null) {
			if (other.stateCode != null)
				return false;
		} else if (!stateCode.equals(other.stateCode))
			return false;
		if (telephone == null) {
			if (other.telephone != null)
				return false;
		} else if (!telephone.equals(other.telephone))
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
