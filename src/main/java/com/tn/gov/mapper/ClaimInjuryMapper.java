package com.tn.gov.mapper;

//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.ClaimInjuryEntity;
import com.tn.gov.model.ClaimInjury;



public class ClaimInjuryMapper {

//	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static Logger log = LogManager.getLogger(ClaimInjuryMapper.class);
	
	public static ClaimInjury claimInjuryMapper(ClaimInjuryEntity claimInjuryEntity){
		ClaimInjury claimInjury = new ClaimInjury();
    	if(null == claimInjuryEntity){
    		return claimInjury;
    	}
    	
    	claimInjury.setClaimInjuryId(claimInjuryEntity.getClaimInjuryId());
    	claimInjury.setClaimId(claimInjuryEntity.getClaimId());
    	claimInjury.setStateFileNumber(claimInjuryEntity.getStateFileNumber());
    	claimInjury.setStateFileYr(claimInjuryEntity.getStateFileYr());
    	claimInjury.setRfaId(claimInjuryEntity.getRfaId());
    	claimInjury.setCreateBy(claimInjuryEntity.getCreateBy());
    	claimInjury.setLastUpdateBy(claimInjuryEntity.getLastUpdateBy());
    	claimInjury.setCreateDate(claimInjuryEntity.getCreateDate());
    	claimInjury.setLastUpdateDate(claimInjuryEntity.getLastUpdateDate());
    	
    	return claimInjury;
	}
	
	public static List<ClaimInjury> mapClaimInjuryEntities(List<ClaimInjuryEntity> entities) {
		List<ClaimInjury> claimInjuries = new ArrayList<ClaimInjury>();
		for (ClaimInjuryEntity entity : entities) {
			claimInjuries.add(claimInjuryMapper(entity));
		}
		return claimInjuries;
	}
	
	public static ClaimInjuryEntity claimInjuryEntityMapper(ClaimInjury claimInjury){
		ClaimInjuryEntity claimInjuryEntity = new ClaimInjuryEntity();
    	if(null == claimInjury){
    		return claimInjuryEntity;
    	}
    	claimInjuryEntity.setClaimInjuryId(claimInjury.getClaimInjuryId());
    	claimInjuryEntity.setClaimId(claimInjury.getClaimId());
    	claimInjuryEntity.setStateFileNumber(claimInjury.getStateFileNumber());
    	claimInjuryEntity.setStateFileYr(claimInjury.getStateFileYr());
    	claimInjuryEntity.setRfaId(claimInjury.getRfaId());
    	claimInjuryEntity.setCreateBy(claimInjury.getCreateBy());
    	claimInjuryEntity.setLastUpdateBy(claimInjury.getLastUpdateBy());
    	claimInjuryEntity.setCreateDate(claimInjury.getCreateDate());
    	claimInjuryEntity.setLastUpdateDate(claimInjury.getLastUpdateDate());
    	
    	return claimInjuryEntity;
	}
}
