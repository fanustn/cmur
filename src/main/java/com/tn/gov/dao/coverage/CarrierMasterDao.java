package com.tn.gov.dao.coverage;

import java.util.List;

import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.InReactivateCarrierEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.coverage.CarrierMaster;
import com.tn.gov.model.coverage.CoverageEDIVendor;
import com.tn.gov.model.coverage.CoverageReasonMaster;

public interface CarrierMasterDao {

	List<CarrierMaster> getCarrierList(CarrierMaster carrier) throws ApplicationException;

	List<CoverageEDIVendor> getCoverageEDIVendorList() throws ApplicationException;

	List<CoverageReasonMaster> getCoverageReasonMasterList() throws ApplicationException;

	CarrierMasterEntity getCarrierById(Long carrierId) throws ApplicationException;

	List<CarrierAddressEntity> getAddressListByCarrierId(Long carrierId) throws ApplicationException;
	
	List<CarrierAddressEntity> getAddressByCarrierAddId(Long carrIdAddId) throws ApplicationException; 

	CarrierMasterEntity saveOrUpdateCarrier(CarrierMasterEntity carrEntity) throws ApplicationException;

	CarrierAddressEntity saveOrUpdateCarrierAddress(CarrierAddressEntity carrAddrEntity) throws ApplicationException;

	InReactivateCarrierEntity saveOrUpdateInReactCarrDtl(InReactivateCarrierEntity carrEntity) throws ApplicationException;

	InReactivateCarrierEntity getReactiveCarrierById(Long carrierId) throws ApplicationException;
	List<StatusDescriptionMasterEntity> getCarrAddressTypeList() throws ApplicationException;
	
	CarrierAddressEntity createOrUpdateCarrierAddress(CarrierAddressEntity carrAddrEntity) throws ApplicationException;
	
	List<CarrierMasterEntity>  getCarrierByFEIN(String fein) throws ApplicationException;
}
