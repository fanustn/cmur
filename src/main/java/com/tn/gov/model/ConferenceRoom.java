package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ConferenceRoom implements Serializable {	
	private static final long serialVersionUID = -3898178166378971292L;
	
	private Long conferenceRoomId;
	
	private Long locationId;

	private String conferenceRoomDescription;
	private String createBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	private String lastUpdateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	
	private String email;


	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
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
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public Long getConferenceRoomId() {
		return conferenceRoomId;
	}
	public void setConferenceRoomId(Long conferenceRoomId) {
		this.conferenceRoomId = conferenceRoomId;
	}
	public String getConferenceRoomDescription() {
		return conferenceRoomDescription;
	}
	public void setConferenceRoomDescription(String conferenceRoomDescription) {
		this.conferenceRoomDescription = conferenceRoomDescription;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((conferenceRoomDescription == null) ? 0 : conferenceRoomDescription.hashCode());
		result = prime * result + ((conferenceRoomId == null) ? 0 : conferenceRoomId.hashCode());
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((locationId == null) ? 0 : locationId.hashCode());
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
		ConferenceRoom other = (ConferenceRoom) obj;
		if (conferenceRoomDescription == null) {
			if (other.conferenceRoomDescription != null)
				return false;
		} else if (!conferenceRoomDescription.equals(other.conferenceRoomDescription))
			return false;
		if (conferenceRoomId == null) {
			if (other.conferenceRoomId != null)
				return false;
		} else if (!conferenceRoomId.equals(other.conferenceRoomId))
			return false;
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
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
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
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		return true;
	}
	
	@Override
	public String toString() {
		return "ConferenceRoom [conferenceRoomId=" + conferenceRoomId + ", locationId=" + locationId
				+ ", conferenceRoomDescription=" + conferenceRoomDescription + ", createBy=" + createBy
				+ ", createDate=" + createDate + ", lastUpdateBy=" + lastUpdateBy + ", lastUpdateDate=" + lastUpdateDate
				+ ", email=" + email + "]";
	}
}