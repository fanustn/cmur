package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
//import com.tn.gov.entity.DecisionDetailHistoryEntity;
import com.tn.gov.entity.DecisionHistoryEntity;
//import com.tn.gov.model.DecisionDetailHistory;
import com.tn.gov.model.DecisionHistory;

public class DecisionHistoryMapper {
	private static final Logger log = LogManager.getLogger(DecisionHistoryMapper.class);
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	public static DecisionHistory decisionHistoryMapper(DecisionHistoryEntity decisionHistoryEntity) {
		DecisionHistory decisionHistory = new DecisionHistory();
		if (decisionHistoryEntity == null) {
			return decisionHistory;
		}
		
		decisionHistory.setDecisionHistoryId(decisionHistoryEntity.getDecisionHistoryId());		
		decisionHistory.setDecisionId(decisionHistoryEntity.getDecisionId());
		decisionHistory.setScheduleId(decisionHistoryEntity.getScheduleId());
		decisionHistory.setClaimId(decisionHistoryEntity.getClaimId());
		decisionHistory.setDecisionTypeId(decisionHistoryEntity.getDecisionTypeId());
		if(decisionHistoryEntity.getDecisionDate()!=null){
			decisionHistory.setDecisionDate(format.format(decisionHistoryEntity.getDecisionDate()));
		}
		decisionHistory.setDecisionNote(decisionHistoryEntity.getDecisionNote());
		if(decisionHistoryEntity.getDecisionSaveDate()!=null){
			decisionHistory.setDecisionSaveDate(format.format(decisionHistoryEntity.getDecisionSaveDate()));
		}
		decisionHistory.setAcknowledgeNote(decisionHistoryEntity.getAcknowledgeNote());
		if(decisionHistoryEntity.getAcknowledgeDate()!=null){
			decisionHistory.setAcknowledgeDate(format.format(decisionHistoryEntity.getAcknowledgeDate()));
		}
		
		decisionHistory.setCreateBy(decisionHistoryEntity.getCreateBy());
		decisionHistory.setCreateDate(decisionHistoryEntity.getCreateDate());
		decisionHistory.setLastUpdateBy(decisionHistoryEntity.getLastUpdateBy());
		decisionHistory.setLastUpdateDate(decisionHistoryEntity.getLastUpdateDate());
		decisionHistory.setAction(decisionHistoryEntity.getAction());
		return decisionHistory;
	}

	public static DecisionHistoryEntity decisionHistoryEntityMapper(DecisionHistory decisionHistory) {
		DecisionHistoryEntity decisionHistoryEntity = new DecisionHistoryEntity();
		if (decisionHistory == null) {
			return decisionHistoryEntity;
		}
		decisionHistoryEntity.setDecisionHistoryId(decisionHistory.getDecisionHistoryId());
		decisionHistoryEntity.setDecisionId(decisionHistory.getDecisionId());
		decisionHistoryEntity.setScheduleId(decisionHistory.getScheduleId());
		decisionHistoryEntity.setClaimId(decisionHistory.getClaimId());
		decisionHistoryEntity.setDecisionTypeId(decisionHistory.getDecisionTypeId());
		try {
			if(decisionHistory.getDecisionDate()!=null){
			decisionHistoryEntity.setDecisionDate(format.parse(decisionHistory.getDecisionDate()));
			}
			if(decisionHistory.getDecisionSaveDate()!=null){
				decisionHistoryEntity.setDecisionSaveDate(format.parse(decisionHistory.getDecisionSaveDate()));
			}
			if(decisionHistory.getAcknowledgeDate()!=null){
				decisionHistoryEntity.setAcknowledgeDate(format.parse(decisionHistory.getAcknowledgeDate()));
			}
		} catch (ParseException e) {
			log.error("DecisionHistoryMapper::decisionHistoryEntityMapper => Unable to parse date: "+e);
		}
		
		decisionHistoryEntity.setDecisionNote(decisionHistory.getDecisionNote());
		decisionHistoryEntity.setAcknowledgeNote(decisionHistory.getAcknowledgeNote());
		
		decisionHistoryEntity.setCreateDate(decisionHistory.getCreateDate());
		decisionHistoryEntity.setLastUpdateDate(decisionHistory.getLastUpdateDate());
		decisionHistoryEntity.setCreateBy(decisionHistory.getCreateBy());
		decisionHistoryEntity.setLastUpdateBy(decisionHistory.getLastUpdateBy());
		decisionHistoryEntity.setAction(decisionHistory.getAction());
		return decisionHistoryEntity;
	}

	public static List<DecisionHistory> mapDecisionHistoryEntities(List<DecisionHistoryEntity> entities) {
		List<DecisionHistory> decisions = new ArrayList<DecisionHistory>();
		for (DecisionHistoryEntity entity : entities) {
			decisions.add(decisionHistoryMapper(entity));
		}
		return decisions;
	}
}
