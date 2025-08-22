package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.tn.gov.model.most.Scheduling;

public class ScheduleReport implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

	
	private String employerNames;
	
	private String imagePath;
	
	private String rfaNumbers;
	
	private String stateFileNumbers;
	
	private String carrierNames;
	
	private Schedule schedule;
	
	private String tpaNames;
	
	private NotificationTemplate notificationTemplate;
	
	private NotificationTemplate notificationTemplateEmail;
	
	private User user; 
	
	private GenerateDocketInfo generateDocketInfo;
	
	private List<NotificationDocketInfo> noteDocketInfoList;
	private NotificationDocketInfo noteDocketInfo;
	
	private String dateFormatted;
	
	private Scheduling  scheduling;
	
	public Scheduling getScheduling() {
		return scheduling;
	}

	public void setScheduling(Scheduling scheduling) {
		this.scheduling = scheduling;
	}

	private String dateFormattedComplete;
	
	private byte[] contents;
	
	private Date currentDate= new Date();
	
	private String currentDateString = "";
	private String scheduleTimeString;
	
	public String getScheduleTimeString() {
		return scheduleTimeString;
	}

	public void setScheduleTimeString(String scheduleTimeString) {
		this.scheduleTimeString = scheduleTimeString;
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

	public byte[] getContents() {
		return contents;
	}

	public void setContents(byte[] contents) {
		this.contents = contents;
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

	public List<NotificationDocketInfo> getNoteDocketInfoList() {
		return noteDocketInfoList;
	}

	public void setNoteDocketInfoList(
			List<NotificationDocketInfo> noteDocketInfoList) {
		this.noteDocketInfoList = noteDocketInfoList;
	}

	public NotificationDocketInfo getNoteDocketInfo() {
		return noteDocketInfo;
	}

	public void setNoteDocketInfo(NotificationDocketInfo noteDocketInfo) {
		this.noteDocketInfo = noteDocketInfo;
	}

	public GenerateDocketInfo getGenerateDocketInfo() {
		return generateDocketInfo;
	}

	public void setGenerateDocketInfo(GenerateDocketInfo generateDocketInfo) {
		this.generateDocketInfo = generateDocketInfo;
	}

	public NotificationTemplate getNotificationTemplateEmail() {
		return notificationTemplateEmail;
	}

	public void setNotificationTemplateEmail(
			NotificationTemplate notificationTemplateEmail) {
		this.notificationTemplateEmail = notificationTemplateEmail;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public NotificationTemplate getNotificationTemplate() {
		return notificationTemplate;
	}

	public void setNotificationTemplate(NotificationTemplate notificationTemplate) {
		this.notificationTemplate = notificationTemplate;
	}

	public String getTpaNames() {
		return tpaNames;
	}

	public void setTpaNames(String tpaNames) {
		this.tpaNames = tpaNames;
	}

	public String getEmployerNames() {
		return employerNames;
	}

	public void setEmployerNames(String employerNames) {
		this.employerNames = employerNames;
	}

	

	public String getCarrierNames() {
		return carrierNames;
	}

	public void setCarrierNames(String carrierNames) {
		this.carrierNames = carrierNames;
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

	public Schedule getSchedule() {
		return schedule;
	}

	public void setSchedule(Schedule schedule) {
		this.schedule = schedule;
	}

	
	
	
	
	

}
