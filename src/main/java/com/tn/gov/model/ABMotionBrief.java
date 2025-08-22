package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class ABMotionBrief  implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long briefId;
	private Long scheduleId;
	private Long claimId;
	private String docketNo;
	private Long motionId;
	private Long wcTypeId; 
	private Long wcSubTypeId;
	private String wcTypeDesc;
	private Long formTypeId;
	private String wcSubTypeDesc;
	private String formTypeDesc;
	private String abJudgeName;
	private String appealCtAssignedJudge;

	private String error;
	private String success;
	private String action;
	private String briefFromRole;
	private String briefFromName;
	private String loginUserId;
	private String sNoteListJson;
	private String base64String;
	private String fileName;
	private Date receivedDate;
	private String receivedDateStr;
	private Claim claim;
	private Long rfaId;
	private Boolean selectedABMotionBrief;
	private String dateOfInjuryStr;
	private String ssn;
	private Date dateOfInjury;
	private String stateFileNumber;
	
	private String stateFileYear;
	private byte[] attachmentContent = null;
	private List<AppealItem> appealItemForRole = new ArrayList<AppealItem>();
	private String loginUserName;
    private List<AppealItem> appealRequestList  = new ArrayList<AppealItem>();
	private  List<ScheduleNotification> notifications = new ArrayList<ScheduleNotification>();
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;

    private Date lastUpdateDate;
	
  
    private String receivedTime;
	private String receivedTimeAMPM;
	private String receivedTimeZone;
	
    

	public String getReceivedTime() {
		return receivedTime;
	}
	public void setReceivedTime(String receivedTime) {
		this.receivedTime = receivedTime;
	}
	public String getReceivedTimeAMPM() {
		return receivedTimeAMPM;
	}
	public void setReceivedTimeAMPM(String receivedTimeAMPM) {
		this.receivedTimeAMPM = receivedTimeAMPM;
	}
	public String getReceivedTimeZone() {
		return receivedTimeZone;
	}
	public void setReceivedTimeZone(String receivedTimeZone) {
		this.receivedTimeZone = receivedTimeZone;
	}
	public Long getBriefId() {
		return briefId;
	}
	public void setBriefId(Long briefId) {
		this.briefId = briefId;
	}

	
	
	public Boolean getSelectedABMotionBrief() {
		return selectedABMotionBrief;
	}
	public void setSelectedABMotionBrief(Boolean selectedABMotionBrief) {
		this.selectedABMotionBrief = selectedABMotionBrief;
	}
	public String getSsn() {
		return ssn;
	}
	public void setSsn(String ssn) {
		this.ssn = ssn;
	}
	public String getReceivedDateStr() {
		return receivedDateStr;
	}
	public void setReceivedDateStr(String receivedDateStr) {
		this.receivedDateStr = receivedDateStr;
	}
	public List<ScheduleNotification> getNotifications() {
		return notifications;
	}
	public void setNotifications(List<ScheduleNotification> notifications) {
		this.notifications = notifications;
	}
	public Long getRfaId() {
		return rfaId;
	}
	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}
	public String getDateOfInjuryStr() {
		return dateOfInjuryStr;
	}
	public void setDateOfInjuryStr(String dateOfInjuryStr) {
		this.dateOfInjuryStr = dateOfInjuryStr;
	}
	public Date getDateOfInjury() {
		return dateOfInjury;
	}
	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}
	public String getStateFileNumber() {
		return stateFileNumber;
	}
	public void setStateFileNumber(String stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}
	public String getStateFileYear() {
		return stateFileYear;
	}
	public void setStateFileYear(String stateFileYear) {
		this.stateFileYear = stateFileYear;
	}
	public Long getFormTypeId() {
		return formTypeId;
	}
	public void setFormTypeId(Long formTypeId) {
		this.formTypeId = formTypeId;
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
	public String getLoginUserName() {
		return loginUserName;
	}
	public void setLoginUserName(String loginUserName) {
		this.loginUserName = loginUserName;
	}
	public Date getReceivedDate() {
		return receivedDate;
	}
	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}
	public byte[] getAttachmentContent() {
		return attachmentContent;
	}
	public void setAttachmentContent(byte[] attachmentContent) {
		this.attachmentContent = attachmentContent;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public Claim getClaim() {
		return claim;
	}
	public void setClaim(Claim claim) {
		this.claim = claim;
	}
	
	public String getBase64String() {
		return base64String;
	}
	public void setBase64String(String base64String) {
		this.base64String = base64String;
	}
	
	public String getsNoteListJson() {
		return sNoteListJson;
	}
	public void setsNoteListJson(String sNoteListJson) {
		this.sNoteListJson = sNoteListJson;
	}
	public String getWcTypeDesc() {
		return wcTypeDesc;
	}
	public void setWcTypeDesc(String wcTypeDesc) {
		this.wcTypeDesc = wcTypeDesc;
	}
	public String getWcSubTypeDesc() {
		return wcSubTypeDesc;
	}
	public void setWcSubTypeDesc(String wcSubTypeDesc) {
		this.wcSubTypeDesc = wcSubTypeDesc;
	}
	public String getFormTypeDesc() {
		return formTypeDesc;
	}
	public void setFormTypeDesc(String formTypeDesc) {
		this.formTypeDesc = formTypeDesc;
	}
	public String getLoginUserId() {
		return loginUserId;
	}
	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
	}

	public String getDocketNo() {
		return docketNo;
	}
	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}
	
	public String getAppealCtAssignedJudge() {
		return appealCtAssignedJudge;
	}
	public void setAppealCtAssignedJudge(String appealCtAssignedJudge) {
		this.appealCtAssignedJudge = appealCtAssignedJudge;
	}
	
	
	public String getBriefFromRole() {
		return briefFromRole;
	}
	public void setBriefFromRole(String briefFromRole) {
		this.briefFromRole = briefFromRole;
	}
	public String getBriefFromName() {
		return briefFromName;
	}
	public void setBriefFromName(String briefFromName) {
		this.briefFromName = briefFromName;
	}
	public List<AppealItem> getAppealItemForRole() {
		return appealItemForRole;
	}
	public void setAppealItemForRole(List<AppealItem> appealItemForRole) {
		this.appealItemForRole = appealItemForRole;
	}
	
	
	
	public List<AppealItem> getAppealRequestList() {
		return appealRequestList;
	}
	public void setAppealRequestList(List<AppealItem> appealRequestList) {
		this.appealRequestList = appealRequestList;
	}
	public String getAbJudgeName() {
		return abJudgeName;
	}
	public void setAbJudgeName(String abJudgeName) {
		this.abJudgeName = abJudgeName;
	}
	
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getSuccess() {
		return success;
	}
	public void setSuccess(String success) {
		this.success = success;
	}
	public Long getScheduleId() {
		return scheduleId;
	}
	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}
	public Long getMotionId() {
		return motionId;
	}
	public void setMotionId(Long motionId) {
		this.motionId = motionId;
	}
	public Long getWcTypeId() {
		return wcTypeId;
	}
	public void setWcTypeId(Long wcTypeId) {
		this.wcTypeId = wcTypeId;
	}
	public Long getWcSubTypeId() {
		return wcSubTypeId;
	}
	public void setWcSubTypeId(Long wcSubTypeId) {
		this.wcSubTypeId = wcSubTypeId;
	}
	@Override
	public String toString() {
		return "ABMotionBrief [briefId=" + briefId + ", scheduleId=" + scheduleId + ", claimId=" + claimId
				+ ", docketNo=" + docketNo + ", motionId=" + motionId + ", wcTypeId=" + wcTypeId + ", wcSubTypeId="
				+ wcSubTypeId + ", wcTypeDesc=" + wcTypeDesc + ", formTypeId=" + formTypeId + ", wcSubTypeDesc="
				+ wcSubTypeDesc + ", formTypeDesc=" + formTypeDesc + ", abJudgeName=" + abJudgeName
				+ ", appealCtAssignedJudge=" + appealCtAssignedJudge + ", error=" + error + ", success=" + success
				+ ", action=" + action + ", briefFromRole=" + briefFromRole + ", briefFromName=" + briefFromName
				+ ", loginUserId=" + loginUserId + ", sNoteListJson=" + sNoteListJson + ", base64String=" + base64String
				+ ", fileName=" + fileName + ", receivedDate=" + receivedDate + ", receivedDateStr=" + receivedDateStr
				+ ", claim=" + claim + ", rfaId=" + rfaId + ", selectedABMotionBrief=" + selectedABMotionBrief
				+ ", dateOfInjuryStr=" + dateOfInjuryStr + ", ssn=" + ssn + ", dateOfInjury=" + dateOfInjury
				+ ", stateFileNumber=" + stateFileNumber + ", stateFileYear=" + stateFileYear + ", attachmentContent="
				+ Arrays.toString(attachmentContent) + ", appealItemForRole=" + appealItemForRole + ", loginUserName="
				+ loginUserName + ", appealRequestList=" + appealRequestList + ", notifications=" + notifications
				+ ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy + ", createDate=" + createDate
				+ ", lastUpdateDate=" + lastUpdateDate + ", receivedTime=" + receivedTime + ", receivedTimeAMPM="
				+ receivedTimeAMPM + ", receivedTimeZone=" + receivedTimeZone + "]";
	}
	
	
	
	
	
	
	
	
	
	
	
}
