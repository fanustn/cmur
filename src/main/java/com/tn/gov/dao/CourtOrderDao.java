/**
 * 
 */
package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.CourtOrderDetailEntity;
import com.tn.gov.entity.CourtOrderEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.CourtOrder;
import com.tn.gov.model.CourtOrderDetail;
import com.tn.gov.model.EmployerMaster;

/**
 * @author cg10947
 *
 */
public interface CourtOrderDao {
	List<CourtOrder> getCourtOrderSearchList(CourtOrder courtOrder) throws ApplicationException;		
	List<CourtOrder> getCourtOrderList(CourtOrder courtOrder) throws ApplicationException;	
	CourtOrder getCourtOrderDtl(CourtOrder courtOrder) throws ApplicationException;
	CourtOrderEntity saveOrUpdateCourtOrderDtl(CourtOrderEntity courtOrderEntity) throws ApplicationException;	
	CourtOrderDetailEntity updateAttorneyDtl(CourtOrderDetailEntity ctOrderDtlEntity) throws ApplicationException;
	List<EmployerMaster> getEmployerMasterList(String fein, Long employerId) throws ApplicationException;
	List<StatusDescriptionMasterEntity> getAttorneyTypeList() throws ApplicationException;
	Long getNewSequenceId(String sequenceName) throws ApplicationException;
	
	List<CourtOrderDetail> getAttnyListByCtOrderId(Long courtOrderId) throws ApplicationException;
	CourtOrderDetailEntity deleteAttorneyDtl(CourtOrderDetailEntity ctOrderDtlEntity) throws ApplicationException;
	void deleteCourtOrder(CourtOrderEntity courtOrderEntity) throws ApplicationException;
	void deleteCourtOrderDtl(CourtOrderDetailEntity courtOrderDetailEntity) throws ApplicationException;
	void deleteTncLog(Long courtOrderId) throws ApplicationException;
}
