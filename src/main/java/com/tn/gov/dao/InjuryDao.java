package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.EmploymentClassMasterEntity;
import com.tn.gov.entity.FinalMedicalReportDetailEntity;
import com.tn.gov.entity.FroiClaimantRelativeEntity;
import com.tn.gov.entity.FroiPhysicianHospitalEntity;
import com.tn.gov.entity.InjuryAdditionalDetailEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.TncCltInuryDetailEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.C20ReportModel;
import com.tn.gov.model.FROICarrierAddressModel;
import com.tn.gov.model.FROICarrierModel;
import com.tn.gov.model.FROIClaimHandlerAddressModel;
import com.tn.gov.model.FROIClaimHandlerModel;
import com.tn.gov.model.FroiCarrier;
import com.tn.gov.model.FroiClaimHandler;
import com.tn.gov.model.FroiEmployee;
import com.tn.gov.model.FroiEmployer;
import com.tn.gov.model.FroiInjuryInfo;
import com.tn.gov.model.FroiMain;
import com.tn.gov.model.FroiNolosttimeClaimInfo;
import com.tn.gov.model.FroiSearch;
import com.tn.gov.model.FroiSelfInsured;
import com.tn.gov.model.FroiSelfInsuredEmployer;
import com.tn.gov.model.FroiSelfInsuredEmployerAddress;
import com.tn.gov.model.TncCltInjuryDetail;

public interface InjuryDao {

	InjuryEntity createOrUpdateFroiMain(InjuryEntity injuryEntity) throws ApplicationException;

	List<FroiMain> getInjuryList(FroiSearch froiSearch) throws ApplicationException;

	InjuryEntity getFroi(Long claimTranNumber) throws ApplicationException;

	void createOrUpdateFroiEmployer(FroiEmployer froiEmployer) throws ApplicationException;

	void updateInjury(InjuryEntity injuryEntity) throws ApplicationException;

	List<FroiSelfInsuredEmployer> getSelfInsuredEmployersByFein(String fein) throws ApplicationException;

	List<FroiSelfInsuredEmployerAddress> getFroiSelfInsuredAddressesByEmpId(Long empId) throws ApplicationException;

	FroiSelfInsuredEmployerAddress getFroiSelfInsuredAddressesByAddrId(Long addrId) throws ApplicationException;

	void createOrUpdateFroiInsured(FroiSelfInsured froiSelfInsured) throws ApplicationException;

	FroiSelfInsuredEmployer getSelfInsuredEmployersByEmpId(Long empId) throws ApplicationException;

	void createOrUpdateFroiNolosttimeClaimInfo(FroiNolosttimeClaimInfo froiNolosttimeClaimInfo)
			throws ApplicationException;

	FroiClaimantRelativeEntity getFroiRelative(Long relativeId) throws ApplicationException;

	FroiClaimantRelativeEntity createOrUpdateFroiRelative(FroiClaimantRelativeEntity froiClaimantRelativeEntity)
			throws ApplicationException;

	List<FroiClaimantRelativeEntity> getFROIRelativeList(Long claimTranNumber) throws ApplicationException;

	FroiPhysicianHospitalEntity createOrUpdateFroiPhysician(FroiPhysicianHospitalEntity froiPhysicianHospitalEntity)
			throws ApplicationException;

	FroiPhysicianHospitalEntity getFroiPhysicianHospitalEntity(Long claimTranNumber) throws ApplicationException;

	FroiPhysicianHospitalEntity createOrUpdateFroiHospital(FroiPhysicianHospitalEntity froiPhysicianHospitalEntity)
			throws ApplicationException;

	FroiEmployee createOrUpdateFroiEmployee(FroiEmployee froiEmployee) throws ApplicationException;

	InjuryAdditionalDetailEntity getInjuryAdditionalDetailById(Long claimTransNumber) throws ApplicationException;

	FroiEmployee getFroiEmployee(Long claimTranNbr) throws ApplicationException;

	FroiInjuryInfo createOrUpdateFroiInjuryInfo(FroiInjuryInfo froiInjuryInfo) throws ApplicationException;

	FroiInjuryInfo getFroiInjuryInfo(Long claimTranNbr) throws ApplicationException;

	FroiClaimHandler updateFroiClaimHandler(FroiClaimHandler froiClaimHandler) throws ApplicationException;

	FroiCarrier updateFroiCarrier(FroiCarrier froiCarrier) throws ApplicationException;

	List<FROICarrierAddressModel> getFroiCarrierAddressList(Long carrierId) throws ApplicationException;

	List<FROICarrierModel> getFroiCarrierList(String fein) throws ApplicationException;

	List<FROIClaimHandlerModel> getFroiClaimHandlerList(String fein) throws ApplicationException;

	List<FROIClaimHandlerAddressModel> getFroiClaimHandlerAddressList(Long claimHandlerId) throws ApplicationException;

	FroiCarrier getFroiCarrier(Long claimTranNbr) throws ApplicationException;

	FroiClaimHandler getFroiClaimHandler(Long claimTranNbr) throws ApplicationException;

	List<TncCltInjuryDetail> getTncCltDetailsList(Long sClmTranNbr) throws ApplicationException;

	TncCltInuryDetailEntity getFroiCode(Long injuryDtlId) throws ApplicationException;

	TncCltInuryDetailEntity createOrUpdateFroiCode(TncCltInuryDetailEntity injryEntity) throws ApplicationException;

	Long getNewInjuryDetailId() throws ApplicationException;

	List<EmploymentClassMasterEntity> getEmploymentClassCodeList() throws ApplicationException;

	List<StatusDescriptionMasterEntity> getEmploymentStatusCodeList() throws ApplicationException;

	InjuryEntity getInjuryByClaimTransNumber(Long claimTransNumber) throws ApplicationException;

	InjuryEntity getInjuryByStateFile(Long stateFileNumber, Integer stateFileYear) throws ApplicationException;

	TncCltInuryDetailEntity deleteFroiCode(TncCltInuryDetailEntity injryEntity) throws ApplicationException;

	void deleteFroiRelative(FroiClaimantRelativeEntity relativeEntity) throws ApplicationException;

	List<StatusDescriptionMasterEntity> getMaritalStatusList() throws ApplicationException;

	Integer getLocationCounty(Integer zipCode) throws ApplicationException;

	void getFroiInjuryTPAInfo(Long sClmTransNumber, C20ReportModel c20Object);

	String getEmploymentClassCodeDesc(String employmentClassCode);

	void setRelationCount(Long claimTranNbr, C20ReportModel c20Object);

	void setBodPartAndNatureOfInjury(Long claimTranNbr, C20ReportModel c20Object);

	String getCountyNameByCode(Integer countyCode);

	List<InjuryEntity> getInjuryByClaimantId(Long claimTransNumber) throws ApplicationException; 

}
