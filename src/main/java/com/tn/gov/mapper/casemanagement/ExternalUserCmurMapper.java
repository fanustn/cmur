package com.tn.gov.mapper.casemanagement;


import java.sql.SQLException;
import java.util.Date;

import javax.sql.rowset.serial.SerialException;

import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.ExtUserRqstCmurAccessMstrEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.model.ExternalUser;
import com.tn.gov.model.ExternalUserRequestDocketAccess;

public class ExternalUserCmurMapper {
	
	public static CMPrvrRegistrationEntity cmpRegstEntityMapper(ExternalUser cmurExtUser) {
		CMPrvrRegistrationEntity cmpRegstEntity = new CMPrvrRegistrationEntity();
		
		cmpRegstEntity.setRegisterSTA(0L);
		cmpRegstEntity.setDateFormRecieved(new Date());
		cmpRegstEntity.setProviderCompanyName(cmurExtUser.getCmProviderCoNme());
		cmpRegstEntity .setStreet1(cmurExtUser.getAddress1());
		cmpRegstEntity.setStreet2(cmurExtUser.getAddress2());
		cmpRegstEntity.setCity(cmurExtUser.getCity());
		cmpRegstEntity.setState(cmurExtUser.getState());
		if (cmurExtUser.getZip() != null) {
			cmpRegstEntity.setZip1(Long.parseLong(cmurExtUser.getZip()));}
		else {
			cmpRegstEntity.setZip1(0L);
		}
		if (cmurExtUser.getZip2() != null) {
			cmpRegstEntity.setZip2(Long.parseLong(cmurExtUser.getZip2()));}
		else {
			cmpRegstEntity.setZip2(0L);
		}
		cmpRegstEntity.setOfficePhoneNbr(cmurExtUser.getIndOffcPhnNo());
		cmpRegstEntity.setFaxNbr(cmurExtUser.getFaxNo());
		cmpRegstEntity.setEmail(cmurExtUser.getEmail());
		cmpRegstEntity.setRegistrationNbr(cmurExtUser.getCurrCMRegNo());
		cmpRegstEntity.setCmnt(cmurExtUser.getComments());
		if (cmurExtUser.isSigInd()) {
			cmpRegstEntity.setSigInd(1L);
		}else {
			cmpRegstEntity.setSigInd(0L);
		}
		cmpRegstEntity.setDateRgstLetterSend(new Date());
		cmpRegstEntity.setUserId(cmurExtUser.getUserId());
		cmpRegstEntity.setAction("New"); 
		
		return cmpRegstEntity;
	}
	
	public static URPrvrRegistrationHEntity urpRegstEntityMapper(ExternalUser cmurExtUser) {
		URPrvrRegistrationHEntity urpRegstEntity = new URPrvrRegistrationHEntity();
		
		if (cmurExtUser.getUrRegId() == null || cmurExtUser.getUrRegId() == 0) {
			urpRegstEntity.setRegisterSTA(0L);
			urpRegstEntity.setAction("New");
			urpRegstEntity.setDateFormRecieved(new Date());
		}else {
			urpRegstEntity.setUrRegistrationID(cmurExtUser.getUrRegId());
			urpRegstEntity.setRegisterSTA(1L);
			urpRegstEntity.setAction("Edit");
			urpRegstEntity.setDateFormRecieved(cmurExtUser.getDteStateRcvd());
		}
		urpRegstEntity.setUrProviderCompanyName(cmurExtUser.getUrProviderCoNme());
		urpRegstEntity.setUrStreet1(cmurExtUser.getAddress1());
		urpRegstEntity.setUrStreet2(cmurExtUser.getAddress2());
		urpRegstEntity.setUrCity(cmurExtUser.getCity());
		urpRegstEntity.setUrState(cmurExtUser.getState());
		if (cmurExtUser.getZip() != null) {
			urpRegstEntity.setUrZip1(Long.parseLong(cmurExtUser.getZip()));}
		else {
			urpRegstEntity.setUrZip1(0L);
		}
		if (cmurExtUser.getZip2() != null) {
			urpRegstEntity.setUrZip2(Long.parseLong(cmurExtUser.getZip2()));}
		else {
			urpRegstEntity.setUrZip2(0L);
		}
		urpRegstEntity.setUrOfficePhoneNbr(cmurExtUser.getIndOffcPhnNo());
		urpRegstEntity.setUrFaxNbr(cmurExtUser.getFaxNo());
		urpRegstEntity.setUrEmail(cmurExtUser.getEmail());
		urpRegstEntity.setUrRegistrationNbr(cmurExtUser.getUrRegNo());
		//urpRegstEntity.setUrRgstStaCmnt();
		urpRegstEntity.setUrCmnt(cmurExtUser.getComments());
		urpRegstEntity.setUrDateRgstLetterSent(null);
		urpRegstEntity.setUrCmrceInsLicNbr(cmurExtUser.getTnLicNbr());
		urpRegstEntity.setUrPrvrSubContract(cmurExtUser.getTextBox());
		urpRegstEntity.setUrSubmitBy(cmurExtUser.getSubmittedBy());
		urpRegstEntity.setUrTitle(cmurExtUser.getUrpTitle());
		urpRegstEntity.setCloseDate(null);
		urpRegstEntity.setAction("New");
		
		return urpRegstEntity;
	}

	public static CMIndividualRegisterEntity cmaRegstEntityMapper(ExternalUser cmurExtUser) {
		CMIndividualRegisterEntity cmaRegstEntity = new CMIndividualRegisterEntity();
		
		if (cmurExtUser.getCurrCMRegNo() == null) {
			cmaRegstEntity.setRegisterSTA(0);
			cmaRegstEntity.setAction("New");
			cmaRegstEntity.setDateFormRecieved(new Date());
			cmaRegstEntity.setDateRegisteredLtrSend(null);
		}else {
			cmaRegstEntity.setIndividualRegisterID(Long.parseLong(cmurExtUser.getCurrCMRegNo()));
			cmaRegstEntity.setRegisterSTA(1);
			cmaRegstEntity.setAction("Edit");
			cmaRegstEntity.setDateFormRecieved(cmurExtUser.getDteStateRcvd());
		}
		if (cmurExtUser.getCurrCMProvCoRegNo() != null && cmurExtUser.getCurrCMProvCoRegNo().contentEquals("")) {
			cmaRegstEntity.setPreviousRegisteredID(Long.parseLong(cmurExtUser.getCurrCMProvCoRegNo()));
		}else {
			cmaRegstEntity.setPreviousRegisteredID(null);
		}
		cmaRegstEntity.setIndividualFisrtName(cmurExtUser.getFirstName());
		cmaRegstEntity.setIndividualMidIntial(cmurExtUser.getMiddleInit());
		cmaRegstEntity.setIndividualLastName(cmurExtUser.getLastName());
		if(cmurExtUser.getCaseMgrSsn() != null) {
			cmaRegstEntity.setSsn(Long.parseLong(cmurExtUser.getCaseMgrSsn()));
		}else {
			cmaRegstEntity.setSsn(0L);
		}
		cmaRegstEntity.setPhoneNumber(cmurExtUser.getPhoneNo());
		if (cmurExtUser.isCaseMgrOrAsst()) {
			cmaRegstEntity.setJobTitle("CMA");
			cmaRegstEntity.setTitle(1L);
		}else {
			cmaRegstEntity.setJobTitle("CM");
			cmaRegstEntity.setTitle(0L);
		}
		cmaRegstEntity.setPro(null);
		cmaRegstEntity.setLicNumber(cmurExtUser.getTnLicNbr());
		if (cmurExtUser.isLicType()) {
			cmaRegstEntity.setLicType(0L);
		}else {
			cmaRegstEntity.setLicType(1L);
		}
		cmaRegstEntity.setExpiryDate(cmurExtUser.getLicExprDate());
		cmaRegstEntity.setPrvrSelfCotrtr(cmurExtUser.getTextBox());
		if (cmurExtUser.isSigInd()) {
			cmaRegstEntity.setSignatureInd(1L); 
		}else {
			cmaRegstEntity.setSignatureInd(0L);
		}
		cmaRegstEntity.setRegisteredNumber(cmurExtUser.getCurrCMRegNo());
		cmaRegstEntity.setRegisteredStaCmnt(null);
		cmaRegstEntity.setCmnt(cmurExtUser.getComments());
		cmaRegstEntity.setClosingDate(null);
		cmaRegstEntity.setAction("New");
		
		return cmaRegstEntity;
	}
	
	public static ExtUserRqstCmurAccessMstrEntity userRequestEntityMapper(ExternalUser user) throws SerialException, SQLException{
		ExtUserRqstCmurAccessMstrEntity accessReqEntity=new ExtUserRqstCmurAccessMstrEntity();
    	if(user==null){
    		return accessReqEntity;
    	}
    	
    	accessReqEntity.setAction("New");
    	accessReqEntity.setRequestCmurAccessId(null);
    	accessReqEntity.setExternalUserId(user.getUserId());
    	accessReqEntity.setUserId(user.getUserId());
    	accessReqEntity.setIsGrantedAccess(false);
    	accessReqEntity.setRoleName(user.getRoleName());
    	accessReqEntity.setRequestAccessNote(null);
    	accessReqEntity.setApprovalNote(null); 
    	accessReqEntity.setRejectionNote(null);	
    	accessReqEntity.setAccessGrantDate(null);  
    	accessReqEntity.setLastUpdatedBy(user.getUserId());
    	accessReqEntity.setCreatedDate(new Date());
    	accessReqEntity.setLastUpdatedDate(new Date());
    	
    	return accessReqEntity;
    }

	
}
