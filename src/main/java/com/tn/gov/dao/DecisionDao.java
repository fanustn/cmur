package com.tn.gov.dao;

import java.util.List;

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

public interface DecisionDao {
	DecisionEntity findByDecisionId(Long decisionId) throws ApplicationException;	
	DecisionEntity createOrUpdateDecision(DecisionEntity decisionEntity) throws ApplicationException;
	DecisionDetailEntity createOrUpdateDecisionDetail(DecisionDetailEntity decisionDetailEntity) throws ApplicationException;
	List<DecisionTypeEntity> getDecisionTypes(String courtType) throws ApplicationException;
	DecisionEntity findByScheduleId(Long scheduleId) throws ApplicationException;
	List<DecisionDetailEntity> getDecisionDetailEntityList(Long decisionId) throws ApplicationException;
	List<DecisionDetailHistoryEntity> getDecisionDetailHistoryList(String decisionDetailId) throws ApplicationException;
	List<DecisionHistoryEntity> getDecisionHistoryList(String decisionId)
			throws ApplicationException;
	ABMotionEntity createOrUpdateABMotion(ABMotionEntity abMoionEntity) throws ApplicationException;
	ABMotionBriefEntity createOrUpdateABMotionBrief(ABMotionBriefEntity abMotionBriefEntity) throws ApplicationException;
	List<ABMotionEntity> getMotions(Long claimId, Long scheduleId) throws ApplicationException;
	 List<ABMotionBriefEntity> getMotionBriefs(Long claimId, Long scheduleId, Long motionId) throws ApplicationException;
	 List<OralArgument> getOralArguments(Long claimId, Long motionId) throws ApplicationException;
	OralArgumentEntity createOrUpdateOralArgument(OralArgumentEntity oralArgument) throws ApplicationException;
	List<OralArgumentHistoryEntity> getOralArgumentHistoryList(Long oralArgmentId)
			throws ApplicationException;
	List<DocketInfo> getAllDockets(String oralArgumentdate)
			throws ApplicationException;
	List<OralArgument> getAllOralArguments(String oralArgumentdate) throws ApplicationException;
	List<DecisionTypeEntity> getDecisionTypesABSC(String[] courtType) throws ApplicationException;

}
