package com.tn.gov.model;

import java.io.Serializable;

import org.apache.commons.lang3.StringUtils;

public class ScheduleNotification implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String id;
	
	private String name;
	
	private String role;
	
	private String serviceBy;
	
	private String serviceBySentTo;
	
	private Boolean viaEmail = false;
	
	private Boolean viaFax = false;
	
	private String mailService;
	
	private Boolean isSelected = false;
	
	private Boolean isServiceByMail = false;
	
	private Boolean isEmailAvailable = false;
	
	private Long claimId;
	
	private String DocketNo;
	
	private Boolean isAppellee = false;
	
	private Boolean isAppellant = false;
	
	private Boolean isAppelleeAttorney = false;
	
	private Boolean isAppellantAttorney = false;
	
	

	public Boolean getIsAppelleeAttorney() {
		return isAppelleeAttorney;
	}

	public void setIsAppelleeAttorney(Boolean isAppelleeAttorney) {
		this.isAppelleeAttorney = isAppelleeAttorney;
	}

	public Boolean getIsAppellantAttorney() {
		return isAppellantAttorney;
	}

	public void setIsAppellantAttorney(Boolean isAppellantAttorney) {
		this.isAppellantAttorney = isAppellantAttorney;
	}

	@Override
	public String toString() {
		return "ScheduleNotification [id=" + id + ", name=" + name + ", role="
				+ role + ", serviceBy=" + serviceBy + ", serviceBySentTo="
				+ serviceBySentTo + ", viaEmail=" + viaEmail + ", viaFax="
				+ viaFax + ", mailService=" + mailService + ", isSelected="
				+ isSelected + ", isServiceByMail=" + isServiceByMail
				+ ", isEmailAvailable=" + isEmailAvailable + ", claimId="
				+ claimId + ", DocketNo=" + DocketNo + ", isAppellee="
				+ isAppellee + ", isAppellant=" + isAppellant
				+ ", isAppelleeAttorney=" + isAppelleeAttorney
				+ ", isAppellantAttorney=" + isAppellantAttorney + "]";
	}

	public Boolean getIsAppellee() {
		return isAppellee;
	}

	public void setIsAppellee(Boolean isAppellee) {
		this.isAppellee = isAppellee;
	}

	public Boolean getIsAppellant() {
		return isAppellant;
	}

	public void setIsAppellant(Boolean isAppellant) {
		this.isAppellant = isAppellant;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public String getDocketNo() {
		return DocketNo;
	}

	public void setDocketNo(String docketNo) {
		DocketNo = docketNo;
	}

	public Boolean getIsEmailAvailable() {
		return isEmailAvailable;
	}

	public void setIsEmailAvailable(Boolean isEmailAvailable) {
		this.isEmailAvailable = isEmailAvailable;
	}

	public Boolean getIsServiceByMail() {
		if(StringUtils.isNotEmpty(this.serviceBy) && this.serviceBy.equals("Mail")){
			isServiceByMail = true;
		}else{
			isServiceByMail = false;
		}
		return isServiceByMail;
	}

	public void setIsServiceByMail(Boolean isServiceByMail) {
		this.isServiceByMail = isServiceByMail;
	}

	public Boolean getViaEmail() {
		return viaEmail;
	}

	public void setViaEmail(Boolean viaEmail) {
		this.viaEmail = viaEmail;
	}

	public Boolean getViaFax() {
		return viaFax;
	}

	public void setViaFax(Boolean viaFax) {
		this.viaFax = viaFax;
	}

	public Boolean getIsSelected() {
		return isSelected;
	}

	public void setIsSelected(Boolean isSelected) {
		this.isSelected = isSelected;
	}

	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getServiceBy() {
		return serviceBy;
	}

	public void setServiceBy(String serviceBy) {
		this.serviceBy = serviceBy;
	}

	public String getServiceBySentTo() {
		return serviceBySentTo;
	}

	public void setServiceBySentTo(String serviceBySentTo) {
		this.serviceBySentTo = serviceBySentTo;
	}

	public String getMailService() {
		return mailService;
	}

	public void setMailService(String mailService) {
		this.mailService = mailService;
	}
	
	

}
