package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.DecisionTypeEntity;
import com.tn.gov.model.DecisionType;

public class DecisionTypeMapper {
	
	private static final Logger log = LogManager.getLogger(DecisionTypeMapper.class);

	
	public static List<DecisionType> mapDecisionTypeEntities(List<DecisionTypeEntity> entities) {
		List<DecisionType> decisionTypes = new ArrayList<DecisionType>();
		for (DecisionTypeEntity entity : entities) {
			decisionTypes.add(mapDecisionTypeEntity(entity));
		}
		return decisionTypes;
	}

	public static DecisionType mapDecisionTypeEntity(DecisionTypeEntity entity) {
		DecisionType decisionType = new DecisionType();
		decisionType.setDecisionTypeId(entity.getDecisionTypeId());
		decisionType.setDecisionTypeDescription(entity.getDecisionTypeDescription());
		decisionType.setCreateBy(entity.getCreateBy());
		decisionType.setCreateDate(entity.getCreateDate());
		decisionType.setLastUpdateBy(entity.getLastUpdateBy());
		decisionType.setLastUpdateDate(entity.getLastUpdateDate());
		decisionType.setCourtType(entity.getCourtType());
		return decisionType;
	}
}
