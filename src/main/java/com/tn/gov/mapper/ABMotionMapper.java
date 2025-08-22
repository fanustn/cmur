package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.ABMotionEntity;
import com.tn.gov.model.ABMotion;

public class ABMotionMapper {
	private static final Logger log = LogManager.getLogger(ABMotionMapper.class);

	public static ABMotion abMotionMapper(ABMotionEntity abMotionEntity) {
		ABMotion abMotion = new ABMotion();
		if (null == abMotionEntity) {
			return abMotion;
		}
		abMotion.setMotionId(abMotionEntity.getMotionId());
		abMotion.setAction(abMotionEntity.getAction());
		abMotion.setScheduleId(abMotionEntity.getScheduleId());
		abMotion.setClaimId(abMotionEntity.getClaimId());
		abMotion.setWcSubTypeId(abMotionEntity.getWcSubTypeId());
		abMotion.setWcTypeId(abMotionEntity.getWcTypeId());
		abMotion.setDocketNo(abMotionEntity.getDocketNumber());
		abMotion.setReceivedDate(abMotionEntity.getMotionReceivedDate());
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		
        if(null != abMotionEntity.getMotionReceivedDate()){
        	abMotion.setReceivedDateStr(format.format(abMotionEntity.getMotionReceivedDate()));
        }
		
		abMotion.setMotionFromRole(abMotionEntity.getMotionRequestReceivedFromRole());
		abMotion.setMotionFromName(abMotionEntity.getMotionRequestReceivedFrom());

		abMotion.setRfaId(abMotionEntity.getRfaId());
		abMotion.setStateFileNumber(abMotionEntity.getStateFileNo());
		abMotion.setStateFileYear(abMotionEntity.getStateFileyr());
		abMotion.setDateOfInjury(abMotionEntity.getDateOfInjury());
		 if(null != abMotionEntity.getDateOfInjury()){
	        	abMotion.setDateOfInjuryStr(format.format(abMotionEntity.getDateOfInjury()));
	        }
			
		abMotion.setCreateBy(abMotionEntity.getCreateBy());
		abMotion.setCreateDate(abMotionEntity.getCreateDate());
		abMotion.setLastUpdateBy(abMotionEntity.getLastUpdateBy());
		abMotion.setLastUpdateDate(abMotionEntity.getLastUpdateDate());
		abMotion.setFormTypeId(abMotionEntity.getFormTypeId());
		
		/*if(null == abMotionEntity.getIsAccepted()){
			abMotion.setIsAccepted("0");
		}else{*/
			abMotion.setIsAccepted(abMotionEntity.getIsAccepted());
		/*}*/
	
		return abMotion;
	}
	public static List<ABMotion> abMotionListMapper(List<ABMotionEntity> abMotionEntities){
		List<ABMotion> abMotions = new ArrayList<ABMotion>();
		for(ABMotionEntity abMotionEntity: abMotionEntities){
			abMotions.add(abMotionMapper(abMotionEntity));
		}
		return abMotions;
	}
	

	public static ABMotionEntity abMotionEntityMapper(ABMotion abMotion) {
		ABMotionEntity abMotionEntity = new ABMotionEntity();
		if (null == abMotion) {
			return abMotionEntity;
		}
		abMotionEntity.setMotionId(abMotion.getMotionId());
		abMotionEntity.setScheduleId(abMotion.getScheduleId());
		abMotionEntity.setAction(abMotion.getAction());
		abMotionEntity.setClaimId(abMotion.getClaimId());
		abMotionEntity.setWcTypeId(abMotion.getWcTypeId());
		abMotionEntity.setDocketNumber(abMotion.getDocketNo());
		abMotionEntity.setWcSubTypeId(abMotion.getWcSubTypeId());
		abMotionEntity.setMotionRequestReceivedFrom(abMotion.getMotionFromName());
		abMotionEntity.setMotionRequestReceivedFromRole(abMotion.getMotionFromRole());
		abMotionEntity.setFormTypeId(abMotion.getFormTypeId());
		abMotionEntity.setMotionReceivedDate(abMotion.getReceivedDate());
		
		abMotionEntity.setCreateDate(abMotion.getCreateDate());
		abMotionEntity.setLastUpdateDate(abMotion.getLastUpdateDate());
		abMotionEntity.setCreateBy(abMotion.getCreateBy());
		abMotionEntity.setLastUpdateBy(abMotion.getLastUpdateBy());
		/*if(null == abMotion.getIsAccepted()){
			abMotionEntity.setIsAccepted("0");
		}else{
			*/
			abMotionEntity.setIsAccepted(abMotion.getIsAccepted());
		/*}*/
        SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy");
    

        try {

            Date dateOfInjury = formatter.parse(abMotion.getDateOfInjuryStr());
            abMotionEntity.setDateOfInjury(dateOfInjury);
        }catch(Exception e){
        	
        }
           
            abMotionEntity.setRfaId(abMotion.getRfaId());
            abMotionEntity.setStateFileNo(abMotion.getStateFileNumber());
            abMotionEntity.setStateFileyr(abMotion.getStateFileYear());
		return abMotionEntity;
	}


	
}
