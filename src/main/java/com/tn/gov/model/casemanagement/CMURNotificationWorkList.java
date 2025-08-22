package com.tn.gov.model.casemanagement;

import java.io.Serializable;

import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.PortalFormLogEntity;
import com.tn.gov.entity.cm.URNotificationEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.entity.cm.URNotificationDetailsEntity;

public class CMURNotificationWorkList implements Serializable {

	private static final long serialVersionUID = 1L;

	private InjuryEntity injuryEntity;
	private ClaimantMasterEntity claimantMasterEntity;
	private EmployerAddressEntity employerAddressEntity;
	private EmployerMasterEntity employerMasterEntity;
	private StateMasterEntity stateMasterEntity;
	private CarrierAddressEntity carrierAddressEntity;
	private TPAMasterAddressEntity tpaMasterAddressEntity;
	private URNotificationEntity urNotificationEntity;
	private URPrvrRegistrationHEntity urProviderRegisterEntity;
	private PortalFormLogEntity urPortalFormLogEntity;
	private CarrierMasterEntity carrierMasterEntity;
	private URNotificationDetailsEntity urNotificationDetailsEntity;

	private String error;
	private boolean success;
	private String action;

	public CarrierMasterEntity getCarrierMasterEntity() {
		return carrierMasterEntity;
	}

	public void setCarrierMasterEntity(CarrierMasterEntity carrierMasterEntity) {
		this.carrierMasterEntity = carrierMasterEntity;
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

	public URNotificationDetailsEntity getUrNotificationDetailsEntity() {
		return urNotificationDetailsEntity;
	}

	public void setUrNotificationDetailsEntity(URNotificationDetailsEntity urNotificationDetailsEntity) {
		this.urNotificationDetailsEntity = urNotificationDetailsEntity;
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

	public URNotificationEntity getUrNotificationEntity() {
		return urNotificationEntity;
	}

	public void setUrNotificationEntity(URNotificationEntity urNotificationEntity) {
		this.urNotificationEntity = urNotificationEntity;
	}

	public URPrvrRegistrationHEntity getUrProviderRegisterEntity() {
		return urProviderRegisterEntity;
	}

	public void setUrProviderRegisterEntity(URPrvrRegistrationHEntity urProviderRegisterEntity) {
		this.urProviderRegisterEntity = urProviderRegisterEntity;
	}

	public PortalFormLogEntity getUrPortalFormLogEntity() {
		return urPortalFormLogEntity;
	}

	public void setUrPortalFormLogEntity(PortalFormLogEntity urPortalFormLogEntity) {
		this.urPortalFormLogEntity = urPortalFormLogEntity;
	}

}