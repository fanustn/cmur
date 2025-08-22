package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.SupplementalDecisionInfoEntity;
import com.tn.gov.model.SupplementalDecisionInfo;

public class SupplementalDecisionInfoMapper {
	
	private static final Logger log = LogManager.getLogger(SupplementalDecisionInfoMapper.class);

	
	public static List<SupplementalDecisionInfo> mapSupplementalDecisionInfoEntities(List<SupplementalDecisionInfoEntity> entities) {
		List<SupplementalDecisionInfo> supplementalDecisionInfoList = new ArrayList<SupplementalDecisionInfo>();
		for (SupplementalDecisionInfoEntity entity : entities) {
			supplementalDecisionInfoList.add(mapSupplementalDecisionInfoEntity(entity));
		}
		return supplementalDecisionInfoList;
	}

	public static SupplementalDecisionInfo mapSupplementalDecisionInfoEntity(SupplementalDecisionInfoEntity entity) {
		SupplementalDecisionInfo supplementalDecisionInfo = new SupplementalDecisionInfo();
		supplementalDecisionInfo.setSupplementalDecisionInfoId(entity.getSupplementalDecisionInfoId());
		supplementalDecisionInfo.setSupplementalDecisionInfoDescription(entity.getSupplementalDecisionInfoDescription());
		supplementalDecisionInfo.setCreateBy(entity.getCreateBy());
		supplementalDecisionInfo.setCreateDate(entity.getCreateDate());
		supplementalDecisionInfo.setLastUpdateBy(entity.getLastUpdateBy());
		supplementalDecisionInfo.setLastUpdateDate(entity.getLastUpdateDate());
		return supplementalDecisionInfo;
	}
}
