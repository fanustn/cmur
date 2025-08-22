package com.tn.gov.model.most;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.tn.gov.model.DocumentIndex;
import com.tn.gov.model.ScheduleNotification;

public class MostNotification implements Serializable {

		private static final long serialVersionUID = 3271348863230605700L;

		private String noteId;
	//	private String noteData;
		private List<DocumentIndex> mostDocuments = new ArrayList<DocumentIndex>();
		private List<ScheduleNotification> notifications = new ArrayList<ScheduleNotification>();
		private String sNoteListJson;
		private String strMostDocuments;
		private WorklistFormEntry worklistFormEntry;
		
		//C20 letter
		private String c20employerName;
		private String c20employerCity;
		private String c20claimantFirstName;
		private String c20claimantLastName;
		//private Date   c20dateOfInjury;
		private String   c20dateOfInjury;
		private String c20stateFileNo;
		

		private String loginUserId;
	//	private String loginUserName;

		private String action;
		private boolean success;
		private String error;
		
		

		public String getNoteId() {
			return noteId;
		}



		public void setNoteId(String noteId) {
			this.noteId = noteId;
		}



	//	public String getNoteData() {
	//		return noteData;
	//	}



	//	public void setNoteData(String noteData) {
	//		this.noteData = noteData;
	//	}



		public List<DocumentIndex> getMostDocuments() {
			return mostDocuments;
		}



		public void setMostDocuments(List<DocumentIndex> mostDocuments) {
			this.mostDocuments = mostDocuments;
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



		public String getStrMostDocuments() {
			return strMostDocuments;
		}



		public void setStrMostDocuments(String strMostDocuments) {
			this.strMostDocuments = strMostDocuments;
		}



		public WorklistFormEntry getWorklistFormEntry() {
			return worklistFormEntry;
		}



		public void setWorklistFormEntry(WorklistFormEntry worklistFormEntry) {
			this.worklistFormEntry = worklistFormEntry;
		}



	


		public String getC20employerName() {
			return c20employerName;
		}



		public void setC20employerName(String c20employerName) {
			this.c20employerName = c20employerName;
		}



		public String getC20employerCity() {
			return c20employerCity;
		}



		public void setC20employerCity(String c20employerCity) {
			this.c20employerCity = c20employerCity;
		}



		public String getC20claimantFirstName() {
			return c20claimantFirstName;
		}



		public void setC20claimantFirstName(String c20claimantFirstName) {
			this.c20claimantFirstName = c20claimantFirstName;
		}



		public String getC20claimantLastName() {
			return c20claimantLastName;
		}



		public void setC20claimantLastName(String c20claimantLastName) {
			this.c20claimantLastName = c20claimantLastName;
		}



	//	public Date getC20dateOfInjury() {
	//		return c20dateOfInjury;
	//	}



	//	public void setC20dateOfInjury(Date c20dateOfInjury) {
	//		this.c20dateOfInjury = c20dateOfInjury;
	//	}
		
		public String getC20dateOfInjury() {
			return c20dateOfInjury;
		}



		public void setC20dateOfInjury(String c20dateOfInjury) {
			this.c20dateOfInjury = c20dateOfInjury;
		}



		public String getC20stateFileNo() {
			return c20stateFileNo;
		}



		public void setC20stateFileNo(String c20stateFileNo) {
			this.c20stateFileNo = c20stateFileNo;
		}



		public String getLoginUserId() {
			return loginUserId;
		}



		public void setLoginUserId(String loginUserId) {
			this.loginUserId = loginUserId;
		}



		public String getAction() {
			return action;
		}



		public void setAction(String action) {
			this.action = action;
		}



		public boolean isSuccess() {
			return success;
		}



		public void setSuccess(boolean success) {
			this.success = success;
		}



		public String getError() {
			return error;
		}



		public void setError(String error) {
			this.error = error;
		}

		@Override
		public String toString() {
			return "MostNotification [noteId=" + noteId + ", mostDocuments=" + mostDocuments 
					+ ", notifications=" + notifications + ", sNoteListJson=" + sNoteListJson 
					+ ", strMostDocuments=" + strMostDocuments + ", worklistFormEntry=" + worklistFormEntry 
				//	+ ", C20employerName=" + C20employerName + ", C20employerCity=" + C20employerCity 
				//	+ ", C20claimantFirstName=" + C20claimantFirstName + ", C20claimantLastName=" + C20claimantLastName 
				//	+ ", C20dateOfInjury=" + C20dateOfInjury + ", C20stateFileNo=" + C20stateFileNo
					+ ", action=" + action + ", success=" + success + ", error=" + error + "]";
		}

		
}

	

