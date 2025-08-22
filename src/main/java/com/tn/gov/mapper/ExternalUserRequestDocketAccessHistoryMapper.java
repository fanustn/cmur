package com.tn.gov.mapper;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.dao.UserDaoImpl;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessHistoryEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.model.ExternalUserRequestDocketAccessHistory;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.SecurityUtil;

public class ExternalUserRequestDocketAccessHistoryMapper {
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	public static ExternalUserRequestDocketAccessHistory userExternalmapper(ExternalUserRequestDocketAccessHistoryEntity userEntity){
    	ExternalUserRequestDocketAccessHistory user=new ExternalUserRequestDocketAccessHistory();
    	if(userEntity==null){
    		return user;
    	}
    	user.setRequestAccessHstId(userEntity.getRequestAccessHstId());
    	user.setRequestAccessId(userEntity.getRequestAccessId());
    	user.setUserId(userEntity.getUserId());
    	user.setDocketNo(userEntity.getDocketNo());
    	user.setIsGrantedAccess(userEntity.getIsGrantedAccess());
    	user.setRoleName(userEntity.getRoleName());
    	user.setRequestAccessNote(userEntity.getRequestAccessNote());
    	user.setApprovalNote(userEntity.getApprovalNote());
    	user.setRejectionNote(userEntity.getRejectionNote());
    	if(userEntity.getAccessGrantDate()!=null){
			user.setAccessGrantDate(format.format(userEntity.getAccessGrantDate()));
			user.setAccessGrantDateDT(userEntity.getAccessGrantDate());
		}
    	if(userEntity.getAccessRemoveDate()!=null){
			user.setAccessRemoveDate(format.format(userEntity.getAccessRemoveDate()));
			user.setAccessRemoveDateDT(userEntity.getAccessRemoveDate());
		}
		user.setCreateBy(userEntity.getCreateBy());
		user.setLastUpdateBy(userEntity.getLastUpdateBy());
		user.setCreateDate(userEntity.getCreateDate());
		user.setLastUpdateDate(userEntity.getLastUpdateDate());		

    	return user;
    }
	
    public static ExternalUserRequestDocketAccessHistoryEntity userEntityMapper(ExternalUserRequestDocketAccessHistory user) throws SerialException, SQLException{
    	ExternalUserRequestDocketAccessHistoryEntity userEntity=new ExternalUserRequestDocketAccessHistoryEntity();
    	if(user==null){
    		return userEntity;
    	}
    	userEntity.setRequestAccessHstId(user.getRequestAccessHstId());
    	userEntity.setRequestAccessId(user.getRequestAccessId());
    	userEntity.setUserId(user.getUserId());
    	userEntity.setDocketNo(user.getDocketNo());
    	if(user.getIsGrantedAccess() != null){
    		userEntity.setIsGrantedAccess(user.getIsGrantedAccess());
    	}else{
    		userEntity.setIsGrantedAccess(false);
    	}
    	userEntity.setRoleName(user.getRoleName());
    	userEntity.setRequestAccessNote(user.getRequestAccessNote());
    	userEntity.setApprovalNote(user.getApprovalNote());
    	userEntity.setRejectionNote(user.getRejectionNote());

    	if(user.getAccessGrantDate()!=null){
    		try{
    			userEntity.setAccessGrantDate(format.parse(user.getAccessGrantDate()));
    		}catch(Exception ex){}
		}
    	if(user.getAccessRemoveDate()!=null){
    		try{
    			userEntity.setAccessRemoveDate(format.parse(user.getAccessRemoveDate()));
    		}catch(Exception ex){}
		}
    	
    	userEntity.setCreateBy(user.getCreateBy());
    	userEntity.setLastUpdateBy(user.getLastUpdateBy());
    	userEntity.setCreateDate(user.getCreateDate());
    	userEntity.setLastUpdateDate(user.getLastUpdateDate());
    	
    	return userEntity;
    }
    
    public static List<ExternalUserRequestDocketAccessHistory> userListMapper(List<ExternalUserRequestDocketAccessHistoryEntity> userEntityList){
    	List<ExternalUserRequestDocketAccessHistory> users=new ArrayList<ExternalUserRequestDocketAccessHistory>();
    	for(ExternalUserRequestDocketAccessHistoryEntity userEntity : userEntityList){
    		users.add(userExternalmapper(userEntity));
    	}
    	return users;
    }
}
