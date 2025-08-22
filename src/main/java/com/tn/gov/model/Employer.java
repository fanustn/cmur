package com.tn.gov.model;

import java.io.Serializable;

public class Employer implements Serializable {

	private static final long serialVersionUID = -8482911895861326952L;
	private Long employerId;
	private String employerName;
	private String address;
	private String address2;
	private String city;
	private String county;
	private String state;
	private String emplZip;
	private String emplZip2;
	private String empHomePhoneNo;
	private String empFaxNo;
	private String empMobilePhoneNo;
	private String empWorkPhoneNo;
	private String email;
	private String empFein;
	private String emplServiceBy;
	private String emplServiceSentTo;
	private Boolean isClosed;
	private String emplrClsDate;
	private String emplrClsReason;
		
	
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
	private String attorneyServiceBy;
	private String attorneyCTServiceBy;
	private String attorneyServiceSentTo;
	private String attorneyCTServiceSentTo;
	private Boolean attyIsClosed;
	private String attyClsDate;
	private String attyClsReason;


	private Long insuranceId;
	private String insuranceName;
	private String insAdjusterName;
	private String insAddress;
	private String insAddress2;
	private String insCity;
	private String insState;
	private String insZip;
	private String insZip2;
	private String insCounty;
	private String insHomePhoneNo;
	private String insFaxNo;
	private String insMobilePhoneNo;
	private String insWorkNo;
	private String insEmail;
	private String insServiceBy;
	private String insuranceServiceSentTo;
	private Boolean insIsClosed;
	private String insClsDate;
	private String insClsReason;
	
	private Long tpaId;
	private String tpaName;
	private String tpaAdjusterName;
	
	private String tpaEmail;
	private String tpaAddress;
	private String tpaAddress2;
	private String tpaCity;
	private String tpaState;
	private String tpaZip;
	private String tpaZip2;
	private String tpaPhoneNo;

	private String tpaFaxNo;
	private String tpaHomePhoneNo;

	private String tpaMobilePhoneNo;
	private String tpaWorkNo;
	private String tpaServiceBy;
	private String tpaServiceSentTo;
	private Boolean tpaIsClosed;
	private String tpaClsDate;
	private String tpaClsReason;
	
	private String createBy;
	private String updateBy;
	private String action;
	private String error;
	private boolean success;
	

	public Boolean getIsClosed() {
		return isClosed;
	}
	public void setIsClosed(Boolean isClosed) {
		this.isClosed = isClosed;
	}
	public String getEmplrClsDate() {
		return emplrClsDate;
	}
	public void setEmplrClsDate(String emplrClsDate) {
		this.emplrClsDate = emplrClsDate;
	}
	public String getEmplrClsReason() {
		return emplrClsReason;
	}
	public void setEmplrClsReason(String emplrClsReason) {
		this.emplrClsReason = emplrClsReason;
	}
	
	public String getTpaAdjusterName() {
		return tpaAdjusterName;
	}
	public void setTpaAdjusterName(String tpaAdjusterName) {
		this.tpaAdjusterName = tpaAdjusterName;
	}
	
	public String getEmplServiceSentTo() {
		return emplServiceSentTo;
	}
	public Boolean getAttyIsClosed() {
		return attyIsClosed;
	}
	public void setAttyIsClosed(Boolean attyIsClosed) {
		this.attyIsClosed = attyIsClosed;
	}
	public String getAttyClsDate() {
		return attyClsDate;
	}
	public void setAttyClsDate(String attyClsDate) {
		this.attyClsDate = attyClsDate;
	}
	public String getAttyClsReason() {
		return attyClsReason;
	}
	public void setAttyClsReason(String attyClsReason) {
		this.attyClsReason = attyClsReason;
	}
	public Boolean getInsIsClosed() {
		return insIsClosed;
	}
	public void setInsIsClosed(Boolean insIsClosed) {
		this.insIsClosed = insIsClosed;
	}
	public String getInsClsDate() {
		return insClsDate;
	}
	public void setInsClsDate(String insClsDate) {
		this.insClsDate = insClsDate;
	}
	public String getInsClsReason() {
		return insClsReason;
	}
	public void setInsClsReason(String insClsReason) {
		this.insClsReason = insClsReason;
	}
	public Boolean getTpaIsClosed() {
		return tpaIsClosed;
	}
	public void setTpaIsClosed(Boolean tpaIsClosed) {
		this.tpaIsClosed = tpaIsClosed;
	}
	public String getTpaClsDate() {
		return tpaClsDate;
	}
	public void setTpaClsDate(String tpaClsDate) {
		this.tpaClsDate = tpaClsDate;
	}
	public String getTpaClsReason() {
		return tpaClsReason;
	}
	public void setTpaClsReason(String tpaClsReason) {
		this.tpaClsReason = tpaClsReason;
	}
	public void setEmplServiceSentTo(String emplServiceSentTo) {
		this.emplServiceSentTo = emplServiceSentTo;
	}
	public String getAttorneyServiceSentTo() {
		return attorneyServiceSentTo;
	}
	public void setAttorneyServiceSentTo(String attorneyServiceSentTo) {
		this.attorneyServiceSentTo = attorneyServiceSentTo;
	}
	public String getAttorneyCTServiceSentTo() {
		return attorneyCTServiceSentTo;
	}
	public void setAttorneyCTServiceSentTo(String attorneyCTServiceSentTo) {
		this.attorneyCTServiceSentTo = attorneyCTServiceSentTo;
	}
	public String getInsuranceServiceSentTo() {
		return insuranceServiceSentTo;
	}
	public void setInsuranceServiceSentTo(String insuranceServiceSentTo) {
		this.insuranceServiceSentTo = insuranceServiceSentTo;
	}
	public String getTpaServiceSentTo() {
		return tpaServiceSentTo;
	}
	public void setTpaServiceSentTo(String tpaServiceSentTo) {
		this.tpaServiceSentTo = tpaServiceSentTo;
	}
	public String getEmplServiceBy() {
		return emplServiceBy;
	}
	public void setEmplServiceBy(String emplServiceBy) {
		this.emplServiceBy = emplServiceBy;
	}
	public String getAttorneyServiceBy() {
		return attorneyServiceBy;
	}
	public void setAttorneyServiceBy(String attorneyServiceBy) {
		this.attorneyServiceBy = attorneyServiceBy;
	}
	public String getAttorneyCTServiceBy() {
		return attorneyCTServiceBy;
	}
	public void setAttorneyCTServiceBy(String attorneyCTServiceBy) {
		this.attorneyCTServiceBy = attorneyCTServiceBy;
	}
	public String getInsServiceBy() {
		return insServiceBy;
	}
	public void setInsServiceBy(String insServiceBy) {
		this.insServiceBy = insServiceBy;
	}
	public String getTpaServiceBy() {
		return tpaServiceBy;
	}
	public void setTpaServiceBy(String tpaServiceBy) {
		this.tpaServiceBy = tpaServiceBy;
	}
	public Boolean getStateAttorney() {
		return stateAttorney;
	}
	public String getTpaAddress2() {
		return tpaAddress2;
	}
	public void setTpaAddress2(String tpaAddress2) {
		this.tpaAddress2 = tpaAddress2;
	}
	public String getTpaZip2() {
		return tpaZip2;
	}
	public void setTpaZip2(String tpaZip2) {
		this.tpaZip2 = tpaZip2;
	}
	public String getTpaHomePhoneNo() {
		return tpaHomePhoneNo;
	}
	public void setTpaHomePhoneNo(String tpaHomePhoneNo) {
		this.tpaHomePhoneNo = tpaHomePhoneNo;
	}
	public String getTpaMobilePhoneNo() {
		return tpaMobilePhoneNo;
	}
	public void setTpaMobilePhoneNo(String tpaMobilePhoneNo) {
		this.tpaMobilePhoneNo = tpaMobilePhoneNo;
	}
	public String getTpaWorkNo() {
		return tpaWorkNo;
	}
	public void setTpaWorkNo(String tpaWorkNo) {
		this.tpaWorkNo = tpaWorkNo;
	}
	
	
	public Long getEmployerId() {
		return employerId;
	}
	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}
	public String getEmployerName() {
		return employerName;
	}
	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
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
	public String getEmplZip() {
		return emplZip;
	}
	public void setEmplZip(String emplZip) {
		this.emplZip = emplZip;
	}
	public String getEmplZip2() {
		return emplZip2;
	}
	public void setEmplZip2(String emplZip2) {
		this.emplZip2 = emplZip2;
	}
	public String getEmpHomePhoneNo() {
		return empHomePhoneNo;
	}
	public void setEmpHomePhoneNo(String empHomePhoneNo) {
		this.empHomePhoneNo = empHomePhoneNo;
	}
	public String getEmpFaxNo() {
		return empFaxNo;
	}
	public void setEmpFaxNo(String empFaxNo) {
		this.empFaxNo = empFaxNo;
	}
	public String getEmpMobilePhoneNo() {
		return empMobilePhoneNo;
	}
	public void setEmpMobilePhoneNo(String empMobilePhoneNo) {
		this.empMobilePhoneNo = empMobilePhoneNo;
	}
	public String getEmpWorkPhoneNo() {
		return empWorkPhoneNo;
	}
	public void setEmpWorkPhoneNo(String empWorkPhoneNo) {
		this.empWorkPhoneNo = empWorkPhoneNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEmpFein() {
		return empFein;
	}
	public void setEmpFein(String empFein) {
		this.empFein = empFein;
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
	public String getAttorneyFaxNo() {
		return attorneyFaxNo;
	}
	public void setAttorneyFaxNo(String attorneyFaxNo) {
		this.attorneyFaxNo = attorneyFaxNo;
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
	public String getAttorneyZip2() {
		return attorneyZip2;
	}
	public void setAttorneyZip2(String attorneyZip2) {
		this.attorneyZip2 = attorneyZip2;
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
	
	
	
	public Long getInsuranceId() {
		return insuranceId;
	}
	public void setInsuranceId(Long insuranceId) {
		this.insuranceId = insuranceId;
	}
	public String getInsuranceName() {
		return insuranceName;
	}
	public void setInsuranceName(String insuranceName) {
		this.insuranceName = insuranceName;
	}
	
	public String getInsAdjusterName() {
		return insAdjusterName;
	}
	public void setInsAdjusterName(String insAdjusterName) {
		this.insAdjusterName = insAdjusterName;
	}
	public String getInsAddress() {
		return insAddress;
	}
	public void setInsAddress(String insAddress) {
		this.insAddress = insAddress;
	}
	public String getInsAddress2() {
		return insAddress2;
	}
	public void setInsAddress2(String insAddress2) {
		this.insAddress2 = insAddress2;
	}
	public String getInsCity() {
		return insCity;
	}
	public void setInsCity(String insCity) {
		this.insCity = insCity;
	}
	public String getInsState() {
		return insState;
	}
	public void setInsState(String insState) {
		this.insState = insState;
	}
	public String getInsZip() {
		return insZip;
	}
	public void setInsZip(String insZip) {
		this.insZip = insZip;
	}
	public String getInsZip2() {
		return insZip2;
	}
	public void setInsZip2(String insZip2) {
		this.insZip2 = insZip2;
	}
	public String getInsCounty() {
		return insCounty;
	}
	public void setInsCounty(String insCounty) {
		this.insCounty = insCounty;
	}
	public String getInsHomePhoneNo() {
		return insHomePhoneNo;
	}
	public void setInsHomePhoneNo(String insHomePhoneNo) {
		this.insHomePhoneNo = insHomePhoneNo;
	}
	public String getInsFaxNo() {
		return insFaxNo;
	}
	public void setInsFaxNo(String insFaxNo) {
		this.insFaxNo = insFaxNo;
	}
	public String getInsMobilePhoneNo() {
		return insMobilePhoneNo;
	}
	public void setInsMobilePhoneNo(String insMobilePhoneNo) {
		this.insMobilePhoneNo = insMobilePhoneNo;
	}
	public String getInsWorkNo() {
		return insWorkNo;
	}
	public void setInsWorkNo(String insWorkNo) {
		this.insWorkNo = insWorkNo;
	}
	public String getInsEmail() {
		return insEmail;
	}
	public void setInsEmail(String insEmail) {
		this.insEmail = insEmail;
	}
	
	
	
	public Long getTpaId() {
		return tpaId;
	}
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}
	public String getTpaName() {
		return tpaName;
	}
	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}
	public String getTpaEmail() {
		return tpaEmail;
	}
	public void setTpaEmail(String tpaEmail) {
		this.tpaEmail = tpaEmail;
	}
	public String getTpaAddress() {
		return tpaAddress;
	}
	public void setTpaAddress(String tpaAddress) {
		this.tpaAddress = tpaAddress;
	}
	public String getTpaCity() {
		return tpaCity;
	}
	public void setTpaCity(String tpaCity) {
		this.tpaCity = tpaCity;
	}
	public String getTpaState() {
		return tpaState;
	}
	public void setTpaState(String tpaState) {
		this.tpaState = tpaState;
	}
	public String getTpaZip() {
		return tpaZip;
	}
	public void setTpaZip(String tpaZip) {
		this.tpaZip = tpaZip;
	}
	public String getTpaPhoneNo() {
		return tpaPhoneNo;
	}
	public void setTpaPhoneNo(String tpaPhoneNo) {
		this.tpaPhoneNo = tpaPhoneNo;
	}
	public String getTpaFaxNo() {
		return tpaFaxNo;
	}
	public void setTpaFaxNo(String tpaFaxNo) {
		this.tpaFaxNo = tpaFaxNo;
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
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((address == null) ? 0 : address.hashCode());
		result = prime * result
				+ ((address2 == null) ? 0 : address2.hashCode());
		result = prime
				* result
				+ ((attorneyAddress1 == null) ? 0 : attorneyAddress1.hashCode());
		result = prime
				* result
				+ ((attorneyAddress2 == null) ? 0 : attorneyAddress2.hashCode());
		result = prime
				* result
				+ ((attorneyCTServiceBy == null) ? 0 : attorneyCTServiceBy
						.hashCode());
		result = prime
				* result
				+ ((attorneyCTServiceSentTo == null) ? 0
						: attorneyCTServiceSentTo.hashCode());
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
		result = prime
				* result
				+ ((attorneyServiceBy == null) ? 0 : attorneyServiceBy
						.hashCode());
		result = prime
				* result
				+ ((attorneyServiceSentTo == null) ? 0 : attorneyServiceSentTo
						.hashCode());
		result = prime * result
				+ ((attorneyState == null) ? 0 : attorneyState.hashCode());
		result = prime * result
				+ ((attorneyWorkNo == null) ? 0 : attorneyWorkNo.hashCode());
		result = prime * result
				+ ((attorneyZip == null) ? 0 : attorneyZip.hashCode());
		result = prime * result
				+ ((attorneyZip2 == null) ? 0 : attorneyZip2.hashCode());
		result = prime * result
				+ ((attyClsDate == null) ? 0 : attyClsDate.hashCode());
		result = prime * result
				+ ((attyClsReason == null) ? 0 : attyClsReason.hashCode());
		result = prime * result
				+ ((attyIsClosed == null) ? 0 : attyIsClosed.hashCode());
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
		result = prime * result + ((email == null) ? 0 : email.hashCode());
		result = prime * result
				+ ((empFaxNo == null) ? 0 : empFaxNo.hashCode());
		result = prime * result + ((empFein == null) ? 0 : empFein.hashCode());
		result = prime * result
				+ ((empHomePhoneNo == null) ? 0 : empHomePhoneNo.hashCode());
		result = prime
				* result
				+ ((empMobilePhoneNo == null) ? 0 : empMobilePhoneNo.hashCode());
		result = prime * result
				+ ((empWorkPhoneNo == null) ? 0 : empWorkPhoneNo.hashCode());
		result = prime * result
				+ ((emplServiceBy == null) ? 0 : emplServiceBy.hashCode());
		result = prime
				* result
				+ ((emplServiceSentTo == null) ? 0 : emplServiceSentTo
						.hashCode());
		result = prime * result + ((emplZip == null) ? 0 : emplZip.hashCode());
		result = prime * result
				+ ((emplZip2 == null) ? 0 : emplZip2.hashCode());
		result = prime * result
				+ ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result
				+ ((employerName == null) ? 0 : employerName.hashCode());
		result = prime * result
				+ ((emplrClsDate == null) ? 0 : emplrClsDate.hashCode());
		result = prime * result
				+ ((emplrClsReason == null) ? 0 : emplrClsReason.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((insAddress == null) ? 0 : insAddress.hashCode());
		result = prime * result
				+ ((insAddress2 == null) ? 0 : insAddress2.hashCode());
		result = prime * result
				+ ((insAdjusterName == null) ? 0 : insAdjusterName.hashCode());
		result = prime * result + ((insCity == null) ? 0 : insCity.hashCode());
		result = prime * result
				+ ((insClsDate == null) ? 0 : insClsDate.hashCode());
		result = prime * result
				+ ((insClsReason == null) ? 0 : insClsReason.hashCode());
		result = prime * result
				+ ((insCounty == null) ? 0 : insCounty.hashCode());
		result = prime * result
				+ ((insEmail == null) ? 0 : insEmail.hashCode());
		result = prime * result
				+ ((insFaxNo == null) ? 0 : insFaxNo.hashCode());
		result = prime * result
				+ ((insHomePhoneNo == null) ? 0 : insHomePhoneNo.hashCode());
		result = prime
				* result
				+ ((insMobilePhoneNo == null) ? 0 : insMobilePhoneNo.hashCode());
		result = prime * result
				+ ((insServiceBy == null) ? 0 : insServiceBy.hashCode());
		result = prime * result
				+ ((insState == null) ? 0 : insState.hashCode());
		result = prime * result
				+ ((insWorkNo == null) ? 0 : insWorkNo.hashCode());
		result = prime * result + ((insZip == null) ? 0 : insZip.hashCode());
		result = prime * result + ((insZip2 == null) ? 0 : insZip2.hashCode());
		result = prime * result
				+ ((insIsClosed == null) ? 0 : insIsClosed.hashCode());
		result = prime * result
				+ ((insuranceId == null) ? 0 : insuranceId.hashCode());
		result = prime * result
				+ ((insuranceName == null) ? 0 : insuranceName.hashCode());
		result = prime
				* result
				+ ((insuranceServiceSentTo == null) ? 0
						: insuranceServiceSentTo.hashCode());
		result = prime * result
				+ ((isClosed == null) ? 0 : isClosed.hashCode());
		result = prime * result + ((state == null) ? 0 : state.hashCode());
		result = prime * result
				+ ((stateAttorney == null) ? 0 : stateAttorney.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result
				+ ((tpaAddress == null) ? 0 : tpaAddress.hashCode());
		result = prime * result
				+ ((tpaAddress2 == null) ? 0 : tpaAddress2.hashCode());
		result = prime * result
				+ ((tpaAdjusterName == null) ? 0 : tpaAdjusterName.hashCode());
		result = prime * result + ((tpaCity == null) ? 0 : tpaCity.hashCode());
		result = prime * result
				+ ((tpaClsDate == null) ? 0 : tpaClsDate.hashCode());
		result = prime * result
				+ ((tpaClsReason == null) ? 0 : tpaClsReason.hashCode());
		result = prime * result
				+ ((tpaEmail == null) ? 0 : tpaEmail.hashCode());
		result = prime * result
				+ ((tpaFaxNo == null) ? 0 : tpaFaxNo.hashCode());
		result = prime * result
				+ ((tpaHomePhoneNo == null) ? 0 : tpaHomePhoneNo.hashCode());
		result = prime * result + ((tpaId == null) ? 0 : tpaId.hashCode());
		result = prime * result
				+ ((tpaIsClosed == null) ? 0 : tpaIsClosed.hashCode());
		result = prime
				* result
				+ ((tpaMobilePhoneNo == null) ? 0 : tpaMobilePhoneNo.hashCode());
		result = prime * result + ((tpaName == null) ? 0 : tpaName.hashCode());
		result = prime * result
				+ ((tpaPhoneNo == null) ? 0 : tpaPhoneNo.hashCode());
		result = prime * result
				+ ((tpaServiceBy == null) ? 0 : tpaServiceBy.hashCode());
		result = prime
				* result
				+ ((tpaServiceSentTo == null) ? 0 : tpaServiceSentTo.hashCode());
		result = prime * result
				+ ((tpaState == null) ? 0 : tpaState.hashCode());
		result = prime * result
				+ ((tpaWorkNo == null) ? 0 : tpaWorkNo.hashCode());
		result = prime * result + ((tpaZip == null) ? 0 : tpaZip.hashCode());
		result = prime * result + ((tpaZip2 == null) ? 0 : tpaZip2.hashCode());
		result = prime * result
				+ ((updateBy == null) ? 0 : updateBy.hashCode());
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
		Employer other = (Employer) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (address == null) {
			if (other.address != null)
				return false;
		} else if (!address.equals(other.address))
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
		if (attorneyCTServiceBy == null) {
			if (other.attorneyCTServiceBy != null)
				return false;
		} else if (!attorneyCTServiceBy.equals(other.attorneyCTServiceBy))
			return false;
		if (attorneyCTServiceSentTo == null) {
			if (other.attorneyCTServiceSentTo != null)
				return false;
		} else if (!attorneyCTServiceSentTo
				.equals(other.attorneyCTServiceSentTo))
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
		if (attorneyServiceBy == null) {
			if (other.attorneyServiceBy != null)
				return false;
		} else if (!attorneyServiceBy.equals(other.attorneyServiceBy))
			return false;
		if (attorneyServiceSentTo == null) {
			if (other.attorneyServiceSentTo != null)
				return false;
		} else if (!attorneyServiceSentTo.equals(other.attorneyServiceSentTo))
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
		if (attyClsDate == null) {
			if (other.attyClsDate != null)
				return false;
		} else if (!attyClsDate.equals(other.attyClsDate))
			return false;
		if (attyClsReason == null) {
			if (other.attyClsReason != null)
				return false;
		} else if (!attyClsReason.equals(other.attyClsReason))
			return false;
		if (attyIsClosed == null) {
			if (other.attyIsClosed != null)
				return false;
		} else if (!attyIsClosed.equals(other.attyIsClosed))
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
		if (email == null) {
			if (other.email != null)
				return false;
		} else if (!email.equals(other.email))
			return false;
		if (empFaxNo == null) {
			if (other.empFaxNo != null)
				return false;
		} else if (!empFaxNo.equals(other.empFaxNo))
			return false;
		if (empFein == null) {
			if (other.empFein != null)
				return false;
		} else if (!empFein.equals(other.empFein))
			return false;
		if (empHomePhoneNo == null) {
			if (other.empHomePhoneNo != null)
				return false;
		} else if (!empHomePhoneNo.equals(other.empHomePhoneNo))
			return false;
		if (empMobilePhoneNo == null) {
			if (other.empMobilePhoneNo != null)
				return false;
		} else if (!empMobilePhoneNo.equals(other.empMobilePhoneNo))
			return false;
		if (empWorkPhoneNo == null) {
			if (other.empWorkPhoneNo != null)
				return false;
		} else if (!empWorkPhoneNo.equals(other.empWorkPhoneNo))
			return false;
		if (emplServiceBy == null) {
			if (other.emplServiceBy != null)
				return false;
		} else if (!emplServiceBy.equals(other.emplServiceBy))
			return false;
		if (emplServiceSentTo == null) {
			if (other.emplServiceSentTo != null)
				return false;
		} else if (!emplServiceSentTo.equals(other.emplServiceSentTo))
			return false;
		if (emplZip == null) {
			if (other.emplZip != null)
				return false;
		} else if (!emplZip.equals(other.emplZip))
			return false;
		if (emplZip2 == null) {
			if (other.emplZip2 != null)
				return false;
		} else if (!emplZip2.equals(other.emplZip2))
			return false;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (employerName == null) {
			if (other.employerName != null)
				return false;
		} else if (!employerName.equals(other.employerName))
			return false;
		if (emplrClsDate == null) {
			if (other.emplrClsDate != null)
				return false;
		} else if (!emplrClsDate.equals(other.emplrClsDate))
			return false;
		if (emplrClsReason == null) {
			if (other.emplrClsReason != null)
				return false;
		} else if (!emplrClsReason.equals(other.emplrClsReason))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (insAddress == null) {
			if (other.insAddress != null)
				return false;
		} else if (!insAddress.equals(other.insAddress))
			return false;
		if (insAddress2 == null) {
			if (other.insAddress2 != null)
				return false;
		} else if (!insAddress2.equals(other.insAddress2))
			return false;
		if (insAdjusterName == null) {
			if (other.insAdjusterName != null)
				return false;
		} else if (!insAdjusterName.equals(other.insAdjusterName))
			return false;
		if (insCity == null) {
			if (other.insCity != null)
				return false;
		} else if (!insCity.equals(other.insCity))
			return false;
		if (insClsDate == null) {
			if (other.insClsDate != null)
				return false;
		} else if (!insClsDate.equals(other.insClsDate))
			return false;
		if (insClsReason == null) {
			if (other.insClsReason != null)
				return false;
		} else if (!insClsReason.equals(other.insClsReason))
			return false;
		if (insCounty == null) {
			if (other.insCounty != null)
				return false;
		} else if (!insCounty.equals(other.insCounty))
			return false;
		if (insEmail == null) {
			if (other.insEmail != null)
				return false;
		} else if (!insEmail.equals(other.insEmail))
			return false;
		if (insFaxNo == null) {
			if (other.insFaxNo != null)
				return false;
		} else if (!insFaxNo.equals(other.insFaxNo))
			return false;
		if (insHomePhoneNo == null) {
			if (other.insHomePhoneNo != null)
				return false;
		} else if (!insHomePhoneNo.equals(other.insHomePhoneNo))
			return false;
		if (insMobilePhoneNo == null) {
			if (other.insMobilePhoneNo != null)
				return false;
		} else if (!insMobilePhoneNo.equals(other.insMobilePhoneNo))
			return false;
		if (insServiceBy == null) {
			if (other.insServiceBy != null)
				return false;
		} else if (!insServiceBy.equals(other.insServiceBy))
			return false;
		if (insState == null) {
			if (other.insState != null)
				return false;
		} else if (!insState.equals(other.insState))
			return false;
		if (insWorkNo == null) {
			if (other.insWorkNo != null)
				return false;
		} else if (!insWorkNo.equals(other.insWorkNo))
			return false;
		if (insZip == null) {
			if (other.insZip != null)
				return false;
		} else if (!insZip.equals(other.insZip))
			return false;
		if (insZip2 == null) {
			if (other.insZip2 != null)
				return false;
		} else if (!insZip2.equals(other.insZip2))
			return false;
		if (insIsClosed == null) {
			if (other.insIsClosed != null)
				return false;
		} else if (!insIsClosed.equals(other.insIsClosed))
			return false;
		if (insuranceId == null) {
			if (other.insuranceId != null)
				return false;
		} else if (!insuranceId.equals(other.insuranceId))
			return false;
		if (insuranceName == null) {
			if (other.insuranceName != null)
				return false;
		} else if (!insuranceName.equals(other.insuranceName))
			return false;
		if (insuranceServiceSentTo == null) {
			if (other.insuranceServiceSentTo != null)
				return false;
		} else if (!insuranceServiceSentTo.equals(other.insuranceServiceSentTo))
			return false;
		if (isClosed == null) {
			if (other.isClosed != null)
				return false;
		} else if (!isClosed.equals(other.isClosed))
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
		if (tpaAddress == null) {
			if (other.tpaAddress != null)
				return false;
		} else if (!tpaAddress.equals(other.tpaAddress))
			return false;
		if (tpaAddress2 == null) {
			if (other.tpaAddress2 != null)
				return false;
		} else if (!tpaAddress2.equals(other.tpaAddress2))
			return false;
		if (tpaAdjusterName == null) {
			if (other.tpaAdjusterName != null)
				return false;
		} else if (!tpaAdjusterName.equals(other.tpaAdjusterName))
			return false;
		if (tpaCity == null) {
			if (other.tpaCity != null)
				return false;
		} else if (!tpaCity.equals(other.tpaCity))
			return false;
		if (tpaClsDate == null) {
			if (other.tpaClsDate != null)
				return false;
		} else if (!tpaClsDate.equals(other.tpaClsDate))
			return false;
		if (tpaClsReason == null) {
			if (other.tpaClsReason != null)
				return false;
		} else if (!tpaClsReason.equals(other.tpaClsReason))
			return false;
		if (tpaEmail == null) {
			if (other.tpaEmail != null)
				return false;
		} else if (!tpaEmail.equals(other.tpaEmail))
			return false;
		if (tpaFaxNo == null) {
			if (other.tpaFaxNo != null)
				return false;
		} else if (!tpaFaxNo.equals(other.tpaFaxNo))
			return false;
		if (tpaHomePhoneNo == null) {
			if (other.tpaHomePhoneNo != null)
				return false;
		} else if (!tpaHomePhoneNo.equals(other.tpaHomePhoneNo))
			return false;
		if (tpaId == null) {
			if (other.tpaId != null)
				return false;
		} else if (!tpaId.equals(other.tpaId))
			return false;
		if (tpaIsClosed == null) {
			if (other.tpaIsClosed != null)
				return false;
		} else if (!tpaIsClosed.equals(other.tpaIsClosed))
			return false;
		if (tpaMobilePhoneNo == null) {
			if (other.tpaMobilePhoneNo != null)
				return false;
		} else if (!tpaMobilePhoneNo.equals(other.tpaMobilePhoneNo))
			return false;
		if (tpaName == null) {
			if (other.tpaName != null)
				return false;
		} else if (!tpaName.equals(other.tpaName))
			return false;
		if (tpaPhoneNo == null) {
			if (other.tpaPhoneNo != null)
				return false;
		} else if (!tpaPhoneNo.equals(other.tpaPhoneNo))
			return false;
		if (tpaServiceBy == null) {
			if (other.tpaServiceBy != null)
				return false;
		} else if (!tpaServiceBy.equals(other.tpaServiceBy))
			return false;
		if (tpaServiceSentTo == null) {
			if (other.tpaServiceSentTo != null)
				return false;
		} else if (!tpaServiceSentTo.equals(other.tpaServiceSentTo))
			return false;
		if (tpaState == null) {
			if (other.tpaState != null)
				return false;
		} else if (!tpaState.equals(other.tpaState))
			return false;
		if (tpaWorkNo == null) {
			if (other.tpaWorkNo != null)
				return false;
		} else if (!tpaWorkNo.equals(other.tpaWorkNo))
			return false;
		if (tpaZip == null) {
			if (other.tpaZip != null)
				return false;
		} else if (!tpaZip.equals(other.tpaZip))
			return false;
		if (tpaZip2 == null) {
			if (other.tpaZip2 != null)
				return false;
		} else if (!tpaZip2.equals(other.tpaZip2))
			return false;
		if (updateBy == null) {
			if (other.updateBy != null)
				return false;
		} else if (!updateBy.equals(other.updateBy))
			return false;
		return true;
	}
	@Override
	public String toString() {
		return "Employer [employerId=" + employerId + ", employerName="
				+ employerName + ", address=" + address + ", address2="
				+ address2 + ", city=" + city + ", county=" + county
				+ ", state=" + state + ", emplZip=" + emplZip + ", emplZip2="
				+ emplZip2 + ", empHomePhoneNo=" + empHomePhoneNo
				+ ", empFaxNo=" + empFaxNo + ", empMobilePhoneNo="
				+ empMobilePhoneNo + ", empWorkPhoneNo=" + empWorkPhoneNo
				+ ", email=" + email + ", empFein=" + empFein
				+ ", emplServiceBy=" + emplServiceBy + ", emplServiceSentTo="
				+ emplServiceSentTo + ", isClosed=" + isClosed
				+ ", emplrClsDate=" + emplrClsDate + ", emplrClsReason="
				+ emplrClsReason + ", attorneyId=" + attorneyId
				+ ", attorneyName=" + attorneyName + ", attorneyEmail="
				+ attorneyEmail + ", bpr=" + bpr + ", attorneyHomePhoneNo="
				+ attorneyHomePhoneNo + ", attorneyFaxNo=" + attorneyFaxNo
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
				+ ", stateAttorney=" + stateAttorney + ", attorneyServiceBy="
				+ attorneyServiceBy + ", attorneyCTServiceBy="
				+ attorneyCTServiceBy + ", attorneyServiceSentTo="
				+ attorneyServiceSentTo + ", attorneyCTServiceSentTo="
				+ attorneyCTServiceSentTo + ", attyIsClosed=" + attyIsClosed
				+ ", attyClsDate=" + attyClsDate + ", attyClsReason="
				+ attyClsReason + ", insuranceId=" + insuranceId
				+ ", insuranceName=" + insuranceName + ", insAdjusterName="
				+ insAdjusterName + ", insAddress=" + insAddress
				+ ", insAddress2=" + insAddress2 + ", insCity=" + insCity
				+ ", insState=" + insState + ", insZip=" + insZip
				+ ", insZip2=" + insZip2 + ", insCounty=" + insCounty
				+ ", insHomePhoneNo=" + insHomePhoneNo + ", insFaxNo="
				+ insFaxNo + ", insMobilePhoneNo=" + insMobilePhoneNo
				+ ", insWorkNo=" + insWorkNo + ", insEmail=" + insEmail
				+ ", insServiceBy=" + insServiceBy
				+ ", insuranceServiceSentTo=" + insuranceServiceSentTo
				+ ", insIsClosed=" + insIsClosed + ", insClsDate=" + insClsDate
				+ ", insClsReason=" + insClsReason + ", tpaId=" + tpaId
				+ ", tpaName=" + tpaName + ", tpaAdjusterName="
				+ tpaAdjusterName + ", tpaEmail=" + tpaEmail + ", tpaAddress="
				+ tpaAddress + ", tpaAddress2=" + tpaAddress2 + ", tpaCity="
				+ tpaCity + ", tpaState=" + tpaState + ", tpaZip=" + tpaZip
				+ ", tpaZip2=" + tpaZip2 + ", tpaPhoneNo=" + tpaPhoneNo
				+ ", tpaFaxNo=" + tpaFaxNo + ", tpaHomePhoneNo="
				+ tpaHomePhoneNo + ", tpaMobilePhoneNo=" + tpaMobilePhoneNo
				+ ", tpaWorkNo=" + tpaWorkNo + ", tpaServiceBy=" + tpaServiceBy
				+ ", tpaServiceSentTo=" + tpaServiceSentTo + ", tpaIsClosed="
				+ tpaIsClosed + ", tpaClsDate=" + tpaClsDate
				+ ", tpaClsReason=" + tpaClsReason + ", createBy=" + createBy
				+ ", updateBy=" + updateBy + ", action=" + action + ", error="
				+ error + ", success=" + success + "]";
	}
	
	
}
