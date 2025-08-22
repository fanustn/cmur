package com.tn.gov.dao.most;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.UserUtil;
import com.tn.gov.dao.CourtOrderDao;
import com.tn.gov.entity.AttorneyMasterEntity;
import com.tn.gov.entity.BRTAsgnToSpecialistEntity;
import com.tn.gov.entity.BRTRFATransEntity;
import com.tn.gov.entity.BRTRSATransEntity;
import com.tn.gov.entity.EmployeeEntity;
import com.tn.gov.entity.EmployerEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.NotificationTemplateEntity;
import com.tn.gov.entity.OmbudsmanEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.TPAEntity;
import com.tn.gov.entity.most.AdjusterEntity;
import com.tn.gov.entity.most.AllReqWorklistKeysEntity;
import com.tn.gov.entity.most.AnnotationsEntity;
import com.tn.gov.entity.most.AreaOfficeMasterEntity;
import com.tn.gov.entity.most.FormsEventSummaryEntity;
import com.tn.gov.entity.most.StaffMasterEntity;
import com.tn.gov.exception.ApplicationException;
//import com.tn.gov.model.Ombudsman;
import com.tn.gov.model.User;
import com.tn.gov.model.coverage.CoverageEnquiryDetails;
import com.tn.gov.model.coverage.CoveragePolicyEnquiry;
import com.tn.gov.model.most.WorklistFormEntry;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("worklistFormEntryDao")
@Transactional
public class WorklistFormEntryDaoImpl extends CustomHibernateDaoSupport implements WorklistFormEntryDao {

	private static final Logger log = LogManager.getLogger(WorklistFormEntryDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	
	@Autowired
	private CourtOrderDao courtOrderDao;

	@Override
	public AllReqWorklistKeysEntity getWorklistKeysById(Long requestId) throws ApplicationException {
		List<AllReqWorklistKeysEntity> allReqWorklistKeysEntityList = new ArrayList<AllReqWorklistKeysEntity>();
		AllReqWorklistKeysEntity allReqWorklistKeysEntity = new AllReqWorklistKeysEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			newSession.beginTransaction();	
			allReqWorklistKeysEntityList = (List<AllReqWorklistKeysEntity>) newSession.createCriteria(AllReqWorklistKeysEntity.class)
					.add(Restrictions.eq("requestId", requestId))					
					.list();
				
			if (allReqWorklistKeysEntityList != null && allReqWorklistKeysEntityList.size() > 0) {
				allReqWorklistKeysEntity = allReqWorklistKeysEntityList.get(0);
			}
			newSession.getTransaction().commit();				
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getWorklistKeysById => Unable to fetch allReqWorklistKeysEntity: " + ex);
			throw new ApplicationException(messageUtil.message("allReqWorklistKeysEntity.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return allReqWorklistKeysEntity;
	}
	
	@Override
	public AllReqWorklistKeysEntity getWorklistKeysBySSN(Long ssn) throws ApplicationException {
		List<AllReqWorklistKeysEntity> allReqWorklistKeysEntityList = new ArrayList<AllReqWorklistKeysEntity>();
		AllReqWorklistKeysEntity allReqWorklistKeysEntity = new AllReqWorklistKeysEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			newSession.beginTransaction();	
			allReqWorklistKeysEntityList = (List<AllReqWorklistKeysEntity>) newSession.createCriteria(AllReqWorklistKeysEntity.class)
					.add(Restrictions.eq("employeeSSN", ssn))					
					.list();
				
			if (allReqWorklistKeysEntityList != null && allReqWorklistKeysEntityList.size() > 0) {
				allReqWorklistKeysEntity = allReqWorklistKeysEntityList.get(0);
			}
			newSession.getTransaction().commit();				
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getWorklistKeysById => Unable to fetch allReqWorklistKeysEntity: " + ex);
			throw new ApplicationException(messageUtil.message("allReqWorklistKeysEntity.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return allReqWorklistKeysEntity;
	}
	
	@Override
	public AnnotationsEntity getAnnotationByRequestId(Long requestId) throws ApplicationException {
		List<AnnotationsEntity> annotationsEntityList = new ArrayList<AnnotationsEntity>();
		AnnotationsEntity annotationsEntity = new AnnotationsEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			newSession.beginTransaction();	
			annotationsEntityList = (List<AnnotationsEntity>) newSession.createCriteria(AnnotationsEntity.class)
					.add(Restrictions.eq("requestId", requestId))
					.list();		
			if (annotationsEntityList != null && annotationsEntityList.size() > 0) {
				annotationsEntity = annotationsEntityList.get(0);
			}
			newSession.getTransaction().commit();			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getWorklistKeysById => Unable to fetch allReqWorklistKeysEntity: " + ex);
			throw new ApplicationException(messageUtil.message("allReqWorklistKeysEntity.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return annotationsEntity;
	}
	
	@Override
	public AllReqWorklistKeysEntity createOrUpdateWorklistKKeys(AllReqWorklistKeysEntity worklistKeysEntity) 	throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::createOrUpdateWorklistKKeys => AllReqWorklistKeysEntity data=" + worklistKeysEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(worklistKeysEntity.getAction())) {
				worklistKeysEntity.setDateCreated(newDate);
				worklistKeysEntity.setLastUpdatedDate(newDate);
				worklistKeysEntity.setUserId(UserUtil.getUserId());
			} else {
				worklistKeysEntity.setLastUpdatedDate(newDate);
			}
			worklistKeysEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(worklistKeysEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createOrUpdateWorklistKeys => Unable to create/update AllReqWorklistKeysEntity : " + ex);
			throw new ApplicationException(messageUtil.message("worklistKeysEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return worklistKeysEntity;
	}

	
	@Override
	public AnnotationsEntity createOrUpdateAnnotations(AnnotationsEntity annotationsEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::createOrUpdateAnnotations => annotationsEntity data=" + annotationsEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(annotationsEntity.getAction())) {
				annotationsEntity.setDateCreated(newDate);
				annotationsEntity.setLastUpdatedDate(newDate);
				annotationsEntity.setCreatedBy(UserUtil.getUserId());
				annotationsEntity.setAnnotationId(courtOrderDao.getNewSequenceId("TNC_BRT_ANNOTATIONS_SEQ"));
			} else {
				annotationsEntity.setLastUpdatedDate(newDate);
			}
			annotationsEntity.setLastUpdatedByUserid(UserUtil.getUserId());
			newSession.saveOrUpdate(annotationsEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createOrUpdateWorklistKKeys => Unable to create/update AllReqWorklistKeysEntity : " + ex);
			throw new ApplicationException(messageUtil.message("worklistKeysEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return annotationsEntity;
	}
	
	@Override
	public List<NotificationTemplateEntity> getMostNotificationTemplateList() throws ApplicationException {
		List<NotificationTemplateEntity> mostNotifList = new ArrayList<NotificationTemplateEntity>();
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::getMostNotificationTemplateList  ");
			newSession = getSession();
			//newSession.beginTransaction();
			mostNotifList = (List<NotificationTemplateEntity>) newSession.createCriteria(NotificationTemplateEntity.class)
					.add(Restrictions.between("noteTemplateId", 22L, 42L))
					.addOrder(Order.asc("noteTemplateId"))
					.list();
			//newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getMostNotificationTemplateList => Unable to fetch NotificationTemplateEntity list: " + ex);
			throw new ApplicationException(messageUtil.message("getMostNotificationTemplateList.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
				
		return mostNotifList;
	}
	
	@Override
	public List<StatusDescriptionMasterEntity> getApplicationStatusList(String columnName) throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getApplicationStatusList  ");
			newSession = getSession();
			//newSession.beginTransaction();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", columnName))
					.add(Restrictions.eq("tableName", "TNC_BRT_RFA_TRANS"))
					.addOrder(Order.asc("statusDescription"))
					.list();

			//newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getApplicationStatusList => Unable to fetch StatusDescriptionMasterEntity list: " + ex);
			throw new ApplicationException(messageUtil.message("applicationStatusList.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		
		return statusDescList;
	}
	
	@Override
	public List<StatusDescriptionMasterEntity> getApplicationStatusList2(String columnName) throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getApplicationStatusList  ");
			newSession = getSession();
			//newSession.beginTransaction();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", columnName))
					.add(Restrictions.eq("tableName", "TNC_BRT_WORKLIST_KEYS"))
					.addOrder(Order.asc("statusDescription"))
					.list();

			//newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getApplicationStatusList => Unable to fetch StatusDescriptionMasterEntity list: " + ex);
			throw new ApplicationException(messageUtil.message("applicationStatusList.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		
		return statusDescList;
	}
	
	//this method is used to return other lists besides just the 'ServiceBy' List - so don't let the name confuse you
	//it will return ANY list from the status description table as long as you provide the tablename and columnname
	@Override
	public List<StatusDescriptionMasterEntity> getServiceByList(String columnName, String tableName) throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getServiceByList  ");
			newSession = getSession();
			//newSession.beginTransaction();
			statusDescList = (List<StatusDescriptionMasterEntity>) newSession.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", columnName))
					.add(Restrictions.eq("tableName", tableName))
					.addOrder(Order.asc("statusDescription"))
					.list();

			//newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getServiceByList => Unable to fetch getServiceByList : " + ex);
			throw new ApplicationException(messageUtil.message("ServiceByList.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		
		
		return statusDescList;
	}
	
	@Override
	public List<AnnotationsEntity> getAnnotationsList(Long requestId) throws ApplicationException {
		List<AnnotationsEntity> annotationsEntityList = new ArrayList<AnnotationsEntity>();
		Session newSession= null;
		try {
			log.info("worklistFormEntryDao::getAnnotationsList ");
			newSession = getSession();
			newSession.beginTransaction();
			annotationsEntityList = (List<AnnotationsEntity>) newSession.createCriteria(AnnotationsEntity.class)
					.add(Restrictions.eq("requestId", requestId))
					.list();
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getAnnotationsList => Unable to fetch getAnnotationsList: " + ex);
			throw new ApplicationException(messageUtil.message("getAnnotationsList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return annotationsEntityList;
	}
	
	@Override
	public List<FormsEventSummaryEntity> getSummaryEventList(Long requestId) throws ApplicationException {
		List<FormsEventSummaryEntity> summaryEventEntityList = new ArrayList<FormsEventSummaryEntity>();
		Session newSession= null;
		try {
			log.info("worklistFormEntryDao::getSummaryEventList ");
			newSession = getSession();
			//newSession.beginTransaction();
			summaryEventEntityList = (List<FormsEventSummaryEntity>) newSession.createCriteria(FormsEventSummaryEntity.class)
					.add(Restrictions.eq("requestId", requestId))
					.list();
			//newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getSummaryEventList => Unable to fetch getSummaryEventList: " + ex);
			throw new ApplicationException(messageUtil.message("getSummaryEventList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return summaryEventEntityList;
	}
	
	@Override
	public BRTAsgnToSpecialistEntity getAssignedSpecialistByRFA(Long rfaId) throws ApplicationException {
		List<BRTAsgnToSpecialistEntity> brtAsgnToSpecialistEntityList = new ArrayList<BRTAsgnToSpecialistEntity>();
		BRTAsgnToSpecialistEntity brtAsgnToSpecialistEntity = new BRTAsgnToSpecialistEntity();
		Session newSession= null;
		try {
			log.info("worklistFormEntryDao::getAssignedSpecialistByRFA ");
			newSession = getSession();
			brtAsgnToSpecialistEntityList = (List<BRTAsgnToSpecialistEntity>) newSession.createCriteria(BRTAsgnToSpecialistEntity.class)
					.add(Restrictions.eq("rfaId", rfaId))
					.list();
			if (brtAsgnToSpecialistEntityList != null && brtAsgnToSpecialistEntityList.size() > 0) {
				brtAsgnToSpecialistEntity = brtAsgnToSpecialistEntityList.get(0);
			}
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getAssignedSpecialistByRFA => Unable to fetch getAssignedSpecialistByRFA: " + ex);
			throw new ApplicationException(messageUtil.message("getAssignedSpecialistByRFA.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return brtAsgnToSpecialistEntity;
	}
	
	@Override
	public BRTRFATransEntity getRFAEntryByRfaID(Long rfaId) throws ApplicationException {
		List<BRTRFATransEntity> brtRFATransEntityList = new ArrayList<BRTRFATransEntity>();
		BRTRFATransEntity brtRFATransEntity = new BRTRFATransEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			//newSession.beginTransaction();
			brtRFATransEntityList = (List<BRTRFATransEntity>) newSession.createCriteria(BRTRFATransEntity.class)
					.add(Restrictions.eq("rfaId", rfaId))
					.list();		
			if (brtRFATransEntityList != null && brtRFATransEntityList.size() > 0) {
				brtRFATransEntity = brtRFATransEntityList.get(0);
			}
			//newSession.getTransaction().commit();			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRFAEntryByRfaID => Unable to fetch rfaTrans: " + ex);
			throw new ApplicationException(messageUtil.message("rfaTransByRfaID.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return brtRFATransEntity;
	}
	
	@Override
	public BRTRFATransEntity getRFAEntryByClaimTranNbr(Long claimTranNbr) throws ApplicationException {
		List<BRTRFATransEntity> brtRFATransEntityList = new ArrayList<BRTRFATransEntity>();
		BRTRFATransEntity brtRFATransEntity = new BRTRFATransEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			//newSession.beginTransaction();
			brtRFATransEntityList = (List<BRTRFATransEntity>) newSession.createCriteria(BRTRFATransEntity.class)
					.add(Restrictions.eq("claimTranNumber", claimTranNbr))
					.list();		
			if (brtRFATransEntityList != null && brtRFATransEntityList.size() > 0) {
				brtRFATransEntity = brtRFATransEntityList.get(0);
			}
			//newSession.getTransaction().commit();			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRFAEntryByRfaID => Unable to fetch rfaTrans: " + ex);
			throw new ApplicationException(messageUtil.message("rfaTransByRfaID.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return brtRFATransEntity;
	}

	@Override
	public AttorneyMasterEntity getClaimantAttorneyById(Long attyId) throws ApplicationException {
		List<AttorneyMasterEntity> brtRFATransEntityList = new ArrayList<AttorneyMasterEntity>();
		AttorneyMasterEntity clmAttyEntity = new AttorneyMasterEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			newSession.beginTransaction();
			brtRFATransEntityList = (List<AttorneyMasterEntity>) newSession.createCriteria(AttorneyMasterEntity.class)
					.add(Restrictions.eq("attorneyId", attyId))
					.list();		
			if (brtRFATransEntityList != null && brtRFATransEntityList.size() > 0) {
				clmAttyEntity = brtRFATransEntityList.get(0);
			}
			newSession.getTransaction().commit();			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getClaimantAttorneyById => Unable to fetch rfaTrans: " + ex);
			throw new ApplicationException(messageUtil.message("getClaimantAttorneyById.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return clmAttyEntity;
	}
	
	@Override
	public BRTRFATransEntity createOrUpdateRFATrans(BRTRFATransEntity brtRFATransEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::createOrUpdateRFATrans => brtRFATransEntity data=" + brtRFATransEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(brtRFATransEntity.getAction())) {
				brtRFATransEntity.setCreatedDate(newDate);
				brtRFATransEntity.setLastUpdatedDate(newDate);
				brtRFATransEntity.setUserId(UserUtil.getUserId());
			} else {
				brtRFATransEntity.setLastUpdatedDate(newDate);
			}
			brtRFATransEntity.setUserId(UserUtil.getUserId());
			newSession.saveOrUpdate(brtRFATransEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createOrUpdateRFATrans => Unable to create/update AllReqWorklistKeysEntity : " + ex);
			throw new ApplicationException(messageUtil.message("worklistKeysEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return brtRFATransEntity;
	}
	
	@Override
	public BRTRSATransEntity createOrUpdateRSATrans(BRTRSATransEntity brtRSATransEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::createOrUpdateRSATrans => brtRSATransEntity data=" + brtRSATransEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(brtRSATransEntity.getAction())) {
				brtRSATransEntity.setCreatedDate(newDate);
				brtRSATransEntity.setLastUpdatedDate(newDate);
				brtRSATransEntity.setUserId(UserUtil.getUserId());
			} else {
				brtRSATransEntity.setLastUpdatedDate(newDate);
			}
			brtRSATransEntity.setUserId(UserUtil.getUserId());
			newSession.saveOrUpdate(brtRSATransEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createOrUpdateRFATrans => Unable to create/update AllReqWorklistKeysEntity : " + ex);
			throw new ApplicationException(messageUtil.message("worklistKeysEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return brtRSATransEntity;
	}
	
	@Override
	public BRTAsgnToSpecialistEntity createOrUpdateAssgnSpecialist(BRTAsgnToSpecialistEntity brtAsgnToSpecialistEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::createOrUpdateAssgnSpecialist => brtAsgnToSpecialistEntity data=" + brtAsgnToSpecialistEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(brtAsgnToSpecialistEntity.getAction())) {
				brtAsgnToSpecialistEntity.setCreatedDate(newDate);
				brtAsgnToSpecialistEntity.setAssignDate(newDate);
				brtAsgnToSpecialistEntity.setUserId(UserUtil.getUserId());
			} else {
				brtAsgnToSpecialistEntity.setLastUpdatedDate(newDate);
			}
			brtAsgnToSpecialistEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(brtAsgnToSpecialistEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createOrUpdateAssgnSpecialist => Unable to create/update BRTAsgnToSpecialistEntity : " + ex);
			throw new ApplicationException(messageUtil.message("brtAsgnToSpecialistEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return brtAsgnToSpecialistEntity;
	}
	
	@Override
	public FormsEventSummaryEntity createEventSummary(FormsEventSummaryEntity eventSummaryEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::createEventSummary => eventSummaryEntity data=" + eventSummaryEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(eventSummaryEntity.getAction())) {
				eventSummaryEntity.setDateCreated(newDate);
				eventSummaryEntity.setLastUpdatedDate(newDate);
				eventSummaryEntity.setFormSummaryId(courtOrderDao.getNewSequenceId("TNC_BRT_FORMS_EVENT_SUMM_SEQ"));
				eventSummaryEntity.setUserId(UserUtil.getUserId());
			}
			eventSummaryEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.save(eventSummaryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createEventSummary => Unable to create/update eventSummaryEntity : " + ex);
			throw new ApplicationException(messageUtil.message("eventSummaryEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return eventSummaryEntity;
	}
	
/*	@Override
	public List<AllReqWorklistKeysEntity> getRequestWorklist() throws ApplicationException {
		List<AllReqWorklistKeysEntity> requestWorklist = new ArrayList<AllReqWorklistKeysEntity>();
		Session newSession= null;
		try {
			log.info("worklistFormEntryDao::getRequestWorklist ");
			newSession = getSession();			
			requestWorklist = (List<AllReqWorklistKeysEntity>) newSession.createCriteria(AllReqWorklistKeysEntity.class).list();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRequestWorklist => Unable to fetch requestWorklist: " + ex);
			throw new ApplicationException(messageUtil.message("requestWorklist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return requestWorklist;
	}
*/
	
	@Override
	public List<WorklistFormEntry> getRequestWorklist(String userId) throws ApplicationException {
		List<WorklistFormEntry> requestWorklist = null;
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getRequestWorklist"); //TNC_MAIN_USER_MSTR.LAST_NME 
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TNC_BRT_WORKLIST_KEYS.CLAIM_ID,         " + 
					" TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR,            " + 
					" TNC_BRT_RFA_TRANS.DTE_RCV,            " + 
					" TNC_BRT_ASGN_TO_SPECIALIST.ASGN_DTE,            " + 
					" TNC_BRT_RFA_TRANS.RFA_ID,            " + 
					" TNC_CLT_CLAIMANT.CLMNT_LAST_NME,            " + 
					" TNC_CLT_CLAIMANT.CLMNT_FRST_NME,           " + 
					" TNC_BRT_ASGN_TO_SPECIALIST.SPCL_ID,           " + 
					" TNC_BRT_WORKLIST_KEYS.OPEN_CLOS,           " + 
					" TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DESC,             " + 
					" TNC_BRT_WORKLIST_KEYS.REQUEST_ID, " + 
					" TNC_MAIN_USER_MSTR.FRST_NME, " + 
					" TNC_MAIN_USER_MSTR.LAST_NME, " + 
					" MAX(TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DTE),         " + 
					" TNC_BRT_WORKLIST_KEYS.FORM_TYP  " +
					" FROM TNC_BRT_RFA_TRANS,             " + 
					" TNC_BRT_ASGN_TO_SPECIALIST,             " + 
					" TNC_CLT_CLAIMANT,   		  " + 
					" TNC_BRT_WORKLIST_KEYS,    		   " + 
					" TNC_BRT_FORMS_EVENT_SUMMARY, " + 
					" TNC_MAIN_USER_MSTR " + 
					" WHERE	( TNC_BRT_WORKLIST_KEYS.CLAIM_ID = TNC_CLT_CLAIMANT.CLMNT_ID ) AND  	    	 " + 
					" ( TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR = TNC_BRT_RFA_TRANS.CLM_TRAN_NBR ) AND 	    	 " + 
					" ( TNC_BRT_WORKLIST_KEYS.RFA_ID = TNC_BRT_ASGN_TO_SPECIALIST.RFA_ID ) AND 	    	 " + 
					" ( TNC_BRT_WORKLIST_KEYS.REQUEST_ID = TNC_BRT_FORMS_EVENT_SUMMARY.REQUEST_ID) AND     " +
					" TNC_MAIN_USER_MSTR.user_id='"+userId+"'"+
					" GROUP BY TNC_BRT_WORKLIST_KEYS.CLAIM_ID,    		 	  " + 
					" TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR,   		      " + 
					" TNC_BRT_RFA_TRANS.DTE_RCV,   		      " + 
					" TNC_BRT_ASGN_TO_SPECIALIST.ASGN_DTE,   		       " + 
					" TNC_BRT_RFA_TRANS.RFA_ID,   		      " + 
					" TNC_CLT_CLAIMANT.CLMNT_LAST_NME,   		      " + 
					" TNC_CLT_CLAIMANT.CLMNT_FRST_NME,   		      " + 
					" TNC_BRT_ASGN_TO_SPECIALIST.SPCL_ID,   		       " + 
					" TNC_BRT_WORKLIST_KEYS.OPEN_CLOS,   		       " + 
					" TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DESC,   		       " + 
					" TNC_BRT_WORKLIST_KEYS.REQUEST_ID, " + 
					" TNC_MAIN_USER_MSTR.FRST_NME, " + 
					" TNC_MAIN_USER_MSTR.LAST_NME, TNC_BRT_WORKLIST_KEYS.FORM_TYP");
			
			requestWorklist = new ArrayList<WorklistFormEntry>();
			StringBuilder sbQueryWhere = new StringBuilder();
					
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> formEntryObjects = (List<Object[]>) query.list();
			for (Object[] object : formEntryObjects) {
				WorklistFormEntry formEntryDtl = new WorklistFormEntry();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					formEntryDtl.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					formEntryDtl.setClaimTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					formEntryDtl.setReceivedDate((Date)object[2]);
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					formEntryDtl.setAssignedDate((Date)object[3]);
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					formEntryDtl.setRfaNumber(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					formEntryDtl.setClaimantLastName(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					formEntryDtl.setClaimantFirstName(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					formEntryDtl.setAssignedSpecialist(TnCompUtil.nullCheck(object[7]));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					formEntryDtl.setStatusOpenClosed(Long.parseLong(TnCompUtil.nullCheck(object[8])));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					formEntryDtl.setLastEventDescr(TnCompUtil.nullCheck(object[9]));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					formEntryDtl.setWorklistRequestId(Long.parseLong(TnCompUtil.nullCheck(object[10])));
				}
				
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					formEntryDtl.setUserFirstName(TnCompUtil.nullCheck(object[11]));
				}
				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					formEntryDtl.setUserLastName(TnCompUtil.nullCheck(object[12]));
				}
				if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
					formEntryDtl.setLastEventDate((Date)object[13]);
				}
				
				formEntryDtl.setFormType(TnCompUtil.nullCheck(object[14]));
				formEntryDtl.setAction("Edit");
				requestWorklist.add(formEntryDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRequestWorklist => Unable to fetch requestWorklist: " + ex);
			throw new ApplicationException(messageUtil.message("formEntryDtl.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return requestWorklist;

	}
	
	@Override
	public List<WorklistFormEntry> getRequestListByWorklist(String assignedWorklist) throws ApplicationException {
		List<WorklistFormEntry> requestWorklist = null;
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getRequestWorklist");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TNC_BRT_WORKLIST_KEYS.CLAIM_ID," + 
					"         TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR,   " + 
					"         TNC_BRT_RFA_TRANS.DTE_RCV,   " + 				
					"         TNC_BRT_ASGN_TO_SPECIALIST.ASGN_DTE,   " +
					"         TNC_BRT_RFA_TRANS.RFA_ID,   " +
					"         TNC_CLT_CLAIMANT.CLMNT_LAST_NME,   " +
					"         TNC_CLT_CLAIMANT.CLMNT_FRST_NME,  " +
					"         TNC_BRT_ASGN_TO_SPECIALIST.SPCL_ID, " +
					"         TNC_BRT_WORKLIST_KEYS.OPEN_CLOS,   " +
					"         TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DESC,   " +
					"         TNC_BRT_WORKLIST_KEYS.REQUEST_ID,   " +
					"         MAX(TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DTE)    " +
					"    FROM TNC_BRT_RFA_TRANS,   " + 
					"         TNC_BRT_ASGN_TO_SPECIALIST,   " +
					"         TNC_CLT_CLAIMANT,   " +
				    "		  TNC_BRT_WORKLIST_KEYS,   " +
				    " 		  TNC_BRT_FORMS_EVENT_SUMMARY  " +
					"	 WHERE	( TNC_BRT_WORKLIST_KEYS.CLAIM_ID = TNC_CLT_CLAIMANT.CLMNT_ID ) AND  " +
					"	    	( TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR = TNC_BRT_RFA_TRANS.CLM_TRAN_NBR ) AND " +	
					"	    	( TNC_BRT_WORKLIST_KEYS.RFA_ID = TNC_BRT_ASGN_TO_SPECIALIST.RFA_ID ) AND " +
					"	    	( TNC_BRT_WORKLIST_KEYS.REQUEST_ID = TNC_BRT_FORMS_EVENT_SUMMARY.REQUEST_ID) AND " +
					"	    	( TNC_BRT_WORKLIST_KEYS.WORKLIST = :worklist) " +
					"    GROUP BY TNC_BRT_WORKLIST_KEYS.CLAIM_ID,  " +                                                                                
					"  		 	  TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR, " +  
					"  		      TNC_BRT_RFA_TRANS.DTE_RCV, " +  
					"  		      TNC_BRT_ASGN_TO_SPECIALIST.ASGN_DTE, " +  
					"  		      TNC_BRT_RFA_TRANS.RFA_ID, " +  
					"  		      TNC_CLT_CLAIMANT.CLMNT_LAST_NME, " + 
					"  		      TNC_CLT_CLAIMANT.CLMNT_FRST_NME, " + 
					"  		      TNC_BRT_ASGN_TO_SPECIALIST.SPCL_ID, " +  
					"  		      TNC_BRT_WORKLIST_KEYS.OPEN_CLOS, " +  
					"  		      TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DESC, " +
					"  		      TNC_BRT_WORKLIST_KEYS.REQUEST_ID "
					);
			
			requestWorklist = new ArrayList<WorklistFormEntry>();
			StringBuilder sbQueryWhere = new StringBuilder();
					
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			query.setString("worklist", assignedWorklist);
			List<Object[]> formEntryObjects = (List<Object[]>) query.list();
			for (Object[] object : formEntryObjects) {
				WorklistFormEntry formEntryDtl = new WorklistFormEntry();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					formEntryDtl.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					formEntryDtl.setClaimTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					formEntryDtl.setReceivedDate((Date)object[2]);
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					formEntryDtl.setAssignedDate((Date)object[3]);
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					formEntryDtl.setRfaNumber(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					formEntryDtl.setClaimantLastName(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					formEntryDtl.setClaimantFirstName(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					formEntryDtl.setAssignedSpecialist(TnCompUtil.nullCheck(object[7]));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					formEntryDtl.setStatusOpenClosed(Long.parseLong(TnCompUtil.nullCheck(object[8])));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					formEntryDtl.setLastEventDescr(TnCompUtil.nullCheck(object[9]));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					formEntryDtl.setWorklistRequestId(Long.parseLong(TnCompUtil.nullCheck(object[10])));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					formEntryDtl.setLastEventDate((Date)object[11]);
				}
				
			
				formEntryDtl.setAction("Edit");
				requestWorklist.add(formEntryDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRequestWorklist => Unable to fetch requestWorklist: " + ex);
			throw new ApplicationException(messageUtil.message("formEntryDtl.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return requestWorklist;

	}
	
	@Override
	public List<WorklistFormEntry> getRequestListByStatus(Long statusOpenClosed) throws ApplicationException {
		List<WorklistFormEntry> requestWorklist = null;
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getRequestWorklist");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TNC_BRT_WORKLIST_KEYS.CLAIM_ID," + 
					"         TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR,   " + 
					"         TNC_BRT_RFA_TRANS.DTE_RCV,   " + 				
					"         TNC_BRT_ASGN_TO_SPECIALIST.ASGN_DTE,   " +
					"         TNC_BRT_RFA_TRANS.RFA_ID,   " +
					"         TNC_CLT_CLAIMANT.CLMNT_LAST_NME,   " +
					"         TNC_CLT_CLAIMANT.CLMNT_FRST_NME,  " +
					"         TNC_BRT_ASGN_TO_SPECIALIST.SPCL_ID, " +
					"         TNC_BRT_WORKLIST_KEYS.OPEN_CLOS,   " +
					"         TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DESC,   " +
					"         TNC_BRT_WORKLIST_KEYS.REQUEST_ID,   " +
					"         MAX(TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DTE)    " +
					"    FROM TNC_BRT_RFA_TRANS,   " + 
					"         TNC_BRT_ASGN_TO_SPECIALIST,   " +
					"         TNC_CLT_CLAIMANT,   " +
				    "		  TNC_BRT_WORKLIST_KEYS,   " +
				    " 		  TNC_BRT_FORMS_EVENT_SUMMARY  " +
					"	 WHERE	( TNC_BRT_WORKLIST_KEYS.CLAIM_ID = TNC_CLT_CLAIMANT.CLMNT_ID ) AND  " +
					"	    	( TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR = TNC_BRT_RFA_TRANS.CLM_TRAN_NBR ) AND " +	
					"	    	( TNC_BRT_WORKLIST_KEYS.RFA_ID = TNC_BRT_ASGN_TO_SPECIALIST.RFA_ID ) AND " +
					"	    	( TNC_BRT_WORKLIST_KEYS.REQUEST_ID = TNC_BRT_FORMS_EVENT_SUMMARY.REQUEST_ID) AND " +
					"	    	( TNC_BRT_WORKLIST_KEYS.OPEN_CLOS = :openCloseInd) " +
					"    GROUP BY TNC_BRT_WORKLIST_KEYS.CLAIM_ID,  " +                                                                                
					"  		 	  TNC_BRT_WORKLIST_KEYS.CLM_TRAN_NBR, " +  
					"  		      TNC_BRT_RFA_TRANS.DTE_RCV, " +  
					"  		      TNC_BRT_ASGN_TO_SPECIALIST.ASGN_DTE, " +  
					"  		      TNC_BRT_RFA_TRANS.RFA_ID, " +  
					"  		      TNC_CLT_CLAIMANT.CLMNT_LAST_NME, " + 
					"  		      TNC_CLT_CLAIMANT.CLMNT_FRST_NME, " + 
					"  		      TNC_BRT_ASGN_TO_SPECIALIST.SPCL_ID, " +  
					"  		      TNC_BRT_WORKLIST_KEYS.OPEN_CLOS, " +  
					"  		      TNC_BRT_FORMS_EVENT_SUMMARY.EVNT_DESC, " +
					"  		      TNC_BRT_WORKLIST_KEYS.REQUEST_ID "
					);
			
			requestWorklist = new ArrayList<WorklistFormEntry>();
			StringBuilder sbQueryWhere = new StringBuilder();
					
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			query.setLong("openCloseInd", statusOpenClosed);
			List<Object[]> formEntryObjects = (List<Object[]>) query.list();
			for (Object[] object : formEntryObjects) {
				WorklistFormEntry formEntryDtl = new WorklistFormEntry();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					formEntryDtl.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					formEntryDtl.setClaimTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					formEntryDtl.setReceivedDate((Date)object[2]);
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					formEntryDtl.setAssignedDate((Date)object[3]);
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					formEntryDtl.setRfaNumber(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					formEntryDtl.setClaimantLastName(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					formEntryDtl.setClaimantFirstName(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					formEntryDtl.setAssignedSpecialist(TnCompUtil.nullCheck(object[7]));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					formEntryDtl.setStatusOpenClosed(Long.parseLong(TnCompUtil.nullCheck(object[8])));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					formEntryDtl.setLastEventDescr(TnCompUtil.nullCheck(object[9]));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					formEntryDtl.setWorklistRequestId(Long.parseLong(TnCompUtil.nullCheck(object[10])));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					formEntryDtl.setLastEventDate((Date)object[11]);
				}
				
			
				formEntryDtl.setAction("Edit");
				requestWorklist.add(formEntryDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRequestWorklist => Unable to fetch requestWorklist: " + ex);
			throw new ApplicationException(messageUtil.message("formEntryDtl.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return requestWorklist;

	}
	
	@Override
	public List<User> getMediatorList() throws ApplicationException {
		List<User> mediatorList = null;
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getMediatorList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TNC_MAIN_USER_MSTR.USER_ID, " + 
					"              TNC_MAIN_USER_MSTR.FRST_NME, " +
					"              TNC_MAIN_USER_MSTR.Last_NME " +
					"    FROM TNC_MAIN_USER_MDUL_ROLE_MSTR,   " +
					"         TNC_MAIN_USER_MSTR,   " +
					"         TNC_MAIN_MDUL_MSTR,   " +
					"         TNC_MAIN_ROLE_MSTR   " +
					"	 WHERE	( TNC_MAIN_MDUL_MSTR.MDUL_NME = 'MOST' ) AND  " +
					"            ( TNC_MAIN_ROLE_MSTR.ROLE_NME = 'MEDIATOR' ) AND " +
					"            ( TNC_MAIN_MDUL_MSTR.MDUL_ID = TNC_MAIN_USER_MDUL_ROLE_MSTR.MDUL_ID ) AND " + 
					"            ( TNC_MAIN_USER_MDUL_ROLE_MSTR.ROLE_ID = TNC_MAIN_ROLE_MSTR.ROLE_ID ) AND " +  
					"            ( TNC_MAIN_USER_MDUL_ROLE_MSTR.USER_ID = TNC_MAIN_USER_MSTR.USER_ID ) " );  
			
			mediatorList = new ArrayList<User>();
			StringBuilder sbQueryWhere = new StringBuilder();
					
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> userObjects = (List<Object[]>) query.list();
			for (Object[] object : userObjects) {
				User user = new User();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					user.setUserId(TnCompUtil.nullCheck(object[0]));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					user.setFirstName(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					user.setLastName(TnCompUtil.nullCheck(object[2]));
				}
				
				mediatorList.add(user);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getMediatorList => Unable to fetch mediatorList: " + ex);
			throw new ApplicationException(messageUtil.message("user.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return mediatorList;

	}
	
	
	@Override
	public EmployeeEntity getEmployeeEntityBySSN(WorklistFormEntry worklistFormEntry) throws ApplicationException {
		List<EmployeeEntity> employeeEntityList = new ArrayList<EmployeeEntity>();
		EmployeeEntity employeeEntity2 = new EmployeeEntity();
		
		Session newSession = getSession();
		try {
			log.info("worklistFormEntryDao::getEmployeeEntityBySSN");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TNC_CT_EMPL_MSTR.EMPL_ID, " + 
					"              TNC_CT_EMPL_MSTR.FRST_NME, " +
					"              TNC_CT_EMPL_MSTR.LAST_NME, " +
					"              TNC_CT_EMPL_MSTR.MID_INIT, " +
					"              TNC_CT_EMPL_MSTR.EMAIL, " +
					"              TNC_CT_EMPL_MSTR.SSN, " +
					"              TNC_CT_EMPL_MSTR.ADDR1, " +
					"              TNC_CT_EMPL_MSTR.ADDR2, " +
					"              TNC_CT_EMPL_MSTR.CTY, " +
					"              TNC_CT_EMPL_MSTR.CNTY, " +
					"              TNC_CT_EMPL_MSTR.ST, " +
					"              TNC_CT_EMPL_MSTR.ZIP, " +
					"              TNC_CT_EMPL_MSTR.ZIP2, " +
					"              TNC_CT_EMPL_MSTR.HME_PHNE_NBR, " +
					"              TNC_CT_EMPL_MSTR.CELL_PHNE_NBR, " +
					"              TNC_CT_EMPL_MSTR.WRK_PHNE_NBR, " +
					"              TNC_CT_EMPL_MSTR.SERV_BY, " +
					"              TNC_CT_EMPL_MSTR.FAX_NBR, " +
					"              TNC_CT_EMPL_MSTR.DOB, "  +
					"              TNC_CT_EMPL_MSTR.EE_NOTE_SPNSH "  +
					"    FROM TNC_CT_EMPL_MSTR   " ); // + 					
					//"	 WHERE	TNC_CT_EMPL_MSTR.SSN = worklistFormEntry.getClaimantSsn() " );
			
			
			sbQuery.append(" WHERE ");
			if (worklistFormEntry.getClaimantSsn() != null) {
				sbQuery.append(" TNC_CT_EMPL_MSTR.SSN LIKE '%" + worklistFormEntry.getClaimantSsn() + "%' ");
			}
			employeeEntityList = new ArrayList<EmployeeEntity>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> emplEntityObjects = (List<Object[]>) query.list();
			for (Object[] object : emplEntityObjects) {
				EmployeeEntity employeeEntity = new EmployeeEntity();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					employeeEntity.setEmployeeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					employeeEntity.setFirstName(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					employeeEntity.setLastName(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					employeeEntity.setMiddleInit(TnCompUtil.nullCheck(object[3]));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					employeeEntity.setEmail(TnCompUtil.nullCheck(object[4]));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					employeeEntity.setSsn(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					employeeEntity.setAddress1(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					employeeEntity.setAddress2(TnCompUtil.nullCheck(object[7]));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					employeeEntity.setCity(TnCompUtil.nullCheck(object[8]));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					employeeEntity.setCounty(TnCompUtil.nullCheck(object[9]));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					employeeEntity.setState(TnCompUtil.nullCheck(object[10]));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					employeeEntity.setZip(TnCompUtil.nullCheck(object[11]));
				}
				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					employeeEntity.setZip2(TnCompUtil.nullCheck(object[12]));
				}
				if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
					employeeEntity.setHomePhoneNo(TnCompUtil.nullCheck(object[13]));
				}
				if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
					employeeEntity.setCellPhoneNo(TnCompUtil.nullCheck(object[14]));
				}
				if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
					employeeEntity.setWorkPhoneNo(TnCompUtil.nullCheck(object[15]));
				}
				if (TnCompUtil.nullCheck(object[16]).trim().length() > 0) {
					employeeEntity.setServiceBy(TnCompUtil.nullCheck(object[16]));
				}
				if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
					employeeEntity.setFaxNo(TnCompUtil.nullCheck(object[17]));
				}
				if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
					employeeEntity.setDob((Date)(object[18]));
				}
				if (TnCompUtil.nullCheck(object[19]).trim().length() > 0) {
					if (object[19].equals(0)) {
						employeeEntity.setIsEeNoteInSpanish(false);
					}else {
						employeeEntity.setIsEeNoteInSpanish(true);
					}
				}
				
				employeeEntityList.add(employeeEntity);
			}
			
			if (employeeEntityList != null && employeeEntityList.size() > 0) {
				employeeEntity2 = employeeEntityList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getEmployeeEntityBySSN => Unable to fetch getEmployeeEntityBySSN: " + ex);
			throw new ApplicationException("Cannot getEmployeeEntityBySSN - " + worklistFormEntry.getClaimantSsn(), ex);
		} finally {
			closeSession(newSession);
		}
		return employeeEntity2;
		
	}
	
	@Override
	public EmployeeEntity getEmployeeEntityByName(WorklistFormEntry worklistFormEntry) throws ApplicationException {
		List<EmployeeEntity> employeeEntityList = new ArrayList<EmployeeEntity>();
		EmployeeEntity employeeEntity = new EmployeeEntity();
		Session newSession= null;
		try {
			newSession=getSession();

			Criteria criteria = newSession.createCriteria(EmployeeEntity.class);
			if(worklistFormEntry.getClaimantFirstName() != null && !worklistFormEntry.getClaimantFirstName().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.eq("firstName", worklistFormEntry.getClaimantFirstName()));
			}
			if(worklistFormEntry.getClaimantMiddleInitial() != null && !worklistFormEntry.getClaimantMiddleInitial().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.eq("middleInit", worklistFormEntry.getClaimantMiddleInitial()));
			}
			
			if(worklistFormEntry.getClaimantLastName() != null && !worklistFormEntry.getClaimantLastName().equalsIgnoreCase("null")) {
				criteria = criteria.add(Restrictions.eq("lastName", worklistFormEntry.getClaimantLastName()));
			}
			
			
			employeeEntityList = criteria.list();
			
			if (employeeEntityList != null && employeeEntityList.size() > 0) {
				employeeEntity = employeeEntityList.get(0);
			} 
		
			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getEmployeeEntityByName => Unable to fetch employeeEntity: " + ex);
			throw new ApplicationException(messageUtil.message("employeeEntityList.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return employeeEntity;
	}
	
	@Override
	public CoverageEnquiryDetails getCoverageDetails(CoveragePolicyEnquiry coveragePolicy) throws ApplicationException {
		List<CoverageEnquiryDetails> coverageEnquiryDetailsList = null;
		Session newSession = null;
		try {
			log.info("CoverageDaoImpl::getCoverageDetails");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT TNC_COT_COVERAGE_POLICY.PLCY_NBR,   " + 
					"	TNC_COT_COVERAGE_POLICY.EFCT_BEG_DTE,   " + 
					"	TNC_COT_COVERAGE_POLICY.EXPR_END_DTE,   " + 
					"	TNC_COT_CARRIER.CARR_NME,   " + 
					"	TNC_COT_CARRIER_ADDRESS.STR1,   " + 
					"	TNC_COT_CARRIER_ADDRESS.STR2,   " + 
					"	TNC_COT_CARRIER_ADDRESS.CTY_NME,   " + 
					"	TNC_EMT_STATE.ST_NME, " + 
					"	TNC_COT_CARRIER_ADDRESS.ZIP1,   " + 
					"	TNC_COT_CARRIER_ADDRESS.ZIP2,   " + 
					"	TNC_COT_COVERAGE_POLICY.RNW_NBR,   " + 
					"	TNC_EMT_EMPLOYER.EMPR_ID,   " + 
					"	TNC_COT_COVERAGE_POLICY.CVR_TRAN_NBR AS POL_CVR_TRAN_NBR ," + 
					"	TNC_EMT_EMPLOYER.EMPR_NME E_NAME," + 
					"	TNC_COT_COVERAGE.CVR_TRAN_NBR " + 
					"        FROM 	TNC_COT_CARRIER," + 
					"	TNC_COT_CARRIER_ADDRESS, " + 
					"	TNC_COT_COVERAGE,   " + 
					"	TNC_COT_COVERAGE_POLICY ," + 
					"	TNC_EMT_STATE," + 
					"	TNC_EMT_EMPLOYER_ADDRESS," + 
					"	TNC_EMT_EMPLOYER" + 
					"        WHERE 	" +
					"   ( TNC_COT_COVERAGE_POLICY.CURR_CARR_ADDR_ID =  TNC_COT_CARRIER_ADDRESS.CARR_ADDR_ID (+)) AND" + 
					"	( TNC_COT_CARRIER_ADDRESS.ST_CDE = TNC_EMT_STATE.ST_CDE (+)) AND" + 
					"	( TNC_COT_COVERAGE.CVR_TRAN_NBR = TNC_COT_COVERAGE_POLICY.CVR_TRAN_NBR ) AND" + 
					"	( TNC_COT_COVERAGE_POLICY.CURR_CARR_ID = TNC_COT_CARRIER.CARR_ID ) AND" + 
					"	( TNC_COT_COVERAGE.EMPR_ID = TNC_EMT_EMPLOYER.EMPR_ID ) AND" + 
					"	( TNC_EMT_EMPLOYER.RLT_EMPR_ID = TNC_EMT_EMPLOYER_ADDRESS.RLT_EMPR_ID )");
			
			coverageEnquiryDetailsList = new ArrayList<CoverageEnquiryDetails>();
			StringBuilder sbQueryWhere = new StringBuilder();
			
			if (coveragePolicy.getFein() != null && !coveragePolicy.getFein().equalsIgnoreCase("null") && coveragePolicy.getFein() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" TNC_EMT_EMPLOYER.FEIN LIKE '%" + coveragePolicy.getFein() + "%' ");
			}
			if (coveragePolicy.getDbaNameReported() != null && !coveragePolicy.getDbaNameReported().equalsIgnoreCase("null") && coveragePolicy.getDbaNameReported() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" (UPPER(TNC_EMT_EMPLOYER.EMPR_NME) LIKE UPPER('%" + coveragePolicy.getDbaNameReported() + "%')) ");			
			}
			
			
			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" AND ");
				sbQuery.append(sbQueryWhere);
			}

			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> employerSelfInsuredObjects = (List<Object[]>) query.list();
			for (Object[] object : employerSelfInsuredObjects) {
				CoverageEnquiryDetails CoverageEnquiryDtl = new CoverageEnquiryDetails();
							
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					CoverageEnquiryDtl.setPolicyNumber(TnCompUtil.nullCheck(object[0]));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					CoverageEnquiryDtl.setPolicyEffBeginDate((Date)(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					CoverageEnquiryDtl.setPolicyExprEndDate((Date)(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					CoverageEnquiryDtl.setCarrierName(TnCompUtil.nullCheck(object[3]));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					CoverageEnquiryDtl.setStreet1(TnCompUtil.nullCheck(object[4]));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					CoverageEnquiryDtl.setStreet2(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					CoverageEnquiryDtl.setCityName(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					CoverageEnquiryDtl.setStateName(TnCompUtil.nullCheck(object[7]));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					CoverageEnquiryDtl.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[8])));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					CoverageEnquiryDtl.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[9])));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					CoverageEnquiryDtl.setRenewalNumber(TnCompUtil.nullCheck(object[10]));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					CoverageEnquiryDtl.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[11])));
				}
				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					CoverageEnquiryDtl.setCoveragePolicyTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[12])));
				}
				if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
					CoverageEnquiryDtl.setEmployerName(TnCompUtil.nullCheck(object[13]));
				}
				if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
					CoverageEnquiryDtl.setCoverageTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[14])));
				}
				
								
				
				coverageEnquiryDetailsList.add(CoverageEnquiryDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CoverageDaoImpl::getCoverageEnquiryDetailsList => Unable to fetch CoverageEnquiryDetailsList: " + ex);
			throw new ApplicationException(messageUtil.message("coverageEnquiryDetails.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		if (coverageEnquiryDetailsList.size() > 0) {
			return coverageEnquiryDetailsList.get(0);
		}else {
			return new CoverageEnquiryDetails();
		}

	}
	

	@Override
	public BRTRSATransEntity getRSAEntryByRsaID(Long rsaId) throws ApplicationException {
		List<BRTRSATransEntity> brtRSATransEntityList = new ArrayList<BRTRSATransEntity>();
		BRTRSATransEntity brtRFATransEntity = new BRTRSATransEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			//newSession.beginTransaction();
			brtRSATransEntityList = (List<BRTRSATransEntity>) newSession.createCriteria(BRTRSATransEntity.class)
					.add(Restrictions.eq("rsaId", rsaId))
					.list();		
			if (brtRSATransEntityList != null && brtRSATransEntityList.size() > 0) {
				brtRFATransEntity = brtRSATransEntityList.get(0);
			}
			//newSession.getTransaction().commit();			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRSAEntryByRsaID => Unable to fetch rsaTrans: " + ex);
			throw new ApplicationException(messageUtil.message("rsaTransByRsaID.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return brtRFATransEntity;
	}
	
	@Override
	public BRTRSATransEntity getRSAEntryByClaimTranNbr(Long claimTranNbr) throws ApplicationException {
		List<BRTRSATransEntity> brtRSATransEntityList = new ArrayList<BRTRSATransEntity>();
		BRTRSATransEntity brtRSATransEntity = new BRTRSATransEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			//newSession.beginTransaction();
			brtRSATransEntityList = (List<BRTRSATransEntity>) newSession.createCriteria(BRTRSATransEntity.class)
					.add(Restrictions.eq("claimTranNumber", claimTranNbr))
					.list();		
			if (brtRSATransEntityList != null && brtRSATransEntityList.size() > 0) {
				brtRSATransEntity = brtRSATransEntityList.get(0);
			}
			//newSession.getTransaction().commit();			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRSAEntryByRsaID => Unable to fetch rsaTrans: " + ex);
			throw new ApplicationException(messageUtil.message("rsaTransByRsaID.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return brtRSATransEntity;
	}

	@Override
	public List<StaffMasterEntity> getSpecialistList() throws ApplicationException {
		List<StaffMasterEntity> specialistList = null;
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getMediatorList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TNC_BRT_BR_STAFF_MASTER.STAFF_ID, " + 
					"              TNC_BRT_BR_STAFF_MASTER.PSTN_ID, " +
					"              TNC_BRT_BR_STAFF_MASTER.BR_STAFF_FIRST_NME, " +
					"              TNC_BRT_BR_STAFF_MASTER.BR_STAFF_LAST_NME " +
					"    FROM TNC_BRT_BR_STAFF_MASTER   " + 					
					"	 WHERE	( TNC_BRT_BR_STAFF_MASTER.PSTN_ID = '02' ) OR  " +
					"	    	( TNC_BRT_BR_STAFF_MASTER.PSTN_ID = '03') "  +
					"    ORDER BY TNC_BRT_BR_STAFF_MASTER.BR_STAFF_FIRST_NME ASC");
			
			specialistList = new ArrayList<StaffMasterEntity>();
			StringBuilder sbQueryWhere = new StringBuilder();
					
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> staffEntityObjects = (List<Object[]>) query.list();
			for (Object[] object : staffEntityObjects) {
				StaffMasterEntity staffMasterEntity = new StaffMasterEntity();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					staffMasterEntity.setStaffId(TnCompUtil.nullCheck(object[0]));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					staffMasterEntity.setPositionId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					staffMasterEntity.setStaffFirstName(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					staffMasterEntity.setStaffLastName(TnCompUtil.nullCheck(object[3]));
				}
				
				specialistList.add(staffMasterEntity);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getSpecialistList => Unable to fetch getSpecialistList: " + ex);
			throw new ApplicationException(messageUtil.message("staffMasterEntity.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return specialistList;

	}
	
	@Override
	public List<OmbudsmanEntity> getOmbudsmanList() throws ApplicationException {
		List<OmbudsmanEntity> ombudList = null;
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getOmbudsmanList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT TNC_MAIN_OMBUDS_MSTR.OMBUDS_ID, " + 
					"              TNC_MAIN_OMBUDS_MSTR.OMBUDS_FRST_NME, " +
					"              TNC_MAIN_OMBUDS_MSTR.OMBUDS_LAST_NME " +
					"    FROM TNC_MAIN_OMBUDS_MSTR   " + 					
					"    ORDER BY TNC_MAIN_OMBUDS_MSTR.OMBUDS_FRST_NME ASC");
			
			ombudList = new ArrayList<OmbudsmanEntity>();
			StringBuilder sbQueryWhere = new StringBuilder();
					
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> ombEntityObjects = (List<Object[]>) query.list();
			for (Object[] object : ombEntityObjects) {
				OmbudsmanEntity ombudsmanEntity = new OmbudsmanEntity();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					ombudsmanEntity.setOmbudsmanId(TnCompUtil.nullCheck(object[0]));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					ombudsmanEntity.setOmbudsmanFirstName(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					ombudsmanEntity.setOmbudsmanLastName(TnCompUtil.nullCheck(object[2]));
				}
				
				ombudList.add(ombudsmanEntity);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getSpecialistList => Unable to fetch getSpecialistList: " + ex);
			throw new ApplicationException(messageUtil.message("staffMasterEntity.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return ombudList;

	}
	
	@Override
	public InjuryEntity createOrUpdateInjury(InjuryEntity injuryEntity) throws ApplicationException {
		Session newSession = null;

		try {
			log.info("worklistFormEntryDao::createOrUpdateInjury => injuryEntity data=" + injuryEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(injuryEntity.getAction())) {
				injuryEntity.setCreatedDate(newDate);
				injuryEntity.setClaimTranNumber(getNewClaimTranNumber());
			}
			injuryEntity.setLastUpdatedDate(newDate);			
			injuryEntity.setUserId(UserUtil.getUserId());
			newSession.saveOrUpdate(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createOrUpdateInjury => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return injuryEntity;

	}
	
	@Override
	public List<EmployerEntity> getEmployerListByName(String employerName) throws ApplicationException {
		List<EmployerEntity> employerList = new ArrayList<EmployerEntity>();
		Session newSession= null;
		try {
			newSession=getSession();

			Criteria criteria = newSession.createCriteria(EmployerEntity.class);
			
			if(employerName != null) {
				criteria = criteria.add(Restrictions.ilike("employerName", "%"+employerName+"%"));
			}
			employerList = criteria.list();
		
			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getEmployerListByName => Unable to fetch employers by name: " + ex);
			throw new ApplicationException(messageUtil.message("empr.emprmstrlist.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return employerList;
	}
	
	@Override
	public List<EmployerEntity> getEmployerMasterListByName(String employerName) throws ApplicationException {
		List<EmployerEntity> employerList = new ArrayList<EmployerEntity>();
		Session newSession= null;
		try {
			newSession=getSession();

			Criteria criteria = newSession.createCriteria(EmployerEntity.class);
			
			if(employerName != null) {
				criteria = criteria.add(Restrictions.ilike("employerName", employerName+"%"));
			}
			employerList = criteria.list();
		
			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getEmployerMasterListByName => Unable to fetch employers by name: " + ex);
			throw new ApplicationException(messageUtil.message("emprmstrlist.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return employerList;
	}
	
	@SuppressWarnings("unchecked")
	public EmployerEntity getEmployerById(Long employerId) throws ApplicationException {
		EmployerEntity employerEntity = null;
		Session newSession = null;
		try {
			log.info("worklistFormEntryDao::getEmployerById => employerId: " + employerId);
			newSession = getSession();
			newSession.beginTransaction();
			List<EmployerEntity> employerList = (List<EmployerEntity>) newSession.createCriteria(EmployerEntity.class)
					.add(Restrictions.eq("employerId", employerId)).list();
			newSession.getTransaction().commit();

			if (employerList != null && employerList.size() > 0) {
				employerEntity = employerList.get(0);
			}// else {
			//	throw new ApplicationException(messageUtil.message("crt.employer.not.exist"));
			//}
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getEmployerById => Unable to fetch employer: " + ex);
			throw new ApplicationException("Error while fetch Employer", ex);
		} finally {
			closeSession(newSession);
		}
		return employerEntity;
	}
	
	private Long getNewClaimTranNumber() throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		try {
			newSession = getSession();
			log.info("worklistFormEntryDao::getNewClaimTranNumber ");
			claimTranQuery = newSession.createSQLQuery(
					"SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CLT_INJURY_SEQ.NEXTVAL, 6, '0') )  FROM DUAL");
			Object claimTranObj = claimTranQuery.uniqueResult();
			claimTranNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimTranNumber;
	}
	
	@Override
	public List<AreaOfficeMasterEntity> getAreaOfficeList() throws ApplicationException {
		List<AreaOfficeMasterEntity> areaOfficeEntityList = new ArrayList<AreaOfficeMasterEntity>();
		AreaOfficeMasterEntity areaOfficeEntity = new AreaOfficeMasterEntity();
		Session newSession= null;
		try {
			newSession=getSession();
			areaOfficeEntityList = (List<AreaOfficeMasterEntity>) newSession.createCriteria(AreaOfficeMasterEntity.class)
					.list();				
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getRSAEntryByRsaID => Unable to fetch rsaTrans: " + ex);
			throw new ApplicationException(messageUtil.message("rsaTransByRsaID.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return areaOfficeEntityList;
	}
	
	@Override
	public List<TPAEntity> getTPAList() throws ApplicationException {
		List<TPAEntity> tpaList = new ArrayList<TPAEntity>();
		Session newSession= null;
		try {
			newSession=getSession();
			tpaList = (List<TPAEntity>) newSession.createCriteria(TPAEntity.class)
					.list();				
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getTPAList => Unable to fetch tpalist: " + ex);
			throw new ApplicationException(messageUtil.message("tpalist.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return tpaList;
	}
	
	@Override
	public TPAEntity getTPAById(Long tpaId) throws ApplicationException {
		List<TPAEntity> tpaEntityList = new ArrayList<TPAEntity>();
		TPAEntity tpaEntity = new TPAEntity();
		Session newSession= null;
		try {
			newSession = getSession();
			tpaEntityList = (List<TPAEntity>) newSession.createCriteria(TPAEntity.class)
					.add(Restrictions.eq("tpaId", tpaId))
					.list();		
			if (tpaEntityList != null && tpaEntityList.size() > 0) {
				tpaEntity = tpaEntityList.get(0);
			}			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getTPAById => Unable to fetch tpa: " + ex);
			throw new ApplicationException(messageUtil.message("tpa.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return tpaEntity;
	}
	
	@Override
	public AdjusterEntity getAdjusterById(Long adjId) throws ApplicationException {
		List<AdjusterEntity> adjusterEntityList = new ArrayList<AdjusterEntity>();
		AdjusterEntity adjusterEntity = new AdjusterEntity();
		Session newSession= null;
		try {
			newSession = getSession();
			adjusterEntityList = (List<AdjusterEntity>) newSession.createCriteria(AdjusterEntity.class)
					.add(Restrictions.eq("adjusterId", adjId))
					.list();		
			if (adjusterEntityList != null && adjusterEntityList.size() > 0) {
				adjusterEntity = adjusterEntityList.get(0);
			}			
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::getAdjusterById => Unable to fetch adjuster: " + ex);
			throw new ApplicationException(messageUtil.message("getAdjusterById.fetch.error"), ex);
		} finally{
			closeSession(newSession);
		}
		return adjusterEntity;
	}
	
	@Override
	public TPAEntity saveOrUpdateTPA(TPAEntity tpaEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::saveOrUpdateTPA => tpaEntity data=" + tpaEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(tpaEntity.getAction())) {
				tpaEntity.setCreateDate(newDate);
				tpaEntity.setCreateBy(UserUtil.getUserId());
			}
			tpaEntity.setLastUpdateDate(newDate);
			tpaEntity.setLastUpdateBy(UserUtil.getUserId());
			newSession.saveOrUpdate(tpaEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::saveOrUpdateTPA => Unable to create/update TPA : " + ex);
			throw new ApplicationException(messageUtil.message("tpaEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tpaEntity;
	}
	
	@Override
	public AdjusterEntity saveOrUpdateAdjuster(AdjusterEntity adjusterEntity) throws ApplicationException {
		Session newSession = null;
		
		try {
			log.info("worklistFormEntryDao::saveOrUpdateAdjuster => adjusterEntity data=" + adjusterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();			
			
			if ("New".equalsIgnoreCase(adjusterEntity.getAction())) {
				adjusterEntity.setCreatedDate(newDate);
				adjusterEntity.setCreatedBy(UserUtil.getUserId());
			}
			adjusterEntity.setLastUpdatedDate(newDate);
			adjusterEntity.setLastUpdatedBy(UserUtil.getUserId());
			newSession.saveOrUpdate(adjusterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::saveOrUpdateAdjuster => Unable to create/update adjuster : " + ex);
			throw new ApplicationException(messageUtil.message("adjusterEntity.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return adjusterEntity;
	}
	
}
