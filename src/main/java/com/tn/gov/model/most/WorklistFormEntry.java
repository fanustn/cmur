package com.tn.gov.model.most;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

public class WorklistFormEntry implements Serializable {

	private static final long serialVersionUID = -1159521411011546688L;
   
	private Date currentDate;
	private String userFirstName;
	private String userMiddleInitial;
	private String userLastName;
	private Date receivedDate;
	private String formType;
	private String claimantSsn;
	private String claimantFirstName;
	private String claimantMiddleInitial;
	private String claimantLastName;
	private String claimantAddress1;
	private String claimantAddress2;
	private String claimantCity;
	private String claimantStateCode;
	private Integer claimantZip1;
	private Integer claimantZip2;
	private Integer claimantCountyCode;
	private String claimantMobilePhone;
	private String claimantWorkPhone;
	private String claimantHomePhone;
	private String claimantFax;
	private String claimantServiceBy;
	private Integer clmNoteInSpanish;
	private String claimantEmail;
	private Date claimantDOB;
	
	private Integer eeAttyNoteInSpanish;
	private Boolean eeStateAttorney;	
	private String eeAttyName;
	private String eeAttyAddress1;
	private String eeAttyAddress2;
	private String eeAttyCity;
	private String eeAttyStateCode;
	private Integer eeAttyZip1;
	private Integer eeAttyZip2;
	private Long eeAttyCountyCode;
	private String eeAttyMobilePhone;
	private String eeAttyWorkPhone;
	private String eeAttyHomePhone;
	private String eeAttyFax;
	private String eeAttyServiceBy;
	private String eeAttyEmail;
	private String eeAttyOffcCntct;
	private String eeAttyOffCntcSrvcBy;
	private String eeAttyOffCntcEmail;
	private String eeAttyOffCntcHomeNo;
	private String eeAttyOffCntcMobilePhNo;
	private String eeAttyOffCntcFaxNo;
	private String eeAttyOffCntcWorkNo;
	
	private Integer erNoteInSpanish;
	private String employerName;
	private String erAddress1;
	private String erAddress2;
	private String erCity;
	private String erStateCode;
	private Integer erZip1;
	private Integer erZip2;
	private Long   erCountyCode;
	private String erMobilePhone;
	private String erWorkPhone;
	private String erHomePhone;
	private String erFax;
	private String erServiceBy;
	private String erEmail;
	
	private Integer erAttyNoteInSpanish;
	private String erAttyName;
	private String erAttyAddress1;
	private String erAttyAddress2;
	private String erAttyCity;
	private String erAttyStateCode;
	private Integer erAttyZip1;
	private Integer erAttyZip2;
	private Long   erAttyCountyCode;
	private String erAttyMobilePhone;
	private String erAttyWorkPhone;
	private String erAttyHomePhone;
	private String erAttyFax;
	private String erAttyServiceBy;
	private String erAttyEmail;
	private Boolean erStateAttorney;
	private String erAttyOffcCntct;
	private String erAttyOffCntcSrvcBy;
	private String erAttyOffCntcEmail;
	private String erAttyOffCntcHomeNo;
	private String erAttyOffCntcMobilePhNo;
	private String erAttyOffCntcFaxNo;
	private String erAttyOffCntcWorkNo;
	
	private String carrierName;
	private String carrierAddress1;
	private String carrierAddress2;
	private String carrierCity;
	private String carrierStateCode;
	private Integer carrierZip1;
	private Integer carrierZip2;
	private Long carrierCountyCode;
	private String carrierMobilePhone;
	private String carrierWorkPhone;
	private String carrierHomePhone;
	private String carrierFax;
	private String carrierServiceBy;
	private String carrierEmail;
	
	private String carrierAdjusterName;
	private String carrierAdjusterAddress1;
	private String carrierAdjusterAddress2;
	private String carrierAdjusterCity;
	private String carrierAdjusterStateCode;
	private Integer carrierAdjusterZip1;
	private Integer carrierAdjusterZip2;
	private Long carrierAdjusterCountyCode;
	private String carrierAdjusterMobilePhone;
	private String carrierAdjusterWorkPhone;
	private String carrierAdjusterHomePhone;
	private String carrierAdjusterFax;
	private String carrierAdjusterServiceBy;
	private String carrierAdjusterEmail;
	
	private String tpaName;
	private String tpaAddress1;
	private String tpaAddress2;
	private String tpaCity;
	private String tpaStateCode;
	private Integer tpaZip1;
	private Integer tpaZip2;
	private Long tpaCountyCode;
	private String tpaMobilePhone;
	private String tpaWorkPhone;
	private String tpaHomePhone;
	private String tpaFax;
	private String tpaServiceBy;
	private String tpaEmail;
	
	private String tpaAdjusterName;
	private String tpaAdjusterAddress1;
	private String tpaAdjusterAddress2;
	private String tpaAdjusterCity;
	private String tpaAdjusterStateCode;
	private String tpaAdjusterZip1;
	private String tpaAdjusterZip2;
	private Long tpaAdjusterCountyCode;
	private String tpaAdjusterMobilePhone;
	private String tpaAdjusterWorkPhone;
	private String tpaAdjusterHomePhone;
	private String tpaAdjusterFax;
	private String tpaAdjusterServiceBy;
	private String tpaAdjusterEmail;
	
	private Long rfaNumber;
	private String docketNumber;
	private Long stateFileNumber;
	private Integer stateFileYear;
	private Integer previousOMB;
	//@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="MM-dd-yyyy")
	private Date dateOfInjury;
	private String locationOfInjury;
	private String assignedLocation;
	private String locationAddress1;
	private String locationAddress2;
	private String locationCity;
	private String locationStateCode;
	private Integer locationZip1;
	private Integer locationZip2;
	private Long locationCountyCode;	
	private String benefitType;
	private String beneTypeTextBox;
	private Integer followupRequiredOMB;
	private String contactModeOMB;
	private String cntcModeOMBtextBox;
	private String reasonForCallOMB;
	private String rsnForCallOMBtextBox;
	
	private Long employerId;
	private Long employerAddrId;
	private Long carrierId;
	private String carrierFein;
	private Long carrierAddrId;
	private Long carrierAdjusterId;
	private Long carrierIndvAdjusterId;
	private Long claimId;
	private Long tpaId;
	private String tpaFein;
	private Long tpaAddrId;
	private Long tpaAdjusterId;
	private Long tpaIndvAdjusterId;
	private Integer insTpaAdjIndicator;
	private Long employeeAttorneyId;
	private Long employeeAttorneyAddrId;
	private Long employerAttorneyId;
	private Long employerAttorneyAddrId;
	
	private Long claimTranNumber;
	private Long worklistRequestId;
	private Long statusOpenClosed;
	private String assignedReassigned;
	private String assignedWorklist;
	private String assignedMediator;
	private String assignedSpecialist;
	private String assignedOmbudsmanId;
	private String assignedJudge;
	private Date assignedDate;
	private Date worklistCloseDate;
	private String lastEventDescr;
	private Date lastEventDate;
	private Long employeeId;
	private Integer findingInsurance;
	private Long stEmpClaim;
	private Long securityId;
	private String userId;
	private String error;	
	private Boolean success;
	private String action;
	private Long rsaId;
	private byte[] attachmentContent = null;
	private String fielName;
	private String formTypeDesc;
	private String formTypeId;
	private String wcTypeId;
	private String wcTypeDesc;
	private String wcSubTypeId;
	private String wcSubTypeDesc;
	private String attachSSN;
	  

	public Date getCurrentDate() {
		return currentDate;
	}



	public void setCurrentDate(Date currentDate) {
		this.currentDate = currentDate;
	}



	public String getUserFirstName() {
		return userFirstName;
	}



	public void setUserFirstName(String userFirstName) {
		this.userFirstName = userFirstName;
	}



	public String getUserMiddleInitial() {
		return userMiddleInitial;
	}



	public void setUserMiddleInitial(String userMiddleInitial) {
		this.userMiddleInitial = userMiddleInitial;
	}



	public String getUserLastName() {
		return userLastName;
	}



	public void setUserLastName(String userLastName) {
		this.userLastName = userLastName;
	}



	public Date getReceivedDate() {
		return receivedDate;
	}



	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}



	public String getFormType() {
		return formType;
	}



	public void setFormType(String formType) {
		this.formType = formType;
	}



	public String getClaimantSsn() {
		return claimantSsn;
	}



	public void setClaimantSsn(String claimantSsn) {
		this.claimantSsn = claimantSsn;
	}



	public String getClaimantFirstName() {
		return claimantFirstName;
	}



	public void setClaimantFirstName(String claimantFirstName) {
		this.claimantFirstName = claimantFirstName;
	}



	public String getClaimantMiddleInitial() {
		return claimantMiddleInitial;
	}



	public void setClaimantMiddleInitial(String claimantMiddleInitial) {
		this.claimantMiddleInitial = claimantMiddleInitial;
	}



	public String getClaimantLastName() {
		return claimantLastName;
	}



	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}



	public String getClaimantAddress1() {
		return claimantAddress1;
	}



	public void setClaimantAddress1(String claimantAddress1) {
		this.claimantAddress1 = claimantAddress1;
	}



	public String getClaimantAddress2() {
		return claimantAddress2;
	}



	public void setClaimantAddress2(String claimantAddress2) {
		this.claimantAddress2 = claimantAddress2;
	}



	public String getClaimantCity() {
		return claimantCity;
	}



	public void setClaimantCity(String claimantCity) {
		this.claimantCity = claimantCity;
	}



	public String getClaimantStateCode() {
		return claimantStateCode;
	}



	public void setClaimantStateCode(String claimantStateCode) {
		this.claimantStateCode = claimantStateCode;
	}



	public Integer getClaimantZip1() {
		return claimantZip1;
	}



	public void setClaimantZip1(Integer claimantZip1) {
		this.claimantZip1 = claimantZip1;
	}



	public Integer getClaimantZip2() {
		return claimantZip2;
	}



	public void setClaimantZip2(Integer claimantZip2) {
		this.claimantZip2 = claimantZip2;
	}



	public Integer getClaimantCountyCode() {
		return claimantCountyCode;
	}



	public void setClaimantCountyCode(Integer claimantCountyCode) {
		this.claimantCountyCode = claimantCountyCode;
	}



	public String getClaimantMobilePhone() {
		return claimantMobilePhone;
	}



	public void setClaimantMobilePhone(String claimantMobilePhone) {
		this.claimantMobilePhone = claimantMobilePhone;
	}



	public String getClaimantWorkPhone() {
		return claimantWorkPhone;
	}



	public void setClaimantWorkPhone(String claimantWorkPhone) {
		this.claimantWorkPhone = claimantWorkPhone;
	}



	public String getClaimantHomePhone() {
		return claimantHomePhone;
	}



	public void setClaimantHomePhone(String claimantHomePhone) {
		this.claimantHomePhone = claimantHomePhone;
	}



	public String getClaimantFax() {
		return claimantFax;
	}



	public void setClaimantFax(String claimantFax) {
		this.claimantFax = claimantFax;
	}



	public String getClaimantServiceBy() {
		return claimantServiceBy;
	}



	public void setClaimantServiceBy(String claimantServiceBy) {
		this.claimantServiceBy = claimantServiceBy;
	}



	public Integer getClmNoteInSpanish() {
		return clmNoteInSpanish;
	}



	public void setClmNoteInSpanish(Integer clmNoteInSpanish) {
		this.clmNoteInSpanish = clmNoteInSpanish;
	}



	public String getClaimantEmail() {
		return claimantEmail;
	}



	public void setClaimantEmail(String claimantEmail) {
		this.claimantEmail = claimantEmail;
	}


	public Date getClaimantDOB() {
		return claimantDOB;
	}



	public void setClaimantDOB(Date claimantDOB) {
		this.claimantDOB = claimantDOB;
	}



	public Integer getEeAttyNoteInSpanish() {
		return eeAttyNoteInSpanish;
	}



	public void setEeAttyNoteInSpanish(Integer eeAttyNoteInSpanish) {
		this.eeAttyNoteInSpanish = eeAttyNoteInSpanish;
	}



	public Boolean getEeStateAttorney() {
		return eeStateAttorney;
	}



	public void setEeStateAttorney(Boolean eeStateAttorney) {
		this.eeStateAttorney = eeStateAttorney;
	}



	public String getEeAttyName() {
		return eeAttyName;
	}


	public void setEeAttyName(String eeAttyName) {
		this.eeAttyName = eeAttyName;
	}


	public String getEeAttyAddress1() {
		return eeAttyAddress1;
	}



	public void setEeAttyAddress1(String eeAttyAddress1) {
		this.eeAttyAddress1 = eeAttyAddress1;
	}



	public String getEeAttyAddress2() {
		return eeAttyAddress2;
	}



	public void setEeAttyAddress2(String eeAttyAddress2) {
		this.eeAttyAddress2 = eeAttyAddress2;
	}



	public String getEeAttyCity() {
		return eeAttyCity;
	}



	public void setEeAttyCity(String eeAttyCity) {
		this.eeAttyCity = eeAttyCity;
	}



	public String getEeAttyStateCode() {
		return eeAttyStateCode;
	}



	public void setEeAttyStateCode(String eeAttyStateCode) {
		this.eeAttyStateCode = eeAttyStateCode;
	}



	public Integer getEeAttyZip1() {
		return eeAttyZip1;
	}



	public void setEeAttyZip1(Integer eeAttyZip1) {
		this.eeAttyZip1 = eeAttyZip1;
	}



	public Integer getEeAttyZip2() {
		return eeAttyZip2;
	}



	public void setEeAttyZip2(Integer eeAttyZip2) {
		this.eeAttyZip2 = eeAttyZip2;
	}



	public Long getEeAttyCountyCode() {
		return eeAttyCountyCode;
	}



	public void setEeAttyCountyCode(Long eeAttyCountyCode) {
		this.eeAttyCountyCode = eeAttyCountyCode;
	}



	public String getEeAttyMobilePhone() {
		return eeAttyMobilePhone;
	}



	public void setEeAttyMobilePhone(String eeAttyMobilePhone) {
		this.eeAttyMobilePhone = eeAttyMobilePhone;
	}



	public String getEeAttyWorkPhone() {
		return eeAttyWorkPhone;
	}



	public void setEeAttyWorkPhone(String eeAttyWorkPhone) {
		this.eeAttyWorkPhone = eeAttyWorkPhone;
	}



	public String getEeAttyHomePhone() {
		return eeAttyHomePhone;
	}



	public void setEeAttyHomePhone(String eeAttyHomePhone) {
		this.eeAttyHomePhone = eeAttyHomePhone;
	}



	public String getEeAttyFax() {
		return eeAttyFax;
	}



	public void setEeAttyFax(String eeAttyFax) {
		this.eeAttyFax = eeAttyFax;
	}



	public String getEeAttyServiceBy() {
		return eeAttyServiceBy;
	}



	public void setEeAttyServiceBy(String eeAttyServiceBy) {
		this.eeAttyServiceBy = eeAttyServiceBy;
	}



	public String getEeAttyEmail() {
		return eeAttyEmail;
	}



	public void setEeAttyEmail(String eeAttyEmail) {
		this.eeAttyEmail = eeAttyEmail;
	}



	public String getEeAttyOffcCntct() {
		return eeAttyOffcCntct;
	}



	public void setEeAttyOffcCntct(String eeAttyOffcCntct) {
		this.eeAttyOffcCntct = eeAttyOffcCntct;
	}



	public String getEeAttyOffCntcSrvcBy() {
		return eeAttyOffCntcSrvcBy;
	}



	public void setEeAttyOffCntcSrvcBy(String eeAttyOffCntcSrvcBy) {
		this.eeAttyOffCntcSrvcBy = eeAttyOffCntcSrvcBy;
	}



	public String getEeAttyOffCntcEmail() {
		return eeAttyOffCntcEmail;
	}



	public void setEeAttyOffCntcEmail(String eeAttyOffCntcEmail) {
		this.eeAttyOffCntcEmail = eeAttyOffCntcEmail;
	}



	public String getEeAttyOffCntcHomeNo() {
		return eeAttyOffCntcHomeNo;
	}



	public void setEeAttyOffCntcHomeNo(String eeAttyOffCntcHomeNo) {
		this.eeAttyOffCntcHomeNo = eeAttyOffCntcHomeNo;
	}



	public String getEeAttyOffCntcMobilePhNo() {
		return eeAttyOffCntcMobilePhNo;
	}



	public void setEeAttyOffCntcMobilePhNo(String eeAttyOffCntcMobilePhNo) {
		this.eeAttyOffCntcMobilePhNo = eeAttyOffCntcMobilePhNo;
	}



	public String getEeAttyOffCntcFaxNo() {
		return eeAttyOffCntcFaxNo;
	}



	public void setEeAttyOffCntcFaxNo(String eeAttyOffCntcFaxNo) {
		this.eeAttyOffCntcFaxNo = eeAttyOffCntcFaxNo;
	}



	public String getEeAttyOffCntcWorkNo() {
		return eeAttyOffCntcWorkNo;
	}



	public void setEeAttyOffCntcWorkNo(String eeAttyOffCntcWorkNo) {
		this.eeAttyOffCntcWorkNo = eeAttyOffCntcWorkNo;
	}



	public Integer getErNoteInSpanish() {
		return erNoteInSpanish;
	}



	public void setErNoteInSpanish(Integer erNoteInSpanish) {
		this.erNoteInSpanish = erNoteInSpanish;
	}



	public String getEmployerName() {
		return employerName;
	}



	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}


	public String getErAddress1() {
		return erAddress1;
	}



	public void setErAddress1(String erAddress1) {
		this.erAddress1 = erAddress1;
	}



	public String getErAddress2() {
		return erAddress2;
	}



	public void setErAddress2(String erAddress2) {
		this.erAddress2 = erAddress2;
	}



	public String getErCity() {
		return erCity;
	}



	public void setErCity(String erCity) {
		this.erCity = erCity;
	}



	public String getErStateCode() {
		return erStateCode;
	}



	public void setErStateCode(String erStateCode) {
		this.erStateCode = erStateCode;
	}



	public Integer getErZip1() {
		return erZip1;
	}



	public void setErZip1(Integer erZip1) {
		this.erZip1 = erZip1;
	}



	public Integer getErZip2() {
		return erZip2;
	}



	public void setErZip2(Integer erZip2) {
		this.erZip2 = erZip2;
	}



	public Long getErCountyCode() {
		return erCountyCode;
	}



	public void setErCountyCode(Long erCountyCode) {
		this.erCountyCode = erCountyCode;
	}



	public String getErMobilePhone() {
		return erMobilePhone;
	}



	public void setErMobilePhone(String erMobilePhone) {
		this.erMobilePhone = erMobilePhone;
	}



	public String getErWorkPhone() {
		return erWorkPhone;
	}



	public void setErWorkPhone(String erWorkPhone) {
		this.erWorkPhone = erWorkPhone;
	}



	public String getErHomePhone() {
		return erHomePhone;
	}



	public void setErHomePhone(String erHomePhone) {
		this.erHomePhone = erHomePhone;
	}



	public String getErFax() {
		return erFax;
	}



	public void setErFax(String erFax) {
		this.erFax = erFax;
	}



	public String getErServiceBy() {
		return erServiceBy;
	}



	public void setErServiceBy(String erServiceBy) {
		this.erServiceBy = erServiceBy;
	}



	public String getErEmail() {
		return erEmail;
	}



	public void setErEmail(String erEmail) {
		this.erEmail = erEmail;
	}


public Integer getErAttyNoteInSpanish() {
		return erAttyNoteInSpanish;
	}



	public void setErAttyNoteInSpanish(Integer erAttyNoteInSpanish) {
		this.erAttyNoteInSpanish = erAttyNoteInSpanish;
	}



	/*
	public String getErAttyFirstName() {
		return erAttyFirstName;
	}

	public void setErAttyFirstName(String erAttyFirstName) {
		this.erAttyFirstName = erAttyFirstName;
	}

	public String getErAttyMiddleInitial() {
		return erAttyMiddleInitial;
	}
	
	public void setErAttyMiddleInitial(String erAttyMiddleInitial) {
		this.erAttyMiddleInitial = erAttyMiddleInitial;
	}



	public String getErAttyLastName() {
		return erAttyLastName;
	}



	public void setErAttyLastName(String erAttyLastName) {
		this.erAttyLastName = erAttyLastName;
	}

*/
	public String getErAttyName() {
		return erAttyName;
	}



	public void setErAttyName(String erAttyName) {
		this.erAttyName = erAttyName;
	}

	public String getErAttyAddress1() {
		return erAttyAddress1;
	}



	public void setErAttyAddress1(String erAttyAddress1) {
		this.erAttyAddress1 = erAttyAddress1;
	}



	public String getErAttyAddress2() {
		return erAttyAddress2;
	}



	public void setErAttyAddress2(String erAttyAddress2) {
		this.erAttyAddress2 = erAttyAddress2;
	}



	public String getErAttyCity() {
		return erAttyCity;
	}



	public void setErAttyCity(String erAttyCity) {
		this.erAttyCity = erAttyCity;
	}



	public String getErAttyStateCode() {
		return erAttyStateCode;
	}



	public void setErAttyStateCode(String erAttyStateCode) {
		this.erAttyStateCode = erAttyStateCode;
	}



	public Integer getErAttyZip1() {
		return erAttyZip1;
	}



	public void setErAttyZip1(Integer erAttyZip1) {
		this.erAttyZip1 = erAttyZip1;
	}



	public Integer getErAttyZip2() {
		return erAttyZip2;
	}



	public void setErAttyZip2(Integer erAttyZip2) {
		this.erAttyZip2 = erAttyZip2;
	}



	public Long getErAttyCountyCode() {
		return erAttyCountyCode;
	}



	public void setErAttyCountyCode(Long erAttyCountyCode) {
		this.erAttyCountyCode = erAttyCountyCode;
	}



	public String getErAttyMobilePhone() {
		return erAttyMobilePhone;
	}



	public void setErAttyMobilePhone(String erAttyMobilePhone) {
		this.erAttyMobilePhone = erAttyMobilePhone;
	}



	public String getErAttyWorkPhone() {
		return erAttyWorkPhone;
	}



	public void setErAttyWorkPhone(String erAttyWorkPhone) {
		this.erAttyWorkPhone = erAttyWorkPhone;
	}



	public String getErAttyHomePhone() {
		return erAttyHomePhone;
	}



	public void setErAttyHomePhone(String erAttyHomePhone) {
		this.erAttyHomePhone = erAttyHomePhone;
	}



	public String getErAttyFax() {
		return erAttyFax;
	}



	public void setErAttyFax(String erAttyFax) {
		this.erAttyFax = erAttyFax;
	}



	public String getErAttyServiceBy() {
		return erAttyServiceBy;
	}



	public void setErAttyServiceBy(String erAttyServiceBy) {
		this.erAttyServiceBy = erAttyServiceBy;
	}



	public String getErAttyEmail() {
		return erAttyEmail;
	}



	public void setErAttyEmail(String erAttyEmail) {
		this.erAttyEmail = erAttyEmail;
	}



	public Boolean getErStateAttorney() {
		return erStateAttorney;
	}



	public void setErStateAttorney(Boolean erStateAttorney) {
		this.erStateAttorney = erStateAttorney;
	}



	public String getErAttyOffcCntct() {
		return erAttyOffcCntct;
	}



	public void setErAttyOffcCntct(String erAttyOffcCntct) {
		this.erAttyOffcCntct = erAttyOffcCntct;
	}



	public String getErAttyOffCntcSrvcBy() {
		return erAttyOffCntcSrvcBy;
	}



	public void setErAttyOffCntcSrvcBy(String erAttyOffCntcSrvcBy) {
		this.erAttyOffCntcSrvcBy = erAttyOffCntcSrvcBy;
	}



	public String getErAttyOffCntcEmail() {
		return erAttyOffCntcEmail;
	}



	public void setErAttyOffCntcEmail(String erAttyOffCntcEmail) {
		this.erAttyOffCntcEmail = erAttyOffCntcEmail;
	}



	public String getErAttyOffCntcHomeNo() {
		return erAttyOffCntcHomeNo;
	}



	public void setErAttyOffCntcHomeNo(String erAttyOffCntcHomeNo) {
		this.erAttyOffCntcHomeNo = erAttyOffCntcHomeNo;
	}



	public String getErAttyOffCntcMobilePhNo() {
		return erAttyOffCntcMobilePhNo;
	}



	public void setErAttyOffCntcMobilePhNo(String erAttyOffCntcMobilePhNo) {
		this.erAttyOffCntcMobilePhNo = erAttyOffCntcMobilePhNo;
	}



	public String getErAttyOffCntcFaxNo() {
		return erAttyOffCntcFaxNo;
	}



	public void setErAttyOffCntcFaxNo(String erAttyOffCntcFaxNo) {
		this.erAttyOffCntcFaxNo = erAttyOffCntcFaxNo;
	}



	public String getErAttyOffCntcWorkNo() {
		return erAttyOffCntcWorkNo;
	}



	public void setErAttyOffCntcWorkNo(String erAttyOffCntcWorkNo) {
		this.erAttyOffCntcWorkNo = erAttyOffCntcWorkNo;
	}



	public String getCarrierName() {
		return carrierName;
	}



	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}



	public String getCarrierAddress1() {
		return carrierAddress1;
	}



	public void setCarrierAddress1(String carrierAddress1) {
		this.carrierAddress1 = carrierAddress1;
	}



	public String getCarrierAddress2() {
		return carrierAddress2;
	}



	public void setCarrierAddress2(String carrierAddress2) {
		this.carrierAddress2 = carrierAddress2;
	}



	public String getCarrierCity() {
		return carrierCity;
	}



	public void setCarrierCity(String carrierCity) {
		this.carrierCity = carrierCity;
	}



	public String getCarrierStateCode() {
		return carrierStateCode;
	}



	public void setCarrierStateCode(String carrierStateCode) {
		this.carrierStateCode = carrierStateCode;
	}



	public Integer getCarrierZip1() {
		return carrierZip1;
	}



	public void setCarrierZip1(Integer carrierZip1) {
		this.carrierZip1 = carrierZip1;
	}



	public Integer getCarrierZip2() {
		return carrierZip2;
	}



	public void setCarrierZip2(Integer carrierZip2) {
		this.carrierZip2 = carrierZip2;
	}



	public Long getCarrierCountyCode() {
		return carrierCountyCode;
	}



	public void setCarrierCountyCode(Long carrierCountyCode) {
		this.carrierCountyCode = carrierCountyCode;
	}



	public String getCarrierMobilePhone() {
		return carrierMobilePhone;
	}



	public void setCarrierMobilePhone(String carrierMobilePhone) {
		this.carrierMobilePhone = carrierMobilePhone;
	}



	public String getCarrierWorkPhone() {
		return carrierWorkPhone;
	}



	public void setCarrierWorkPhone(String carrierWorkPhone) {
		this.carrierWorkPhone = carrierWorkPhone;
	}



	public String getCarrierHomePhone() {
		return carrierHomePhone;
	}



	public void setCarrierHomePhone(String carrierHomePhone) {
		this.carrierHomePhone = carrierHomePhone;
	}



	public String getCarrierFax() {
		return carrierFax;
	}



	public void setCarrierFax(String carrierFax) {
		this.carrierFax = carrierFax;
	}



	public String getCarrierServiceBy() {
		return carrierServiceBy;
	}



	public void setCarrierServiceBy(String carrierServiceBy) {
		this.carrierServiceBy = carrierServiceBy;
	}



	public String getCarrierEmail() {
		return carrierEmail;
	}



	public void setCarrierEmail(String carrierEmail) {
		this.carrierEmail = carrierEmail;
	}



	public String getCarrierAdjusterName() {
		return carrierAdjusterName;
	}



	public void setCarrierAdjusterName(String carrierAdjusterName) {
		this.carrierAdjusterName = carrierAdjusterName;
	}



	public String getCarrierAdjusterAddress1() {
		return carrierAdjusterAddress1;
	}



	public void setCarrierAdjusterAddress1(String carrierAdjusterAddress1) {
		this.carrierAdjusterAddress1 = carrierAdjusterAddress1;
	}



	public String getCarrierAdjusterAddress2() {
		return carrierAdjusterAddress2;
	}



	public void setCarrierAdjusterAddress2(String carrierAdjusterAddress2) {
		this.carrierAdjusterAddress2 = carrierAdjusterAddress2;
	}



	public String getCarrierAdjusterCity() {
		return carrierAdjusterCity;
	}



	public void setCarrierAdjusterCity(String carrierAdjusterCity) {
		this.carrierAdjusterCity = carrierAdjusterCity;
	}



	public String getCarrierAdjusterStateCode() {
		return carrierAdjusterStateCode;
	}



	public void setCarrierAdjusterStateCode(String carrierAdjusterStateCode) {
		this.carrierAdjusterStateCode = carrierAdjusterStateCode;
	}



	public Integer getCarrierAdjusterZip1() {
		return carrierAdjusterZip1;
	}



	public void setCarrierAdjusterZip1(Integer carrierAdjusterZip1) {
		this.carrierAdjusterZip1 = carrierAdjusterZip1;
	}



	public Integer getCarrierAdjusterZip2() {
		return carrierAdjusterZip2;
	}



	public void setCarrierAdjusterZip2(Integer carrierAdjusterZip2) {
		this.carrierAdjusterZip2 = carrierAdjusterZip2;
	}



	public Long getCarrierAdjusterCountyCode() {
		return carrierAdjusterCountyCode;
	}



	public void setCarrierAdjusterCountyCode(Long carrierAdjusterCountyCode) {
		this.carrierAdjusterCountyCode = carrierAdjusterCountyCode;
	}



	public String getCarrierAdjusterMobilePhone() {
		return carrierAdjusterMobilePhone;
	}



	public void setCarrierAdjusterMobilePhone(String carrierAdjusterMobilePhone) {
		this.carrierAdjusterMobilePhone = carrierAdjusterMobilePhone;
	}



	public String getCarrierAdjusterWorkPhone() {
		return carrierAdjusterWorkPhone;
	}



	public void setCarrierAdjusterWorkPhone(String carrierAdjusterWorkPhone) {
		this.carrierAdjusterWorkPhone = carrierAdjusterWorkPhone;
	}



	public String getCarrierAdjusterHomePhone() {
		return carrierAdjusterHomePhone;
	}



	public void setCarrierAdjusterHomePhone(String carrierAdjusterHomePhone) {
		this.carrierAdjusterHomePhone = carrierAdjusterHomePhone;
	}



	public String getCarrierAdjusterFax() {
		return carrierAdjusterFax;
	}



	public void setCarrierAdjusterFax(String carrierAdjusterFax) {
		this.carrierAdjusterFax = carrierAdjusterFax;
	}



	public String getCarrierAdjusterServiceBy() {
		return carrierAdjusterServiceBy;
	}



	public void setCarrierAdjusterServiceBy(String carrierAdjusterServiceBy) {
		this.carrierAdjusterServiceBy = carrierAdjusterServiceBy;
	}



	public String getCarrierAdjusterEmail() {
		return carrierAdjusterEmail;
	}



	public void setCarrierAdjusterEmail(String carrierAdjusterEmail) {
		this.carrierAdjusterEmail = carrierAdjusterEmail;
	}



	public String getTpaName() {
		return tpaName;
	}



	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}



	public String getTpaAddress1() {
		return tpaAddress1;
	}



	public void setTpaAddress1(String tpaAddress1) {
		this.tpaAddress1 = tpaAddress1;
	}



	public String getTpaAddress2() {
		return tpaAddress2;
	}



	public void setTpaAddress2(String tpaAddress2) {
		this.tpaAddress2 = tpaAddress2;
	}



	public String getTpaCity() {
		return tpaCity;
	}



	public void setTpaCity(String tpaCity) {
		this.tpaCity = tpaCity;
	}



	public String getTpaStateCode() {
		return tpaStateCode;
	}



	public void setTpaStateCode(String tpaStateCode) {
		this.tpaStateCode = tpaStateCode;
	}



	public Integer getTpaZip1() {
		return tpaZip1;
	}



	public void setTpaZip1(Integer tpaZip1) {
		this.tpaZip1 = tpaZip1;
	}



	public Integer getTpaZip2() {
		return tpaZip2;
	}



	public void setTpaZip2(Integer tpaZip2) {
		this.tpaZip2 = tpaZip2;
	}



	public Long getTpaCountyCode() {
		return tpaCountyCode;
	}



	public void setTpaCountyCode(Long tpaCountyCode) {
		this.tpaCountyCode = tpaCountyCode;
	}



	public String getTpaMobilePhone() {
		return tpaMobilePhone;
	}



	public void setTpaMobilePhone(String tpaMobilePhone) {
		this.tpaMobilePhone = tpaMobilePhone;
	}



	public String getTpaWorkPhone() {
		return tpaWorkPhone;
	}



	public void setTpaWorkPhone(String tpaWorkPhone) {
		this.tpaWorkPhone = tpaWorkPhone;
	}



	public String getTpaHomePhone() {
		return tpaHomePhone;
	}



	public void setTpaHomePhone(String tpaHomePhone) {
		this.tpaHomePhone = tpaHomePhone;
	}



	public String getTpaFax() {
		return tpaFax;
	}



	public void setTpaFax(String tpaFax) {
		this.tpaFax = tpaFax;
	}



	public String getTpaServiceBy() {
		return tpaServiceBy;
	}



	public void setTpaServiceBy(String tpaServiceBy) {
		this.tpaServiceBy = tpaServiceBy;
	}



	public String getTpaEmail() {
		return tpaEmail;
	}



	public void setTpaEmail(String tpaEmail) {
		this.tpaEmail = tpaEmail;
	}



	public String getTpaAdjusterName() {
		return tpaAdjusterName;
	}



	public void setTpaAdjusterName(String tpaAdjusterName) {
		this.tpaAdjusterName = tpaAdjusterName;
	}



	public String getTpaAdjusterAddress1() {
		return tpaAdjusterAddress1;
	}



	public void setTpaAdjusterAddress1(String tpaAdjusterAddress1) {
		this.tpaAdjusterAddress1 = tpaAdjusterAddress1;
	}



	public String getTpaAdjusterAddress2() {
		return tpaAdjusterAddress2;
	}



	public void setTpaAdjusterAddress2(String tpaAdjusterAddress2) {
		this.tpaAdjusterAddress2 = tpaAdjusterAddress2;
	}



	public String getTpaAdjusterCity() {
		return tpaAdjusterCity;
	}



	public void setTpaAdjusterCity(String tpaAdjusterCity) {
		this.tpaAdjusterCity = tpaAdjusterCity;
	}



	public String getTpaAdjusterStateCode() {
		return tpaAdjusterStateCode;
	}



	public void setTpaAdjusterStateCode(String tpaAdjusterStateCode) {
		this.tpaAdjusterStateCode = tpaAdjusterStateCode;
	}



	public String getTpaAdjusterZip1() {
		return tpaAdjusterZip1;
	}



	public void setTpaAdjusterZip1(String tpaAdjusterZip1) {
		this.tpaAdjusterZip1 = tpaAdjusterZip1;
	}



	public String getTpaAdjusterZip2() {
		return tpaAdjusterZip2;
	}



	public void setTpaAdjusterZip2(String tpaAdjusterZip2) {
		this.tpaAdjusterZip2 = tpaAdjusterZip2;
	}



	public Long getTpaAdjusterCountyCode() {
		return tpaAdjusterCountyCode;
	}



	public void setTpaAdjusterCountyCode(Long tpaAdjusterCountyCode) {
		this.tpaAdjusterCountyCode = tpaAdjusterCountyCode;
	}



	public String getTpaAdjusterMobilePhone() {
		return tpaAdjusterMobilePhone;
	}



	public void setTpaAdjusterMobilePhone(String tpaAdjusterMobilePhone) {
		this.tpaAdjusterMobilePhone = tpaAdjusterMobilePhone;
	}



	public String getTpaAdjusterWorkPhone() {
		return tpaAdjusterWorkPhone;
	}



	public void setTpaAdjusterWorkPhone(String tpaAdjusterWorkPhone) {
		this.tpaAdjusterWorkPhone = tpaAdjusterWorkPhone;
	}



	public String getTpaAdjusterHomePhone() {
		return tpaAdjusterHomePhone;
	}



	public void setTpaAdjusterHomePhone(String tpaAdjusterHomePhone) {
		this.tpaAdjusterHomePhone = tpaAdjusterHomePhone;
	}



	public String getTpaAdjusterFax() {
		return tpaAdjusterFax;
	}



	public void setTpaAdjusterFax(String tpaAdjusterFax) {
		this.tpaAdjusterFax = tpaAdjusterFax;
	}



	public String getTpaAdjusterServiceBy() {
		return tpaAdjusterServiceBy;
	}



	public void setTpaAdjusterServiceBy(String tpaAdjusterServiceBy) {
		this.tpaAdjusterServiceBy = tpaAdjusterServiceBy;
	}



	public String getTpaAdjusterEmail() {
		return tpaAdjusterEmail;
	}



	public void setTpaAdjusterEmail(String tpaAdjusterEmail) {
		this.tpaAdjusterEmail = tpaAdjusterEmail;
	}



	public Long getRfaNumber() {
		return rfaNumber;
	}



	public void setRfaNumber(Long rfaNumber) {
		this.rfaNumber = rfaNumber;
	}



	public String getDocketNumber() {
		return docketNumber;
	}



	public void setDocketNumber(String docketNumber) {
		this.docketNumber = docketNumber;
	}



	public Long getStateFileNumber() {
		return stateFileNumber;
	}



	public void setStateFileNumber(Long stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}



	public Integer getStateFileYear() {
		return stateFileYear;
	}



	public void setStateFileYear(Integer stateFileYear) {
		this.stateFileYear = stateFileYear;
	}



	public Integer getPreviousOMB() {
		return previousOMB;
	}



	public void setPreviousOMB(Integer previousOMB) {
		this.previousOMB = previousOMB;
	}



	public Date getDateOfInjury() {
		return dateOfInjury;
	}



	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}



	public String getLocationOfInjury() {
		return locationOfInjury;
	}



	public void setLocationOfInjury(String locationOfInjury) {
		this.locationOfInjury = locationOfInjury;
	}



	public String getAssignedLocation() {
		return assignedLocation;
	}



	public void setAssignedLocation(String assignedLocation) {
		this.assignedLocation = assignedLocation;
	}



	public String getLocationAddress1() {
		return locationAddress1;
	}



	public void setLocationAddress1(String locationAddress1) {
		this.locationAddress1 = locationAddress1;
	}



	public String getLocationAddress2() {
		return locationAddress2;
	}



	public void setLocationAddress2(String locationAddress2) {
		this.locationAddress2 = locationAddress2;
	}



	public String getLocationCity() {
		return locationCity;
	}



	public void setLocationCity(String locationCity) {
		this.locationCity = locationCity;
	}



	public String getLocationStateCode() {
		return locationStateCode;
	}



	public void setLocationStateCode(String locationStateCode) {
		this.locationStateCode = locationStateCode;
	}



	public Integer getLocationZip1() {
		return locationZip1;
	}



	public void setLocationZip1(Integer locationZip1) {
		this.locationZip1 = locationZip1;
	}



	public Integer getLocationZip2() {
		return locationZip2;
	}



	public void setLocationZip2(Integer locationZip2) {
		this.locationZip2 = locationZip2;
	}



	public Long getLocationCountyCode() {
		return locationCountyCode;
	}



	public void setLocationCountyCode(Long locationCountyCode) {
		this.locationCountyCode = locationCountyCode;
	}



	public String getBenefitType() {
		return benefitType;
	}



	public void setBenefitType(String benefitType) {
		this.benefitType = benefitType;
	}



	public String getBeneTypeTextBox() {
		return beneTypeTextBox;
	}



	public void setBeneTypeTextBox(String beneTypeTextBox) {
		this.beneTypeTextBox = beneTypeTextBox;
	}



	public Integer getFollowupRequiredOMB() {
		return followupRequiredOMB;
	}



	public void setFollowupRequiredOMB(Integer followupRequiredOMB) {
		this.followupRequiredOMB = followupRequiredOMB;
	}



	public String getContactModeOMB() {
		return contactModeOMB;
	}



	public void setContactModeOMB(String contactModeOMB) {
		this.contactModeOMB = contactModeOMB;
	}



	public String getCntcModeOMBtextBox() {
		return cntcModeOMBtextBox;
	}



	public void setCntcModeOMBtextBox(String cntcModeOMBtextBox) {
		this.cntcModeOMBtextBox = cntcModeOMBtextBox;
	}



	public String getReasonForCallOMB() {
		return reasonForCallOMB;
	}



	public void setReasonForCallOMB(String reasonForCallOMB) {
		this.reasonForCallOMB = reasonForCallOMB;
	}



	public String getRsnForCallOMBtextBox() {
		return rsnForCallOMBtextBox;
	}



	public void setRsnForCallOMBtextBox(String rsnForCallOMBtextBox) {
		this.rsnForCallOMBtextBox = rsnForCallOMBtextBox;
	}



	public Long getEmployerId() {
		return employerId;
	}



	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}



	public Long getEmployerAddrId() {
		return employerAddrId;
	}



	public void setEmployerAddrId(Long employerAddrId) {
		this.employerAddrId = employerAddrId;
	}



	public Long getCarrierId() {
		return carrierId;
	}



	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}



	public String getCarrierFein() {
		return carrierFein;
	}



	public void setCarrierFein(String carrierFein) {
		this.carrierFein = carrierFein;
	}



	public Long getCarrierAddrId() {
		return carrierAddrId;
	}



	public void setCarrierAddrId(Long carrierAddrId) {
		this.carrierAddrId = carrierAddrId;
	}



	public Long getCarrierAdjusterId() {
		return carrierAdjusterId;
	}



	public void setCarrierAdjusterId(Long carrierAdjusterId) {
		this.carrierAdjusterId = carrierAdjusterId;
	}



	public Long getCarrierIndvAdjusterId() {
		return carrierIndvAdjusterId;
	}



	public void setCarrierIndvAdjusterId(Long carrierIndvAdjusterId) {
		this.carrierIndvAdjusterId = carrierIndvAdjusterId;
	}



	public Long getClaimId() {
		return claimId;
	}



	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}



	public Long getTpaId() {
		return tpaId;
	}



	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}



	public String getTpaFein() {
		return tpaFein;
	}



	public void setTpaFein(String tpaFein) {
		this.tpaFein = tpaFein;
	}



	public Long getTpaAddrId() {
		return tpaAddrId;
	}



	public void setTpaAddrId(Long tpaAddrId) {
		this.tpaAddrId = tpaAddrId;
	}

	public Long getTpaAdjusterId() {
		return tpaAdjusterId;
	}



	public void setTpaAdjusterId(Long tpaAdjusterId) {
		this.tpaAdjusterId = tpaAdjusterId;
	}



	public Long getTpaIndvAdjusterId() {
		return tpaIndvAdjusterId;
	}



	public void setTpaIndvAdjusterId(Long tpaIndvAdjusterId) {
		this.tpaIndvAdjusterId = tpaIndvAdjusterId;
	}



	public Integer getInsTpaAdjIndicator() {
		return insTpaAdjIndicator;
	}



	public void setInsTpaAdjIndicator(Integer insTpaAdjIndicator) {
		this.insTpaAdjIndicator = insTpaAdjIndicator;
	}



	public Long getEmployeeAttorneyId() {
		return employeeAttorneyId;
	}



	public void setEmployeeAttorneyId(Long employeeAttorneyId) {
		this.employeeAttorneyId = employeeAttorneyId;
	}



	public Long getEmployeeAttorneyAddrId() {
		return employeeAttorneyAddrId;
	}



	public void setEmployeeAttorneyAddrId(Long employeeAttorneyAddrId) {
		this.employeeAttorneyAddrId = employeeAttorneyAddrId;
	}
	
	public Long getEmployerAttorneyId() {
		return employerAttorneyId;
	}



	public void setEmployerAttorneyId(Long employerAttorneyId) {
		this.employerAttorneyId = employerAttorneyId;
	}



	public Long getEmployerAttorneyAddrId() {
		return employerAttorneyAddrId;
	}



	public void setEmployerAttorneyAddrId(Long employerAttorneyAddrId) {
		this.employerAttorneyAddrId = employerAttorneyAddrId;
	}



	public Long getClaimTranNumber() {
		return claimTranNumber;
	}



	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}



	public Long getWorklistRequestId() {
		return worklistRequestId;
	}



	public void setWorklistRequestId(Long worklistRequestId) {
		this.worklistRequestId = worklistRequestId;
	}



	public Long getStatusOpenClosed() {
		return statusOpenClosed;
	}



	public void setStatusOpenClosed(Long statusOpenClosed) {
		this.statusOpenClosed = statusOpenClosed;
	}



	public String getAssignedReassigned() {
		return assignedReassigned;
	}



	public void setAssignedReassigned(String assignedReassigned) {
		this.assignedReassigned = assignedReassigned;
	}



	public String getAssignedWorklist() {
		return assignedWorklist;
	}



	public void setAssignedWorklist(String assignedWorklist) {
		this.assignedWorklist = assignedWorklist;
	}



	public String getAssignedMediator() {
		return assignedMediator;
	}



	public void setAssignedMediator(String assignedMediator) {
		this.assignedMediator = assignedMediator;
	}



	public String getAssignedSpecialist() {
		return assignedSpecialist;
	}



	public void setAssignedSpecialist(String assignedSpecialist) {
		this.assignedSpecialist = assignedSpecialist;
	}



	public String getassignedOmbudsmanId() {
		return assignedOmbudsmanId;
	}



	public void setassignedOmbudsmanId(String assignedOmbudsmanId) {
		this.assignedOmbudsmanId = assignedOmbudsmanId;
	}



	public String getAssignedJudge() {
		return assignedJudge;
	}



	public void setAssignedJudge(String assignedJudge) {
		this.assignedJudge = assignedJudge;
	}



	public Date getAssignedDate() {
		return assignedDate;
	}



	public void setAssignedDate(Date assignedDate) {
		this.assignedDate = assignedDate;
	}



	public Date getWorklistCloseDate() {
		return worklistCloseDate;
	}



	public void setWorklistCloseDate(Date worklistCloseDate) {
		this.worklistCloseDate = worklistCloseDate;
	}



	public String getLastEventDescr() {
		return lastEventDescr;
	}



	public void setLastEventDescr(String lastEventDescr) {
		this.lastEventDescr = lastEventDescr;
	}



	public Date getLastEventDate() {
		return lastEventDate;
	}



	public void setLastEventDate(Date lastEventDate) {
		this.lastEventDate = lastEventDate;
	}



	public Long getEmployeeId() {
		return employeeId;
	}



	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}



	public Integer getFindingInsurance() {
		return findingInsurance;
	}



	public void setFindingInsurance(Integer findingInsurance) {
		this.findingInsurance = findingInsurance;
	}



	public Long getStEmpClaim() {
		return stEmpClaim;
	}



	public void setStEmpClaim(Long stEmpClaim) {
		this.stEmpClaim = stEmpClaim;
	}



	public Long getSecurityId() {
		return securityId;
	}



	public void setSecurityId(Long securityId) {
		this.securityId = securityId;
	}



	public String getUserId() {
		return userId;
	}



	public void setUserId(String userId) {
		this.userId = userId;
	}



	public String getError() {
		return error;
	}



	public void setError(String error) {
		this.error = error;
	}



	public Boolean getSuccess() {
		return success;
	}



	public void setSuccess(Boolean success) {
		this.success = success;
	}



	public String getAction() {
		return action;
	}



	public void setAction(String action) {
		this.action = action;
	}

	public Long getRsaId() {
		return rsaId;
	}



	public void setRsaId(Long rsaId) {
		this.rsaId = rsaId;
	}



	public byte[] getAttachmentContent() {
		return attachmentContent;
	}



	public void setAttachmentContent(byte[] attachmentContent) {
		this.attachmentContent = attachmentContent;
	}



	public String getFielName() {
		return fielName;
	}



	public void setFielName(String fielName) {
		this.fielName = fielName;
	}



	public String getFormTypeDesc() {
		return formTypeDesc;
	}



	public void setFormTypeDesc(String formTypeDesc) {
		this.formTypeDesc = formTypeDesc;
	}



	public String getFormTypeId() {
		return formTypeId;
	}



	public void setFormTypeId(String formTypeId) {
		this.formTypeId = formTypeId;
	}



	public String getWcTypeId() {
		return wcTypeId;
	}



	public void setWcTypeId(String wcTypeId) {
		this.wcTypeId = wcTypeId;
	}



	public String getWcTypeDesc() {
		return wcTypeDesc;
	}



	public void setWcTypeDesc(String wcTypeDesc) {
		this.wcTypeDesc = wcTypeDesc;
	}



	public String getWcSubTypeId() {
		return wcSubTypeId;
	}



	public void setWcSubTypeId(String wcSubTypeId) {
		this.wcSubTypeId = wcSubTypeId;
	}



	public String getWcSubTypeDesc() {
		return wcSubTypeDesc;
	}



	public void setWcSubTypeDesc(String wcSubTypeDesc) {
		this.wcSubTypeDesc = wcSubTypeDesc;
	}



	public String getAttachSSN() {
		return attachSSN;
	}



	public void setAttachSSN(String attachSSN) {
		this.attachSSN = attachSSN;
	}

	@Override
	public String toString() {
		return "WorklistFormEntry [currentDate=" + currentDate + ", userFirstName=" + userFirstName
				+ ", userMiddleInitial=" + userMiddleInitial + ", userLastName=" + userLastName + ", receivedDate="
				+ receivedDate + ", formType=" + formType + ", claimantSsn=" + claimantSsn + ", claimantFirstName="
				+ claimantFirstName + ", claimantMiddleInitial=" + claimantMiddleInitial + ", claimantLastName="
				+ claimantLastName + ", claimantAddress1=" + claimantAddress1 + ", claimantAddress2=" + claimantAddress2
				+ ", claimantCity=" + claimantCity + ", claimantStateCode=" + claimantStateCode + ", claimantZip1="
				+ claimantZip1 + ", claimantZip2=" + claimantZip2 + ", claimantCountyCode=" + claimantCountyCode
				+ ", claimantMobilePhone=" + claimantMobilePhone + ", claimantWorkPhone=" + claimantWorkPhone
				+ ", claimantHomePhone=" + claimantHomePhone + ", claimantFax=" + claimantFax + ", claimantServiceBy="
				+ claimantServiceBy + ", clmNoteInSpanish=" + clmNoteInSpanish + ", claimantEmail=" + claimantEmail
				+ ", claimantDOB=" + claimantDOB
				+ ", eeAttyNoteInSpanish=" + eeAttyNoteInSpanish + ", eeStateAttorney=" + eeStateAttorney
				+ ", eeAttyName=" + eeAttyName + ", eeAttyAddress1=" + eeAttyAddress1 + ", eeAttyAddress2="
				+ eeAttyAddress2 + ", eeAttyCity=" + eeAttyCity + ", eeAttyStateCode=" + eeAttyStateCode
				+ ", eeAttyZip1=" + eeAttyZip1 + ", eeAttyZip2=" + eeAttyZip2 + ", eeAttyCountyCode=" + eeAttyCountyCode
				+ ", eeAttyMobilePhone=" + eeAttyMobilePhone + ", eeAttyWorkPhone=" + eeAttyWorkPhone
				+ ", eeAttyHomePhone=" + eeAttyHomePhone + ", eeAttyFax=" + eeAttyFax + ", eeAttyServiceBy="
				+ eeAttyServiceBy + ", eeAttyEmail=" + eeAttyEmail + ", eeAttyOffcCntct=" + eeAttyOffcCntct
				+ ", eeAttyOffCntcSrvcBy=" + eeAttyOffCntcSrvcBy + ", eeAttyOffCntcEmail=" + eeAttyOffCntcEmail
				+ ", eeAttyOffCntcHomeNo=" + eeAttyOffCntcHomeNo + ", eeAttyOffCntcMobilePhNo=" + eeAttyOffCntcMobilePhNo
				+ ", eeAttyOffCntcFaxNo=" + eeAttyOffCntcFaxNo + ", eeAttyOffCntcWorkNo=" + eeAttyOffCntcWorkNo
				+ ", erNoteInSpanish=" + erNoteInSpanish
				+ ", employerName=" + employerName + ", erAddress1=" + erAddress1 + ", erAddress2=" + erAddress2
				+ ", erCity=" + erCity + ", erStateCode=" + erStateCode + ", erZip1=" + erZip1 + ", erZip2=" + erZip2
				+ ", erCountyCode=" + erCountyCode + ", erMobilePhone=" + erMobilePhone + ", erWorkPhone=" + erWorkPhone
				+ ", erHomePhone=" + erHomePhone + ", erFax=" + erFax + ", erServiceBy=" + erServiceBy 
				+ ", erEmail=" + erEmail + ", erAttyNoteInSpanish=" + erAttyNoteInSpanish 
				+ ", erAttyName=" + erAttyName  + ", erAttyAddress1=" + erAttyAddress1 + ", erAttyAddress2="
				+ erAttyAddress2 + ", erAttyCity=" + erAttyCity + ", erAttyStateCode=" + erAttyStateCode
				+ ", erAttyZip1=" + erAttyZip1 + ", erAttyZip2=" + erAttyZip2 + ", erAttyCountyCode=" + erAttyCountyCode
				+ ", erAttyMobilePhone=" + erAttyMobilePhone + ", erAttyWorkPhone=" + erAttyWorkPhone
				+ ", erAttyHomePhone=" + erAttyHomePhone + ", erAttyFax=" + erAttyFax + ", erAttyServiceBy="
				+ erAttyServiceBy + ", erAttyEmail=" + erAttyEmail + ", erStateAttorney=" + erStateAttorney 
				+ ", erAttyOffcCntct=" + erAttyOffcCntct + ", erAttyOffCntcSrvcBy=" + erAttyOffCntcSrvcBy 
				+ ", erAttyOffCntcEmail=" + erAttyOffCntcEmail + ", erAttyOffCntcHomeNo=" + erAttyOffCntcHomeNo
				+ ", erAttyOffCntcMobilePhNo=" + erAttyOffCntcMobilePhNo + ", erAttyOffCntcFaxNo=" + erAttyOffCntcFaxNo
				+ ", erAttyOffCntcWorkNo=" + erAttyOffCntcWorkNo + ", carrierName=" + carrierName
				+ ", carrierAddress1=" + carrierAddress1 + ", carrierAddress2=" + carrierAddress2 + ", carrierCity="
				+ carrierCity + ", carrierStateCode=" + carrierStateCode + ", carrierZip1=" + carrierZip1
				+ ", carrierZip2=" + carrierZip2 + ", carrierCountyCode=" + carrierCountyCode + ", carrierMobilePhone="
				+ carrierMobilePhone + ", carrierWorkPhone=" + carrierWorkPhone + ", carrierHomePhone="
				+ carrierHomePhone + ", carrierFax=" + carrierFax + ", carrierServiceBy=" + carrierServiceBy
				+ ", carrierEmail=" + carrierEmail + ", carrierAdjusterName=" + carrierAdjusterName
				+ ", carrierAdjusterAddress1=" + carrierAdjusterAddress1 + ", carrierAdjusterAddress2="
				+ carrierAdjusterAddress2 + ", carrierAdjusterCity=" + carrierAdjusterCity
				+ ", carrierAdjusterStateCode=" + carrierAdjusterStateCode + ", carrierAdjusterZip1="
				+ carrierAdjusterZip1 + ", carrierAdjusterZip2=" + carrierAdjusterZip2 + ", carrierAdjusterCountyCode="
				+ carrierAdjusterCountyCode + ", carrierAdjusterMobilePhone=" + carrierAdjusterMobilePhone
				+ ", carrierAdjusterWorkPhone=" + carrierAdjusterWorkPhone + ", carrierAdjusterHomePhone="
				+ carrierAdjusterHomePhone + ", carrierAdjusterFax=" + carrierAdjusterFax
				+ ", carrierAdjusterServiceBy=" + carrierAdjusterServiceBy + ", carrierAdjusterEmail="
				+ carrierAdjusterEmail + ", tpaName=" + tpaName + ", tpaAddress1=" + tpaAddress1 + ", tpaAddress2="
				+ tpaAddress2 + ", tpaCity=" + tpaCity + ", tpaStateCode=" + tpaStateCode + ", tpaZip1=" + tpaZip1
				+ ", tpaZip2=" + tpaZip2 + ", tpaCountyCode=" + tpaCountyCode + ", tpaMobilePhone=" + tpaMobilePhone
				+ ", tpaWorkPhone=" + tpaWorkPhone + ", tpaHomePhone=" + tpaHomePhone + ", tpaFax=" + tpaFax
				+ ", tpaServiceBy=" + tpaServiceBy + ", tpaEmail=" + tpaEmail + ", tpaAdjusterName=" + tpaAdjusterName
				+ ", tpaAdjusterAddress1=" + tpaAdjusterAddress1 + ", tpaAdjusterAddress2=" + tpaAdjusterAddress2
				+ ", tpaAdjusterCity=" + tpaAdjusterCity + ", tpaAdjusterStateCode=" + tpaAdjusterStateCode
				+ ", tpaAdjusterZip1=" + tpaAdjusterZip1 + ", tpaAdjusterZip2=" + tpaAdjusterZip2
				+ ", tpaAdjusterCountyCode=" + tpaAdjusterCountyCode + ", tpaAdjusterMobilePhone="
				+ tpaAdjusterMobilePhone + ", tpaAdjusterWorkPhone=" + tpaAdjusterWorkPhone + ", tpaAdjusterHomePhone="
				+ tpaAdjusterHomePhone + ", tpaAdjusterFax=" + tpaAdjusterFax + ", tpaAdjusterServiceBy="
				+ tpaAdjusterServiceBy + ", tpaAdjusterEmail=" + tpaAdjusterEmail + ", rfaNumber=" + rfaNumber
				+ ", docketNumber=" + docketNumber + ", stateFileNumber=" + stateFileNumber + ", stateFileYear="
				+ stateFileYear + ", previousOMB=" + previousOMB + ", dateOfInjury=" + dateOfInjury
				+ ", locationOfInjury=" + locationOfInjury + ", assignedLocation=" + assignedLocation
				+ ", locationAddress1=" + locationAddress1 + ", locationAddress2=" + locationAddress2
				+ ", locationCity=" + locationCity + ", locationStateCode=" + locationStateCode + ", locationZip1="
				+ locationZip1 + ", locationZip2=" + locationZip2 + ", locationCountyCode=" + locationCountyCode
				+ ", benefitType=" + benefitType + ", beneTypeTextBox=" + beneTypeTextBox 
				+ ", followupRequiredOMB=" + followupRequiredOMB + ", contactModeOMB=" + contactModeOMB 
				+ ", cntcModeOMBtextBox=" + cntcModeOMBtextBox + ", reasonForCallOMB=" + reasonForCallOMB 
				+ ", rsnForCallOMBtextBox=" + rsnForCallOMBtextBox + ", employerId=" + employerId
				+ ", employerAddrId=" + employerAddrId + ", tpaAddrId=" + tpaAddrId 
				+ ", carrierId=" + carrierId + ", carrierFein=" + carrierFein
				+ ", carrierAddrId=" + carrierAddrId + ", carrierAdjusterId=" + carrierAdjusterId + ", carrierIndvAdjusterId="
				+ carrierIndvAdjusterId + ", claimId=" + claimId + ", tpaId=" + tpaId + ", tpaFein=" + tpaFein
				+ ", tpaAdjusterId=" + tpaAdjusterId + ", tpaIndvAdjusterId=" + tpaIndvAdjusterId
				+ ", employeeAttorneyId=" + employeeAttorneyId + ", employeeAttorneyAddrId=" + employeeAttorneyAddrId
				+ ", employerAttorneyId=" + employerAttorneyId + ", employerAttorneyAddrId=" + employerAttorneyAddrId
				+ ", claimTranNumber="
				+ claimTranNumber + ", worklistRequestId=" + worklistRequestId + ", statusOpenClosed="
				+ statusOpenClosed + ", assignedReassigned=" + assignedReassigned + ", assignedWorklist="
				+ assignedWorklist + ", assignedMediator=" + assignedMediator + ", assignedSpecialist="
				+ assignedSpecialist + ", assignedOmbudsmanId=" + assignedOmbudsmanId + ", assignedJudge="
				+ assignedJudge + ", assignedDate=" + assignedDate + ", worklistCloseDate=" + worklistCloseDate
				+ ", lastEventDescr=" + lastEventDescr + ", lastEventDate=" + lastEventDate 
				+ ", employeeId=" + employeeId + ", findingInsurance=" + findingInsurance 
				+ ", stEmpClaim=" + stEmpClaim + ", securityId=" + securityId
				+ ", userId=" + userId + ", error=" + error + ", success=" + success + ", action=" + action 
				+ ", rsaId=" + rsaId + ", attachmentContent="
				+ Arrays.toString(attachmentContent) + ", fielName=" + fielName + ", formTypeDesc=" + formTypeDesc
				+ ", formTypeId=" + formTypeId + ", wcTypeId=" + wcTypeId + ", wcTypeDesc=" + wcTypeDesc
				+ ", wcSubTypeId=" + wcSubTypeId + ", wcSubTypeDesc=" + wcSubTypeDesc + ", attachSSN=" + attachSSN
				+ ", insTpaAdjIndicator=" + insTpaAdjIndicator
				+ "]";
	}
	
}
