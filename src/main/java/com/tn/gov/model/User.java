package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;

public class User implements Serializable, Comparable<User> {
	private static final long serialVersionUID = 6137785441757314474L;
	
	private Long staffId;
	private String userId;
	private String password;
	private String currPassword;
	private String firstName;
    private String lastName;
    private String email;
    private String phoneNo;
    private String title;
	private Long locationId;	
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
	private List<Role> selectedRoles;
	private boolean resetPassword;
	private  String jwt;
	private boolean newRole = false;
	private boolean success;
	private String error;
	
	private String location;
	private List<Location> locations = new ArrayList<Location> ();	
	private List<Module> modules = new ArrayList<Module> ();
	private String sigImg;
	
	private byte[] sigImgByte;
	private byte[] signatureImg;
	private List<Module> selectedModules = new ArrayList<Module> ();
	
	private String inactiveDate;
	
	//adding for CMUR
	private String address1;
	private String address2;
	private String city;
	private String state;	
	private String zip;
	private String zip2;
	
	public String getInactiveDate() {
		return inactiveDate;
	}

	public void setInactiveDate(String inactiveDate) {
		this.inactiveDate = inactiveDate;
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

	public List<Module> getSelectedModules() {
		return selectedModules;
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

	public void setSelectedModules(List<Module> selectedModules) {
		this.selectedModules = selectedModules;
	}

	
	public byte[] getSignatureImg() {
		return signatureImg;
	}

	public void setSignatureImg(byte[] signatureImg) {
		this.signatureImg = signatureImg;
	}

	public String getSigImg() {
		return sigImg;
	}

	public void setSigImg(String sigImg) {
		this.sigImg = sigImg;
	}

	public byte[] getSigImgByte() {
		return sigImgByte;
	}

	public void setSigImgByte(byte[] sigImgByte) {
		this.sigImgByte = sigImgByte;
	}

	public String getCurrPassword() {
		return currPassword;
	}

	public void setCurrPassword(String currPassword) {
		this.currPassword = currPassword;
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

	public List<Module> getModules() {
		return modules;
	}

	public void setModules(List<Module> modules) {
		this.modules = modules;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public List<Role> getSelectedRoles() {
		return selectedRoles;
	}
	
	public void setSelectedRoles(List<Role> selectedRoles) {
		this.selectedRoles = selectedRoles;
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
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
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
	
	public List<Location> getLocations() {
		return locations;
	}
	
	public void setLocations(List<Location> locations) {
		this.locations = locations;
	}

	public boolean isResetPassword() {
		return resetPassword;
	}

	public void setResetPassword(boolean resetPassword) {
		this.resetPassword = resetPassword;
	}

	public boolean isNewRole() {
		return newRole;
	}

	public void setNewRole(boolean newRole) {
		this.newRole = newRole;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((actInactDate == null) ? 0 : actInactDate.hashCode());
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((currPassword == null) ? 0 : currPassword.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((firstName == null) ? 0 : firstName.hashCode());
		result = prime * result
				+ ((lastName == null) ? 0 : lastName.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((location == null) ? 0 : location.hashCode());
		result = prime * result
				+ ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result
				+ ((locations == null) ? 0 : locations.hashCode());
		result = prime * result + ((modules == null) ? 0 : modules.hashCode());
		result = prime * result + (newRole ? 1231 : 1237);
		result = prime * result
				+ ((password == null) ? 0 : password.hashCode());
		result = prime * result + ((phoneNo == null) ? 0 : phoneNo.hashCode());
		result = prime * result + (resetPassword ? 1231 : 1237);
		result = prime * result
				+ ((secQuestion1 == null) ? 0 : secQuestion1.hashCode());
		result = prime * result
				+ ((secQuestion1Ans == null) ? 0 : secQuestion1Ans.hashCode());
		result = prime * result
				+ ((secQuestion1Id == null) ? 0 : secQuestion1Id.hashCode());
		result = prime * result
				+ ((secQuestion2 == null) ? 0 : secQuestion2.hashCode());
		result = prime * result
				+ ((secQuestion2Ans == null) ? 0 : secQuestion2Ans.hashCode());
		result = prime * result
				+ ((secQuestion2Id == null) ? 0 : secQuestion2Id.hashCode());
		result = prime * result
				+ ((secQuestion3 == null) ? 0 : secQuestion3.hashCode());
		result = prime * result
				+ ((secQuestion3Ans == null) ? 0 : secQuestion3Ans.hashCode());
		result = prime * result
				+ ((secQuestion3Id == null) ? 0 : secQuestion3Id.hashCode());
		result = prime * result
				+ ((selectedModules == null) ? 0 : selectedModules.hashCode());
		result = prime * result
				+ ((selectedRoles == null) ? 0 : selectedRoles.hashCode());
		result = prime * result + ((staffId == null) ? 0 : staffId.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result + ((title == null) ? 0 : title.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		
		result = prime * result
				+ ((inactiveDate == null) ? 0 : inactiveDate.hashCode());
		result = prime * result
				+ ((address1 == null) ? 0 : address1.hashCode());
		result = prime * result
				+ ((address2 == null) ? 0 : address2.hashCode());
		result = prime * result
				+ ((city == null) ? 0 : city.hashCode());
		result = prime * result
				+ ((state == null) ? 0 : state.hashCode());
		result = prime * result
				+ ((zip == null) ? 0 : zip.hashCode());
		result = prime * result
				+ ((zip2 == null) ? 0 : zip2.hashCode());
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
		User other = (User) obj;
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
		if (createBy == null) {
			if (other.createBy != null)
				return false;
		} else if (!createBy.equals(other.createBy))
			return false;
		if (currPassword == null) {
			if (other.currPassword != null)
				return false;
		} else if (!currPassword.equals(other.currPassword))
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
		if (firstName == null) {
			if (other.firstName != null)
				return false;
		} else if (!firstName.equals(other.firstName))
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
		if (location == null) {
			if (other.location != null)
				return false;
		} else if (!location.equals(other.location))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (locations == null) {
			if (other.locations != null)
				return false;
		} else if (!locations.equals(other.locations))
			return false;
		if (modules == null) {
			if (other.modules != null)
				return false;
		} else if (!modules.equals(other.modules))
			return false;
		if (newRole != other.newRole)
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
		if (resetPassword != other.resetPassword)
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
		if (selectedModules == null) {
			if (other.selectedModules != null)
				return false;
		} else if (!selectedModules.equals(other.selectedModules))
			return false;
		if (selectedRoles == null) {
			if (other.selectedRoles != null)
				return false;
		} else if (!selectedRoles.equals(other.selectedRoles))
			return false;
		if (staffId == null) {
			if (other.staffId != null)
				return false;
		} else if (!staffId.equals(other.staffId))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (success != other.success)
			return false;
		if (title == null) {
			if (other.title != null)
				return false;
		} else if (!title.equals(other.title))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		if (inactiveDate == null) {
			if (other.inactiveDate != null)
				return false;
		} else if (!inactiveDate.equals(other.inactiveDate))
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
		if (city == null) {
			if (other.city != null)
				return false;
		} else if (!city.equals(other.city))
			return false;
		if (state == null) {
			if (other.state != null)
				return false;
		} else if (!state.equals(other.state))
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
		return true;
	}
	
	@Override
	public String toString() {
		return "User [staffId=" + staffId + ", userId=" + userId
				+ ", password=" + password + ", currPassword=" + currPassword
				+ ", firstName=" + firstName + ", lastName=" + lastName
				+ ", email=" + email + ", phoneNo=" + phoneNo + ", title="
				+ title + ", locationId=" + locationId + ", secQuestion1Id="
				+ secQuestion1Id + ", secQuestion2Id=" + secQuestion2Id
				+ ", secQuestion3Id=" + secQuestion3Id + ", secQuestion1="
				+ secQuestion1 + ", secQuestion1Ans=" + secQuestion1Ans
				+ ", secQuestion2=" + secQuestion2 + ", secQuestion2Ans="
				+ secQuestion2Ans + ", secQuestion3=" + secQuestion3
				+ ", secQuestion3Ans=" + secQuestion3Ans + ", status=" + status
				+ ", actInactDate=" + actInactDate + ", createBy=" + createBy
				+ ", lastUpdateBy=" + lastUpdateBy + ", action=" + action
				+ ", selectedRoles=" + selectedRoles + ", resetPassword="
				+ resetPassword + ", newRole=" + newRole + ", success="
				+ success + ", error=" + error + ", location=" + location
				+ ", locations=" + locations + ", modules=" + modules
				+ ", sigImg=" + sigImg + ", sigImgByte="
				+ Arrays.toString(sigImgByte) + ", signatureImg="
				+ signatureImg + ", selectedModules=" + selectedModules 
				+ ", inactiveDate=" + inactiveDate + ", address1=" + address1
				+ ", address2=" + address2 + ", city=" + city
				+ ", zip=" + zip + ", zip2=" + zip2
				+ "]";
	}
	

	@Override
	public int compareTo(User o) {		
		return this.getUserId().compareTo(o.getUserId());
	}

	public String getJwt() {
		return jwt;
	}

	public void setJwt(String jwt) {
		this.jwt = jwt;
	}
}