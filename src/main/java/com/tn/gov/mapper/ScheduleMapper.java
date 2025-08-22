package com.tn.gov.mapper;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.HearingTypeEntity;
import com.tn.gov.entity.ScheduleEntity;
import com.tn.gov.entity.ScheduleSubTypeEntity;
import com.tn.gov.model.HearingType;
import com.tn.gov.model.Schedule;
import com.tn.gov.model.ScheduleSubType;

public class ScheduleMapper {
	private static final Logger log = LogManager.getLogger(ScheduleMapper.class);

	public static Schedule scheduleMapper(ScheduleEntity scheduleEntity) {
		Schedule schedule = new Schedule();
		if (scheduleEntity == null) {
			return schedule;
		}
		schedule.setAction(scheduleEntity.getAction());
		schedule.setScheduleId(scheduleEntity.getScheduleId());
		schedule.setHearingTypeId(scheduleEntity.getHearingTypeId());
		schedule.setClaimId(scheduleEntity.getClaimId());

		schedule.setHearingMode(scheduleEntity.getHearingMode());
		schedule.setPhoneNo(scheduleEntity.getPhoneNo());

		schedule.setLocationId(scheduleEntity.getLocationId());
		schedule.setConferenceRoomId(scheduleEntity.getConferenceRoomId());
		schedule.setCreateBy(scheduleEntity.getCreateBy());
		schedule.setCreateDate(scheduleEntity.getCreateDate());
		schedule.setLastUpdateBy(scheduleEntity.getLastUpdateBy());
		schedule.setLastUpdateDate(scheduleEntity.getLastUpdateDate());
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		
        if(null != scheduleEntity.getStartTime()){
               schedule.setHearingDate(format.format(scheduleEntity.getStartTime()));
        }
        format = new SimpleDateFormat("hh:mm a");
        if(null != scheduleEntity.getStartTime()){
               schedule.setHearingTimeFrom(format.format(scheduleEntity.getStartTime()));
        }
        if(null != scheduleEntity.getEndTime()){
               schedule.setHearingTimeTo(format.format(scheduleEntity.getEndTime()));
        }

	
		schedule.setSchedulingNeeded(scheduleEntity.getSchedulingNeeded());
		schedule.setReminderDays(scheduleEntity.getReminderDays());
		schedule.setTimeZone(scheduleEntity.getTimeZone());
		schedule.setTrialCtAssignedJudge(scheduleEntity.getTrialCtAssignedJudge());
		schedule.setStatus(scheduleEntity.getStatus());
		schedule.setStatusCode(scheduleEntity.getStatusCode());
		if(null == scheduleEntity.getIsABMotion()){
			schedule.setIsABMotion(false);
		}else{
			schedule.setIsABMotion(scheduleEntity.getIsABMotion());
		}
		
		schedule.setScheduleSubTypeId(scheduleEntity.getScheduleSubTypeId());
		schedule.setScheduleSubTypeOther(scheduleEntity.getScheduleSubTypeOther());
		if(null != scheduleEntity.getScheduleSubTypeId()){
			schedule.setSelectedSchd(true);
			schedule.setScheduleSubTypeSelected(true);
		} 
			//ScheduleServiceImpl scheduleServiceImpl = new ScheduleServiceImpl();
			//try {
				//Long scheduleSubTypeIdNew = scheduleEntity.getScheduleSubTypeId();
				//ScheduleSubType scheduleSubType = scheduleServiceImpl.getScheduleSubTypeById(scheduleSubTypeIdNew);
				//if(null != scheduleEntity.getScheduleSubTypeId()) {
					//schedule.setSchedulesubTypeDescription(scheduleSubType.getScheduleSubTypeName());
				//}
			//} catch (ApplicationException e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
			//}
		if(null != scheduleEntity.getScheduleSubTypeOther()){
			schedule.setSelectedSchd(false);
			schedule.setScheduleSubTypeSelected(false);
			schedule.setSchedulesubTypeDescription(scheduleEntity.getScheduleSubTypeOther());
		}
		schedule.setUid(scheduleEntity.getUid());
		return schedule;
	}

	public static ScheduleEntity scheduleEntityMapper(Schedule schedule) {
		ScheduleEntity scheduleEntity = new ScheduleEntity();
		if (schedule == null) {
			return scheduleEntity;
		}
		scheduleEntity.setScheduleId(schedule.getScheduleId());
		scheduleEntity.setAction(schedule.getAction());

		scheduleEntity.setHearingTypeId(schedule.getHearingTypeId());
		scheduleEntity.setClaimId(schedule.getClaimId());
		if(null == schedule.getIsABMotion()){
			scheduleEntity.setIsABMotion(false);
		}else{
			
			scheduleEntity.setIsABMotion(schedule.getIsABMotion());
		}
	
		scheduleEntity.setHearingMode(schedule.getHearingMode());
		if(StringUtils.isNotEmpty(schedule.getHearingMode()) && !schedule.getHearingMode().equals("3")) {
			if(null != schedule.getHearingDate() && null != schedule.getHearingTimeFrom() && null != schedule.getHearingTimeTo()) {
				try {
					DateFormat format = new SimpleDateFormat("MM-dd-yyyy hh:mm a");
					scheduleEntity.setStartTime(new Timestamp((format.parse(schedule.getHearingDate() + " "
							+ schedule.getHearingTimeFrom())).getTime()));
					scheduleEntity.setEndTime((new Timestamp((format.parse(schedule.getHearingDate() + " "
							+ schedule.getHearingTimeTo())).getTime())));
				} catch (ParseException e) {
					log.error("ScheduleMapper::scheduleEntityMapper => Unable to parse date: " + e);
				}
			}
			scheduleEntity.setPhoneNo(schedule.getPhoneNo());
			scheduleEntity.setLocationId(schedule.getLocationId());
			
			scheduleEntity.setConferenceRoomId(schedule.getConferenceRoomId());
			
			scheduleEntity.setTimeZone(schedule.getTimeZone());
			
		}
		scheduleEntity.setReminderDays(schedule.getReminderDays());
		scheduleEntity.setCreateDate(schedule.getCreateDate());
		scheduleEntity.setLastUpdateDate(schedule.getLastUpdateDate());
		scheduleEntity.setCreateBy(schedule.getCreateBy());
		scheduleEntity.setLastUpdateBy(schedule.getLastUpdateBy());
		scheduleEntity.setSchedulingNeeded(schedule.getSchedulingNeeded());
		scheduleEntity.setTrialCtAssignedJudge(schedule.getTrialCtAssignedJudge());
		scheduleEntity.setStatus(schedule.getStatus());
		scheduleEntity.setScheduleSubTypeId(schedule.getScheduleSubTypeId());
		scheduleEntity.setScheduleSubTypeOther(schedule.getScheduleSubTypeOther());
		scheduleEntity.setStatusCode(schedule.getStatusCode());
		scheduleEntity.setUid(schedule.getUid());

		return scheduleEntity;
	}

	public static List<HearingType> mapHearingTypeEntities(List<HearingTypeEntity> entities) {
		List<HearingType> hearingTypes = new ArrayList<HearingType>();
		for (HearingTypeEntity entity : entities) {
			hearingTypes.add(mapHearingTypeEntity(entity));
		}
		return hearingTypes;
	}

	public static HearingType mapHearingTypeEntity(HearingTypeEntity entity) {
		HearingType hearingType = new HearingType();
		hearingType.setHearingTypeId(entity.getHearingTypeId());
		hearingType.setHearingTypeName(entity.getHearingTypeName());
		hearingType.setCreateBy(entity.getCreateBy());
		hearingType.setCreateDate(entity.getCreateDate());
		hearingType.setLastUpdateBy(entity.getLastUpdateBy());
		hearingType.setLastUpdateDate(entity.getLastUpdateDate());
		return hearingType;
	}
	
	public static List<ScheduleSubType> mapScheduleSubTypeEntities(List<ScheduleSubTypeEntity> entities) {
		List<ScheduleSubType> scheduleSubTypes = new ArrayList<ScheduleSubType>();
		for (ScheduleSubTypeEntity entity : entities) {
			scheduleSubTypes.add(mapScheduleSubTypeEntity(entity));
		}
		return scheduleSubTypes;
	}
	
	public static ScheduleSubType mapScheduleSubTypeEntity(ScheduleSubTypeEntity entity) {
		ScheduleSubType scheduleSubType = new ScheduleSubType();
		scheduleSubType.setScheduleSubTypeId(entity.getScheduleSubTypeId());
		scheduleSubType.setScheduleTypeId(entity.getScheduleTypeId());
		scheduleSubType.setScheduleSubTypeName(entity.getScheduleSubTypeName());
		scheduleSubType.setCreateBy(entity.getCreateBy());
		scheduleSubType.setCreateDate(entity.getCreateDate());
		scheduleSubType.setLastUpdateBy(entity.getLastUpdateBy());
		scheduleSubType.setLastUpdateDate(entity.getLastUpdateDate());
		return scheduleSubType;
	}
	
}
