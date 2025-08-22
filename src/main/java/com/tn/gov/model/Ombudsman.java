package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class Ombudsman implements Serializable {

	
	private static final long serialVersionUID = 1L;

	private String ombudsmanId;
	private String ombudsmanLastName;
	private String ombudsmanFirstName;
	private String phoneNo;
	private String officeCity;
	private String ombudsmanEmail;
	private String createBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	private String lastUpdateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	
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
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public String getLastUpdateBy() {
		return lastUpdateBy;
	}
	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}
	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	@Override
	public String toString() {
		return "Ombudsman [ombudsmanId=" + ombudsmanId + ", ombudsmanLastName=" + ombudsmanLastName
				+ ", ombudsmanFirstName=" + ombudsmanFirstName + ", phoneNo=" + phoneNo + ", officeCity=" + officeCity
				+ ", ombudsmanEmail=" + ombudsmanEmail + ", createBy=" + createBy + ", createDate=" + createDate
				+ ", lastUpdateBy=" + lastUpdateBy + ", lastUpdateDate=" + lastUpdateDate + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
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
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Ombudsman other = (Ombudsman) obj;
		if (createBy == null) {
			if (other.createBy != null)
				return false;
		} else if (!createBy.equals(other.createBy))
			return false;
		if (createDate == null) {
			if (other.createDate != null)
				return false;
		} else if (!createDate.equals(other.createDate))
			return false;
		if (lastUpdateBy == null) {
			if (other.lastUpdateBy != null)
				return false;
		} else if (!lastUpdateBy.equals(other.lastUpdateBy))
			return false;
		if (lastUpdateDate == null) {
			if (other.lastUpdateDate != null)
				return false;
		} else if (!lastUpdateDate.equals(other.lastUpdateDate))
			return false;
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
