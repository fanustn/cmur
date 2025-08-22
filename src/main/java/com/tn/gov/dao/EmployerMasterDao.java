package com.tn.gov.dao;

import java.util.List;

import org.hibernate.Session;

import com.tn.gov.entity.CountyMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerIndividualEntity;
import com.tn.gov.entity.EmployerLocationEntity;
import com.tn.gov.entity.EmployerLocationProgramEntity;
import com.tn.gov.entity.EmployerLocationSICCodeEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.EmployerOwnerMappingEntity;
import com.tn.gov.entity.FormMasterEntity;
import com.tn.gov.entity.IAIABCBodyPartCategoryEntity;
import com.tn.gov.entity.IAIABCBodyPartEntity;
import com.tn.gov.entity.IAIABCSourceCategoryEntity;
import com.tn.gov.entity.IAIABCSourceEntity;
import com.tn.gov.entity.MessagesMasterEntity;
import com.tn.gov.entity.ModuleMasterEntity;
import com.tn.gov.entity.SICCategoriesMasterEntity;
import com.tn.gov.entity.SICCodesMasterEntity;
import com.tn.gov.entity.SelfInsuredEmployerDEntity;
import com.tn.gov.entity.SelfInsuredEmployerHEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.ZipMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.CountyMaster;
import com.tn.gov.model.EmployerAddress;
import com.tn.gov.model.EmployerMaster;
import com.tn.gov.model.FormMaster;
import com.tn.gov.model.FroiEmployerDBA;
import com.tn.gov.model.RelatedEmployerPojo;
import com.tn.gov.model.StateMaster;
import com.tn.gov.model.ZipMaster;

public interface EmployerMasterDao {
	List<CountyMasterEntity> getCountyList() throws ApplicationException;
	List<StateMasterEntity> getStateList() throws ApplicationException;
	List<ZipMaster> getZipList() throws ApplicationException;
	
	StateMasterEntity createOrUpdateStateMaster(StateMasterEntity stateMasterEntity) throws ApplicationException;
	StateMasterEntity getStateMaster(String stateCode) throws ApplicationException;
	StateMasterEntity inactivateStateMaster(StateMasterEntity stateMasterEntity, String userID) throws ApplicationException;
	StateMasterEntity reactivateStateMaster(StateMasterEntity stateMasterEntity, String userID) throws ApplicationException;
	
	
	CountyMasterEntity createOrUpdateCountyMaster(CountyMasterEntity countyMasterEntity) throws ApplicationException;
	CountyMasterEntity getCountyMaster(Long countyCode) throws ApplicationException;
	CountyMasterEntity inactivateCountyMaster(CountyMasterEntity countyMasterEntity, String userID) throws ApplicationException;
	CountyMasterEntity reactivateCountyMaster(CountyMasterEntity countyMasterEntity, String userID) throws ApplicationException;
	
	ZipMasterEntity createOrUpdateZipMaster(ZipMasterEntity zipMasterEntity) throws ApplicationException;
	ZipMasterEntity getZipMaster(Long zipCode) throws ApplicationException;
	ZipMasterEntity inactivateZipMaster(ZipMasterEntity zipMasterEntity, String userID) throws ApplicationException;
	ZipMasterEntity reactivateZipMaster(ZipMasterEntity zipMasterEntity, String userID) throws ApplicationException;
	
	
	List<SICCodesMasterEntity> getSICCodesList() throws ApplicationException;
	SICCodesMasterEntity getSICCodesMaster(String sicCode) throws ApplicationException;
	SICCodesMasterEntity createOrUpdateSICCodesMaster(SICCodesMasterEntity sicCodesMasterEntity) throws ApplicationException;
	
	List<SICCategoriesMasterEntity> getSICCategoriesList() throws ApplicationException;
	SICCategoriesMasterEntity getSICCategoriesMaster(String categoryId) throws ApplicationException;

	
	List<ModuleMasterEntity> getModuleMasterList() throws ApplicationException;
	ModuleMasterEntity getModuleMaster(String moduleId) throws ApplicationException;
	
	EmployerMasterEntity createOrUpdateEmployerMaster(EmployerMasterEntity employerMasterEntity) throws ApplicationException;
	List<EmployerMasterEntity> getEmployerMasterList(EmployerMasterEntity employer) throws ApplicationException;
	List<EmployerAddressEntity> getEmployerAddressList(Long employerId) throws ApplicationException;
	List<EmployerLocationEntity> getEmployerLocationList(Long employerId, Long addressId) throws ApplicationException;
	
	EmployerAddressEntity createOrUpdateEmployerAddress(EmployerAddressEntity employerAddressEntity) throws ApplicationException;
	
	EmployerLocationEntity createOrUpdateEmployerLocation(EmployerLocationEntity employerLocationEntity) throws ApplicationException;

	EmployerIndividualEntity createOrUpdateEmployerIndividual(EmployerIndividualEntity employerIndividualEntity) throws ApplicationException;

	EmployerLocationProgramEntity createOrUpdateEmployerLocationProgram(EmployerLocationProgramEntity employerLocationProgramEntity) throws ApplicationException;
	
	EmployerLocationSICCodeEntity createOrUpdateEmployerLocationSICCode(EmployerLocationSICCodeEntity employerLocationSICCodeEntity) throws ApplicationException;
	
	EmployerOwnerMappingEntity createOrUpdateEmployerOwnerMapping(EmployerOwnerMappingEntity employerOwnerMappingEntity) throws ApplicationException;

	//SelfInsuredEmployerDEntity createOrUpdateSelfInsuredEmployerD(SelfInsuredEmployerDEntity selfInsuredEmployerDEntity) throws ApplicationException;
	
	SelfInsuredEmployerDEntity createOrUpdateSelfInsuredEmployerD(SelfInsuredEmployerDEntity selfInsuredEmployerDEntity) throws ApplicationException;
	SelfInsuredEmployerHEntity createOrUpdateSelfInsuredEmployerH(SelfInsuredEmployerHEntity selfInsuredEmployerHEntity) throws ApplicationException;

	List<FormMasterEntity> getFormMasterList() throws ApplicationException;
	FormMasterEntity getFormMaster(String formId) throws ApplicationException;
	FormMasterEntity createOrUpdateFormMaster(FormMasterEntity formMasterEntity)
			throws ApplicationException;

	FormMasterEntity inactivateFormMaster(FormMasterEntity formMasterEntity)
			throws ApplicationException;

	FormMasterEntity reactivateFormMaster(FormMasterEntity formMasterEntity)
			throws ApplicationException;
	
	List<FormMasterEntity> getFormMasterSearchList(FormMaster form) throws ApplicationException;

	
	List<StatusDescriptionMasterEntity> getBusinessTypeList() throws ApplicationException;
	List<StatusDescriptionMasterEntity> getProgramTypeList() throws ApplicationException;
	List<StatusDescriptionMasterEntity> getAddressTypeList() throws ApplicationException;
	List<StatusDescriptionMasterEntity> getCoverageTypeList() throws ApplicationException;
	List<StatusDescriptionMasterEntity> getInsuredEmployerTypeList() throws ApplicationException;
	List<StatusDescriptionMasterEntity> getHomeOfficeIndicatorList() throws ApplicationException;
	
	/**
	 * Get the Status Description by type (supported types: ownership and owner) 
	 * @param type
	 * @return list of Status Description
	 * @throws ApplicationException
	 */
	List<StatusDescriptionMasterEntity> getStatusDescriptionByType(String type) throws ApplicationException;
	EmployerMasterEntity inactivateEmployerMaster(EmployerMasterEntity employerMasterEntity)
			throws ApplicationException;
	EmployerMasterEntity reactivateEmployerMaster(EmployerMasterEntity employerMasterEntity)
			throws ApplicationException;
	EmployerAddressEntity inactivateEmployerAddress(EmployerAddressEntity employerAddressEntity)
			throws ApplicationException;
	EmployerAddressEntity reactivateEmployerAddress(EmployerAddressEntity employerAddressEntity)
			throws ApplicationException;
	EmployerLocationEntity reactivateEmployerLocation(EmployerLocationEntity employerLocationEntity)
			throws ApplicationException;
	EmployerLocationEntity inactivateEmployerLocation(EmployerLocationEntity employerLocationEntity)
			throws ApplicationException;
	List<EmployerIndividualEntity> getEmployerIndividualList(Long employerId) throws ApplicationException;
	EmployerIndividualEntity inactivateEmployerIndividual(EmployerIndividualEntity employerIndividualEntity)
			throws ApplicationException;
	EmployerIndividualEntity reactivateEmployerIndividual(EmployerIndividualEntity employerIndividualEntity)
			throws ApplicationException;
	List<EmployerOwnerMappingEntity> getEmployerOwnerMappingList(Long employerId) throws ApplicationException;
	EmployerMasterEntity getEmployerMasterById(Long employerId) throws ApplicationException;
	List<EmployerMasterEntity> getEmployerMasterListByName(String employerName) throws ApplicationException;
	void removeEmployerParent(EmployerOwnerMappingEntity empOwn) throws ApplicationException;
	List<FroiEmployerDBA> getEmployersByFein(String fein) throws ApplicationException;
	FroiEmployerDBA getEmployersByEmprAddrId(Long emprAddrId) throws ApplicationException;
	
	  
	List<IAIABCSourceCategoryEntity>  getSourceCatEntityList() throws ApplicationException;
	List<IAIABCSourceEntity>  getSourceEntityList() throws ApplicationException;
	List<IAIABCBodyPartCategoryEntity>  getBodyPartCatEntityList() throws ApplicationException;
	List<IAIABCBodyPartEntity>  getBodyPartEntityList(String bodyPatCategoryId) throws ApplicationException;
	List<IAIABCBodyPartEntity>  getBodyPartEntityList() throws ApplicationException;
	MessagesMasterEntity getMessagesMasterEntity(Integer messageCode, Integer messageType)
				throws ApplicationException;
	List<StateMasterEntity> getStateMasterByCriteria(StateMaster stateMstr) throws ApplicationException;
	
	List<CountyMasterEntity> getCountyMasterByCriteria(CountyMaster countyMstr) throws ApplicationException;
	
	List<ZipMaster> getZipMasterByCriteria(ZipMaster zipMstr) throws ApplicationException;

	List<EmployerAddress> getAddressAndLocationList(Long emprId) throws ApplicationException;
	
	List<EmployerMaster> getSelfInsuredParentList(EmployerMaster employerMaster) throws ApplicationException;
	List<EmployerMasterEntity> getRelatedEmployerMasterList(String fein, String relatedFein, Long employerId)
			throws ApplicationException;
	List<FroiEmployerDBA> getRelatedEmployerMasterList(Long relatedEmployerId) throws ApplicationException;
	
	 
	 Boolean updateRelatedEmployer(Long relatedEmployerId, Long emprId,Long adressId,RelatedEmployerPojo rltEmpr) throws ApplicationException;
	  EmployerAddressEntity getEmployerAddressOnAdresId(Long addressId,Session newSession) throws ApplicationException;
	 
	 Boolean deleteRelatedEmployer(Long relatedEmployerId, Long emprId,Long addressId) throws ApplicationException;
	 
	 EmployerAddressEntity getEmplAddOnAddIdEmpIdRelEmpId(Long addressId,Long employerId,Long relatedEmployerId,Session newSession,RelatedEmployerPojo rltEmpr) throws ApplicationException;
	 EmployerAddressEntity getEmplAddOnAddIdEmpId(Long addressId,Long employerId,Session newSession) throws ApplicationException;
	 EmployerAddressEntity getEmployerAddressByEmployeeId(Long addressId) throws ApplicationException;
	 
}
