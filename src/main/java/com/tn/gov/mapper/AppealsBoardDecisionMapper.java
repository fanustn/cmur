package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.AppealsBoardDecisionEntity;
import com.tn.gov.model.AppealsBoardDecision;

public class AppealsBoardDecisionMapper {
	
	private static final Logger log = LogManager.getLogger(AppealsBoardDecisionMapper.class);
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	public static AppealsBoardDecision appealsBoardDecisionMapper(AppealsBoardDecisionEntity decisionEntity) {
		AppealsBoardDecision decision = new AppealsBoardDecision();
		if (decisionEntity == null) {
			return decision;
		}
		
		decision.setAppealsBoardDecisionId(decisionEntity.getAppealsBoardDecisionId());
		decision.setTrialCourtDecisionDetailId(decisionEntity.getTrialCourtDecisionDetailId());
		if(decisionEntity.getReviewDueDate()!=null){
			decision.setReviewDueDate(format.format(decisionEntity.getReviewDueDate()));
		}
		if(decisionEntity.getDecisionDate()!=null){
			decision.setDecisionDate(format.format(decisionEntity.getDecisionDate()));
		}
		if(decisionEntity.getDecisionSubmittedDate()!=null){
			decision.setDecisionSubmittedDate(format.format(decisionEntity.getDecisionSubmittedDate()));
		}
		decision.setDecisionTypeId(decisionEntity.getDecisionTypeId());
		decision.setDecisionNote(decisionEntity.getDecisionNote());
		decision.setSupplementalDecisionInfoId(decisionEntity.getSupplementalDecisionInfoId());
		
		decision.setCreateBy(decisionEntity.getCreateBy());
		decision.setCreateDate(decisionEntity.getCreateDate());
		decision.setLastUpdateBy(decisionEntity.getLastUpdateBy());
		decision.setLastUpdateDate(decisionEntity.getLastUpdateDate());
		decision.setAction(decisionEntity.getAction());
		decision.setStatus(decisionEntity.getStatus());
		decision.setStatusCode(decisionEntity.getStatusCode());
		return decision;
	}

	public static AppealsBoardDecisionEntity appealsBoardDecisionEntityMapper(AppealsBoardDecision decision) {
		AppealsBoardDecisionEntity decisionEntity = new AppealsBoardDecisionEntity();
		if (decision == null) {
			return decisionEntity;
		}
		decisionEntity.setAppealsBoardDecisionId(decision.getAppealsBoardDecisionId());
		decisionEntity.setTrialCourtDecisionDetailId(decision.getTrialCourtDecisionDetailId());
		try {
			if(decision.getReviewDueDate()!=null){
			decisionEntity.setReviewDueDate(format.parse(decision.getReviewDueDate()));
			}

			if(decision.getDecisionDate()!=null){
				decisionEntity.setDecisionDate(format.parse(decision.getDecisionDate()));
			}
			if(decision.getDecisionSubmittedDate()!=null){
				decisionEntity.setDecisionSubmittedDate(format.parse(decision.getDecisionSubmittedDate()));
			}
		} catch (ParseException e) {
			log.error("AppealCourtDecisionMapper::decisionEntityMapper => Unable to parse date: "+e);
		}
		decisionEntity.setDecisionTypeId(decision.getDecisionTypeId());
		decisionEntity.setDecisionNote(decision.getDecisionNote());
		decisionEntity.setSupplementalDecisionInfoId(decision.getSupplementalDecisionInfoId());
		
		
		decisionEntity.setCreateDate(decision.getCreateDate());
		decisionEntity.setLastUpdateDate(decision.getLastUpdateDate());
		decisionEntity.setCreateBy(decision.getCreateBy());
		decisionEntity.setLastUpdateBy(decision.getLastUpdateBy());
		decisionEntity.setAction(decision.getAction());
		decisionEntity.setStatus(decision.getStatus());
		decisionEntity.setStatusCode(decision.getStatusCode());
		return decisionEntity;
	}

}
