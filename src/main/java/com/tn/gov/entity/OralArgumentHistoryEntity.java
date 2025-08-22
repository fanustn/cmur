package com.tn.gov.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "OralArgumentHistoryEntity")
@Table(name = "TNC_AB_ORL_ARG_HST")
public class OralArgumentHistoryEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ORL_ARG_HST_SEQ")
	@SequenceGenerator(name = "ORL_ARG_HST_SEQ", sequenceName = "ORL_ARG_HST_SEQ", allocationSize = 1)
	@Column(name = "ORL_ARG_HST_ID")
	private Long oralArgumentHistoryId;
	
	@Column(name = "ORL_ARG_ID")
	private Long oralArgumentId;
	
	@Column(name = "MTN_ID")
	private Long motionId;
	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "STRT_TME")
	private Timestamp startTime;

	@Column(name = "ORL_ARG_MODE")
	private String oralArgumentMode;

	@Column(name = "ORL_ARG_INFO")
	private String oralArgumentInfo;
	@Column(name = "PHNE_NBR")
	private String phoneNo;
	@Column(name = "LOC_ID")
	private Long locationId;
	@Column(name = "CNFR_ROOM_ID")
	private Long conferenceRoomId;
	@Column(name = "RMNDR_DAYS")
	private Long reminderDays;

	
	@Column(name = "ORL_ARG_CRTE_DTE")
	private Date oralArgumentCreateDate;

	@Column(name = "TME_ZNE")
	private String timeZone;

	@Column(name="ORL_ARG_STA_CDE")
	private String statusCode;
	
	
	@Transient
	private String action;

	
	
	public Long getOralArgumentHistoryId() {
		return oralArgumentHistoryId;
	}

	public void setOralArgumentHistoryId(Long oralArgumentHistoryId) {
		this.oralArgumentHistoryId = oralArgumentHistoryId;
	}

	public Long getOralArgumentId() {
		return oralArgumentId;
	}

	public void setOralArgumentId(Long oralArgumentId) {
		this.oralArgumentId = oralArgumentId;
	}

	public String getOralArgumentMode() {
		return oralArgumentMode;
	}

	public void setOralArgumentMode(String oralArgumentMode) {
		this.oralArgumentMode = oralArgumentMode;
	}

	public String getOralArgumentInfo() {
		return oralArgumentInfo;
	}

	public void setOralArgumentInfo(String oralArgumentInfo) {
		this.oralArgumentInfo = oralArgumentInfo;
	}

	public Date getOralArgumentCreateDate() {
		return oralArgumentCreateDate;
	}

	public void setOralArgumentCreateDate(Date oralArgumentCreateDate) {
		this.oralArgumentCreateDate = oralArgumentCreateDate;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}


	public String getTimeZone() {
		return timeZone;
	}

	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}



	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public Timestamp getStartTime() {
		return startTime;
	}

	public void setStartTime(Timestamp hearingDateFrom) {
		this.startTime = hearingDateFrom;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}


	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}



	

	public Long getConferenceRoomId() {
		return conferenceRoomId;
	}

	public void setConferenceRoomId(Long conferenceRoomId) {
		this.conferenceRoomId = conferenceRoomId;
	}

	public Long getReminderDays() {
		return reminderDays;
	}

	public void setReminderDays(Long reminderDays) {
		this.reminderDays = reminderDays;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime
				* result
				+ ((conferenceRoomId == null) ? 0 : conferenceRoomId.hashCode());
		result = prime * result
				+ ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result
				+ ((motionId == null) ? 0 : motionId.hashCode());
		result = prime
				* result
				+ ((oralArgumentCreateDate == null) ? 0
						: oralArgumentCreateDate.hashCode());
		result = prime
				* result
				+ ((oralArgumentHistoryId == null) ? 0 : oralArgumentHistoryId
						.hashCode());
		result = prime * result
				+ ((oralArgumentId == null) ? 0 : oralArgumentId.hashCode());
		result = prime
				* result
				+ ((oralArgumentInfo == null) ? 0 : oralArgumentInfo.hashCode());
		result = prime
				* result
				+ ((oralArgumentMode == null) ? 0 : oralArgumentMode.hashCode());
		result = prime * result + ((phoneNo == null) ? 0 : phoneNo.hashCode());
		result = prime * result
				+ ((reminderDays == null) ? 0 : reminderDays.hashCode());
		result = prime * result
				+ ((startTime == null) ? 0 : startTime.hashCode());
		result = prime * result
				+ ((statusCode == null) ? 0 : statusCode.hashCode());
		result = prime * result
				+ ((timeZone == null) ? 0 : timeZone.hashCode());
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
		OralArgumentHistoryEntity other = (OralArgumentHistoryEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
			return false;
		if (conferenceRoomId == null) {
			if (other.conferenceRoomId != null)
				return false;
		} else if (!conferenceRoomId.equals(other.conferenceRoomId))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (motionId == null) {
			if (other.motionId != null)
				return false;
		} else if (!motionId.equals(other.motionId))
			return false;
		if (oralArgumentCreateDate == null) {
			if (other.oralArgumentCreateDate != null)
				return false;
		} else if (!oralArgumentCreateDate.equals(other.oralArgumentCreateDate))
			return false;
		if (oralArgumentHistoryId == null) {
			if (other.oralArgumentHistoryId != null)
				return false;
		} else if (!oralArgumentHistoryId.equals(other.oralArgumentHistoryId))
			return false;
		if (oralArgumentId == null) {
			if (other.oralArgumentId != null)
				return false;
		} else if (!oralArgumentId.equals(other.oralArgumentId))
			return false;
		if (oralArgumentInfo == null) {
			if (other.oralArgumentInfo != null)
				return false;
		} else if (!oralArgumentInfo.equals(other.oralArgumentInfo))
			return false;
		if (oralArgumentMode == null) {
			if (other.oralArgumentMode != null)
				return false;
		} else if (!oralArgumentMode.equals(other.oralArgumentMode))
			return false;
		if (phoneNo == null) {
			if (other.phoneNo != null)
				return false;
		} else if (!phoneNo.equals(other.phoneNo))
			return false;
		if (reminderDays == null) {
			if (other.reminderDays != null)
				return false;
		} else if (!reminderDays.equals(other.reminderDays))
			return false;
		if (startTime == null) {
			if (other.startTime != null)
				return false;
		} else if (!startTime.equals(other.startTime))
			return false;
		if (statusCode == null) {
			if (other.statusCode != null)
				return false;
		} else if (!statusCode.equals(other.statusCode))
			return false;
		if (timeZone == null) {
			if (other.timeZone != null)
				return false;
		} else if (!timeZone.equals(other.timeZone))
			return false;
		return true;
	}

	public Long getMotionId() {
		return motionId;
	}

	public void setMotionId(Long motionId) {
		this.motionId = motionId;
	}

	@Override
	public String toString() {
		return "OralArgumentHistoryEntity [oralArgumentHistoryId="
				+ oralArgumentHistoryId + ", oralArgumentId=" + oralArgumentId
				+ ", motionId=" + motionId + ", claimId=" + claimId
				+ ", startTime=" + startTime + ", oralArgumentMode="
				+ oralArgumentMode + ", oralArgumentInfo=" + oralArgumentInfo
				+ ", phoneNo=" + phoneNo + ", locationId=" + locationId
				+ ", conferenceRoomId=" + conferenceRoomId + ", reminderDays="
				+ reminderDays + ", oralArgumentCreateDate="
				+ oralArgumentCreateDate + ", timeZone=" + timeZone
				+ ", statusCode=" + statusCode + ", action=" + action + "]";
	}

	

}
