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
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.SecurityUtil;

public class ExternalUserRequestDocketAccessMapper {
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	public static ExternalUserRequestDocketAccess userRequestExternalmapper(ExternalUserRequestDocketAccessEntity accessReqEntity){
    	ExternalUserRequestDocketAccess accessReq=new ExternalUserRequestDocketAccess();
    	if(accessReqEntity==null){
    		return accessReq;
    	}
    	accessReq.setRequestAccessId(accessReqEntity.getRequestAccessId());
    	accessReq.setUserId(accessReqEntity.getUserId());
    	accessReq.setDocketNo(accessReqEntity.getDocketNo());
    	accessReq.setIsGrantedAccess(accessReqEntity.getIsGrantedAccess());
    	accessReq.setRoleName(accessReqEntity.getRoleName());
    	accessReq.setRequestAccessNote(accessReqEntity.getRequestAccessNote());
    	accessReq.setApprovalNote(accessReqEntity.getApprovalNote());
    	accessReq.setRejectionNote(accessReqEntity.getRejectionNote());
    	if(accessReqEntity.getAccessGrantDate()!=null){
    		accessReq.setAccessGrantDate(format.format(accessReqEntity.getAccessGrantDate()));
    		accessReq.setAccessGrantDateDT(accessReqEntity.getAccessGrantDate());
		}
    	if(accessReqEntity.getAccessRemoveDate()!=null){
    		accessReq.setAccessRemoveDate(format.format(accessReqEntity.getAccessRemoveDate()));
    		accessReq.setAccessRemoveDateDT(accessReqEntity.getAccessRemoveDate());
		}
    	accessReq.setCreateBy(accessReqEntity.getCreateBy());
    	accessReq.setLastUpdateBy(accessReqEntity.getLastUpdateBy());
    	accessReq.setCreateDate(accessReqEntity.getCreateDate());
    	accessReq.setLastUpdateDate(accessReqEntity.getLastUpdateDate());
		
	

    	return accessReq;
    }
	
    public static ExternalUserRequestDocketAccessEntity userRequestEntityMapper(ExternalUserRequestDocketAccess accessReq) throws SerialException, SQLException{
    	ExternalUserRequestDocketAccessEntity accessReqEntity=new ExternalUserRequestDocketAccessEntity();
    	if(accessReq==null){
    		return accessReqEntity;
    	}
    	
    	accessReqEntity.setAction(accessReq.getAction());
    	accessReqEntity.setRequestAccessId(accessReq.getRequestAccessId());
    	accessReqEntity.setUserId(accessReq.getUserId());
    	accessReqEntity.setDocketNo(accessReq.getDocketNo());
    	if(accessReq.getIsGrantedAccess() == null){
    		accessReq.setIsGrantedAccess(false);
    	}
    	accessReqEntity.setIsGrantedAccess(accessReq.getIsGrantedAccess());
    	accessReqEntity.setRoleName(accessReq.getRoleName());
    	accessReqEntity.setRequestAccessNote(accessReq.getRequestAccessNote());
    	accessReqEntity.setApprovalNote(accessReq.getApprovalNote()); 
    	accessReqEntity.setRejectionNote(accessReq.getRejectionNote());
    	    	
    	if(accessReq.getIsGrantedAccess()){
    		accessReq.setAccessRemoveDate(null);
    		accessReqEntity.setRejectionNote(null); 
    	}else{
    		accessReq.setAccessGrantDate(null);
    		accessReqEntity.setApprovalNote(null); 
    	}  	
    	if(accessReq.getAccessGrantDate()!=null){
    		try{
    			accessReqEntity.setAccessGrantDate(format.parse(accessReq.getAccessGrantDate()));    			
    			
    		}catch(Exception ex){}
		}
    	if(accessReq.getAccessRemoveDate()!=null){
    		try{
    			accessReqEntity.setAccessRemoveDate(format.parse(accessReq.getAccessRemoveDate()));
    			
    			
    		}catch(Exception ex){}
		}
    	
    	accessReqEntity.setCreateBy(accessReq.getUserId());
    	accessReqEntity.setLastUpdateBy(accessReq.getLastUpdateBy());
    	accessReqEntity.setCreateDate(accessReq.getCreateDate());
    	accessReqEntity.setLastUpdateDate(accessReq.getLastUpdateDate());
    	
    	return accessReqEntity;
    }
    
    public static List<ExternalUserRequestDocketAccess> userListMapper(List<ExternalUserRequestDocketAccessEntity> accessReqEntityList){
    	List<ExternalUserRequestDocketAccess> accessReqs=new ArrayList<ExternalUserRequestDocketAccess>();
    	for(ExternalUserRequestDocketAccessEntity accessReqEntity : accessReqEntityList){
    		accessReqs.add(userRequestExternalmapper(accessReqEntity));
    	}
    	return accessReqs;
    }
}
