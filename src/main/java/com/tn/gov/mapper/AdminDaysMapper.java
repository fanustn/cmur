package com.tn.gov.mapper;

//import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
//import org.springframework.beans.BeanUtils;
//import com.fasterxml.jackson.databind.util.BeanUtil;
import com.tn.gov.entity.AdminDaysEntity;
import com.tn.gov.entity.BannerAlertEntity;
import com.tn.gov.model.AdminDays;
import com.tn.gov.model.BannerAlertModel;

public class AdminDaysMapper {
	private static final Logger log = LogManager.getLogger(AdminDaysMapper.class);
	public static AdminDays adminDaysMapper(AdminDaysEntity adminDaysEntity) {
		AdminDays adminDays = new AdminDays();
		if (adminDaysEntity == null) {
			return adminDays;
		}
		
		adminDays.setAdminDaysId(adminDaysEntity.getAdminDaysId());
		adminDays.setAdminDaysName(adminDaysEntity.getAdminDaysName());
		adminDays.setAdminDaysCount(adminDaysEntity.getAdminDaysCount());
		
		adminDays.setCreateBy(adminDaysEntity.getCreateBy());
		adminDays.setCreateDate(adminDaysEntity.getCreateDate());
		adminDays.setLastUpdateBy(adminDaysEntity.getLastUpdateBy());
		adminDays.setLastUpdateDate(adminDaysEntity.getLastUpdateDate());
		adminDays.setAction(adminDaysEntity.getAction());
		return adminDays;
	}

	public static AdminDaysEntity adminDaysEntityMapper(AdminDays adminDays) {
		AdminDaysEntity adminDaysEntity = new AdminDaysEntity();
		if (adminDays == null) {
			return adminDaysEntity;
		}
		adminDaysEntity.setAdminDaysId(adminDays.getAdminDaysId());
		adminDaysEntity.setAdminDaysName(adminDays.getAdminDaysName());
		adminDaysEntity.setAdminDaysCount(adminDays.getAdminDaysCount());
			
		adminDaysEntity.setCreateDate(adminDays.getCreateDate());
		adminDaysEntity.setLastUpdateDate(adminDays.getLastUpdateDate());
		adminDaysEntity.setCreateBy(adminDays.getCreateBy());
		adminDaysEntity.setLastUpdateBy(adminDays.getLastUpdateBy());
		adminDaysEntity.setAction(adminDays.getAction());
		return adminDaysEntity;
	}
	
	public static List<AdminDays> mapAdminDaysEntities(List<AdminDaysEntity> entities) {
		List<AdminDays> adminDaysList = new ArrayList<AdminDays>();
		for (AdminDaysEntity entity : entities) {
			adminDaysList.add(adminDaysMapper(entity));
		}
		return adminDaysList;
	}

	public static BannerAlertModel mapBannerAlertEntities(BannerAlertEntity entity) {
		BannerAlertModel bannerAlertModel = new BannerAlertModel();
		if(null!= entity) {
		try {
			bannerAlertModel.setAlertFlag(Character.toString(entity.getAlertFlag()));
			bannerAlertModel.setAlertMessage(entity.getAlertMessage());
//06/20/2022  SGF  b5146  filling in the rest of the fields in the model being returned
			bannerAlertModel.setAlertId(entity.getAlertId());
			bannerAlertModel.setCrteBy(entity.getCrteBy());
			bannerAlertModel.setStartTime(entity.getStartTime());
			bannerAlertModel.setEndTime(entity.getEndTime());
		}catch(Exception ex) {
			ex.printStackTrace();
		}}
		return bannerAlertModel;
	}
	
	public static BannerAlertEntity mapBannerAlertModelToEntity(BannerAlertModel model) {
		BannerAlertEntity bannerAlertEntity = new BannerAlertEntity();
		if(null!= model) {
		try {
			SimpleDateFormat formatter= new SimpleDateFormat("MM-dd-yyyy");
			if (null!= model.getStartDte()) {
				bannerAlertEntity.setStartDte(formatter.parse(model.getStartDte()));
			}else {
				bannerAlertEntity.setStartDte(new java.util.Date());
			}
			if (null!= model.getEndDte()) {
				bannerAlertEntity.setEndDte(formatter.parse(model.getEndDte()));
			}else {
				bannerAlertEntity.setEndDte(new java.util.Date());
			}
			bannerAlertEntity.setAlertId(model.getAlertId());
			bannerAlertEntity.setAlertFlag(model.getAlertFlag().charAt(0));
			bannerAlertEntity.setAlertMessage(model.getAlertMessage());
			bannerAlertEntity.setCrteBy(model.getCrteBy());
			bannerAlertEntity.setLastUpdatedBy(model.getLastUpdatedBy());
			if (null!= model.getCrteDte()) {
				//bannerAlertEntity.setCrteDte(model.getCrteDte());
			}else {
				bannerAlertEntity.setCrteDte(new java.util.Date());
			}			
			bannerAlertEntity.setLastUpdatedDate(new java.util.Date());
			bannerAlertEntity.setStartTime(model.getStartTime());
			bannerAlertEntity.setEndTime(model.getEndTime());
		}catch(Exception ex) {
			ex.printStackTrace();
		}}
		return bannerAlertEntity;
	}
}
