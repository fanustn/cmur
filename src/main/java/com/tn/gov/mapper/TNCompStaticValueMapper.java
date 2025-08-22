package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.TNCompStaticValueEntity;
import com.tn.gov.model.TNCompStaticValue;

public class TNCompStaticValueMapper {
	
	
	private static final Logger log = LogManager.getLogger(TNCompStaticValueMapper.class);
	public static List<TNCompStaticValue> mapTNCompStaticValue(List<TNCompStaticValueEntity> entities, String moduleId) {
		List<TNCompStaticValue> tncompStaticValues = new ArrayList<TNCompStaticValue>();
		for (TNCompStaticValueEntity entity : entities) {
			if(entity.getModuleId().equals(moduleId)){
				tncompStaticValues.add(mapTNCompStaticValueEntity(entity));
			}
		}
		return tncompStaticValues;
	}

	public static TNCompStaticValue mapTNCompStaticValueEntity(TNCompStaticValueEntity entity) {
		TNCompStaticValue staticValue = new TNCompStaticValue();
		staticValue.setSaticValId(entity.getStaticValId());
		staticValue.setStaticValName(entity.getStaticValName());
		staticValue.setModuleId(entity.getModuleId());
		staticValue.setCreateBy(entity.getCreateBy());
		staticValue.setCreateDate(entity.getCreateDate());
		staticValue.setLastUpdateBy(entity.getLastUpdateBy());
		staticValue.setLastUpdateDate(entity.getLastUpdateDate());
		return staticValue;
	}

}
