package com.tn.gov.model;

import java.io.Serializable;

public class AppelleeItem implements Serializable {
	private static final long serialVersionUID = -1544926228193358525L;
	private String id;
	private String name = "";
	private String role;

	private String attorneyId;
	
	private String attorneyName = "";
	
	private String attorneyRole;
	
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
	

	private String attorneyServiceBy;
	
	private String attorneyServiceBySentTo;
	
	private Boolean attorneyViaEmail = false;
	
	private Boolean attorneyViaFax = false;
	
	private String attorneyMailService;
	
	private Boolean isAttorneySelected = false;
	
	private Boolean isAttorneyServiceByMail = false;
	
	private Boolean isAttorneyEmailAvailable = false;
	
	

	public String getAttorneyId() {
		return attorneyId;
	}
	public void setAttorneyId(String attorneyId) {
		this.attorneyId = attorneyId;
	}
	public String getAttorneyName() {
		return attorneyName;
	}
	public void setAttorneyName(String attorneyName) {
		this.attorneyName = attorneyName;
	}
	public String getAttorneyRole() {
		return attorneyRole;
	}
	public void setAttorneyRole(String attorneyRole) {
		this.attorneyRole = attorneyRole;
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
	public String getMailService() {
		return mailService;
	}
	public void setMailService(String mailService) {
		this.mailService = mailService;
	}
	public Boolean getIsSelected() {
		return isSelected;
	}
	public void setIsSelected(Boolean isSelected) {
		this.isSelected = isSelected;
	}
	public Boolean getIsServiceByMail() {
		return isServiceByMail;
	}
	public void setIsServiceByMail(Boolean isServiceByMail) {
		this.isServiceByMail = isServiceByMail;
	}
	public Boolean getIsEmailAvailable() {
		return isEmailAvailable;
	}
	public void setIsEmailAvailable(Boolean isEmailAvailable) {
		this.isEmailAvailable = isEmailAvailable;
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
	public String getAttorneyServiceBy() {
		return attorneyServiceBy;
	}
	public void setAttorneyServiceBy(String attorneyServiceBy) {
		this.attorneyServiceBy = attorneyServiceBy;
	}
	public String getAttorneyServiceBySentTo() {
		return attorneyServiceBySentTo;
	}
	public void setAttorneyServiceBySentTo(String attorneyServiceBySentTo) {
		this.attorneyServiceBySentTo = attorneyServiceBySentTo;
	}
	public Boolean getAttorneyViaEmail() {
		return attorneyViaEmail;
	}
	public void setAttorneyViaEmail(Boolean attorneyViaEmail) {
		this.attorneyViaEmail = attorneyViaEmail;
	}
	public Boolean getAttorneyViaFax() {
		return attorneyViaFax;
	}
	public void setAttorneyViaFax(Boolean attorneyViaFax) {
		this.attorneyViaFax = attorneyViaFax;
	}
	public String getAttorneyMailService() {
		return attorneyMailService;
	}
	public void setAttorneyMailService(String attorneyMailService) {
		this.attorneyMailService = attorneyMailService;
	}
	public Boolean getIsAttorneySelected() {
		return isAttorneySelected;
	}
	public void setIsAttorneySelected(Boolean isAttorneySelected) {
		this.isAttorneySelected = isAttorneySelected;
	}
	public Boolean getIsAttorneyServiceByMail() {
		return isAttorneyServiceByMail;
	}
	public void setIsAttorneyServiceByMail(Boolean isAttorneyServiceByMail) {
		this.isAttorneyServiceByMail = isAttorneyServiceByMail;
	}
	public Boolean getIsAttorneyEmailAvailable() {
		return isAttorneyEmailAvailable;
	}
	public void setIsAttorneyEmailAvailable(Boolean isAttorneyEmailAvailable) {
		this.isAttorneyEmailAvailable = isAttorneyEmailAvailable;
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
	
	@Override
	public String toString() {
		return "AppelleeItem [id=" + id + ", name=" + name + ", role=" + role
				+ ", attorneyId=" + attorneyId + ", attorneyName="
				+ attorneyName + ", attorneyRole=" + attorneyRole
				+ ", serviceBy=" + serviceBy + ", serviceBySentTo="
				+ serviceBySentTo + ", viaEmail=" + viaEmail + ", viaFax="
				+ viaFax + ", mailService=" + mailService + ", isSelected="
				+ isSelected + ", isServiceByMail=" + isServiceByMail
				+ ", isEmailAvailable=" + isEmailAvailable + ", claimId="
				+ claimId + ", DocketNo=" + DocketNo + ", isAppellee="
				+ isAppellee + ", isAppellant=" + isAppellant
				+ ", attorneyServiceBy=" + attorneyServiceBy
				+ ", attorneyServiceBySentTo=" + attorneyServiceBySentTo
				+ ", attorneyViaEmail=" + attorneyViaEmail
				+ ", attorneyViaFax=" + attorneyViaFax
				+ ", attorneyMailService=" + attorneyMailService
				+ ", isAttorneySelected=" + isAttorneySelected
				+ ", isAttorneyServiceByMail=" + isAttorneyServiceByMail
				+ ", isAttorneyEmailAvailable=" + isAttorneyEmailAvailable
				+ "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((DocketNo == null) ? 0 : DocketNo.hashCode());
		result = prime * result
				+ ((attorneyId == null) ? 0 : attorneyId.hashCode());
		result = prime
				* result
				+ ((attorneyMailService == null) ? 0 : attorneyMailService
						.hashCode());
		result = prime * result
				+ ((attorneyName == null) ? 0 : attorneyName.hashCode());
		result = prime * result
				+ ((attorneyRole == null) ? 0 : attorneyRole.hashCode());
		result = prime
				* result
				+ ((attorneyServiceBy == null) ? 0 : attorneyServiceBy
						.hashCode());
		result = prime
				* result
				+ ((attorneyServiceBySentTo == null) ? 0
						: attorneyServiceBySentTo.hashCode());
		result = prime
				* result
				+ ((attorneyViaEmail == null) ? 0 : attorneyViaEmail.hashCode());
		result = prime * result
				+ ((attorneyViaFax == null) ? 0 : attorneyViaFax.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result
				+ ((isAppellant == null) ? 0 : isAppellant.hashCode());
		result = prime * result
				+ ((isAppellee == null) ? 0 : isAppellee.hashCode());
		result = prime
				* result
				+ ((isAttorneyEmailAvailable == null) ? 0
						: isAttorneyEmailAvailable.hashCode());
		result = prime
				* result
				+ ((isAttorneySelected == null) ? 0 : isAttorneySelected
						.hashCode());
		result = prime
				* result
				+ ((isAttorneyServiceByMail == null) ? 0
						: isAttorneyServiceByMail.hashCode());
		result = prime
				* result
				+ ((isEmailAvailable == null) ? 0 : isEmailAvailable.hashCode());
		result = prime * result
				+ ((isSelected == null) ? 0 : isSelected.hashCode());
		result = prime * result
				+ ((isServiceByMail == null) ? 0 : isServiceByMail.hashCode());
		result = prime * result
				+ ((mailService == null) ? 0 : mailService.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result + ((role == null) ? 0 : role.hashCode());
		result = prime * result
				+ ((serviceBy == null) ? 0 : serviceBy.hashCode());
		result = prime * result
				+ ((serviceBySentTo == null) ? 0 : serviceBySentTo.hashCode());
		result = prime * result
				+ ((viaEmail == null) ? 0 : viaEmail.hashCode());
		result = prime * result + ((viaFax == null) ? 0 : viaFax.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AppelleeItem other = (AppelleeItem) obj;
		if (DocketNo == null) {
			if (other.DocketNo != null)
				return false;
		} else if (!DocketNo.equals(other.DocketNo))
			return false;
		if (attorneyId == null) {
			if (other.attorneyId != null)
				return false;
		} else if (!attorneyId.equals(other.attorneyId))
			return false;
		if (attorneyMailService == null) {
			if (other.attorneyMailService != null)
				return false;
		} else if (!attorneyMailService.equals(other.attorneyMailService))
			return false;
		if (attorneyName == null) {
			if (other.attorneyName != null)
				return false;
		} else if (!attorneyName.equals(other.attorneyName))
			return false;
		if (attorneyRole == null) {
			if (other.attorneyRole != null)
				return false;
		} else if (!attorneyRole.equals(other.attorneyRole))
			return false;
		if (attorneyServiceBy == null) {
			if (other.attorneyServiceBy != null)
				return false;
		} else if (!attorneyServiceBy.equals(other.attorneyServiceBy))
			return false;
		if (attorneyServiceBySentTo == null) {
			if (other.attorneyServiceBySentTo != null)
				return false;
		} else if (!attorneyServiceBySentTo
				.equals(other.attorneyServiceBySentTo))
			return false;
		if (attorneyViaEmail == null) {
			if (other.attorneyViaEmail != null)
				return false;
		} else if (!attorneyViaEmail.equals(other.attorneyViaEmail))
			return false;
		if (attorneyViaFax == null) {
			if (other.attorneyViaFax != null)
				return false;
		} else if (!attorneyViaFax.equals(other.attorneyViaFax))
			return false;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (isAppellant == null) {
			if (other.isAppellant != null)
				return false;
		} else if (!isAppellant.equals(other.isAppellant))
			return false;
		if (isAppellee == null) {
			if (other.isAppellee != null)
				return false;
		} else if (!isAppellee.equals(other.isAppellee))
			return false;
		if (isAttorneyEmailAvailable == null) {
			if (other.isAttorneyEmailAvailable != null)
				return false;
		} else if (!isAttorneyEmailAvailable
				.equals(other.isAttorneyEmailAvailable))
			return false;
		if (isAttorneySelected == null) {
			if (other.isAttorneySelected != null)
				return false;
		} else if (!isAttorneySelected.equals(other.isAttorneySelected))
			return false;
		if (isAttorneyServiceByMail == null) {
			if (other.isAttorneyServiceByMail != null)
				return false;
		} else if (!isAttorneyServiceByMail
				.equals(other.isAttorneyServiceByMail))
			return false;
		if (isEmailAvailable == null) {
			if (other.isEmailAvailable != null)
				return false;
		} else if (!isEmailAvailable.equals(other.isEmailAvailable))
			return false;
		if (isSelected == null) {
			if (other.isSelected != null)
				return false;
		} else if (!isSelected.equals(other.isSelected))
			return false;
		if (isServiceByMail == null) {
			if (other.isServiceByMail != null)
				return false;
		} else if (!isServiceByMail.equals(other.isServiceByMail))
			return false;
		if (mailService == null) {
			if (other.mailService != null)
				return false;
		} else if (!mailService.equals(other.mailService))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (role == null) {
			if (other.role != null)
				return false;
		} else if (!role.equals(other.role))
			return false;
		if (serviceBy == null) {
			if (other.serviceBy != null)
				return false;
		} else if (!serviceBy.equals(other.serviceBy))
			return false;
		if (serviceBySentTo == null) {
			if (other.serviceBySentTo != null)
				return false;
		} else if (!serviceBySentTo.equals(other.serviceBySentTo))
			return false;
		if (viaEmail == null) {
			if (other.viaEmail != null)
				return false;
		} else if (!viaEmail.equals(other.viaEmail))
			return false;
		if (viaFax == null) {
			if (other.viaFax != null)
				return false;
		} else if (!viaFax.equals(other.viaFax))
			return false;
		return true;
	}

	
}
