package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.StatusEntity;
import com.tn.gov.model.Status;

public class StatusMapper {
	
private static final Logger log = LogManager.getLogger(StatusMapper.class);

	
	public static List<Status> mapStatusEntities(List<StatusEntity> entities) {
		List<Status> status = new ArrayList<Status>();
		for (StatusEntity entity : entities) {
			status.add(mapStatusEntity(entity));
		}
		return status;
	}

	public static Status mapStatusEntity(StatusEntity entity) {
		Status status = new Status();
		status.setStatusCode(entity.getStatusCode());
		status.setStatusDescription(entity.getStatusDescription());
		status.setCreateBy(entity.getCreateBy());
		status.setCreateDate(entity.getCreateDate());
		status.setLastUpdateBy(entity.getLastUpdateBy());
		status.setLastUpdateDate(entity.getLastUpdateDate());
		return status;
	}
}
