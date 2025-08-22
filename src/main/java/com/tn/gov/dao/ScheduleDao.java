package com.tn.gov.dao;

import java.util.HashMap;
import java.util.List;

import com.tn.gov.entity.HearingTypeEntity;
import com.tn.gov.entity.ScheduleEntity;
import com.tn.gov.entity.ScheduleHistoryEntity;
import com.tn.gov.entity.ScheduleSubTypeEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.AppealStatus;
import com.tn.gov.model.Schedule;

public interface ScheduleDao {
	List<Schedule> getScheduleList(String userId, String type,String claimId) throws ApplicationException;
	ScheduleEntity findByScheduleId(String scheduleId) throws ApplicationException;	
	ScheduleEntity createOrUpdateSchedule(ScheduleEntity scheduleEntity) throws ApplicationException;
	List<HearingTypeEntity> getHearingTypes() throws ApplicationException;
	HearingTypeEntity getHearingTypeById(Long id) throws ApplicationException;
	boolean existingScheduleConflictDates(ScheduleEntity entity) throws ApplicationException;
	List<ScheduleHistoryEntity> getScheduleHistoryList(String scheduleId) throws ApplicationException;
	List<ScheduleSubTypeEntity> getScheduleSubTypes() throws ApplicationException;
	ScheduleSubTypeEntity getScheduleSubTypeById(Long id) throws ApplicationException;
	HashMap<String,Integer> checkAppealsAvailable(String claimId)
			throws ApplicationException;
	void updateScheduleForABMotion(Long scheduleId, Boolean  isABMotion) throws ApplicationException;
	void updateMotionForBrief(Long motionId, String  isAccepted) throws ApplicationException;
}
