package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name="NotificationEntity")
@Table(name="TNC_CT_NOTE_MSTR")
public class NotificationEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="NOTE_MSTR_SEQ")
	@SequenceGenerator(name="NOTE_MSTR_SEQ", sequenceName="NOTE_MSTR_SEQ", allocationSize=1)
	@Column(name = "NOTE_ID")
	private Long notificationId;
	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "NOTE_TYP")
	private String notificationType;
	@Column(name = "USER_ID")
	private String userId;
	@Column(name = "NOTE_DESC")
	private String description;
	@Transient
	private String action;
	
	public Long getNotificationId() {
		return notificationId;
	}
	public void setNotificationId(Long notificationId) {
		this.notificationId = notificationId;
	}
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public String getNotificationType() {
		return notificationType;
	}
	public void setNotificationType(String notificationType) {
		this.notificationType = notificationType;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	
	@Override
	public String toString() {
		return "NotificationEntity [notificationId=" + notificationId
				+ ", claimId=" + claimId + ", notificationType="
				+ notificationType + ", userId=" + userId + ", description="
				+ description + ", action=" + action + "]";
	}
}
