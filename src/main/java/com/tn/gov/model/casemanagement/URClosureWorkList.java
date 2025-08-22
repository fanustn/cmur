package com.tn.gov.model.casemanagement;

import java.io.Serializable;

import com.tn.gov.entity.CMCloseHeaderEntity;
import com.tn.gov.entity.CMNotificationEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.MedCareProviderMasterEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.entity.cm.CmClosureD1Entity;
import com.tn.gov.entity.cm.CmClosureD2Entity;
import com.tn.gov.entity.cm.CmClosureD3Entity;
import com.tn.gov.entity.cm.CmClosureD4Entity;
import com.tn.gov.entity.cm.CmClosureD6Entity;
import com.tn.gov.entity.cm.PortalFormLogEntity;
import com.tn.gov.entity.cm.URAuthTreatingPhysicianEntity;
import com.tn.gov.entity.cm.URClosureChiroDEntity;
import com.tn.gov.entity.cm.URClosureChiroHEntity;
import com.tn.gov.entity.cm.URClosureConcurrentDEntity;
import com.tn.gov.entity.cm.URClosureConcurrentHEntity;
import com.tn.gov.entity.cm.URClosureHEntity;
import com.tn.gov.entity.cm.URClosurePreAdmissionDEntity;
import com.tn.gov.entity.cm.URClosureRetroHEntity;
import com.tn.gov.entity.cm.URClosureTreatmentEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.entity.cm.UrClosureAdjusterEntity;
import com.tn.gov.entity.cm.UrClosureDiagDEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherDEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherHEntity;
import com.tn.gov.entity.cm.UrClosureRetroDEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;

public class URClosureWorkList implements Serializable {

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
	private URClosureHEntity urClosureHEntity;
	private URClosureConcurrentDEntity urClosureConcurrentDEntity;
	private URClosurePreAdmissionDEntity urClosurePreAdmissionDEntity;
	private URClosureRetroHEntity urClosureRetroHEntity;
	private PortalFormLogEntity portalFormLogEntity;
	private CMTreatingFacilityEntity cmTreatingFacilityEntity;
	private MedCareProviderMasterEntity medCareProviderMasterEntity;
	private UrClosureDiagDEntity urClosureDiagDEntity;
	private URClosureChiroHEntity urClosureChiroHEntity;
	private UrClosurePhysicianTherDEntity urClosurePhysicianTherDEntity;
	private UrClosurePhysicianTherHEntity urClosurePhysicianTherHEntity;
	private URAuthTreatingPhysicianEntity urAuthTreatingPhysicianEntity;
	private URClosureChiroDEntity urClosureChiroDEntity;
	private UrClosureRetroDEntity urclosureRetroDEntity;	
	private URPrvrRegistrationHEntity urPrvrRegistrationHEntity;
	private CMMediCarePrvrEntity cmMediCarePrvrEntity;
	private URClosureConcurrentHEntity urClosureConcurrentHEntity;
	private URClosureTreatmentEntity urClosureTreatmentEntity;
	private UrClosureAdjusterEntity urClosureAdjusterEntity;
	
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

	public URClosureHEntity getUrClosureHEntity() {
		return urClosureHEntity;
	}

	public void setUrClosureHEntity(URClosureHEntity urClosureHEntity) {
		this.urClosureHEntity = urClosureHEntity;
	}

	public URClosureConcurrentDEntity getUrClosureConcurrentDEntity() {
		return urClosureConcurrentDEntity;
	}

	public void setUrClosureConcurrentDEntity(URClosureConcurrentDEntity urClosureConcurrentDEntity) {
		this.urClosureConcurrentDEntity = urClosureConcurrentDEntity;
	}

	public URClosurePreAdmissionDEntity getUrClosurePreAdmissionDEntity() {
		return urClosurePreAdmissionDEntity;
	}

	public void setUrClosurePreAdmissionDEntity(URClosurePreAdmissionDEntity urClosurePreAdmissionDEntity) {
		this.urClosurePreAdmissionDEntity = urClosurePreAdmissionDEntity;
	}

	public URClosureRetroHEntity getUrClosureRetroHEntity() {
		return urClosureRetroHEntity;
	}

	public void setUrClosureRetroHEntity(URClosureRetroHEntity urClosureRetroHEntity) {
		this.urClosureRetroHEntity = urClosureRetroHEntity;
	}

	public PortalFormLogEntity getPortalFormLogEntity() {
		return portalFormLogEntity;
	}

	public void setPortalFormLogEntity(PortalFormLogEntity portalFormLogEntity) {
		this.portalFormLogEntity = portalFormLogEntity;
	}

	public CMTreatingFacilityEntity getCmTreatingFacilityEntity() {
		return cmTreatingFacilityEntity;
	}

	public void setCmTreatingFacilityEntity(CMTreatingFacilityEntity cmTreatingFacilityEntity) {
		this.cmTreatingFacilityEntity = cmTreatingFacilityEntity;
	}

	public MedCareProviderMasterEntity getMedCareProviderMasterEntity() {
		return medCareProviderMasterEntity;
	}

	public void setMedCareProviderMasterEntity(MedCareProviderMasterEntity medCareProviderMasterEntity) {
		this.medCareProviderMasterEntity = medCareProviderMasterEntity;
	}

	public UrClosureDiagDEntity getUrClosureDiagDEntity() {
		return urClosureDiagDEntity;
	}

	public void setUrClosureDiagDEntity(UrClosureDiagDEntity urClosureDiagDEntity) {
		this.urClosureDiagDEntity = urClosureDiagDEntity;
	}
	
	public CMMediCarePrvrEntity getCmMediCarePrvrEntity() {
		return cmMediCarePrvrEntity;
	}

	public void setCmMediCarePrvrEntity(CMMediCarePrvrEntity cmMediCarePrvrEntity) {
		this.cmMediCarePrvrEntity = cmMediCarePrvrEntity;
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
	public URPrvrRegistrationHEntity getUrPrvrRegistrationHEntity() {
		return urPrvrRegistrationHEntity;
	}

	public void setUrPrvrRegistrationHEntity(URPrvrRegistrationHEntity urPrvrRegistrationHEntity) {
		this.urPrvrRegistrationHEntity = urPrvrRegistrationHEntity;
	}


	public URClosureChiroHEntity getUrClosureChiroHEntity() {
		return urClosureChiroHEntity;
	}

	public void setUrClosureChiroHEntity(URClosureChiroHEntity urClosureChiroHEntity) {
		this.urClosureChiroHEntity = urClosureChiroHEntity;
	}

	public UrClosurePhysicianTherDEntity getUrClosurePhysicianTherDEntity() {
		return urClosurePhysicianTherDEntity;
	}

	public void setUrClosurePhysicianTherDEntity(UrClosurePhysicianTherDEntity urClosurePhysicianTherDEntity) {
		this.urClosurePhysicianTherDEntity = urClosurePhysicianTherDEntity;
	}

	public UrClosurePhysicianTherHEntity getUrClosurePhysicianTherHEntity() {
		return urClosurePhysicianTherHEntity;
	}

	public void setUrClosurePhysicianTherHEntity(UrClosurePhysicianTherHEntity urClosurePhysicianTherHEntity) {
		this.urClosurePhysicianTherHEntity = urClosurePhysicianTherHEntity;
	}

	public URAuthTreatingPhysicianEntity getUrAuthTreatingPhysicianEntity() {
		return urAuthTreatingPhysicianEntity;
	}

	public UrClosureRetroDEntity getUrclosureRetroDEntity() {
		return urclosureRetroDEntity;
	}

	public void setUrclosureRetroDEntity(UrClosureRetroDEntity urclosureRetroDEntity) {
		this.urclosureRetroDEntity = urclosureRetroDEntity;
	}

	public void setUrAuthTreatingPhysicianEntity(URAuthTreatingPhysicianEntity urAuthTreatingPhysicianEntity) {
		this.urAuthTreatingPhysicianEntity = urAuthTreatingPhysicianEntity;
	}

	public URClosureChiroDEntity getUrClosureChiroDEntity() {
		return urClosureChiroDEntity;
	}

	public void setUrClosureChiroDEntity(URClosureChiroDEntity urClosureChiroDEntity) {
		this.urClosureChiroDEntity = urClosureChiroDEntity;
	}
	
	public URClosureConcurrentHEntity getUrClosureConcurrentHEntity() {
		return urClosureConcurrentHEntity;
	}

	public void setUrClosureConcurrentHEntity(URClosureConcurrentHEntity urClosureConcurrentHEntity) {
		this.urClosureConcurrentHEntity = urClosureConcurrentHEntity;
	}
	public URClosureTreatmentEntity getUrClosureTreatmentEntity() {
		return urClosureTreatmentEntity;
	}

	public void setUrClosureTreatmentEntity(URClosureTreatmentEntity urClosureTreatmentEntity) {
		this.urClosureTreatmentEntity = urClosureTreatmentEntity;
	}

	public UrClosureAdjusterEntity getUrClosureAdjusterEntity() {
		return urClosureAdjusterEntity;
	}

	public void setUrClosureAdjusterEntity(UrClosureAdjusterEntity urClosureAdjusterEntity) {
		this.urClosureAdjusterEntity = urClosureAdjusterEntity;
	}

}