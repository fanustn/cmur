package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.PetitionEntity;
import com.tn.gov.model.Petition;

public class PetitionMapper {
	
private static final Logger log = LogManager.getLogger(PetitionMapper.class);

	
	public static List<Petition> mapPetitionEntities(List<PetitionEntity> entities) {
		List<Petition> petitions = new ArrayList<Petition>();
		for (PetitionEntity entity : entities) {
			petitions.add(mapPetitionEntity(entity));
		}
		return petitions;
	}

	public static Petition mapPetitionEntity(PetitionEntity entity) {
		Petition petition = new Petition();
		petition.setPetitionId(entity.getPetitionId());
		petition.setPetitionDesc(entity.getPetitionDesc());
		petition.setCreateBy(entity.getCreateBy());
		petition.setCreateDate(entity.getCreateDate());
		petition.setLastUpdateBy(entity.getLastUpdateBy());
		petition.setLastUpdateDate(entity.getLastUpdateDate());
		return petition;
	}
}
