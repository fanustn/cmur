package com.tn.gov.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tn.gov.dao.ClaimsDao;
import com.tn.gov.dao.ScheduleDao;
import com.tn.gov.dao.StatusDao;
import com.tn.gov.dao.TNCompDao;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.mapper.ClaimsMapper;
import com.tn.gov.mapper.NotificationTemplateMapper;
import com.tn.gov.mapper.NotificationTransactionMapper;
import com.tn.gov.mapper.StatusMapper;
import com.tn.gov.mapper.TNCompStaticValueMapper;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ExternalWCSubType;
import com.tn.gov.model.ExternalWCType;
import com.tn.gov.model.FormType;
import com.tn.gov.model.NotificationTemplate;
import com.tn.gov.model.NotificationTransaction;
import com.tn.gov.model.Schedule;
import com.tn.gov.model.Status;
import com.tn.gov.model.TNCompStaticValue;
import com.tn.gov.model.WCSubType;
import com.tn.gov.model.WCType;
@Service("tnCompService")
@Transactional
public class TNCompServiceImpl implements TNCompService {

	@Autowired
	private TNCompDao tnCompDao;
	
	@Autowired
    private StatusDao statusDao;
	
	@Autowired
    private ClaimsDao claimsDao;
	
	@Autowired
	private ScheduleDao scheduleDao;
	
	@Override
	public List<NotificationTemplate> getNotificationTemplates()
			throws ApplicationException {
		
		return NotificationTemplateMapper.mapNotificationTemplaeEntities(tnCompDao.getNotificationTemplateEntities());
	}
	@Override
	public void createNotificationTransaction(
			NotificationTransaction notificationTransaction)
			throws ApplicationException, SerialException, SQLException {
		
		tnCompDao.createNotificationTransactionEntity(NotificationTransactionMapper.notificationTransactionEntityMapper(notificationTransaction), notificationTransaction);
	}
	@Override
	public List<TNCompStaticValue> getWCTypeStaticValues()
			throws ApplicationException {
		
		return TNCompStaticValueMapper.mapTNCompStaticValue(tnCompDao.getTNCompStaticValueEntities(), "WCTYPE");
	}
	@Override
	public List<TNCompStaticValue> getWCSubTypeStaticValues()
			throws ApplicationException {
		return TNCompStaticValueMapper.mapTNCompStaticValue(tnCompDao.getTNCompStaticValueEntities(), "WCSUBTYPE");
	}
	
	
	@Override
	public List<Status> getStatusList() throws ApplicationException  {
		return StatusMapper.mapStatusEntities(statusDao.getStatusList());
	}
	@Override
	public void updateClaimStatus(Claim claim)
			throws ApplicationException {
		List<Schedule> scheduleList =  scheduleDao.getScheduleList(null,"C", claim.getClaimId().toString());
		int count = 0;
		if( null!= claim && StringUtils.isNotEmpty(claim.getDocketStatusCode()) && claim.getDocketStatusCode().equals("REOP")){
			claim.setDocketStatusCode("REOP");
		} else {
			
			for (Schedule schedule : scheduleList){
				if(schedule.getStatusCode().equalsIgnoreCase("ARS")){
					count ++;
				}
				
			}
			if(scheduleList.size() > 0) {
				if(count == 0){
					claim.setDocketStatusCode("TCIP");
				} else {
					claim.setDocketStatusCode("ABIP");
				}
			}

		}
		claimsDao.updateClaimStatus(ClaimsMapper.claimEntityMapper(claim));
		
	}
	

	@Override
	public List<FormType> getFormTypeList(String moduleName)
			throws ApplicationException {
		List<FormType> formTypeList = new ArrayList<FormType> ();
		if(moduleName.equalsIgnoreCase("EXTERNAL")){
			formTypeList = tnCompDao.getFormTypeList("Courts");
			formTypeList.addAll(tnCompDao.getFormTypeList("Appeals"));
		} else {
			formTypeList = tnCompDao.getFormTypeList(moduleName);
		}
		return formTypeList;
	}
	@Override
	public List<WCType> getWCTypeList(Long formTypeId)
			throws ApplicationException {
	
		return tnCompDao.getWCTypeList(formTypeId);
	}

	@Override
	public List<ExternalWCType> getExternalWCTypeListForUpload(Long formTypeId)
			throws ApplicationException {
	
		return tnCompDao.getExternalWCTypeListForUpload(formTypeId);
	}
	
	@Override
	public List<ExternalWCType> getExternalWCTypeListForDownload()
			throws ApplicationException {
	
		return tnCompDao.getExternalWCTypeListForDownload();
	}
	
	
	@Override
	public List<WCSubType> getWCSubTypeList(Long wcTypeId)
			throws ApplicationException {
		
		return tnCompDao.getWCSubTypeList(wcTypeId);
	}
	
	@Override
	public List<ExternalWCType> getExternalWCTypeList(Long formTypeId)
			throws ApplicationException {
	
		return tnCompDao.getExternalWCTypeList(formTypeId);
	}
	
	@Override
	public List<ExternalWCSubType> getExternalWCSubTypeListForUpload(Long wcTypeId)
			throws ApplicationException {
		
		return tnCompDao.getExternalWCSubTypeListForUpload(wcTypeId);
	}
	
	
	@Override
	public List<ExternalWCSubType> getExternalWCSubTypeListForDownload()
			throws ApplicationException {
		
		return tnCompDao.getExternalWCSubTypeListForDownload();
	}
	
	
	
	@Override
	public List<WCSubType> getWCSubTypeListComplete()
			throws ApplicationException {
		
		return tnCompDao.getWCSubTypeListComplete();
	}
	
	
	@Override
	public void updateClaimAppealSubmittedDate(Claim claim)
			throws ApplicationException {
		claimsDao.updateClaimAppealSubmittedDate(ClaimsMapper.claimEntityMapper(claim));
		
	}
	
	
	
	
	

	
}
