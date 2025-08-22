package com.tn.gov.mapper;

//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.ClaimEmployerEntity;
//import com.tn.gov.entity.ClaimInjuryDetailEntity;
import com.tn.gov.model.ClaimEmployer;
//import com.tn.gov.model.ClaimInjuryDetail;

public class ClaimEmployerMapper {

	
//	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static Logger log = LogManager.getLogger(ClaimEmployerMapper.class);
	
	public static List<ClaimEmployerEntity> mapClaimEmployers(List<ClaimEmployer> entities) {
		List<ClaimEmployerEntity> claimEmployerEntities = new ArrayList<ClaimEmployerEntity>();
		for (ClaimEmployer entity : entities) {
			claimEmployerEntities.add(claimEmployerEntityMapper(entity));
		}
		return claimEmployerEntities;
	}
	
	
	public static ClaimEmployer claimEmployerMapper(ClaimEmployerEntity claimEmployerEntity){
		ClaimEmployer claimEmployer = new ClaimEmployer();
    	if(null == claimEmployerEntity){
    		return claimEmployer;
    	}
    	
    	//claimEmployer.setClaimEmployerId(claimEmployerEntity.getClaimEmployerId());
    	/*claimEmployer.setClaimId(claimEmployerEntity.getClaimId());
    	claimEmployer.setStateFileNumber(claimEmployerEntity.getStateFileNumber());
    	claimEmployer.setStateFileYr(claimEmployerEntity.getStateFileYr());
    	claimEmployer.setRfaId(claimEmployerEntity.getRfaId());
    	claimEmployer.setEmployerId(claimEmployerEntity.getEmployerId());
    	claimEmployer.setCreateBy(claimEmployerEntity.getCreateBy());
    	claimEmployer.setLastUpdateBy(claimEmployerEntity.getLastUpdateBy());
    	claimEmployer.setCreateDate(claimEmployerEntity.getCreateDate());
    	claimEmployer.setLastUpdateDate(claimEmployerEntity.getLastUpdateDate());
    	claimEmployer.setDateOfInjury(claimEmployerEntity.getDateOfInjury());
    	*/
    	claimEmployer.setClaimId(claimEmployerEntity.getClaimId());
    	claimEmployer.setStateFileNumber(claimEmployerEntity.getStateFileNumber());
    	claimEmployer.setStateFileYr(claimEmployerEntity.getStateFileYr());
    	claimEmployer.setRfaId(claimEmployerEntity.getRfaId());
    	claimEmployer.setEmployerId(claimEmployerEntity.getEmployerId());
    	claimEmployer.setCreateBy(claimEmployerEntity.getCreateBy());
    	claimEmployer.setLastUpdateBy(claimEmployerEntity.getLastUpdateBy());
    	claimEmployer.setCreateBy(claimEmployerEntity.getCreateBy());
    	claimEmployer.setLastUpdateDate(claimEmployerEntity.getLastUpdateDate());
    	claimEmployer.setAttorneyId(claimEmployerEntity.getAttorneyId());
    	claimEmployer.setTpaId(claimEmployerEntity.getTpaId());
    	claimEmployer.setInsuranceId(claimEmployerEntity.getInsuranceId());
    	claimEmployer.setIsUpdated(claimEmployerEntity.getIsUpdated());
    	claimEmployer.setDateOfInjury(claimEmployerEntity.getDateOfInjury());
    	
    	
    	return claimEmployer;
	}
	
	public static List<ClaimEmployer> mapClaimEmployerEntities(List<ClaimEmployerEntity> entities) {
		List<ClaimEmployer> claimEmployers = new ArrayList<ClaimEmployer>();
		for (ClaimEmployerEntity entity : entities) {
			claimEmployers.add(claimEmployerMapper(entity));
		}
		return claimEmployers;
	}
	
	public static ClaimEmployerEntity claimEmployerEntityMapper(ClaimEmployer claimEmployer){
		ClaimEmployerEntity claimEmployerEntity = new ClaimEmployerEntity();
    	if(null == claimEmployer){
    		return claimEmployerEntity;
    	}
    	//claimEmployerEntity.setClaimEmployerId(claimEmployer.getClaimEmployerId());
    	claimEmployerEntity.setClaimId(claimEmployer.getClaimId());
    	claimEmployerEntity.setStateFileNumber(claimEmployer.getStateFileNumber());
    	claimEmployerEntity.setStateFileYr(claimEmployer.getStateFileYr());
    	claimEmployerEntity.setRfaId(claimEmployer.getRfaId());
    	claimEmployerEntity.setEmployerId(claimEmployer.getEmployerId());
    	claimEmployerEntity.setCreateBy(claimEmployer.getCreateBy());
    	claimEmployerEntity.setLastUpdateBy(claimEmployer.getLastUpdateBy());
    	claimEmployerEntity.setCreateDate(claimEmployer.getCreateDate());
    	claimEmployerEntity.setLastUpdateDate(claimEmployer.getLastUpdateDate());
    	claimEmployerEntity.setDateOfInjury(claimEmployer.getDateOfInjury());
    	
    	
    	claimEmployerEntity.setClaimId(claimEmployer.getClaimId());
    	claimEmployerEntity.setStateFileNumber(claimEmployer.getStateFileNumber());
    	claimEmployerEntity.setStateFileYr(claimEmployer.getStateFileYr());
    	claimEmployerEntity.setRfaId(claimEmployer.getRfaId());
    	claimEmployerEntity.setEmployerId(claimEmployer.getEmployerId());
    	claimEmployerEntity.setAttorneyId(claimEmployer.getAttorneyId());
    	claimEmployerEntity.setInsuranceId(claimEmployer.getInsuranceId());
    	claimEmployerEntity.setTpaId(claimEmployer.getTpaId());
    	claimEmployerEntity.setCreateBy(claimEmployer.getCreateBy());
    	claimEmployerEntity.setLastUpdateBy(claimEmployer.getLastUpdateBy());
    	claimEmployerEntity.setCreateBy(claimEmployer.getCreateBy());
    	claimEmployerEntity.setLastUpdateDate(claimEmployer.getLastUpdateDate());
    	claimEmployerEntity.setIsUpdated(claimEmployer.getIsUpdated());
    	claimEmployerEntity.setDateOfInjury(claimEmployer.getDateOfInjury());
    	//claimEmployerEntity.setclaim
    	
    	return claimEmployerEntity;
	}
}
