package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.SIFAttorneyEntity;
import com.tn.gov.model.SIFAttorney;

public class SIFAttorneyMapper {
	
	private static final Logger log = LogManager.getLogger(SIFAttorneyMapper.class);

	
	public static List<SIFAttorney> mapSIFAttorneyEntities(List<SIFAttorneyEntity> entities) {
		List<SIFAttorney> sifAttorneys = new ArrayList<SIFAttorney>();
		for (SIFAttorneyEntity entity : entities) {
			sifAttorneys.add(mapSIFAttorneyEntity(entity));
		}
		return sifAttorneys;
	}

	public static SIFAttorney mapSIFAttorneyEntity(SIFAttorneyEntity entity) {
		SIFAttorney sifAttorney = new SIFAttorney();
		sifAttorney.setSifAttorneyId(entity.getSifAttorneyId());
		sifAttorney.setFirstName(entity.getSifAttorneyFirstName());
		sifAttorney.setLastName(entity.getSifAttorneyLastName());
		sifAttorney.setPhoneNumber(entity.getPhoneNo());
		sifAttorney.setOfficeCity(entity.getOfficeCity());
		sifAttorney.setEmail(entity.getSifAttorneyEmail());
		sifAttorney.setCreateBy(entity.getCreateBy());
		sifAttorney.setCreateDate(entity.getCreateDate());
		sifAttorney.setLastUpdateBy(entity.getLastUpdateBy());
		sifAttorney.setLastUpdateDate(entity.getLastUpdateDate());
		return sifAttorney;
	}
}
