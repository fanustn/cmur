/**
 * 
 */
package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.NoticeOfLawsuitEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.AttorneyFirmMaster;
import com.tn.gov.model.AttorneyMaster;
import com.tn.gov.model.EmployerAddress;
import com.tn.gov.model.EmployerMaster;
import com.tn.gov.model.NoticeOfLawsuit;
import com.tn.gov.model.coverage.TPAMasterAddress;
import com.tn.gov.model.coverage.CarrierAddress;
import com.tn.gov.model.coverage.CarrierMaster;

/**
 * @author cg10947
 *
 */
public interface NoticeOfLawsuitDao {
	
	List<NoticeOfLawsuit> getLawsuitSearchList(NoticeOfLawsuit lawsuit) throws ApplicationException;	
	List<NoticeOfLawsuit> getLawsuitList(NoticeOfLawsuit lawsuit) throws ApplicationException;
	NoticeOfLawsuit getLawsuitDtl(NoticeOfLawsuit lawsuit) throws ApplicationException;
	NoticeOfLawsuitEntity saveOrUpdateLawsuitDtl(NoticeOfLawsuitEntity lawsuitEntity) throws ApplicationException;
	
	List<CarrierMaster> getCarrierMasterList() throws ApplicationException;
	List<AttorneyFirmMaster> getAttorneyFirmMasterList() throws ApplicationException;
	List<EmployerMaster> getEmployersByFein(String fein) throws ApplicationException;
	List<EmployerAddress> getAddressListByEmployerId(Long emprId) throws ApplicationException;
	List<CarrierAddress> getAddressListByCarrierId(Long carrierId) throws ApplicationException;
	List<TPAMasterAddress> getAddressListByTpaId(Long tpaId) throws ApplicationException;
	AttorneyMaster getAttorneyById(Long attorneyId) throws ApplicationException;
	AttorneyMaster getAttorneyByLicNo(String licNo) throws ApplicationException;
	NoticeOfLawsuit updateAttorney(NoticeOfLawsuit lawsuit) throws ApplicationException;
	int updateCarrier(Long carrierId, Long carrAddressId, Long claimTranNumber) throws ApplicationException;
	NoticeOfLawsuit updateClaimant(NoticeOfLawsuit lawsuit) throws ApplicationException;
	int updateClaimHandler(Long tpaId, Long tpaAddressId,Long claimTranNumber) throws ApplicationException;
	int updateEmployer(Long emprId, Long emprAddrId, Long claimTranNumber) throws ApplicationException;
	NoticeOfLawsuit updateSIFAttorney(NoticeOfLawsuit lawsuit) throws ApplicationException;

}
