package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.OmbudsmanEntity;
import com.tn.gov.model.Ombudsman;

public class OmbudsmanMapper {
	
	private static final Logger log = LogManager.getLogger(OmbudsmanMapper.class);

	
	public static List<Ombudsman> mapOmbudsmanEntities(List<OmbudsmanEntity> entities) {
		List<Ombudsman> ombudsmans = new ArrayList<Ombudsman>();
		for (OmbudsmanEntity entity : entities) {
			ombudsmans.add(mapOmbudsmanEntity(entity));
		}
		return ombudsmans;
	}

	public static Ombudsman mapOmbudsmanEntity(OmbudsmanEntity entity) {
		Ombudsman ombudsman = new Ombudsman();
		ombudsman.setOmbudsmanId(entity.getOmbudsmanId());
		ombudsman.setOmbudsmanFirstName(entity.getOmbudsmanFirstName());
		ombudsman.setOmbudsmanLastName(entity.getOmbudsmanLastName());
		ombudsman.setPhoneNo(entity.getPhoneNo());
		ombudsman.setOfficeCity(entity.getOfficeCity());
		ombudsman.setOmbudsmanEmail(entity.getOmbudsmanEmail());
		ombudsman.setCreateBy(entity.getCreateBy());
		ombudsman.setCreateDate(entity.getCreateDate());
		ombudsman.setLastUpdateBy(entity.getLastUpdateBy());
		ombudsman.setLastUpdateDate(entity.getLastUpdateDate());
		return ombudsman;
	}
}
