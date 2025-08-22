package com.tn.gov.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "OralArgumentEntity")
@Table(name = "TNC_AB_ORL_ARG_MSTR")
public class OralArgumentEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AB_ORL_ARG_SEQ")
	@SequenceGenerator(name = "AB_ORL_ARG_SEQ", sequenceName = "AB_ORL_ARG_SEQ", allocationSize = 1)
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
	
	@Column(name = "TME_ZNE")
	private String timeZone;

	@Column(name="ORL_ARG_STA_CDE")
	private String statusCode;
	
	@Transient
	private String action;

	
	
	public Long getOralArgumentId() {
		return oralArgumentId;
	}

	public void setOralArgumentId(Long oralArgumentId) {
		this.oralArgumentId = oralArgumentId;
	}

	public Long getMotionId() {
		return motionId;
	}

	public void setMotionId(Long motionId) {
		this.motionId = motionId;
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
	public String toString() {
		return "OralArgumentEntity [oralArgumentId=" + oralArgumentId
				+ ", motionId=" + motionId + ", claimId=" + claimId
				+ ", startTime=" + startTime + ", oralArgumentMode="
				+ oralArgumentMode + ", oralArgumentInfo=" + oralArgumentInfo
				+ ", phoneNo=" + phoneNo + ", locationId=" + locationId
				+ ", conferenceRoomId=" + conferenceRoomId + ", reminderDays="
				+ reminderDays + ", timeZone=" + timeZone + ", statusCode="
				+ statusCode + ", action=" + action + "]";
	}

	
	
	
}
