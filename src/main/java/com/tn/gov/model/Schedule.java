package com.tn.gov.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class Schedule implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	private Long scheduleId;

	private Long hearingTypeId;
	private Long claimId;

	private Timestamp startTime;
	private Timestamp endTime;
	private boolean allDay = false;
	private String hearingMode;
	private String phoneNo;
	private Long locationId;
	private String locationDescription;
	private Long conferenceRoomId;

	private String action;
	private boolean success;
	private String error;
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;

    private Date lastUpdateDate;

	private String hearingDate;
	private String hearingTimeFrom;
	private String hearingTimeTo;

	private Boolean schedulingNeeded;
	private Boolean isABMotion = false;
	
	private String trialCtAssignedJudge;
	private String trialCTAssignedJudgeEmail;
	private String appealCtAssignedJudge;

	private Long reminderDays;
	private String hearingTypeDescription;
	private String timeZone;
	
	private String locationCity;
	private String conferenceDescription;
	private String status;
	private String statusCode;
	
	private String conferenceRoomEmail;
	private String phoneLocation;
	
	private String scheduleTime;
	
	private String scheduleTimeString;
	private Boolean cancelSchedule = false;
	
	

	private String hearingModeDescription;
	
	private String trialCtAssignedJudgeName;
	private String appealCtAssignedJudgeName;
	private Boolean selectedSchd;
	private List<ScheduleHistory> scheduleHistoryList = new ArrayList<ScheduleHistory> ();
	private Boolean maxReScheduleLimit;
	private Long scheduleSubTypeId;
	private String scheduleSubTypeOther;
	private Boolean scheduleSubTypeSelected;
	private String schedulesubTypeDescription;

	private Decision decision;
	private String aBStatus;
	/*private List<Decision> decisionList = new ArrayList<Decision> ();*/
	private List<DecisionDetail> decisionDetailList = new ArrayList<DecisionDetail> ();
	
	private List<AppealsBoardDecision> appealBoardDecisionList = new ArrayList<AppealsBoardDecision>();
	private AppealsBoardDecision appealsBoardDecision;
	
	private Claim claim;
	
	private String startTimeFormatted;
	private String endtimeFormatted;
	
	
	private List<DocumentIndex> courtDocuments = new ArrayList<DocumentIndex>();
	private List<ScheduleNotification> notifications = new ArrayList<ScheduleNotification>();
	private String sNoteListJson;
	private String strCourtDocuments;
	private List<User> tClegalAssistants = new ArrayList<User>();
	private String tClegalAssistantNames;
	private List<User> aBlegalAssistants = new ArrayList<User>();
	private String aBlegalAssistantNames;
	
	private byte[] aBOpinionbyteArray;
	private byte[] aBOpinionCombineReport;
	private Decision decision1;
	
	private List<AppealsBoardOpinion> appealsBoardOpinionList = new ArrayList<AppealsBoardOpinion>();
	private AppealsBoardOpinion appealsBoardOpinion;
	private String appealsBoardOpinionJudge;
	
	private String aBDecisionType;
	private String aBSupplementalDecisionInfo;
	private String aBDecisionDate;
	private String aBDecisionNote;
	
	private String docketNo;
	private String stateFileNo;
	private String loginUserId;
	private String loginUserName;

	private OralArgument selectedOralArgument; 
	
	
	private List<OralArgument> oralArgumentList = new ArrayList<OralArgument>();
	private List<OralArgument> selectedDayOAList = new ArrayList<OralArgument>();
	private String hearingTimeFromAMPM;
	private String hearingTimeFromHours;
	private String hearingTimeFromMins;
	private String hearingTimeFrom24hr;
	
	private String hearingTimeToAMPM;
	private String hearingTimeToHours;
	private String hearingTimeToMins;
	private String hearingTimeTo24hr;
	
	private String appealPlace;
	private String uid;

	
	
	public String getLoginUserName() {
		return loginUserName;
	}

	public void setLoginUserName(String loginUserName) {
		this.loginUserName = loginUserName;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public Boolean getCancelSchedule() {
		return cancelSchedule;
	}

	public void setCancelSchedule(Boolean cancelSchedule) {
		this.cancelSchedule = cancelSchedule;
	}

	public String getScheduleTimeString() {
		return scheduleTimeString;
	}

	public void setScheduleTimeString(String scheduleTimeString) {
		this.scheduleTimeString = scheduleTimeString;
	}
	public String getAppealPlace() {
		return appealPlace;
	}

	public void setAppealPlace(String appealPlace) {
		this.appealPlace = appealPlace;
	}

	public String getConferenceRoomEmail() {
		return conferenceRoomEmail;
	}

	public void setConferenceRoomEmail(String conferenceRoomEmail) {
		this.conferenceRoomEmail = conferenceRoomEmail;
	}

	public String getHearingTimeFromAMPM() {
		return hearingTimeFromAMPM;
	}

	public void setHearingTimeFromAMPM(String hearingTimeFromAMPM) {
		this.hearingTimeFromAMPM = hearingTimeFromAMPM;
	}

	public String getHearingTimeFromHours() {
		return hearingTimeFromHours;
	}

	public void setHearingTimeFromHours(String hearingTimeFromHours) {
		this.hearingTimeFromHours = hearingTimeFromHours;
	}

	public String getHearingTimeFromMins() {
		return hearingTimeFromMins;
	}

	public void setHearingTimeFromMins(String hearingTimeFromMins) {
		this.hearingTimeFromMins = hearingTimeFromMins;
	}

	public String getHearingTimeFrom24hr() {
		return hearingTimeFrom24hr;
	}

	public void setHearingTimeFrom24hr(String hearingTimeFrom24hr) {
		this.hearingTimeFrom24hr = hearingTimeFrom24hr;
	}

	public String getHearingTimeToAMPM() {
		return hearingTimeToAMPM;
	}

	public void setHearingTimeToAMPM(String hearingTimeToAMPM) {
		this.hearingTimeToAMPM = hearingTimeToAMPM;
	}

	public String getHearingTimeToHours() {
		return hearingTimeToHours;
	}

	public void setHearingTimeToHours(String hearingTimeToHours) {
		this.hearingTimeToHours = hearingTimeToHours;
	}

	public String getHearingTimeToMins() {
		return hearingTimeToMins;
	}

	public void setHearingTimeToMins(String hearingTimeToMins) {
		this.hearingTimeToMins = hearingTimeToMins;
	}

	public String getHearingTimeTo24hr() {
		return hearingTimeTo24hr;
	}

	public void setHearingTimeTo24hr(String hearingTimeTo24hr) {
		this.hearingTimeTo24hr = hearingTimeTo24hr;
	}

	public byte[] getaBOpinionbyteArray() {
		return aBOpinionbyteArray;
	}

	public void setaBOpinionbyteArray(byte[] aBOpinionbyteArray) {
		this.aBOpinionbyteArray = aBOpinionbyteArray;
	}

	public byte[] getaBOpinionCombineReport() {
		return aBOpinionCombineReport;
	}

	public void setaBOpinionCombineReport(byte[] aBOpinionCombineReport) {
		this.aBOpinionCombineReport = aBOpinionCombineReport;
	}

	public String getaBDecisionType() {
		return aBDecisionType;
	}

	public void setaBDecisionType(String aBDecisionType) {
		this.aBDecisionType = aBDecisionType;
	}

	public String getaBSupplementalDecisionInfo() {
		return aBSupplementalDecisionInfo;
	}

	public void setaBSupplementalDecisionInfo(String aBSupplementalDecisionInfo) {
		this.aBSupplementalDecisionInfo = aBSupplementalDecisionInfo;
	}

	public String getaBDecisionDate() {
		return aBDecisionDate;
	}

	public void setaBDecisionDate(String aBDecisionDate) {
		this.aBDecisionDate = aBDecisionDate;
	}

	public String getaBDecisionNote() {
		return aBDecisionNote;
	}

	public void setaBDecisionNote(String aBDecisionNote) {
		this.aBDecisionNote = aBDecisionNote;
	}

	public List<AppealsBoardOpinion> getAppealsBoardOpinionList() {
		return appealsBoardOpinionList;
	}

	public void setAppealsBoardOpinionList(
			List<AppealsBoardOpinion> appealsBoardOpinionList) {
		this.appealsBoardOpinionList = appealsBoardOpinionList;
	}

	public AppealsBoardOpinion getAppealsBoardOpinion() {
		return appealsBoardOpinion;
	}

	public void setAppealsBoardOpinion(AppealsBoardOpinion appealsBoardOpinion) {
		this.appealsBoardOpinion = appealsBoardOpinion;
	}

	public String getAppealsBoardOpinionJudge() {
		return appealsBoardOpinionJudge;
	}

	public void setAppealsBoardOpinionJudge(String appealsBoardOpinionJudge) {
		this.appealsBoardOpinionJudge = appealsBoardOpinionJudge;
	}

	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}

	public String getStateFileNo() {
		return stateFileNo;
	}

	public void setStateFileNo(String stateFileNo) {
		this.stateFileNo = stateFileNo;
	}

	public String getLoginUserId() {
		return loginUserId;
	}

	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
	}

	public List<OralArgument> getSelectedDayOAList() {
		return selectedDayOAList;
	}

	public void setSelectedDayOAList(List<OralArgument> selectedDayOAList) {
		this.selectedDayOAList = selectedDayOAList;
	}

	public List<OralArgument> getOralArgumentList() {
		return oralArgumentList;
	}

	public void setOralArgumentList(List<OralArgument> oralArgumentList) {
		this.oralArgumentList = oralArgumentList;
	}

	public OralArgument getSelectedOralArgument() {
		return selectedOralArgument;
	}

	public void setSelectedOralArgument(OralArgument selectedOralArgument) {
		this.selectedOralArgument = selectedOralArgument;
	}

	public Boolean getIsABMotion() {
		return isABMotion;
	}

	public void setIsABMotion(Boolean isABMotion) {
		this.isABMotion = isABMotion;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public Decision getDecision1() {
		return decision1;
	}

	public void setDecision1(Decision decision1) {
		this.decision1 = decision1;
	}

	public String getStartTimeFormatted() {
		return startTimeFormatted;
	}

	public void setStartTimeFormatted(String startTimeFormatted) {
		this.startTimeFormatted = startTimeFormatted;
	}

	public String getEndtimeFormatted() {
		return endtimeFormatted;
	}

	public void setEndtimeFormatted(String endtimeFormatted) {
		this.endtimeFormatted = endtimeFormatted;
	}

	public String getLocationDescription() {
		return locationDescription;
	}

	public void setLocationDescription(String locationDescription) {
		this.locationDescription = locationDescription;
	}

	
	public List<User> gettClegalAssistants() {
		return tClegalAssistants;
	}

	public void settClegalAssistants(List<User> tClegalAssistants) {
		this.tClegalAssistants = tClegalAssistants;
	}

	public String gettClegalAssistantNames() {
		return tClegalAssistantNames;
	}

	public void settClegalAssistantNames(String tClegalAssistantNames) {
		this.tClegalAssistantNames = tClegalAssistantNames;
	}

	public List<User> getaBlegalAssistants() {
		return aBlegalAssistants;
	}

	public void setaBlegalAssistants(List<User> aBlegalAssistants) {
		this.aBlegalAssistants = aBlegalAssistants;
	}

	public String getaBlegalAssistantNames() {
		return aBlegalAssistantNames;
	}

	public void setaBlegalAssistantNames(String aBlegalAssistantNames) {
		this.aBlegalAssistantNames = aBlegalAssistantNames;
	}

	public List<DocumentIndex> getCourtDocuments() {
		return courtDocuments;
	}

	public void setCourtDocuments(List<DocumentIndex> courtDocuments) {
		this.courtDocuments = courtDocuments;
	}

	public List<ScheduleNotification> getNotifications() {
		return notifications;
	}

	public void setNotifications(List<ScheduleNotification> notifications) {
		this.notifications = notifications;
	}

	public String getsNoteListJson() {
		return sNoteListJson;
	}

	public void setsNoteListJson(String sNoteListJson) {
		this.sNoteListJson = sNoteListJson;
	}

	public String getStrCourtDocuments() {
		return strCourtDocuments;
	}

	public void setStrCourtDocuments(String strCourtDocuments) {
		this.strCourtDocuments = strCourtDocuments;
	}

	public String getTrialCTAssignedJudgeEmail() {
		return trialCTAssignedJudgeEmail;
	}

	public void setTrialCTAssignedJudgeEmail(String trialCTAssignedJudgeEmail) {
		this.trialCTAssignedJudgeEmail = trialCTAssignedJudgeEmail;
	}

	public Claim getClaim() {
		return claim;
	}

	public void setClaim(Claim claim) {
		this.claim = claim;
	}

	public AppealsBoardDecision getAppealsBoardDecision() {
		return appealsBoardDecision;
	}

	public void setAppealsBoardDecision(AppealsBoardDecision appealsBoardDecision) {
		this.appealsBoardDecision = appealsBoardDecision;
	}

	public List<AppealsBoardDecision> getAppealBoardDecisionList() {
		return appealBoardDecisionList;
	}

	public void setAppealBoardDecisionList(
			List<AppealsBoardDecision> appealBoardDecisionList) {
		this.appealBoardDecisionList = appealBoardDecisionList;
	}

	public String getaBStatus() {
		return aBStatus;
	}

	public void setaBStatus(String aBStatus) {
		this.aBStatus = aBStatus;
	}

	public List<DecisionDetail> getDecisionDetailList() {
		return decisionDetailList;
	}

	public void setDecisionDetailList(List<DecisionDetail> decisionDetailList) {
		this.decisionDetailList = decisionDetailList;
	}

	public Decision getDecision() {
		return decision;
	}

	public void setDecision(Decision decision) {
		this.decision = decision;
	}

	public String getSchedulesubTypeDescription() {
		return schedulesubTypeDescription;
	}

	public void setSchedulesubTypeDescription(String schedulesubTypeDescription) {
		this.schedulesubTypeDescription = schedulesubTypeDescription;
	}

	public Boolean getScheduleSubTypeSelected() {
		return scheduleSubTypeSelected;
	}

	public void setScheduleSubTypeSelected(Boolean scheduleSubTypeSelected) {
		this.scheduleSubTypeSelected = scheduleSubTypeSelected;
	}

	public Long getScheduleSubTypeId() {
		return scheduleSubTypeId;
	}

	public void setScheduleSubTypeId(Long scheduleSubTypeId) {
		this.scheduleSubTypeId = scheduleSubTypeId;
	}

	public String getScheduleSubTypeOther() {
		return scheduleSubTypeOther;
	}

	public void setScheduleSubTypeOther(String scheduleSubTypeOther) {
		this.scheduleSubTypeOther = scheduleSubTypeOther;
	}

	public List<ScheduleHistory> getScheduleHistoryList() {
		return scheduleHistoryList;
	}

	public void setScheduleHistoryList(List<ScheduleHistory> scheduleHistoryList) {
		this.scheduleHistoryList = scheduleHistoryList;
	}

	public Boolean getMaxReScheduleLimit() {
		return maxReScheduleLimit;
	}

	public void setMaxReScheduleLimit(Boolean maxReScheduleLimit) {
		this.maxReScheduleLimit = maxReScheduleLimit;
	}

	public Boolean getSelectedSchd() {
		return selectedSchd;
	}

	public void setSelectedSchd(Boolean selectedSchd) {
		this.selectedSchd = selectedSchd;
	}

	public String getHearingModeDescription() {
		return hearingModeDescription;
	}

	public String getTrialCtAssignedJudgeName() {
		return trialCtAssignedJudgeName;
	}

	public void setTrialCtAssignedJudgeName(String trialCtAssignedJudgeName) {
		this.trialCtAssignedJudgeName = trialCtAssignedJudgeName;
	}

	public String getAppealCtAssignedJudgeName() {
		return appealCtAssignedJudgeName;
	}

	public void setAppealCtAssignedJudgeName(String appealCtAssignedJudgeName) {
		this.appealCtAssignedJudgeName = appealCtAssignedJudgeName;
	}

	public void setHearingModeDescription(String hearingModeDescription) {
		this.hearingModeDescription = hearingModeDescription;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getHearingTypeDescription() {
		return hearingTypeDescription;
	}

	public void setHearingTypeDescription(String hearingTypeDescription) {
		this.hearingTypeDescription = hearingTypeDescription;
	}

	public Long getReminderDays() {
		return reminderDays;
	}

	public void setReminderDays(Long reminderDays) {
		this.reminderDays = reminderDays;
	}

	public String getTrialCtAssignedJudge() {
		return trialCtAssignedJudge;
	}

	public void setTrialCtAssignedJudge(String trialCtAssignedJudge) {
		this.trialCtAssignedJudge = trialCtAssignedJudge;
	}

	public String getAppealCtAssignedJudge() {
		return appealCtAssignedJudge;
	}

	public void setAppealCtAssignedJudge(String appealCtAssignedJudge) {
		this.appealCtAssignedJudge = appealCtAssignedJudge;
	}

	public Boolean getSchedulingNeeded() {
		return schedulingNeeded;
	}

	public void setSchedulingNeeded(Boolean schedulingNeeded) {
		this.schedulingNeeded = schedulingNeeded;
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

	public Long getHearingTypeId() {
		return hearingTypeId;
	}

	public void setHearingTypeId(Long schedulingTypeId) {
		this.hearingTypeId = schedulingTypeId;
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

	public Long getScheduleId() {
		return scheduleId;
	}

	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}

	public String getHearingDate() {
		return hearingDate;
	}

	public void setHearingDate(String hearingDate) {
		this.hearingDate = hearingDate;
	}

	public String getHearingTimeFrom() {
		return hearingTimeFrom;
	}

	public void setHearingTimeFrom(String hearingTimeFrom) {
		this.hearingTimeFrom = hearingTimeFrom;
	}

	public String getHearingTimeTo() {
		return hearingTimeTo;
	}

	public void setHearingTimeTo(String hearingTimeTo) {
		this.hearingTimeTo = hearingTimeTo;
	}

	public Timestamp getStartTime() {
		return startTime;
	}

	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}

	public Timestamp getEndTime() {
		return endTime;
	}

	public void setEndTime(Timestamp endTime) {
		this.endTime = endTime;
	}


	public String getHearingMode() {
		return hearingMode;
	}

	public void setHearingMode(String hearingMode) {
		this.hearingMode = hearingMode;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((aBDecisionDate == null) ? 0 : aBDecisionDate.hashCode());
		result = prime * result + ((aBDecisionNote == null) ? 0 : aBDecisionNote.hashCode());
		result = prime * result + ((aBDecisionType == null) ? 0 : aBDecisionType.hashCode());
		result = prime * result + Arrays.hashCode(aBOpinionCombineReport);
		result = prime * result + Arrays.hashCode(aBOpinionbyteArray);
		result = prime * result + ((aBStatus == null) ? 0 : aBStatus.hashCode());
		result = prime * result + ((aBSupplementalDecisionInfo == null) ? 0 : aBSupplementalDecisionInfo.hashCode());
		result = prime * result + ((aBlegalAssistantNames == null) ? 0 : aBlegalAssistantNames.hashCode());
		result = prime * result + ((aBlegalAssistants == null) ? 0 : aBlegalAssistants.hashCode());
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + (allDay ? 1231 : 1237);
		result = prime * result + ((appealBoardDecisionList == null) ? 0 : appealBoardDecisionList.hashCode());
		result = prime * result + ((appealCtAssignedJudge == null) ? 0 : appealCtAssignedJudge.hashCode());
		result = prime * result + ((appealCtAssignedJudgeName == null) ? 0 : appealCtAssignedJudgeName.hashCode());
		result = prime * result + ((appealPlace == null) ? 0 : appealPlace.hashCode());
		result = prime * result + ((appealsBoardDecision == null) ? 0 : appealsBoardDecision.hashCode());
		result = prime * result + ((appealsBoardOpinion == null) ? 0 : appealsBoardOpinion.hashCode());
		result = prime * result + ((appealsBoardOpinionJudge == null) ? 0 : appealsBoardOpinionJudge.hashCode());
		result = prime * result + ((appealsBoardOpinionList == null) ? 0 : appealsBoardOpinionList.hashCode());
		result = prime * result + ((claim == null) ? 0 : claim.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result + ((conferenceDescription == null) ? 0 : conferenceDescription.hashCode());
		result = prime * result + ((conferenceRoomEmail == null) ? 0 : conferenceRoomEmail.hashCode());
		result = prime * result + ((conferenceRoomId == null) ? 0 : conferenceRoomId.hashCode());
		result = prime * result + ((courtDocuments == null) ? 0 : courtDocuments.hashCode());
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((decision == null) ? 0 : decision.hashCode());
		result = prime * result + ((decision1 == null) ? 0 : decision1.hashCode());
		result = prime * result + ((decisionDetailList == null) ? 0 : decisionDetailList.hashCode());
		result = prime * result + ((docketNo == null) ? 0 : docketNo.hashCode());
		result = prime * result + ((endTime == null) ? 0 : endTime.hashCode());
		result = prime * result + ((endtimeFormatted == null) ? 0 : endtimeFormatted.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((hearingDate == null) ? 0 : hearingDate.hashCode());
		result = prime * result + ((hearingMode == null) ? 0 : hearingMode.hashCode());
		result = prime * result + ((hearingModeDescription == null) ? 0 : hearingModeDescription.hashCode());
		result = prime * result + ((hearingTimeFrom == null) ? 0 : hearingTimeFrom.hashCode());
		result = prime * result + ((hearingTimeFrom24hr == null) ? 0 : hearingTimeFrom24hr.hashCode());
		result = prime * result + ((hearingTimeFromAMPM == null) ? 0 : hearingTimeFromAMPM.hashCode());
		result = prime * result + ((hearingTimeFromHours == null) ? 0 : hearingTimeFromHours.hashCode());
		result = prime * result + ((hearingTimeFromMins == null) ? 0 : hearingTimeFromMins.hashCode());
		result = prime * result + ((hearingTimeTo == null) ? 0 : hearingTimeTo.hashCode());
		result = prime * result + ((hearingTimeTo24hr == null) ? 0 : hearingTimeTo24hr.hashCode());
		result = prime * result + ((hearingTimeToAMPM == null) ? 0 : hearingTimeToAMPM.hashCode());
		result = prime * result + ((hearingTimeToHours == null) ? 0 : hearingTimeToHours.hashCode());
		result = prime * result + ((hearingTimeToMins == null) ? 0 : hearingTimeToMins.hashCode());
		result = prime * result + ((hearingTypeDescription == null) ? 0 : hearingTypeDescription.hashCode());
		result = prime * result + ((hearingTypeId == null) ? 0 : hearingTypeId.hashCode());
		result = prime * result + ((isABMotion == null) ? 0 : isABMotion.hashCode());
		result = prime * result + ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((locationCity == null) ? 0 : locationCity.hashCode());
		result = prime * result + ((locationDescription == null) ? 0 : locationDescription.hashCode());
		result = prime * result + ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result + ((loginUserId == null) ? 0 : loginUserId.hashCode());
		result = prime * result + ((maxReScheduleLimit == null) ? 0 : maxReScheduleLimit.hashCode());
		result = prime * result + ((notifications == null) ? 0 : notifications.hashCode());
		result = prime * result + ((oralArgumentList == null) ? 0 : oralArgumentList.hashCode());
		result = prime * result + ((phoneLocation == null) ? 0 : phoneLocation.hashCode());
		result = prime * result + ((phoneNo == null) ? 0 : phoneNo.hashCode());
		result = prime * result + ((reminderDays == null) ? 0 : reminderDays.hashCode());
		result = prime * result + ((sNoteListJson == null) ? 0 : sNoteListJson.hashCode());
		result = prime * result + ((scheduleHistoryList == null) ? 0 : scheduleHistoryList.hashCode());
		result = prime * result + ((scheduleId == null) ? 0 : scheduleId.hashCode());
		result = prime * result + ((scheduleSubTypeId == null) ? 0 : scheduleSubTypeId.hashCode());
		result = prime * result + ((scheduleSubTypeOther == null) ? 0 : scheduleSubTypeOther.hashCode());
		result = prime * result + ((scheduleSubTypeSelected == null) ? 0 : scheduleSubTypeSelected.hashCode());
		result = prime * result + ((scheduleTime == null) ? 0 : scheduleTime.hashCode());
		result = prime * result + ((scheduleTimeString == null) ? 0 : scheduleTimeString.hashCode());
		result = prime * result + ((schedulesubTypeDescription == null) ? 0 : schedulesubTypeDescription.hashCode());
		result = prime * result + ((schedulingNeeded == null) ? 0 : schedulingNeeded.hashCode());
		result = prime * result + ((selectedDayOAList == null) ? 0 : selectedDayOAList.hashCode());
		result = prime * result + ((selectedOralArgument == null) ? 0 : selectedOralArgument.hashCode());
		result = prime * result + ((selectedSchd == null) ? 0 : selectedSchd.hashCode());
		result = prime * result + ((startTime == null) ? 0 : startTime.hashCode());
		result = prime * result + ((startTimeFormatted == null) ? 0 : startTimeFormatted.hashCode());
		result = prime * result + ((stateFileNo == null) ? 0 : stateFileNo.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + ((statusCode == null) ? 0 : statusCode.hashCode());
		result = prime * result + ((strCourtDocuments == null) ? 0 : strCourtDocuments.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result + ((tClegalAssistantNames == null) ? 0 : tClegalAssistantNames.hashCode());
		result = prime * result + ((tClegalAssistants == null) ? 0 : tClegalAssistants.hashCode());
		result = prime * result + ((timeZone == null) ? 0 : timeZone.hashCode());
		result = prime * result + ((trialCTAssignedJudgeEmail == null) ? 0 : trialCTAssignedJudgeEmail.hashCode());
		result = prime * result + ((trialCtAssignedJudge == null) ? 0 : trialCtAssignedJudge.hashCode());
		result = prime * result + ((trialCtAssignedJudgeName == null) ? 0 : trialCtAssignedJudgeName.hashCode());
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
		Schedule other = (Schedule) obj;
		if (aBDecisionDate == null) {
			if (other.aBDecisionDate != null)
				return false;
		} else if (!aBDecisionDate.equals(other.aBDecisionDate))
			return false;
		if (aBDecisionNote == null) {
			if (other.aBDecisionNote != null)
				return false;
		} else if (!aBDecisionNote.equals(other.aBDecisionNote))
			return false;
		if (aBDecisionType == null) {
			if (other.aBDecisionType != null)
				return false;
		} else if (!aBDecisionType.equals(other.aBDecisionType))
			return false;
		if (!Arrays.equals(aBOpinionCombineReport, other.aBOpinionCombineReport))
			return false;
		if (!Arrays.equals(aBOpinionbyteArray, other.aBOpinionbyteArray))
			return false;
		if (aBStatus == null) {
			if (other.aBStatus != null)
				return false;
		} else if (!aBStatus.equals(other.aBStatus))
			return false;
		if (aBSupplementalDecisionInfo == null) {
			if (other.aBSupplementalDecisionInfo != null)
				return false;
		} else if (!aBSupplementalDecisionInfo.equals(other.aBSupplementalDecisionInfo))
			return false;
		if (aBlegalAssistantNames == null) {
			if (other.aBlegalAssistantNames != null)
				return false;
		} else if (!aBlegalAssistantNames.equals(other.aBlegalAssistantNames))
			return false;
		if (aBlegalAssistants == null) {
			if (other.aBlegalAssistants != null)
				return false;
		} else if (!aBlegalAssistants.equals(other.aBlegalAssistants))
			return false;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (allDay != other.allDay)
			return false;
		if (appealBoardDecisionList == null) {
			if (other.appealBoardDecisionList != null)
				return false;
		} else if (!appealBoardDecisionList.equals(other.appealBoardDecisionList))
			return false;
		if (appealCtAssignedJudge == null) {
			if (other.appealCtAssignedJudge != null)
				return false;
		} else if (!appealCtAssignedJudge.equals(other.appealCtAssignedJudge))
			return false;
		if (appealCtAssignedJudgeName == null) {
			if (other.appealCtAssignedJudgeName != null)
				return false;
		} else if (!appealCtAssignedJudgeName.equals(other.appealCtAssignedJudgeName))
			return false;
		if (appealPlace == null) {
			if (other.appealPlace != null)
				return false;
		} else if (!appealPlace.equals(other.appealPlace))
			return false;
		if (appealsBoardDecision == null) {
			if (other.appealsBoardDecision != null)
				return false;
		} else if (!appealsBoardDecision.equals(other.appealsBoardDecision))
			return false;
		if (appealsBoardOpinion == null) {
			if (other.appealsBoardOpinion != null)
				return false;
		} else if (!appealsBoardOpinion.equals(other.appealsBoardOpinion))
			return false;
		if (appealsBoardOpinionJudge == null) {
			if (other.appealsBoardOpinionJudge != null)
				return false;
		} else if (!appealsBoardOpinionJudge.equals(other.appealsBoardOpinionJudge))
			return false;
		if (appealsBoardOpinionList == null) {
			if (other.appealsBoardOpinionList != null)
				return false;
		} else if (!appealsBoardOpinionList.equals(other.appealsBoardOpinionList))
			return false;
		if (claim == null) {
			if (other.claim != null)
				return false;
		} else if (!claim.equals(other.claim))
			return false;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
			return false;
		if (conferenceDescription == null) {
			if (other.conferenceDescription != null)
				return false;
		} else if (!conferenceDescription.equals(other.conferenceDescription))
			return false;
		if (conferenceRoomEmail == null) {
			if (other.conferenceRoomEmail != null)
				return false;
		} else if (!conferenceRoomEmail.equals(other.conferenceRoomEmail))
			return false;
		if (conferenceRoomId == null) {
			if (other.conferenceRoomId != null)
				return false;
		} else if (!conferenceRoomId.equals(other.conferenceRoomId))
			return false;
		if (courtDocuments == null) {
			if (other.courtDocuments != null)
				return false;
		} else if (!courtDocuments.equals(other.courtDocuments))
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
		if (decision == null) {
			if (other.decision != null)
				return false;
		} else if (!decision.equals(other.decision))
			return false;
		if (decision1 == null) {
			if (other.decision1 != null)
				return false;
		} else if (!decision1.equals(other.decision1))
			return false;
		if (decisionDetailList == null) {
			if (other.decisionDetailList != null)
				return false;
		} else if (!decisionDetailList.equals(other.decisionDetailList))
			return false;
		if (docketNo == null) {
			if (other.docketNo != null)
				return false;
		} else if (!docketNo.equals(other.docketNo))
			return false;
		if (endTime == null) {
			if (other.endTime != null)
				return false;
		} else if (!endTime.equals(other.endTime))
			return false;
		if (endtimeFormatted == null) {
			if (other.endtimeFormatted != null)
				return false;
		} else if (!endtimeFormatted.equals(other.endtimeFormatted))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (hearingDate == null) {
			if (other.hearingDate != null)
				return false;
		} else if (!hearingDate.equals(other.hearingDate))
			return false;
		if (hearingMode == null) {
			if (other.hearingMode != null)
				return false;
		} else if (!hearingMode.equals(other.hearingMode))
			return false;
		if (hearingModeDescription == null) {
			if (other.hearingModeDescription != null)
				return false;
		} else if (!hearingModeDescription.equals(other.hearingModeDescription))
			return false;
		if (hearingTimeFrom == null) {
			if (other.hearingTimeFrom != null)
				return false;
		} else if (!hearingTimeFrom.equals(other.hearingTimeFrom))
			return false;
		if (hearingTimeFrom24hr == null) {
			if (other.hearingTimeFrom24hr != null)
				return false;
		} else if (!hearingTimeFrom24hr.equals(other.hearingTimeFrom24hr))
			return false;
		if (hearingTimeFromAMPM == null) {
			if (other.hearingTimeFromAMPM != null)
				return false;
		} else if (!hearingTimeFromAMPM.equals(other.hearingTimeFromAMPM))
			return false;
		if (hearingTimeFromHours == null) {
			if (other.hearingTimeFromHours != null)
				return false;
		} else if (!hearingTimeFromHours.equals(other.hearingTimeFromHours))
			return false;
		if (hearingTimeFromMins == null) {
			if (other.hearingTimeFromMins != null)
				return false;
		} else if (!hearingTimeFromMins.equals(other.hearingTimeFromMins))
			return false;
		if (hearingTimeTo == null) {
			if (other.hearingTimeTo != null)
				return false;
		} else if (!hearingTimeTo.equals(other.hearingTimeTo))
			return false;
		if (hearingTimeTo24hr == null) {
			if (other.hearingTimeTo24hr != null)
				return false;
		} else if (!hearingTimeTo24hr.equals(other.hearingTimeTo24hr))
			return false;
		if (hearingTimeToAMPM == null) {
			if (other.hearingTimeToAMPM != null)
				return false;
		} else if (!hearingTimeToAMPM.equals(other.hearingTimeToAMPM))
			return false;
		if (hearingTimeToHours == null) {
			if (other.hearingTimeToHours != null)
				return false;
		} else if (!hearingTimeToHours.equals(other.hearingTimeToHours))
			return false;
		if (hearingTimeToMins == null) {
			if (other.hearingTimeToMins != null)
				return false;
		} else if (!hearingTimeToMins.equals(other.hearingTimeToMins))
			return false;
		if (hearingTypeDescription == null) {
			if (other.hearingTypeDescription != null)
				return false;
		} else if (!hearingTypeDescription.equals(other.hearingTypeDescription))
			return false;
		if (hearingTypeId == null) {
			if (other.hearingTypeId != null)
				return false;
		} else if (!hearingTypeId.equals(other.hearingTypeId))
			return false;
		if (isABMotion == null) {
			if (other.isABMotion != null)
				return false;
		} else if (!isABMotion.equals(other.isABMotion))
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
		if (locationCity == null) {
			if (other.locationCity != null)
				return false;
		} else if (!locationCity.equals(other.locationCity))
			return false;
		if (locationDescription == null) {
			if (other.locationDescription != null)
				return false;
		} else if (!locationDescription.equals(other.locationDescription))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (loginUserId == null) {
			if (other.loginUserId != null)
				return false;
		} else if (!loginUserId.equals(other.loginUserId))
			return false;
		if (maxReScheduleLimit == null) {
			if (other.maxReScheduleLimit != null)
				return false;
		} else if (!maxReScheduleLimit.equals(other.maxReScheduleLimit))
			return false;
		if (notifications == null) {
			if (other.notifications != null)
				return false;
		} else if (!notifications.equals(other.notifications))
			return false;
		if (oralArgumentList == null) {
			if (other.oralArgumentList != null)
				return false;
		} else if (!oralArgumentList.equals(other.oralArgumentList))
			return false;
		if (phoneLocation == null) {
			if (other.phoneLocation != null)
				return false;
		} else if (!phoneLocation.equals(other.phoneLocation))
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
		if (sNoteListJson == null) {
			if (other.sNoteListJson != null)
				return false;
		} else if (!sNoteListJson.equals(other.sNoteListJson))
			return false;
		if (scheduleHistoryList == null) {
			if (other.scheduleHistoryList != null)
				return false;
		} else if (!scheduleHistoryList.equals(other.scheduleHistoryList))
			return false;
		if (scheduleId == null) {
			if (other.scheduleId != null)
				return false;
		} else if (!scheduleId.equals(other.scheduleId))
			return false;
		if (scheduleSubTypeId == null) {
			if (other.scheduleSubTypeId != null)
				return false;
		} else if (!scheduleSubTypeId.equals(other.scheduleSubTypeId))
			return false;
		if (scheduleSubTypeOther == null) {
			if (other.scheduleSubTypeOther != null)
				return false;
		} else if (!scheduleSubTypeOther.equals(other.scheduleSubTypeOther))
			return false;
		if (scheduleSubTypeSelected == null) {
			if (other.scheduleSubTypeSelected != null)
				return false;
		} else if (!scheduleSubTypeSelected.equals(other.scheduleSubTypeSelected))
			return false;
		if (scheduleTime == null) {
			if (other.scheduleTime != null)
				return false;
		} else if (!scheduleTime.equals(other.scheduleTime))
			return false;
		if (scheduleTimeString == null) {
			if (other.scheduleTimeString != null)
				return false;
		} else if (!scheduleTimeString.equals(other.scheduleTimeString))
			return false;
		if (schedulesubTypeDescription == null) {
			if (other.schedulesubTypeDescription != null)
				return false;
		} else if (!schedulesubTypeDescription.equals(other.schedulesubTypeDescription))
			return false;
		if (schedulingNeeded == null) {
			if (other.schedulingNeeded != null)
				return false;
		} else if (!schedulingNeeded.equals(other.schedulingNeeded))
			return false;
		if (selectedDayOAList == null) {
			if (other.selectedDayOAList != null)
				return false;
		} else if (!selectedDayOAList.equals(other.selectedDayOAList))
			return false;
		if (selectedOralArgument == null) {
			if (other.selectedOralArgument != null)
				return false;
		} else if (!selectedOralArgument.equals(other.selectedOralArgument))
			return false;
		if (selectedSchd == null) {
			if (other.selectedSchd != null)
				return false;
		} else if (!selectedSchd.equals(other.selectedSchd))
			return false;
		if (startTime == null) {
			if (other.startTime != null)
				return false;
		} else if (!startTime.equals(other.startTime))
			return false;
		if (startTimeFormatted == null) {
			if (other.startTimeFormatted != null)
				return false;
		} else if (!startTimeFormatted.equals(other.startTimeFormatted))
			return false;
		if (stateFileNo == null) {
			if (other.stateFileNo != null)
				return false;
		} else if (!stateFileNo.equals(other.stateFileNo))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (statusCode == null) {
			if (other.statusCode != null)
				return false;
		} else if (!statusCode.equals(other.statusCode))
			return false;
		if (strCourtDocuments == null) {
			if (other.strCourtDocuments != null)
				return false;
		} else if (!strCourtDocuments.equals(other.strCourtDocuments))
			return false;
		if (success != other.success)
			return false;
		if (tClegalAssistantNames == null) {
			if (other.tClegalAssistantNames != null)
				return false;
		} else if (!tClegalAssistantNames.equals(other.tClegalAssistantNames))
			return false;
		if (tClegalAssistants == null) {
			if (other.tClegalAssistants != null)
				return false;
		} else if (!tClegalAssistants.equals(other.tClegalAssistants))
			return false;
		if (timeZone == null) {
			if (other.timeZone != null)
				return false;
		} else if (!timeZone.equals(other.timeZone))
			return false;
		if (trialCTAssignedJudgeEmail == null) {
			if (other.trialCTAssignedJudgeEmail != null)
				return false;
		} else if (!trialCTAssignedJudgeEmail.equals(other.trialCTAssignedJudgeEmail))
			return false;
		if (trialCtAssignedJudge == null) {
			if (other.trialCtAssignedJudge != null)
				return false;
		} else if (!trialCtAssignedJudge.equals(other.trialCtAssignedJudge))
			return false;
		if (trialCtAssignedJudgeName == null) {
			if (other.trialCtAssignedJudgeName != null)
				return false;
		} else if (!trialCtAssignedJudgeName.equals(other.trialCtAssignedJudgeName))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "Schedule [scheduleId=" + scheduleId + ", hearingTypeId=" + hearingTypeId + ", claimId=" + claimId
				+ ", startTime=" + startTime + ", endTime=" + endTime + ", allDay=" + allDay + ", hearingMode="
				+ hearingMode + ", phoneNo=" + phoneNo + ", locationId=" + locationId + ", locationDescription="
				+ locationDescription + ", conferenceRoomId=" + conferenceRoomId + ", action=" + action + ", success="
				+ success + ", error=" + error + ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy
				+ ", createDate=" + createDate + ", lastUpdateDate=" + lastUpdateDate + ", hearingDate=" + hearingDate
				+ ", hearingTimeFrom=" + hearingTimeFrom + ", hearingTimeTo=" + hearingTimeTo + ", schedulingNeeded="
				+ schedulingNeeded + ", isABMotion=" + isABMotion + ", trialCtAssignedJudge=" + trialCtAssignedJudge
				+ ", trialCTAssignedJudgeEmail=" + trialCTAssignedJudgeEmail + ", appealCtAssignedJudge="
				+ appealCtAssignedJudge + ", reminderDays=" + reminderDays + ", hearingTypeDescription="
				+ hearingTypeDescription + ", timeZone=" + timeZone + ", locationCity=" + locationCity
				+ ", conferenceDescription=" + conferenceDescription + ", status=" + status + ", statusCode="
				+ statusCode + ", conferenceRoomEmail=" + conferenceRoomEmail + ", phoneLocation=" + phoneLocation
				+ ", scheduleTime=" + scheduleTime + ", scheduleTimeString=" + scheduleTimeString + ", cancelSchedule="
				+ cancelSchedule + ", hearingModeDescription=" + hearingModeDescription + ", trialCtAssignedJudgeName="
				+ trialCtAssignedJudgeName + ", appealCtAssignedJudgeName=" + appealCtAssignedJudgeName
				+ ", selectedSchd=" + selectedSchd + ", scheduleHistoryList=" + scheduleHistoryList
				+ ", maxReScheduleLimit=" + maxReScheduleLimit + ", scheduleSubTypeId=" + scheduleSubTypeId
				+ ", scheduleSubTypeOther=" + scheduleSubTypeOther + ", scheduleSubTypeSelected="
				+ scheduleSubTypeSelected + ", schedulesubTypeDescription=" + schedulesubTypeDescription + ", decision="
				+ decision + ", aBStatus=" + aBStatus + ", decisionDetailList=" + decisionDetailList
				+ ", appealBoardDecisionList=" + appealBoardDecisionList + ", appealsBoardDecision="
				+ appealsBoardDecision + ", claim=" + claim + ", startTimeFormatted=" + startTimeFormatted
				+ ", endtimeFormatted=" + endtimeFormatted + ", courtDocuments=" + courtDocuments + ", notifications="
				+ notifications + ", sNoteListJson=" + sNoteListJson + ", strCourtDocuments=" + strCourtDocuments
				+ ", tClegalAssistants=" + tClegalAssistants + ", tClegalAssistantNames=" + tClegalAssistantNames
				+ ", aBlegalAssistants=" + aBlegalAssistants + ", aBlegalAssistantNames=" + aBlegalAssistantNames
				+ ", aBOpinionbyteArray=" + Arrays.toString(aBOpinionbyteArray) + ", aBOpinionCombineReport="
				+ Arrays.toString(aBOpinionCombineReport) + ", decision1=" + decision1 + ", appealsBoardOpinionList="
				+ appealsBoardOpinionList + ", appealsBoardOpinion=" + appealsBoardOpinion
				+ ", appealsBoardOpinionJudge=" + appealsBoardOpinionJudge + ", aBDecisionType=" + aBDecisionType
				+ ", aBSupplementalDecisionInfo=" + aBSupplementalDecisionInfo + ", aBDecisionDate=" + aBDecisionDate
				+ ", aBDecisionNote=" + aBDecisionNote + ", docketNo=" + docketNo + ", stateFileNo=" + stateFileNo
				+ ", loginUserId=" + loginUserId + ", selectedOralArgument=" + selectedOralArgument
				+ ", oralArgumentList=" + oralArgumentList + ", selectedDayOAList=" + selectedDayOAList
				+ ", hearingTimeFromAMPM=" + hearingTimeFromAMPM + ", hearingTimeFromHours=" + hearingTimeFromHours
				+ ", hearingTimeFromMins=" + hearingTimeFromMins + ", hearingTimeFrom24hr=" + hearingTimeFrom24hr
				+ ", hearingTimeToAMPM=" + hearingTimeToAMPM + ", hearingTimeToHours=" + hearingTimeToHours
				+ ", hearingTimeToMins=" + hearingTimeToMins + ", hearingTimeTo24hr=" + hearingTimeTo24hr
				+ ", appealPlace=" + appealPlace + ", uid=" + uid + "]";
	}

	
}
