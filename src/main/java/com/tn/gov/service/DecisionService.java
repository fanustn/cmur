package com.tn.gov.service;

import java.util.List;

import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ABMotion;
import com.tn.gov.model.ABMotionBrief;
import com.tn.gov.model.Decision;
import com.tn.gov.model.DecisionDetail;
import com.tn.gov.model.DecisionDetailHistory;
import com.tn.gov.model.DecisionHistory;
import com.tn.gov.model.DecisionType;
import com.tn.gov.model.DocketInfo;
import com.tn.gov.model.OralArgument;
import com.tn.gov.model.OralArgumentHistory;
import com.tn.gov.model.Schedule;


public interface DecisionService {
	
	Decision getDecision(Long scheduleId, String action) throws ApplicationException;	
	Schedule createOrUpdateDecision(Schedule schedule) throws ApplicationException;
	Schedule createOrUpdateDecisionDetail(Schedule schedule) throws ApplicationException;
	List<Decision> getDecisionList(String userId, String string);
	List<DecisionType> getDecisionTypes(String courtType) throws ApplicationException;
	DecisionDetail getDecisionDetail(String decisionDetailId,
			String action, Long decisionId) throws ApplicationException;
	List<DecisionDetail> getDecisionDetailList(Long decisionId) throws ApplicationException;
	Schedule createOrUpdateDecisionDetailList(Schedule schedule) throws ApplicationException;
	List<DecisionDetailHistory> getDecisionDetailHistoryList(String decisionDetailId) throws ApplicationException;
	List<DecisionHistory> getDecisionHistoryList(String decisionId) throws ApplicationException;
	Schedule generateABJudgeOpinion(Schedule schedule) throws ApplicationException;
	ABMotion  getABMotion(Long scheduleId, String action, Long claimId) throws ApplicationException;
	ABMotionBrief  getABMotionBrief(Long scheduleId, String action, Long claimId,  Long motionId) throws ApplicationException;
	OralArgument  getOralArgument(Long scheduleId, String action, Long claimId,  Long motionId) throws ApplicationException;
	ABMotion createOrUpdateABMotion(ABMotion abMotion) throws ApplicationException;
	List<ABMotion> getMotions(Long claimId, Long scheduleId) throws ApplicationException;
	List<ABMotionBrief> getMotionBriefs(Long claimId, Long scheduleId, Long motionId) throws ApplicationException;
	List<OralArgument> getOralArguments(Long claimId, Long motionId) throws ApplicationException;
	ABMotionBrief createOrUpdateABMotionBrief(ABMotionBrief abMotionBrief) throws ApplicationException;
	OralArgument createOrUpdateArgument(OralArgument oralArgument) throws ApplicationException;
	List<OralArgumentHistory> getOralArgumentHistoryList(
			Long oralArgmentId) throws ApplicationException;
	List<DocketInfo> getAllDockets(String oralArgumentdate)
			throws ApplicationException;
	List<OralArgument> getAllOralArguments(String oralArgumentdate) throws ApplicationException;
	List<DecisionType> getDecisionTypesABSC(String[] courtType) throws ApplicationException;
	
}
