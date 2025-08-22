package com.tn.gov.model.most;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;


import com.tn.gov.model.Claim;
import com.tn.gov.model.DocumentIndex;
import com.tn.gov.model.ScheduleNotification;
import com.tn.gov.model.User;

public class Scheduling implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private Long reschdInd;
	private Long rfaId;
	private Date brcDte;
	private Long brcTmeInd;
	private Long locationId;
	private String mediatorSpecialistId;
	private String email;
	private String apprvSpclId;
	private Date schdEntryDte;
	private Date injrDate;
	private String rqstParty;
	private Long rsnId;
	private String rsnForReschd;
	private String userId;
	private Date createDate;
	private String lastUpdateBy;
	private Date lastUpdateDate;
	private Long startTime;
	private Long endTime;
	private String prvSpclId;
	private Long conferenceRoom1;
	private Long conferenceRoom2;
	private Long apprvMedInd;
	private Date cnclDte;
	private Long requestId;
	private String actions;
	private Long brtBrcSchId;
	private String empName;
	private String emprName;
	private String stateFile;
	private String stateFileYear;
	private String empAttorney;
	private String emprAttorney;
	private Timestamp brcFromTime;
	private Timestamp brcToTime;
	private Date brcFromDate;
	private Date brcToDate;
	private String timeFrom;
	private String timeTo;
	private String schdDte;


	public Long getBrtBrcSchId() {
		return brtBrcSchId;
	}

	public void setBrtBrcSchId(Long brtBrcSchId) {
		this.brtBrcSchId = brtBrcSchId;
	}


	

	// private String schdEntryDte;

	public String getTimeFrom() {
		return timeFrom;
	}

	public void setTimeFrom(String timeFrom) {
		this.timeFrom = timeFrom;
	}

	public String getTimeTo() {
		return timeTo;
	}

	public void setTimeTo(String timeTo) {
		this.timeTo = timeTo;
	}

	public Timestamp getBrcFromTime() {
		return brcFromTime;
	}

	public void setBrcFromTime(Timestamp val) {
		this.brcFromTime = val;
	}

	public Timestamp getBrcToTime() {
		return brcToTime;
	}

	public void setBrcToTime(Timestamp val) {
		this.brcToTime = val;
	}

	public Long getReschdInd() {
		return reschdInd;
	}

	public void setReschdInd(Long reschdInd) {
		this.reschdInd = reschdInd;
	}

	public Long getRfaId() {
		return rfaId;
	}

	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}

	public Date getBrcDte() {
		return brcDte;
	}

	public void setBrcDte(Date brcDte) {
		this.brcDte = brcDte;
	}

	public Long getBrcTmeInd() {
		return brcTmeInd;
	}

	public void setBrcTmeInd(Long brcTmeInd) {
		this.brcTmeInd = brcTmeInd;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public String getMediatorSpecialistId() {
		return mediatorSpecialistId;
	}

	public void setMediatorSpecialistId(String mediatorSpecialistId) {
		this.mediatorSpecialistId = mediatorSpecialistId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getApprvSpclId() {
		return apprvSpclId;
	}

	public void setApprvSpclId(String apprvSpclId) {
		this.apprvSpclId = apprvSpclId;
	}

	public Date getSchdEntryDte() {
		return schdEntryDte;
	}

	public void setSchdEntryDte(Date schdEntryDte) {
		this.schdEntryDte = schdEntryDte;
	}

	public String getSchdDte() {
		return schdDte;
	}

	public void setSchdDte(String schdDte) {
		this.schdDte = schdDte;
	}

	public String getRqstParty() {
		return rqstParty;
	}

	public void setRqstParty(String rqstParty) {
		this.rqstParty = rqstParty;
	}

	public Long getRsnId() {
		return rsnId;
	}

	public void setRsnId(Long rsnId) {
		this.rsnId = rsnId;
	}

	public String getRsnForReschd() {
		return rsnForReschd;
	}

	public void setRsnForReschd(String rsnForReschd) {
		this.rsnForReschd = rsnForReschd;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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

	public Long getStartTime() {
		return startTime;
	}

	public void setStartTime(Long startTime) {
		this.startTime = startTime;
	}

	public Long getEndTime() {
		return endTime;
	}

	public void setEndTime(Long endTime) {
		this.endTime = endTime;
	}

	public String getPrvSpclId() {
		return prvSpclId;
	}

	public void setPrvSpclId(String prvSpclId) {
		this.prvSpclId = prvSpclId;
	}

	public Long getConferenceRoom1() {
		return conferenceRoom1;
	}

	public void setConferenceRoom1(Long conferenceRoom1) {
		this.conferenceRoom1 = conferenceRoom1;
	}

	public Long getConferenceRoom2() {
		return conferenceRoom2;
	}

	public void setConferenceRoom2(Long conferenceRoom2) {
		this.conferenceRoom2 = conferenceRoom2;
	}

	public Long getApprvMedInd() {
		return apprvMedInd;
	}

	public void setApprvMedInd(Long apprvMedInd) {
		this.apprvMedInd = apprvMedInd;
	}

	public Date getCnclDte() {
		return cnclDte;
	}

	public void setCnclDte(Date cnclDte) {
		this.cnclDte = cnclDte;
	}

	public String getActions() {
		return actions;
	}

	public void setActions(String actions) {
		this.actions = actions;
	}
	
	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId ; 
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmprName() {
		return emprName;
	}

	public void setEmprName(String emprName) {
		this.emprName = emprName;
	}

	public String getStateFile() {
		return stateFile;
	}

	public void setStateFile(String stateFile) {
		this.stateFile = stateFile;
	}

	public String getStateFileYear() {
		return stateFileYear;
	}

	public void setStateFileYear(String stateFileYear) {
		this.stateFileYear = stateFileYear;
	}

	public String getEmpAttorney() {
		return empAttorney;
	}

	public void setEmpAttorney(String empAttorney) {
		this.empAttorney = empAttorney;
	}

	public String getEmprAttorney() {
		return emprAttorney;
	}

	public void setEmprAttorney(String emprAttorney) {
		this.emprAttorney = emprAttorney;
	}
	
	

	public Date getInjrDate() {
		return injrDate;
	}

	public void setInjrDate(Date injrDate) {
		this.injrDate = injrDate;
	}

	
	public Date getBrcFromDate() {
		return brcFromDate;
	}

	public void setBrcFromDate(Date brcFromDate) {
		this.brcFromDate = brcFromDate;
	}

	public Date getBrcToDate() {
		return brcToDate;
	}

	public void setBrcToDate(Date brcToDate) {
		this.brcToDate = brcToDate;
	}

	@Override
	public String toString() {
		return "Scheduling [reschdInd=" + reschdInd + ", rfaId=" + rfaId + ", brcDte=" + brcDte + ", brcTmeInd="
				+ brcTmeInd + ", locationId=" + locationId + ", mediatorSpecialistId=" + mediatorSpecialistId
				+ ", email=" + email + ", apprvSpclId=" + apprvSpclId + ", schdEntryDte=" + schdEntryDte
				+ ", rqstParty=" + rqstParty + ", rsnId=" + rsnId + ", rsnForReschd=" + rsnForReschd + ", userId="
				+ userId + ", createDate=" + createDate + ", lastUpdateBy=" + lastUpdateBy + ", lastUpdateDate="
				+ lastUpdateDate + ", startTime=" + startTime + ", endTime=" + endTime + ", prvSpclId=" + prvSpclId
				+ ", conferenceRoom1=" + conferenceRoom1 + ", conferenceRoom2=" + conferenceRoom2 + ", apprvMedInd="
				+ apprvMedInd + ", cnclDte=" + cnclDte + ", requestId=" + requestId + ", actions=" + actions
				+ ", brtBrcSchId=" + brtBrcSchId + ", empName=" + empName + ", emprName=" + emprName + ", stateFile="
				+ stateFile + ", stateFileYear=" + stateFileYear + ", empAttorney=" + empAttorney + ", emprAttorney="
				+ emprAttorney + ", brcFromTime=" + brcFromTime + ", brcToTime=" + brcToTime + ", timeFrom=" + timeFrom
				+ ", timeTo=" + timeTo + ", schdDte=" + schdDte + "]";
	}
	
		
}
 
	


