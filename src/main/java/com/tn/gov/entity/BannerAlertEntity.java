package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name="BannerAlertEntity")
@Table(name="TNC_BANNER_ALERT")
public class BannerAlertEntity implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BANNER_ALERT_SEQ")
	@SequenceGenerator(name="TNC_BANNER_ALERT_SEQ", sequenceName="TNC_BANNER_ALERT_SEQ", allocationSize=1)
	@Column(name = "ALERT_ID")
	private Long alertId;
	
	@Column(name = "ALERT_FLAG")
	private char alertFlag;	
	@Column(name = "ALERT_MESSAGE")
	private String alertMessage;
	
	@Column(name = "START_DTE")
	private Date startDte;
	
	@Column(name = "END_DTE")
	private Date endDte;
	
	@Column(name = "CRTE_BY")
	private String crteBy;
	
    @Column(name = "CRTE_DTE")
	private Date crteDte;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;	
    
	@Column(name = "LAST_UPDT_DTE")
    private Date lastUpdatedDate;
	
	@Column(name = "START_TIME")
    private String startTime;
	
	@Column(name = "END_TIME")
    private String endTime;
	
	public Date getCrteDte() {
		return crteDte;
	}
	public void setCrteDte(Date crteDte) {
		this.crteDte = crteDte;
	}
	
	public String getCrteBy() {
		return crteBy;
	}
	public void setCrteBy(String crteBy) {
		this.crteBy = crteBy;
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
	public Long getAlertId() {
		return alertId;
	}
	public void setAlertId(Long alertId) {
		this.alertId = alertId;
	}
	public char getAlertFlag() {
		return alertFlag;
	}
	public void setAlertFlag(char alertFlag) {
		this.alertFlag = alertFlag;
	}
	public String getAlertMessage() {
		return alertMessage;
	}
	public void setAlertMessage(String alertMessage) {
		this.alertMessage = alertMessage;
	}
	public Date getStartDte() {
		return startDte;
	}
	public void setStartDte(Date startDte) {
		this.startDte = startDte;
	}
	public Date getEndDte() {
		return endDte;
	}
	public void setEndDte(Date endDte) {
		this.endDte = endDte;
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
		return "BannerAlertEntity [alertId=" + alertId + ", alertFlag=" + alertFlag + ", alertMessage=" + alertMessage
				+  ", startDte=" + startDte +  ", endDte=" + endDte +  ", startTime=" + startTime +  ", endTime=" + endTime 
				+ "]";
	}
	
	

}
