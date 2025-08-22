package com.tn.gov.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OralArgument implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	private Long oralArgumentId;
	private Long motionId;


	private Long claimId;

	private Timestamp startTime;
	
	private boolean allDay = false;
	private String oralArgumentMode;
	private String phoneNo;
	private Long locationId;
	private String locationDescription;
	private Long conferenceRoomId;
	private String oralArgumentInfo;
	private String action;
	private boolean success;
	private String error;
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;
	private Boolean selectedOralArgument;
    private Date lastUpdateDate;

	private String oralArgumentDate;
	private String oralArgumentTimeFrom;
	

	private String oralArgumentModeDescription;
			
	private Long reminderDays;

	private String timeZone;
	
	private String locationCity;
	private String conferenceDescription;
	
	private String statusCode;
		
	private String phoneLocation;
	
	private String scheduleTime;
	
	private Claim claim;
	
	private List<OralArgumentHistory> oralArgumentHistoryList = new ArrayList<OralArgumentHistory> ();
	
	private String startTimeFormatted;

	
	
	private String apJudge1Email;
	private String apJudge2Email;
	private String apJudge3Email;

	private String docketNo;
	private int currentIndex;
	private int currentPosition;
	
	private String docketName ="";
	
	private String appellant ="";
	
	private String appellantAttorney ="";
	
	private String appellee ="";
	
	private String appelleeAttorney ="";
	
	private String appelleeAppellant;
	
	private String appelleeAppellantAttorney;
	
	
	private User tcJudgeInfo;

	private String tcJudgeNameForGD ="";
	
	private String tcJudgeLocationForGD ="";
	
	private boolean isOralArgumentTimeFromSame;
	
	
	public boolean isOralArgumentTimeFromSame() {
		return isOralArgumentTimeFromSame;
	}

	public void setOralArgumentTimeFromSame(boolean isOralArgumentTimeFromSame) {
		this.isOralArgumentTimeFromSame = isOralArgumentTimeFromSame;
	}

	public String getAppelleeAppellant() {
		return appelleeAppellant;
	}

	public void setAppelleeAppellant(String appelleeAppellant) {
		this.appelleeAppellant = appelleeAppellant;
	}

	public String getAppelleeAppellantAttorney() {
		return appelleeAppellantAttorney;
	}

	public void setAppelleeAppellantAttorney(String appelleeAppellantAttorney) {
		this.appelleeAppellantAttorney = appelleeAppellantAttorney;
	}

	public String getDocketName() {
		return docketName;
	}

	public void setDocketName(String docketName) {
		this.docketName = docketName;
	}

	public String getAppellant() {
		return appellant;
	}

	public void setAppellant(String appellant) {
		this.appellant = appellant;
	}

	public String getAppellantAttorney() {
		return appellantAttorney;
	}

	public void setAppellantAttorney(String appellantAttorney) {
		this.appellantAttorney = appellantAttorney;
	}

	public String getAppellee() {
		return appellee;
	}

	public void setAppellee(String appellee) {
		this.appellee = appellee;
	}

	public String getAppelleeAttorney() {
		return appelleeAttorney;
	}

	public void setAppelleeAttorney(String appelleeAttorney) {
		this.appelleeAttorney = appelleeAttorney;
	}

	public User getTcJudgeInfo() {
		return tcJudgeInfo;
	}

	public void setTcJudgeInfo(User tcJudgeInfo) {
		this.tcJudgeInfo = tcJudgeInfo;
	}

	public String getTcJudgeNameForGD() {
		return tcJudgeNameForGD;
	}

	public void setTcJudgeNameForGD(String tcJudgeNameForGD) {
		this.tcJudgeNameForGD = tcJudgeNameForGD;
	}

	public String getTcJudgeLocationForGD() {
		return tcJudgeLocationForGD;
	}

	public void setTcJudgeLocationForGD(String tcJudgeLocationForGD) {
		this.tcJudgeLocationForGD = tcJudgeLocationForGD;
	}

	public int getCurrentIndex() {
		return currentIndex;
	}

	public void setCurrentIndex(int currentIndex) {
		this.currentIndex = currentIndex;
	}

	public int getCurrentPosition() {
		return currentPosition;
	}

	public void setCurrentPosition(int currentPosition) {
		this.currentPosition = currentPosition;
	}

	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}

	public String getApJudge1Email() {
		return apJudge1Email;
	}

	public void setApJudge1Email(String apJudge1Email) {
		this.apJudge1Email = apJudge1Email;
	}

	public String getApJudge2Email() {
		return apJudge2Email;
	}

	public void setApJudge2Email(String apJudge2Email) {
		this.apJudge2Email = apJudge2Email;
	}

	public String getApJudge3Email() {
		return apJudge3Email;
	}

	public void setApJudge3Email(String apJudge3Email) {
		this.apJudge3Email = apJudge3Email;
	}

	public List<OralArgumentHistory> getOralArgumentHistoryList() {
		return oralArgumentHistoryList;
	}

	public void setOralArgumentHistoryList(
			List<OralArgumentHistory> oralArgumentHistoryList) {
		this.oralArgumentHistoryList = oralArgumentHistoryList;
	}

	public Boolean getSelectedOralArgument() {
		return selectedOralArgument;
	}

	public void setSelectedOralArgument(Boolean selectedOralArgument) {
		this.selectedOralArgument = selectedOralArgument;
	}

	public String getOralArgumentModeDescription() {
		return oralArgumentModeDescription;
	}

	public void setOralArgumentModeDescription(String oralArgumentModeDescription) {
		this.oralArgumentModeDescription = oralArgumentModeDescription;
	}

	public Claim getClaim() {
		return claim;
	}

	public void setClaim(Claim claim) {
		this.claim = claim;
	}

	

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getStartTimeFormatted() {
		return startTimeFormatted;
	}

	public void setStartTimeFormatted(String startTimeFormatted) {
		this.startTimeFormatted = startTimeFormatted;
	}

	

	public String getLocationDescription() {
		return locationDescription;
	}

	public void setLocationDescription(String locationDescription) {
		this.locationDescription = locationDescription;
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

	public String getOralArgumentDate() {
		return oralArgumentDate;
	}

	public void setOralArgumentDate(String oralArgumentDate) {
		this.oralArgumentDate = oralArgumentDate;
	}

	public String getOralArgumentTimeFrom() {
		return oralArgumentTimeFrom;
	}

	public void setOralArgumentTimeFrom(String oralArgumentTimeFrom) {
		this.oralArgumentTimeFrom = oralArgumentTimeFrom;
	}

	

	public String getScheduleTime() {
		return scheduleTime;
	}

	public void setScheduleTime(String scheduleTime) {
		this.scheduleTime = scheduleTime;
	}

	public String getPhoneLocation() {
		return phoneLocation;
	}

	public void setPhoneLocation(String phoneLocation) {
		this.phoneLocation = phoneLocation;
	}

	public String getLocationCity() {
		return locationCity;
	}

	public void setLocationCity(String locationCity) {
		this.locationCity = locationCity;
	}

	public String getConferenceDescription() {
		return conferenceDescription;
	}

	public void setConferenceDescription(String conferenceDescription) {
		this.conferenceDescription = conferenceDescription;
	}

	
	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getTimeZone() {
		return timeZone;
	}

	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}

	
	public Long getReminderDays() {
		return reminderDays;
	}

	public void setReminderDays(Long reminderDays) {
		this.reminderDays = reminderDays;
	}

	

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public Long getConferenceRoomId() {
		return conferenceRoomId;
	}

	public void setConferenceRoomId(Long conferenceRoomId) {
		this.conferenceRoomId = conferenceRoomId;
	}

	

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public boolean isAllDay() {
		return allDay;
	}

	public void setAllDay(boolean allDay) {
		this.allDay = allDay;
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

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getLastUpdateBy() {
		return lastUpdateBy;
	}

	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}



	

	public Timestamp getStartTime() {
		return startTime;
	}

	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}

	

	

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

	@Override
	public String toString() {
		return "OralArgument [oralArgumentId=" + oralArgumentId + ", motionId="
				+ motionId + ", claimId=" + claimId + ", startTime="
				+ startTime + ", allDay=" + allDay + ", oralArgumentMode="
				+ oralArgumentMode + ", phoneNo=" + phoneNo + ", locationId="
				+ locationId + ", locationDescription=" + locationDescription
				+ ", conferenceRoomId=" + conferenceRoomId
				+ ", oralArgumentInfo=" + oralArgumentInfo + ", action="
				+ action + ", success=" + success + ", error=" + error
				+ ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy
				+ ", createDate=" + createDate + ", selectedOralArgument="
				+ selectedOralArgument + ", lastUpdateDate=" + lastUpdateDate
				+ ", oralArgumentDate=" + oralArgumentDate
				+ ", oralArgumentTimeFrom=" + oralArgumentTimeFrom
				+ ", oralArgumentModeDescription="
				+ oralArgumentModeDescription + ", reminderDays="
				+ reminderDays + ", timeZone=" + timeZone + ", locationCity="
				+ locationCity + ", conferenceDescription="
				+ conferenceDescription + ", statusCode=" + statusCode
				+ ", phoneLocation=" + phoneLocation + ", scheduleTime="
				+ scheduleTime + ", claim=" + claim
				+ ", oralArgumentHistoryList=" + oralArgumentHistoryList
				+ ", startTimeFormatted=" + startTimeFormatted
				+ ", apJudge1Email=" + apJudge1Email + ", apJudge2Email="
				+ apJudge2Email + ", apJudge3Email=" + apJudge3Email
				+ ", docketNo=" + docketNo + ", currentIndex=" + currentIndex
				+ ", currentPosition=" + currentPosition + ", docketName="
				+ docketName + ", appellant=" + appellant
				+ ", appellantAttorney=" + appellantAttorney + ", appellee="
				+ appellee + ", appelleeAttorney=" + appelleeAttorney
				+ ", appelleeAppellant=" + appelleeAppellant
				+ ", appelleeAppellantAttorney=" + appelleeAppellantAttorney
				+ ", tcJudgeInfo=" + tcJudgeInfo + ", tcJudgeNameForGD="
				+ tcJudgeNameForGD + ", tcJudgeLocationForGD="
				+ tcJudgeLocationForGD + ", isOralArgumentTimeFromSame="
				+ isOralArgumentTimeFromSame + "]";
	}

	
	

	
	
	
}
