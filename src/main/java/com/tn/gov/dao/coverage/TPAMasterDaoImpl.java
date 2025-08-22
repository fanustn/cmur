package com.tn.gov.dao.coverage;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.tn.gov.UserUtil;
import com.tn.gov.dao.CourtOrderDao;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.coverage.InReactivateTPAEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.entity.coverage.TPAMasterEntity;
import com.tn.gov.exception.ApplicationException;
//import com.tn.gov.mapper.coverage.TPAMasterMapper;
import com.tn.gov.model.coverage.TPAMaster;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("tpaMasterDao")
@Transactional
public class TPAMasterDaoImpl extends CustomHibernateDaoSupport implements TPAMasterDao {

	private static final Logger log = LogManager.getLogger(TPAMasterDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	@Autowired
	private CourtOrderDao courtOrderDao;

	public List<TPAMaster> getTPAList(TPAMaster tpa) throws ApplicationException {
		List<TPAMaster> tpaList = null;
		Session newSession = null;
		try {
			log.info("TPAMasterDaoImpl::getTPAList()");
			newSession = getSession();
			/*if (tpa.getTpaId() == null && tpa.getTpaFein() == null && tpa.getTpaName() == null) {
				List<TPAMasterEntity> tpaMasterEntityList = (List<TPAMasterEntity>) newSession
						.createQuery("from TPAMasterEntity").list();
				tpaList = TPAMasterMapper.TPAMasterListMapper(tpaMasterEntityList);
				return tpaList;
			}*/
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TPA.THRD_PARTY_ADM_ID,TPA.THRD_PARTY_ADM_FEIN,TPA.THRD_PARTY_ADM_NME, ITPA.EFCT_DTE ")
			.append(" FROM TNC_COT_TPA TPA ")
			.append(" LEFT JOIN TNC_COT_INACTIVE_TPA ITPA on TPA.THRD_PARTY_ADM_ID = ITPA.THRD_PARTY_ADM_ID ")
			.append("                 AND ITPA.REACTV_DTE IS NULL ");
			tpaList = new ArrayList<TPAMaster>();
			StringBuilder sbQueryWhere = new StringBuilder();
			if (tpa.getTpaId() != null) {
				sbQueryWhere.append(" TPA.THRD_PARTY_ADM_ID = " + tpa.getTpaId() + " ");
			}
			if (tpa.getTpaFein() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append("TPA.THRD_PARTY_ADM_FEIN LIKE '%" + tpa.getTpaFein() + "%'");
			}
			if (tpa.getTpaName() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append("TPA.THRD_PARTY_ADM_NME LIKE '%" + tpa.getTpaName().toUpperCase() + "%'");
			}
			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" WHERE ");
				sbQuery.append(sbQueryWhere);
			}
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> tpaObjects = (List<Object[]>) query.list();
			for (Object[] object : tpaObjects) {
				TPAMaster tpaDtl = new TPAMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					tpaDtl.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				tpaDtl.setTpaFein(TnCompUtil.nullCheck(object[1]));
				tpaDtl.setTpaName(TnCompUtil.nullCheck(object[2]));
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					tpaDtl.setCloseDate((Date)object[3]);
				}
				
				tpaList.add(tpaDtl);
			}
			newSession.getTransaction().commit();
			
		} catch (Exception ex) {
			log.error("TPAMasterDaoImpl::getTPAList => Unable to fetch tpaList: " + ex);
			throw new ApplicationException(messageUtil.message("tpa.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaList;
	}

	public TPAMasterEntity getTPAById(Long tpaId) throws ApplicationException {
		TPAMasterEntity tpaMasterEntity = null;
		List<TPAMasterEntity> tpaMasterEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			tpaMasterEntityList = (List<TPAMasterEntity>) newSession.createCriteria(TPAMasterEntity.class)
					.add(Restrictions.eq("tpaId", tpaId)).list();
			if (tpaMasterEntityList != null && tpaMasterEntityList.size() > 0) {
				tpaMasterEntity = tpaMasterEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("TPAMasterDaoImpl::getTPAById => Unable to fetch tpa: " + ex);
			throw new ApplicationException(messageUtil.message("tpa.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaMasterEntity;
	}

	public List<TPAMasterAddressEntity> getAddressListByTPAId(Long tpaId) throws ApplicationException {
		List<TPAMasterAddressEntity> tpaAddressEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			tpaAddressEntityList = (List<TPAMasterAddressEntity>) newSession
					.createCriteria(TPAMasterAddressEntity.class).add(Restrictions.eq("tpaId", tpaId))
					.add(Restrictions.isNull("closeDate")).list();

		} catch (Exception ex) {
			log.error("TPAMasterDaoImpl::getAddressListByTPAId => Unable to fetch TPA address: " + ex);
			throw new ApplicationException(messageUtil.message("tpaAddr.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaAddressEntityList;
	}

	public TPAMasterEntity saveOrUpdateTPA(TPAMasterEntity tpaEntity) throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		String seqName = "TNC_COT_TPA_SEQ";
		List<TPAMasterEntity> tpaEntityList = new ArrayList<TPAMasterEntity>();
		try {
			newSession = getSession();
			newSession.beginTransaction();
			tpaEntityList = (List<TPAMasterEntity>) newSession.createCriteria(TPAMasterEntity.class)
					.add(Restrictions.eq("tpaId", tpaEntity.getTpaId())).list();
			if ("New".equalsIgnoreCase(tpaEntity.getAction()) && tpaEntityList.isEmpty()) {
				tpaEntity.setTpaId(courtOrderDao.getNewSequenceId(seqName));
				tpaEntity.setStatus(1);
				tpaEntity.setRelatedTPAId(tpaEntity.getTpaId());
				tpaEntity.setUserId(UserUtil.getUserId());
				tpaEntity.setCreatedDate(newDate);
				tpaEntity.setLastUpdatedDate(newDate);
				newSession.save(tpaEntity);
			} else if (tpaEntityList != null && !tpaEntityList.isEmpty()) {
				tpaEntity.setTpaId(tpaEntityList.get(0).getTpaId());
				tpaEntity.setLastUpdatedDate(newDate);
				newSession.merge(tpaEntity);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("saveOrUpdateTPA => Unable to create or update tpa: " + ex);
			throw new ApplicationException(messageUtil.message("tpa.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaEntity;
	}

	public TPAMasterAddressEntity saveOrUpdateTPAAddress(TPAMasterAddressEntity tpaAddrEntity)
			throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		String seqName = "TNC_COT_TPA_ADDR_SEQ";
		List<TPAMasterAddressEntity> tpaAddrEntityList = new ArrayList<TPAMasterAddressEntity>();
		try {
			newSession = getSession();
			newSession.beginTransaction();
			tpaAddrEntityList = (List<TPAMasterAddressEntity>) newSession.createCriteria(TPAMasterAddressEntity.class)
					.add(Restrictions.eq("addressId", tpaAddrEntity.getAddressId())).list();
			if (tpaAddrEntity.getAction().equalsIgnoreCase("New") && tpaAddrEntityList.isEmpty()) {
				tpaAddrEntity.setAddressId(courtOrderDao.getNewSequenceId(seqName));
				tpaAddrEntity.setCreatedDate(newDate);
				tpaAddrEntity.setLastUpdatedDate(newDate);
				newSession.save(tpaAddrEntity);
			} else if (tpaAddrEntityList != null && !tpaAddrEntityList.isEmpty()) {
				tpaAddrEntity.setAddressId(tpaAddrEntityList.get(0).getAddressId());
				tpaAddrEntity.setLastUpdatedDate(newDate);
				newSession.merge(tpaAddrEntity);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("saveOrUpdateTPAAddress => Unable to create or update TPA address: " + ex);
			throw new ApplicationException(messageUtil.message("tpaAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaAddrEntity;
	}

	public InReactivateTPAEntity saveOrUpdateInReactTPADtl(InReactivateTPAEntity inactiveTpaEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("TPAMasterDaoImpl::saveOrUpdateInReactTPADtl => InReactivateTPAEntity data="
					+ inactiveTpaEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			inactiveTpaEntity.setCreatedDate(newDate);
			inactiveTpaEntity.setUserId(UserUtil.getUserId());
			inactiveTpaEntity.setLastUpdatedBy(inactiveTpaEntity.getUserId());
			inactiveTpaEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(inactiveTpaEntity);
			TPAMasterEntity tpaMasterEntity = getTPAById(inactiveTpaEntity.getTpaId());
			if (inactiveTpaEntity.getReactivateDate() != null) {
				tpaMasterEntity.setStatus(1);
				updateTPAAddrCloseDate(inactiveTpaEntity.getTpaId(), 1);
			} else {
				tpaMasterEntity.setStatus(2);
				updateTPAAddrCloseDate(inactiveTpaEntity.getTpaId(), 2);
			}
			newSession.update(tpaMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("TPAMasterDaoImpl::saveOrUpdateInReactTPADtl => Unable to inactivate TPA: " + ex);
			throw new ApplicationException(messageUtil.message("inReactivateTpa.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return inactiveTpaEntity;

	}

	private void updateTPAAddrCloseDate(Long tpaId, Integer status) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("TPAMasterDaoImpl::updateTPAAddrCloseDate");
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			List<TPAMasterAddressEntity> tpaAddrEntityList = getAddressListByTPAId(tpaId);
			for (TPAMasterAddressEntity tpaAddrEntity : tpaAddrEntityList) {
				if (status == 1) {
					tpaAddrEntity.setCloseDate(newDate);
				} else {
					tpaAddrEntity.setCloseDate(null);
				}
				newSession.update(tpaAddrEntity);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("TPAMasterDaoImpl::updateTPAAddrCloseDate => Unable to update TPA address close date: "
					+ ex);
			throw new ApplicationException(messageUtil.message("tpaAddrCloseDt.update.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}

	public InReactivateTPAEntity getReactiveTPAById(Long tpaId) throws ApplicationException {
		InReactivateTPAEntity inReactTPAEntity = null;
		List<InReactivateTPAEntity> inReactTPAEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			inReactTPAEntityList = (List<InReactivateTPAEntity>) newSession
					.createCriteria(InReactivateTPAEntity.class).add(Restrictions.eq("tpaId", tpaId))
					.list();
			if (inReactTPAEntityList != null && inReactTPAEntityList.size() > 0) {
				inReactTPAEntity = inReactTPAEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("TPAMasterDaoImpl::getReactiveTPAById => Unable to fetch reactivate TPA: " + ex);
			throw new ApplicationException(messageUtil.message("reacttpa.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return inReactTPAEntity;
	}

	public List<StatusDescriptionMasterEntity> getTPAAddressTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("TPAMasterDaoImpl::getTPAAddressTypeList  ");
			newSession = getSession();

			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class).add(Restrictions.eq("columnName", "ADDR_TYP"))
					.add(Restrictions.eq("tableName", "TNC_COT_TPA_ADDRESS")).addOrder(Order.asc("statusDescription"))
					.list();

		} catch (Exception ex) {
			log.error("getTPAAddressTypeList => Unable to fetch StatusDescriptionMasterEntity list: " + ex);
			throw new ApplicationException(messageUtil.message("status.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}
	
	public TPAMasterAddressEntity getTPAAddressById(Long tpaAddrId) throws ApplicationException {
		TPAMasterAddressEntity TPAMasterAddressEntity = null;
		List<TPAMasterAddressEntity> tpaMasterAddrEntityList = null;
		Session newSession = null;
		try {
			newSession = getSession();
			tpaMasterAddrEntityList = (List<TPAMasterAddressEntity>) newSession.createCriteria(TPAMasterAddressEntity.class)
					.add(Restrictions.eq("addressId", tpaAddrId)).list();
			if (tpaMasterAddrEntityList != null && tpaMasterAddrEntityList.size() > 0) {
				TPAMasterAddressEntity = tpaMasterAddrEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("TPAMasterDaoImpl::getTPAById => Unable to fetch tpa: " + ex);
			throw new ApplicationException(messageUtil.message("tpa.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return TPAMasterAddressEntity;
	}

	@Override
	public TPAMasterAddressEntity createOrUpdateTPAAddress(TPAMasterAddressEntity tpaAddrEntity)
			throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		String seqName = "TNC_COT_TPA_ADDR_SEQ";
		List<TPAMasterAddressEntity> tpaAddrEntityList = new ArrayList<TPAMasterAddressEntity>();
		try {
			newSession = getSession();
			newSession.beginTransaction();
			
			if (tpaAddrEntity.getAction().equalsIgnoreCase("New") && tpaAddrEntityList.isEmpty()) {
				tpaAddrEntity.setAddressId(courtOrderDao.getNewSequenceId(seqName));
				tpaAddrEntity.setCreatedDate(newDate);
				tpaAddrEntity.setLastUpdatedDate(newDate);
				newSession.save(tpaAddrEntity);
			} else if (tpaAddrEntity.getAction().equalsIgnoreCase("EDIT")) {
				tpaAddrEntityList = (List<TPAMasterAddressEntity>) newSession.createCriteria(TPAMasterAddressEntity.class).add(Restrictions.eq("addressId", tpaAddrEntity.getAddressId())).list();
				TPAMasterAddressEntity tpaMasterAddressEntity=tpaAddrEntityList.get(0);
				tpaMasterAddressEntity.setStreet1(tpaAddrEntity.getStreet1());
				tpaMasterAddressEntity.setStreet2(tpaAddrEntity.getStreet2());
				tpaMasterAddressEntity.setCityName(tpaAddrEntity.getCityName());
				tpaMasterAddressEntity.setZip1(tpaAddrEntity.getZip1());
				tpaMasterAddressEntity.setZip2(tpaAddrEntity.getZip2());
				tpaMasterAddressEntity.setStateCode(tpaAddrEntity.getStateCode());
				tpaMasterAddressEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(tpaMasterAddressEntity);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("saveOrUpdateTPAAddress => Unable to create or update TPA address: " + ex);
			throw new ApplicationException(messageUtil.message("tpaAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaAddrEntity;
	}

}
