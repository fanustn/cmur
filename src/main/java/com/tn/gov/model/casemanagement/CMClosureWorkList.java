package com.tn.gov.model.casemanagement;

import java.io.Serializable;

import com.tn.gov.entity.CMCloseHeaderEntity;
import com.tn.gov.entity.CMNotificationEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.CmClosureD1Entity;
import com.tn.gov.entity.cm.CmClosureD2Entity;
import com.tn.gov.entity.cm.CmClosureD3Entity;
import com.tn.gov.entity.cm.CmClosureD4Entity;
import com.tn.gov.entity.cm.CmClosureD6Entity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;

public class CMClosureWorkList implements Serializable {

	private static final long serialVersionUID = 1L;

	private InjuryEntity injuryEntity;
	private ClaimantMasterEntity claimantMasterEntity;
	private EmployerAddressEntity employerAddressEntity;
	private EmployerMasterEntity employerMasterEntity;
	private StateMasterEntity stateMasterEntity;
	private CarrierAddressEntity carrierAddressEntity;
	private TPAMasterAddressEntity tpaMasterAddressEntity;
	private CMNotificationEntity cmNotificationEntity;
	private CMIndividualRegisterEntity cmIndividualRegisterEntity;
	private CMPrvrRegistrationEntity cmProviderRegisterEntity;
	private CMAdditionalDetailsEntity cmAdditionalDetailsEntity;
	private CarrierMasterEntity carrierMasterEntity;
	private CMCloseHeaderEntity cmCloseHeaderEntity;
	private CmClosureD1Entity CmClosureD1Entity;
	private CmClosureD2Entity CmClosureD2Entity;
	private CmClosureD4Entity CmClosureD4Entity;
	private CmClosureD3Entity CmClosureD3Entity;
	private CmClosureD6Entity CmClosureD6Entity;
	private CMCaseManagers cmCaseManagers;
	

	private String error;
	private boolean success;
	private String action;

	public CMCloseHeaderEntity getCmCloseHeaderEntity() {
		return cmCloseHeaderEntity;
	}

	public void setCmCloseHeaderEntity(CMCloseHeaderEntity cmCloseHeaderEntity) {
		this.cmCloseHeaderEntity = cmCloseHeaderEntity;
	}

	public CmClosureD1Entity getCmClosureD1Entity() {
		return CmClosureD1Entity;
	}

	public void setCmClosureD1Entity(CmClosureD1Entity cmClosureD1Entity) {
		CmClosureD1Entity = cmClosureD1Entity;
	}

	public CmClosureD2Entity getCmClosureD2Entity() {
		return CmClosureD2Entity;
	}

	public void setCmClosureD2Entity(CmClosureD2Entity cmClosureD2Entity) {
		CmClosureD2Entity = cmClosureD2Entity;
	}

	public CmClosureD4Entity getCmClosureD4Entity() {
		return CmClosureD4Entity;
	}

	public void setCmClosureD4Entity(CmClosureD4Entity cmClosureD4Entity) {
		CmClosureD4Entity = cmClosureD4Entity;
	}

	public CmClosureD3Entity getCmClosureD3Entity() {
		return CmClosureD3Entity;
	}

	public void setCmClosureD3Entity(CmClosureD3Entity cmClosureD3Entity) {
		CmClosureD3Entity = cmClosureD3Entity;
	}

	public CmClosureD6Entity getCmClosureD6Entity() {
		return CmClosureD6Entity;
	}

	public void setCmClosureD6Entity(CmClosureD6Entity cmClosureD6Entity) {
		CmClosureD6Entity = cmClosureD6Entity;
	}

	public InjuryEntity getInjuryEntity() {
		return injuryEntity;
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
	
	public CMCaseManagers getCmCaseManagers() {
		return cmCaseManagers;
	}

	public void setCmCaseManagers(CMCaseManagers cmCaseManagers) {
		this.cmCaseManagers = cmCaseManagers;
	}

}