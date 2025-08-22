package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ExternalUser implements Serializable, Comparable<ExternalUser> {
	private static final long serialVersionUID = 6137785441757314474L;
	
	private Long staffId;
	private String userId;
	private String password;
	private String currPassword;
	private String firstName;
	private String middleInit;
    private String lastName;
    private String email;
    private String phoneNo;
    private String roleName;
    
	private Long secQuestion1Id;
	private Long secQuestion2Id;
	private Long secQuestion3Id;
	private String secQuestion1;
	private String secQuestion1Ans;
	private String secQuestion2;
	private String secQuestion2Ans;
	private String secQuestion3;
	private String secQuestion3Ans;
	
	private String status;
	private String actInactDate;
	private String pwdResetDate;
	private String logoutTime;
	private Integer loginAttempt;
	private Integer forgotPasswordAttempt;
	private String createBy;
	private String lastUpdateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	private Date createDate;
	private String action;
    private  String jwt;
	private boolean resetPassword;
	private boolean success;
	private String error;
	
	private String address1;
	private String address2;
	private String city;
	private String county;
	private String state;	
	private String zip;
	private String zip2;

	private String dob;
	private String ssn;

	private String fein;

	private String bpr;
	private String sifAttorneyId;
	private String ombudsmanId;
	private String insuranceName;
	private String insuranceAdjusterName;
	private String tpaName;
	private String tpaAdjusterName;

	private boolean checkEmployee;
	private boolean checkEmployer;
	private boolean checkAttorney;
	private boolean checkInsuranceCarrier;
	private boolean checkTpa;
	
	private String confirmPassword;
	private String userRole;
	
	//fields added for CMUR
	private String caseMgrSsn;
	private String currCMRegNo;
	private String noCurrRegNbr;
	private String cmProviderCoNme;
	private String currCMProvCoRegNo;
	private String noCurrCMProvCoRegNbr;
	private String urProviderCoNme;
	private String currURProvCoRegNo;
	private String noCurrURProvCoRegNbr;
	private String cmplncOffcrNme;
	private String cmplncOffcrPhn;
	private String cmplncOffcrEmail;
	private Long nbrCseMgrsEmployed;
	private boolean sigInd;
	private boolean newRegistration;
	private boolean caseMgrOrAsst;
	private boolean licType;
	private Long tnLicNbr;
	private String profession;
	private Date licExprDate;
	private String caseMgrCmpnyNme;
	private String issueState;
	private String faxNo;
	private String indOffcPhnNo;
	private String textBox;
	private String dirSupvsrOrCmplcOffcNme;
	private String dirSupvsrOrCmplcOffcPhNbr;
	private String dirSupvsrOrCmplcOffcEmail;
	private Long cert1;
	private String type1;
	private Date dteIssued1;
	private Date dteExpired1;
	private Long cert2;
	private String type2;
	private Date dteIssued2;
	private Date dteExpired2;
	private Long cert3;
	private String type3;
	private Date dteIssued3;
	private Date dteExpired3;
	private Long cert4;
	private String type4;
	private Date dteIssued4;
	private Date dteExpired4;
	private Long cert5;
	private String type5;
	private Date dteIssued5;
	private Date dteExpired5;
	private Long urRegId;
	private String urRegNo;
	private String urRegStatus;
	private String comments;
	private String submittedBy;
	private Long cmaTitle;
	private String urpTitle;
	private Date dteStateRcvd;
	private boolean isGrantedAccess;
	
	
	public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	public String getMiddleInit() {
		return middleInit;
	}

	public void setMiddleInit(String middleInit) {
		this.middleInit = middleInit;
	}

	public boolean getCheckEmployee() {
		return checkEmployee;
	}

	public void setCheckEmployee(boolean checkEmployee) {
		this.checkEmployee = checkEmployee;
	}

	public boolean getCheckEmployer() {
		return checkEmployer;
	}

	public void setCheckEmployer(boolean checkEmployer) {
		this.checkEmployer = checkEmployer;
	}

	public String getOmbudsmanId() {
		return ombudsmanId;
	}

	public void setOmbudsmanId(String ombudsmanId) {
		this.ombudsmanId = ombudsmanId;
	}

	public boolean getCheckAttorney() {
		return checkAttorney;
	}

	public void setCheckAttorney(boolean checkAttorney) {
		this.checkAttorney = checkAttorney;
	}

	public boolean getCheckInsuranceCarrier() {
		return checkInsuranceCarrier;
	}

	public void setCheckInsuranceCarrier(boolean checkInsuranceCarrier) {
		this.checkInsuranceCarrier = checkInsuranceCarrier;
	}

	public boolean getCheckTpa() {
		return checkTpa;
	}

	public void setCheckTpa(boolean checkTpa) {
		this.checkTpa = checkTpa;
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

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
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

	public String getPwdResetDate() {
		return pwdResetDate;
	}

	public void setPwdResetDate(String pwdResetDate) {
		this.pwdResetDate = pwdResetDate;
	}

	public String getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(String logoutTime) {
		this.logoutTime = logoutTime;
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

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}


	public String getCurrPassword() {
		return currPassword;
	}

	public void setCurrPassword(String currPassword) {
		this.currPassword = currPassword;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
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
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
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
	public String getSecQuestion1() {
		return secQuestion1;
	}
	public void setSecQuestion1(String secQuestion1) {
		this.secQuestion1 = secQuestion1;
	}
	public String getSecQuestion1Ans() {
		return secQuestion1Ans;
	}
	public void setSecQuestion1Ans(String secQuestion1Ans) {
		this.secQuestion1Ans = secQuestion1Ans;
	}
	public String getSecQuestion2() {
		return secQuestion2;
	}
	public void setSecQuestion2(String secQuestion2) {
		this.secQuestion2 = secQuestion2;
	}
	public String getSecQuestion2Ans() {
		return secQuestion2Ans;
	}
	public void setSecQuestion2Ans(String secQuestion2Ans) {
		this.secQuestion2Ans = secQuestion2Ans;
	}
	public String getSecQuestion3() {
		return secQuestion3;
	}
	public void setSecQuestion3(String secQuestion3) {
		this.secQuestion3 = secQuestion3;
	}
	public String getSecQuestion3Ans() {
		return secQuestion3Ans;
	}
	public void setSecQuestion3Ans(String secQuestion3Ans) {
		this.secQuestion3Ans = secQuestion3Ans;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getActInactDate() {
		return actInactDate;
	}
	public void setActInactDate(String actInactDate) {
		this.actInactDate = actInactDate;
	}
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public String getLastUpdateBy() {
		return lastUpdateBy;
	}
	
	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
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
	
	public boolean isResetPassword() {
		return resetPassword;
	}

	public void setResetPassword(boolean resetPassword) {
		this.resetPassword = resetPassword;
	}

	public Long getSecQuestion1Id() {
		return secQuestion1Id;
	}

	public void setSecQuestion1Id(Long secQuestion1Id) {
		this.secQuestion1Id = secQuestion1Id;
	}

	public Long getSecQuestion2Id() {
		return secQuestion2Id;
	}

	public void setSecQuestion2Id(Long secQuestion2Id) {
		this.secQuestion2Id = secQuestion2Id;
	}

	public Long getSecQuestion3Id() {
		return secQuestion3Id;
	}

	public void setSecQuestion3Id(Long secQuestion3Id) {
		this.secQuestion3Id = secQuestion3Id;
	}
	
	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}


	public String getCaseMgrSsn() {
		return caseMgrSsn;
	}

	public void setCaseMgrSsn(String caseMgrSsn) {
		this.caseMgrSsn = caseMgrSsn;
	}

	public String getCurrCMRegNo() {
		return currCMRegNo;
	}

	public void setCurrCMRegNo(String currCMRegNo) {
		this.currCMRegNo = currCMRegNo;
	}

	public String getNoCurrRegNbr() {
		return noCurrRegNbr;
	}

	public void setNoCurrRegNbr(String noCurrRegNbr) {
		this.noCurrRegNbr = noCurrRegNbr;
	}

	public String getCmProviderCoNme() {
		return cmProviderCoNme;
	}

	public void setCmProviderCoNme(String cmProviderCoNme) {
		this.cmProviderCoNme = cmProviderCoNme;
	}

	public String getCurrCMProvCoRegNo() {
		return currCMProvCoRegNo;
	}

	public void setCurrCMProvCoRegNo(String currCMProvCoRegNo) {
		this.currCMProvCoRegNo = currCMProvCoRegNo;
	}

	public String getNoCurrCMProvCoRegNbr() {
		return noCurrCMProvCoRegNbr;
	}

	public void setNoCurrCMProvCoRegNbr(String noCurrCMProvCoRegNbr) {
		this.noCurrCMProvCoRegNbr = noCurrCMProvCoRegNbr;
	}

	public String getUrProviderCoNme() {
		return urProviderCoNme;
	}

	public void setUrProviderCoNme(String urProviderCoNme) {
		this.urProviderCoNme = urProviderCoNme;
	}

	public String getCurrURProvCoRegNo() {
		return currURProvCoRegNo;
	}

	public void setCurrURProvCoRegNo(String currURProvCoRegNo) {
		this.currURProvCoRegNo = currURProvCoRegNo;
	}

	public String getNoCurrURProvCoRegNbr() {
		return noCurrURProvCoRegNbr;
	}

	public void setNoCurrURProvCoRegNbr(String noCurrURProvCoRegNbr) {
		this.noCurrURProvCoRegNbr = noCurrURProvCoRegNbr;
	}

	public String getCmplncOffcrNme() {
		return cmplncOffcrNme;
	}

	public void setCmplncOffcrNme(String cmplncOffcrNme) {
		cmplncOffcrNme = cmplncOffcrNme;
	}

	public String getCmplncOffcrPhn() {
		return cmplncOffcrPhn;
	}

	public void setCmplncOffcrPhn(String cmplncOffcrPhn) {
		cmplncOffcrPhn = cmplncOffcrPhn;
	}

	public String getCmplncOffcrEmail() {
		return cmplncOffcrEmail;
	}

	public void setCmplncOffcrEmail(String cmplncOffcrEmail) {
		this.cmplncOffcrEmail = cmplncOffcrEmail;
	}

	public Long getNbrCseMgrsEmployed() {
		return nbrCseMgrsEmployed;
	}

	public void setNbrCseMgrsEmployed(Long nbrCseMgrsEmployed) {
		this.nbrCseMgrsEmployed = nbrCseMgrsEmployed;
	}

	public boolean isSigInd() {
		return sigInd;
	}

	public void setSigInd(boolean sigInd) {
		this.sigInd = sigInd;
	}

	public boolean isNewRegistration() {
		return newRegistration;
	}

	public void setNewRegistration(boolean newRegistration) {
		this.newRegistration = newRegistration;
	}

	public boolean isCaseMgrOrAsst() {
		return caseMgrOrAsst;
	}

	public void setCaseMgrOrAsst(boolean caseMgrOrAsst) {
		this.caseMgrOrAsst = caseMgrOrAsst;
	}

	public boolean isLicType() {
		return licType;
	}

	public void setLicType(boolean licType) {
		this.licType = licType;
	}

	public Long getTnLicNbr() {
		return tnLicNbr;
	}

	public void setTnLicNbr(Long tnLicNbr) {
		this.tnLicNbr = tnLicNbr;
	}

	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public Date getLicExprDate() {
		return licExprDate;
	}

	public void setLicExprDate(Date licExprDate) {
		this.licExprDate = licExprDate;
	}

	public String getCaseMgrCmpnyNme() {
		return caseMgrCmpnyNme;
	}

	public void setCaseMgrCmpnyNme(String caseMgrCmpnyNme) {
		this.caseMgrCmpnyNme = caseMgrCmpnyNme;
	}

	public String getIssueState() {
		return issueState;
	}

	public void setIssueState(String issueState) {
		this.issueState = issueState;
	}

	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}

	public String getIndOffcPhnNo() {
		return indOffcPhnNo;
	}

	public void setIndOffcPhnNo(String indOffcPhnNo) {
		this.indOffcPhnNo = indOffcPhnNo;
	}

	public String getTextBox() {
		return textBox;
	}

	public void setTextBox(String textBox) {
		this.textBox = textBox;
	}

	public String getDirSupvsrOrCmplcOffcNme() {
		return dirSupvsrOrCmplcOffcNme;
	}

	public void setDirSupvsrOrCmplcOffcNme(String dirSupvsrOrCmplcOffcNme) {
		this.dirSupvsrOrCmplcOffcNme = dirSupvsrOrCmplcOffcNme;
	}

	public String getDirSupvsrOrCmplcOffcPhNbr() {
		return dirSupvsrOrCmplcOffcPhNbr;
	}

	public void setDirSupvsrOrCmplcOffcPhNbr(String dirSupvsrOrCmplcOffcPhNbr) {
		this.dirSupvsrOrCmplcOffcPhNbr = dirSupvsrOrCmplcOffcPhNbr;
	}

	public String getDirSupvsrOrCmplcOffcEmail() {
		return dirSupvsrOrCmplcOffcEmail;
	}

	public void setDirSupvsrOrCmplcOffcEmail(String dirSupvsrOrCmplcOffcEmail) {
		this.dirSupvsrOrCmplcOffcEmail = dirSupvsrOrCmplcOffcEmail;
	}

	public Long getCert1() {
		return cert1;
	}

	public void setCert1(Long cert1) {
		this.cert1 = cert1;
	}

	public String getType1() {
		return type1;
	}

	public void setType1(String type1) {
		this.type1 = type1;
	}

	public Date getDteIssued1() {
		return dteIssued1;
	}

	public void setDteIssued1(Date dteIssued1) {
		this.dteIssued1 = dteIssued1;
	}

	public Date getDteExpired1() {
		return dteExpired1;
	}

	public void setDteExpired1(Date dteExpired1) {
		this.dteExpired1 = dteExpired1;
	}

	public Long getCert2() {
		return cert2;
	}

	public void setCert2(Long cert2) {
		this.cert2 = cert2;
	}

	public String getType2() {
		return type2;
	}

	public void setType2(String type2) {
		this.type2 = type2;
	}

	public Date getDteIssued2() {
		return dteIssued2;
	}

	public void setDteIssued2(Date dteIssued2) {
		this.dteIssued2 = dteIssued2;
	}

	public Date getDteExpired2() {
		return dteExpired2;
	}

	public void setDteExpired2(Date dteExpired2) {
		this.dteExpired2 = dteExpired2;
	}

	public Long getCert3() {
		return cert3;
	}

	public void setCert3(Long cert3) {
		this.cert3 = cert3;
	}

	public String getType3() {
		return type3;
	}

	public void setType3(String type3) {
		this.type3 = type3;
	}

	public Date getDteIssued3() {
		return dteIssued3;
	}

	public void setDteIssued3(Date dteIssued3) {
		this.dteIssued3 = dteIssued3;
	}

	public Date getDteExpired3() {
		return dteExpired3;
	}

	public void setDteExpired3(Date dteExpired3) {
		this.dteExpired3 = dteExpired3;
	}

	public Long getCert4() {
		return cert4;
	}

	public void setCert4(Long cert4) {
		this.cert4 = cert4;
	}

	public String getType4() {
		return type4;
	}

	public void setType4(String type4) {
		this.type4 = type4;
	}

	public Date getDteIssued4() {
		return dteIssued4;
	}

	public void setDteIssued4(Date dteIssued4) {
		this.dteIssued4 = dteIssued4;
	}

	public Date getDteExpired4() {
		return dteExpired4;
	}

	public void setDteExpired4(Date dteExpired4) {
		this.dteExpired4 = dteExpired4;
	}

	public Long getCert5() {
		return cert5;
	}

	public void setCert5(Long cert5) {
		this.cert5 = cert5;
	}

	public String getType5() {
		return type5;
	}

	public void setType5(String type5) {
		this.type5 = type5;
	}

	public Date getDteIssued5() {
		return dteIssued5;
	}

	public void setDteIssued5(Date dteIssued5) {
		this.dteIssued5 = dteIssued5;
	}

	public Date getDteExpired5() {
		return dteExpired5;
	}

	public void setDteExpired5(Date dteExpired5) {
		this.dteExpired5 = dteExpired5;
	}

	public Long getUrRegId() {
		return urRegId;
	}

	public void setUrRegId(Long urRegId) {
		this.urRegId = urRegId;
	}

	public String getUrRegNo() {
		return urRegNo;
	}

	public void setUrRegNo(String urRegNo) {
		this.urRegNo = urRegNo;
	}

	public String getUrRegStatus() {
		return urRegStatus;
	}

	public void setUrRegStatus(String urRegStatus) {
		this.urRegStatus = urRegStatus;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public Long getCmaTitle() {
		return cmaTitle;
	}

	public void setCmaTitle(Long cmaTitle) {
		this.cmaTitle = cmaTitle;
	}

	public String getUrpTitle() {
		return urpTitle;
	}

	public void setUrpTitle(String urpTitle) {
		this.urpTitle = urpTitle;
	}

	public Date getDteStateRcvd() {
		return dteStateRcvd;
	}

	public void setDteStateRcvd(Date dteStateRcvd) {
		this.dteStateRcvd = dteStateRcvd;
	}

	public boolean isGrantedAccess() {
		return isGrantedAccess;
	}

	public void setGrantedAccess(boolean isGrantedAccess) {
		this.isGrantedAccess = isGrantedAccess;
	}

	public String getJwt() {
		return jwt;
	}

	public void setJwt(String jwt) {
		this.jwt = jwt;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((actInactDate == null) ? 0 : actInactDate.hashCode());
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((address1 == null) ? 0 : address1.hashCode());
		result = prime * result + ((address2 == null) ? 0 : address2.hashCode());
		result = prime * result + ((bpr == null) ? 0 : bpr.hashCode());
		result = prime * result + (checkAttorney ? 1231 : 1237);
		result = prime * result + (checkEmployee ? 1231 : 1237);
		result = prime * result + (checkEmployer ? 1231 : 1237);
		result = prime * result + (checkInsuranceCarrier ? 1231 : 1237);
		result = prime * result + (checkTpa ? 1231 : 1237);
		result = prime * result + ((city == null) ? 0 : city.hashCode());
		result = prime * result + ((confirmPassword == null) ? 0 : confirmPassword.hashCode());
		result = prime * result + ((county == null) ? 0 : county.hashCode());
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((currPassword == null) ? 0 : currPassword.hashCode());
		result = prime * result + ((dob == null) ? 0 : dob.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((fein == null) ? 0 : fein.hashCode());
		result = prime * result + ((firstName == null) ? 0 : firstName.hashCode());
		result = prime * result + ((forgotPasswordAttempt == null) ? 0 : forgotPasswordAttempt.hashCode());
		result = prime * result + ((insuranceAdjusterName == null) ? 0 : insuranceAdjusterName.hashCode());
		result = prime * result + ((insuranceName == null) ? 0 : insuranceName.hashCode());
		result = prime * result + ((lastName == null) ? 0 : lastName.hashCode());
		result = prime * result + ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((loginAttempt == null) ? 0 : loginAttempt.hashCode());
		result = prime * result + ((logoutTime == null) ? 0 : logoutTime.hashCode());
		result = prime * result + ((middleInit == null) ? 0 : middleInit.hashCode());
		result = prime * result + ((ombudsmanId == null) ? 0 : ombudsmanId.hashCode());
		result = prime * result + ((password == null) ? 0 : password.hashCode());
		result = prime * result + ((phoneNo == null) ? 0 : phoneNo.hashCode());
		result = prime * result + ((pwdResetDate == null) ? 0 : pwdResetDate.hashCode());
		result = prime * result + (resetPassword ? 1231 : 1237);
		result = prime * result + ((roleName == null) ? 0 : roleName.hashCode());
		result = prime * result + ((secQuestion1 == null) ? 0 : secQuestion1.hashCode());
		result = prime * result + ((secQuestion1Ans == null) ? 0 : secQuestion1Ans.hashCode());
		result = prime * result + ((secQuestion1Id == null) ? 0 : secQuestion1Id.hashCode());
		result = prime * result + ((secQuestion2 == null) ? 0 : secQuestion2.hashCode());
		result = prime * result + ((secQuestion2Ans == null) ? 0 : secQuestion2Ans.hashCode());
		result = prime * result + ((secQuestion2Id == null) ? 0 : secQuestion2Id.hashCode());
		result = prime * result + ((secQuestion3 == null) ? 0 : secQuestion3.hashCode());
		result = prime * result + ((secQuestion3Ans == null) ? 0 : secQuestion3Ans.hashCode());
		result = prime * result + ((secQuestion3Id == null) ? 0 : secQuestion3Id.hashCode());
		result = prime * result + ((sifAttorneyId == null) ? 0 : sifAttorneyId.hashCode());
		result = prime * result + ((ssn == null) ? 0 : ssn.hashCode());
		result = prime * result + ((staffId == null) ? 0 : staffId.hashCode());
		result = prime * result + ((state == null) ? 0 : state.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result + ((tpaAdjusterName == null) ? 0 : tpaAdjusterName.hashCode());
		result = prime * result + ((tpaName == null) ? 0 : tpaName.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((userRole == null) ? 0 : userRole.hashCode());
		result = prime * result + ((zip == null) ? 0 : zip.hashCode());
		result = prime * result + ((zip2 == null) ? 0 : zip2.hashCode());
		result = prime * result + ((caseMgrSsn == null) ? 0 : caseMgrSsn.hashCode());
		result = prime * result + ((currCMRegNo == null) ? 0 : currCMRegNo.hashCode());
		result = prime * result + ((noCurrRegNbr == null) ? 0 : noCurrRegNbr.hashCode());
		result = prime * result + ((cmProviderCoNme == null) ? 0 : cmProviderCoNme.hashCode());
		result = prime * result + ((currCMProvCoRegNo == null) ? 0 : currCMProvCoRegNo.hashCode());
		result = prime * result + ((noCurrCMProvCoRegNbr == null) ? 0 : noCurrCMProvCoRegNbr.hashCode());
		result = prime * result + ((urProviderCoNme == null) ? 0 : urProviderCoNme.hashCode());
		result = prime * result + ((currURProvCoRegNo == null) ? 0 : currURProvCoRegNo.hashCode());
		result = prime * result + ((noCurrURProvCoRegNbr == null) ? 0 : noCurrURProvCoRegNbr.hashCode());
		result = prime * result + ((cmplncOffcrNme == null) ? 0 : cmplncOffcrNme.hashCode());
		result = prime * result + ((cmplncOffcrPhn == null) ? 0 : cmplncOffcrPhn.hashCode());
		result = prime * result + ((cmplncOffcrEmail == null) ? 0 : cmplncOffcrEmail.hashCode());
		result = prime * result + ((nbrCseMgrsEmployed == null) ? 0 : nbrCseMgrsEmployed.hashCode());
		result = prime * result + (sigInd ? 0 : 1 );
		result = prime * result + (newRegistration ? 0 : 1 );
		result = prime * result + (caseMgrOrAsst ? 0 : 1 );
		result = prime * result + (licType ? 0 : 1 );
		result = prime * result + ((profession == null) ? 0 : profession.hashCode());
		result = prime * result + ((licExprDate == null) ? 0 : licExprDate.hashCode());
		result = prime * result + ((caseMgrCmpnyNme == null) ? 0 : caseMgrCmpnyNme.hashCode());
		result = prime * result + ((issueState == null) ? 0 : issueState.hashCode());
		result = prime * result + ((faxNo == null) ? 0 : faxNo.hashCode());
		result = prime * result + ((indOffcPhnNo == null) ? 0 : indOffcPhnNo.hashCode());
		result = prime * result + ((textBox == null) ? 0 : textBox.hashCode());
		result = prime * result + ((dirSupvsrOrCmplcOffcNme == null) ? 0 : dirSupvsrOrCmplcOffcNme.hashCode());
		result = prime * result + ((dirSupvsrOrCmplcOffcPhNbr == null) ? 0 : dirSupvsrOrCmplcOffcPhNbr.hashCode());
		result = prime * result + ((dirSupvsrOrCmplcOffcEmail == null) ? 0 : dirSupvsrOrCmplcOffcEmail.hashCode());
		result = prime * result + ((cert1 == null) ? 0 : cert1.hashCode());
		result = prime * result + ((type1 == null) ? 0 : type1.hashCode());
		result = prime * result + ((dteIssued1 == null) ? 0 : dteIssued1.hashCode());
		result = prime * result + ((dteExpired1 == null) ? 0 : dteExpired1.hashCode());
		result = prime * result + ((cert2 == null) ? 0 : cert2.hashCode());
		result = prime * result + ((type2 == null) ? 0 : type2.hashCode());
		result = prime * result + ((dteIssued2 == null) ? 0 : dteIssued2.hashCode());
		result = prime * result + ((dteExpired2 == null) ? 0 : dteExpired2.hashCode());
		result = prime * result + ((cert3 == null) ? 0 : cert3.hashCode());
		result = prime * result + ((type3 == null) ? 0 : type3.hashCode());
		result = prime * result + ((dteIssued3 == null) ? 0 : dteIssued3.hashCode());
		result = prime * result + ((dteExpired3 == null) ? 0 : dteExpired3.hashCode());
		result = prime * result + ((cert4 == null) ? 0 : cert4.hashCode());
		result = prime * result + ((type4 == null) ? 0 : type4.hashCode());
		result = prime * result + ((dteIssued4 == null) ? 0 : dteIssued4.hashCode());
		result = prime * result + ((dteExpired4 == null) ? 0 : dteExpired4.hashCode());
		result = prime * result + ((cert5 == null) ? 0 : cert5.hashCode());
		result = prime * result + ((type5 == null) ? 0 : type5.hashCode());
		result = prime * result + ((dteIssued5 == null) ? 0 : dteIssued5.hashCode());
		result = prime * result + ((dteExpired5 == null) ? 0 : dteExpired5.hashCode());
		result = prime * result + ((urRegId == null) ? 0 : urRegId.hashCode());
		result = prime * result + ((urRegNo == null) ? 0 : urRegNo.hashCode());
		result = prime * result + ((urRegStatus == null) ? 0 : urRegStatus.hashCode());
		result = prime * result + ((comments == null) ? 0 : comments.hashCode());
		result = prime * result + ((submittedBy == null) ? 0 : submittedBy.hashCode());
		result = prime * result + ((cmaTitle == null) ? 0 : cmaTitle.hashCode());
		result = prime * result + ((urpTitle == null) ? 0 : urpTitle.hashCode());
		result = prime * result + ((dteStateRcvd == null) ? 0 : dteStateRcvd.hashCode());
		result = prime * result + (isGrantedAccess ? 1231 : 1237);
		return result;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ExternalUser other = (ExternalUser) obj;
		if (actInactDate == null) {
			if (other.actInactDate != null)
				return false;
		} else if (!actInactDate.equals(other.actInactDate))
			return false;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (address1 == null) {
			if (other.address1 != null)
				return false;
		} else if (!address1.equals(other.address1))
			return false;
		if (address2 == null) {
			if (other.address2 != null)
				return false;
		} else if (!address2.equals(other.address2))
			return false;
		if (bpr == null) {
			if (other.bpr != null)
				return false;
		} else if (!bpr.equals(other.bpr))
			return false;
		if (checkAttorney != other.checkAttorney)
			return false;
		if (checkEmployee != other.checkEmployee)
			return false;
		if (checkEmployer != other.checkEmployer)
			return false;
		if (checkInsuranceCarrier != other.checkInsuranceCarrier)
			return false;
		if (checkTpa != other.checkTpa)
			return false;
		if (city == null) {
			if (other.city != null)
				return false;
		} else if (!city.equals(other.city))
			return false;
		if (confirmPassword == null) {
			if (other.confirmPassword != null)
				return false;
		} else if (!confirmPassword.equals(other.confirmPassword))
			return false;
		if (county == null) {
			if (other.county != null)
				return false;
		} else if (!county.equals(other.county))
			return false;
		if (createBy == null) {
			if (other.createBy != null)
				return false;
		} else if (!createBy.equals(other.createBy))
			return false;
		if (createDate == null) {
			if (other.createDate != null)
				return false;
		} else if (!createDate.equals(other.createDate))
			return false;
		if (currPassword == null) {
			if (other.currPassword != null)
				return false;
		} else if (!currPassword.equals(other.currPassword))
			return false;
		if (dob == null) {
			if (other.dob != null)
				return false;
		} else if (!dob.equals(other.dob))
			return false;
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (fein == null) {
			if (other.fein != null)
				return false;
		} else if (!fein.equals(other.fein))
			return false;
		if (firstName == null) {
			if (other.firstName != null)
				return false;
		} else if (!firstName.equals(other.firstName))
			return false;
		if (forgotPasswordAttempt == null) {
			if (other.forgotPasswordAttempt != null)
				return false;
		} else if (!forgotPasswordAttempt.equals(other.forgotPasswordAttempt))
			return false;
		if (insuranceAdjusterName == null) {
			if (other.insuranceAdjusterName != null)
				return false;
		} else if (!insuranceAdjusterName.equals(other.insuranceAdjusterName))
			return false;
		if (insuranceName == null) {
			if (other.insuranceName != null)
				return false;
		} else if (!insuranceName.equals(other.insuranceName))
			return false;
		if (lastName == null) {
			if (other.lastName != null)
				return false;
		} else if (!lastName.equals(other.lastName))
			return false;
		if (lastUpdateBy == null) {
			if (other.lastUpdateBy != null)
				return false;
		} else if (!lastUpdateBy.equals(other.lastUpdateBy))
			return false;
		if (lastUpdateDate == null) {
			if (other.lastUpdateDate != null)
				return false;
		} else if (!lastUpdateDate.equals(other.lastUpdateDate))
			return false;
		if (loginAttempt == null) {
			if (other.loginAttempt != null)
				return false;
		} else if (!loginAttempt.equals(other.loginAttempt))
			return false;
		if (logoutTime == null) {
			if (other.logoutTime != null)
				return false;
		} else if (!logoutTime.equals(other.logoutTime))
			return false;
		if (middleInit == null) {
			if (other.middleInit != null)
				return false;
		} else if (!middleInit.equals(other.middleInit))
			return false;
		if (ombudsmanId == null) {
			if (other.ombudsmanId != null)
				return false;
		} else if (!ombudsmanId.equals(other.ombudsmanId))
			return false;
		if (password == null) {
			if (other.password != null)
				return false;
		} else if (!password.equals(other.password))
			return false;
		if (phoneNo == null) {
			if (other.phoneNo != null)
				return false;
		} else if (!phoneNo.equals(other.phoneNo))
			return false;
		if (pwdResetDate == null) {
			if (other.pwdResetDate != null)
				return false;
		} else if (!pwdResetDate.equals(other.pwdResetDate))
			return false;
		if (resetPassword != other.resetPassword)
			return false;
		if (roleName == null) {
			if (other.roleName != null)
				return false;
		} else if (!roleName.equals(other.roleName))
			return false;
		if (secQuestion1 == null) {
			if (other.secQuestion1 != null)
				return false;
		} else if (!secQuestion1.equals(other.secQuestion1))
			return false;
		if (secQuestion1Ans == null) {
			if (other.secQuestion1Ans != null)
				return false;
		} else if (!secQuestion1Ans.equals(other.secQuestion1Ans))
			return false;
		if (secQuestion1Id == null) {
			if (other.secQuestion1Id != null)
				return false;
		} else if (!secQuestion1Id.equals(other.secQuestion1Id))
			return false;
		if (secQuestion2 == null) {
			if (other.secQuestion2 != null)
				return false;
		} else if (!secQuestion2.equals(other.secQuestion2))
			return false;
		if (secQuestion2Ans == null) {
			if (other.secQuestion2Ans != null)
				return false;
		} else if (!secQuestion2Ans.equals(other.secQuestion2Ans))
			return false;
		if (secQuestion2Id == null) {
			if (other.secQuestion2Id != null)
				return false;
		} else if (!secQuestion2Id.equals(other.secQuestion2Id))
			return false;
		if (secQuestion3 == null) {
			if (other.secQuestion3 != null)
				return false;
		} else if (!secQuestion3.equals(other.secQuestion3))
			return false;
		if (secQuestion3Ans == null) {
			if (other.secQuestion3Ans != null)
				return false;
		} else if (!secQuestion3Ans.equals(other.secQuestion3Ans))
			return false;
		if (secQuestion3Id == null) {
			if (other.secQuestion3Id != null)
				return false;
		} else if (!secQuestion3Id.equals(other.secQuestion3Id))
			return false;
		if (sifAttorneyId == null) {
			if (other.sifAttorneyId != null)
				return false;
		} else if (!sifAttorneyId.equals(other.sifAttorneyId))
			return false;
		if (ssn == null) {
			if (other.ssn != null)
				return false;
		} else if (!ssn.equals(other.ssn))
			return false;
		if (staffId == null) {
			if (other.staffId != null)
				return false;
		} else if (!staffId.equals(other.staffId))
			return false;
		if (state == null) {
			if (other.state != null)
				return false;
		} else if (!state.equals(other.state))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (success != other.success)
			return false;
		if (tpaAdjusterName == null) {
			if (other.tpaAdjusterName != null)
				return false;
		} else if (!tpaAdjusterName.equals(other.tpaAdjusterName))
			return false;
		if (tpaName == null) {
			if (other.tpaName != null)
				return false;
		} else if (!tpaName.equals(other.tpaName))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		if (userRole == null) {
			if (other.userRole != null)
				return false;
		} else if (!userRole.equals(other.userRole))
			return false;
		if (zip == null) {
			if (other.zip != null)
				return false;
		} else if (!zip.equals(other.zip))
			return false;
		if (zip2 == null) {
			if (other.zip2 != null)
				return false;
		} else if (!zip2.equals(other.zip2))
			return false;
		if (caseMgrSsn == null) {
			if (other.caseMgrSsn != null)
				return false;
		} else if (!caseMgrSsn.equals(other.caseMgrSsn))
			return false;
		if (currCMRegNo == null) {
			if (other.currCMRegNo != null)
				return false;
		} else if (!currCMRegNo.equals(other.currCMRegNo))
			return false;
		if (noCurrRegNbr == null) {
			if (other.noCurrRegNbr != null)
				return false;
		} else if (!noCurrRegNbr.equals(other.noCurrRegNbr))
			return false;
		if (cmProviderCoNme == null) {
			if (other.cmProviderCoNme != null)
				return false;
		} else if (!cmProviderCoNme.equals(other.cmProviderCoNme))
			return false;
		if (currCMProvCoRegNo == null) {
			if (other.currCMProvCoRegNo != null)
				return false;
		} else if (!currCMProvCoRegNo.equals(other.currCMProvCoRegNo))
			return false;
		if (noCurrCMProvCoRegNbr == null) {
			if (other.noCurrCMProvCoRegNbr != null)
				return false;
		} else if (!noCurrCMProvCoRegNbr.equals(other.noCurrCMProvCoRegNbr))
			return false;
		if (urProviderCoNme == null) {
			if (other.urProviderCoNme != null)
				return false;
		} else if (!urProviderCoNme.equals(other.urProviderCoNme))
			return false;
		if (currURProvCoRegNo == null) {
			if (other.currURProvCoRegNo != null)
				return false;
		} else if (!currURProvCoRegNo.equals(other.currURProvCoRegNo))
			return false;
		if (noCurrURProvCoRegNbr == null) {
			if (other.noCurrURProvCoRegNbr != null)
				return false;
		} else if (!noCurrURProvCoRegNbr.equals(other.noCurrURProvCoRegNbr))
			return false;	
		if (cmplncOffcrNme == null) {
			if (other.cmplncOffcrNme != null)
				return false;
		} else if (!cmplncOffcrNme.equals(other.cmplncOffcrNme))
			return false;
		if (cmplncOffcrPhn == null) {
			if (other.cmplncOffcrPhn != null)
				return false;
		} else if (!cmplncOffcrPhn.equals(other.cmplncOffcrPhn))
			return false;
		if (cmplncOffcrEmail == null) {
			if (other.cmplncOffcrEmail != null)
				return false;
		} else if (!cmplncOffcrEmail.equals(other.cmplncOffcrEmail))
			return false;
		if (nbrCseMgrsEmployed == null) {
			if (other.nbrCseMgrsEmployed != null)
				return false;
		} else if (!nbrCseMgrsEmployed.equals(other.nbrCseMgrsEmployed))
			return false;
		if (sigInd != other.sigInd)
			return false;
		if (newRegistration != other.newRegistration)
			return false;
		if (caseMgrOrAsst != other.caseMgrOrAsst)
			return false;
		if (licType != other.licType)
			return false;
		if (profession == null) {
			if (other.profession != null)
				return false;
		} else if (!profession.equals(other.profession))
			return false;
		if (licExprDate == null) {
			if (other.licExprDate != null)
				return false;
		} else if (!licExprDate.equals(other.licExprDate))
			return false;
		if (caseMgrCmpnyNme == null) {
			if (other.caseMgrCmpnyNme != null)
				return false;
		} else if (!caseMgrCmpnyNme.equals(other.caseMgrCmpnyNme))
			return false;
		if (issueState == null) {
			if (other.issueState != null)
				return false;
		} else if (!issueState.equals(other.issueState))
			return false;
		if (faxNo == null) {
			if (other.faxNo != null)
				return false;
		} else if (!faxNo.equals(other.faxNo))
			return false;
		if (indOffcPhnNo == null) {
			if (other.indOffcPhnNo != null)
				return false;
		} else if (!indOffcPhnNo.equals(other.indOffcPhnNo))
			return false;
		if (textBox == null) {
			if (other.textBox != null)
				return false;
		} else if (!textBox.equals(other.textBox))
			return false;
		if (dirSupvsrOrCmplcOffcNme == null) {
			if (other.dirSupvsrOrCmplcOffcNme != null)
				return false;
		} else if (!dirSupvsrOrCmplcOffcNme.equals(other.dirSupvsrOrCmplcOffcNme))
			return false;
		if (dirSupvsrOrCmplcOffcPhNbr == null) {
			if (other.dirSupvsrOrCmplcOffcPhNbr != null)
				return false;
		} else if (!dirSupvsrOrCmplcOffcPhNbr.equals(other.dirSupvsrOrCmplcOffcPhNbr))
			return false;
		if (dirSupvsrOrCmplcOffcEmail == null) {
			if (other.dirSupvsrOrCmplcOffcEmail != null)
				return false;
		} else if (!dirSupvsrOrCmplcOffcEmail.equals(other.dirSupvsrOrCmplcOffcEmail))
			return false;
		if (cert1 == null) {
			if (other.cert1 != null)
				return false;
		} else if (!cert1.equals(other.cert1))
			return false;
		if (type1 == null) {
			if (other.type1 != null)
				return false;
		} else if (!type1.equals(other.type1))
			return false;
		if (dteIssued1 == null) {
			if (other.dteIssued1 != null)
				return false;
		} else if (!dteIssued1.equals(other.dteIssued1))
			return false;
		if (dteExpired1 == null) {
			if (other.dteExpired1 != null)
				return false;
		} else if (!dteExpired1.equals(other.dteExpired1))
			return false;
		if (cert2 == null) {
			if (other.cert2 != null)
				return false;
		} else if (!cert2.equals(other.cert2))
			return false;
		if (type2 == null) {
			if (other.type2 != null)
				return false;
		} else if (!type2.equals(other.type2))
			return false;
		if (dteIssued2 == null) {
			if (other.dteIssued2 != null)
				return false;
		} else if (!dteIssued2.equals(other.dteIssued2))
			return false;
		if (dteExpired2 == null) {
			if (other.dteExpired2 != null)
				return false;
		} else if (!dteExpired2.equals(other.dteExpired2))
			return false;
		if (cert3 == null) {
			if (other.cert3 != null)
				return false;
		} else if (!cert3.equals(other.cert3))
			return false;
		if (type3 == null) {
			if (other.type3 != null)
				return false;
		} else if (!type3.equals(other.type3))
			return false;
		if (dteIssued3 == null) {
			if (other.dteIssued3 != null)
				return false;
		} else if (!dteIssued3.equals(other.dteIssued3))
			return false;
		if (dteExpired3 == null) {
			if (other.dteExpired3 != null)
				return false;
		} else if (!dteExpired3.equals(other.dteExpired3))
			return false;
		if (cert4 == null) {
			if (other.cert4 != null)
				return false;
		} else if (!cert4.equals(other.cert4))
			return false;
		if (type4 == null) {
			if (other.type4 != null)
				return false;
		} else if (!type4.equals(other.type4))
			return false;
		if (dteIssued4 == null) {
			if (other.dteIssued4 != null)
				return false;
		} else if (!dteIssued4.equals(other.dteIssued4))
			return false;
		if (dteExpired4 == null) {
			if (other.dteExpired4 != null)
				return false;
		} else if (!dteExpired4.equals(other.dteExpired4))
			return false;
		if (cert5 == null) {
			if (other.cert5 != null)
				return false;
		} else if (!cert5.equals(other.cert5))
			return false;
		if (type5 == null) {
			if (other.type5 != null)
				return false;
		} else if (!type5.equals(other.type5))
			return false;
		if (dteIssued5 == null) {
			if (other.dteIssued5 != null)
				return false;
		} else if (!dteIssued5.equals(other.dteIssued5))
			return false;
		if (dteExpired5 == null) {
			if (other.dteExpired5 != null)
				return false;
		} else if (!dteExpired5.equals(other.dteExpired5))
			return false;
		if (urRegId == null) {
			if (other.urRegId != null)
				return false;
		} else if (!urRegId.equals(other.urRegId))
			return false;
		if (urRegNo == null) {
			if (other.urRegNo != null)
				return false;
		} else if (!urRegNo.equals(other.urRegNo))
			return false;
		if (urRegStatus == null) {
			if (other.urRegStatus != null)
				return false;
		} else if (!urRegStatus.equals(other.urRegStatus))
			return false;
		if (comments == null) {
			if (other.comments != null)
				return false;
		} else if (!comments.equals(other.comments))
			return false;
		if (submittedBy == null) {
			if (other.submittedBy != null)
				return false;
		} else if (!submittedBy.equals(other.submittedBy))
			return false;
		if (cmaTitle == null) {
			if (other.cmaTitle != null)
				return false;
		} else if (!cmaTitle.equals(other.cmaTitle))
			return false;
		if (urpTitle == null) {
			if (other.urpTitle != null)
				return false;
		} else if (!urpTitle.equals(other.urpTitle))
			return false;
		if (dteStateRcvd == null) {
			if (other.dteStateRcvd != null)
				return false;
		} else if (!dteStateRcvd.equals(other.dteStateRcvd))
			return false;
		if (isGrantedAccess != other.isGrantedAccess)
			return false;
		return true;
	}
			
	@Override
	public String toString() {
		return "ExternalUser [staffId=" + staffId + ", userId=" + userId + ", password=" + password + ", currPassword="
				+ currPassword + ", firstName=" + firstName + ", middleInit=" + middleInit + ", lastName=" + lastName
				+ ", email=" + email + ", phoneNo=" + phoneNo + ", roleName=" + roleName + ", secQuestion1Id="
				+ secQuestion1Id + ", secQuestion2Id=" + secQuestion2Id + ", secQuestion3Id=" + secQuestion3Id
				+ ", secQuestion1=" + secQuestion1 + ", secQuestion1Ans=" + secQuestion1Ans + ", secQuestion2="
				+ secQuestion2 + ", secQuestion2Ans=" + secQuestion2Ans + ", secQuestion3=" + secQuestion3
				+ ", secQuestion3Ans=" + secQuestion3Ans + ", status=" + status + ", actInactDate=" + actInactDate
				+ ", pwdResetDate=" + pwdResetDate + ", logoutTime=" + logoutTime + ", loginAttempt=" + loginAttempt
				+ ", forgotPasswordAttempt=" + forgotPasswordAttempt + ", createBy=" + createBy + ", lastUpdateBy="
				+ lastUpdateBy + ", lastUpdateDate=" + lastUpdateDate + ", createDate=" + createDate + ", action="
				+ action + ", resetPassword=" + resetPassword + ", success=" + success + ", error=" + error
				+ ", address1=" + address1 + ", address2=" + address2 + ", city=" + city + ", county=" + county
				+ ", state=" + state + ", zip=" + zip + ", zip2=" + zip2 + ", dob=" + dob + ", ssn=" + ssn + ", fein="
				+ fein + ", bpr=" + bpr + ", sifAttorneyId=" + sifAttorneyId + ", ombudsmanId=" + ombudsmanId
				+ ", insuranceName=" + insuranceName + ", insuranceAdjusterName=" + insuranceAdjusterName + ", tpaName="
				+ tpaName + ", tpaAdjusterName=" + tpaAdjusterName + ", checkEmployee=" + checkEmployee
				+ ", checkEmployer=" + checkEmployer + ", checkAttorney=" + checkAttorney + ", checkInsuranceCarrier="
				+ checkInsuranceCarrier + ", checkTpa=" + checkTpa + ", confirmPassword=" + confirmPassword
				+ ", userRole=" + userRole + ", caseMgrSsn=" + caseMgrSsn + ", currCMRegNo=" + currCMRegNo 
				+ ", noCurrRegNbr=" + noCurrRegNbr + ", cmProviderCoNme=" + cmProviderCoNme + ", currCMProvCoRegNo=" + currCMProvCoRegNo 
				+ ", noCurrCMProvCoRegNbr=" + noCurrCMProvCoRegNbr + ", urProviderCoNme=" + urProviderCoNme 
				+ ", currURProvCoRegNo=" + currURProvCoRegNo + ", noCurrURProvCoRegNbr=" + noCurrURProvCoRegNbr 
				+ ", cmplncOffcrNme=" + cmplncOffcrNme + ", cmplncOffcrPhn=" + cmplncOffcrPhn + ", cmplncOffcrEmail=" + cmplncOffcrEmail 
				+ ", nbrCseMgrsEmployed=" + nbrCseMgrsEmployed 
				+ ", sigInd=" + sigInd + ", newRegistration=" + newRegistration + ", caseMgrOrAsst=" + caseMgrOrAsst + ", licType=" + licType 
				+ ", profession=" + profession + ", licExprDate=" + licExprDate + ", caseMgrCmpnyNme=" + caseMgrCmpnyNme 
				+ ", issueState=" + issueState + ", faxNo=" + faxNo + ", indOffcPhnNo=" + indOffcPhnNo + ", textBox=" + textBox
				+ ", dirSupvsrOrCmplcOffcNme=" + dirSupvsrOrCmplcOffcNme + ", dirSupvsrOrCmplcOffcPhNbr=" + dirSupvsrOrCmplcOffcPhNbr 
				+ ", dirSupvsrOrCmplcOffcEmail=" + dirSupvsrOrCmplcOffcEmail
				+ ", cert1=" + cert1 + ", type1=" + type1 + ", dteIssued1=" + dteIssued1 + ", dteExpired1=" + dteExpired1
				+ ", cert2=" + cert2 + ", type2=" + type2 + ", dteIssued2=" + dteIssued2 + ", dteExpired2=" + dteExpired2
				+ ", cert3=" + cert3 + ", type3=" + type3 + ", dteIssued3=" + dteIssued3 + ", dteExpired3=" + dteExpired3
				+ ", cert4=" + cert4 + ", type4=" + type4 + ", dteIssued4=" + dteIssued4 + ", dteExpired4=" + dteExpired4
				+ ", cert5=" + cert5 + ", type5=" + type5 + ", dteIssued5=" + dteIssued5 + ", dteExpired5=" + dteExpired5
				+ ", urRegId=" + urRegId + ", urRegNo=" + urRegNo + ", urRegStatus=" + urRegStatus + ", comments=" + comments
				+ ", submittedBy=" + submittedBy + ", cmaTitle=" + cmaTitle + ", urpTitle=" + urpTitle + ", dteStateRcvd=" + dteStateRcvd
				+ ", isGrantedAccess=" + isGrantedAccess
				+ "]";
	}
	
	@Override
	public int compareTo(ExternalUser o) {		
		return this.getUserId().compareTo(o.getUserId());
	}
}