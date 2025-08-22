package com.tn.gov.mapper;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.OralArgumentHistoryEntity;
//import com.tn.gov.entity.ScheduleHistoryEntity;
import com.tn.gov.model.OralArgumentHistory;
//import com.tn.gov.model.ScheduleHistory;

public class OralArgumentHistoryMapper {
	private static final Logger log = LogManager.getLogger(OralArgumentHistoryMapper.class);

	public static OralArgumentHistory oralArgumentHistoryMapper(OralArgumentHistoryEntity oralArgumentHistoryEntity) {
		OralArgumentHistory oralArgumentHistory = new OralArgumentHistory();
		if (oralArgumentHistoryEntity == null) {
			return oralArgumentHistory;
		}
		oralArgumentHistory.setAction(oralArgumentHistoryEntity.getAction());
		oralArgumentHistory.setOralArgumentHistoryId(oralArgumentHistoryEntity.getOralArgumentHistoryId());
		oralArgumentHistory.setOralArgumentId(oralArgumentHistoryEntity.getOralArgumentId());
		
		oralArgumentHistory.setClaimId(oralArgumentHistoryEntity.getClaimId());

		oralArgumentHistory.setOralArgumentMode(oralArgumentHistoryEntity.getOralArgumentMode());
		oralArgumentHistory.setPhoneNo(oralArgumentHistoryEntity.getPhoneNo());
		oralArgumentHistory.setMotionId(oralArgumentHistoryEntity.getMotionId());
		oralArgumentHistory.setLocationId(oralArgumentHistoryEntity.getLocationId());
		oralArgumentHistory.setConferenceRoomId(oralArgumentHistoryEntity.getConferenceRoomId());
		oralArgumentHistory.setCreateBy(oralArgumentHistoryEntity.getCreateBy());
		oralArgumentHistory.setCreateDate(oralArgumentHistoryEntity.getCreateDate());
		oralArgumentHistory.setLastUpdateBy(oralArgumentHistoryEntity.getLastUpdateBy());
		oralArgumentHistory.setLastUpdateDate(oralArgumentHistoryEntity.getLastUpdateDate());
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
        if(null != oralArgumentHistoryEntity.getStartTime()){
        	oralArgumentHistory.setOralArgumentDate(format.format(oralArgumentHistoryEntity.getStartTime()));
        }
        format = new SimpleDateFormat("hh:mm a");
        if(null != oralArgumentHistoryEntity.getStartTime()){
        	oralArgumentHistory.setOralArgumentTimeFrom(format.format(oralArgumentHistoryEntity.getStartTime()));
        }

        oralArgumentHistory.setReminderDays(oralArgumentHistoryEntity.getReminderDays());
        oralArgumentHistory.setTimeZone(oralArgumentHistoryEntity.getTimeZone());

        oralArgumentHistory.setOralArgumentCreateDate(oralArgumentHistoryEntity.getOralArgumentCreateDate());
		
		if(oralArgumentHistoryEntity.getOralArgumentMode().equalsIgnoreCase("1")) {
			oralArgumentHistory.setOralArgumentModeDescription("Telephone Call");
		} else if (oralArgumentHistoryEntity.getOralArgumentMode().equalsIgnoreCase("3")) {
			oralArgumentHistory.setOralArgumentModeDescription("In Person");
		} else if (oralArgumentHistoryEntity.getOralArgumentMode().equalsIgnoreCase("2")) {
			oralArgumentHistory.setOralArgumentModeDescription("Video Conference");
		} 
		
		oralArgumentHistory.setStatusCode(oralArgumentHistoryEntity.getStatusCode());
		
		return oralArgumentHistory;
	}

	public static OralArgumentHistoryEntity oralArgumentHistoryEntityMapper(OralArgumentHistory oralArgumentHistory) {
		OralArgumentHistoryEntity oralArgumentHistoryEntity = new OralArgumentHistoryEntity();
		if (oralArgumentHistory == null) {
			return oralArgumentHistoryEntity;
		}
		oralArgumentHistoryEntity.setOralArgumentHistoryId(oralArgumentHistory.getOralArgumentHistoryId());
		oralArgumentHistoryEntity.setOralArgumentId(oralArgumentHistory.getOralArgumentId());
		oralArgumentHistoryEntity.setAction(oralArgumentHistory.getAction());


		oralArgumentHistoryEntity.setClaimId(oralArgumentHistory.getClaimId());
		if(null != oralArgumentHistory.getOralArgumentDate() && null != oralArgumentHistory.getOralArgumentTimeFrom() && null != oralArgumentHistory.getOralArgumentTimeTo()) {
            try {
                  DateFormat format = new SimpleDateFormat("MM-dd-yyyy hh:mm a");
                  oralArgumentHistoryEntity.setStartTime(new Timestamp((format.parse(oralArgumentHistory.getOralArgumentDate() + " "
                                + oralArgumentHistory.getOralArgumentTimeFrom())).getTime()));
                        } catch (ParseException e) {
                  log.error("ScheduleHistoryMapper::scheduleHistoryEntityMapper => Unable to parse date: " + e);
            }
     }

		oralArgumentHistoryEntity.setOralArgumentMode(oralArgumentHistory.getOralArgumentMode());
		oralArgumentHistoryEntity.setPhoneNo(oralArgumentHistory.getPhoneNo());
		oralArgumentHistoryEntity.setMotionId(oralArgumentHistory.getMotionId());
		oralArgumentHistoryEntity.setLocationId(oralArgumentHistory.getLocationId());
		oralArgumentHistoryEntity.setConferenceRoomId(oralArgumentHistory.getConferenceRoomId());
		oralArgumentHistoryEntity.setCreateDate(oralArgumentHistory.getCreateDate());
		oralArgumentHistoryEntity.setLastUpdateDate(oralArgumentHistory.getLastUpdateDate());
		oralArgumentHistoryEntity.setCreateBy(oralArgumentHistory.getCreateBy());
		oralArgumentHistoryEntity.setLastUpdateBy(oralArgumentHistory.getLastUpdateBy());

		oralArgumentHistoryEntity.setReminderDays(oralArgumentHistory.getReminderDays());
		oralArgumentHistoryEntity.setTimeZone(oralArgumentHistory.getTimeZone());

	
		oralArgumentHistoryEntity.setStatusCode(oralArgumentHistory.getStatusCode());
		return oralArgumentHistoryEntity;
	}

	public static List<OralArgumentHistory> mapOralArgumentHistoryEntities(List<OralArgumentHistoryEntity> entities) {
		List<OralArgumentHistory> oralArgumentHistoryList = new ArrayList<OralArgumentHistory>();
		for (OralArgumentHistoryEntity entity : entities) {
			oralArgumentHistoryList.add(oralArgumentHistoryMapper(entity));
		}
		return oralArgumentHistoryList;
	}

}
