package com.tn.gov.dao;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.entity.HearingTypeEntity;
import com.tn.gov.entity.ScheduleEntity;
import com.tn.gov.entity.ScheduleHistoryEntity;
import com.tn.gov.entity.ScheduleSubTypeEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.Location;
import com.tn.gov.model.Schedule;
import com.tn.gov.service.AdminService;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("scheduleDao")
@Transactional
public class ScheduleDaoImpl extends CustomHibernateDaoSupport implements ScheduleDao {
	private static final Logger log = LogManager.getLogger(ScheduleDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	@Autowired
	private AdminService adminService;
	
	@SuppressWarnings("unchecked")
	public List<Schedule> getScheduleList(String userId, String type, String claimId) throws ApplicationException {
		List<Schedule> scheduleList = null;
		Session newSession = null;
		try {
			log.info("ScheduleDaoImpl::getScheduleList => claim id: " + claimId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT S.SCHD_ID, C.CLM_ID, S.HEAR_TYP_ID, "+
					"S.STRT_TME, S.END_TME, S.PHNE_NBR, S.LOC_ID, "+
					"S.SCHD_REQ, S.HEAR_MODE, H.HEAR_TYP_DESC, S.RMNDR_DAYS, "
					+ "S.TRIAL_CT_ASGN_JUD, S.CNFR_ROOM_ID, S.TME_ZNE , STA.STA_DESC,  "
					+ " L.CTY , CN.CNFR_ROOM_DESC, S.SCHD_SUB_TYP_ID , S.SCHD_SUB_TYP_OTHR, SS.SCHD_SUB_TYP_DESC, S.SCHD_STA_CDE, S.LAST_UPDT_DTE, S.CRTE_DTE, S.CRTE_BY, S.LAST_UPDT_BY, S.IS_AB_MOTION, S.SCHD_UID "
					+ "FROM TNC_CT_SCHD_MSTR S "+
					"LEFT OUTER JOIN TNC_CT_SCHD_SUB_TYP_MSTR SS ON S.SCHD_SUB_TYP_ID = SS.SCHD_SUB_TYP_ID " + 
					"INNER JOIN TNC_CT_CLM_MSTR C ON C.CLM_ID=S.CLM_ID "+
					"INNER JOIN TNC_CT_HEAR_TYP_MSTR H ON S.HEAR_TYP_ID=H.HEAR_TYP_ID "
					+ "LEFT OUTER JOIN TNC_MAIN_LOC_MSTR L ON L.LOC_ID = S.LOC_ID "
					+ "LEFT OUTER JOIN TNC_CT_STA_CDE_MSTR STA ON STA.STA_CDE = S.SCHD_STA_CDE "
					+ "LEFT OUTER JOIN TNC_MAIN_CNFR_MSTR CN ON CN.CNFR_ROOM_ID = S.CNFR_ROOM_ID ");
			
				sbQuery.append("WHERE S.CLM_ID="+new Long(claimId)+"");
			
			scheduleList = new ArrayList<Schedule>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			
			List<Object[]> claimsObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : claimsObjects) {
				Schedule schedule = new Schedule();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					schedule.setScheduleId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					schedule.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					schedule.setHearingTypeId(Long.parseLong(TnCompUtil.nullCheck(object[2])));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					schedule.setStartTime(Timestamp.valueOf(TnCompUtil.nullCheck(object[3])));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					schedule.setEndTime(Timestamp.valueOf(TnCompUtil.nullCheck(object[4])));		  	
				}
		    	schedule.setPhoneNo(TnCompUtil.nullCheck(object[5])); 
		    	if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					schedule.setLocationId(Long.parseLong(TnCompUtil.nullCheck(object[6])));
				}
		    	//change
		    	if(TnCompUtil.nullCheck(object[7]).equalsIgnoreCase("1") ){
			    	schedule.setSchedulingNeeded(true);
		    	} else {
		    		schedule.setSchedulingNeeded(false);
		    	}
		    	schedule.setHearingMode(TnCompUtil.nullCheck(object[8]));
		    	schedule.setHearingTypeDescription(TnCompUtil.nullCheck(object[9]));
		    	
		    	if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					schedule.setReminderDays(Long.parseLong(TnCompUtil.nullCheck(object[10])));
				}
		    	schedule.setTrialCtAssignedJudge(TnCompUtil.nullCheck(object[11]));
		    			    	
		    	if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					schedule.setConferenceRoomId(Long.parseLong(TnCompUtil.nullCheck(object[12])));
				}
		    	schedule.setTimeZone(TnCompUtil.nullCheck(object[13]));
		    	schedule.setStatus(TnCompUtil.nullCheck(object[14]));
		    	
		    	schedule.setLocationCity(TnCompUtil.nullCheck(object[15]));
		    	schedule.setConferenceDescription(TnCompUtil.nullCheck(object[16]));
		    	if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
		    		schedule.setScheduleSubTypeId(Long.parseLong(TnCompUtil.nullCheck(object[17])));
		    		schedule.setScheduleSubTypeSelected(true);
		    	} else {
		    		schedule.setScheduleSubTypeSelected(false);
		    	}
		    	schedule.setScheduleSubTypeOther(TnCompUtil.nullCheck(object[18]));
		    	schedule.setSchedulesubTypeDescription(TnCompUtil.nullCheck(object[19]));
		    	if(null != schedule.getScheduleSubTypeOther() && "" != schedule.getScheduleSubTypeOther()){
		    		schedule.setSchedulesubTypeDescription(schedule.getScheduleSubTypeOther());
		    	}
		    	schedule.setStatusCode(TnCompUtil.nullCheck(object[20]));
		    	DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		    	if (null != object[21]) {
					schedule.setLastUpdateDate((Date)object[21]);
				}
		    	if (null != object[22]) {
					schedule.setCreateDate((Date)object[22]);
				}
		    	schedule.setCreateBy(TnCompUtil.nullCheck(object[23]));
		    	schedule.setLastUpdateBy(TnCompUtil.nullCheck(object[24]));
		    	if(TnCompUtil.nullCheck(object[25]).equalsIgnoreCase("1") ){
			    	schedule.setIsABMotion(true);
		    	} else {
		    		schedule.setIsABMotion(false);
		    	}
		    	schedule.setUid(TnCompUtil.nullCheck(object[26]));

		    	if(schedule.getScheduleSubTypeId() != null){
					schedule.setSelectedSchd(true);
				}
				if(schedule.getScheduleSubTypeOther() != null){
					schedule.setSelectedSchd(false);
				}
		    	
		    	if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
		    		schedule.setHearingDate(format.format(schedule.getStartTime()));
		    	}
				format = new SimpleDateFormat("hh:mm a");
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					schedule.setHearingTimeFrom(format.format(schedule.getStartTime()));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					schedule.setHearingTimeTo(format.format(schedule.getEndTime()));
				}
				
				Location location =  null;
				if(null != schedule.getLocationId()){
					 location = adminService.getLocation(schedule.getLocationId());
				}
				if(null != location){
					schedule.setLocationDescription(location.getAddress() + ", " +location.getCity() + ", " + location.getState());
				}else{
					schedule.setLocationDescription("");
				}
				
		    	if(schedule.getHearingMode().equalsIgnoreCase("1")) {
					schedule.setPhoneLocation(schedule.getPhoneNo());
					schedule.setHearingModeDescription("Telephone Call");
				} else if (schedule.getHearingMode().equalsIgnoreCase("2")) {
					schedule.setPhoneLocation(schedule.getLocationCity() + " - " + schedule.getConferenceDescription());
					schedule.setHearingModeDescription("Hearing");
				} else if (schedule.getHearingMode().equalsIgnoreCase("3")) {
					schedule.setPhoneLocation("");
					schedule.setHearingModeDescription("File Review");
				} else if (schedule.getHearingMode().equalsIgnoreCase("4")) {
					schedule.setPhoneLocation("");
					schedule.setHearingModeDescription("No Action");
				}
		    	if(schedule.getHearingDate() != null) {
		    		schedule.setScheduleTime(schedule.getHearingDate() + " at " + schedule.getHearingTimeFrom() + " - " + schedule.getHearingTimeTo());
		    	}
		    	scheduleList.add(schedule);
				//System.out.println(schedule);
			}
		} catch (Exception ex) {
			log.error("ScheduleDaoImpl::getScheduleList => Unable to fetch schedule: " + ex);
			throw new ApplicationException(messageUtil.message("schedule.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return scheduleList;
	}
	
	public void updateScheduleForABMotion(Long scheduleId, Boolean  isABMotion) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("update ScheduleEntity set isABMotion = :isABMotion where scheduleId = :scheduleId");
			query.setParameter("isABMotion", isABMotion);
			query.setParameter("scheduleId", scheduleId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (HibernateException e) {
			log.error("Error while update schedule for AB Motion", e);
			throw new ApplicationException("Error while update schedule for AB Motion", e);
		} finally {
			closeSession(newSession);
		}
	}
	
	public void updateMotionForBrief(Long motionId, String  isAccepted) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("update ABMotionEntity set isAccepted = :isAccepted where motionId = :motionId");
			query.setParameter("isAccepted", isAccepted);
			query.setParameter("motionId", motionId);
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (HibernateException e) {
			log.error("Error while update schedule for AB Motion", e);
			throw new ApplicationException("Error while update schedule for AB Motion", e);
		} finally {
			closeSession(newSession);
		}
	}
	
	public ScheduleEntity createOrUpdateSchedule(ScheduleEntity scheduleEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("ScheduleDaoImpl::createOrUpdateSchedule => ScheduleEntity data=" + scheduleEntity.toString());
			Date newDate = new Date();
			//scheduleEntity.setCreateDate(newDate);
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(scheduleEntity.getAction())) {
				scheduleEntity.setCreateDate(newDate);
				scheduleEntity.setLastUpdateDate(newDate);
				scheduleEntity.setUid(scheduleEntity.getClaimId()+""+newDate.getTime());
			} else {
				scheduleEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(scheduleEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("ScheduleDaoImpl::createOrUpdateSchedule => Unable to create/update Schedule: " + ex);
			throw new ApplicationException(messageUtil.message("crt.schedule.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return scheduleEntity;
	}

	@SuppressWarnings("unchecked")
	public ScheduleEntity findByScheduleId(String scheduleId) throws ApplicationException {
		ScheduleEntity scheduleEntity = null;
		Session newSession = null;
		try {
			log.info("ScheduleDaoImpl::getSchedule => scheduleId: " + scheduleId);
			newSession = getSession();
			newSession.beginTransaction();
			List<ScheduleEntity> scheduleList = (List<ScheduleEntity>) newSession.createCriteria(ScheduleEntity.class)
					.add(Restrictions.eq("scheduleId", new Long(scheduleId)))					
					.list();
			newSession.getTransaction().commit();
			if (scheduleList != null && scheduleList.size() > 0) {
				scheduleEntity = scheduleList.get(0);
			} else {
				throw new ApplicationException(messageUtil.message("crt.schedule.not.exist"));
			}
		} catch (Exception ex) {
			log.error("ScheduleDaoImpl::getSchedule => Unable to fetch Schedule: " + ex);
			throw new ApplicationException(messageUtil.message("crt.schedule.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return scheduleEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<HearingTypeEntity> getHearingTypes() throws ApplicationException {
		Session newSession = getSession();
		List<HearingTypeEntity> list = new ArrayList<HearingTypeEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from HearingTypeEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ScheduleDaoImpl::getHearingTypes => Unable to fetch hearingTypes ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}

	@Override
	public HearingTypeEntity getHearingTypeById(Long id) throws ApplicationException {
		Session newSession = getSession();
		HearingTypeEntity entity = new HearingTypeEntity();
		try {
			newSession.beginTransaction();
			entity = (HearingTypeEntity) newSession.get(HearingTypeEntity.class, id);
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ScheduleDaoImpl::getHearingTypeById => Unable to fetch hearingType ", e);
			throw new ApplicationException(messageUtil.message("Unable to fetch hearingType"));
		} finally {
			closeSession(newSession);
		}
		return entity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ScheduleSubTypeEntity> getScheduleSubTypes() throws ApplicationException {
		Session newSession = getSession();
		List<ScheduleSubTypeEntity> list = new ArrayList<ScheduleSubTypeEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from ScheduleSubTypeEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ScheduleDaoImpl::getScheduleSubTypes => Unable to fetch ScheduleSubTypes ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	
	@Override
	public ScheduleSubTypeEntity getScheduleSubTypeById(Long id) throws ApplicationException {
		Session newSession = getSession();
		ScheduleSubTypeEntity entity = new ScheduleSubTypeEntity();
		try {
			newSession.beginTransaction();
			entity = (ScheduleSubTypeEntity) newSession.get(ScheduleSubTypeEntity.class, id);
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ScheduleDaoImpl::getScheduleSubTypeById => Unable to fetch ScheduleSubType ", e);
			throw new ApplicationException(messageUtil.message("Unable to fetch ScheduleSubType"));
		} finally {
			closeSession(newSession);
		}
		return entity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean existingScheduleConflictDates(ScheduleEntity entity) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery("select s.SCHD_ID from TNC_CT_SCHD_MSTR s "
					+ "where s.LOC_ID = :locationId and  "
					+ "(s.STRT_TME = :startTime  or  s.STRT_TME between :startTime and :endTime "
					+ "or s.END_TME = :endTime  or  s.END_TME between :startTime and :endTime)")
					.setLong("locationId", entity.getLocationId())
					.setTimestamp("startTime", entity.getStartTime())
					.setTimestamp("endTime", entity.getEndTime());
			List<Object> resultList = query.list();
			newSession.getTransaction().commit();	
			if (resultList != null && resultList.size() > 0) {
				return true;
			}
		} catch (Exception e) {
			log.error("Cannot check existing schedules");
			throw new ApplicationException("Cannot check existing schedules - " + e.getMessage());
		} finally {
			closeSession(newSession);
		}
		return false;
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ScheduleHistoryEntity> getScheduleHistoryList(String scheduleId)
			throws ApplicationException {
		Session newSession = getSession();
		Long schdId = null;
		List<ScheduleHistoryEntity> list = new ArrayList<ScheduleHistoryEntity>();
		if (scheduleId.trim().length() > 0) {
			schdId = (Long.parseLong(scheduleId));
		}
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from ScheduleHistoryEntity S where S.scheduleId = :scheduleId");
			query.setParameter("scheduleId", schdId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("ScheduleDaoImpl::getScheduleHistoryList => Unable to fetch Schedule History List ", e);
			throw new ApplicationException(messageUtil.message("schedule.list.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}

	@Override
	public HashMap<String,Integer> checkAppealsAvailable(String claimId)
			throws ApplicationException {
		//List<AppealStatus> appealStatusList = null;
		Session newSession = null;
		HashMap<String,Integer> appealStatushm = new HashMap<String,Integer>();
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT STA_CDE FROM TNC_TC_DCSN_DTL_MSTR WHERE TC_DCSN_ID IN  ");

				sbQuery.append("(SELECT TC_DCSN_ID FROM TNC_TC_DCSN_MSTR WHERE CLM_ID = "+new Long(claimId)+")");
			
				
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<String> claimsObjects = (List<String>) query.list();
			newSession.getTransaction().commit();
			for (String object : claimsObjects) {
				
				
				if(!appealStatushm.containsKey(TnCompUtil.nullCheck(object).trim())){
					appealStatushm.put(TnCompUtil.nullCheck(object).trim(), 1);
				}else{
					appealStatushm.put(TnCompUtil.nullCheck(object).trim(),(appealStatushm.get(TnCompUtil.nullCheck(object).trim()))+1);
					
				
				
				}
			
				
				
				
			
			}
		
		} catch (Exception ex) {
			log.error("ScheduleDaoImpl::getScheduleList => Unable to fetch schedule: " + ex);
			throw new ApplicationException(messageUtil.message("schedule.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return appealStatushm;
	}
	
}