package com.tn.gov.dao.coverage;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.tn.gov.UserUtil;
import com.tn.gov.dao.CourtOrderDao;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.InReactivateCarrierEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.coverage.CarrierMaster;
import com.tn.gov.model.coverage.CoverageEDIVendor;
import com.tn.gov.model.coverage.CoverageReasonMaster;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("carrierMasterDao")
@Transactional
public class CarrierMasterDaoImpl extends CustomHibernateDaoSupport implements CarrierMasterDao {

	private static final Logger log = LogManager.getLogger(CarrierMasterDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	@Autowired
	private CourtOrderDao courtOrderDao;

	public List<CarrierMaster> getCarrierList(CarrierMaster carrier) throws ApplicationException {
		List<CarrierMaster> carrierList = null;
		Session newSession = null;
		try {
			log.info("CarrierMasterDaoImpl::getCarrierList()");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT CARR.CARR_ID,CARR.CARR_FEIN,CARR.CARR_NME,CARR.CMRCE_INS_ID,")
					.append(" CARR.POC_VEND_ID,VNDR.VEND_NME, ICARR.EFCT_DTE, CARR.COT_ITEM FROM TNC_COT_CARRIER CARR ")
					.append(" LEFT OUTER JOIN TNC_COT_EDI_VENDOR VNDR ON VNDR.VEND_ID = CARR.POC_VEND_ID ")
					.append(" LEFT JOIN TNC_COT_INACTIVE_CARRIER ICARR ON  CARR.CARR_ID = ICARR.CARR_ID ") 
					.append("                            AND ICARR.REACTV_DTE IS NULL ");
			carrierList = new ArrayList<CarrierMaster>();
			StringBuilder sbQueryWhere = new StringBuilder();
			if (carrier.getCarrierId() != null) {
				sbQueryWhere.append(" CARR.CARR_ID LIKE '%" + carrier.getCarrierId() + "%' ");
			}
			if (carrier.getCarrierFein() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append("CARR.CARR_FEIN LIKE '%" + carrier.getCarrierFein() + "%'");
			}
			if (carrier.getCarrierName() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" UPPER(CARR.CARR_NME) LIKE '%" + carrier.getCarrierName().toUpperCase() + "%'");
			}
			if (carrier.getCommerceInsId() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append("CARR.CMRCE_INS_ID LIKE '%" + carrier.getCommerceInsId() + "%'");
			}
			if (carrier.getPocVendorName() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append("VNDR.VEND_NME LIKE '%" + carrier.getPocVendorName() + "%'");
			}
			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" WHERE ");
				sbQuery.append(sbQueryWhere);
			}
			
			sbQuery.append(" ORDER BY CARR.CARR_NME ASC ");
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> carrierObjects = (List<Object[]>) query.list();
			for (Object[] object : carrierObjects) {
				CarrierMaster carrierDtl = new CarrierMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					carrierDtl.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					carrierDtl.setCarrierItem(Long.parseLong(TnCompUtil.nullCheck(object[7])));
				}
				carrierDtl.setCarrierFein(TnCompUtil.nullCheck(object[1]));
				carrierDtl.setCarrierName(TnCompUtil.nullCheck(object[2]));
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					carrierDtl.setCommerceInsId(Integer.parseInt(TnCompUtil.nullCheck(object[3])));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					carrierDtl.setPocVendorId(Integer.parseInt(TnCompUtil.nullCheck(object[4])));
				}
				carrierDtl.setPocVendorName(TnCompUtil.nullCheck(object[5]));
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					carrierDtl.setCloseDate((Date)object[6]);
				}
				carrierList.add(carrierDtl);
			}
			newSession.getTransaction().commit();
			/*if (carrier.getCarrierId() == null && carrier.getCarrierFein() == null && carrier.getCarrierName() == null
					&& carrier.getCommerceInsId() == null && carrier.getPocVendorName() == null) {
				List<CarrierMasterEntity> carrierMasterEntityList = (List<CarrierMasterEntity>) newSession
						.createQuery("from CarrierMasterEntity").list();				
				carrierList = CarrierMasterMapper.carrierListMapper(carrierMasterEntityList);
			}*/
		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getCarrierList => Unable to fetch carrierList: " + ex);
			throw new ApplicationException(messageUtil.message("carrier.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrierList;
	}

	public List<CoverageEDIVendor> getCoverageEDIVendorList() throws ApplicationException {
		List<CoverageEDIVendor> vendorList = new ArrayList<CoverageEDIVendor>();
		Session newSession = null;
		try {
			log.info("CarrierMasterDaoImpl::getCoverageEDIVendorList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT VEND_ID,VEND_NME,VEND_FEIN FROM TNC_COT_EDI_VENDOR WHERE CLOS_DTE IS NULL");
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> vendorObjects = (List<Object[]>) query.list();

			for (Object[] object : vendorObjects) {
				CoverageEDIVendor vendor = new CoverageEDIVendor();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					vendor.setVendorId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				vendor.setVendorName(TnCompUtil.nullCheck(object[1]));
				vendor.setVendorFein(TnCompUtil.nullCheck(object[2]));
				vendorList.add(vendor);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getCoverageEDIVendorList => Unable to fetch vendorList: " + ex);
			throw new ApplicationException(messageUtil.message("vendorList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return vendorList;
	}

	public CarrierMasterEntity getCarrierById(Long carrierId) throws ApplicationException {
		CarrierMasterEntity carrierMasterEntity = null;
		List<CarrierMasterEntity> carrierMasterEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			carrierMasterEntityList = (List<CarrierMasterEntity>) newSession.createCriteria(CarrierMasterEntity.class)
					.add(Restrictions.eq("carrierId", carrierId)).list();
			if (carrierMasterEntityList != null && carrierMasterEntityList.size() > 0) {
				carrierMasterEntity = carrierMasterEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getCarrierById => Unable to fetch carrier: " + ex);
			throw new ApplicationException(messageUtil.message("carrier.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrierMasterEntity;
	}

	public List<CarrierAddressEntity> getAddressListByCarrierId(Long carrId) throws ApplicationException {
		List<CarrierAddressEntity> carrierAddressEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			carrierAddressEntityList = (List<CarrierAddressEntity>) newSession
					.createCriteria(CarrierAddressEntity.class).add(Restrictions.eq("carrierId", carrId))
					.add(Restrictions.isNull("closeDate")).list();

		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getAddressListByCarrierId => Unable to fetch carrier address: " + ex);
			throw new ApplicationException(messageUtil.message("carrierAddr.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrierAddressEntityList;
	}
	
	
	public List<CarrierAddressEntity> getAddressByCarrierAddId(Long carrIdAddId) throws ApplicationException {
		List<CarrierAddressEntity> carrierAddressEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			carrierAddressEntityList = (List<CarrierAddressEntity>) newSession
					.createCriteria(CarrierAddressEntity.class).add(Restrictions.eq("carrierAddrId", carrIdAddId))
					.add(Restrictions.isNull("closeDate")).list();

		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getAddressByCarrierAddId => Unable to fetch carrier address: " + ex);
			throw new ApplicationException(messageUtil.message("carrierAddr.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrierAddressEntityList;
	}

	private static final String GET_CARR_MAST_BY_FEIN = "select CARR_ID from TNC_COT_CARRIER where CARR_FEIN = :fein";
	public CarrierMasterEntity saveOrUpdateCarrier(CarrierMasterEntity carrEntity) throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		String seqName = "TNC_COT_CARRIER_SEQ";
		newSession = getSession();
		Query query = newSession.createSQLQuery(GET_CARR_MAST_BY_FEIN);
		query.setString("fein", carrEntity.getCarrierFein());
		
		List<Object[]> carrRows = (List<Object[]>) query.list();
		
		if ((carrRows != null &&  !carrRows.isEmpty()) &&
			(carrEntity.getCarrierId() == null || carrRows.size() > 1 ||
					Long.parseLong(TnCompUtil.nullCheck(carrRows.get(0))) != carrEntity.getCarrierId())
					) {
			log.error("saveOrUpdateCarrier => CARRIER FEIN ALREADY ON FILE AND CANNOT BE ADDED AS  DUPLICATE ");
			throw new ApplicationException("CARRIER FEIN ALREADY ON FILE AND CANNOT BE ADDED AS  DUPLICATE");
		}
		try {
			
			newSession.beginTransaction();
			
			
			if (carrEntity.getAction() != null && carrEntity.getAction().equalsIgnoreCase("New")) {
				carrEntity.setCarrierId(courtOrderDao.getNewSequenceId(seqName));
				carrEntity.setCarrierType(1);
				carrEntity.setStatus(1);
				carrEntity.setRelatedCarrierId(carrEntity.getCarrierId());
				carrEntity.setOriginalDate(newDate);
				carrEntity.setUserId(UserUtil.getUserId());
				carrEntity.setCreatedDate(newDate);
				carrEntity.setLastUpdatedDate(newDate);
				newSession.save(carrEntity);
			} else {
				carrEntity.setCarrierId(carrEntity.getCarrierId());
				carrEntity.setLastUpdatedDate(newDate);
				carrEntity.setLastUpdatedBy(UserUtil.getUserId());
				newSession.merge(carrEntity);
			}
			newSession.getTransaction().commit();

		} catch (ConstraintViolationException ex) {
			log.error("saveOrUpdateCarrier => CARRIER FEIN ALREADY ON FILE AND CANNOT BE ADDED AS  DUPLICATE ");
			throw new ApplicationException("CARRIER FEIN ALREADY ON FILE AND CANNOT BE ADDED AS  DUPLICATE");
		}
		
		catch (Exception ex) {
			log.error("saveOrUpdateCarrier => Unable to create or update carrier: " + ex);
			throw new ApplicationException(messageUtil.message("carrier.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrEntity;
	}

	public CarrierAddressEntity saveOrUpdateCarrierAddress(CarrierAddressEntity carrAddrEntity)
			throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		String seqName = "TNC_COT_CARRIER_ADDRESS_SEQ";
		List<CarrierAddressEntity> carrAddrEntityList = new ArrayList<CarrierAddressEntity>();
		try {
			newSession = getSession();
			newSession.beginTransaction();
			carrAddrEntityList = (List<CarrierAddressEntity>) newSession.createCriteria(CarrierAddressEntity.class)
					.add(Restrictions.eq("carrierAddrId", carrAddrEntity.getCarrierAddrId())).list();
			if (carrAddrEntity.getAction().equalsIgnoreCase("New") && carrAddrEntityList.isEmpty()) {
				carrAddrEntity.setCarrierAddrId(courtOrderDao.getNewSequenceId(seqName));
				carrAddrEntity.setCreatedDate(newDate);
				carrAddrEntity.setLastUpdatedDate(newDate);
				newSession.save(carrAddrEntity);
			} else if (carrAddrEntityList != null && !carrAddrEntityList.isEmpty()) {
				carrAddrEntity.setCarrierAddrId(carrAddrEntityList.get(0).getCarrierAddrId());
				carrAddrEntity.setLastUpdatedDate(newDate);
				newSession.merge(carrAddrEntity);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("saveOrUpdateCarrierAddress => Unable to create or update carrier address: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrAddrEntity;
	}

	public InReactivateCarrierEntity saveOrUpdateInReactCarrDtl(InReactivateCarrierEntity inactiveCarrEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("CarrierMasterDaoImpl::saveOrUpdateInReactCarrDtl => InReactivateCarrierEntity data="
					+ inactiveCarrEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			inactiveCarrEntity.setCreatedDate(newDate);
			inactiveCarrEntity.setUserId(UserUtil.getUserId());
			inactiveCarrEntity.setLastUpdatedBy(inactiveCarrEntity.getUserId());
			inactiveCarrEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(inactiveCarrEntity);
			CarrierMasterEntity carrierMasterEntity = getCarrierById(inactiveCarrEntity.getCarrierId());
			if (inactiveCarrEntity.getReactivateDate() != null) {
				carrierMasterEntity.setStatus(1);
				updateCarrAddrCloseDate(inactiveCarrEntity.getCarrierId(), 1);
			} else {
				carrierMasterEntity.setStatus(2);
				updateCarrAddrCloseDate(inactiveCarrEntity.getCarrierId(), 2);
			}
			newSession.update(carrierMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::saveOrUpdateInReactCarrDtl => Unable to inactivate carrier: " + ex);
			throw new ApplicationException(messageUtil.message("inReactivateCarr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return inactiveCarrEntity;

	}

	private void updateCarrAddrCloseDate(Long carrierId, Integer status) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("CarrierMasterDaoImpl::updateCarrAddrCloseDate");
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			List<CarrierAddressEntity> carrAddrEntityList = getAddressListByCarrierId(carrierId);
			for (CarrierAddressEntity carrAddrEntity : carrAddrEntityList) {
				if (status == 1) {
					carrAddrEntity.setCloseDate(newDate);
				} else {
					carrAddrEntity.setCloseDate(null);
				}
				newSession.update(carrAddrEntity);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::updateCarrAddrCloseDate => Unable to update carrier address close date: "
					+ ex);
			throw new ApplicationException(messageUtil.message("carraddrCloseDt.update.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}

	public InReactivateCarrierEntity getReactiveCarrierById(Long carrierId) throws ApplicationException {
		InReactivateCarrierEntity inReactCarrierEntity = null;
		List<InReactivateCarrierEntity> inReactCarrierEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			inReactCarrierEntityList = (List<InReactivateCarrierEntity>) newSession
					.createCriteria(InReactivateCarrierEntity.class).add(Restrictions.eq("carrierId", carrierId))
					.list();
			if (inReactCarrierEntityList != null && inReactCarrierEntityList.size() > 0) {
				inReactCarrierEntity = inReactCarrierEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getReactiveCarrierById => Unable to fetch reactivate carrier: " + ex);
			throw new ApplicationException(messageUtil.message("reactcarr.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return inReactCarrierEntity;
	}

	public List<CoverageReasonMaster> getCoverageReasonMasterList() throws ApplicationException {
		List<CoverageReasonMaster> reasonList = new ArrayList<CoverageReasonMaster>();
		Session newSession = null;
		try {
			log.info("CarrierMasterDaoImpl::getCoverageReasonMasterList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT RSN_CDE,RSN FROM TNC_COT_REASON_MASTER WHERE CLOS_DTE IS NULL");
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> vendorObjects = (List<Object[]>) query.list();

			for (Object[] object : vendorObjects) {
				CoverageReasonMaster reason = new CoverageReasonMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					reason.setReasonCode(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				reason.setReason(TnCompUtil.nullCheck(object[1]));
				reasonList.add(reason);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getCoverageReasonMasterList => Unable to fetch reasonList: " + ex);
			throw new ApplicationException(messageUtil.message("reasonList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return reasonList;
	}

	public List<StatusDescriptionMasterEntity> getCarrAddressTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("CarrierMasterDaoImpl::getAddressTypeList  ");
			newSession = getSession();

			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class).add(Restrictions.eq("columnName", "ADDR_TYP"))
					.add(Restrictions.eq("tableName", "TNC_COT_CARRIER_ADDRESS"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error("getAddressTypeList => Unable to fetch StatusDescriptionMasterEntity list: " + ex);
			throw new ApplicationException(messageUtil.message("status.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}
	public CarrierAddressEntity createOrUpdateCarrierAddress(CarrierAddressEntity carrAddrEntity)
			throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		String seqName = "TNC_COT_CARRIER_ADDRESS_SEQ";
		List<CarrierAddressEntity> carrAddrEntityList = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			if (carrAddrEntity.getAction().equalsIgnoreCase("New")) {
				carrAddrEntity.setCarrierAddrId(courtOrderDao.getNewSequenceId(seqName));
				carrAddrEntity.setCreatedDate(newDate);
				carrAddrEntity.setLastUpdatedDate(newDate);
				newSession.save(carrAddrEntity);
			} else if (carrAddrEntity.getAction().equalsIgnoreCase("EDIT")) {
				carrAddrEntityList = (List<CarrierAddressEntity>) newSession.createCriteria(CarrierAddressEntity.class).add(Restrictions.eq("carrierAddrId", carrAddrEntity.getCarrierAddrId())).list();
				
				CarrierAddressEntity carrierAddressEntity = carrAddrEntityList.get(0);
				if (carrierAddressEntity.getCarrierAddrId() != null) {
					carrierAddressEntity.setStreet1(carrAddrEntity.getStreet1());
					carrierAddressEntity.setStreet2(carrAddrEntity.getStreet2());
					carrierAddressEntity.setZip1(carrAddrEntity.getZip1());
					carrierAddressEntity.setZip2(carrAddrEntity.getZip2());
					carrierAddressEntity.setLastUpdatedDate(newDate);
					carrierAddressEntity.setLastUpdatedBy(UserUtil.getUserId());
					newSession.saveOrUpdate(carrierAddressEntity);
				}

			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("saveOrUpdateCarrierAddress => Unable to create or update carrier address: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrAddrEntity;
	}

	public List<CarrierMasterEntity>  getCarrierByFEIN(String fein) throws ApplicationException {
		List<CarrierMasterEntity> carrierMasterEntityList = new ArrayList<CarrierMasterEntity>();
		Session newSession = null;
		try {
			newSession = getSession();
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT CARR.CARR_ID,CARR.CARR_FEIN,CARR.CARR_NME ")
					.append(" FROM TNC_COT_CARRIER CARR WHERE CARR.CARR_FEIN =  '" + fein +"'" );
			
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> carrierObjects = (List<Object[]>) query.list();
			for (Object[] object : carrierObjects) {
				CarrierMasterEntity carrierMasterEntity = new CarrierMasterEntity();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					carrierMasterEntity.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				
				carrierMasterEntity.setCarrierFein(TnCompUtil.nullCheck(object[1]));
				carrierMasterEntity.setCarrierName(TnCompUtil.nullCheck(object[2]));
				carrierMasterEntityList.add(carrierMasterEntity);
			}
			/*Criteria cr = newSession.createCriteria(CarrierMasterEntity.class);
			cr.add(Restrictions.eq("carrierFein", fein));
			carrierMasterEntityList = cr.list();*/
			
//			carrierMasterEntityList = (List<CarrierMasterEntity>) newSession.createCriteria(CarrierMasterEntity.class).add(Restrictions.eq("carrierFein", fein)).list();
			
		} catch (Exception ex) {
			log.error("CarrierMasterDaoImpl::getCarrierById => Unable to fetch carrier: " + ex);
			throw new ApplicationException(messageUtil.message("carrier.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrierMasterEntityList;
	}
}
