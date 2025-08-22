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
import javax.persistence.Transient;

@Entity(name = "ExternalUserEntity")
@Table(name = "TNC_MAIN_EXTRN_USER_MSTR")
public class ExternalUserEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = 4451666544927283940L;

	@Id
	@Column(name = "EXTRN_STFF_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "EXTRN_USER_MSTR_SEQ")
	@SequenceGenerator(name = "EXTRN_USER_MSTR_SEQ", sequenceName = "EXTRN_USER_MSTR_SEQ", allocationSize = 1, initialValue = 1)
	private Long staffId;

	@Column(name = "EXTRN_USER_ID", length = 10)
	private String userId;

	@Column(name = "EXTRN_USER_PSWD", length = 40)
	private String password;

	@Column(name = "FRST_NME", length = 40)
	private String firstName;

	@Column(name = "MID_INIT", length = 2)
	private String middleInit;
	
	@Column(name = "LAST_NME", length = 40)
	private String lastName;

	@Column(name = "EMAIL", length = 100)
	private String email;

	@Column(name = "PHNE_NBR", length = 20)
	private String phoneNo;
	
	@Column(name = "ADDR1", length = 60)
	private String address1;
	@Column(name = "ADDR2", length = 60)
	private String address2;
	@Column(name = "CTY", length = 40)
	private String city;
	@Column(name = "CNTY", length = 40)
	private String county;
	@Column(name = "ST", length = 2)
	private String state;	
	@Column(name = "ZIP", length = 9)
	private String zip;
	@Column(name = "ZIP2", length = 4)
	private String zip2;
	
	@Column(name = "DOB")
	private Date dob;
	@Column(name = "SSN", length = 11)
	private String ssn;
	
	@Column(name = "FEIN", length = 10)
	private String fein;
	
	@Column(name = "BPR", length = 40)
	private String bpr;
	
	@Column(name = "SIF_ATTY_ID", length = 40)
	private String sifAttorneyId;
	
	@Column(name = "OMBUDS_ID", length = 40)
	private String ombudsmanId;
	
	@Column(name = "ROLE_NME")
	private String roleName;
	
	@Column(name = "INS_NME", length = 60)
	private String insuranceName;
	@Column(name = "INS_ADJ_NME", length = 60)
	private String insuranceAdjusterName;
	
	@Column(name = "TPA_NME", length = 60)
	private String tpaName;
	@Column(name = "TPA_ADJ_NME", length = 60)
	private String tpaAdjusterName;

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
	
	@Transient
	private String action;

	@Transient
	private String currPassword;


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

	public String getMiddleInit() {
		return middleInit;
	}

	public void setMiddleInit(String middleInit) {
		this.middleInit = middleInit;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getZip2() {
		return zip2;
	}

	public void setZip2(String zip2) {
		this.zip2 = zip2;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
	}

	public String getFein() {
		return fein;
	}

	public void setFein(String fein) {
		this.fein = fein;
	}

	public String getBpr() {
		return bpr;
	}

	public void setBpr(String bpr) {
		this.bpr = bpr;
	}

	public String getSifAttorneyId() {
		return sifAttorneyId;
	}

	public void setSifAttorneyId(String sifAttorneyId) {
		this.sifAttorneyId = sifAttorneyId;
	}
	
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	
	public String getInsuranceName() {
		return insuranceName;
	}

	public void setInsuranceName(String insuranceName) {
		this.insuranceName = insuranceName;
	}

	

	public String getInsuranceAdjusterName() {
		return insuranceAdjusterName;
	}

	public void setInsuranceAdjusterName(String insuranceAdjusterName) {
		this.insuranceAdjusterName = insuranceAdjusterName;
	}

	public String getTpaAdjusterName() {
		return tpaAdjusterName;
	}

	public void setTpaAdjusterName(String tpaAdjusterName) {
		this.tpaAdjusterName = tpaAdjusterName;
	}

	public String getTpaName() {
		return tpaName;
	}

	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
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


	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getActInactDate() {
		return actInactDate;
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

	public String getOmbudsmanId() {
		return ombudsmanId;
	}

	public void setOmbudsmanId(String ombudsmanId) {
		this.ombudsmanId = ombudsmanId;
	}

	@Override
	public String toString() {
		return "ExternalUserEntity [staffId=" + staffId + ", userId=" + userId + ", password=" + password
				+ ", firstName=" + firstName + ", middleInit=" + middleInit + ", lastName=" + lastName + ", email="
				+ email + ", phoneNo=" + phoneNo + ", address1=" + address1 + ", address2=" + address2 + ", city="
				+ city + ", county=" + county + ", state=" + state + ", zip=" + zip + ", zip2=" + zip2 + ", dob=" + dob
				+ ", ssn=" + ssn + ", fein=" + fein + ", bpr=" + bpr + ", sifAttorneyId=" + sifAttorneyId
				+ ", ombudsmanId=" + ombudsmanId + ", roleName=" + roleName + ", insuranceName=" + insuranceName
				+ ", insuranceAdjusterName=" + insuranceAdjusterName + ", tpaName=" + tpaName + ", tpaAdjusterName="
				+ tpaAdjusterName + ", secQuestion1=" + secQuestion1 + ", secQuestion1Ans=" + secQuestion1Ans
				+ ", secQuestion2=" + secQuestion2 + ", secQuestion2Ans=" + secQuestion2Ans + ", secQuestion3="
				+ secQuestion3 + ", secQuestion3Ans=" + secQuestion3Ans + ", status=" + status + ", actInactDate="
				+ actInactDate + ", loginAttempt=" + loginAttempt + ", forgotPasswordAttempt=" + forgotPasswordAttempt
				+ ", pwdResetDate=" + pwdResetDate + ", logoutTime=" + logoutTime + ", action=" + action
				+ ", currPassword=" + currPassword + "]";
	}
}