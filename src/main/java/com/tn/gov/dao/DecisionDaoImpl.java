package com.tn.gov.dao;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.commons.collections.CollectionUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.entity.ABMotionBriefEntity;
import com.tn.gov.entity.ABMotionEntity;
import com.tn.gov.entity.DecisionDetailEntity;
import com.tn.gov.entity.DecisionDetailHistoryEntity;
import com.tn.gov.entity.DecisionEntity;
import com.tn.gov.entity.DecisionHistoryEntity;
import com.tn.gov.entity.DecisionTypeEntity;
import com.tn.gov.entity.OralArgumentEntity;
import com.tn.gov.entity.OralArgumentHistoryEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.DocketInfo;
import com.tn.gov.model.OralArgument;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("decisionDao")
@Transactional
public class DecisionDaoImpl extends CustomHibernateDaoSupport implements DecisionDao {
	private static final Logger log = LogManager.getLogger(DecisionDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	
	
	@Override
	public DecisionEntity findByDecisionId(Long decisionId)
			throws ApplicationException {
		DecisionEntity decisionEntity = null;
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::getDecision => decisionId: " + decisionId);
			newSession = getSession();
			newSession.beginTransaction();
			@SuppressWarnings("unchecked")
			List<DecisionEntity> decisionList = (List<DecisionEntity>) newSession.createCriteria(DecisionEntity.class)
					.add(Restrictions.eq("decisionId", decisionId))					
					.list();

			if (decisionList != null && decisionList.size() > 0) {
				decisionEntity = decisionList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::findByDecisionId => Unable to fetch Decision: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return decisionEntity;
	}
	
	@Override
	public DecisionEntity findByScheduleId(Long scheduleId)
			throws ApplicationException {
		DecisionEntity decisionEntity = null;
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::getDecision => scheduleId: " + scheduleId);
			newSession = getSession();
			newSession.beginTransaction();
			@SuppressWarnings("unchecked")
			List<DecisionEntity> decisionList = (List<DecisionEntity>) newSession.createCriteria(DecisionEntity.class)
					.add(Restrictions.eq("scheduleId", new Long(scheduleId)))					
					.list();

			if (decisionList != null && decisionList.size() > 0) {
				decisionEntity = decisionList.get(0);
			} else {
				decisionEntity = new DecisionEntity();
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::findByScheduleId => Unable to fetch Decision: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return decisionEntity;
	}
	
	@Override
	public DecisionEntity createOrUpdateDecision(DecisionEntity decisionEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::createOrUpdateDecision => DecisionEntity data=" + decisionEntity.toString());
			Date newDate = new Date();
			//decisionEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(decisionEntity.getAction())) {
				decisionEntity.setCreateDate(newDate);
				decisionEntity.setLastUpdateDate(newDate);
			} else {
				decisionEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(decisionEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::createOrUpdateDecision => Unable to create/update Decision: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return decisionEntity;
	}
	
	@Override
	public DecisionDetailEntity createOrUpdateDecisionDetail(DecisionDetailEntity decisionDetailEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::createOrUpdateDecisionDetail => DecisionDetailEntity data=" + decisionDetailEntity.toString());
			Date newDate = new Date();
			//decisionDetailEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(decisionDetailEntity.getAction())) {
				decisionDetailEntity.setCreateDate(newDate);
				decisionDetailEntity.setLastUpdateDate(newDate);
			} else {
				decisionDetailEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(decisionDetailEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::createOrUpdateDecisionDetail => Unable to create/update DecisionDetail: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decisionDetail.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return decisionDetailEntity;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<DecisionTypeEntity> getDecisionTypes(String courtType)
			throws ApplicationException {
		Session newSession = getSession();
		List<DecisionTypeEntity> list = new ArrayList<DecisionTypeEntity>();
		try {
			newSession.beginTransaction();
			list = (List<DecisionTypeEntity>) newSession.createCriteria(DecisionTypeEntity.class)
					.add(Restrictions.eq("courtType", courtType))	
					.addOrder(Order.asc("decisionTypeDescription"))
					.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("DecisionDaoImpl::getDecisionTypes => Unable to fetch decisionTypes ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<DecisionTypeEntity> getDecisionTypesABSC(String[] courtType)
			throws ApplicationException {
		Session newSession = getSession();
		List<DecisionTypeEntity> list = new ArrayList<DecisionTypeEntity>();
		try {
			newSession.beginTransaction();
			list = (List<DecisionTypeEntity>) newSession.createCriteria(DecisionTypeEntity.class)
					.add(Restrictions.in("courtType", courtType))	
					.addOrder(Order.asc("decisionTypeDescription"))
					.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("DecisionDaoImpl::getDecisionTypes => Unable to fetch decisionTypes ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}


	@SuppressWarnings("unchecked")
	@Override
	public List<DecisionDetailEntity> getDecisionDetailEntityList(
			Long decisionId) throws ApplicationException {
		Session newSession = getSession();
		List<DecisionDetailEntity> list = new ArrayList<DecisionDetailEntity>();
		try {
			newSession.beginTransaction();
			list = (List<DecisionDetailEntity>) newSession.createCriteria(DecisionDetailEntity.class)
					.add(Restrictions.eq("decisionId", new Long(decisionId)))					
					.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("DecisionDaoImpl::getDecisionDetailEntityList => Unable to fetch DecisionDetailEntity List ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<DecisionDetailHistoryEntity> getDecisionDetailHistoryList(String decisionDetailId)
			throws ApplicationException {
		Session newSession = getSession();
		Long decnDetailId = null;
		List<DecisionDetailHistoryEntity> list = new ArrayList<DecisionDetailHistoryEntity>();
		if (decisionDetailId.trim().length() > 0) {
			decnDetailId = (Long.parseLong(decisionDetailId));
		}
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from DecisionDetailHistoryEntity D where D.decisionDetailId = :decisionDetailId");
			query.setParameter("decisionDetailId", decnDetailId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("DecisionDaoImpl::getDecisionDetailHistoryList => Unable to fetch Decision Detail History List ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<DecisionHistoryEntity> getDecisionHistoryList(String decisionId)
			throws ApplicationException {
		Session newSession = getSession();
		Long decnId = null;
		List<DecisionHistoryEntity> list = new ArrayList<DecisionHistoryEntity>();
		if (decisionId.trim().length() > 0) {
			decnId = (Long.parseLong(decisionId));
		}
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from DecisionHistoryEntity D where D.decisionId = :decisionId");
			query.setParameter("decisionId", decnId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("DecisionDaoImpl::getDecisionHistoryList => Unable to fetch Decision History List ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	public ABMotionEntity createOrUpdateABMotion(ABMotionEntity abMotionEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ScheduleDaoImpl::createOrUpdateSchedule => ScheduleEntity data=" + abMotionEntity.toString());
			Date newDate = new Date();
			//scheduleEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(abMotionEntity.getAction())) {
				abMotionEntity.setCreateDate(newDate);
				abMotionEntity.setLastUpdateDate(newDate);
			} else {
				abMotionEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(abMotionEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ScheduleDaoImpl::createOrUpdateABMotion => Unable to create/update ABMotion: " + ex);
			throw new ApplicationException(messageUtil.message("crt.schedule.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return abMotionEntity;
	}
	
	public ABMotionBriefEntity createOrUpdateABMotionBrief(ABMotionBriefEntity abMotionBriefEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ScheduleDaoImpl::createOrUpdateABMotionBrief => Motion Brief data=" + abMotionBriefEntity.toString());
			Date newDate = new Date();
		
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(abMotionBriefEntity.getAction())) {
				abMotionBriefEntity.setCreateDate(newDate);
				abMotionBriefEntity.setLastUpdateDate(newDate);
			} else {
				abMotionBriefEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(abMotionBriefEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::createOrUpdateABMotionBrief => Unable to create/update ABMotion Brief: " + ex);
			throw new ApplicationException(messageUtil.message("crt.schedule.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return abMotionBriefEntity;
	}
	
	public List<ABMotionEntity> getMotions(Long claimId, Long scheduleId) throws ApplicationException{
	
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::getMotions => claimId: " + claimId + "scheduleId-"+scheduleId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ABMotionEntity> abMotionsList = null;
			
		 abMotionsList = (List<ABMotionEntity>) newSession.createCriteria(ABMotionEntity.class)
					.add(Restrictions.eq("claimId", claimId))		
					.add(Restrictions.eq("scheduleId", scheduleId))	
					.list();
		 if(CollectionUtils.isEmpty(abMotionsList)){
				abMotionsList = new ArrayList<ABMotionEntity>();
			}
		 newSession.getTransaction().commit();
			return abMotionsList;

			
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::getMotions => Unable to fetch motions: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		
	}
	
	public List<ABMotionBriefEntity> getMotionBriefs(Long claimId, Long scheduleId, Long motionId) throws ApplicationException{
		
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::getMotionBriefs => claimId: " + claimId + "scheduleId-"+scheduleId+ "motionId-"+motionId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ABMotionBriefEntity> abMotionBriefList = null;
			
			abMotionBriefList = (List<ABMotionBriefEntity>) newSession.createCriteria(ABMotionBriefEntity.class)
					.add(Restrictions.eq("claimId", claimId))		
					.add(Restrictions.eq("scheduleId", scheduleId))	
					.add(Restrictions.eq("motionId", motionId))	
					.list();
		 if(CollectionUtils.isEmpty(abMotionBriefList)){
			 abMotionBriefList = new ArrayList<ABMotionBriefEntity>();
			}
		 newSession.getTransaction().commit();
			return abMotionBriefList;

			
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::getMotionBriefs => Unable to fetch Motion Briefs: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
			
	}
	
	@SuppressWarnings("unchecked")
	public List<OralArgument> getAllOralArguments(String oralArgumentdate) throws ApplicationException {
		List<OralArgument> oralArgumentList = null;
		Session newSession = null;
		try {
		
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT S.ORL_ARG_ID, C.CLM_ID,  "+
					"S.STRT_TME, S.PHNE_NBR, S.LOC_ID, "+
					" S.ORL_ARG_MODE, S.ORL_ARG_INFO, S.RMNDR_DAYS, "
					+ "S.CNFR_ROOM_ID, S.TME_ZNE ,  "
					+ " L.CTY , CN.CNFR_ROOM_DESC,  S.ORL_ARG_STA_CDE, S.LAST_UPDT_DTE, S.CRTE_DTE, S.CRTE_BY, S.LAST_UPDT_BY, C.DCKT_NBR "
					+ "FROM TNC_AB_ORL_ARG_MSTR S "+
					"INNER JOIN TNC_CT_CLM_MSTR C ON C.CLM_ID=S.CLM_ID "+
					"LEFT OUTER JOIN TNC_MAIN_LOC_MSTR L ON L.LOC_ID = S.LOC_ID "
					
					+ "LEFT OUTER JOIN TNC_MAIN_CNFR_MSTR CN ON CN.CNFR_ROOM_ID = S.CNFR_ROOM_ID ");
			sbQuery.append("where TO_CHAR(S.STRT_TME,'MM-DD-YYYY') ='"+oralArgumentdate+"'");
			
				
			
				oralArgumentList = new ArrayList<OralArgument>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			int index =0;
			for (Object[] object : claimsObjects) {
				index++;
				OralArgument oralArgument = new OralArgument();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					oralArgument.setOralArgumentId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					oralArgument.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					oralArgument.setStartTime(Timestamp.valueOf(TnCompUtil.nullCheck(object[2])));
				}
				
				oralArgument.setPhoneNo(TnCompUtil.nullCheck(object[3])); 
		    	if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
		    		oralArgument.setLocationId(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
		    
		    	
		    	oralArgument.setOralArgumentMode(TnCompUtil.nullCheck(object[5]));
		    	oralArgument.setOralArgumentInfo(TnCompUtil.nullCheck(object[6]));
		    	
		    	
		    	if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
		    		oralArgument.setReminderDays(Long.parseLong(TnCompUtil.nullCheck(object[7])));
				}
		    
		    			    	
		    	if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
		    		oralArgument.setConferenceRoomId(Long.parseLong(TnCompUtil.nullCheck(object[8])));
				}
		    	oralArgument.setTimeZone(TnCompUtil.nullCheck(object[9]));
		    
		    	
		    	oralArgument.setLocationCity(TnCompUtil.nullCheck(object[10]));
		    	oralArgument.setConferenceDescription(TnCompUtil.nullCheck(object[11]));
		    
		    	oralArgument.setStatusCode(TnCompUtil.nullCheck(object[12]));
		    	DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		    	if (null != object[13]) {
		    		oralArgument.setLastUpdateDate((Date)object[13]);
				}
		    	if (null != object[14]) {
		    		oralArgument.setCreateDate((Date)object[14]);
				}
		    	oralArgument.setCreateBy(TnCompUtil.nullCheck(object[15]));
		    	oralArgument.setLastUpdateBy(TnCompUtil.nullCheck(object[16]));
		    	oralArgument.setDocketNo(TnCompUtil.nullCheck(object[17]));
		    	
		    	if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
		    		oralArgument.setOralArgumentDate(format.format(oralArgument.getStartTime()));
		    	}
				format = new SimpleDateFormat("hh:mm a");
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					oralArgument.setOralArgumentTimeFrom(format.format(oralArgument.getStartTime()));
				}
				
		    	if(oralArgument.getOralArgumentMode().equalsIgnoreCase("1")) {
		    		oralArgument.setPhoneLocation(oralArgument.getPhoneNo());
		    		oralArgument.setOralArgumentModeDescription("Telephone Call");
				} else if (oralArgument.getOralArgumentMode().equalsIgnoreCase("3")) {
					oralArgument.setPhoneLocation(oralArgument.getLocationCity() + " " + oralArgument.getConferenceDescription());
					oralArgument.setOralArgumentModeDescription("In person");
				} else if (oralArgument.getOralArgumentMode().equalsIgnoreCase("2")) {
					oralArgument.setPhoneLocation("");
					oralArgument.setOralArgumentModeDescription("Video Conference");
				}
		    	if(oralArgument.getOralArgumentDate() != null) {
		    		oralArgument.setScheduleTime(oralArgument.getOralArgumentDate() + " " + oralArgument.getOralArgumentTimeFrom());
		    	}
		    	oralArgument.setCurrentIndex(index);
		    	oralArgument.setCurrentPosition(index);
		    	oralArgumentList.add(oralArgument);
			
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::getOralArguments => Unable to fetch Oral Aruments: " + ex);
			throw new ApplicationException(messageUtil.message("schedule.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return oralArgumentList;
	}
	
	
	
	@SuppressWarnings("unchecked")
	public List<OralArgument> getOralArguments(Long claimId, Long motionId) throws ApplicationException {
		List<OralArgument> oralArgumentList = null;
		Session newSession = null;
		try {
		
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT S.ORL_ARG_ID, C.CLM_ID,  "+
					"S.STRT_TME, S.PHNE_NBR, S.LOC_ID, "+
					" S.ORL_ARG_MODE, S.ORL_ARG_INFO, S.RMNDR_DAYS, "
					+ "S.CNFR_ROOM_ID, S.TME_ZNE ,  "
					+ " L.CTY , CN.CNFR_ROOM_DESC,  S.ORL_ARG_STA_CDE, S.LAST_UPDT_DTE, S.CRTE_DTE, S.CRTE_BY, S.LAST_UPDT_BY "
					+ "FROM TNC_AB_ORL_ARG_MSTR S "+
					"INNER JOIN TNC_CT_CLM_MSTR C ON C.CLM_ID=S.CLM_ID "+
					"LEFT OUTER JOIN TNC_MAIN_LOC_MSTR L ON L.LOC_ID = S.LOC_ID "
					
					+ "LEFT OUTER JOIN TNC_MAIN_CNFR_MSTR CN ON CN.CNFR_ROOM_ID = S.CNFR_ROOM_ID ");
			
				sbQuery.append("WHERE S.CLM_ID="+claimId+"");
				if(null != motionId){
					sbQuery.append(" AND S.MTN_ID="+motionId+"");
				}
				
			
				oralArgumentList = new ArrayList<OralArgument>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				OralArgument oralArgument = new OralArgument();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					oralArgument.setOralArgumentId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					oralArgument.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					oralArgument.setStartTime(Timestamp.valueOf(TnCompUtil.nullCheck(object[2])));
				}
				
				oralArgument.setPhoneNo(TnCompUtil.nullCheck(object[3])); 
		    	if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
		    		oralArgument.setLocationId(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
		    
		    	
		    	oralArgument.setOralArgumentMode(TnCompUtil.nullCheck(object[5]));
		    	oralArgument.setOralArgumentInfo(TnCompUtil.nullCheck(object[6]));
		    	
		    	
		    	if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
		    		oralArgument.setReminderDays(Long.parseLong(TnCompUtil.nullCheck(object[7])));
				}
		    
		    			    	
		    	if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
		    		oralArgument.setConferenceRoomId(Long.parseLong(TnCompUtil.nullCheck(object[8])));
				}
		    	oralArgument.setTimeZone(TnCompUtil.nullCheck(object[9]));
		    
		    	
		    	oralArgument.setLocationCity(TnCompUtil.nullCheck(object[10]));
		    	oralArgument.setConferenceDescription(TnCompUtil.nullCheck(object[11]));
		    
		    	oralArgument.setStatusCode(TnCompUtil.nullCheck(object[12]));
		    	DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		    	if (null != object[13]) {
		    		oralArgument.setLastUpdateDate((Date)object[13]);
				}
		    	if (null != object[14]) {
		    		oralArgument.setCreateDate((Date)object[14]);
				}
		    	oralArgument.setCreateBy(TnCompUtil.nullCheck(object[15]));
		    	oralArgument.setLastUpdateBy(TnCompUtil.nullCheck(object[16]));
		    	
		    	
		    	if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
		    		oralArgument.setOralArgumentDate(format.format(oralArgument.getStartTime()));
		    	}
				format = new SimpleDateFormat("hh:mm a");
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					oralArgument.setOralArgumentTimeFrom(format.format(oralArgument.getStartTime()));
				}
				
		    	if(oralArgument.getOralArgumentMode().equalsIgnoreCase("1")) {
		    		oralArgument.setPhoneLocation(oralArgument.getPhoneNo());
		    		oralArgument.setOralArgumentModeDescription("Telephone Call");
				} else if (oralArgument.getOralArgumentMode().equalsIgnoreCase("3")) {
					oralArgument.setPhoneLocation(oralArgument.getLocationCity() + " " + oralArgument.getConferenceDescription());
					oralArgument.setOralArgumentModeDescription("In person");
				} else if (oralArgument.getOralArgumentMode().equalsIgnoreCase("2")) {
					oralArgument.setPhoneLocation("");
					oralArgument.setOralArgumentModeDescription("Video Conference");
				}
		    	if(oralArgument.getOralArgumentDate() != null) {
		    		oralArgument.setScheduleTime(oralArgument.getOralArgumentDate() + " " + oralArgument.getOralArgumentTimeFrom());
		    	}
		    	oralArgumentList.add(oralArgument);
			
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::getOralArguments => Unable to fetch Oral Aruments: " + ex);
			throw new ApplicationException(messageUtil.message("schedule.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return oralArgumentList;
	}
	
	
	
	
/*public List<OralArgumentEntity> getOralArguments(Long claimId, Long scheduleId, Long motionId) throws ApplicationException{
		
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::getMotionBriefs => claimId: " + claimId + "scheduleId-"+scheduleId+ "motionId-"+motionId);
			newSession = getSession();
			
			List<OralArgumentEntity> oralArgumentList = null;
			
			oralArgumentList = (List<OralArgumentEntity>) newSession.createCriteria(OralArgumentEntity.class)
					.add(Restrictions.eq("claimId", claimId))		
					.add(Restrictions.eq("motionId", motionId))	
					.list();
		 if(CollectionUtils.isEmpty(oralArgumentList)){
			 oralArgumentList = new ArrayList<OralArgumentEntity>();
			}
			return oralArgumentList;

			
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::getOralArguments => Unable to fetch Oral Aruments: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		
	}*/

	@Override
	public OralArgumentEntity createOrUpdateOralArgument(
			OralArgumentEntity oralArgumentEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("DecisionDaoImpl::createOrUpdateOralArgument => OralArgument data=" + oralArgumentEntity.toString());
			Date newDate = new Date();
		
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(oralArgumentEntity.getAction())) {
				oralArgumentEntity.setCreateDate(newDate);
				oralArgumentEntity.setLastUpdateDate(newDate);
			} else {
				oralArgumentEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(oralArgumentEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("DecisionDaoImpl::createOrUpdateABMotionBrief => Unable to create/update ABMotion Brief: " + ex);
			throw new ApplicationException(messageUtil.message("crt.schedule.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return oralArgumentEntity;
	}

	@Override
	public List<OralArgumentHistoryEntity> getOralArgumentHistoryList(
			Long oralArgmentId) throws ApplicationException {
	
		Session newSession = getSession();
	
		List<OralArgumentHistoryEntity> list = new ArrayList<OralArgumentHistoryEntity>();
		
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from OralArgumentHistoryEntity S where S.oralArgumentId = :oralArgumentId");
			query.setParameter("oralArgumentId", oralArgmentId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("DecisionDaoImpl::getOralArgumentHistoryList => Unable to fetch OralArgument History List ", e);
			throw new ApplicationException(messageUtil.message("schedule.list.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}

	@Override
	public List<DocketInfo> getAllDockets(String oralArgumentdate)
			throws ApplicationException {
		
		List<DocketInfo> docketList = new ArrayList<DocketInfo>();
		Session newSession = getSession();
		DocketInfo docketInfo = null;
		try {
			newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT DISTINCT A.CLM_ID,  C.DCKT_NBR  "+
					"from TNC_AB_ORL_ARG_MSTR A "+
					 "INNER JOIN TNC_CT_CLM_MSTR C ON C.CLM_ID = A.CLM_ID "+
					"INNER JOIN TNC_CT_CLM_MSTR C ON C.CLM_ID=C.CLM_ID ");
				
				sbQuery.append("where TO_CHAR(A.STRT_TME,'MM-DD-YYYY') ='"+oralArgumentdate+"'");
			
				
				//newSession = getSession();
				//newSession.beginTransaction();
				Query query = newSession.createSQLQuery(sbQuery.toString());
				List<Object[]> docketsObjects = (List<Object[]>) query.list();

				for (Object[] object : docketsObjects) {
					docketInfo = new DocketInfo();
					if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					
						docketInfo.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
					}
					if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
						docketInfo.setDocketNo(TnCompUtil.nullCheck(object[1]));
					}
					docketList.add(docketInfo);
				}
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while fetching bprs ", e);
			throw new ApplicationException("Error while fetching bprs", e);
		} finally {
			closeSession(newSession);
		}
		return docketList;
	}

	
	
}