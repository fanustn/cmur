package com.tn.gov.entity;

import java.io.Serializable;
import java.sql.Blob;
import java.sql.Clob;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.tn.gov.model.Module;

@Entity(name = "ExternalUserLoginDetailsEntity")
@Table(name = "TNC_MAIN_EXTRN_USER_LOGIN_MSTR")
public class ExternalUserLoginDetailsEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = 4451666544927283940L;

	@Id
	@Column(name = "EXTRN_LOGIN_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "EXTRN_USER_LOGIN_DTL_SEQ")
	@SequenceGenerator(name = "EXTRN_USER_LOGIN_DTL_SEQ", sequenceName = "EXTRN_USER_LOGIN_DTL_SEQ", allocationSize = 1, initialValue = 1)
	private Long loginId;

	@Column(name = "EXTRN_USER_ID", length = 10)
	private String userId;

	@Column(name = "LOGIN_TME")
	private Date loginTime;

	@Column(name = "LOGOUT_TME")
	private Date logoutTime;
	
	@Column(name = "IP_ADDR")
	private String ipAddress;

	@Transient
	private String action;

	public Long getLoginId() {
		return loginId;
	}

	public void setLoginId(Long loginId) {
		this.loginId = loginId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(Date loginTime) {
		this.loginTime = loginTime;
	}

	public Date getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(Date logoutTime) {
		this.logoutTime = logoutTime;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "ExternalUserLoginDetailsEntity [loginId=" + loginId
				+ ", userId=" + userId + ", loginTime=" + loginTime
				+ ", logoutTime=" + logoutTime + ", ipAddress=" + ipAddress
				+ ", action=" + action + "]";
	}



}