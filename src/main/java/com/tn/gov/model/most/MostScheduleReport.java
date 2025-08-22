package com.tn.gov.model.most;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.tn.gov.model.GenerateDocketInfo;
import com.tn.gov.model.NotificationDocketInfo;
import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.most.MostNotification;
import com.tn.gov.model.User;

public class MostScheduleReport implements Serializable {

	private static final long serialVersionUID = -7211003893050626327L;

	private String employerNames;
	
	private String imagePath;
	
	private String rfaNumbers;
	
	private String stateFileNumbers;
	
	private String carrierNames;
	
	private MostNotification mostNotification;
	
	private String tpaNames;
	
	private NotificationTemplate notificationTemplate;
	
	private NotificationTemplate notificationTemplateEmail;
	
	private User user; 
	
	private GenerateDocketInfo generateDocketInfo;
	
	private List<NotificationDocketInfo> noteDocketInfoList;
	private NotificationDocketInfo noteDocketInfo;
	
	private String dateFormatted;
	
	private String dateFormattedComplete;
	
	private byte[] contents;
	
	private Date currentDate= new Date();
	
	private String currentDateString = "";
	private String scheduleTimeString;
	public String getEmployerNames() {
		return employerNames;
	}
	public void setEmployerNames(String employerNames) {
		this.employerNames = employerNames;
	}
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public String getRfaNumbers() {
		return rfaNumbers;
	}
	public void setRfaNumbers(String rfaNumbers) {
		this.rfaNumbers = rfaNumbers;
	}
	public String getStateFileNumbers() {
		return stateFileNumbers;
	}
	public void setStateFileNumbers(String stateFileNumbers) {
		this.stateFileNumbers = stateFileNumbers;
	}
	public String getCarrierNames() {
		return carrierNames;
	}
	public void setCarrierNames(String carrierNames) {
		this.carrierNames = carrierNames;
	}
	public MostNotification getMostNotification() {
		return mostNotification;
	}
	public void setMostNotification(MostNotification mostNotification) {
		this.mostNotification = mostNotification;
	}
	public String getTpaNames() {
		return tpaNames;
	}
	public void setTpaNames(String tpaNames) {
		this.tpaNames = tpaNames;
	}
	public NotificationTemplate getNotificationTemplate() {
		return notificationTemplate;
	}
	public void setNotificationTemplate(NotificationTemplate notificationTemplate) {
		this.notificationTemplate = notificationTemplate;
	}
	public NotificationTemplate getNotificationTemplateEmail() {
		return notificationTemplateEmail;
	}
	public void setNotificationTemplateEmail(NotificationTemplate notificationTemplateEmail) {
		this.notificationTemplateEmail = notificationTemplateEmail;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public GenerateDocketInfo getGenerateDocketInfo() {
		return generateDocketInfo;
	}
	public void setGenerateDocketInfo(GenerateDocketInfo generateDocketInfo) {
		this.generateDocketInfo = generateDocketInfo;
	}
	public List<NotificationDocketInfo> getNoteDocketInfoList() {
		return noteDocketInfoList;
	}
	public void setNoteDocketInfoList(List<NotificationDocketInfo> noteDocketInfoList) {
		this.noteDocketInfoList = noteDocketInfoList;
	}
	public NotificationDocketInfo getNoteDocketInfo() {
		return noteDocketInfo;
	}
	public void setNoteDocketInfo(NotificationDocketInfo noteDocketInfo) {
		this.noteDocketInfo = noteDocketInfo;
	}
	public String getDateFormatted() {
		return dateFormatted;
	}
	public void setDateFormatted(String dateFormatted) {
		this.dateFormatted = dateFormatted;
	}
	public String getDateFormattedComplete() {
		return dateFormattedComplete;
	}
	public void setDateFormattedComplete(String dateFormattedComplete) {
		this.dateFormattedComplete = dateFormattedComplete;
	}
	public byte[] getContents() {
		return contents;
	}
	public void setContents(byte[] contents) {
		this.contents = contents;
	}
	public Date getCurrentDate() {
		return currentDate;
	}
	public void setCurrentDate(Date currentDate) {
		this.currentDate = currentDate;
	}
	public String getCurrentDateString() {
		return currentDateString;
	}
	public void setCurrentDateString(String currentDateString) {
		this.currentDateString = currentDateString;
	}
	public String getScheduleTimeString() {
		return scheduleTimeString;
	}
	public void setScheduleTimeString(String scheduleTimeString) {
		this.scheduleTimeString = scheduleTimeString;
	}
	
	
}
