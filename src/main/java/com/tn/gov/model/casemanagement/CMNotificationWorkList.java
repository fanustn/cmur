package com.tn.gov.model.casemanagement;

import java.io.Serializable;

import com.tn.gov.entity.CMNotificationEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerLocationEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.CMThresholdEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;

public class CMNotificationWorkList implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private InjuryEntity injuryEntity;
	private ClaimantMasterEntity claimantMasterEntity;
	private EmployerAddressEntity employerAddressEntity;
	private EmployerMasterEntity employerMasterEntity;
	private  StateMasterEntity  stateMasterEntity;    
	private CarrierAddressEntity  carrierAddressEntity;  
	private TPAMasterAddressEntity tpaMasterAddressEntity; 
	private CMNotificationEntity cmNotificationEntity;
	private CMIndividualRegisterEntity cmIndividualRegisterEntity;
	private CMPrvrRegistrationEntity cmProviderRegisterEntity;
	private CMAdditionalDetailsEntity cmAdditionalDetailsEntity;
	private CarrierMasterEntity carrierMasterEntity;
	private EmployerLocationEntity employerLocationEntity;
	private CMThresholdEntity cmThresholdEntity;
	private String error;
	private boolean success;
	private String action;
	 

//	private String cltInjuryStateFileNumber;
//	private String cltInjuryStateFileYear;
//	private String cltInjuryEmployeSsn;
//	private String cltInjuryDateOfYear;
//	private String cltInjuryClaimTrnNUmber;
//	private String cltInjuryEmployeFirstName;
//	private String cltInjuryEmployeMidInitial;
//	private String cltInjuryEmployeLastName;
//	private String cltClimantId;
//	private String claimantAddress1;
//	private String claimantAddress2;
//	private String claimantCity;
//	private String claimantCounty;
//	private String claimantDateofBirth;
//	private String claimantFirstName;
//	private String claimantGender;
//	private String claimantLastName;
//	private String claimantMidInitial;
//	private String claimantOutSideCountry;
//	private String claimantPhone;
//	private String claimantSsn;
//	private String claimantStateCode;
//	private String claimantZip1;
//	private String claimantZip2;
//	private String claimantCloseDate;
//	private String claimantLastUpdateBy;
//	private String claimantDateLastUpdate;
//	private String claimantValidity;
//	private String cltClimantLastName;
//	private String cltInjuryInsuranceClaimNumber;
//	private String emtEmpFein;
//	private String cltInjuryEmployerAddressId;
//	private String cltInjuryClaimEmployerName;
//	private String emtEmployerAddressStreet1;
//	private String emtEmployerAddressStreet2;
//	private String emtEmployerAddressCityName;
//	private String emtStateAStreetName;
//	private String emtEmployerAddressZip1;
//	private String emtEmployerAddressZip2;
//	private String cltInjuryCarrierId;
//	private String cotCarrierAddressStreet1;
//	private String cotCarrierAddressStreet2;
//	private String cotCarrierAddressCityName;
//	private String emtStateBStreetName;
//	private String cotCarrierAddressZip1;
//	private String cotCarrierAddressZip2;
//	private String cltInjuryTpaId;
//	private String cotTpaAddressStreet1;
//	private String cotTpaAddressStreet2;
//	private String cotTpaAddressCityName;
//	private String emtStateCStreetName;
//	private String cotTpaAddressZip1;
//	private String cotTpaAddressZip2;
//	private String cltInjuryClaimSrce;
//	private String cltInjuryMdulId;
//	private String cltInjuryClaimState;
//	private String cltInjuryEmployerId;
//	private String cltInjuryCarrierAddressId;
//	private String cltInjuryTpaAddressId;
//	private String cltInjuryClaimantId;
//	private String cltClaimantClaimantId;
//	private String cltClaimantClaimantSsn;
//	private String cltInjuryC20FormState;
//	private String cltInjuryEdiFlg;

//	private String cmNoteId;
//	private String cmPrvrRgstCoName;
//	private String cmPrvrRgstRegisteredId;
//	private String cmPrvrRgststr1;
//	private String cmPrvrRgstCity;
//	private String cmPrvrRgststate;
//	private String cmPrvrRgstZip1;
//	private String cmPrvrRgstZip2;
//	private String cmPrvrRgstFaxNumber;
//	private String cmPrvrRgstPhoneNumber;
//	private String cmPrvrRgstEmail;
//	private String cmNoteHThrldcmnt;
//	private String cmNoteHRefDate;
//	private String cmNoteHDateStateRecieved;
//	private String cmNoteHDateFacetoFaceMtngHeld;
//	private String cmIndvHRegisteredId;
//	private String cmIndvHFirstName;
//	private String cmIndvHMidInitial;
//	private String cmIndvHLastName;
//	private String cmIndvHComment;
//	private String cmIndvRgstHSta;
//	private String cmNoteHRegisterNumber;
//	private String cmAdditionalDetailsCmNoteId;
//	private String cmAdditionalDetailsWhyClmReftoCm;
//	private String cmAdditionalDetailsOccupDemands;
//	private String cmAdditionalDetailsDateOfInjrJob;
//	private String cmAdditionalDetailsEmployeeCurrentWrkStatus;
//	private String cmAdditionalDetailsHighGradeCompleted;
//	private String cmAdditionalDetailsVocationalGoals;
//	private String cmAdditionalDetailsInterpreter;

	public CMThresholdEntity getCmThresholdEntity() {
		return cmThresholdEntity;
	}

	public void setCmThresholdEntity(CMThresholdEntity cmThresholdEntity) {
		this.cmThresholdEntity = cmThresholdEntity;
	}

	public InjuryEntity getInjuryEntity() {
		return injuryEntity;
	}

	public EmployerLocationEntity getEmployerLocationEntity() {
		return employerLocationEntity;
	}

	public void setEmployerLocationEntity(EmployerLocationEntity employerLocationEntity) {
		this.employerLocationEntity = employerLocationEntity;
	}

	public void setInjuryEntity(InjuryEntity injuryEntity) {
		this.injuryEntity = injuryEntity;
	}

	public ClaimantMasterEntity getClaimantMasterEntity() {
		return claimantMasterEntity;
	}

	public void setClaimantMasterEntity(ClaimantMasterEntity claimantMasterEntity) {
		this.claimantMasterEntity = claimantMasterEntity;
	}

	public EmployerAddressEntity getEmployerAddressEntity() {
		return employerAddressEntity;
	}

	public void setEmployerAddressEntity(EmployerAddressEntity employerAddressEntity) {
		this.employerAddressEntity = employerAddressEntity;
	}

	public EmployerMasterEntity getEmployerMasterEntity() {
		return employerMasterEntity;
	}

	public void setEmployerMasterEntity(EmployerMasterEntity employerMasterEntity) {
		this.employerMasterEntity = employerMasterEntity;
	}

	public StateMasterEntity getStateMasterEntity() {
		return stateMasterEntity;
	}

	public void setStateMasterEntity(StateMasterEntity stateMasterEntity) {
		this.stateMasterEntity = stateMasterEntity;
	}

	public CarrierAddressEntity getCarrierAddressEntity() {
		return carrierAddressEntity;
	}

	public void setCarrierAddressEntity(CarrierAddressEntity carrierAddressEntity) {
		this.carrierAddressEntity = carrierAddressEntity;
	}

	public TPAMasterAddressEntity getTpaMasterAddressEntity() {
		return tpaMasterAddressEntity;
	}

	public void setTpaMasterAddressEntity(TPAMasterAddressEntity tpaMasterAddressEntity) {
		this.tpaMasterAddressEntity = tpaMasterAddressEntity;
	}

	public CMNotificationEntity getCmNotificationEntity() {
		return cmNotificationEntity;
	}

	public void setCmNotificationEntity(CMNotificationEntity cmNotificationEntity) {
		this.cmNotificationEntity = cmNotificationEntity;
	}

	public CMIndividualRegisterEntity getCmIndividualRegisterEntity() {
		return cmIndividualRegisterEntity;
	}

	public void setCmIndividualRegisterEntity(CMIndividualRegisterEntity cmIndividualRegisterEntity) {
		this.cmIndividualRegisterEntity = cmIndividualRegisterEntity;
	}

	public CMPrvrRegistrationEntity getCmProviderRegisterEntity() {
		return cmProviderRegisterEntity;
	}

	public void setCmProviderRegisterEntity(CMPrvrRegistrationEntity cmProviderRegisterEntity) {
		this.cmProviderRegisterEntity = cmProviderRegisterEntity;
	}

	public CMAdditionalDetailsEntity getCmAdditionalDetailsEntity() {
		return cmAdditionalDetailsEntity;
	}

	public void setCmAdditionalDetailsEntity(CMAdditionalDetailsEntity cmAdditionalDetailsEntity) {
		this.cmAdditionalDetailsEntity = cmAdditionalDetailsEntity;
	}

	public CarrierMasterEntity getCarrierMasterEntity() {
		return carrierMasterEntity;
	}

	public void setCarrierMasterEntity(CarrierMasterEntity carrierMasterEntity) {
		this.carrierMasterEntity = carrierMasterEntity;
	}

	

//	public String getCmNoteId() {
//		return cmNoteId;
//	}
//
//	public void setCmNoteId(String cmNoteId) {
//		this.cmNoteId = cmNoteId;
//	}
//
//	public String getCmPrvrRgstCoName() {
//		return cmPrvrRgstCoName;
//	}
//
//	public void setCmPrvrRgstCoName(String cmPrvrRgstCoName) {
//		this.cmPrvrRgstCoName = cmPrvrRgstCoName;
//	}
//
//	public String getCmPrvrRgstRegisteredId() {
//		return cmPrvrRgstRegisteredId;
//	}
//
//	public void setCmPrvrRgstRegisteredId(String cmPrvrRgstRegisteredId) {
//		this.cmPrvrRgstRegisteredId = cmPrvrRgstRegisteredId;
//	}
//
//	public String getCmPrvrRgststr1() {
//		return cmPrvrRgststr1;
//	}
//
//	public void setCmPrvrRgststr1(String cmPrvrRgststr1) {
//		this.cmPrvrRgststr1 = cmPrvrRgststr1;
//	}
//
//	public String getCmPrvrRgstCity() {
//		return cmPrvrRgstCity;
//	}
//
//	public void setCmPrvrRgstCity(String cmRPrvrRgstCity) {
//		this.cmPrvrRgstCity = cmRPrvrRgstCity;
//	}
//
//	public String getCmPrvrRgststate() {
//		return cmPrvrRgststate;
//	}
//
//	public void setCmPrvrRgststate(String cmPrvrRgststate) {
//		this.cmPrvrRgststate = cmPrvrRgststate;
//	}
//
//	public String getCmPrvrRgstZip1() {
//		return cmPrvrRgstZip1;
//	}
//
//	public void setCmPrvrRgstZip1(String cmPrvrRgstZip1) {
//		this.cmPrvrRgstZip1 = cmPrvrRgstZip1;
//	}
//
//	public String getCmPrvrRgstZip2() {
//		return cmPrvrRgstZip2;
//	}
//
//	public void setCmPrvrRgstZip2(String cmPrvrRgstZip2) {
//		this.cmPrvrRgstZip2 = cmPrvrRgstZip2;
//	}
//
//	public String getCmPrvrRgstFaxNumber() {
//		return cmPrvrRgstFaxNumber;
//	}
//
//	public void setCmPrvrRgstFaxNumber(String cmPrvrRgstFaxNumber) {
//		this.cmPrvrRgstFaxNumber = cmPrvrRgstFaxNumber;
//	}
//
//	public String getCmPrvrRgstPhoneNumber() {
//		return cmPrvrRgstPhoneNumber;
//	}
//
//	public void setCmPrvrRgstPhoneNumber(String cmPrvrRgstPhoneNumber) {
//		this.cmPrvrRgstPhoneNumber = cmPrvrRgstPhoneNumber;
//	}
//
//	public String getCmPrvrRgstEmail() {
//		return cmPrvrRgstEmail;
//	}
//
//	public void setCmPrvrRgstEmail(String cmPrvrRgstEmail) {
//		this.cmPrvrRgstEmail = cmPrvrRgstEmail;
//	}
//
//	public String getCmNoteHThrldcmnt() {
//		return cmNoteHThrldcmnt;
//	}
//
//	public void setCmNoteHThrldcmnt(String cmNoteHThrldcmnt) {
//		this.cmNoteHThrldcmnt = cmNoteHThrldcmnt;
//	}
//
//	public String getCmNoteHRefDate() {
//		return cmNoteHRefDate;
//	}
//
//	public void setCmNoteHRefDate(String cmNoteHRefDate) {
//		this.cmNoteHRefDate = cmNoteHRefDate;
//	}
//
//	public String getCmNoteHDateStateRecieved() {
//		return cmNoteHDateStateRecieved;
//	}
//
//	public void setCmNoteHDateStateRecieved(String cmNoteHDateStateRecieved) {
//		this.cmNoteHDateStateRecieved = cmNoteHDateStateRecieved;
//	}
//
//	public String getCmNoteHDateFacetoFaceMtngHeld() {
//		return cmNoteHDateFacetoFaceMtngHeld;
//	}
//
//	public void setCmNoteHDateFacetoFaceMtngHeld(String cmNoteHDateFacetoFaceMtngHeld) {
//		this.cmNoteHDateFacetoFaceMtngHeld = cmNoteHDateFacetoFaceMtngHeld;
//	}
//
//	public String getCmIndvHRegisteredId() {
//		return cmIndvHRegisteredId;
//	}
//
//	public void setCmIndvHRegisteredId(String cmIndvHRegisteredId) {
//		this.cmIndvHRegisteredId = cmIndvHRegisteredId;
//	}
//
//	public String getCmIndvHFirstName() {
//		return cmIndvHFirstName;
//	}
//
//	public void setCmIndvHFirstName(String cmIndvHFirstName) {
//		this.cmIndvHFirstName = cmIndvHFirstName;
//	}
//
//	public String getCmIndvHMidInitial() {
//		return cmIndvHMidInitial;
//	}
//
//	public void setCmIndvHMidInitial(String cmIndvHMidInitial) {
//		this.cmIndvHMidInitial = cmIndvHMidInitial;
//	}
//
//	public String getCmIndvHLastName() {
//		return cmIndvHLastName;
//	}
//
//	public void setCmIndvHLastName(String cmIndvHLastName) {
//		this.cmIndvHLastName = cmIndvHLastName;
//	}
//
//	public String getCmIndvHComment() {
//		return cmIndvHComment;
//	}
//
//	public void setCmIndvHComment(String cmIndvHComment) {
//		this.cmIndvHComment = cmIndvHComment;
//	}
//
//	public String getCmNoteHRegisterNumber() {
//		return cmNoteHRegisterNumber;
//	}
//
//	public void setCmNoteHRegisterNumber(String cmNoteHRegisterNumber) {
//		this.cmNoteHRegisterNumber = cmNoteHRegisterNumber;
//	}
//
//	public String getCmAdditionalDetailsCmNoteId() {
//		return cmAdditionalDetailsCmNoteId;
//	}
//
//	public void setCmAdditionalDetailsCmNoteId(String cmAdditionalDetailsCmNoteId) {
//		this.cmAdditionalDetailsCmNoteId = cmAdditionalDetailsCmNoteId;
//	}
//
//	public String getCmAdditionalDetailsWhyClmReftoCm() {
//		return cmAdditionalDetailsWhyClmReftoCm;
//	}
//
//	public void setCmAdditionalDetailsWhyClmReftoCm(String cmAdditionalDetailsWhyClmReftoCm) {
//		this.cmAdditionalDetailsWhyClmReftoCm = cmAdditionalDetailsWhyClmReftoCm;
//	}
//
//	public String getCmAdditionalDetailsOccupDemands() {
//		return cmAdditionalDetailsOccupDemands;
//	}
//
//	public void setCmAdditionalDetailsOccupDemands(String cmAdditionalDetailsOccupDemands) {
//		this.cmAdditionalDetailsOccupDemands = cmAdditionalDetailsOccupDemands;
//	}
//
//	public String getCmAdditionalDetailsDateOfInjrJob() {
//		return cmAdditionalDetailsDateOfInjrJob;
//	}
//
//	public void setCmAdditionalDetailsDateOfInjrJob(String cmAdditionalDetailsDateOfInjrJob) {
//		this.cmAdditionalDetailsDateOfInjrJob = cmAdditionalDetailsDateOfInjrJob;
//	}
//
//	public String getCmIndvRgstHSta() {
//		return cmIndvRgstHSta;
//	}
//
//	public void setCmIndvRgstHSta(String cmIndvRgstHSta) {
//		this.cmIndvRgstHSta = cmIndvRgstHSta;
//	}
//
//	public String getCmAdditionalDetailsEmployeeCurrentWrkStatus() {
//		return cmAdditionalDetailsEmployeeCurrentWrkStatus;
//	}
//
//	public void setCmAdditionalDetailsEmployeeCurrentWrkStatus(String cmAdditionalDetailsEmployeeCurrentWrkStatus) {
//		this.cmAdditionalDetailsEmployeeCurrentWrkStatus = cmAdditionalDetailsEmployeeCurrentWrkStatus;
//	}
//
//	public String getCmAdditionalDetailsHighGradeCompleted() {
//		return cmAdditionalDetailsHighGradeCompleted;
//	}
//
//	public void setCmAdditionalDetailsHighGradeCompleted(String cmAdditionalDetailsHighGradeCompleted) {
//		this.cmAdditionalDetailsHighGradeCompleted = cmAdditionalDetailsHighGradeCompleted;
//	}
//
//	public String getCmAdditionalDetailsVocationalGoals() {
//		return cmAdditionalDetailsVocationalGoals;
//	}
//
//	public void setCmAdditionalDetailsVocationalGoals(String cmAdditionalDetailsVocationalGoals) {
//		this.cmAdditionalDetailsVocationalGoals = cmAdditionalDetailsVocationalGoals;
//	}
//
//	public String getCmAdditionalDetailsInterpreter() {
//		return cmAdditionalDetailsInterpreter;
//	}
//
//	public void setCmAdditionalDetailsInterpreter(String cmAdditionalDetailsInterpreter) {
//		this.cmAdditionalDetailsInterpreter = cmAdditionalDetailsInterpreter;
//	}

	
//	public String getCltInjuryStateFileNumber() {
//		return cltInjuryStateFileNumber;
//	}
//
//	public void setCltInjuryStateFileNumber(String cltInjuryStateFileNumber) {
//		this.cltInjuryStateFileNumber = cltInjuryStateFileNumber;
//	}
//
//	public String getCltInjuryStateFileYear() {
//		return cltInjuryStateFileYear;
//	}
//
//	public void setCltInjuryStateFileYear(String cltInjuryStateFileYear) {
//		this.cltInjuryStateFileYear = cltInjuryStateFileYear;
//	}
//
//	public String getCltInjuryEmployeSsn() {
//		return cltInjuryEmployeSsn;
//	}
//
//	public void setCltInjuryEmployeSsn(String cltInjuryEmployeSsn) {
//		this.cltInjuryEmployeSsn = cltInjuryEmployeSsn;
//	}
//
//	public String getCltInjuryDateOfYear() {
//		return cltInjuryDateOfYear;
//	}
//
//	public void setCltInjuryDateOfYear(String cltInjuryDateOfYear) {
//		this.cltInjuryDateOfYear = cltInjuryDateOfYear;
//	}
//
//	public String getCltInjuryClaimTrnNUmber() {
//		return cltInjuryClaimTrnNUmber;
//	}
//
//	public void setCltInjuryClaimTrnNUmber(String cltInjuryClaimTrnNUmber) {
//		this.cltInjuryClaimTrnNUmber = cltInjuryClaimTrnNUmber;
//	}
//
//	public String getCltInjuryEmployeFirstName() {
//		return cltInjuryEmployeFirstName;
//	}
//
//	public void setCltInjuryEmployeFirstName(String cltInjuryEmployeFirstName) {
//		this.cltInjuryEmployeFirstName = cltInjuryEmployeFirstName;
//	}
//
//	public String getCltInjuryEmployeMidInitial() {
//		return cltInjuryEmployeMidInitial;
//	}
//
//	public void setCltInjuryEmployeMidInitial(String cltInjuryEmployeMidInitial) {
//		this.cltInjuryEmployeMidInitial = cltInjuryEmployeMidInitial;
//	}
//
//	public String getCltInjuryEmployeLastName() {
//		return cltInjuryEmployeLastName;
//	}
//
//	public void setCltInjuryEmployeLastName(String cltInjuryEmployeLastName) {
//		this.cltInjuryEmployeLastName = cltInjuryEmployeLastName;
//	}
//
//	public String getClaimantAddress1() {
//		return claimantAddress1;
//	}
//
//	public void setClaimantAddress1(String claimantAddress1) {
//		this.claimantAddress1 = claimantAddress1;
//	}
//
//	public String getClaimantAddress2() {
//		return claimantAddress2;
//	}
//
//	public void setClaimantAddress2(String claimantAddress2) {
//		this.claimantAddress2 = claimantAddress2;
//	}
//
//	public String getClaimantCity() {
//		return claimantCity;
//	}
//
//	public void setClaimantCity(String claimantCity) {
//		this.claimantCity = claimantCity;
//	}
//
//	public String getClaimantCounty() {
//		return claimantCounty;
//	}
//
//	public void setClaimantCounty(String claimantCounty) {
//		this.claimantCounty = claimantCounty;
//	}
//
//	public String getClaimantDateofBirth() {
//		return claimantDateofBirth;
//	}
//
//	public void setClaimantDateofBirth(String claimantDateofBirth) {
//		this.claimantDateofBirth = claimantDateofBirth;
//	}
//
//	public String getClaimantFirstName() {
//		return claimantFirstName;
//	}
//
//	public void setClaimantFirstName(String claimantFirstName) {
//		this.claimantFirstName = claimantFirstName;
//	}
//
//	public String getClaimantGender() {
//		return claimantGender;
//	}
//
//	public void setClaimantGender(String claimantGender) {
//		this.claimantGender = claimantGender;
//	}
//
//	public String getClaimantLastName() {
//		return claimantLastName;
//	}
//
//	public void setClaimantLastName(String claimantLastName) {
//		this.claimantLastName = claimantLastName;
//	}
//
//	public String getClaimantMidInitial() {
//		return claimantMidInitial;
//	}
//
//	public void setClaimantMidInitial(String claimantMidInitial) {
//		this.claimantMidInitial = claimantMidInitial;
//	}
//
//	public String getClaimantOutSideCountry() {
//		return claimantOutSideCountry;
//	}
//
//	public void setClaimantOutSideCountry(String claimantOutSideCountry) {
//		this.claimantOutSideCountry = claimantOutSideCountry;
//	}
//
//	public String getClaimantPhone() {
//		return claimantPhone;
//	}
//
//	public void setClaimantPhone(String claimantPhone) {
//		this.claimantPhone = claimantPhone;
//	}
//
//	public String getClaimantSsn() {
//		return claimantSsn;
//	}
//
//	public void setClaimantSsn(String claimantSsn) {
//		this.claimantSsn = claimantSsn;
//	}
//
//	public String getClaimantStateCode() {
//		return claimantStateCode;
//	}
//
//	public void setClaimantStateCode(String claimantStateCode) {
//		this.claimantStateCode = claimantStateCode;
//	}
//
//	public String getClaimantZip1() {
//		return claimantZip1;
//	}
//
//	public void setClaimantZip1(String claimantZip1) {
//		this.claimantZip1 = claimantZip1;
//	}
//
//	public String getClaimantZip2() {
//		return claimantZip2;
//	}
//
//	public void setClaimantZip2(String claimantZip2) {
//		this.claimantZip2 = claimantZip2;
//	}
//
//	public String getClaimantCloseDate() {
//		return claimantCloseDate;
//	}
//
//	public void setClaimantCloseDate(String claimantCloseDate) {
//		this.claimantCloseDate = claimantCloseDate;
//	}
//
//	public String getClaimantLastUpdateBy() {
//		return claimantLastUpdateBy;
//	}
//
//	public void setClaimantLastUpdateBy(String claimantLastUpdateBy) {
//		this.claimantLastUpdateBy = claimantLastUpdateBy;
//	}
//
//	public String getClaimantDateLastUpdate() {
//		return claimantDateLastUpdate;
//	}
//
//	public void setClaimantDateLastUpdate(String claimantDateLastUpdate) {
//		this.claimantDateLastUpdate = claimantDateLastUpdate;
//	}
//
//	public String getClaimantValidity() {
//		return claimantValidity;
//	}
//
//	public void setClaimantValidity(String claimantValidity) {
//		this.claimantValidity = claimantValidity;
//	}
//
//	public String getCltClimantLastName() {
//		return cltClimantLastName;
//	}
//
//	public void setCltClimantLastName(String cltClimantLastName) {
//		this.cltClimantLastName = cltClimantLastName;
//	}
//
//	public String getCltInjuryInsuranceClaimNumber() {
//		return cltInjuryInsuranceClaimNumber;
//	}
//
//	public void setCltInjuryInsuranceClaimNumber(String cltInjuryInsuranceClaimNumber) {
//		this.cltInjuryInsuranceClaimNumber = cltInjuryInsuranceClaimNumber;
//	}
//
//	public String getEmtEmpFein() {
//		return emtEmpFein;
//	}
//
//	public void setEmtEmpFein(String emtEmpFein) {
//		this.emtEmpFein = emtEmpFein;
//	}

//	public String getCltInjuryEmployerAddressId() {
//		return cltInjuryEmployerAddressId;
//	}
//
//	public void setCltInjuryEmployerAddressId(String cltInjuryEmployerAddressId) {
//		this.cltInjuryEmployerAddressId = cltInjuryEmployerAddressId;
//	}
//
//	public String getCltInjuryClaimEmployerName() {
//		return cltInjuryClaimEmployerName;
//	}
//
//	public void setCltInjuryClaimEmployerName(String cltInjuryClaimEmployerName) {
//		this.cltInjuryClaimEmployerName = cltInjuryClaimEmployerName;
//	}
//
//	public String getEmtEmployerAddressStreet1() {
//		return emtEmployerAddressStreet1;
//	}
//
//	public void setEmtEmployerAddressStreet1(String emtEmployerAddressStreet1) {
//		this.emtEmployerAddressStreet1 = emtEmployerAddressStreet1;
//	}
//
//	public String getEmtEmployerAddressStreet2() {
//		return emtEmployerAddressStreet2;
//	}
//
//	public void setEmtEmployerAddressStreet2(String emtEmployerAddressStreet2) {
//		this.emtEmployerAddressStreet2 = emtEmployerAddressStreet2;
//	}
//
//	public String getEmtEmployerAddressCityName() {
//		return emtEmployerAddressCityName;
//	}
//
//	public void setEmtEmployerAddressCityName(String emtEmployerAddressCityName) {
//		this.emtEmployerAddressCityName = emtEmployerAddressCityName;
//	}
//
//	public String getEmtStateAStreetName() {
//		return emtStateAStreetName;
//	}
//
//	public void setEmtStateAStreetName(String emtStateAStreetName) {
//		this.emtStateAStreetName = emtStateAStreetName;
//	}
//
//	public String getEmtEmployerAddressZip1() {
//		return emtEmployerAddressZip1;
//	}
//
//	public void setEmtEmployerAddressZip1(String emtEmployerAddressZip1) {
//		this.emtEmployerAddressZip1 = emtEmployerAddressZip1;
//	}
//
//	public String getemtEmployerAddressZip2() {
//		return emtEmployerAddressZip2;
//	}
//
//	public void setemtEmployerAddressZip2(String emtEmployerAddressZip2) {
//		this.emtEmployerAddressZip2 = emtEmployerAddressZip2;
//	}
//
//	public String getCltInjuryCarrierId() {
//		return cltInjuryCarrierId;
//	}
//
//	public void setCltInjuryCarrierId(String cltInjuryCarrierId) {
//		this.cltInjuryCarrierId = cltInjuryCarrierId;
//	}
//
//	public String getCotCarrierAddressStreet1() {
//		return cotCarrierAddressStreet1;
//	}
//
//	public void setCotCarrierAddressStreet1(String cotCarrierAddressStreet1) {
//		this.cotCarrierAddressStreet1 = cotCarrierAddressStreet1;
//	}
//
//	public String getCotCarrierAddressStreet2() {
//		return cotCarrierAddressStreet2;
//	}
//
//	public void setCotCarrierAddressStreet2(String cotCarrierAddressStreet2) {
//		this.cotCarrierAddressStreet2 = cotCarrierAddressStreet2;
//	}
//
//	public String getCotCarrierAddressCityName() {
//		return cotCarrierAddressCityName;
//	}
//
//	public void setCotCarrierAddressCityName(String cotCarrierAddressCityName) {
//		this.cotCarrierAddressCityName = cotCarrierAddressCityName;
//	}
//
//	public String getEmtStateBStreetName() {
//		return emtStateBStreetName;
//	}
//
//	public void setEmtStateBStreetName(String emtStateBStreetName) {
//		this.emtStateBStreetName = emtStateBStreetName;
//	}
//
//	public String getCotCarrierAddressZip1() {
//		return cotCarrierAddressZip1;
//	}
//
//	public void setCotCarrierAddressZip1(String cotCarrierAddressZip1) {
//		this.cotCarrierAddressZip1 = cotCarrierAddressZip1;
//	}
//
//	public String getCotCarrierAddressZip2() {
//		return cotCarrierAddressZip2;
//	}
//
//	public void setCotCarrierAddressZip2(String cotCarrierAddressZip2) {
//		this.cotCarrierAddressZip2 = cotCarrierAddressZip2;
//	}
//
//	public String getCltInjuryTpaId() {
//		return cltInjuryTpaId;
//	}
//
//	public void setCltInjuryTpaId(String cltInjuryTpaId) {
//		this.cltInjuryTpaId = cltInjuryTpaId;
//	}
//
//	public String getCotTpaAddressStreet1() {
//		return cotTpaAddressStreet1;
//	}
//
//	public void setCotTpaAddressStreet1(String cotTpaAddressStreet1) {
//		this.cotTpaAddressStreet1 = cotTpaAddressStreet1;
//	}
//
//	public String getCotTpaAddressStreet2() {
//		return cotTpaAddressStreet2;
//	}
//
//	public void setCotTpaAddressStreet2(String cotTpaAddressStreet2) {
//		this.cotTpaAddressStreet2 = cotTpaAddressStreet2;
//	}
//
//	public String getCotTpaAddressCityName() {
//		return cotTpaAddressCityName;
//	}
//
//	public void setCotTpaAddressCityName(String cotTpaAddressCityName) {
//		this.cotTpaAddressCityName = cotTpaAddressCityName;
//	}
//
//	public String getEmtStateCStreetName() {
//		return emtStateCStreetName;
//	}
//
//	public void setEmtStateCStreetName(String emtStateCStreetName) {
//		this.emtStateCStreetName = emtStateCStreetName;
//	}
//
//	public String getCotTpaAddressZip1() {
//		return cotTpaAddressZip1;
//	}
//
//	public void setCotTpaAddressZip1(String cotTpaAddressZip1) {
//		this.cotTpaAddressZip1 = cotTpaAddressZip1;
//	}
//
//	public String getCotTpaAddressZip2() {
//		return cotTpaAddressZip2;
//	}
//
//	public void setCotTpaAddressZip2(String cotTpaAddressZip2) {
//		this.cotTpaAddressZip2 = cotTpaAddressZip2;
//	}
//
//	public String getCltInjuryClaimSrce() {
//		return cltInjuryClaimSrce;
//	}
//
//	public void setCltInjuryClaimSrce(String cltInjuryClaimSrce) {
//		this.cltInjuryClaimSrce = cltInjuryClaimSrce;
//	}
//
//	public String getCltInjuryMdulId() {
//		return cltInjuryMdulId;
//	}
//
//	public void setCltInjuryMdulId(String cltInjuryMdulId) {
//		this.cltInjuryMdulId = cltInjuryMdulId;
//	}
//
//	public String getCltInjuryClaimState() {
//		return cltInjuryClaimState;
//	}
//
//	public void setCltInjuryClaimState(String cltInjuryClaimState) {
//		this.cltInjuryClaimState = cltInjuryClaimState;
//	}
//
//	public String getCltInjuryEmployerId() {
//		return cltInjuryEmployerId;
//	}
//
//	public void setCltInjuryEmployerId(String cltInjuryEmployerId) {
//		this.cltInjuryEmployerId = cltInjuryEmployerId;
//	}
//
//	public String getCltInjuryCarrierAddressId() {
//		return cltInjuryCarrierAddressId;
//	}
//
//	public void setCltInjuryCarrierAddressId(String cltInjuryCarrierAddressId) {
//		this.cltInjuryCarrierAddressId = cltInjuryCarrierAddressId;
//	}
//
//	public String getCltInjuryTpaAddressId() {
//		return cltInjuryTpaAddressId;
//	}
//
//	public void setCltInjuryTpaAddressId(String cltInjuryTpaAddressId) {
//		this.cltInjuryTpaAddressId = cltInjuryTpaAddressId;
//	}
//
//	public String getCltInjuryClaimantId() {
//		return cltInjuryClaimantId;
//	}
//
//	public void setCltInjuryClaimantId(String cltInjuryClaimantId) {
//		this.cltInjuryClaimantId = cltInjuryClaimantId;
//	}
//
//	public String getCltClaimantClaimantId() {
//		return cltClaimantClaimantId;
//	}
//
//	public void setCltClaimantClaimantId(String cltClaimantClaimantId) {
//		this.cltClaimantClaimantId = cltClaimantClaimantId;
//	}
//
//	public String getCltClaimantClaimantSsn() {
//		return cltClaimantClaimantSsn;
//	}
//
//	public void setCltClaimantClaimantSsn(String cltClaimantClaimantSsn) {
//		this.cltClaimantClaimantSsn = cltClaimantClaimantSsn;
//	}
//
//	public String getCltInjuryC20FormState() {
//		return cltInjuryC20FormState;
//	}
//
//	public void setCltInjuryC20FormState(String cltInjuryC20FormState) {
//		this.cltInjuryC20FormState = cltInjuryC20FormState;
//	}
//
//	public String getCltInjuryEdiFlg() {
//		return cltInjuryEdiFlg;
//	}
//
//	public void setCltInjuryEdiFlg(String cltInjuryEdiFlg) {
//		this.cltInjuryEdiFlg = cltInjuryEdiFlg;
//	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

//	public String getCltClimantId() {
//		return cltClimantId;
//	}
//
//	public void setCltClimantId(String cltClimantId) {
//		this.cltClimantId = cltClimantId;
//	}

//	public String getEmtEmployerAddressZip2() {
//		return emtEmployerAddressZip2;
//	}
//
//	public void setEmtEmployerAddressZip2(String emtEmployerAddressZip2) {
//		this.emtEmployerAddressZip2 = emtEmployerAddressZip2;
//	}
	
}