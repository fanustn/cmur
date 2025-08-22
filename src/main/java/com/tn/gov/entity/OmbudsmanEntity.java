package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "OmbudsmanEntity")
@Table(name = "TNC_MAIN_OMBUDS_MSTR")
public class OmbudsmanEntity extends AbstractDateEntity implements Serializable{

	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "OMBUDS_ID", length = 10)
	private String ombudsmanId;
	@Column(name = "OMBUDS_LAST_NME", length = 60)
	private String ombudsmanLastName;
	@Column(name = "OMBUDS_FRST_NME", length = 60)
	private String ombudsmanFirstName;
	@Column(name = "PHNE_NBR", length = 20)
	private String phoneNo;
	@Column(name = "OFFC_CTY", length = 40)
	private String officeCity;
	@Column(name = "EMAIL", length = 100)
	private String ombudsmanEmail;
	public String getOmbudsmanId() {
		return ombudsmanId;
	}
	public void setOmbudsmanId(String ombudsmanId) {
		this.ombudsmanId = ombudsmanId;
	}
	public String getOmbudsmanLastName() {
		return ombudsmanLastName;
	}
	public void setOmbudsmanLastName(String ombudsmanLastName) {
		this.ombudsmanLastName = ombudsmanLastName;
	}
	public String getOmbudsmanFirstName() {
		return ombudsmanFirstName;
	}
	public void setOmbudsmanFirstName(String ombudsmanFirstName) {
		this.ombudsmanFirstName = ombudsmanFirstName;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getOfficeCity() {
		return officeCity;
	}
	public void setOfficeCity(String officeCity) {
		this.officeCity = officeCity;
	}
	public String getOmbudsmanEmail() {
		return ombudsmanEmail;
	}
	public void setOmbudsmanEmail(String ombudsmanEmail) {
		this.ombudsmanEmail = ombudsmanEmail;
	}
	@Override
	public String toString() {
		return "OmbudsmanEntity [ombudsmanId=" + ombudsmanId + ", ombudsmanLastName=" + ombudsmanLastName
				+ ", ombudsmanFirstName=" + ombudsmanFirstName + ", phoneNo=" + phoneNo + ", officeCity=" + officeCity
				+ ", ombudsmanEmail=" + ombudsmanEmail + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((officeCity == null) ? 0 : officeCity.hashCode());
		result = prime * result + ((ombudsmanEmail == null) ? 0 : ombudsmanEmail.hashCode());
		result = prime * result + ((ombudsmanFirstName == null) ? 0 : ombudsmanFirstName.hashCode());
		result = prime * result + ((ombudsmanId == null) ? 0 : ombudsmanId.hashCode());
		result = prime * result + ((ombudsmanLastName == null) ? 0 : ombudsmanLastName.hashCode());
		result = prime * result + ((phoneNo == null) ? 0 : phoneNo.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		OmbudsmanEntity other = (OmbudsmanEntity) obj;
		if (officeCity == null) {
			if (other.officeCity != null)
				return false;
		} else if (!officeCity.equals(other.officeCity))
			return false;
		if (ombudsmanEmail == null) {
			if (other.ombudsmanEmail != null)
				return false;
		} else if (!ombudsmanEmail.equals(other.ombudsmanEmail))
			return false;
		if (ombudsmanFirstName == null) {
			if (other.ombudsmanFirstName != null)
				return false;
		} else if (!ombudsmanFirstName.equals(other.ombudsmanFirstName))
			return false;
		if (ombudsmanId == null) {
			if (other.ombudsmanId != null)
				return false;
		} else if (!ombudsmanId.equals(other.ombudsmanId))
			return false;
		if (ombudsmanLastName == null) {
			if (other.ombudsmanLastName != null)
				return false;
		} else if (!ombudsmanLastName.equals(other.ombudsmanLastName))
			return false;
		if (phoneNo == null) {
			if (other.phoneNo != null)
				return false;
		} else if (!phoneNo.equals(other.phoneNo))
			return false;
		return true;
	}
	



}
