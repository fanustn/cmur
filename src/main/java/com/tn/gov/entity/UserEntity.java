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

@Entity(name = "UserEntity")
@Table(name = "TNC_MAIN_USER_MSTR")
public class UserEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = 4451664924927283940L;

	@Id
	@Column(name = "STFF_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "USER_MSTR_SEQ")
	@SequenceGenerator(name = "USER_MSTR_SEQ", sequenceName = "USER_MSTR_SEQ", allocationSize = 1, initialValue = 1)
	private Long staffId;

	@Column(name = "USER_ID", length = 10)
	private String userId;

	@Column(name = "USER_PSWD", length = 40)
	private String password;

	@Column(name = "FRST_NME", length = 40)
	private String firstName;

	@Column(name = "LAST_NME", length = 40)
	private String lastName;

	@Column(name = "EMAIL", length = 100)
	private String email;

	@Column(name = "PHNE_NBR", length = 20)
	private String phoneNo;

	@Column(name = "TITLE", length = 40)
	private String title;

	@Column(name = "LOC_ID", length = 5)
	private Long locationId;

	@Column(name = "SEC_QST_1")
	private Long secQuestion1;

	@Column(name = "SEC_QST_1_ANSR", length = 30)
	private String secQuestion1Ans;

	@Column(name = "SEC_QST_2")
	private Long secQuestion2;

	@Column(name = "SEC_QST_2_ANSR", length = 30)
	private String secQuestion2Ans;

	@Column(name = "SEC_QST_3")
	private Long secQuestion3;

	@Column(name = "SEC_QST_3_ANSR", length = 30)
	private String secQuestion3Ans;

	@Column(name = "STA", length = 1)
	private String status;

	@Column(name = "ACTVINACTV_DTE")
	private Date actInactDate;

	@Column(name = "LOGIN_ATMPT", length = 1)
	private Integer loginAttempt;

	@Column(name = "FORGOT_PSWD_ATMPT", length = 1)
	private Integer forgotPasswordAttempt;

	@Column(name = "PSWD_RSET_DTE")
	private Date pwdResetDate;

	@Column(name = "LOGOUT")
	private Date logoutTime;
	
	@Column(name = "INACTV_DTE")
	private Date inactiveDate;
	
	@Transient
	private String convertSigString;

	@Transient
	private String action;

	@Transient
	private String currPassword;
	@Transient
	private String location;
	@Transient
	private List<Module> modules;
	@Transient
	private boolean newRole;
	@Transient
	private boolean resetPwdFlag;
	

	@Column(name = "SIG_IMG2")
	 private Clob signImg;	
	
	@Lob
	@Column(name = "SIG_IMG")
	private byte[] signatureImg;
	
	


	public String getConvertSigString() {
		return convertSigString;
	}

	public void setConvertSigString(String convertSigString) {
		this.convertSigString = convertSigString;
	}
	public byte[] getSignatureImg() {
		return signatureImg;
	}

	public void setSignatureImg(byte[] signatureImg) {
		this.signatureImg = signatureImg;
	}

	public Clob getSignImg() {
		return signImg;
	}

	public void setSignImg(Clob signImg) {
		this.signImg = signImg;
	}

	public String getCurrPassword() {
		return currPassword;
	}

	public void setCurrPassword(String currPassword) {
		this.currPassword = currPassword;
	}

	public Date getPwdResetDate() {
		return pwdResetDate;
	}

	public void setPwdResetDate(Date pwdResetDate) {
		this.pwdResetDate = pwdResetDate;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Long getStaffId() {
		return staffId;
	}

	public void setStaffId(Long staffId) {
		this.staffId = staffId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getActInactDate() {
		return actInactDate;
	}

	public Date getInactiveDate() {
		return inactiveDate;
	}

	public void setInactiveDate(Date inactiveDate) {
		this.inactiveDate = inactiveDate;
	}

	public void setActInactDate(Date actInactDate) {
		this.actInactDate = actInactDate;
	}

	public String getSecQuestion1Ans() {
		return secQuestion1Ans;
	}

	public void setSecQuestion1Ans(String secQuestion1Ans) {
		this.secQuestion1Ans = secQuestion1Ans;
	}

	public String getSecQuestion2Ans() {
		return secQuestion2Ans;
	}

	public void setSecQuestion2Ans(String secQuestion2Ans) {
		this.secQuestion2Ans = secQuestion2Ans;
	}

	public String getSecQuestion3Ans() {
		return secQuestion3Ans;
	}

	public void setSecQuestion3Ans(String secQuestion3Ans) {
		this.secQuestion3Ans = secQuestion3Ans;
	}

	public List<Module> getModules() {
		return modules;
	}

	public void setModules(List<Module> modules) {
		this.modules = modules;
	}

	public Integer getLoginAttempt() {
		return loginAttempt;
	}

	public void setLoginAttempt(Integer loginAttempt) {
		this.loginAttempt = loginAttempt;
	}

	public Integer getForgotPasswordAttempt() {
		return forgotPasswordAttempt;
	}

	public void setForgotPasswordAttempt(Integer forgotPasswordAttempt) {
		this.forgotPasswordAttempt = forgotPasswordAttempt;
	}

	public Date getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(Date logoutTime) {
		this.logoutTime = logoutTime;
	}

	public boolean isNewRole() {
		return newRole;
	}

	public void setNewRole(boolean newRole) {
		this.newRole = newRole;
	}

	public boolean isResetPwdFlag() {
		return resetPwdFlag;
	}

	public void setResetPwdFlag(boolean resetPwdFlag) {
		this.resetPwdFlag = resetPwdFlag;
	}

	public Long getSecQuestion1() {
		return secQuestion1;
	}

	public void setSecQuestion1(Long secQuestion1) {
		this.secQuestion1 = secQuestion1;
	}

	public Long getSecQuestion2() {
		return secQuestion2;
	}

	public void setSecQuestion2(Long secQuestion2) {
		this.secQuestion2 = secQuestion2;
	}

	public Long getSecQuestion3() {
		return secQuestion3;
	}

	public void setSecQuestion3(Long secQuestion3) {
		this.secQuestion3 = secQuestion3;
	}

	@Override
	public String toString() {
		return "UserEntity [staffId=" + staffId + ", userId=" + userId + ", password=" + password + ", firstName="
				+ firstName + ", lastName=" + lastName + ", email=" + email + ", phoneNo=" + phoneNo + ", title="
				+ title + ", locationId=" + locationId + ", secQuestion1=" + secQuestion1 + ", secQuestion1Ans="
				+ secQuestion1Ans + ", secQuestion2=" + secQuestion2 + ", secQuestion2Ans=" + secQuestion2Ans
				+ ", secQuestion3=" + secQuestion3 + ", secQuestion3Ans=" + secQuestion3Ans + ", status=" + status
				+ ", actInactDate=" + actInactDate + ", loginAttempt=" + loginAttempt + ", forgotPasswordAttempt="
				+ forgotPasswordAttempt + ", pwdResetDate=" + pwdResetDate + ", logoutTime=" + logoutTime + ", action="
				+ action + ", currPassword=" + currPassword + ", location=" + location + ", modules=" + modules
				+ ", newRole=" + newRole + ", inactiveDate=" + inactiveDate + "]";
	}
}