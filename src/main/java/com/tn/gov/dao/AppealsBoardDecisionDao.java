package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.AppealsBoardDecisionEntity;
import com.tn.gov.entity.AppealsBoardDecisionHistoryEntity;
import com.tn.gov.entity.AppealsBoardOpinionEntity;
import com.tn.gov.entity.SupplementalDecisionInfoEntity;
import com.tn.gov.exception.ApplicationException;

public interface AppealsBoardDecisionDao {
	AppealsBoardDecisionEntity findByAppealsBoardDecisionId(Long decisionId) throws ApplicationException;	
	AppealsBoardDecisionEntity createOrUpdateAppealsBoardDecision(AppealsBoardDecisionEntity decisionEntity) throws ApplicationException;
	AppealsBoardDecisionEntity findAppealsBoardDecisionByDecisionDetailId(
			Long trialCourtDecisionDetailId) throws ApplicationException;
	List<SupplementalDecisionInfoEntity> getSupplementalDecisionInfoList() throws ApplicationException;
	List<AppealsBoardDecisionHistoryEntity> getAppealsBoardDecisionHistoryList(String appealsBoardDecisionId) throws ApplicationException;
	/*AppealsBoardOpinionEntity findByAppealsBoardOpinionId(Long appealsBoardOpinionId)
			throws ApplicationException;*/
	AppealsBoardOpinionEntity findAppealsBoardOpinionByDecisionId(Long trialCourtDecisionId, String judge)
			throws ApplicationException;
	AppealsBoardOpinionEntity createOrUpdateAppealsBoardOpinion(AppealsBoardOpinionEntity opinionEntity)
			throws ApplicationException ;
	List<AppealsBoardOpinionEntity> getAppealsBoardOpinionList(String trialCourtDecisionId)
			throws ApplicationException;
}
