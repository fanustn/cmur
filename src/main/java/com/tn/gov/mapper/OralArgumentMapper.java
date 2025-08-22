package com.tn.gov.mapper;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
//import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
//import com.tn.gov.entity.ABMotionBriefEntity;
//import com.tn.gov.entity.HearingTypeEntity;
import com.tn.gov.entity.OralArgumentEntity;
//import com.tn.gov.entity.ScheduleEntity;
//import com.tn.gov.entity.ScheduleSubTypeEntity;
//import com.tn.gov.model.ABMotionBrief;
//import com.tn.gov.model.HearingType;
import com.tn.gov.model.OralArgument;
//import com.tn.gov.model.Schedule;
//import com.tn.gov.model.ScheduleSubType;

public class OralArgumentMapper {
	private static final Logger log = LogManager.getLogger(OralArgumentMapper.class);

	public static OralArgument oralArgumentMapper(OralArgumentEntity oralArgumentEntity) {
		OralArgument oralArgument = new OralArgument();
		if (null == oralArgumentEntity) {
			return oralArgument;
		}
		oralArgument.setAction(oralArgumentEntity.getAction());
		oralArgument.setOralArgumentId(oralArgumentEntity.getOralArgumentId());
		oralArgument.setMotionId(oralArgumentEntity.getMotionId());
		
		oralArgument.setClaimId(oralArgumentEntity.getClaimId());

		oralArgument.setOralArgumentMode(oralArgumentEntity.getOralArgumentMode());
		oralArgument.setOralArgumentInfo(oralArgumentEntity.getOralArgumentInfo());
		oralArgument.setPhoneNo(oralArgumentEntity.getPhoneNo());

		oralArgument.setLocationId(oralArgumentEntity.getLocationId());
		oralArgument.setConferenceRoomId(oralArgumentEntity.getConferenceRoomId());
		oralArgument.setCreateBy(oralArgumentEntity.getCreateBy());
		oralArgument.setCreateDate(oralArgumentEntity.getCreateDate());
		oralArgument.setLastUpdateBy(oralArgumentEntity.getLastUpdateBy());
		oralArgument.setLastUpdateDate(oralArgumentEntity.getLastUpdateDate());
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		
        if(null != oralArgumentEntity.getStartTime()){
        	oralArgument.setOralArgumentDate(format.format(oralArgumentEntity.getStartTime()));
        }
        format = new SimpleDateFormat("hh:mm a");
        if(null != oralArgumentEntity.getStartTime()){
        	oralArgument.setOralArgumentTimeFrom(format.format(oralArgumentEntity.getStartTime()));
        }
       


        oralArgument.setReminderDays(oralArgumentEntity.getReminderDays());
        oralArgument.setTimeZone(oralArgumentEntity.getTimeZone());

   
        oralArgument.setStatusCode(oralArgumentEntity.getStatusCode());
     
			
		
		return oralArgument;
	}

	public static OralArgumentEntity oralArgumentEntityMapper(OralArgument oralArgument) {
		OralArgumentEntity oralArgumentEntity = new OralArgumentEntity();
		if (null == oralArgument) {
			return oralArgumentEntity;
		}
		oralArgumentEntity.setOralArgumentId(oralArgument.getOralArgumentId());
		oralArgumentEntity.setMotionId(oralArgument.getMotionId());
		oralArgumentEntity.setAction(oralArgument.getAction());

		
		oralArgumentEntity.setClaimId(oralArgument.getClaimId());
		
		oralArgumentEntity.setOralArgumentMode(oralArgument.getOralArgumentMode());
		
			if(null != oralArgument.getOralArgumentDate() && null != oralArgument.getOralArgumentTimeFrom()) {
				try {
					DateFormat format = new SimpleDateFormat("MM-dd-yyyy hh:mm a");
					oralArgumentEntity.setStartTime(new Timestamp((format.parse(oralArgument.getOralArgumentDate() + " "
							+ oralArgument.getOralArgumentTimeFrom())).getTime()));
					
				} catch (ParseException e) {
					log.error("OralArgumentMapper::oralArgumentEntityMapper => Unable to parse date: " + e);
				}
			
			oralArgumentEntity.setPhoneNo(oralArgument.getPhoneNo());
			oralArgumentEntity.setLocationId(oralArgument.getLocationId());
			
			oralArgumentEntity.setConferenceRoomId(oralArgument.getConferenceRoomId());
			oralArgumentEntity.setReminderDays(oralArgument.getReminderDays());
			oralArgumentEntity.setTimeZone(oralArgument.getTimeZone());
			
		}
		oralArgumentEntity.setCreateDate(oralArgument.getCreateDate());
		oralArgumentEntity.setLastUpdateDate(oralArgument.getLastUpdateDate());
		oralArgumentEntity.setCreateBy(oralArgument.getCreateBy());
		oralArgumentEntity.setLastUpdateBy(oralArgument.getLastUpdateBy());

		
		oralArgumentEntity.setStatusCode(oralArgument.getStatusCode());
		
		return oralArgumentEntity;
	}
	
	public static List<OralArgument> oralArgumentListMapper(List<OralArgumentEntity> oralArgumentEntities){
		List<OralArgument> oralArguments = new ArrayList<OralArgument>();
		for(OralArgumentEntity oralArgumentEntity: oralArgumentEntities){
			oralArguments.add(oralArgumentMapper(oralArgumentEntity));
		}
		return oralArguments;
	}
	

	
	
}
