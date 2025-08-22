/**
 * 
 */
package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.tn.gov.model.coverage.CarrierAddress;
import com.tn.gov.model.coverage.TPAMasterAddress;

/**
 * @author cg10947
 *
 */
public class CourtOrder implements Serializable {

	private static final long serialVersionUID = -1369031414570332070L;

	private Long claimTranNumber;
	private Long stateFileNumber;
	private Integer stateFileYear;
	private Date dateOfInjury;
	private Date dob;
	private String employeeFirstName;
	private String employeeMiddleInitital;
	private String employeeLastName;
	private Long employeeSsn;
	private String emprFein;
	private String carrFein;
	private String tpaFein;
	private Long emprId;
	private Long carrierId;
	private Long tpaId;
	private Long emprAddrId;
	private Long carrAddressId;
	private Long tpaAddressId;
	private String claimSrc;
	private String comment;
	private Long claimantId;
	private String injuryComment;
	private String clmntFirstName;
	private String clmntMiddleInit;
	private String clmntLastName;
	private String emprName;
	private String carrName;
	private String tpaName;
	private Long attyId;
	private Long attyType;
	private String attyLicNo;
	private String attyAddress1;
	private String attyAddress2;
	private String attyCity;
	private String attyStateCode;
	private Integer attyZip1;
	private Integer attyZip2;
	private Long county;
	private Long courtOrderId;
	private String docketNumber;
	private Date dateOfDismissal;
	private Integer dismissalType;
	private Date dateOfCourtOrder;
	private Date stReceiveDate;
	private Long permTotDisable;
	private Long conclusionType;
	private Long formTranNumber;
	private List<TPAMasterAddress> tpaAddressList = new ArrayList<TPAMasterAddress>();
	private List<EmployerAddress> emprAddressList = new ArrayList<EmployerAddress>();
	private List<CarrierAddress> carrierAddressList = new ArrayList<CarrierAddress>();
	private String userId;
	private Date createdDate;
	private String lastUpdatedBy;
	private Date lastUpdatedDate;

	private String error;
	private Boolean success;
	private String action;
	private String securityId;

	
	
	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	/**
	 * @return the claimTranNumber
	 */
	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	/**
	 * @param claimTranNumber the claimTranNumber to set
	 */
	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	/**
	 * @return the stateFileNumber
	 */
	public Long getStateFileNumber() {
		return stateFileNumber;
	}

	/**
	 * @param stateFileNumber the stateFileNumber to set
	 */
	public void setStateFileNumber(Long stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}

	/**
	 * @return the stateFileYear
	 */
	public Integer getStateFileYear() {
		return stateFileYear;
	}

	/**
	 * @param stateFileYear the stateFileYear to set
	 */
	public void setStateFileYear(Integer stateFileYear) {
		this.stateFileYear = stateFileYear;
	}

	/**
	 * @return the dateOfInjury
	 */
	public Date getDateOfInjury() {
		return dateOfInjury;
	}

	/**
	 * @param dateOfInjury the dateOfInjury to set
	 */
	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}

	/**
	 * @return the employeeFirstName
	 */
	public String getEmployeeFirstName() {
		return employeeFirstName;
	}

	/**
	 * @param employeeFirstName the employeeFirstName to set
	 */
	public void setEmployeeFirstName(String employeeFirstName) {
		this.employeeFirstName = employeeFirstName;
	}

	/**
	 * @return the employeeMiddleInitital
	 */
	public String getEmployeeMiddleInitital() {
		return employeeMiddleInitital;
	}

	/**
	 * @param employeeMiddleInitital the employeeMiddleInitital to set
	 */
	public void setEmployeeMiddleInitital(String employeeMiddleInitital) {
		this.employeeMiddleInitital = employeeMiddleInitital;
	}

	/**
	 * @return the employeeLastName
	 */
	public String getEmployeeLastName() {
		return employeeLastName;
	}

	/**
	 * @param employeeLastName the employeeLastName to set
	 */
	public void setEmployeeLastName(String employeeLastName) {
		this.employeeLastName = employeeLastName;
	}

	/**
	 * @return the employeeSsn
	 */
	public Long getEmployeeSsn() {
		return employeeSsn;
	}

	/**
	 * @param employeeSsn the employeeSsn to set
	 */
	public void setEmployeeSsn(Long employeeSsn) {
		this.employeeSsn = employeeSsn;
	}

	/**
	 * @return the emprFein
	 */
	public String getEmprFein() {
		return emprFein;
	}

	/**
	 * @param emprFein the emprFein to set
	 */
	public void setEmprFein(String emprFein) {
		this.emprFein = emprFein;
	}

	/**
	 * @return the carrFein
	 */
	public String getCarrFein() {
		return carrFein;
	}

	/**
	 * @param carrFein the carrFein to set
	 */
	public void setCarrFein(String carrFein) {
		this.carrFein = carrFein;
	}

	/**
	 * @return the tpaFein
	 */
	public String getTpaFein() {
		return tpaFein;
	}

	/**
	 * @param tpaFein the tpaFein to set
	 */
	public void setTpaFein(String tpaFein) {
		this.tpaFein = tpaFein;
	}

	/**
	 * @return the emprId
	 */
	public Long getEmprId() {
		return emprId;
	}

	/**
	 * @param emprId the emprId to set
	 */
	public void setEmprId(Long emprId) {
		this.emprId = emprId;
	}

	/**
	 * @return the carrierId
	 */
	public Long getCarrierId() {
		return carrierId;
	}

	/**
	 * @param carrierId the carrierId to set
	 */
	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	/**
	 * @return the tpaId
	 */
	public Long getTpaId() {
		return tpaId;
	}

	/**
	 * @param tpaId the tpaId to set
	 */
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}

	/**
	 * @return the emprAddrId
	 */
	public Long getEmprAddrId() {
		return emprAddrId;
	}

	/**
	 * @param emprAddrId the emprAddrId to set
	 */
	public void setEmprAddrId(Long emprAddrId) {
		this.emprAddrId = emprAddrId;
	}

	/**
	 * @return the carrAddressId
	 */
	public Long getCarrAddressId() {
		return carrAddressId;
	}

	/**
	 * @param carrAddressId the carrAddressId to set
	 */
	public void setCarrAddressId(Long carrAddressId) {
		this.carrAddressId = carrAddressId;
	}

	/**
	 * @return the tpaAddressId
	 */
	public Long getTpaAddressId() {
		return tpaAddressId;
	}

	/**
	 * @param tpaAddressId the tpaAddressId to set
	 */
	public void setTpaAddressId(Long tpaAddressId) {
		this.tpaAddressId = tpaAddressId;
	}

	/**
	 * @return the claimSrc
	 */
	public String getClaimSrc() {
		return claimSrc;
	}

	/**
	 * @param claimSrc the claimSrc to set
	 */
	public void setClaimSrc(String claimSrc) {
		this.claimSrc = claimSrc;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param comment the comment to set
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}

	/**
	 * @return the claimantId
	 */
	public Long getClaimantId() {
		return claimantId;
	}

	/**
	 * @param claimantId the claimantId to set
	 */
	public void setClaimantId(Long claimantId) {
		this.claimantId = claimantId;
	}

	/**
	 * @return the injuryComment
	 */
	public String getInjuryComment() {
		return injuryComment;
	}

	/**
	 * @param injuryComment the injuryComment to set
	 */
	public void setInjuryComment(String injuryComment) {
		this.injuryComment = injuryComment;
	}

	/**
	 * @return the clmntFirstName
	 */
	public String getClmntFirstName() {
		return clmntFirstName;
	}

	/**
	 * @param clmntFirstName the clmntFirstName to set
	 */
	public void setClmntFirstName(String clmntFirstName) {
		this.clmntFirstName = clmntFirstName;
	}

	/**
	 * @return the clmntMiddleInit
	 */
	public String getClmntMiddleInit() {
		return clmntMiddleInit;
	}

	/**
	 * @param clmntMiddleInit the clmntMiddleInit to set
	 */
	public void setClmntMiddleInit(String clmntMiddleInit) {
		this.clmntMiddleInit = clmntMiddleInit;
	}

	/**
	 * @return the clmntLastName
	 */
	public String getClmntLastName() {
		return clmntLastName;
	}

	/**
	 * @param clmntLastName the clmntLastName to set
	 */
	public void setClmntLastName(String clmntLastName) {
		this.clmntLastName = clmntLastName;
	}

	/**
	 * @return the emprName
	 */
	public String getEmprName() {
		return emprName;
	}

	/**
	 * @param emprName the emprName to set
	 */
	public void setEmprName(String emprName) {
		this.emprName = emprName;
	}

	/**
	 * @return the carrName
	 */
	public String getCarrName() {
		return carrName;
	}

	/**
	 * @param carrName the carrName to set
	 */
	public void setCarrName(String carrName) {
		this.carrName = carrName;
	}

	/**
	 * @return the tpaName
	 */
	public String getTpaName() {
		return tpaName;
	}

	/**
	 * @param tpaName the tpaName to set
	 */
	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}

	/**
	 * @return the attyId
	 */
	public Long getAttyId() {
		return attyId;
	}

	/**
	 * @param attyId the attyId to set
	 */
	public void setAttyId(Long attyId) {
		this.attyId = attyId;
	}

	/**
	 * @return the attyType
	 */
	public Long getAttyType() {
		return attyType;
	}

	/**
	 * @param attyType the attyType to set
	 */
	public void setAttyType(Long attyType) {
		this.attyType = attyType;
	}

	/**
	 * @return the attyLicNo
	 */
	public String getAttyLicNo() {
		return attyLicNo;
	}

	/**
	 * @param attyLicNo the attyLicNo to set
	 */
	public void setAttyLicNo(String attyLicNo) {
		this.attyLicNo = attyLicNo;
	}

	/**
	 * @return the attyAddress1
	 */
	public String getAttyAddress1() {
		return attyAddress1;
	}

	/**
	 * @param attyAddress1 the attyAddress1 to set
	 */
	public void setAttyAddress1(String attyAddress1) {
		this.attyAddress1 = attyAddress1;
	}

	/**
	 * @return the attyAddress2
	 */
	public String getAttyAddress2() {
		return attyAddress2;
	}

	/**
	 * @param attyAddress2 the attyAddress2 to set
	 */
	public void setAttyAddress2(String attyAddress2) {
		this.attyAddress2 = attyAddress2;
	}

	/**
	 * @return the attyCity
	 */
	public String getAttyCity() {
		return attyCity;
	}

	/**
	 * @param attyCity the attyCity to set
	 */
	public void setAttyCity(String attyCity) {
		this.attyCity = attyCity;
	}

	/**
	 * @return the attyStateCode
	 */
	public String getAttyStateCode() {
		return attyStateCode;
	}

	/**
	 * @param attyStateCode the attyStateCode to set
	 */
	public void setAttyStateCode(String attyStateCode) {
		this.attyStateCode = attyStateCode;
	}

	/**
	 * @return the attyZip1
	 */
	public Integer getAttyZip1() {
		return attyZip1;
	}

	/**
	 * @param attyZip1 the attyZip1 to set
	 */
	public void setAttyZip1(Integer attyZip1) {
		this.attyZip1 = attyZip1;
	}

	/**
	 * @return the attyZip2
	 */
	public Integer getAttyZip2() {
		return attyZip2;
	}

	/**
	 * @param attyZip2 the attyZip2 to set
	 */
	public void setAttyZip2(Integer attyZip2) {
		this.attyZip2 = attyZip2;
	}

	/**
	 * @return the county
	 */
	public Long getCounty() {
		return county;
	}

	/**
	 * @param county the county to set
	 */
	public void setCounty(Long county) {
		this.county = county;
	}

	/**
	 * @return the courtOrderId
	 */
	public Long getCourtOrderId() {
		return courtOrderId;
	}

	/**
	 * @param courtOrderId the courtOrderId to set
	 */
	public void setCourtOrderId(Long courtOrderId) {
		this.courtOrderId = courtOrderId;
	}

	/**
	 * @return the docketNumber
	 */
	public String getDocketNumber() {
		return docketNumber;
	}

	/**
	 * @param docketNumber the docketNumber to set
	 */
	public void setDocketNumber(String docketNumber) {
		this.docketNumber = docketNumber;
	}

	/**
	 * @return the dateOfDismissal
	 */
	public Date getDateOfDismissal() {
		return dateOfDismissal;
	}

	/**
	 * @param dateOfDismissal the dateOfDismissal to set
	 */
	public void setDateOfDismissal(Date dateOfDismissal) {
		this.dateOfDismissal = dateOfDismissal;
	}

	/**
	 * @return the dismissalType
	 */
	public Integer getDismissalType() {
		return dismissalType;
	}

	/**
	 * @param dismissalType the dismissalType to set
	 */
	public void setDismissalType(Integer dismissalType) {
		this.dismissalType = dismissalType;
	}

	/**
	 * @return the dateOfCourtOrder
	 */
	public Date getDateOfCourtOrder() {
		return dateOfCourtOrder;
	}

	/**
	 * @param dateOfCourtOrder the dateOfCourtOrder to set
	 */
	public void setDateOfCourtOrder(Date dateOfCourtOrder) {
		this.dateOfCourtOrder = dateOfCourtOrder;
	}

	/**
	 * @return the stReceiveDate
	 */
	public Date getStReceiveDate() {
		return stReceiveDate;
	}

	/**
	 * @param stReceiveDate the stReceiveDate to set
	 */
	public void setStReceiveDate(Date stReceiveDate) {
		this.stReceiveDate = stReceiveDate;
	}

	/**
	 * @return the permTotDisable
	 */
	public Long getPermTotDisable() {
		return permTotDisable;
	}

	/**
	 * @param permTotDisable the permTotDisable to set
	 */
	public void setPermTotDisable(Long permTotDisable) {
		this.permTotDisable = permTotDisable;
	}

	/**
	 * @return the conclusionType
	 */
	public Long getConclusionType() {
		return conclusionType;
	}

	/**
	 * @param conclusionType the conclusionType to set
	 */
	public void setConclusionType(Long conclusionType) {
		this.conclusionType = conclusionType;
	}

	/**
	 * @return the formTranNumber
	 */
	public Long getFormTranNumber() {
		return formTranNumber;
	}

	/**
	 * @param formTranNumber the formTranNumber to set
	 */
	public void setFormTranNumber(Long formTranNumber) {
		this.formTranNumber = formTranNumber;
	}

	/**
	 * @return the tpaAddressList
	 */
	public List<TPAMasterAddress> getTpaAddressList() {
		return tpaAddressList;
	}

	/**
	 * @param tpaAddressList the tpaAddressList to set
	 */
	public void setTpaAddressList(List<TPAMasterAddress> tpaAddressList) {
		this.tpaAddressList = tpaAddressList;
	}

	/**
	 * @return the emprAddressList
	 */
	public List<EmployerAddress> getEmprAddressList() {
		return emprAddressList;
	}

	/**
	 * @param emprAddressList the emprAddressList to set
	 */
	public void setEmprAddressList(List<EmployerAddress> emprAddressList) {
		this.emprAddressList = emprAddressList;
	}

	/**
	 * @return the carrierAddressList
	 */
	public List<CarrierAddress> getCarrierAddressList() {
		return carrierAddressList;
	}

	/**
	 * @param carrierAddressList the carrierAddressList to set
	 */
	public void setCarrierAddressList(List<CarrierAddress> carrierAddressList) {
		this.carrierAddressList = carrierAddressList;
	}

	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * @return the createdDate
	 */
	public Date getCreatedDate() {
		return createdDate;
	}

	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	/**
	 * @return the lastUpdatedDate
	 */
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	/**
	 * @param lastUpdatedDate the lastUpdatedDate to set
	 */
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	/**
	 * @return the error
	 */
	public String getError() {
		return error;
	}

	/**
	 * @param error the error to set
	 */
	public void setError(String error) {
		this.error = error;
	}

	/**
	 * @return the success
	 */
	public Boolean getSuccess() {
		return success;
	}

	/**
	 * @param success the success to set
	 */
	public void setSuccess(Boolean success) {
		this.success = success;
	}

	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}
	
	

	public String getSecurityId() {
		return securityId;
	}

	public void setSecurityId(String securityId) {
		this.securityId = securityId;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "CourtOrder [claimTranNumber=" + claimTranNumber + ", stateFileNumber=" + stateFileNumber
				+ ", stateFileYear=" + stateFileYear + ", dateOfInjury=" + dateOfInjury + ", employeeFirstName="
				+ employeeFirstName + ", employeeMiddleInitital=" + employeeMiddleInitital + ", employeeLastName="
				+ employeeLastName + ", employeeSsn=" + employeeSsn + ", emprFein=" + emprFein + ", carrFein="
				+ carrFein + ", tpaFein=" + tpaFein + ", emprId=" + emprId + ", carrierId=" + carrierId + ", tpaId="
				+ tpaId + ", emprAddrId=" + emprAddrId + ", carrAddressId=" + carrAddressId + ", tpaAddressId="
				+ tpaAddressId + ", claimSrc=" + claimSrc + ", comment=" + comment + ", claimantId=" + claimantId
				+ ", injuryComment=" + injuryComment + ", clmntFirstName=" + clmntFirstName + ", clmntMiddleInit="
				+ clmntMiddleInit + ", clmntLastName=" + clmntLastName + ", emprName=" + emprName + ", carrName="
				+ carrName + ", tpaName=" + tpaName + ", attyId=" + attyId + ", attyType=" + attyType + ", attyLicNo="
				+ attyLicNo + ", attyAddress1=" + attyAddress1 + ", attyAddress2=" + attyAddress2 + ", attyCity="
				+ attyCity + ", attyStateCode=" + attyStateCode + ", attyZip1=" + attyZip1 + ", attyZip2=" + attyZip2
				+ ", county=" + county + ", courtOrderId=" + courtOrderId + ", docketNumber=" + docketNumber
				+ ", dateOfDismissal=" + dateOfDismissal + ", dismissalType=" + dismissalType + ", dateOfCourtOrder="
				+ dateOfCourtOrder + ", stReceiveDate=" + stReceiveDate + ", permTotDisable=" + permTotDisable
				+ ", conclusionType=" + conclusionType + ", formTranNumber=" + formTranNumber + ", tpaAddressList="
				+ tpaAddressList + ", emprAddressList=" + emprAddressList + ", carrierAddressList=" + carrierAddressList
				+ ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", error=" + error + ", success=" + success + ", action="
				+ action + "]";
	}

}
