package com.tn.gov.dao;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.UserUtil;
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
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("employerMasterDao")
@Transactional
public class EmployerMasterDaoImpl extends CustomHibernateDaoSupport implements EmployerMasterDao {

	private static final Logger log = LogManager.getLogger(EmployerMasterDaoImpl.class);

	@Autowired
	private MessagesUtil messageUtil;
	@Autowired
	private CourtOrderDao courtOrderDao;

	@Override
	public StateMasterEntity createOrUpdateStateMaster(StateMasterEntity stateMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateStateMaster => StateMasterEntity data="
					+ stateMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(stateMasterEntity.getAction())) {
				stateMasterEntity.setCreatedDate(newDate);
				stateMasterEntity.setLastUpdatedDate(newDate);
			} else {
				stateMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
				stateMasterEntity.setLastUpdatedDate(newDate);
			}
			newSession.saveOrUpdate(stateMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::createOrUpdateStateMaster => Unable to create/update State: " + ex);
			throw new ApplicationException(messageUtil.message("empr.state.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public StateMasterEntity getStateMaster(String stateCode) throws ApplicationException {
		StateMasterEntity stateMasterEntity = null;
		Session newSession = null;
		try {
			List<StateMasterEntity> stateList = null;
			newSession = getSession();

			stateList = (List<StateMasterEntity>) newSession.createCriteria(StateMasterEntity.class)
					.add(Restrictions.eq("stateCode", stateCode)).list();

			if (stateList != null && stateList.size() > 0) {
				stateMasterEntity = stateList.get(0);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getStateMaster => Unable to fetch state: " + ex);
			throw new ApplicationException(messageUtil.message("empr.state.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateMasterEntity;
	}

	@Override
	public StateMasterEntity inactivateStateMaster(StateMasterEntity stateMasterEntity, String userID)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::inactivateStateMaster => StateMasterEntity data="
					+ stateMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			stateMasterEntity.setCloseDate(newDate);
			stateMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			stateMasterEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(stateMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::inactivateStateMaster => Unable to inactivate State: " + ex);
			throw new ApplicationException(messageUtil.message("empr.state.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateMasterEntity;

	}

	@Override
	public StateMasterEntity reactivateStateMaster(StateMasterEntity stateMasterEntity, String userID)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::reactivateStateMaster => StateMasterEntity data="
					+ stateMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			stateMasterEntity.setCloseDate(null);
			stateMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			stateMasterEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(stateMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::reactivateStateMaster => Unable to inactivate State: " + ex);
			throw new ApplicationException(messageUtil.message("empr.state.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateMasterEntity;

	}

	@Override
	public EmployerMasterEntity inactivateEmployerMaster(EmployerMasterEntity employerMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::inactivateEmployerMaster => EmployerMasterEntity data="
					+ employerMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerMasterEntity.setCloseDate(newDate);
			employerMasterEntity.setLastUpdatedDate(newDate);
			employerMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(employerMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::inactivateEmployerMaster => Unable to inactivate Employer: " + ex);
			throw new ApplicationException(messageUtil.message("empr.employer.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerMasterEntity;

	}

	@Override
	public EmployerMasterEntity reactivateEmployerMaster(EmployerMasterEntity employerMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::reactivateEmployerMaster => EmployerMasterEntity data="
					+ employerMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerMasterEntity.setCloseDate(null);
			employerMasterEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(employerMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::reactivateEmployerMaster => Unable to inactivate Employer: " + ex);
			throw new ApplicationException(messageUtil.message("empr.employer.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerMasterEntity;

	}

	@Override
	public EmployerAddressEntity inactivateEmployerAddress(EmployerAddressEntity employerAddressEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::inactivateEmployerAddress => EmployerAddressEntity data="
					+ employerAddressEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerAddressEntity.setCloseDate(newDate);
			employerAddressEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(employerAddressEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::inactivateEmployerAddress => Unable to inactivate Employer Address: " + ex);
			throw new ApplicationException(messageUtil.message("empr.employer.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddressEntity;

	}

	@Override
	public EmployerAddressEntity reactivateEmployerAddress(EmployerAddressEntity employerAddressEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::reactivateEmployerAddress => EmployerAddressEntity data="
					+ employerAddressEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerAddressEntity.setCloseDate(null);
			employerAddressEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(employerAddressEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::reactivateEmployerAddress => Unable to inactivate Employer Address: " + ex);
			throw new ApplicationException(messageUtil.message("empr.employer.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddressEntity;

	}

	@Override
	public EmployerLocationEntity inactivateEmployerLocation(EmployerLocationEntity employerLocationEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::inactivateEmployerLocation => EmployerLocationEntity data="
					+ employerLocationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerLocationEntity.setCloseDate(newDate);
			employerLocationEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(employerLocationEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::inactivateEmployerLocation => Unable to inactivate Employer Location: "
					+ ex);
			throw new ApplicationException(messageUtil.message("empr.employer.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerLocationEntity;

	}

	@Override
	public EmployerLocationEntity reactivateEmployerLocation(EmployerLocationEntity employerLocationEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::reactivateEmployerLocation => EmployerLocationEntity data="
					+ employerLocationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerLocationEntity.setCloseDate(null);
			employerLocationEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(employerLocationEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::reactivateEmployerLocation => Unable to inactivate Employer Location: "
					+ ex);
			throw new ApplicationException(messageUtil.message("empr.employer.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerLocationEntity;

	}

	@Override
	public EmployerIndividualEntity inactivateEmployerIndividual(EmployerIndividualEntity employerIndividualEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::inactivateEmployerIndividual => EmployerIndividualEntity data="
					+ employerIndividualEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerIndividualEntity.setCloseDate(newDate);
			employerIndividualEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(employerIndividualEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::inactivateEmployerIndividual => Unable to inactivate EmployerIndividual: "
					+ ex);
			throw new ApplicationException(messageUtil.message("empr.indv.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerIndividualEntity;

	}

	@Override
	public EmployerIndividualEntity reactivateEmployerIndividual(EmployerIndividualEntity employerIndividualEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::reactivateEmployerIndividual => EmployerIndividualEntity data="
					+ employerIndividualEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			employerIndividualEntity.setCloseDate(null);
			employerIndividualEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(employerIndividualEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::reactivateEmployerIndividual => Unable to inactivate EmployerIndividual: "
					+ ex);
			throw new ApplicationException(messageUtil.message("empr.indv.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerIndividualEntity;

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CountyMasterEntity> getCountyList() throws ApplicationException {
		List<CountyMasterEntity> countyMasterEntity = new ArrayList<CountyMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getCountyList  ");
			newSession = getSession();
			countyMasterEntity = (List<CountyMasterEntity>) newSession
					.createQuery("from CountyMasterEntity order by countyName").setMaxResults(101).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getCountyList => Unable to fetch county list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.county.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return countyMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<StateMasterEntity> getStateList() throws ApplicationException {
		List<StateMasterEntity> stateMasterList = new ArrayList<StateMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getStateList  ");
			newSession = getSession();
			stateMasterList = (List<StateMasterEntity>) newSession
					.createQuery("from StateMasterEntity order by stateName").setMaxResults(101).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getStateList => Unable to fetch state list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.state.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateMasterList;
	}

	private static final String GET_ZIP_MSTR = "select ZIP1, ZIP2, DTE_CRTE, USERID, LAST_UPDT_BY, "
			+ " DTE_LAST_UPDT, CLOS_DTE, ZNE from TNC_EMT_ZIP_CODE ";
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");


	@Override
	public List<ZipMaster> getZipList() throws ApplicationException {
		return getZipListByQuery(GET_ZIP_MSTR);
	}
	@SuppressWarnings("unchecked")
	private List<ZipMaster> getZipListByQuery(String query) throws ApplicationException {
		List<ZipMaster> zipMasterList = new ArrayList<ZipMaster>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getZipList  ");
			newSession = getSession();
			Query criteria = newSession.createSQLQuery(query);
			criteria.setMaxResults(101);
			List<Object[]> dataRows = (List<Object[]>) criteria.list();
			for (Object[] datRow : dataRows) {
				ZipMaster zipMaster = new ZipMaster();

				if (TnCompUtil.nullCheck(datRow[0]).trim().length() > 0) {
					zipMaster.setZip1(Long.parseLong(TnCompUtil.nullCheck(datRow[0])));
				}

				if (TnCompUtil.nullCheck(datRow[1]).trim().length() > 0) {
					zipMaster.setZip2(Long.parseLong(TnCompUtil.nullCheck(datRow[1])));
				}
				if (TnCompUtil.nullCheck(datRow[2]).trim().length() > 0) {
					zipMaster.setCreatedDate(format.format((Date) datRow[2]));
				}
				zipMaster.setUserId(TnCompUtil.nullCheck(datRow[3]));
				zipMaster.setLastUpdatedBy(TnCompUtil.nullCheck(datRow[4]));

				if (TnCompUtil.nullCheck(datRow[5]).trim().length() > 0) {
					zipMaster.setLastUpdatedDate(format.format((Date) datRow[5]));
				}
				if (TnCompUtil.nullCheck(datRow[6]).trim().length() > 0) {
					zipMaster.setCloseDateDT((Date) datRow[6]);
					zipMaster.setCloseDate(format.format(zipMaster.getCloseDateDT()));
				}

				zipMaster.setZone(TnCompUtil.nullCheck(datRow[7]));
				zipMaster.setAction("Edit");
				zipMasterList.add(zipMaster);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getZipList => Unable to fetch zip list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.zip.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return zipMasterList;
	}

	@Override
	public CountyMasterEntity createOrUpdateCountyMaster(CountyMasterEntity countyMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateCountyMaster => countyMasterEntity data="
					+ countyMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(countyMasterEntity.getAction())) {
				countyMasterEntity.setCreatedDate(newDate);
				countyMasterEntity.setLastUpdatedDate(newDate);
			} else {
				countyMasterEntity.setLastUpdatedDate(newDate);
				countyMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(countyMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::createOrUpdateCountyMaster => Unable to create/update County: " + ex);
			throw new ApplicationException(messageUtil.message("empr.county.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return countyMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public CountyMasterEntity getCountyMaster(Long countyCode) throws ApplicationException {
		CountyMasterEntity countyMasterEntity = null;
		Session newSession = null;
		try {
			List<CountyMasterEntity> countyList = null;
			newSession = getSession();

			countyList = (List<CountyMasterEntity>) newSession.createCriteria(CountyMasterEntity.class).addOrder(Order.asc("countyCode"))
					.add(Restrictions.eq("countyCode", countyCode)).list();

			if (countyList != null && countyList.size() > 0) {
				countyMasterEntity = countyList.get(0);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getCountyMaster => Unable to fetch county: " + ex);
			throw new ApplicationException(messageUtil.message("empr.county.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return countyMasterEntity;
	}

	@Override
	public CountyMasterEntity inactivateCountyMaster(CountyMasterEntity countyMasterEntity, String userID)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::inactivateCountyMaster => countyMasterEntity data="
					+ countyMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			countyMasterEntity.setCloseDate(newDate);
			countyMasterEntity.setLastUpdatedBy(userID);
			countyMasterEntity.setLastUpdatedDate(newDate);
			countyMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(countyMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::inactivateCountyMaster => Unable to inactivate County: " + ex);
			throw new ApplicationException(messageUtil.message("empr.county.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return countyMasterEntity;
	}

	@Override
	public CountyMasterEntity reactivateCountyMaster(CountyMasterEntity countyMasterEntity, String userID)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::reactivateCountyMaster => countyMasterEntity data="
					+ countyMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			countyMasterEntity.setCloseDate(null);
			countyMasterEntity.setLastUpdatedBy(userID);
			countyMasterEntity.setLastUpdatedDate(newDate);
			countyMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(countyMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::reactivateCountyMaster => Unable to inactivate County: " + ex);
			throw new ApplicationException(messageUtil.message("empr.county.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return countyMasterEntity;
	}

	@Override
	public ZipMasterEntity createOrUpdateZipMaster(ZipMasterEntity zipMasterEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateZipMaster => zipMasterEntity data="
					+ zipMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(zipMasterEntity.getAction())) {
				zipMasterEntity.setCreatedDate(newDate);
				zipMasterEntity.setLastUpdatedDate(newDate);
			} else {
				zipMasterEntity.setLastUpdatedDate(newDate);
				zipMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(zipMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::createOrUpdateZipMaster => Unable to create/update Zip: " + ex);
			throw new ApplicationException(messageUtil.message("empr.zip.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return zipMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public ZipMasterEntity getZipMaster(Long zipCode) throws ApplicationException {
		ZipMasterEntity zipMasterEntity = null;
		Session newSession = null;
		try {
			List<ZipMasterEntity> zipList = null;
			newSession = getSession();

			zipList = (List<ZipMasterEntity>) newSession.createCriteria(ZipMasterEntity.class)
					.add(Restrictions.eq("zip1", zipCode)).list();
					//.add(Restrictions.eq("zipPKId.zip1", zipCode)).list();

			if (zipList != null && zipList.size() > 0) {
				zipMasterEntity = zipList.get(0);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getZipMaster => Unable to fetch zip: " + ex);
			throw new ApplicationException(messageUtil.message("empr.zip.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return zipMasterEntity;
	}

	private static final String INACTIVATE_ZIP_SQL = "Update TNC_EMT_ZIP_CODE SET "
			+ " CLOS_DTE= :CLOS_DTE, DTE_LAST_UPDT=:DTE_LAST_UPDT, LAST_UPDT_BY=:USERID "
			+ " WHERE ZIP1 = :ZIP1 AND ZIP2 = :ZIP2";
	@Override
	public ZipMasterEntity inactivateZipMaster(ZipMasterEntity zipMasterEntity, String userID)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info(
					"EmployerMasterDaoImpl::inactivateZipMaster => zipMasterEntity data=" + zipMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(INACTIVATE_ZIP_SQL);
			query.setParameter("CLOS_DTE", newDate);
			query.setParameter("DTE_LAST_UPDT", newDate);
			query.setParameter("USERID", UserUtil.getUserId());
			query.setParameter("ZIP1", zipMasterEntity.getZip1());
			query.setParameter("ZIP2", zipMasterEntity.getZip2());
			query.executeUpdate();
			newSession.getTransaction().commit();
			zipMasterEntity.setCloseDate(newDate);
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::inactivateZipMaster => Unable to inactivate Zip: " + ex);
			throw new ApplicationException(messageUtil.message("empr.zip.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return zipMasterEntity;
	}

	private static final String REACTIVATE_ZIP_SQL = "Update TNC_EMT_ZIP_CODE SET "
			+ " CLOS_DTE= null, DTE_LAST_UPDT=:DTE_LAST_UPDT, LAST_UPDT_BY=:USERID "
			+ " WHERE ZIP1 = :ZIP1 AND ZIP2 = :ZIP2";
	@Override
	public ZipMasterEntity reactivateZipMaster(ZipMasterEntity zipMasterEntity, String userID)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info(
					"EmployerMasterDaoImpl::reactivateZipMaster => zipMasterEntity data=" + zipMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(REACTIVATE_ZIP_SQL);
			query.setParameter("DTE_LAST_UPDT", newDate);
			query.setParameter("USERID", UserUtil.getUserId());
			query.setParameter("ZIP1", zipMasterEntity.getZip1());
			query.setParameter("ZIP2", zipMasterEntity.getZip2());
			query.executeUpdate();
			newSession.getTransaction().commit();
			zipMasterEntity.setCloseDate(null);
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::reactivateZipMaster => Unable to inactivate Zip: " + ex);
			throw new ApplicationException(messageUtil.message("empr.zip.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return zipMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SICCodesMasterEntity> getSICCodesList() throws ApplicationException {
		List<SICCodesMasterEntity> sicCodesMasterEntity = new ArrayList<SICCodesMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getSICCodesList  ");
			newSession = getSession();
			sicCodesMasterEntity = (List<SICCodesMasterEntity>) newSession.createQuery("from SICCodesMasterEntity")
					.list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getSICCodesList => Unable to fetch sic codes list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.siccodes.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return sicCodesMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public SICCodesMasterEntity getSICCodesMaster(String sicCode) throws ApplicationException {
		SICCodesMasterEntity sicCodesMasterEntity = null;
		Session newSession = null;
		try {
			List<SICCodesMasterEntity> sicCodesList = null;
			newSession = getSession();

			sicCodesList = (List<SICCodesMasterEntity>) newSession.createCriteria(SICCodesMasterEntity.class)
					.add(Restrictions.eq("sicCode", sicCode)).list();

			if (sicCodesList != null && sicCodesList.size() > 0) {
				sicCodesMasterEntity = sicCodesList.get(0);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getSICCodesMaster => Unable to fetch sicCode: " + ex);
			throw new ApplicationException(messageUtil.message("empr.siccodes.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return sicCodesMasterEntity;
	}

	@Override
	public SICCodesMasterEntity createOrUpdateSICCodesMaster(SICCodesMasterEntity sicCodesMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateSICCodesMaster => sicCodesMasterEntity data="
					+ sicCodesMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(sicCodesMasterEntity.getAction())) {
				sicCodesMasterEntity.setCreatedDate(newDate);
				sicCodesMasterEntity.setLastUpdatedDate(newDate);
			} else {
				sicCodesMasterEntity.setLastUpdatedDate(newDate);
				sicCodesMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(sicCodesMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::createOrUpdateSICCodesMaster => Unable to create/update sicCodes: " + ex);
			throw new ApplicationException(messageUtil.message("empr.siccode.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return sicCodesMasterEntity;
	}

	@Override
	public EmployerMasterEntity createOrUpdateEmployerMaster(EmployerMasterEntity employerMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		String seqName = "TNC_EMPR_MSTR_SEQ";
		List<EmployerMasterEntity> employerList = new ArrayList<EmployerMasterEntity>();
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateEmployerMaster => employerMasterEntity data="
					+ employerMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employerMasterEntity.getAction())) {
				employerMasterEntity.setEmployerId(courtOrderDao.getNewSequenceId(seqName));
				employerMasterEntity.setCreatedDate(newDate);
				employerMasterEntity.setLastUpdatedDate(newDate);
			} else {
				employerMasterEntity.setLastUpdatedDate(newDate);
				employerMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(employerMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::createOrUpdateEmployerMaster => Unable to create/update employer master: "
					+ ex);
			throw new ApplicationException(messageUtil.message("empr.emprmstr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployerMasterEntity> getEmployerMasterList(EmployerMasterEntity employer) throws ApplicationException {
		List<EmployerMasterEntity> employerList = new ArrayList<EmployerMasterEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			Criteria criteria = newSession.createCriteria(EmployerMasterEntity.class);
			if (employer.getEmployerId() != null) {
				criteria = criteria.add(Restrictions.eq("employerId", new Long(employer.getEmployerId())));
			}
			if (employer.getFein() != null) {
				criteria = criteria.add(Restrictions.like("fein", employer.getFein() + "%", MatchMode.EXACT));
			}
			if (employer.getEmployerName() != null) {
				criteria = criteria.add(Restrictions.ilike("employerName", "%" + employer.getEmployerName() + "%"));
			}
			employerList = criteria.setMaxResults(101).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerMasterList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprmstrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerList;
	}

	@Override
	public List<EmployerMasterEntity> getEmployerMasterListByName(String employerName) throws ApplicationException {
		List<EmployerMasterEntity> employerList = new ArrayList<EmployerMasterEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			Criteria criteria = newSession.createCriteria(EmployerMasterEntity.class);

			if (employerName != null) {
				criteria = criteria.add(Restrictions.ilike("employerName", "%" + employerName + "%"));
			}
			employerList = criteria.list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerMasterListByName => Unable to fetch employers by name: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprmstrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerList;
	}

	@Override
	public EmployerMasterEntity getEmployerMasterById(Long employerId) throws ApplicationException {
		List<EmployerMasterEntity> employerMasterEntityList = new ArrayList<EmployerMasterEntity>();
		EmployerMasterEntity employerMasterEntity = new EmployerMasterEntity();
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			employerMasterEntityList = (List<EmployerMasterEntity>) newSession
					.createCriteria(EmployerMasterEntity.class).add(Restrictions.eq("employerId", employerId)).list();

			if (employerMasterEntityList != null && employerMasterEntityList.size() > 0) {
				employerMasterEntity = employerMasterEntityList.get(0);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerMasterById => Unable to fetch employerMaster: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprmstr.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerMasterEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<EmployerMasterEntity> getRelatedEmployerMasterList(String fein, String relatedFein, Long employerId)
			throws ApplicationException {
		List<EmployerMasterEntity> employerList = new ArrayList<EmployerMasterEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			if (fein != null || relatedFein != null) {
				Criteria criteria = newSession.createCriteria(EmployerMasterEntity.class);
				if (relatedFein != "") {
					criteria = criteria.add(Restrictions.or(Restrictions.like("fein", fein + "%", MatchMode.EXACT),
							Restrictions.like("relatedFein", relatedFein + "%", MatchMode.EXACT)));
				} else {
					criteria = criteria.add(Restrictions.like("fein", fein + "%", MatchMode.EXACT));
				}
				if (employerId != null) {
					criteria = criteria.add(Restrictions.ne("employerId", new Long(employerId)));
				}

				employerList = criteria.list();
			}

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getRelatedEmployerMasterList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprmstrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerList;
	}

	private static final String GET_RELATED_EMPLOYER_BY_EMP_ID = " SELECT  EMPR.EMPR_NME, EMPR.EMPR_ID, EMPR.FEIN, EMPR.RLT_EMPR_ID, EMPR_ADDR.ADDR_ID, EMPR_ADDR.CTY_NME,   "
			+ "					 EMPR_ADDR.STR1, EMPR_ADDR.STR2, EMPR_ADDR.ST_CDE, EMPR_ADDR.CNTY_CDE "
			+ "					, EMPR_ADDR.PHNE,EMPR_ADDR.ZIP1,EMPR_ADDR.ZIP2  FROM TNC_EMT_EMPLOYER EMPR "
			+ "                    INNER JOIN TNC_EMT_EMPLOYER_ADDRESS EMPR_ADDR ON EMPR.EMPR_ID = EMPR_ADDR.RLT_EMPR_ID  "
			+ "                    WHERE EMPR_ADDR.EMPR_ID = :empId  and EMPR_ADDR.RLT_EMPR_ID is not null ";

	@SuppressWarnings("unchecked")
	@Override
	public List<FroiEmployerDBA> getRelatedEmployerMasterList(Long employerId) throws ApplicationException {

		List<FroiEmployerDBA> froiEmployerDBAList = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();
			froiEmployerDBAList = new ArrayList<FroiEmployerDBA>();

			Query query = null;

			query = newSession.createSQLQuery(GET_RELATED_EMPLOYER_BY_EMP_ID);
			query.setParameter("empId", employerId);

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiEmployerDBA sourceData = new FroiEmployerDBA();

				sourceData.setEmprName(nullCheck(object[0]));
				if (null != object[1]) {
					sourceData.setEmprId(Long.parseLong(nullCheck(object[1])));
				} else {
					sourceData.setEmprId(null);
				}

				sourceData.setFein(nullCheck(object[2]));
				if (null != object[3]) {
					sourceData.setRltEmprId(Long.parseLong(nullCheck(object[3])));
				} else {
					sourceData.setRltEmprId(null);
				}

				if (null != object[4]) {
					sourceData.setAddrId(Long.parseLong(nullCheck(object[4])));
				} else {
					sourceData.setAddrId(null);
				}
				if (null != object[5]) {
					sourceData.setCityName(nullCheck(object[5]));
				} else {
					sourceData.setCityName(null);
				}

				sourceData.setAddrStr1(nullCheck(object[6]));
				sourceData.setAddrStr2(nullCheck(object[7]));

				if (null != object[8]) {
					sourceData.setStateCode(nullCheck(object[8]));
				} else {
					sourceData.setStateCode(null);
				}
				if (null != object[9]) {
					sourceData.setCntyCode(Integer.parseInt(nullCheck(object[9])));
				} else {
					sourceData.setCntyCode(null);
				}

				if (null != object[10]) {
					sourceData.setPhoneNumber(nullCheck(object[10]));
				} else {
					sourceData.setPhoneNumber(null);
				}

				if (null != object[11]) {
					sourceData.setZip(Integer.parseInt(nullCheck(object[11])));
				} else {
					sourceData.setZip(null);
				}
				if (null != object[12]) {
					sourceData.setZip4(Integer.parseInt(nullCheck(object[12])));
				} else {
					sourceData.setZip4(null);
				}
				froiEmployerDBAList.add(sourceData);

			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Error in  getEmployersByFein ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		return froiEmployerDBAList;

	}

	@Override
	public List<EmployerAddressEntity> getEmployerAddressList(Long employerId) throws ApplicationException {
		List<EmployerAddressEntity> employerAddressList = new ArrayList<EmployerAddressEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			employerAddressList = newSession.createCriteria(EmployerAddressEntity.class)
					.add(Restrictions.eq("employerId", new Long(employerId))).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerAddressList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.empraddrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddressList;
	}

	public EmployerAddressEntity getEmployerAddressOnAdresId(Long addressId, Session newSession)
			throws ApplicationException {
		List<EmployerAddressEntity> employerAddressList = new ArrayList<EmployerAddressEntity>();
		EmployerAddressEntity employerAddress = new EmployerAddressEntity();
		if(newSession==null) {
			newSession = getSession();
			newSession.beginTransaction();
		}
		

		try {

			employerAddressList = newSession.createCriteria(EmployerAddressEntity.class)
					.add(Restrictions.eq("addressId", new Long(addressId))).list();

			if (employerAddressList != null && employerAddressList.size() > 0) {
				employerAddress = employerAddressList.get(0);
			}

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerAddressList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.empraddrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddress;
	}

	public EmployerAddressEntity getEmplAddOnAddIdEmpIdRelEmpId(Long addressId, Long employerId, Long relatedEmployerId,
			Session newSession,RelatedEmployerPojo rltEmpr) throws ApplicationException {
		List<EmployerAddressEntity> employerAddressList = new ArrayList<EmployerAddressEntity>();
		EmployerAddressEntity employerAddress = new EmployerAddressEntity();

		try {

			employerAddressList = newSession.createCriteria(EmployerAddressEntity.class)
					.add(Restrictions.eq("employerId", employerId))
					.add(Restrictions.eq("address1", rltEmpr.getEmprAddress1()).ignoreCase())
					.add(Restrictions.eq("city", rltEmpr.getEmprCity()).ignoreCase())
					.add(Restrictions.eq("relatedEmployerId", relatedEmployerId)).list();

			if (employerAddressList != null && employerAddressList.size() > 0) {
				employerAddress = employerAddressList.get(0);
			}

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerAddressList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.empraddrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddress;
	}

	public EmployerAddressEntity getEmplAddOnAddIdEmpId(Long addressId, Long employerId, Session newSession)
			throws ApplicationException {
		List<EmployerAddressEntity> employerAddressList = new ArrayList<EmployerAddressEntity>();
		EmployerAddressEntity employerAddress = new EmployerAddressEntity();

		try {

			employerAddressList = newSession.createCriteria(EmployerAddressEntity.class)
					.add(Restrictions.eq("employerId", employerId)).add(Restrictions.eq("addressId", addressId))
					.add(Restrictions.isNull("relatedEmployerId"))

					.list();

			if (employerAddressList != null && employerAddressList.size() > 0) {
				employerAddress = employerAddressList.get(0);
			}

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerAddressList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.empraddrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddress;
	}

	@Override
	public List<EmployerIndividualEntity> getEmployerIndividualList(Long employerId) throws ApplicationException {
		List<EmployerIndividualEntity> employerIndividualList = new ArrayList<EmployerIndividualEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			employerIndividualList = newSession.createCriteria(EmployerIndividualEntity.class)
					.add(Restrictions.eq("employerId", new Long(employerId))).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerIndividualList => Unable to fetch employer individual: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprindvlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerIndividualList;
	}

	@Override
	public List<EmployerOwnerMappingEntity> getEmployerOwnerMappingList(Long employerId) throws ApplicationException {
		List<EmployerOwnerMappingEntity> employerOwnerMappingList = new ArrayList<EmployerOwnerMappingEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			employerOwnerMappingList = newSession.createCriteria(EmployerOwnerMappingEntity.class)
					.add(Restrictions.eq("employerOwnerMappingPKEntity.employerId", new Long(employerId))).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerOwnerMappingList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprownrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerOwnerMappingList;
	}

	@Override
	public void removeEmployerParent(EmployerOwnerMappingEntity empOwn) throws ApplicationException {
		Session newSession = getSession();
		try {
			log.info("EmployerMasterDaoImpl::removeDCNAIParty");
			newSession.beginTransaction();

			newSession.delete(empOwn);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::removeEmployerParent => Unable to delete employer parent/ employer owner mapping: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.emprownr.delete.error"), ex);
		} finally {
			closeSession(newSession);
		}
	}

	@Override
	public List<EmployerLocationEntity> getEmployerLocationList(Long employerId, Long addressId)
			throws ApplicationException {
		List<EmployerLocationEntity> employerLocationList = new ArrayList<EmployerLocationEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			employerLocationList = newSession.createCriteria(EmployerLocationEntity.class)
					.add(Restrictions.eq("employerId", new Long(employerId)))
					.add(Restrictions.eq("addressId", new Long(addressId))).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerLocationList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprloclist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerLocationList;
	}

	@Override
	public List<SICCategoriesMasterEntity> getSICCategoriesList() throws ApplicationException {
		List<SICCategoriesMasterEntity> sicCategoriesMasterEntity = new ArrayList<SICCategoriesMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getSICCategoriesList  ");
			newSession = getSession();
			sicCategoriesMasterEntity = (List<SICCategoriesMasterEntity>) newSession
					.createQuery("from SICCategoriesMasterEntity").list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getSICCategoriesList => Unable to fetch sic categories list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.siccat.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return sicCategoriesMasterEntity;
	}

	@Override
	public SICCategoriesMasterEntity getSICCategoriesMaster(String categoryId) throws ApplicationException {
		SICCategoriesMasterEntity sicCategoriesMasterEntity = null;
		Session newSession = null;
		try {
			List<SICCategoriesMasterEntity> sicCategoriesList = null;
			newSession = getSession();

			sicCategoriesList = (List<SICCategoriesMasterEntity>) newSession
					.createCriteria(SICCategoriesMasterEntity.class).add(Restrictions.eq("categoryId", categoryId))
					.list();

			if (sicCategoriesList != null && sicCategoriesList.size() > 0) {
				sicCategoriesMasterEntity = sicCategoriesList.get(0);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getSICCodesMaster => Unable to fetch sicCategory: " + ex);
			throw new ApplicationException(messageUtil.message("empr.siccat.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return sicCategoriesMasterEntity;
	}

	@Override
	public List<ModuleMasterEntity> getModuleMasterList() throws ApplicationException {
		List<ModuleMasterEntity> moduleMasterEntityList = new ArrayList<ModuleMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getModuleMasterList  ");
			newSession = getSession();
			moduleMasterEntityList = (List<ModuleMasterEntity>) newSession.createQuery("from ModuleMasterEntity")
					.list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getModuleMasterList => Unable to fetch module master list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.module.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return moduleMasterEntityList;
	}

	@Override
	public ModuleMasterEntity getModuleMaster(String moduleId) throws ApplicationException {
		ModuleMasterEntity moduleMasterEntity = null;
		Session newSession = null;
		try {
			List<ModuleMasterEntity> moduleMasterEntityList = null;
			newSession = getSession();

			moduleMasterEntityList = (List<ModuleMasterEntity>) newSession.createCriteria(ModuleMasterEntity.class)
					.add(Restrictions.eq("moduleId", moduleId)).list();

			if (moduleMasterEntityList != null && moduleMasterEntityList.size() > 0) {
				moduleMasterEntity = moduleMasterEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getModuleMaster => Unable to fetch module master: " + ex);
			throw new ApplicationException(messageUtil.message("empr.module.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return moduleMasterEntity;
	}

	@Override
	public EmployerAddressEntity createOrUpdateEmployerAddress(EmployerAddressEntity employerAddressEntity)
			throws ApplicationException {
		Session newSession = null;
		EmployerAddressEntity employerAddressEntity1;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateEmployerAddress => EmployerAddressEntity data="
					+ employerAddressEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();

			if ("New".equalsIgnoreCase(employerAddressEntity.getAction())) {
				employerAddressEntity.setAddressId(getNewSequenceId("TNC_EMPR_ADDR_SEQ"));
				employerAddressEntity.setCreatedDate(newDate);
				employerAddressEntity.setLastUpdatedDate(newDate);
			} else {
				employerAddressEntity.setLastUpdatedBy(UserUtil.getUserId());
				employerAddressEntity.setLastUpdatedDate(newDate);
			}
			newSession.saveOrUpdate(employerAddressEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateEmployerAddress => Unable to create/update employer address: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.empraddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddressEntity;
	}

	@Override
	public EmployerLocationEntity createOrUpdateEmployerLocation(EmployerLocationEntity employerLocationEntity)
			throws ApplicationException {
		Session newSession = null;
		/* EmployerLocationEntity employerLocationEntity1; */
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateEmployerLocation => EmployerLocationEntity data="
					+ employerLocationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employerLocationEntity.getAction())) {
				employerLocationEntity.setLocationId(getNewSequenceId("TNC_EMPR_LOC_SEQ"));
				employerLocationEntity.setCreatedDate(newDate);
				employerLocationEntity.setLastUpdatedDate(newDate);
			} else {
				employerLocationEntity.setLastUpdatedDate(newDate);
				employerLocationEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(employerLocationEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateEmployerLocation => Unable to create/update employer location: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.emprloc.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerLocationEntity;
	}

	@Override
	public EmployerIndividualEntity createOrUpdateEmployerIndividual(EmployerIndividualEntity employerIndividualEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateEmployerIndividual => EmployerIndividualEntity data="
					+ employerIndividualEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employerIndividualEntity.getAction())) {
				employerIndividualEntity.setIndividualId(getNewSequenceId("TNC_EMPR_INDV_SEQ"));

				employerIndividualEntity.setCreatedDate(newDate);
				employerIndividualEntity.setLastUpdatedDate(newDate);
			} else {
				employerIndividualEntity.setLastUpdatedDate(newDate);
				employerIndividualEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(employerIndividualEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateEmployerIndividual => Unable to create/update employer individual: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.individual.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerIndividualEntity;
	}

	@Override
	public EmployerLocationProgramEntity createOrUpdateEmployerLocationProgram(
			EmployerLocationProgramEntity employerLocationProgramEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info(
					"EmployerMasterDaoImpl::createOrUpdateEmployerLocationProgram => employerLocationProgramEntity data="
							+ employerLocationProgramEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employerLocationProgramEntity.getAction())) {
				employerLocationProgramEntity.setCreatedDate(newDate);
				employerLocationProgramEntity.setLastUpdatedDate(newDate);
			} else {
				employerLocationProgramEntity.setLastUpdatedDate(newDate);
				employerLocationProgramEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(employerLocationProgramEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateEmployerLocationProgram => Unable to create/update employer location program: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.locprgm.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerLocationProgramEntity;
	}

	@Override
	public EmployerLocationSICCodeEntity createOrUpdateEmployerLocationSICCode(
			EmployerLocationSICCodeEntity employerLocationSICCodeEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info(
					"EmployerMasterDaoImpl::createOrUpdateEmployerLocationSICCode => employerLocationSICCodeEntity data="
							+ employerLocationSICCodeEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employerLocationSICCodeEntity.getAction())) {

				employerLocationSICCodeEntity.setLocationSICID(getNewSequenceId("TNC_EMPR_LOC_SIC_SEQ"));

				employerLocationSICCodeEntity.setCreatedDate(newDate);
				employerLocationSICCodeEntity.setLastUpdatedDate(newDate);
			} else {
				employerLocationSICCodeEntity.setLastUpdatedDate(newDate);
				employerLocationSICCodeEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(employerLocationSICCodeEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateEmployerLocationSICCode => Unable to create/update employer location sic code: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.locsic.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerLocationSICCodeEntity;
	}

	@Override
	public EmployerOwnerMappingEntity createOrUpdateEmployerOwnerMapping(
			EmployerOwnerMappingEntity employerOwnerMappingEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateEmployerOwnerMapping => employerOwnerMappingEntity data="
					+ employerOwnerMappingEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(employerOwnerMappingEntity.getAction())) {
				employerOwnerMappingEntity.setUserId(employerOwnerMappingEntity.getLastUpdatedBy());
				employerOwnerMappingEntity.setCreatedDate(newDate);
				employerOwnerMappingEntity.setLastUpdatedDate(newDate);
			} else {
				employerOwnerMappingEntity.setLastUpdatedDate(newDate);
				employerOwnerMappingEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(employerOwnerMappingEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateEmployerOwnerMapping => Unable to create/update employer owner mapping: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.ownrmap.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerOwnerMappingEntity;
	}

	@Override
	public SelfInsuredEmployerDEntity createOrUpdateSelfInsuredEmployerD(
			SelfInsuredEmployerDEntity selfInsuredEmployerDEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateSelfInsuredEmployerD => selfInsuredEmployerDEntity data="
					+ selfInsuredEmployerDEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(selfInsuredEmployerDEntity.getAction())) {
				selfInsuredEmployerDEntity.setLocationId(courtOrderDao.getNewSequenceId("TNC_SELF_INSD_D_SEQ"));
				selfInsuredEmployerDEntity.setCreatedDate(newDate);
				selfInsuredEmployerDEntity.setLastUpdatedDate(newDate);
			} else {
				selfInsuredEmployerDEntity.setLastUpdatedDate(newDate);
				selfInsuredEmployerDEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(selfInsuredEmployerDEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateSelfInsuredEmployerD => Unable to create/update self insured employerd: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.selfinsuredd.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return selfInsuredEmployerDEntity;
	}

	@Override
	public SelfInsuredEmployerHEntity createOrUpdateSelfInsuredEmployerH(
			SelfInsuredEmployerHEntity selfInsuredEmployerHEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::createOrUpdateSelfInsuredEmployerH => selfInsuredEmployerHEntity data="
					+ selfInsuredEmployerHEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(selfInsuredEmployerHEntity.getAction())) {
				selfInsuredEmployerHEntity.setCreatedDate(newDate);
				selfInsuredEmployerHEntity.setLastUpdatedDate(newDate);
			} else {
				selfInsuredEmployerHEntity.setLastUpdatedDate(newDate);
				selfInsuredEmployerHEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(selfInsuredEmployerHEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::createOrUpdateSelfInsuredEmployerH => Unable to create/update self insured employerh: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.selfinsuredh.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return selfInsuredEmployerHEntity;
	}

	/**
	 * This method is used to retrieve the list of all the Form Master Entities.
	 * 
	 * @author cg10934
	 * @param none
	 * @return List<FormMasterEntity> list of FormMasterEntity objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<FormMasterEntity> getFormMasterList() throws ApplicationException {
		List<FormMasterEntity> formMasterEntityList = new ArrayList<FormMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getFormMasterList  ");
			newSession = getSession();
			formMasterEntityList = (List<FormMasterEntity>) newSession.createQuery("from FormMasterEntity").setMaxResults(100).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getFormMasterList => Unable to fetch form master list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.form.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return formMasterEntityList;
	}

	/**
	 * This method is used to retrieve a Form Master Entity for the given form Id.
	 * 
	 * @author cg10934
	 * @param formId of type String
	 * @return FormMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FormMasterEntity getFormMaster(String formId) throws ApplicationException {
		FormMasterEntity formMasterEntity = null;
		Session newSession = null;
		try {
			List<FormMasterEntity> formMasterEntityList = null;
			newSession = getSession();

			formMasterEntityList = (List<FormMasterEntity>) newSession.createCriteria(FormMasterEntity.class)
					.add(Restrictions.ilike("formId", formId)).list();

			if (formMasterEntityList != null && formMasterEntityList.size() > 0) {
				formMasterEntity = formMasterEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getFormMaster => Unable to fetch form master: " + ex);
			throw new ApplicationException(messageUtil.message("empr.form.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return formMasterEntity;
	}

	/**
	 * This method is used to inactivate a Form Master Entity for the given
	 * formMasterEntity object.
	 * 
	 * @author cg10934
	 * @param formMasterEntity of type FormMasterEntity
	 * @return FormMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FormMasterEntity inactivateFormMaster(FormMasterEntity formMasterEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("FormMasterDaoImpl::inactivateFormMaster => FormMasterEntity data=" + formMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			formMasterEntity.setCloseDate(newDate);
			formMasterEntity.setLastUpdatedDate(newDate);
			formMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(formMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("FormMasterDaoImpl::inactivateFormMaster => Unable to inactivate FormMasterAddress: " + ex);
			throw new ApplicationException(messageUtil.message("form.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return formMasterEntity;

	}

	/**
	 * This method is used to reactivate a Form Master Entity for the given
	 * formMasterEntity object.
	 * 
	 * @author cg10934
	 * @param formMasterEntity of type FormMasterEntity
	 * @return FormMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FormMasterEntity reactivateFormMaster(FormMasterEntity formMasterEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("FormMasterDaoImpl::reactivateFormMaster => FormMasterEntity data=" + formMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			formMasterEntity.setCloseDate(null);
			formMasterEntity.setLastUpdatedDate(newDate);
			formMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(formMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("FormMasterDaoImpl::reactivateFormMaster => Unable to inactivate FormMasterAddress: " + ex);
			throw new ApplicationException(messageUtil.message("form.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return formMasterEntity;

	}

	/**
	 * This method is used to create or update a Form Master Entity object and
	 * return it.
	 * 
	 * @author cg10934
	 * @param formMasterEntity of type FormMasterEntity
	 * @return FormMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FormMasterEntity createOrUpdateFormMaster(FormMasterEntity formMasterEntity) throws ApplicationException {
		Session newSession = null;

		try {
			log.info("FormMasterDaoImpl::createOrUpdateFormMaster => FormMasterEntity data="
					+ formMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();

			if ("New".equalsIgnoreCase(formMasterEntity.getAction())) {
				formMasterEntity.setCreatedDate(newDate);
				formMasterEntity.setLastUpdatedDate(newDate);
			} else {
				formMasterEntity.setLastUpdatedDate(newDate);
				formMasterEntity.setLastUpdatedBy(UserUtil.getUserId());
			}
			newSession.saveOrUpdate(formMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("FormMasterDaoImpl::createOrUpdateFormMaster => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return formMasterEntity;
	}

	/**
	 * This method is used to retrieve a list of Form Master Entity objects for the
	 * given Form Master object.
	 * 
	 * @author cg10934
	 * @param form of type FormMaster
	 * @return List<FormMasterEntity> list of FormMasterEntity objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<FormMasterEntity> getFormMasterSearchList(FormMaster form) throws ApplicationException {
		List<FormMasterEntity> formList = new ArrayList<FormMasterEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			Criteria criteria = newSession.createCriteria(FormMasterEntity.class);
			if (form.getFormId() != null && !form.getFormId().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("formMasterPKEntity.formId", "%" + form.getFormId() + "%"));
			}

			if (form.getModuleId() != null && !form.getModuleId().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.eq("formMasterPKEntity.moduleId", form.getModuleId()));
			}

			if (form.getFormDescription() != null && !form.getFormDescription().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("formDescription", "%" + form.getFormDescription() + "%"));
			}

			if (form.getCloseDate() != null) {
				Date minDate = form.getCloseDate();
				Date maxDate = new Date(minDate.getTime() + TimeUnit.DAYS.toMillis(1));
				criteria = criteria.add(
						Restrictions.and(Restrictions.ge("closeDate", minDate), Restrictions.lt("closeDate", maxDate)));

			}
			criteria.setMaxResults(100);
			formList = criteria.list();

		} catch (Exception ex) {
			log.error("FormMasterDaoImpl::getFormMasterList => Unable to fetch form: " + ex);
			throw new ApplicationException(messageUtil.message("formlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return formList;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getBusinessTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getBusinessTypeList  ");
			newSession = getSession();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class).add(Restrictions.eq("columnName", "BUS_TYP"))
					.add(Restrictions.eq("tableName", "TNC_EMT_EMPLOYER")).addOrder(Order.asc("statusDescription"))
					.list();

		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::getBusinessTypeList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.busityp.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getStatusDescriptionByType(String type) throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		String columnName = "";
		String tableName = "";
		if(type.equals("owner")) {
			columnName = "OWNR_TYP";
			tableName = "TNC_EMT_EMPLOYER_INDIVIDUAL";
		}
		else if(type.equals("ownership")){
			columnName = "OWNRSHP_TYP";
			tableName = "TNC_EMT_EMPLOYER";
		}
		try {
			log.info("EmployerMasterDaoImpl::getOwnershipTypeList  ");
			newSession = getSession();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", columnName))
					.add(Restrictions.eq("tableName", tableName)).addOrder(Order.asc("statusDescription"))
					.list();

		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::getOwnershipTypeList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.ownrtyp.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getHomeOfficeIndicatorList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getHomeOfficeIndicatorList  ");
			newSession = getSession();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", "HME_OFFC_IND"))
					.add(Restrictions.eq("tableName", "TNC_EMT_EMPLOYER_LOCATION"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::getHomeOfficeIndicatorList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.homeoff.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public MessagesMasterEntity getMessagesMasterEntity(Integer messageCode, Integer messageType)
			throws ApplicationException {
		MessagesMasterEntity messagesMasterEntity = new MessagesMasterEntity();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getMessagesMasterEntity  ");
			newSession = getSession();
			messagesMasterEntity = (MessagesMasterEntity) newSession.createCriteria(MessagesMasterEntity.class)
					.add(Restrictions.eq("messageCode", messageCode)).add(Restrictions.eq("messageType", messageType))
					.uniqueResult();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getMessagesMasterEntity => Unable to fetch MessagesMasterEntity : " + ex);
			throw new ApplicationException(messageUtil.message("msg.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return messagesMasterEntity;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getInsuredEmployerTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getInsuredEmployerTypeList  ");
			newSession = getSession();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", "INSD_EMPR_TYP"))
					.add(Restrictions.eq("tableName", "TNC_EMT_EMPLOYER_LOCATION"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::getInsuredEmployerTypeList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.insemprtyp.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getCoverageTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getCoverageTypeList  ");
			newSession = getSession();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class).add(Restrictions.eq("columnName", "CVR_TYP"))
					.add(Restrictions.eq("tableName", "TNC_EMT_EMPLOYER_LOCATION"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::getCoverageTypeList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.covtyp.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getAddressTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getAddressTypeList  ");
			newSession = getSession();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class).add(Restrictions.eq("columnName", "ADDR_TYP"))
					.add(Restrictions.eq("tableName", "TNC_EMT_EMPLOYER_LOCATION"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::getAddressTypeList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.addrtyp.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getProgramTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getProgramTypeList  ");
			newSession = getSession();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class).add(Restrictions.eq("columnName", "PGM_TYP"))
					.add(Restrictions.eq("tableName", "TNC_EMT_EMPLOYER_LOCATION"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::getProgramTypeList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.prgmtyp.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public List<FroiEmployerDBA> getEmployersByFein(String fein) {
		List<FroiEmployerDBA> froiEmployerDBAList = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					" SELECT  EMPR.EMPR_NME, EMPR.EMPR_ID, EMPR.FEIN, EMPR.RLT_EMPR_ID, EMPR_ADDR.ADDR_ID, EMPR_ADDR.CTY_NME,   "
							+ " EMPR_ADDR.STR1, EMPR_ADDR.STR2,  EMPR_LOC.LOC_ID,  EMPR_LOC.LOC_NME,  EMPR_ADDR.CLOS_DTE ,EMPR_ADDR.ST_CDE, EMPR_ADDR.CNTY_CDE ,EMPR_ADDR.PHNE,EMPR_ADDR.ZIP1,EMPR_ADDR.ZIP2  FROM TNC_EMT_EMPLOYER EMPR, "
							+ "  TNC_EMT_EMPLOYER_ADDRESS EMPR_ADDR,  TNC_EMT_EMPLOYER_LOCATION EMPR_LOC     ");

			sbQuery.append(" WHERE ");
			sbQuery.append(" ( EMPR.EMPR_ID = EMPR_ADDR.EMPR_ID ) and    ");
			sbQuery.append(" ( EMPR_LOC.ADDR_ID = EMPR_ADDR.ADDR_ID )       ");
			if (fein != null && fein.length() > 0) {
				sbQuery.append(" and (TRIM(EMPR.FEIN) LIKE  '%");
				sbQuery.append(fein);
				sbQuery.append("%'  ");
				sbQuery.append(" OR ");
				sbQuery.append("  (UPPER(TRIM(EMPR.EMPR_NME)) LIKE UPPER('%");
				sbQuery.append(fein.trim());
				sbQuery.append("%' ))) ");
			}
			sbQuery.append(" order by EMPR.EMPR_NME ");

			froiEmployerDBAList = new ArrayList<FroiEmployerDBA>();

			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiEmployerDBA sourceData = new FroiEmployerDBA();

				sourceData.setEmprName(nullCheck(object[0]));
				if (null != object[1]) {
					sourceData.setEmprId(Long.parseLong(nullCheck(object[1])));
				} else {
					sourceData.setEmprId(null);
				}

				sourceData.setFein(nullCheck(object[2]));
				if (null != object[3]) {
					sourceData.setRltEmprId(Long.parseLong(nullCheck(object[3])));
				} else {
					sourceData.setRltEmprId(null);
				}

				if (null != object[4]) {
					sourceData.setAddrId(Long.parseLong(nullCheck(object[4])));
				} else {
					sourceData.setAddrId(null);
				}
				if (null != object[5]) {
					sourceData.setCityName(nullCheck(object[5]));
				} else {
					sourceData.setCityName(null);
				}

				sourceData.setAddrStr1(nullCheck(object[6]));
				sourceData.setAddrStr2(nullCheck(object[7]));
				if (null != object[8]) {
					sourceData.setLocId(Integer.parseInt(nullCheck(object[8])));
				} else {
					sourceData.setLocId(null);
				}
				if (null != object[9]) {
					sourceData.setLocName(nullCheck(object[9]));
				} else {
					sourceData.setLocName(null);
				}

				if (null != object[11]) {
					sourceData.setStateCode(nullCheck(object[11]));
				} else {
					sourceData.setStateCode(null);
				}
				if (null != object[12]) {
					sourceData.setCntyCode(Integer.parseInt(nullCheck(object[12])));
				} else {
					sourceData.setCntyCode(null);
				}

				if (null != object[13]) {
					sourceData.setPhoneNumber(nullCheck(object[13]));
				} else {
					sourceData.setPhoneNumber(null);
				}

				if (null != object[14]) {
					sourceData.setZip(Integer.parseInt(nullCheck(object[14])));
				} else {
					sourceData.setZip(null);
				}
				if (null != object[15]) {
					sourceData.setZip4(Integer.parseInt(nullCheck(object[15])));
				} else {
					sourceData.setZip4(null);
				}
				froiEmployerDBAList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println("Error in  getEmployersByFein ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		return froiEmployerDBAList;
	}

	@Override
	public FroiEmployerDBA getEmployersByEmprAddrId(Long emprAddrId) {
		List<FroiEmployerDBA> froiEmployerDBAList = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					" SELECT  EMPR.EMPR_NME, EMPR.EMPR_ID, EMPR.FEIN, EMPR.RLT_EMPR_ID, EMPR_ADDR.ADDR_ID, EMPR_ADDR.CTY_NME,   "
							+ " EMPR_ADDR.STR1, EMPR_ADDR.STR2,  EMPR_LOC.LOC_ID,  EMPR_LOC.LOC_NME,  EMPR_ADDR.CLOS_DTE ,EMPR_ADDR.ST_CDE, EMPR_ADDR.CNTY_CDE ,EMPR_ADDR.PHNE,EMPR_ADDR.ZIP1,EMPR_ADDR.ZIP2 FROM TNC_EMT_EMPLOYER EMPR, "
							+ "  TNC_EMT_EMPLOYER_ADDRESS EMPR_ADDR,  TNC_EMT_EMPLOYER_LOCATION EMPR_LOC     ");

			sbQuery.append(" WHERE ");
			sbQuery.append(" ( EMPR.EMPR_ID = EMPR_ADDR.EMPR_ID ) and    ");
			sbQuery.append(" ( EMPR_LOC.ADDR_ID = EMPR_ADDR.ADDR_ID ) and      ");
			sbQuery.append(" (TRIM(EMPR_ADDR.ADDR_ID) =  '");
			sbQuery.append(emprAddrId);
			sbQuery.append("' ) ");
			froiEmployerDBAList = new ArrayList<FroiEmployerDBA>();

			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiEmployerDBA sourceData = new FroiEmployerDBA();

				sourceData.setEmprName(nullCheck(object[0]));
				if (null != object[1]) {
					sourceData.setEmprId(Long.parseLong(nullCheck(object[1])));
				} else {
					sourceData.setEmprId(null);
				}

				sourceData.setFein(nullCheck(object[2]));
				if (null != object[3]) {
					sourceData.setRltEmprId(Long.parseLong(nullCheck(object[3])));
				} else {
					sourceData.setRltEmprId(null);
				}

				if (null != object[4]) {
					sourceData.setAddrId(Long.parseLong(nullCheck(object[4])));
				} else {
					sourceData.setAddrId(null);
				}
				if (null != object[5]) {
					sourceData.setCityName(nullCheck(object[5]));
				} else {
					sourceData.setCityName(null);
				}

				sourceData.setAddrStr1(nullCheck(object[6]));
				sourceData.setAddrStr2(nullCheck(object[7]));
				if (null != object[8]) {
					sourceData.setLocId(Integer.parseInt(nullCheck(object[8])));
				} else {
					sourceData.setLocId(null);
				}
				if (null != object[9]) {
					sourceData.setLocName(nullCheck(object[9]));
				} else {
					sourceData.setLocName(null);
				}

				if (null != object[11]) {
					sourceData.setStateCode(nullCheck(object[11]));
				} else {
					sourceData.setStateCode(null);
				}
				if (null != object[12]) {
					sourceData.setCntyCode(Integer.parseInt(nullCheck(object[12])));
				} else {
					sourceData.setCntyCode(null);
				}

				if (null != object[13]) {
					sourceData.setPhoneNumber(nullCheck(object[13]));
				} else {
					sourceData.setPhoneNumber(null);
				}

				if (null != object[14]) {
					sourceData.setZip(Integer.parseInt(nullCheck(object[14])));
				} else {
					sourceData.setPhoneNumber(null);
				}
				if (null != object[15]) {
					sourceData.setZip4(Integer.parseInt(nullCheck(object[15])));
				} else {
					sourceData.setZip4(null);
				}
				froiEmployerDBAList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println("Error in  getEmployersByFein ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		FroiEmployerDBA froiEmployerDBA = null;
		if (froiEmployerDBAList != null && froiEmployerDBAList.size() > 0) {
			froiEmployerDBA = froiEmployerDBAList.get(0);
		}

		return froiEmployerDBA;
	}

	public static String nullCheck(Object param) {
		if (param != null) {
			return param.toString();
		} else {
			return "";
		}
	}

	@Override
	public List<IAIABCSourceCategoryEntity> getSourceCatEntityList() throws ApplicationException {
		List<IAIABCSourceCategoryEntity> sourceCategoryList = new ArrayList<IAIABCSourceCategoryEntity>();
		Session newSession = null;

		try {
			newSession = getSession();
			sourceCategoryList = (List<IAIABCSourceCategoryEntity>) newSession
					.createQuery("from IAIABCSourceCategoryEntity").list();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getSourceCatEntityList => Unable to fetch bodypart list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.bodypart.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return sourceCategoryList;
	}

	@Override
	public List<IAIABCSourceEntity> getSourceEntityList() throws ApplicationException {
		List<IAIABCSourceEntity> sourceList = new ArrayList<IAIABCSourceEntity>();
		Session newSession = null;

		try {
			newSession = getSession();
			sourceList = (List<IAIABCSourceEntity>) newSession.createQuery("from IAIABCSourceEntity").list();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getSourceEntityList => Unable to fetch bodypart list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.bodypart.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return sourceList;
	}

	@Override
	public List<IAIABCBodyPartCategoryEntity> getBodyPartCatEntityList() throws ApplicationException {
		List<IAIABCBodyPartCategoryEntity> bodyPartCatList = new ArrayList<IAIABCBodyPartCategoryEntity>();
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getCountyList  ");
			newSession = getSession();
			bodyPartCatList = (List<IAIABCBodyPartCategoryEntity>) newSession
					.createQuery("from IAIABCBodyPartCategoryEntity").list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getBodyPartCatEntityList => Unable to fetch bodypartCat list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.bodypartcat.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return bodyPartCatList;
	}

	@Override
	public List<IAIABCBodyPartEntity> getBodyPartEntityList() throws ApplicationException {
		List<IAIABCBodyPartEntity> bodyPartList = new ArrayList<IAIABCBodyPartEntity>();
		Session newSession = null;

		try {
			newSession = getSession();
			bodyPartList = (List<IAIABCBodyPartEntity>) newSession
					.createQuery("from IAIABCBodyPartEntity order by iaBodyPartDesc").list();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getBodyPartEntityList => Unable to fetch bodypart list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.bodypart.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return bodyPartList;
	}

	@Override
	public List<IAIABCBodyPartEntity> getBodyPartEntityList(String bodyPatCategoryId) throws ApplicationException {
		List<IAIABCBodyPartEntity> bodyPartList = new ArrayList<IAIABCBodyPartEntity>();
		Session newSession = null;

		try {
			newSession = getSession();
			Criteria criteria = newSession.createCriteria(IAIABCBodyPartEntity.class);
			if (bodyPatCategoryId != null) {
				criteria = criteria.add(Restrictions.eq("iaBodyPartCatId", bodyPatCategoryId));
			}
			bodyPartList = criteria.list();
			// bodyPartList= (List<IAIABCBodyPartEntity>) newSession.createQuery("from
			// IAIABCBodyPartEntity").list();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getBodyPartEntityList => Unable to fetch bodypart list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.bodypart.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return bodyPartList;
	}

	public Long getNewSequenceId(String sequenceName) throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		StringBuilder sbQuery = new StringBuilder();
		sbQuery.append("SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(" + sequenceName
				+ ".NEXTVAL, 6, '0') )  FROM DUAL");
		try {
			newSession = getSession();
			log.info("StatisticalDataFormDaoImpl::getNewSequenceId ");
			claimTranQuery = newSession.createSQLQuery(sbQuery.toString());
			Object claimTranObj = claimTranQuery.uniqueResult();
			claimTranNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewSequenceId => Unable to get new sequence Id: " + ex);
			throw new ApplicationException(messageUtil.message("seqId.gen.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimTranNumber;
	}

	@Override
	public List<StateMasterEntity> getStateMasterByCriteria(StateMaster stateMstr) throws ApplicationException {
		List<StateMasterEntity> stateMstrList = new ArrayList<StateMasterEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			Criteria criteria = newSession.createCriteria(StateMasterEntity.class);
			if (stateMstr.getStateCode() != null) {
				criteria = criteria.add(Restrictions.eq("stateCode", stateMstr.getStateCode()));
			}

			if (stateMstr.getStateName() != null && !stateMstr.getStateName().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.eq("stateName", stateMstr.getStateName().trim().toUpperCase()));
			}

			if (stateMstr.getCloseDateDT() != null && !stateMstr.getCloseDateDT().toString().equalsIgnoreCase("null")) {
				Date minDate = stateMstr.getCloseDateDT();
				Date maxDate = new Date(minDate.getTime() + TimeUnit.DAYS.toMillis(1));
				criteria = criteria.add(
						Restrictions.and(Restrictions.ge("closeDate", minDate), Restrictions.lt("closeDate", maxDate)));

			}

			stateMstrList = criteria.setMaxResults(101).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getStateMasterByCriteria => Unable to fetch stateMstr: " + ex);
			throw new ApplicationException(messageUtil.message("stateMstrList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateMstrList;
	}

	@Override
	public List<CountyMasterEntity> getCountyMasterByCriteria(CountyMaster countyMstr) throws ApplicationException {
		List<CountyMasterEntity> countyMstrList = new ArrayList<CountyMasterEntity>();
		Session newSession = null;
		try {
			newSession = getSession();

			Criteria criteria = newSession.createCriteria(CountyMasterEntity.class);
			if (countyMstr.getCountyCode() != null) {
				criteria = criteria.add(Restrictions.eq("countyCode", countyMstr.getCountyCode()));
			}

			if (countyMstr.getCountyName() != null && !countyMstr.getCountyName().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.eq("countyName", countyMstr.getCountyName().trim().toUpperCase()));
			}

			if (countyMstr.getZone() != null && !countyMstr.getZone().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.eq("zone", countyMstr.getZone()));
			}

			if (countyMstr.getCloseDateDT() != null
					&& !countyMstr.getCloseDateDT().toString().equalsIgnoreCase("null")) {
				Date minDate = countyMstr.getCloseDateDT();
				Date maxDate = new Date(minDate.getTime() + TimeUnit.DAYS.toMillis(1));
				criteria = criteria.add(
						Restrictions.and(Restrictions.ge("closeDate", minDate), Restrictions.lt("closeDate", maxDate)));

			}

			countyMstrList = criteria.setMaxResults(101).list();

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getCountyMasterByCriteria => Unable to fetch countyMstr: " + ex);
			throw new ApplicationException(messageUtil.message("countyMstrList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return countyMstrList;
	}

	@Override
	public List<ZipMaster> getZipMasterByCriteria(ZipMaster zipMstr) throws ApplicationException {
		StringBuilder query = new StringBuilder(GET_ZIP_MSTR);
		String whereAnd = " WHERE ";
		if (zipMstr.getZip1() != null) {
			query.append(whereAnd).append(" ZIP1 = ").append(zipMstr.getZip1()).append(" ");
			 whereAnd = " AND ";
		}
		if (zipMstr.getZip2() != null) {
			query.append(whereAnd).append(" ZIP2 = ").append(zipMstr.getZip2()).append(" ");
			 whereAnd = " AND ";
		}
		if (zipMstr.getZone() != null && !zipMstr.getZone().equalsIgnoreCase("null")) {
			query.append(whereAnd).append(" ZNE = '").append(zipMstr.getZone()).append("' ");
			 whereAnd = " AND ";
		}

		if (zipMstr.getCloseDateDT() != null && !zipMstr.getCloseDateDT().toString().equalsIgnoreCase("null")) {
			Date minDate = zipMstr.getCloseDateDT();
			Date maxDate = new Date(minDate.getTime() + TimeUnit.DAYS.toMillis(1));
			
			query.append(whereAnd).append(" CLOS_DTE BETWEEN TO_DATE('").append(format.format(minDate)).append("', 'MM-dd-yyyy') AND TO_DATE('")
			.append(format.format(maxDate)).append("', 'MM-dd-yyyy') ");
			 whereAnd = " AND ";
		}
		
		return getZipListByQuery(query.toString());
	}

	@Override
	public List<EmployerAddress> getAddressAndLocationList(Long emprId) throws ApplicationException {
		List<EmployerAddress> addrLocList = null;
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getAddressAndLocationList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT  DISTINCT " + " EMPADD.ADDR_ID AS ADDR_ADDR_ID, "
					+ "					         EMPADD.EMPR_ID AS ADDR_EMPR_ID,    "
					+ "					         EMPADD.RLT_EMPR_ID AS ADDR_RLTEMPR_ID,    "
					+ "					         EMPADD.STR1,    " + "					         EMPADD.STR2,"
					+ "					         EMPADD.ST_CDE," + "					         EMPADD.CNTY_CDE,"
					+ "					         EMPADD.CTY_NME," + "					         EMPADD.ZIP1,"
					+ "					         EMPADD.ZIP2," + "					         EMPADD.PHNE,"
					+ "							  EMPADD.FAX, " + "					         EMPADD.EMAIL,"
					+ "					         EMPADD.OUT_CTRY_ADDR," + "					         EMPADD.CLOS_DTE,"
					+ "					         EMPADD.USERID," + "					         EMPADD.DTE_CRTE,"
					+ "					         EMPADD.LAST_UPDT_BY,"
					+ "					         EMPADD.DTE_LAST_UPDT,   "
					+ "					         EMPADD.EDI_FLG,    "
					+ "					         EMPLOC.LOC_ID AS LOC_LOC_ID,    "
					+ "					         EMPLOC.LSE_LOC,    "
					+ "					         EMPLOC.LOC_NME,    "
					+ "					         EMPLOC.CVR_TYP,    "
					+ "					         EMPLOC.NBR_OF_EMPL,    "
					+ "					         EMPLOC.HME_OFFC_IND,    					"
					+ "					         EMPLOC.ADDR_TYP,    " + "					         COUN.CNTY_NME    "
					+ "					    FROM TNC_EMT_EMPLOYER_ADDRESS EMPADD  "
					+ "					    INNER JOIN     TNC_EMT_EMPLOYER_LOCATION EMPLOC ON	"
					+ "							( EMPADD.ADDR_ID = EMPLOC.ADDR_ID ) AND  "
					+ "							( EMPADD.EMPR_ID = EMPLOC.EMPR_ID ) "
					+ "					    LEFT JOIN TNC_EMT_COUNTY  COUN ON COUN.CNTY_CDE = EMPADD.CNTY_CDE "
					+ "						WHERE	"
					+ "						    	( EMPADD.EMPR_ID = :employerId )");
			addrLocList = new ArrayList<EmployerAddress>();

			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			query.setLong("employerId", emprId);
			List<Object[]> addrLocObjects = (List<Object[]>) query.list();
			for (Object[] object : addrLocObjects) {
				EmployerAddress addrLocDtl = new EmployerAddress();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					addrLocDtl.setAddressId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					addrLocDtl.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					addrLocDtl.setRelatedEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[2])));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					addrLocDtl.setAddress1(TnCompUtil.nullCheck(object[3]));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					addrLocDtl.setAddress2(TnCompUtil.nullCheck(object[4]));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					addrLocDtl.setStateCode(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					addrLocDtl.setCountyCode(Long.parseLong(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					addrLocDtl.setCity(TnCompUtil.nullCheck(object[7]));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					addrLocDtl.setZip1((Integer.parseInt(TnCompUtil.nullCheck(object[8]))));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					addrLocDtl.setZip2((Integer.parseInt(TnCompUtil.nullCheck(object[9]))));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					addrLocDtl.setTelephone(TnCompUtil.nullCheck(object[10]));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					addrLocDtl.setFax(TnCompUtil.nullCheck(object[11]));
				}
				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					addrLocDtl.setEmail(TnCompUtil.nullCheck(object[12]));
				}
				if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
					addrLocDtl.setOutOfCountryAddress(TnCompUtil.nullCheck(object[13]));
				}
				if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
					addrLocDtl.setCloseDate((Date) object[14]);
				}
				if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
					addrLocDtl.setUserId(TnCompUtil.nullCheck(object[15]));
				}
				if (TnCompUtil.nullCheck(object[16]).trim().length() > 0) {
					addrLocDtl.setCreatedDate((Date) object[16]);
				}
				if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
					addrLocDtl.setLastUpdatedBy(TnCompUtil.nullCheck(object[17]));
				}
				if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
					addrLocDtl.setLastUpdatedDate((Date) object[18]);
				}
				if (TnCompUtil.nullCheck(object[19]).trim().length() > 0) {
					addrLocDtl.setEdiFlag(Boolean.parseBoolean(TnCompUtil.nullCheck(object[19])));
				}
				if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
					addrLocDtl.setLocationId(Long.parseLong(TnCompUtil.nullCheck(object[20])));
				}
				if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
					addrLocDtl.setLeaseLocation(Integer.parseInt(TnCompUtil.nullCheck(object[21])));
				}
				if (TnCompUtil.nullCheck(object[22]).trim().length() > 0) {
					addrLocDtl.setLocationName(TnCompUtil.nullCheck(object[22]));
				}
				if (TnCompUtil.nullCheck(object[23]).trim().length() > 0) {
					addrLocDtl.setCoverageType((Integer.parseInt(TnCompUtil.nullCheck(object[23]))));
				}
				if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
					addrLocDtl.setNumberOfEmployees((Integer.parseInt(TnCompUtil.nullCheck(object[24]))));
				}
				if (TnCompUtil.nullCheck(object[25]).trim().length() > 0) {
					addrLocDtl.setHomeOfficeIndicator(TnCompUtil.nullCheck(object[25]));
				}
				if (TnCompUtil.nullCheck(object[26]).trim().length() > 0) {
					addrLocDtl.setAddrType((Integer.parseInt(TnCompUtil.nullCheck(object[26]))));
				}
				if (TnCompUtil.nullCheck(object[27]).trim().length() > 0) {
					addrLocDtl.setCountyName(TnCompUtil.nullCheck(object[27]));
				}
				addrLocDtl.setHistoryFlag(false);
				addrLocDtl.setSuccess(true);
				addrLocDtl.setError(null);
				addrLocDtl.setSelected(false);
				addrLocDtl.setValidated(0);
				addrLocDtl.setAction("Edit");
				addrLocList.add(addrLocDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getAddressAndLocationList => Unable to fetch addrLocList: " + ex);
			throw new ApplicationException(messageUtil.message("addrLocDtl.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return addrLocList;

	}

	@Override
	public List<EmployerMaster> getSelfInsuredParentList(EmployerMaster employerMaster) throws ApplicationException {
		List<EmployerMaster> selfInsList = null;
		Session newSession = null;
		try {
			log.info("EmployerMasterDaoImpl::getSelfInsuredParentList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT DISTINCT TNC_EMT_EMPLOYER.EMPR_ID AS EMPR_EMPR_ID,"
					+ "         TNC_EMT_EMPLOYER.EMPR_NME,   " + "         TNC_EMT_EMPLOYER.FEIN,   "
					+ "         TNC_EMT_EMPLOYER.MDUL_ID   " + "    FROM TNC_EMT_EMPLOYER,   "
					+ "         TNC_EMT_EMPLOYER_OWNER_MAPPING,   " + "		  TNC_EMT_EMPLOYER_INDIVIDUAL,   "
					+ " 		  TNC_EMT_SELF_INSURED_EMPLOYERH  "
					+ "	WHERE	( TNC_EMT_EMPLOYER_OWNER_MAPPING.OWNR_ID = TNC_EMT_EMPLOYER.EMPR_ID ) AND  "
					+ "	    	( TNC_EMT_EMPLOYER_OWNER_MAPPING.EMPR_ID = :employerId ) AND "
					+ "	    	( TNC_EMT_SELF_INSURED_EMPLOYERH.EMPR_ID = :employerId ) ");
			selfInsList = new ArrayList<EmployerMaster>();

			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			query.setLong("employerId", employerMaster.getEmployerId());
			List<Object[]> sipObjects = (List<Object[]>) query.list();
			for (Object[] object : sipObjects) {
				EmployerMaster emplMstrDtl = new EmployerMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					emplMstrDtl.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					emplMstrDtl.setEmployerName(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					emplMstrDtl.setFein(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					emplMstrDtl.setModuleId(TnCompUtil.nullCheck(object[3]));
				}
				emplMstrDtl.setAction("Edit");
				selfInsList.add(emplMstrDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getSelfInsuredParentList => Unable to fetch selfInsList: " + ex);
			throw new ApplicationException(messageUtil.message("emplMstrDtl.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return selfInsList;

	}

	private static final String UPDATE_RELATED_EMPLOYER = "Update TNC_EMT_EMPLOYER SET RLT_EMPR_ID= :rltEmpId WHERE EMPR_ID = :emprId";

	@Override
	public Boolean updateRelatedEmployer(Long relatedEmployerId, Long emprId, Long addressId,RelatedEmployerPojo rltEmpr)
			throws ApplicationException {
		Session newSession = null;

		EmployerAddressEntity empAdressObj = null;
		EmployerMasterDaoImpl empDao = new EmployerMasterDaoImpl();
	    newSession = getSession();
		empAdressObj = empDao.getEmplAddOnAddIdEmpIdRelEmpId(addressId, emprId, relatedEmployerId, newSession, rltEmpr);

		try {
			log.info("EmployerMasterDaoImpl::removeDCNAIParty");

		if (null != empAdressObj && null != empAdressObj.getAddressId()) {
			return false;
		} else {
				newSession = getSession();
				empAdressObj = empDao.getEmplAddOnAddIdEmpId(addressId, emprId, newSession);
				if (null != empAdressObj && null != empAdressObj.getAddressId()) {
					newSession = getSession();
					newSession.beginTransaction();

					if (empAdressObj.getAddressId() > 0) {

						empAdressObj.setRelatedEmployerId(relatedEmployerId);
					}
					newSession.saveOrUpdate(empAdressObj);
					newSession.getTransaction().commit();
					return true;
				} else {
					newSession = getSession();
					newSession.beginTransaction();
					empAdressObj = empDao.getEmployerAddressOnAdresId(addressId, newSession);

					newSession = getSession();
					newSession.beginTransaction();

					if (empAdressObj.getAddressId() > 0) {

						empAdressObj.setAddressId(getNewSequenceId("TNC_EMPR_ADDR_SEQ"));
						empAdressObj.setRelatedEmployerId(relatedEmployerId);
						empAdressObj.setEmployerId(emprId);
					}
					newSession.saveOrUpdate(empAdressObj);
					newSession.getTransaction().commit();

					return true;
				}
			}
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::updateRelatedEmployer => Unable to delete employer parent/ employer owner mapping: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.emprownr.delete.error"), ex);
		} finally {
			closeSession(newSession);
		}
	}

	private static final String DELETE_RELATED_EMPLOYER = "Update TNC_EMT_EMPLOYER_ADDRESS SET RLT_EMPR_ID= null "
			+ " WHERE EMPR_ID = :emprId AND RLT_EMPR_ID = :rltEmpId and ADDR_ID=:addressId ";

	@Override
	public Boolean deleteRelatedEmployer(Long relatedEmployerId, Long emprId,Long addressId) throws ApplicationException {

		Session newSession = getSession();
		try {
			log.info("EmployerMasterDaoImpl::removeDCNAIParty");
			newSession.beginTransaction();

			Query query = null;
			query = newSession.createSQLQuery(DELETE_RELATED_EMPLOYER);
			query.setParameter("rltEmpId", relatedEmployerId);
			query.setParameter("emprId", emprId);
			query.setParameter("addressId", addressId);
			query.executeUpdate();

			newSession.getTransaction().commit();
			return true;
		} catch (Exception ex) {
			log.error(
					"EmployerMasterDaoImpl::updateRelatedEmployer => Unable to delete employer parent/ employer owner mapping: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.emprownr.delete.error"), ex);
		} finally {
			closeSession(newSession);
		}
	}

	@Override
	public EmployerAddressEntity getEmployerAddressByEmployeeId(Long addressId) throws ApplicationException {
		List<EmployerAddressEntity> employerAddressList = new ArrayList<EmployerAddressEntity>();
		EmployerAddressEntity employerAddress = new EmployerAddressEntity();
		Session newSession=null;
		try {
			 newSession = getSession();
			employerAddressList = newSession.createCriteria(EmployerAddressEntity.class)
					.add(Restrictions.eq("addressId", new Long(addressId))).list();

			if (employerAddressList != null && employerAddressList.size() > 0) {
				employerAddress = employerAddressList.get(0);
			}

		} catch (Exception ex) {
			log.error("EmployerMasterDaoImpl::getEmployerAddressList => Unable to fetch fein: " + ex);
			throw new ApplicationException(messageUtil.message("empr.empraddrlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerAddress;
	}
}
