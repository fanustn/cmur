package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.primefaces.model.UploadedFile;
import org.springframework.web.multipart.MultipartFile;

public class Attachment implements Serializable {

	private static final long serialVersionUID = -319876482686848415L;
	
	private Long claimId;
	
	private String docketNo;
	
	private String stateFileNumber;
	
	private String stateFileYear;
	
	private String rfaId;
	
	private String dateOfInjuryStr;
	
	private Date dateOfInjury;

	private String formType;

	private String wcType;
	
	private String wcSubType;
	
	private String formTypeDesc;

	private String wcTypeDesc;
	
	private String wcSubTypeDesc;
	
	private String wcDescription;

	private String docId = "";
	
	private String requestId;
	
	private UploadedFile uploadedFile;
	private MultipartFile file;

	private String docHash = "";
	
	
	//private MultipartFile  file  = null;
	private byte[] attachmentContent = null;
	private String fileName;
	private String updatedModule;
	private String ssn;
	private String purpose;
	private String action;
	private String error;
	private Long selectedFormType;
	private Long selectedWCType;
	private Long selectedWCSubType;
	private Date createDate;
	private Date lastUpdateDate;
	private String createBy;
	private String lastUpdateBy;
	
	private String formDataJson;
	private String base64String;
	private String sNoteListJson;
	
	private String loginUserId;
	private String loginUserName;
	private String receivedDate;
	private List<ScheduleNotification> notifications = new ArrayList<ScheduleNotification>();
	
	private Claim claim;
	
	
	private String injuredWorkerFName;
	private String injuredWorkerLName;
	private String injuredWorkerMName;
	
	private String receivedTime;
	private String receivedTimeAMPM;
	private String receivedTimeZone;
	
	public String getReceivedTimeAMPM() {
		return receivedTimeAMPM;
	}


	public void setReceivedTimeAMPM(String receivedTimeAMPM) {
		this.receivedTimeAMPM = receivedTimeAMPM;
	}


	public String getReceivedTime() {
		return receivedTime;
	}


	public void setReceivedTime(String receivedTime) {
		this.receivedTime = receivedTime;
	}


	public String getReceivedTimeZone() {
		return receivedTimeZone;
	}


	public void setReceivedTimeZone(String receivedTimeZone) {
		this.receivedTimeZone = receivedTimeZone;
	}


	public String getInjuredWorkerFName() {
		return injuredWorkerFName;
	}


	public void setInjuredWorkerFName(String injuredWorkerFName) {
		this.injuredWorkerFName = injuredWorkerFName;
	}


	public String getInjuredWorkerLName() {
		return injuredWorkerLName;
	}


	public void setInjuredWorkerLName(String injuredWorkerLName) {
		this.injuredWorkerLName = injuredWorkerLName;
	}


	public String getInjuredWorkerMName() {
		return injuredWorkerMName;
	}


	public void setInjuredWorkerMName(String injuredWorkerMName) {
		this.injuredWorkerMName = injuredWorkerMName;
	}


	public String getReceivedDate() {
		return receivedDate;
	}


	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}


	public String getLoginUserName() {
		return loginUserName;
	}


	public void setLoginUserName(String loginUserName) {
		this.loginUserName = loginUserName;
	}


	public String getLoginUserId() {
		return loginUserId;
	}


	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
	}


	public String getFormTypeDesc() {
		return formTypeDesc;
	}


	public void setFormTypeDesc(String formTypeDesc) {
		this.formTypeDesc = formTypeDesc;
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


	public Long getSelectedFormType() {
		return selectedFormType;
	}


	public void setSelectedFormType(Long selectedFormType) {
		this.selectedFormType = selectedFormType;
	}


	public Claim getClaim() {
		return claim;
	}


	public void setClaim(Claim claim) {
		this.claim = claim;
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


	public Long getSelectedWCSubType() {
		return selectedWCSubType;
	}


	public void setSelectedWCSubType(Long selectedWCSubType) {
		this.selectedWCSubType = selectedWCSubType;
	}


	public Long getSelectedWCType() {
		return selectedWCType;
	}


	public void setSelectedWCType(Long selectedWCType) {
		this.selectedWCType = selectedWCType;
	}


	public String getDateOfInjuryStr() {
		return dateOfInjuryStr;
	}


	public void setDateOfInjuryStr(String dateOfInjuryStr) {
		this.dateOfInjuryStr = dateOfInjuryStr;
	}


	public String getBase64String() {
		return base64String;
	}


	public void setBase64String(String base64String) {
		this.base64String = base64String;
	}


	public String getFileName() {
		return fileName;
	}


	public void setFileName(String fileName) {
		this.fileName = fileName;
	}


	public MultipartFile getFile() {
		return file;
	}


	public void setFile(MultipartFile file) {
		this.file = file;
	}


	public UploadedFile getUploadedFile() {
		return uploadedFile;
	}


	public void setUploadedFile(UploadedFile uploadedFile) {
		this.uploadedFile = uploadedFile;
	}


	public String getFormDataJson() {
		return formDataJson;
	}


	public void setFormDataJson(String formDataJson) {
		this.formDataJson = formDataJson;
	}


	

	/*public MultipartFile getFile() {
		return file;
	}


	public void setFile(MultipartFile file) {
		this.file = file;
	}
*/

	public byte[] getAttachmentContent() {
		return attachmentContent;
	}


	public void setAttachmentContent(byte[] attachmentContent) {
		this.attachmentContent = attachmentContent;
	}


	public Long getClaimId() {
		return claimId;
	}
	
	
	public String getSsn() {
		return ssn;
	}


	public void setSsn(String ssn) {
		this.ssn = ssn;
	}


	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public String getDocketNo() {
		return docketNo;
	}
	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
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
	public String getRfaId() {
		return rfaId;
	}
	public void setRfaId(String rfaId) {
		this.rfaId = rfaId;
	}
	public Date getDateOfInjury() {
		return dateOfInjury;
	}
	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}
	public String getFormType() {
		return formType;
	}
	public void setFormType(String formType) {
		this.formType = formType;
	}
	public String getWcType() {
		return wcType;
	}
	public void setWcType(String wcType) {
		this.wcType = wcType;
	}
	public String getWcSubType() {
		return wcSubType;
	}
	public void setWcSubType(String wcSubType) {
		this.wcSubType = wcSubType;
	}
	public String getWcDescription() {
		return wcDescription;
	}
	public void setWcDescription(String wcDescription) {
		this.wcDescription = wcDescription;
	}
	public String getDocId() {
		return docId;
	}
	public void setDocId(String docId) {
		this.docId = docId;
	}
	public String getDocHash() {
		return docHash;
	}
	public void setDocHash(String docHash) {
		this.docHash = docHash;
	}
	public String getUpdatedModule() {
		return updatedModule;
	}
	public void setUpdatedModule(String updatedModule) {
		this.updatedModule = updatedModule;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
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


	@Override
	public String toString() {
		return "Attachment [claimId=" + claimId + ", docketNo=" + docketNo + ", stateFileNumber=" + stateFileNumber
				+ ", stateFileYear=" + stateFileYear + ", rfaId=" + rfaId + ", dateOfInjuryStr=" + dateOfInjuryStr
				+ ", dateOfInjury=" + dateOfInjury + ", formType=" + formType + ", wcType=" + wcType + ", wcSubType="
				+ wcSubType + ", formTypeDesc=" + formTypeDesc + ", wcTypeDesc=" + wcTypeDesc + ", wcSubTypeDesc="
				+ wcSubTypeDesc + ", wcDescription=" + wcDescription + ", docId=" + docId + ", uploadedFile="
				+ uploadedFile + ", file=" + file + ", docHash=" + docHash + ", attachmentContent="
				+ Arrays.toString(attachmentContent) + ", fileName=" + fileName + ", updatedModule=" + updatedModule
				+ ", ssn=" + ssn + ", purpose=" + purpose + ", action=" + action + ", error=" + error
				+ ", selectedFormType=" + selectedFormType + ", selectedWCType=" + selectedWCType
				+ ", selectedWCSubType=" + selectedWCSubType + ", createDate=" + createDate + ", lastUpdateDate="
				+ lastUpdateDate + ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy + ", formDataJson="
				+ formDataJson + ", base64String=" + base64String + ", sNoteListJson=" + sNoteListJson
				+ ", loginUserId=" + loginUserId + ", loginUserName=" + loginUserName + ", receivedDate=" + receivedDate
				+ ", notifications=" + notifications + ", claim=" + claim + ", injuredWorkerFName=" + injuredWorkerFName
				+ ", injuredWorkerLName=" + injuredWorkerLName + ", injuredWorkerMName=" + injuredWorkerMName
				+ ", receivedTime=" + receivedTime + ", receivedTimeAMPM=" + receivedTimeAMPM + ", receivedTimeZone="
				+ receivedTimeZone + "]";
	}


	public String getRequestId() {
		return requestId;
	}


	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}





	
}
