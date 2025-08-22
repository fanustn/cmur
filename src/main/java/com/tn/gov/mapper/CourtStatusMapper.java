package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.CourtStatusEntity;
import com.tn.gov.model.CourtStatus;

public class CourtStatusMapper {
	
private static final Logger log = LogManager.getLogger(CourtStatusMapper.class);

	
	public static List<CourtStatus> mapCourtStatusEntities(List<CourtStatusEntity> entities) {
		List<CourtStatus> statuss = new ArrayList<CourtStatus>();
		for (CourtStatusEntity entity : entities) {
			statuss.add(mapCourtStatusEntity(entity));
		}
		return statuss;
	}

	public static CourtStatus mapCourtStatusEntity(CourtStatusEntity entity) {
		CourtStatus status = new CourtStatus();
		status.setStatusId(entity.getStatusId());
		status.setStatusDescription(entity.getStatusDescription());
		status.setCreateBy(entity.getCreateBy());
		status.setCreateDate(entity.getCreateDate());
		status.setLastUpdateBy(entity.getLastUpdateBy());
		status.setLastUpdateDate(entity.getLastUpdateDate());
		return status;
	}
}
