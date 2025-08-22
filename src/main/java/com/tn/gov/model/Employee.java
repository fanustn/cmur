package com.tn.gov.model;

import java.io.Serializable;

public class Employee implements Serializable {

	private static final long serialVersionUID = -8482911895861326952L;
	private Long employeeId;
	private String ssn;
	private String ssnDisplay;
	private String firstName;
	private String lastName;
	private String middleInit;
	private String address1;
	private String address2;
	
	private String city;
	private String county;
	private String state;
	private String zip;
	private String zip2;
	private String serviceBy;
	private String homePhoneNo;
	private String	faxNo;
	private String mobileNo;
	private String workNo;
	private String email;
	private String dob;

	private Long attorneyId;
	private String attorneyName;
	private String attorneyEmail;
	private String bpr;
	private String attorneyHomePhoneNo;
	private String attorneyFaxNo;
	private String attorneyMobilePhoneNo;
	private String attorneyWorkNo;
	private String contactPerson;
	private String contactEmail;
	private String contactHomePhoneNo;
	private String contactFaxNo;
	private String contactMobilePhoneNo;
	private String contactWorkNo;
	private String attorneyAddress1;
	private String attorneyAddress2;
	private String attorneyCity;
	private String attorneyState;
	private String attorneyZip;
	private String attorneyZip2;
	private String attorneyCounty;
	private Boolean stateAttorney;
	private String empAttyServiceBy;
	private String empAttyCTServiceBy;
	private String createBy;
	private String updateBy;
	private String action;
	private String error;
	private boolean success;
	
	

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




	public String getEmpAttyServiceBy() {
		return empAttyServiceBy;
	}




	public void setEmpAttyServiceBy(String empAttyServiceBy) {
		this.empAttyServiceBy = empAttyServiceBy;
	}




	public String getEmpAttyCTServiceBy() {
		return empAttyCTServiceBy;
	}




	public void setEmpAttyCTServiceBy(String empAttyCTServiceBy) {
		this.empAttyCTServiceBy = empAttyCTServiceBy;
	}




	public String getAttorneyZip2() {
		return attorneyZip2;
	}




	public void setAttorneyZip2(String attorneyZip2) {
		this.attorneyZip2 = attorneyZip2;
	}




	public String getContactHomePhoneNo() {
		return contactHomePhoneNo;
	}




	public void setContactHomePhoneNo(String contactHomePhoneNo) {
		this.contactHomePhoneNo = contactHomePhoneNo;
	}




	public String getContactFaxNo() {
		return contactFaxNo;
	}




	public void setContactFaxNo(String contactFaxNo) {
		this.contactFaxNo = contactFaxNo;
	}




	public String getContactMobilePhoneNo() {
		return contactMobilePhoneNo;
	}




	public void setContactMobilePhoneNo(String contactMobilePhoneNo) {
		this.contactMobilePhoneNo = contactMobilePhoneNo;
	}




	public String getContactWorkNo() {
		return contactWorkNo;
	}




	public void setContactWorkNo(String contactWorkNo) {
		this.contactWorkNo = contactWorkNo;
	}




	public String getZip2() {
		return zip2;
	}




	public void setZip2(String zip2) {
		this.zip2 = zip2;
	}




	public String getServiceBy() {
		return serviceBy;
	}




	public void setServiceBy(String serviceBy) {
		this.serviceBy = serviceBy;
	}




	public String getSsnDisplay() {
		
		
		return ssnDisplay;
	}

	
	

	public void setSsnDisplay(String ssnDisplay) {
		
		this.ssnDisplay = ssnDisplay;
	}




	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	

	public Long getEmployeeId() {
		return employeeId;
	}




	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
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

	
	
	

	public String getMiddleInit() {
		return middleInit;
	}




	public void setMiddleInit(String middleInit) {
		this.middleInit = middleInit;
	}




	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
	}


	
	

	public Boolean getStateAttorney() {
		return stateAttorney;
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



	public String getHomePhoneNo() {
		return homePhoneNo;
	}


	public void setHomePhoneNo(String homePhoneNo) {
		this.homePhoneNo = homePhoneNo;
	}



	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}


	public String getMobileNo() {
		return mobileNo;
	}


	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}




	public String getWorkNo() {
		return workNo;
	}




	public void setWorkNo(String workNo) {
		this.workNo = workNo;
	}




	

	public Long getAttorneyId() {
		return attorneyId;
	}




	public void setAttorneyId(Long attorneyId) {
		this.attorneyId = attorneyId;
	}




	public String getAttorneyName() {
		return attorneyName;
	}

	public void setAttorneyName(String attorneyName) {
		this.attorneyName = attorneyName;
	}

	public String getAttorneyEmail() {
		return attorneyEmail;
	}

	public void setAttorneyEmail(String attorneyEmail) {
		this.attorneyEmail = attorneyEmail;
	}

	public String getBpr() {
		return bpr;
	}

	public void setBpr(String bpr) {
		this.bpr = bpr;
	}

	

	public String getAttorneyHomePhoneNo() {
		return attorneyHomePhoneNo;
	}




	public void setAttorneyHomePhoneNo(String attorneyHomePhoneNo) {
		this.attorneyHomePhoneNo = attorneyHomePhoneNo;
	}




	public String getAttorneyMobilePhoneNo() {
		return attorneyMobilePhoneNo;
	}




	public void setAttorneyMobilePhoneNo(String attorneyMobilePhoneNo) {
		this.attorneyMobilePhoneNo = attorneyMobilePhoneNo;
	}




	


	public String getAttorneyWorkNo() {
		return attorneyWorkNo;
	}




	public void setAttorneyWorkNo(String attorneyWorkNo) {
		this.attorneyWorkNo = attorneyWorkNo;
	}




	public String getAttorneyFaxNo() {
		return attorneyFaxNo;
	}

	public void setAttorneyFaxNo(String attorneyFaxNo) {
		this.attorneyFaxNo = attorneyFaxNo;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getAttorneyAddress1() {
		return attorneyAddress1;
	}

	public void setAttorneyAddress1(String attorneyAddress1) {
		this.attorneyAddress1 = attorneyAddress1;
	}

	public String getAttorneyAddress2() {
		return attorneyAddress2;
	}

	public void setAttorneyAddress2(String attorneyAddress2) {
		this.attorneyAddress2 = attorneyAddress2;
	}

	public String getAttorneyCity() {
		return attorneyCity;
	}

	public void setAttorneyCity(String attorneyCity) {
		this.attorneyCity = attorneyCity;
	}

	public String getAttorneyState() {
		return attorneyState;
	}

	public void setAttorneyState(String attorneyState) {
		this.attorneyState = attorneyState;
	}

	public String getAttorneyZip() {
		return attorneyZip;
	}

	public void setAttorneyZip(String attorneyZip) {
		this.attorneyZip = attorneyZip;
	}

	public String getAttorneyCounty() {
		return attorneyCounty;
	}

	public void setAttorneyCounty(String attorneyCounty) {
		this.attorneyCounty = attorneyCounty;
	}

	public Boolean isStateAttorney() {
		return stateAttorney;
	}

	public void setStateAttorney(Boolean stateAttorney) {
		this.stateAttorney = stateAttorney;
	}




	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result
				+ ((address1 == null) ? 0 : address1.hashCode());
		result = prime * result
				+ ((address2 == null) ? 0 : address2.hashCode());
		result = prime
				* result
				+ ((attorneyAddress1 == null) ? 0 : attorneyAddress1.hashCode());
		result = prime
				* result
				+ ((attorneyAddress2 == null) ? 0 : attorneyAddress2.hashCode());
		result = prime * result
				+ ((attorneyCity == null) ? 0 : attorneyCity.hashCode());
		result = prime * result
				+ ((attorneyCounty == null) ? 0 : attorneyCounty.hashCode());
		result = prime * result
				+ ((attorneyEmail == null) ? 0 : attorneyEmail.hashCode());
		result = prime * result
				+ ((attorneyFaxNo == null) ? 0 : attorneyFaxNo.hashCode());
		result = prime
				* result
				+ ((attorneyHomePhoneNo == null) ? 0 : attorneyHomePhoneNo
						.hashCode());
		result = prime * result
				+ ((attorneyId == null) ? 0 : attorneyId.hashCode());
		result = prime
				* result
				+ ((attorneyMobilePhoneNo == null) ? 0 : attorneyMobilePhoneNo
						.hashCode());
		result = prime * result
				+ ((attorneyName == null) ? 0 : attorneyName.hashCode());
		result = prime * result
				+ ((attorneyState == null) ? 0 : attorneyState.hashCode());
		result = prime * result
				+ ((attorneyWorkNo == null) ? 0 : attorneyWorkNo.hashCode());
		result = prime * result
				+ ((attorneyZip == null) ? 0 : attorneyZip.hashCode());
		result = prime * result
				+ ((attorneyZip2 == null) ? 0 : attorneyZip2.hashCode());
		result = prime * result + ((bpr == null) ? 0 : bpr.hashCode());
		result = prime * result + ((city == null) ? 0 : city.hashCode());
		result = prime * result
				+ ((contactEmail == null) ? 0 : contactEmail.hashCode());
		result = prime * result
				+ ((contactFaxNo == null) ? 0 : contactFaxNo.hashCode());
		result = prime
				* result
				+ ((contactHomePhoneNo == null) ? 0 : contactHomePhoneNo
						.hashCode());
		result = prime
				* result
				+ ((contactMobilePhoneNo == null) ? 0 : contactMobilePhoneNo
						.hashCode());
		result = prime * result
				+ ((contactPerson == null) ? 0 : contactPerson.hashCode());
		result = prime * result
				+ ((contactWorkNo == null) ? 0 : contactWorkNo.hashCode());
		result = prime * result + ((county == null) ? 0 : county.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((dob == null) ? 0 : dob.hashCode());
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime
				* result
				+ ((empAttyCTServiceBy == null) ? 0 : empAttyCTServiceBy
						.hashCode());
		result = prime
				* result
				+ ((empAttyServiceBy == null) ? 0 : empAttyServiceBy.hashCode());
		result = prime * result
				+ ((employeeId == null) ? 0 : employeeId.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((faxNo == null) ? 0 : faxNo.hashCode());
		result = prime * result
				+ ((firstName == null) ? 0 : firstName.hashCode());
		result = prime * result
				+ ((homePhoneNo == null) ? 0 : homePhoneNo.hashCode());
		result = prime * result
				+ ((lastName == null) ? 0 : lastName.hashCode());
		result = prime * result
				+ ((middleInit == null) ? 0 : middleInit.hashCode());
		result = prime * result
				+ ((mobileNo == null) ? 0 : mobileNo.hashCode());
		result = prime * result
				+ ((serviceBy == null) ? 0 : serviceBy.hashCode());
		result = prime * result + ((ssn == null) ? 0 : ssn.hashCode());
		result = prime * result
				+ ((ssnDisplay == null) ? 0 : ssnDisplay.hashCode());
		result = prime * result + ((state == null) ? 0 : state.hashCode());
		result = prime * result
				+ ((stateAttorney == null) ? 0 : stateAttorney.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result
				+ ((updateBy == null) ? 0 : updateBy.hashCode());
		result = prime * result + ((workNo == null) ? 0 : workNo.hashCode());
		result = prime * result + ((zip == null) ? 0 : zip.hashCode());
		result = prime * result + ((zip2 == null) ? 0 : zip2.hashCode());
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
		Employee other = (Employee) obj;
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
		if (attorneyAddress1 == null) {
			if (other.attorneyAddress1 != null)
				return false;
		} else if (!attorneyAddress1.equals(other.attorneyAddress1))
			return false;
		if (attorneyAddress2 == null) {
			if (other.attorneyAddress2 != null)
				return false;
		} else if (!attorneyAddress2.equals(other.attorneyAddress2))
			return false;
		if (attorneyCity == null) {
			if (other.attorneyCity != null)
				return false;
		} else if (!attorneyCity.equals(other.attorneyCity))
			return false;
		if (attorneyCounty == null) {
			if (other.attorneyCounty != null)
				return false;
		} else if (!attorneyCounty.equals(other.attorneyCounty))
			return false;
		if (attorneyEmail == null) {
			if (other.attorneyEmail != null)
				return false;
		} else if (!attorneyEmail.equals(other.attorneyEmail))
			return false;
		if (attorneyFaxNo == null) {
			if (other.attorneyFaxNo != null)
				return false;
		} else if (!attorneyFaxNo.equals(other.attorneyFaxNo))
			return false;
		if (attorneyHomePhoneNo == null) {
			if (other.attorneyHomePhoneNo != null)
				return false;
		} else if (!attorneyHomePhoneNo.equals(other.attorneyHomePhoneNo))
			return false;
		if (attorneyId == null) {
			if (other.attorneyId != null)
				return false;
		} else if (!attorneyId.equals(other.attorneyId))
			return false;
		if (attorneyMobilePhoneNo == null) {
			if (other.attorneyMobilePhoneNo != null)
				return false;
		} else if (!attorneyMobilePhoneNo.equals(other.attorneyMobilePhoneNo))
			return false;
		if (attorneyName == null) {
			if (other.attorneyName != null)
				return false;
		} else if (!attorneyName.equals(other.attorneyName))
			return false;
		if (attorneyState == null) {
			if (other.attorneyState != null)
				return false;
		} else if (!attorneyState.equals(other.attorneyState))
			return false;
		if (attorneyWorkNo == null) {
			if (other.attorneyWorkNo != null)
				return false;
		} else if (!attorneyWorkNo.equals(other.attorneyWorkNo))
			return false;
		if (attorneyZip == null) {
			if (other.attorneyZip != null)
				return false;
		} else if (!attorneyZip.equals(other.attorneyZip))
			return false;
		if (attorneyZip2 == null) {
			if (other.attorneyZip2 != null)
				return false;
		} else if (!attorneyZip2.equals(other.attorneyZip2))
			return false;
		if (bpr == null) {
			if (other.bpr != null)
				return false;
		} else if (!bpr.equals(other.bpr))
			return false;
		if (city == null) {
			if (other.city != null)
				return false;
		} else if (!city.equals(other.city))
			return false;
		if (contactEmail == null) {
			if (other.contactEmail != null)
				return false;
		} else if (!contactEmail.equals(other.contactEmail))
			return false;
		if (contactFaxNo == null) {
			if (other.contactFaxNo != null)
				return false;
		} else if (!contactFaxNo.equals(other.contactFaxNo))
			return false;
		if (contactHomePhoneNo == null) {
			if (other.contactHomePhoneNo != null)
				return false;
		} else if (!contactHomePhoneNo.equals(other.contactHomePhoneNo))
			return false;
		if (contactMobilePhoneNo == null) {
			if (other.contactMobilePhoneNo != null)
				return false;
		} else if (!contactMobilePhoneNo.equals(other.contactMobilePhoneNo))
			return false;
		if (contactPerson == null) {
			if (other.contactPerson != null)
				return false;
		} else if (!contactPerson.equals(other.contactPerson))
			return false;
		if (contactWorkNo == null) {
			if (other.contactWorkNo != null)
				return false;
		} else if (!contactWorkNo.equals(other.contactWorkNo))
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
		if (empAttyCTServiceBy == null) {
			if (other.empAttyCTServiceBy != null)
				return false;
		} else if (!empAttyCTServiceBy.equals(other.empAttyCTServiceBy))
			return false;
		if (empAttyServiceBy == null) {
			if (other.empAttyServiceBy != null)
				return false;
		} else if (!empAttyServiceBy.equals(other.empAttyServiceBy))
			return false;
		if (employeeId == null) {
			if (other.employeeId != null)
				return false;
		} else if (!employeeId.equals(other.employeeId))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (faxNo == null) {
			if (other.faxNo != null)
				return false;
		} else if (!faxNo.equals(other.faxNo))
			return false;
		if (firstName == null) {
			if (other.firstName != null)
				return false;
		} else if (!firstName.equals(other.firstName))
			return false;
		if (homePhoneNo == null) {
			if (other.homePhoneNo != null)
				return false;
		} else if (!homePhoneNo.equals(other.homePhoneNo))
			return false;
		if (lastName == null) {
			if (other.lastName != null)
				return false;
		} else if (!lastName.equals(other.lastName))
			return false;
		if (middleInit == null) {
			if (other.middleInit != null)
				return false;
		} else if (!middleInit.equals(other.middleInit))
			return false;
		if (mobileNo == null) {
			if (other.mobileNo != null)
				return false;
		} else if (!mobileNo.equals(other.mobileNo))
			return false;
		if (serviceBy == null) {
			if (other.serviceBy != null)
				return false;
		} else if (!serviceBy.equals(other.serviceBy))
			return false;
		if (ssn == null) {
			if (other.ssn != null)
				return false;
		} else if (!ssn.equals(other.ssn))
			return false;
		if (ssnDisplay == null) {
			if (other.ssnDisplay != null)
				return false;
		} else if (!ssnDisplay.equals(other.ssnDisplay))
			return false;
		if (state == null) {
			if (other.state != null)
				return false;
		} else if (!state.equals(other.state))
			return false;
		if (stateAttorney == null) {
			if (other.stateAttorney != null)
				return false;
		} else if (!stateAttorney.equals(other.stateAttorney))
			return false;
		if (success != other.success)
			return false;
		if (updateBy == null) {
			if (other.updateBy != null)
				return false;
		} else if (!updateBy.equals(other.updateBy))
			return false;
		if (workNo == null) {
			if (other.workNo != null)
				return false;
		} else if (!workNo.equals(other.workNo))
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
		return "Employee [employeeId=" + employeeId + ", ssn=" + ssn
				+ ", ssnDisplay=" + ssnDisplay + ", firstName=" + firstName
				+ ", lastName=" + lastName + ", middleInit=" + middleInit
				+ ", address1=" + address1 + ", address2=" + address2
				+ ", city=" + city + ", county=" + county + ", state=" + state
				+ ", zip=" + zip + ", zip2=" + zip2 + ", serviceBy="
				+ serviceBy + ", homePhoneNo=" + homePhoneNo + ", faxNo="
				+ faxNo + ", mobileNo=" + mobileNo + ", workNo=" + workNo
				+ ", email=" + email + ", dob=" + dob + ", attorneyId="
				+ attorneyId + ", attorneyName=" + attorneyName
				+ ", attorneyEmail=" + attorneyEmail + ", bpr=" + bpr
				+ ", attorneyHomePhoneNo=" + attorneyHomePhoneNo
				+ ", attorneyFaxNo=" + attorneyFaxNo
				+ ", attorneyMobilePhoneNo=" + attorneyMobilePhoneNo
				+ ", attorneyWorkNo=" + attorneyWorkNo + ", contactPerson="
				+ contactPerson + ", contactEmail=" + contactEmail
				+ ", contactHomePhoneNo=" + contactHomePhoneNo
				+ ", contactFaxNo=" + contactFaxNo + ", contactMobilePhoneNo="
				+ contactMobilePhoneNo + ", contactWorkNo=" + contactWorkNo
				+ ", attorneyAddress1=" + attorneyAddress1
				+ ", attorneyAddress2=" + attorneyAddress2 + ", attorneyCity="
				+ attorneyCity + ", attorneyState=" + attorneyState
				+ ", attorneyZip=" + attorneyZip + ", attorneyZip2="
				+ attorneyZip2 + ", attorneyCounty=" + attorneyCounty
				+ ", stateAttorney=" + stateAttorney + ", empAttyServiceBy="
				+ empAttyServiceBy + ", empAttyCTServiceBy="
				+ empAttyCTServiceBy + ", createBy=" + createBy + ", updateBy="
				+ updateBy + ", action=" + action + ", error=" + error
				+ ", success=" + success + "]";
	}




	



}
