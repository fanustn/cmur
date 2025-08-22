package com.tn.gov.dao.coverage;

import java.util.List;

import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.coverage.InReactivateTPAEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.entity.coverage.TPAMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.coverage.TPAMaster;

public interface TPAMasterDao {

	List<TPAMaster> getTPAList(TPAMaster tpa) throws ApplicationException;

	TPAMasterEntity getTPAById(Long tpaId) throws ApplicationException;

	List<TPAMasterAddressEntity> getAddressListByTPAId(Long tpaId) throws ApplicationException;

	TPAMasterEntity saveOrUpdateTPA(TPAMasterEntity tpaEntity) throws ApplicationException;

	TPAMasterAddressEntity saveOrUpdateTPAAddress(TPAMasterAddressEntity tpaAddrEntity) throws ApplicationException;

	InReactivateTPAEntity saveOrUpdateInReactTPADtl(InReactivateTPAEntity tpaEntity) throws ApplicationException;

	InReactivateTPAEntity getReactiveTPAById(Long tpaId) throws ApplicationException;

	List<StatusDescriptionMasterEntity> getTPAAddressTypeList() throws ApplicationException;
	
	TPAMasterAddressEntity getTPAAddressById(Long tpaAddrId) throws ApplicationException;
	TPAMasterAddressEntity createOrUpdateTPAAddress(TPAMasterAddressEntity tpaAddrEntity) throws ApplicationException;
}
