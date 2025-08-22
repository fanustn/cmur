package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class BannerAlertModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long alertId;
	private String alertFlag;
	private String alertMessage;
	private String startDte;
	private String endDte;
	private String crteDte;
	private String crteBy;
	private Date lastUpdatedDate;
	private String lastUpdatedBy;
	private String startTime;
	private String endTime;
	
	
	public Long getAlertId() {
		return alertId;
	}
	public void setAlertId(Long alertId) {
		this.alertId = alertId;
	}
	public String getAlertFlag() {
		return alertFlag;
	}
	public void setAlertFlag(String alertFlag) {
		this.alertFlag = alertFlag;
	}
	public String getAlertMessage() {
		return alertMessage;
	}
	public void setAlertMessage(String alertMessage) {
		this.alertMessage = alertMessage;
	}
	public String getStartDte() {
		return startDte;
	}
	public void setStartDte(String startDte) {
		this.startDte = startDte;
	}
	public String getEndDte() {
		return endDte;
	}
	public void setEndDte(String endDte) {
		this.endDte = endDte;
	}
	public String getCrteBy() {
		return crteBy;
	}
	public void setCrteBy(String crteBy) {
		this.crteBy = crteBy;
	}
	public String getCrteDte() {
		return crteDte;
	}
	public void setCrteDte(String crteDte) {
		this.crteDte = crteDte;
	}
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	@Override
	public String toString() {
		return "BannerAlertModel [alertId=" + alertId + ", alertFlag=" + alertFlag + ", alertMessage=" + alertMessage
				+ ", startDte=" + startDte + ", endDte=" + endDte + ", crteBy=" + crteBy + ", crteDte=" + crteDte
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate     
		        + ", startTime=" + startTime + ", endTime=" + endTime + "]";
	}
}
