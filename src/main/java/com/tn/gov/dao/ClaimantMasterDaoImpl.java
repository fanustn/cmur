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
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import com.tn.gov.entity.ClaimantMasterDeactivateEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ClaimantMaster;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("claimantMasterDao")
@Transactional
public class ClaimantMasterDaoImpl extends CustomHibernateDaoSupport implements ClaimantMasterDao {

	private static final Logger log = LogManager.getLogger(ClaimantMasterDaoImpl.class);
//	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	@Autowired
	private MessagesUtil messageUtil;
	
	/**
	 * This method is used to inactivate a Claimant Master Entity for the given claimantMasterEntity object.
	 * 
	 * @author cg10934
	 * @param claimantMasterEntity of type ClaimantMasterEntity
	 * @return ClaimantMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public ClaimantMasterEntity inactivateClaimantMaster(ClaimantMasterEntity claimantMasterEntity, String userID) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ClaimantMasterDaoImpl::inactivateClaimantMaster => ClaimantMasterEntity data=" + claimantMasterEntity.toString());
			newSession = getSession();
			newSession.beginTransaction();
			newSession.delete(claimantMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::inactivateClaimantMaster => Unable to inactivate ClaimantMasterAddress: " + ex);
			throw new ApplicationException(messageUtil.message("claimant.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimantMasterEntity;
		
	}
	
	@Override
	public ClaimantMasterDeactivateEntity saveDeactivateEntry(ClaimantMasterDeactivateEntity claimantMasterEntity, String userID) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ClaimantMasterDaoImpl::deactivate => ClaimantMasterDeactivateEntity data=" + claimantMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			claimantMasterEntity.setLastUpdatedBy(userID);
			claimantMasterEntity.setCloseDate(newDate);
			claimantMasterEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(claimantMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::ClaimantMasterDeactivateEntity => Unable to deactivate ClaimantMasterDeactivateEntity: " + ex);
			throw new ApplicationException(messageUtil.message("claimant.inactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimantMasterEntity;
		
	}
	/**
	 * This method is used to reactivate a Claimant Master Entity for the given claimantMasterEntity object.
	 * 
	 * @author cg10934
	 * @param claimantMasterEntity of type ClaimantMasterEntity
	 * @return ClaimantMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public ClaimantMasterEntity reactivateClaimantMaster(ClaimantMasterEntity claimantMasterEntity, String userID) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ClaimantMasterDaoImpl::reactivateClaimantMaster => ClaimantMasterEntity data=" + claimantMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			claimantMasterEntity.setLastUpdatedBy(userID);
			claimantMasterEntity.setCloseDate(null);
			claimantMasterEntity.setLastUpdatedDate(newDate);
			newSession.saveOrUpdate(claimantMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::reactivateClaimantMaster => Unable to reactivate ClaimantMasterAddress: " + ex);
			throw new ApplicationException(messageUtil.message("claimant.reactivate.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimantMasterEntity;
		
	}
	
	

	/**
	 * This method is used to create or update a Claimant Master Entity object and return it.
	 * 
	 * @author cg10934
	 * @param claimantMasterEntity of type ClaimantMasterEntity
	 * @return ClaimantMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public ClaimantMasterEntity createOrUpdateClaimantMaster(ClaimantMasterEntity claimantMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		//ClaimantMasterEntity claimantMasterEntity1;
		try {
			log.info("ClaimantMasterDaoImpl::createOrUpdateClaimantMaster => ClaimantMasterEntity data=" + claimantMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			
			
			if ("New".equalsIgnoreCase(claimantMasterEntity.getAction())) {
				/*Criteria criteria = newSession.createCriteria(ClaimantMasterEntity.class);
				List<ClaimantMasterEntity> claimantMasterList = new ArrayList<ClaimantMasterEntity>();
				criteria = criteria.add(Restrictions.eq("claimantId", new Long(claimantMasterEntity.getClaimantId())));
				claimantMasterList = criteria.list();
				if(claimantMasterList.size() > 0){
					claimantMasterEntity1 = claimantMasterList.get(0);
					log.info("ClaimantMasterDaoImpl::createOrUpdateClaimantMaster => claimant  already exists : "+claimantMasterEntity1.toString());
					
					return claimantMasterEntity1;
				}
				*/
				ClaimantMasterEntity existingClaimantEntity = getClaimantMasterBySSN(claimantMasterEntity.getClaimantSsn());
				if(existingClaimantEntity != null && existingClaimantEntity.getClaimantId() !=null) {
					throw new ApplicationException("Claimant already exists with the same SSN");
				}
				//Added sequence logic per wcs
				//Commenting below since this work is done by CLDT_WCS_CLT_CLMNT_ID_TRGR trigger
				//Long longClmntId=Long.valueOf(newSession.createSQLQuery(" Select concat(to_char(sysdate,'yyyy'), lpad(TNC_CLT_CLMNT_SEQ.NextVal,6,0)) From Dual ").uniqueResult().toString()); 
				
				// This 2001 is only for Hibernat to save the record in DB 
				// above mentioned trigger will create actual Id and insert the records
				//claimantMasterEntity.setClaimantId(2001L);
				claimantMasterEntity.setCreatedDate(newDate);
				claimantMasterEntity.setLastUpdatedDate(newDate);
				newSession.save(claimantMasterEntity);
			} else {
				ClaimantMasterEntity existingClaimantEntity = getClaimantMasterByID(claimantMasterEntity.getClaimantId());
				if(existingClaimantEntity != null) {
					claimantMasterEntity.setSecurityId(existingClaimantEntity.getSecurityId());
				}
				claimantMasterEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(claimantMasterEntity);
			}
			
			newSession.getTransaction().commit();
			if ("New".equalsIgnoreCase(claimantMasterEntity.getAction())) {
				claimantMasterEntity = getClaimantMasterBySSN(claimantMasterEntity.getClaimantSsn());
			}
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::createOrUpdateClaimantMaster => Unable to create/update claimant : " + ex);
			throw new ApplicationException(ex.getMessage());
		} finally {
			closeSession(newSession);
		}
		return claimantMasterEntity;
	}
	
	/**
	 * This method is used to retrieve a list of Claimant Master Entity objects for the given Claimant Master object.
	 * 
	 * @author cg10934
	 * @param claimant of type ClaimantMaster
	 * @return List<ClaimantMasterEntity> list of ClaimantMasterEntity objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<ClaimantMasterEntity> getClaimantMasterList(ClaimantMaster claimant) throws ApplicationException {
		List<ClaimantMasterEntity> claimantList = new ArrayList<ClaimantMasterEntity>();
		Session newSession= null;
		try {
			newSession=getSession();

			Criteria criteria = newSession.createCriteria(ClaimantMasterEntity.class);
			if(claimant.getClaimantId() != null ) {
				criteria = criteria.add(Restrictions.eq("claimantId", claimant.getClaimantId()));
			}
			if(claimant.getEmployeeId() != null ) {
				criteria = criteria.add(Restrictions.eq("employeeId", claimant.getEmployeeId()));
			}
			if(claimant.getClaimantFirstName() != null && !claimant.getClaimantFirstName().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantFirstName", "%"+claimant.getClaimantFirstName()+"%"));
			}
			if(claimant.getQualifier() != null && !claimant.getQualifier().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("emplIdTypeQual", "%"+claimant.getQualifier()+"%"));
			}
			if(claimant.getSecurityId() != null && !claimant.getSecurityId().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("securityId", "%"+claimant.getSecurityId()+"%"));
			}
			
			if(claimant.getClaimantMiddleInitial() != null && !claimant.getClaimantMiddleInitial().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantMiddleInitial", "%"+claimant.getClaimantMiddleInitial()+"%"));
			}
			if(claimant.getClaimantLastName() != null && !claimant.getClaimantLastName().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantLastName", "%"+claimant.getClaimantLastName()+"%"));
			}
			if(claimant.getClaimantSsn() != null) {
				criteria = criteria.add(Restrictions.eq("claimantSsn", Long.parseLong(claimant.getClaimantSsn())));
			}
			
			//code here 06/11/2018 04:50 pm
			if(claimant.getClaimantDob() != null ) {
				Date minDate = claimant.getClaimantDob();
				Date maxDate = new Date(minDate.getTime() + TimeUnit.DAYS.toMillis(1));
				criteria = criteria.add(Restrictions.and(Restrictions.ge("claimantDob", minDate), Restrictions.lt("claimantDob", maxDate)));
				
			}

			
			if(claimant.getClaimantPhone() != null) {
				criteria = criteria.add(Restrictions.eq("claimantPhone", claimant.getClaimantPhone()));
			}
			if(claimant.getClaimantGender() != null) {
				criteria = criteria.add(Restrictions.eq("claimantGender", claimant.getClaimantGender()));
			}
			if(claimant.getClaimantAddress1() != null && !claimant.getClaimantAddress1().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantAddress1", "%"+claimant.getClaimantAddress1()+"%"));
			}
			if(claimant.getClaimantAddress2() != null && !claimant.getClaimantAddress2().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantAddress2", "%"+claimant.getClaimantAddress2()+"%"));
			}
			if(claimant.getClaimantCity() != null && !claimant.getClaimantCity().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantCity", "%"+claimant.getClaimantCity()+"%"));
			}
			if(claimant.getClaimantStateCode() != null && !claimant.getClaimantStateCode().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantStateCode", "%"+claimant.getClaimantStateCode()+"%"));
			}
			if(claimant.getClaimantZip1() != null) {
				criteria = criteria.add(Restrictions.eq("claimantZip1", claimant.getClaimantZip1()));
			}
			if(claimant.getClaimantZip2() != null) {
				criteria = criteria.add(Restrictions.eq("claimantZip2", claimant.getClaimantZip2()));
			}
			if(claimant.getClaimantCounty() != null) {
				criteria = criteria.add(Restrictions.ilike("claimantCounty", "%"+claimant.getClaimantCounty()+"%"));
			}
			if(claimant.getClaimantOutOfCountry() != null && !claimant.getClaimantOutOfCountry().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.ilike("claimantOutOfCountry", "%"+claimant.getClaimantOutOfCountry()+"%"));
			}
			
			if(claimant.getCloseDate() != null ) {
				Date minDate = claimant.getCloseDate();
				Date maxDate = new Date(minDate.getTime() + TimeUnit.DAYS.toMillis(1));
				criteria = criteria.add(Restrictions.and(Restrictions.ge("closeDate", minDate), Restrictions.lt("closeDate", maxDate)));
				
			}
			
			criteria.setMaxResults(100);
			claimantList = criteria.list();
		
			
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::getClaimantMasterList => Unable to fetch claimant: ", ex);
			throw new ApplicationException(messageUtil.message("claimantlist.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return claimantList;
	}


	
	/**
	 * This method is used to retrieve a Claimant Master Entity object for the given claimantId.
	 * 
	 * @author cg10934
	 * @param claimantId of type Long
	 * @return ClaimantMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public ClaimantMasterEntity getClaimantMasterById(Long claimantId) throws ApplicationException {
		List<ClaimantMasterEntity> claimantMasterEntityList = new ArrayList<ClaimantMasterEntity>();
		ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
		Session newSession= null;
		try {
			newSession=getSession();

			
			claimantMasterEntityList = (List<ClaimantMasterEntity>) newSession.createCriteria(ClaimantMasterEntity.class)
					.add(Restrictions.eq("claimantId", claimantId))					
					.list();
				
			if (claimantMasterEntityList != null && claimantMasterEntityList.size() > 0) {
				claimantMasterEntity = claimantMasterEntityList.get(0);
			}
			
			
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::getClaimantMasterById => Unable to fetch claimantMaster: " + ex);
			throw new ApplicationException(messageUtil.message("claimant.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return claimantMasterEntity;
	}
	

	
	/**
	 * This method is used to retrieve a Claimant Master Entity object for the given ssn.
	 * 
	 * @author cg10934
	 * @param claimantSsn of type String
	 * @return ClaimantMasterEntity object
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public ClaimantMasterEntity getClaimantMasterBySSN(Long claimantSsn) throws ApplicationException {
		List<ClaimantMasterEntity> claimantMasterEntityList = new ArrayList<ClaimantMasterEntity>();
		ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
		Session newSession= null;
		try {
			newSession=getSession();

			
			claimantMasterEntityList = (List<ClaimantMasterEntity>) newSession.createCriteria(ClaimantMasterEntity.class)
					.add(Restrictions.eq("claimantSsn", claimantSsn))					
					.list();
				
			if (claimantMasterEntityList != null && claimantMasterEntityList.size() > 0) {
				claimantMasterEntity = claimantMasterEntityList.get(0);
			}
			
			
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::getClaimantMasterBySSN => Unable to fetch claimantMaster: " + ex);
			throw new ApplicationException(messageUtil.message("claimant.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return claimantMasterEntity;
	}
	

	/**
	 * This method is used to retrieve a list of Claimant Master Entity objects for the given claimantSsn.
	 * 
	 * @author cg10934
	 * @param claimantSsn of type String
	 * @return List<ClaimantMasterEntity> list of ClaimantMasterEntity objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<ClaimantMasterEntity> getClaimantMasterListBySsn(String claimantSsn) throws ApplicationException {
		List<ClaimantMasterEntity> claimantList = new ArrayList<ClaimantMasterEntity>();
		Session newSession= null;
		try {
			newSession=getSession();

			Criteria criteria = newSession.createCriteria(ClaimantMasterEntity.class);
			
			if(claimantSsn != null) {
				criteria = criteria.add(Restrictions.ilike("claimantSsn", "%"+claimantSsn+"%"));
			}
			claimantList = criteria.list();
		
			
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::getClaimantMasterListByName => Unable to fetch claimants by claimantSsn: " + ex);
			throw new ApplicationException(messageUtil.message("claimantlist.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return claimantList;
	}
	
	private ClaimantMasterEntity getClaimantMasterByID(Long claimantId) throws ApplicationException {
		List<ClaimantMasterEntity> claimantMasterEntityList = new ArrayList<ClaimantMasterEntity>();
		ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			claimantMasterEntityList = (List<ClaimantMasterEntity>) newSession.createCriteria(ClaimantMasterEntity.class)
					.add(Restrictions.eq("claimantId", claimantId))					
					.list();
				
			if (!CollectionUtils.isEmpty(claimantMasterEntityList)) {
				claimantMasterEntity = claimantMasterEntityList.get(0);
			}
			
			
		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::getClaimantMasterBySSN => Unable to fetch claimantMaster: " + ex);
			throw new ApplicationException(messageUtil.message("claimant.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return claimantMasterEntity;
	}
}
