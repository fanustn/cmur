package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GenerateDocketInfo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String oralArgumentDate;
	
	private List<DocketInfo> dockets;
	
	private String courtRoomInfo = "";
	
	private String courtRoomInfo2 = "";
	
	private String courtRoomInfo3 = "";
	
	private String revised = "";
	
	private List<Claim> claims;
	
	private String sNoteListJson;
	
	private List<ScheduleNotification> notifications = new ArrayList<ScheduleNotification>();
	
	private List<ScheduleNotification> selectedNotifications = new ArrayList<ScheduleNotification>();
	
	private boolean success;
	
	private String error;
	
	List<OralArgument> oralArgumentsByDate = new ArrayList<OralArgument>();
	
	private String loginUserId;

	private byte[] contents;

	private String locationInfo="";

	private String courtRoomInfo4 = "";
	
	public String getCourtRoomInfo4() {
		return courtRoomInfo4;
	}

	public void setCourtRoomInfo4(String courtRoomInfo4) {
		this.courtRoomInfo4 = courtRoomInfo4;
	}

	public String getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(String locationInfo) {
		this.locationInfo = locationInfo;
	}

	public String getCourtRoomInfo2() {
		return courtRoomInfo2;
	}

	public void setCourtRoomInfo2(String courtRoomInfo2) {
		this.courtRoomInfo2 = courtRoomInfo2;
	}

	public String getCourtRoomInfo3() {
		return courtRoomInfo3;
	}

	public void setCourtRoomInfo3(String courtRoomInfo3) {
		this.courtRoomInfo3 = courtRoomInfo3;
	}

	public String getRevised() {
		return revised;
	}

	public void setRevised(String revised) {
		this.revised = revised;
	}

	public byte[] getContents() {
		return contents;
	}

	public void setContents(byte[] contents) {
		this.contents = contents;
	}

	public String getLoginUserId() {
		return loginUserId;
	}

	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
	}

	@Override
	public String toString() {
		return "GenerateDocketInfo [oralArgumentDate=" + oralArgumentDate + ", dockets=" + dockets + ", courtRoomInfo="
				+ courtRoomInfo + ", courtRoomInfo2=" + courtRoomInfo2 + ", courtRoomInfo3=" + courtRoomInfo3
				+ ", revised=" + revised + ", claims=" + claims + ", sNoteListJson=" + sNoteListJson
				+ ", notifications=" + notifications + ", selectedNotifications=" + selectedNotifications + ", success="
				+ success + ", error=" + error + ", oralArgumentsByDate=" + oralArgumentsByDate + ", loginUserId="
				+ loginUserId + ", contents=" + Arrays.toString(contents) + ", locationInfo=" + locationInfo
				+ ", courtRoomInfo4=" + courtRoomInfo4 + "]";
	}

	public List<ScheduleNotification> getSelectedNotifications() {
		return selectedNotifications;
	}

	public void setSelectedNotifications(
			List<ScheduleNotification> selectedNotifications) {
		this.selectedNotifications = selectedNotifications;
	}

	public List<OralArgument> getOralArgumentsByDate() {
		return oralArgumentsByDate;
	}

	public void setOralArgumentsByDate(List<OralArgument> oralArgumentsByDate) {
		this.oralArgumentsByDate = oralArgumentsByDate;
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

	public List<Claim> getClaims() {
		return claims;
	}

	public void setClaims(List<Claim> claims) {
		this.claims = claims;
	}

	public String getOralArgumentDate() {
		return oralArgumentDate;
	}

	public void setOralArgumentDate(String oralArgumentDate) {
		this.oralArgumentDate = oralArgumentDate;
	}

	

	public List<DocketInfo> getDockets() {
		return dockets;
	}

	public void setDockets(List<DocketInfo> dockets) {
		this.dockets = dockets;
	}

	public String getCourtRoomInfo() {
		return courtRoomInfo;
	}

	public void setCourtRoomInfo(String courtRoomInfo) {
		this.courtRoomInfo = courtRoomInfo;
	}
	
	
	
	

	
	


	
	
	

}
