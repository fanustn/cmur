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
public class NoticeOfLawsuit implements Serializable{
	
	private static final long serialVersionUID = -3967999986749735378L;
	private Long claimTranNumber;
	private Long stateFileNumber;
	private Integer stateFileYear;
	private Date dateOfInjury;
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
	private Long claimantId;
	private String claimantSsn;
	private String emprName;
	private String carrName;
	private String tpaName;
	private String clmntFirstName;
	private String clmntMiddleInit;
	private String clmntLastName;
	private String clmntAddr1;
	private String clmntAddr2;
	private String clmntCity;
	private String clmntCounty;
	private String clmntStateCode;	
	private Long clmntZip1;
	private Long clmntZip2;	
	private String claimSrc;	
	private Long attyId;
	private Long attyFirmId;
	private Long sifAttyId;
	private String attyLicNo;
	private String sifAttyLicNo;
	private String attyName;
	private String attyAddress1;
	private String attyAddress2;
	private String attyCity;
	private String attyStateCode;
	private Integer attyZip1;
	private Integer attyZip2;
	private String sifAttyName;
	private String sifAttyAddress1;
	private String sifAttyAddress2;
	private String sifAttyCity;
	private String sifAttyStateCode;
	private Integer sifAttyZip1;
	private Integer sifAttyZip2;
	private String petitioner;
	private String mttrDspt;
	private Date lawSuitFileDate;
	private Long courtId;
	private String docketNumber;	
	private Date dateSecInjurySMNSReceived;
	private Integer complnDocsRcvd;	
	private Date c28Date;
	private Long lawsuitId;
	private Long lawsuitCounty;
	private List<TPAMasterAddress> tpaAddressList = new ArrayList<TPAMasterAddress>();
	private List<EmployerAddress> emprAddressList = new ArrayList<EmployerAddress>();
	private List<CarrierAddress> carrierAddressList = new ArrayList<CarrierAddress>();
	private Date dateSMNSFileCt;
	private String sourceFrom;
	private Date disableDate;
	private Date stRcvDt;
	private Long formTranNumber;
	private String formType;
	private String insurerClaimNumber;
	private String userId;
	private Date createdDate;
	private String lastUpdatedBy;
	private Date lastUpdatedDate;
	private String error;
	private Boolean success;
	private String action;
	private String securityId;
	public String getSecurityId() {
		return securityId;
	}
	public void setSecurityId(String securityId) {
		this.securityId = securityId;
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
	 * @return the claimantSsn
	 */
	public String getClaimantSsn() {
		return claimantSsn;
	}
	/**
	 * @param claimantSsn the claimantSsn to set
	 */
	public void setClaimantSsn(String claimantSsn) {
		this.claimantSsn = claimantSsn;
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
	 * @return the clmntAddr1
	 */
	public String getClmntAddr1() {
		return clmntAddr1;
	}
	/**
	 * @param clmntAddr1 the clmntAddr1 to set
	 */
	public void setClmntAddr1(String clmntAddr1) {
		this.clmntAddr1 = clmntAddr1;
	}
	/**
	 * @return the clmntAddr2
	 */
	public String getClmntAddr2() {
		return clmntAddr2;
	}
	/**
	 * @param clmntAddr2 the clmntAddr2 to set
	 */
	public void setClmntAddr2(String clmntAddr2) {
		this.clmntAddr2 = clmntAddr2;
	}
	/**
	 * @return the clmntCity
	 */
	public String getClmntCity() {
		return clmntCity;
	}
	/**
	 * @param clmntCity the clmntCity to set
	 */
	public void setClmntCity(String clmntCity) {
		this.clmntCity = clmntCity;
	}
	/**
	 * @return the clmntCounty
	 */
	public String getClmntCounty() {
		return clmntCounty;
	}
	/**
	 * @param clmntCounty the clmntCounty to set
	 */
	public void setClmntCounty(String clmntCounty) {
		this.clmntCounty = clmntCounty;
	}
	/**
	 * @return the clmntStateCode
	 */
	public String getClmntStateCode() {
		return clmntStateCode;
	}
	/**
	 * @param clmntStateCode the clmntStateCode to set
	 */
	public void setClmntStateCode(String clmntStateCode) {
		this.clmntStateCode = clmntStateCode;
	}
	/**
	 * @return the clmntZip1
	 */
	public Long getClmntZip1() {
		return clmntZip1;
	}
	/**
	 * @param clmntZip1 the clmntZip1 to set
	 */
	public void setClmntZip1(Long clmntZip1) {
		this.clmntZip1 = clmntZip1;
	}
	/**
	 * @return the clmntZip2
	 */
	public Long getClmntZip2() {
		return clmntZip2;
	}
	/**
	 * @param clmntZip2 the clmntZip2 to set
	 */
	public void setClmntZip2(Long clmntZip2) {
		this.clmntZip2 = clmntZip2;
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
	 * @return the attyFirmId
	 */
	public Long getAttyFirmId() {
		return attyFirmId;
	}
	/**
	 * @param attyFirmId the attyFirmId to set
	 */
	public void setAttyFirmId(Long attyFirmId) {
		this.attyFirmId = attyFirmId;
	}
	/**
	 * @return the sifAttyId
	 */
	public Long getSifAttyId() {
		return sifAttyId;
	}
	/**
	 * @param sifAttyId the sifAttyId to set
	 */
	public void setSifAttyId(Long sifAttyId) {
		this.sifAttyId = sifAttyId;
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
	 * @return the sifAttyLicNo
	 */
	public String getSifAttyLicNo() {
		return sifAttyLicNo;
	}
	/**
	 * @param sifAttyLicNo the sifAttyLicNo to set
	 */
	public void setSifAttyLicNo(String sifAttyLicNo) {
		this.sifAttyLicNo = sifAttyLicNo;
	}
	public String getAttyName() {
		return attyName;
	}
	public void setAttyName(String attyName) {
		this.attyName = attyName;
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
	public String getSifAttyName() {
		return sifAttyName;
	}
	public void setSifAttyName(String sifAttyName) {
		this.sifAttyName = sifAttyName;
	}
	/**
	 * @return the sifAttyAddress1
	 */
	public String getSifAttyAddress1() {
		return sifAttyAddress1;
	}
	/**
	 * @param sifAttyAddress1 the sifAttyAddress1 to set
	 */
	public void setSifAttyAddress1(String sifAttyAddress1) {
		this.sifAttyAddress1 = sifAttyAddress1;
	}
	/**
	 * @return the sifAttyAddress2
	 */
	public String getSifAttyAddress2() {
		return sifAttyAddress2;
	}
	/**
	 * @param sifAttyAddress2 the sifAttyAddress2 to set
	 */
	public void setSifAttyAddress2(String sifAttyAddress2) {
		this.sifAttyAddress2 = sifAttyAddress2;
	}
	/**
	 * @return the sifAttyCity
	 */
	public String getSifAttyCity() {
		return sifAttyCity;
	}
	/**
	 * @param sifAttyCity the sifAttyCity to set
	 */
	public void setSifAttyCity(String sifAttyCity) {
		this.sifAttyCity = sifAttyCity;
	}
	/**
	 * @return the sifAttyStateCode
	 */
	public String getSifAttyStateCode() {
		return sifAttyStateCode;
	}
	/**
	 * @param sifAttyStateCode the sifAttyStateCode to set
	 */
	public void setSifAttyStateCode(String sifAttyStateCode) {
		this.sifAttyStateCode = sifAttyStateCode;
	}
	/**
	 * @return the sifAttyZip1
	 */
	public Integer getSifAttyZip1() {
		return sifAttyZip1;
	}
	/**
	 * @param sifAttyZip1 the sifAttyZip1 to set
	 */
	public void setSifAttyZip1(Integer sifAttyZip1) {
		this.sifAttyZip1 = sifAttyZip1;
	}
	/**
	 * @return the sifAttyZip2
	 */
	public Integer getSifAttyZip2() {
		return sifAttyZip2;
	}
	/**
	 * @param sifAttyZip2 the sifAttyZip2 to set
	 */
	public void setSifAttyZip2(Integer sifAttyZip2) {
		this.sifAttyZip2 = sifAttyZip2;
	}
	/**
	 * @return the petitioner
	 */
	public String getPetitioner() {
		return petitioner;
	}
	/**
	 * @param petitioner the petitioner to set
	 */
	public void setPetitioner(String petitioner) {
		this.petitioner = petitioner;
	}
	/**
	 * @return the mttrDspt
	 */
	public String getMttrDspt() {
		return mttrDspt;
	}
	/**
	 * @param mttrDspt the mttrDspt to set
	 */
	public void setMttrDspt(String mttrDspt) {
		this.mttrDspt = mttrDspt;
	}
	/**
	 * @return the lawSuitFileDate
	 */
	public Date getLawSuitFileDate() {
		return lawSuitFileDate;
	}
	/**
	 * @param lawSuitFileDate the lawSuitFileDate to set
	 */
	public void setLawSuitFileDate(Date lawSuitFileDate) {
		this.lawSuitFileDate = lawSuitFileDate;
	}
	/**
	 * @return the courtId
	 */
	public Long getCourtId() {
		return courtId;
	}
	/**
	 * @param courtId the courtId to set
	 */
	public void setCourtId(Long courtId) {
		this.courtId = courtId;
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
	 * @return the dateSecInjurySMNSReceived
	 */
	public Date getDateSecInjurySMNSReceived() {
		return dateSecInjurySMNSReceived;
	}
	/**
	 * @param dateSecInjurySMNSReceived the dateSecInjurySMNSReceived to set
	 */
	public void setDateSecInjurySMNSReceived(Date dateSecInjurySMNSReceived) {
		this.dateSecInjurySMNSReceived = dateSecInjurySMNSReceived;
	}
	/**
	 * @return the complnDocsRcvd
	 */
	public Integer getComplnDocsRcvd() {
		return complnDocsRcvd;
	}
	/**
	 * @param complnDocsRcvd the complnDocsRcvd to set
	 */
	public void setComplnDocsRcvd(Integer complnDocsRcvd) {
		this.complnDocsRcvd = complnDocsRcvd;
	}
	/**
	 * @return the c28Date
	 */
	public Date getC28Date() {
		return c28Date;
	}
	/**
	 * @param c28Date the c28Date to set
	 */
	public void setC28Date(Date c28Date) {
		this.c28Date = c28Date;
	}
	/**
	 * @return the lawsuitId
	 */
	public Long getLawsuitId() {
		return lawsuitId;
	}
	/**
	 * @param lawsuitId the lawsuitId to set
	 */
	public void setLawsuitId(Long lawsuitId) {
		this.lawsuitId = lawsuitId;
	}
	/**
	 * @return the lawsuitCounty
	 */
	public Long getLawsuitCounty() {
		return lawsuitCounty;
	}
	/**
	 * @param lawsuitCounty the lawsuitCounty to set
	 */
	public void setLawsuitCounty(Long lawsuitCounty) {
		this.lawsuitCounty = lawsuitCounty;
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
	 * @return the dateSMNSFileCt
	 */
	public Date getDateSMNSFileCt() {
		return dateSMNSFileCt;
	}
	/**
	 * @param dateSMNSFileCt the dateSMNSFileCt to set
	 */
	public void setDateSMNSFileCt(Date dateSMNSFileCt) {
		this.dateSMNSFileCt = dateSMNSFileCt;
	}
	/**
	 * @return the sourceFrom
	 */
	public String getSourceFrom() {
		return sourceFrom;
	}
	/**
	 * @param sourceFrom the sourceFrom to set
	 */
	public void setSourceFrom(String sourceFrom) {
		this.sourceFrom = sourceFrom;
	}
	/**
	 * @return the disableDate
	 */
	public Date getDisableDate() {
		return disableDate;
	}
	/**
	 * @param disableDate the disableDate to set
	 */
	public void setDisableDate(Date disableDate) {
		this.disableDate = disableDate;
	}
	/**
	 * @return the stRcvDt
	 */
	public Date getStRcvDt() {
		return stRcvDt;
	}
	/**
	 * @param stRcvDt the stRcvDt to set
	 */
	public void setStRcvDt(Date stRcvDt) {
		this.stRcvDt = stRcvDt;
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
	 * @return the formType
	 */
	public String getFormType() {
		return formType;
	}
	/**
	 * @param formType the formType to set
	 */
	public void setFormType(String formType) {
		this.formType = formType;
	}
	/**
	 * @return the insurerClaimNumber
	 */
	public String getInsurerClaimNumber() {
		return insurerClaimNumber;
	}
	/**
	 * @param insurerClaimNumber the insurerClaimNumber to set
	 */
	public void setInsurerClaimNumber(String insurerClaimNumber) {
		this.insurerClaimNumber = insurerClaimNumber;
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
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "NoticeOfLawsuit [claimTranNumber=" + claimTranNumber + ", stateFileNumber=" + stateFileNumber
				+ ", stateFileYear=" + stateFileYear + ", dateOfInjury=" + dateOfInjury + ", employeeFirstName="
				+ employeeFirstName + ", employeeMiddleInitital=" + employeeMiddleInitital + ", employeeLastName="
				+ employeeLastName + ", employeeSsn=" + employeeSsn + ", emprFein=" + emprFein + ", carrFein="
				+ carrFein + ", tpaFein=" + tpaFein + ", emprId=" + emprId + ", carrierId=" + carrierId + ", tpaId="
				+ tpaId + ", emprAddrId=" + emprAddrId + ", carrAddressId=" + carrAddressId + ", tpaAddressId="
				+ tpaAddressId + ", claimantId=" + claimantId + ", claimantSsn=" + claimantSsn + ", emprName="
				+ emprName + ", carrName=" + carrName + ", tpaName=" + tpaName + ", clmntFirstName=" + clmntFirstName
				+ ", clmntMiddleInit=" + clmntMiddleInit + ", clmntLastName=" + clmntLastName + ", clmntAddr1="
				+ clmntAddr1 + ", clmntAddr2=" + clmntAddr2 + ", clmntCity=" + clmntCity + ", clmntCounty="
				+ clmntCounty + ", clmntStateCode=" + clmntStateCode + ", clmntZip1=" + clmntZip1 + ", clmntZip2="
				+ clmntZip2 + ", claimSrc=" + claimSrc + ", attyId=" + attyId + ", attyFirmId=" + attyFirmId
				+ ", sifAttyId=" + sifAttyId + ", attyLicNo=" + attyLicNo + ", sifAttyLicNo=" + sifAttyLicNo + ", attyName=" + attyName
				+ ", attyAddress1=" + attyAddress1 + ", attyAddress2=" + attyAddress2 + ", attyCity=" + attyCity
				+ ", attyStateCode=" + attyStateCode + ", attyZip1=" + attyZip1 + ", attyZip2=" + attyZip2 + ", sifAttyName=" + sifAttyName
				+ ", sifAttyAddress1=" + sifAttyAddress1 + ", sifAttyAddress2=" + sifAttyAddress2 + ", sifAttyCity="
				+ sifAttyCity + ", sifAttyStateCode=" + sifAttyStateCode + ", sifAttyZip1=" + sifAttyZip1
				+ ", sifAttyZip2=" + sifAttyZip2 + ", petitioner=" + petitioner + ", mttrDspt=" + mttrDspt
				+ ", lawSuitFileDate=" + lawSuitFileDate + ", courtId=" + courtId + ", docketNumber=" + docketNumber
				+ ", dateSecInjurySMNSReceived=" + dateSecInjurySMNSReceived + ", complnDocsRcvd=" + complnDocsRcvd
				+ ", c28Date=" + c28Date + ", lawsuitId=" + lawsuitId + ", lawsuitCounty=" + lawsuitCounty
				+ ", tpaAddressList=" + tpaAddressList + ", emprAddressList=" + emprAddressList
				+ ", carrierAddressList=" + carrierAddressList + ", dateSMNSFileCt=" + dateSMNSFileCt + ", sourceFrom="
				+ sourceFrom + ", disableDate=" + disableDate + ", stRcvDt=" + stRcvDt + ", formTranNumber="
				+ formTranNumber + ", formType=" + formType + ", insurerClaimNumber=" + insurerClaimNumber + ", userId="
				+ userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", error=" + error + ", success=" + success + ", action=" + action + "]";
	}
		
}
