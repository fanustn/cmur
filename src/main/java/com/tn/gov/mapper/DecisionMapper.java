package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.DecisionEntity;
import com.tn.gov.model.Decision;

public class DecisionMapper {
	private static final Logger log = LogManager.getLogger(DecisionMapper.class);
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	public static Decision decisionMapper(DecisionEntity decisionEntity) {
		Decision decision = new Decision();
		if (decisionEntity == null) {
			return decision;
		}
		
		decision.setDecisionId(decisionEntity.getDecisionId());
		decision.setScheduleId(decisionEntity.getScheduleId());
		decision.setClaimId(decisionEntity.getClaimId());
		decision.setDecisionTypeId(decisionEntity.getDecisionTypeId());
		if(decisionEntity.getDecisionDate()!=null){
			decision.setDecisionDate(format.format(decisionEntity.getDecisionDate()));
		}
		decision.setDecisionNote(decisionEntity.getDecisionNote());
		if(decisionEntity.getDecisionSaveDate()!=null){
			decision.setDecisionSaveDate(format.format(decisionEntity.getDecisionSaveDate()));
		}
		decision.setAcknowledgeNote(decisionEntity.getAcknowledgeNote());
		if(decisionEntity.getAcknowledgeDate()!=null){
			decision.setAcknowledgeDate(format.format(decisionEntity.getAcknowledgeDate()));
		}
		decision.setCreateBy(decisionEntity.getCreateBy());
		decision.setCreateDate(decisionEntity.getCreateDate());
		decision.setLastUpdateBy(decisionEntity.getLastUpdateBy());
		decision.setLastUpdateDate(decisionEntity.getLastUpdateDate());
		decision.setAction(decisionEntity.getAction());
		return decision;
	}

	public static DecisionEntity decisionEntityMapper(Decision decision) {
		DecisionEntity decisionEntity = new DecisionEntity();
		if (decision == null) {
			return decisionEntity;
		}
		decisionEntity.setDecisionId(decision.getDecisionId());
		decisionEntity.setScheduleId(decision.getScheduleId());
		decisionEntity.setClaimId(decision.getClaimId());
		decisionEntity.setDecisionTypeId(decision.getDecisionTypeId());
		try {
			if(decision.getDecisionDate()!=null){
			decisionEntity.setDecisionDate(format.parse(decision.getDecisionDate()));
			}
			if(decision.getDecisionSaveDate()!=null){
				decisionEntity.setDecisionSaveDate(format.parse(decision.getDecisionSaveDate()));
			}
			if(decision.getAcknowledgeDate()!=null){
				decisionEntity.setAcknowledgeDate(format.parse(decision.getAcknowledgeDate()));
			}
		} catch (ParseException e) {
			log.error("DecisionMapper::decisionEntityMapper => Unable to parse date: "+e);
		}
		
		decisionEntity.setDecisionNote(decision.getDecisionNote());
		decisionEntity.setAcknowledgeNote(decision.getAcknowledgeNote());
		decisionEntity.setCreateDate(decision.getCreateDate());
		decisionEntity.setLastUpdateDate(decision.getLastUpdateDate());
		decisionEntity.setCreateBy(decision.getCreateBy());
		decisionEntity.setLastUpdateBy(decision.getLastUpdateBy());
		decisionEntity.setAction(decision.getAction());
		return decisionEntity;
	}

}
