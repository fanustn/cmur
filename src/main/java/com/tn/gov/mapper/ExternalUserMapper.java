package com.tn.gov.mapper;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.dao.UserDaoImpl;
import com.tn.gov.entity.ExternalUserEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.User;
import com.tn.gov.util.EmailUtil;
import com.tn.gov.util.SecurityUtil;

public class ExternalUserMapper {
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	public static ExternalUser userExternalmapper(ExternalUserEntity userEntity){
    	ExternalUser user=new ExternalUser();
    	if(userEntity==null){
    		return user;
    	}
    	user.setStaffId(userEntity.getStaffId());
    	user.setUserId(userEntity.getUserId());
    	user.setPassword(userEntity.getPassword());
    	user.setCurrPassword(userEntity.getCurrPassword());
    	user.setFirstName(userEntity.getFirstName());
    	user.setMiddleInit(userEntity.getMiddleInit());
    	user.setLastName(userEntity.getLastName());
    	user.setEmail(userEntity.getEmail());
    	user.setPhoneNo(userEntity.getPhoneNo());
    	
    	user.setAddress1(userEntity.getAddress1());
    	user.setAddress2(userEntity.getAddress2());
    	user.setCity(userEntity.getCity());
    	user.setState(userEntity.getState());
    	user.setZip(userEntity.getZip());
    	user.setZip2(userEntity.getZip2());
    	user.setCounty(userEntity.getCounty());
    	
    	user.setSsn(userEntity.getSsn());
    	user.setFein(userEntity.getFein());
    	user.setBpr(userEntity.getBpr());
    	user.setSifAttorneyId(userEntity.getSifAttorneyId());
    	user.setOmbudsmanId(userEntity.getOmbudsmanId());
    	user.setRoleName(userEntity.getRoleName());
    	user.setInsuranceName(userEntity.getInsuranceName());
    	user.setInsuranceAdjusterName(userEntity.getInsuranceAdjusterName());
    	user.setTpaName(userEntity.getTpaName());
    	user.setTpaAdjusterName(userEntity.getTpaAdjusterName());
    	
    	user.setSecQuestion1Id(userEntity.getSecQuestion1());
    	user.setSecQuestion1Ans(userEntity.getSecQuestion1Ans());
    	user.setSecQuestion2Id(userEntity.getSecQuestion2());
		user.setSecQuestion2Ans(userEntity.getSecQuestion2Ans());
		user.setSecQuestion3Id(userEntity.getSecQuestion3());
		user.setSecQuestion3Ans(userEntity.getSecQuestion3Ans());
		user.setStatus(userEntity.getStatus());	
		if(userEntity.getDob()!=null){
			user.setDob(format.format(userEntity.getDob()));
		}
		
		if(userEntity.getActInactDate()!=null){
			user.setActInactDate(format.format(userEntity.getActInactDate()));
		}
		if(userEntity.getPwdResetDate()!=null){
			user.setPwdResetDate(format.format(userEntity.getPwdResetDate()));
		}
		if(userEntity.getLogoutTime()!=null){
			user.setLogoutTime(format.format(userEntity.getLogoutTime()));
		}
		user.setLoginAttempt(userEntity.getLoginAttempt());
		user.setForgotPasswordAttempt(userEntity.getForgotPasswordAttempt());
		user.setCreateBy(userEntity.getCreateBy());
		user.setLastUpdateBy(userEntity.getLastUpdateBy());
		user.setCreateDate(userEntity.getCreateDate());
		user.setLastUpdateDate(userEntity.getLastUpdateDate());
		

    	return user;
    }
	
    public static ExternalUserEntity userExternalEntityMapper(ExternalUser user) throws SerialException, SQLException{
    	ExternalUserEntity userEntity=new ExternalUserEntity();
    	if(user==null){
    		return userEntity;
    	}
    	userEntity.setStaffId(user.getStaffId());
    	userEntity.setUserId(user.getUserId());
    	try {
			userEntity.setPassword(user.isResetPassword() ? SecurityUtil.encrypt(UserDaoImpl.DEFAULT_PDWD) : user.getPassword());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
    	userEntity.setCurrPassword(user.getCurrPassword());
    	userEntity.setFirstName(user.getFirstName());
    	userEntity.setMiddleInit(user.getMiddleInit());
    	userEntity.setLastName(user.getLastName());
    	userEntity.setEmail(user.getEmail());
    	userEntity.setPhoneNo(user.getPhoneNo());
    	
    	userEntity.setAddress1(user.getAddress1());
    	userEntity.setAddress2(user.getAddress2());
    	userEntity.setCity(user.getCity());
    	userEntity.setState(user.getState());
    	userEntity.setZip(user.getZip());
    	userEntity.setZip2(user.getZip2());
    	userEntity.setCounty(user.getCounty());
    	
    	userEntity.setSsn(user.getSsn());
    	userEntity.setFein(user.getFein());
    	userEntity.setBpr(user.getBpr());
    	userEntity.setSifAttorneyId(user.getSifAttorneyId());
    	userEntity.setOmbudsmanId(user.getOmbudsmanId());

    	userEntity.setRoleName(user.getRoleName());    	
    	userEntity.setInsuranceName(user.getInsuranceName() != null ? user.getInsuranceName().toUpperCase(): null);    	
    	userEntity.setInsuranceAdjusterName(user.getInsuranceAdjusterName() != null ? user.getInsuranceAdjusterName().toUpperCase(): null);    	
    	userEntity.setTpaName(user.getTpaName() != null ? user.getTpaName().toUpperCase() : null);    	
    	userEntity.setTpaAdjusterName(user.getTpaAdjusterName() != null ? user.getTpaAdjusterName().toUpperCase() : null);    	
    	userEntity.setSecQuestion1(user.getSecQuestion1Id());
    	userEntity.setSecQuestion1Ans(user.getSecQuestion1Ans());
    	userEntity.setSecQuestion2(user.getSecQuestion2Id());
    	userEntity.setSecQuestion2Ans(user.getSecQuestion2Ans());
    	userEntity.setSecQuestion3(user.getSecQuestion3Id());
    	userEntity.setSecQuestion3Ans(user.getSecQuestion3Ans());
    	userEntity.setStatus(user.getStatus());
    	
    	if(user.getDob()!=null){
    		try{
    			userEntity.setDob(format.parse(user.getDob()));
    		}catch(Exception ex){}
		}
    	
    	if(user.getActInactDate()!=null){
    		try{
    			userEntity.setActInactDate(format.parse(user.getActInactDate()));
    		}catch(Exception ex){}
		}
    	   	
    	if(user.getPwdResetDate()!=null){
    		try{
    			userEntity.setPwdResetDate(format.parse(user.getPwdResetDate()));
    		}catch(Exception ex){}
		}
    	if(user.getLogoutTime()!=null){
    		try{
    			userEntity.setLogoutTime(format.parse(user.getLogoutTime()));
    		}catch(Exception ex){}
		}
    	userEntity.setCreateBy(user.getCreateBy());
    	userEntity.setLastUpdateBy(user.getLastUpdateBy());
    	userEntity.setAction(user.getAction());
    	userEntity.setCreateDate(user.getCreateDate());
    	userEntity.setLastUpdateDate(user.getLastUpdateDate());
    	userEntity.setForgotPasswordAttempt(user.getForgotPasswordAttempt());
    	userEntity.setLoginAttempt(user.getLoginAttempt());
    
 		if (user.isResetPassword()){
 			String subject = "TNComp - Here is your password";
 			String body="Hello "+ user.getUserId() + ", <BR>Here is your password for TnComp : " + UserDaoImpl.DEFAULT_PDWD + " <BR>Please reset your password asap. <BR>Thanks!";	
 			try {
 				EmailUtil.sendMail(userEntity.getEmail(), body, subject);
 			} catch (ApplicationException e) {
 				// TODO Auto-generated catch block
 				//e.printStackTrace();
 			}
 		}
 		
		
    	return userEntity;
    }
    
    public static List<ExternalUser> userListMapper(List<ExternalUserEntity> userEntityList){
    	List<ExternalUser> users=new ArrayList<ExternalUser>();
    	for(ExternalUserEntity userEntity : userEntityList){
    		users.add(userExternalmapper(userEntity));
    	}
    	return users;
    }

public static List<User> externalUserListMapper(List<ExternalUserEntity> userEntityList){
	List<User> users=new ArrayList<User>();
	for(ExternalUserEntity userEntity : userEntityList){
		User user=new User();
    	user.setUserId(userEntity.getUserId());
    	user.setFirstName(userEntity.getFirstName());
    	user.setLastName(userEntity.getLastName());
    	user.setEmail(userEntity.getEmail());
    	user.setPhoneNo(userEntity.getPhoneNo());
    	user.setStatus(userEntity.getStatus());
    	user.setLocation(userEntity.getCity());
    	users.add(user);
	}
	return users;
}
}
