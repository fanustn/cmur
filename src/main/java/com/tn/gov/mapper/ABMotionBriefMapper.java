package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.ABMotionBriefEntity;
//import com.tn.gov.entity.ABMotionEntity;
//import com.tn.gov.model.ABMotion;
import com.tn.gov.model.ABMotionBrief;

public class ABMotionBriefMapper {
	private static final Logger log = LogManager.getLogger(ABMotionBriefMapper.class);

	public static ABMotionBrief abMotionBriefMapper(ABMotionBriefEntity abMotionBriefEntity) {
		ABMotionBrief abMotionBrief = new ABMotionBrief();
		if (null == abMotionBriefEntity) {
			return abMotionBrief;
		}
		abMotionBrief.setBriefId(abMotionBriefEntity.getBriefId());
		abMotionBrief.setMotionId(abMotionBriefEntity.getMotionId());
		abMotionBrief.setAction(abMotionBriefEntity.getAction());
		abMotionBrief.setScheduleId(abMotionBriefEntity.getScheduleId());
		abMotionBrief.setClaimId(abMotionBriefEntity.getClaimId());
		abMotionBrief.setWcSubTypeId(abMotionBriefEntity.getWcSubTypeId());
		abMotionBrief.setWcTypeId(abMotionBriefEntity.getWcTypeId());
		abMotionBrief.setDocketNo(abMotionBriefEntity.getDocketNumber());
		abMotionBrief.setReceivedDate(abMotionBriefEntity.getMotionReceivedDate());
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		
        if(null != abMotionBriefEntity.getMotionReceivedDate()){
        	abMotionBrief.setReceivedDateStr(format.format(abMotionBriefEntity.getMotionReceivedDate()));
        }
		
        abMotionBrief.setBriefFromRole(abMotionBriefEntity.getMotionRequestReceivedFromRole());
        abMotionBrief.setBriefFromName(abMotionBriefEntity.getMotionRequestReceivedFrom());

	
		abMotionBrief.setCreateBy(abMotionBriefEntity.getCreateBy());
		abMotionBrief.setCreateDate(abMotionBriefEntity.getCreateDate());
		abMotionBrief.setLastUpdateBy(abMotionBriefEntity.getLastUpdateBy());
		abMotionBrief.setLastUpdateDate(abMotionBriefEntity.getLastUpdateDate());
		abMotionBrief.setFormTypeId(abMotionBriefEntity.getFormTypeId());
		
       
	
		return abMotionBrief;
	}
	public static List<ABMotionBrief> abMotionBriefListMapper(List<ABMotionBriefEntity> abMotionBriefEntities){
		List<ABMotionBrief> abMotionBriefs = new ArrayList<ABMotionBrief>();
		for(ABMotionBriefEntity abMotionBriefEntity: abMotionBriefEntities){
			abMotionBriefs.add(abMotionBriefMapper(abMotionBriefEntity));
		}
		return abMotionBriefs;
	}
	

	public static ABMotionBriefEntity abMotionBriefEntityMapper(ABMotionBrief abMotionBrief) {
		ABMotionBriefEntity abMotionBriefEntity = new ABMotionBriefEntity();
		if (null == abMotionBrief) {
			return abMotionBriefEntity;
		}
		abMotionBriefEntity.setBriefId(abMotionBrief.getBriefId());
		abMotionBriefEntity.setMotionId(abMotionBrief.getMotionId());
		abMotionBriefEntity.setScheduleId(abMotionBrief.getScheduleId());
		abMotionBriefEntity.setAction(abMotionBrief.getAction());
		abMotionBriefEntity.setClaimId(abMotionBrief.getClaimId());
		abMotionBriefEntity.setWcTypeId(abMotionBrief.getWcTypeId());
		abMotionBriefEntity.setDocketNumber(abMotionBrief.getDocketNo());
		abMotionBriefEntity.setWcSubTypeId(abMotionBrief.getWcSubTypeId());
		abMotionBriefEntity.setMotionRequestReceivedFrom(abMotionBrief.getBriefFromName());
		abMotionBriefEntity.setMotionRequestReceivedFromRole(abMotionBrief.getBriefFromRole());
		abMotionBriefEntity.setFormTypeId(abMotionBrief.getFormTypeId());
		abMotionBriefEntity.setMotionReceivedDate(abMotionBrief.getReceivedDate());
		
		abMotionBriefEntity.setCreateDate(abMotionBrief.getCreateDate());
		abMotionBriefEntity.setLastUpdateDate(abMotionBrief.getLastUpdateDate());
		abMotionBriefEntity.setCreateBy(abMotionBrief.getCreateBy());
		abMotionBriefEntity.setLastUpdateBy(abMotionBrief.getLastUpdateBy());

        SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy");
    

        try {

            Date dateOfInjury = formatter.parse(abMotionBrief.getDateOfInjuryStr());
            abMotionBriefEntity.setDateOfInjury(dateOfInjury);
        }catch(Exception e){
        	
        }
           
        abMotionBriefEntity.setRfaId(abMotionBrief.getRfaId());
        abMotionBriefEntity.setStateFileNo(abMotionBrief.getStateFileNumber());
        abMotionBriefEntity.setStateFileyr(abMotionBrief.getStateFileYear());
		return abMotionBriefEntity;
	}


	
}
