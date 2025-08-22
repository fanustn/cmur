package com.tn.gov.model.coverage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Transient;



public class CarrierMaster implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long carrierId;
	private Long carrierItem;
	private Integer carrierType;
	private String carrierName;
	private Long relatedCarrierId;
	private Integer commerceInsId;
	private Integer status;
    private Date originalDate;
	private String userId;
    private Date createdDate;
	private String lastUpdatedBy;
    private Date lastUpdatedDate;
	private String carrierFein;
	private String carrierSfx;	
	private Integer ediFlag;
	private Integer pocVendorId;
	private String pocVendorName;	
	private List<CarrierAddress> carrAddressList = new ArrayList<CarrierAddress>();
	private String error;
	private Boolean success;	
	private String action;
	private Date closeDate;
	/**
	 * @return the carrierId
	 */
	public Long getCarrierId() {
		return carrierId;
	}
	/**
	 * @param carrierId the carrierId to set
	 */
	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	/**
	 * @return the carrierItem
	 */
	public Long getCarrierItem() {
		return carrierItem;
	}
	/**
	 * @param carrierItem the carrierItem to set
	 */
	public void setCarrierItem(Long carrierItem) {
		this.carrierItem = carrierItem;
	}
	/**
	 * @return the carrierType
	 */
	public Integer getCarrierType() {
		return carrierType;
	}
	/**
	 * @param carrierType the carrierType to set
	 */
	public void setCarrierType(Integer carrierType) {
		this.carrierType = carrierType;
	}
	/**
	 * @return the carrierName
	 */
	public String getCarrierName() {
		return carrierName;
	}
	/**
	 * @param carrierName the carrierName to set
	 */
	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}
	/**
	 * @return the relatedCarrierId
	 */
	public Long getRelatedCarrierId() {
		return relatedCarrierId;
	}
	/**
	 * @param relatedCarrierId the relatedCarrierId to set
	 */
	public void setRelatedCarrierId(Long relatedCarrierId) {
		this.relatedCarrierId = relatedCarrierId;
	}
	/**
	 * @return the commerceInsId
	 */
	public Integer getCommerceInsId() {
		return commerceInsId;
	}
	/**
	 * @param commerceInsId the commerceInsId to set
	 */
	public void setCommerceInsId(Integer commerceInsId) {
		this.commerceInsId = commerceInsId;
	}
	/**
	 * @return the status
	 */
	public Integer getStatus() {
		return status;
	}
	/**
	 * @param status the status to set
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}
	/**
	 * @return the originalDate
	 */
	public Date getOriginalDate() {
		return originalDate;
	}
	/**
	 * @param originalDate the originalDate to set
	 */
	public void setOriginalDate(Date originalDate) {
		this.originalDate = originalDate;
	}
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}
	/**
	 * @return the createdDate
	 */
	public Date getCreatedDate() {
		return createdDate;
	}
	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	/**
	 * @return the lastUpdatedDate
	 */
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	/**
	 * @param lastUpdatedDate the lastUpdatedDate to set
	 */
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	/**
	 * @return the carrierFein
	 */
	public String getCarrierFein() {
		return carrierFein;
	}
	/**
	 * @param carrierFein the carrierFein to set
	 */
	public void setCarrierFein(String carrierFein) {
		this.carrierFein = carrierFein;
	}
	/**
	 * @return the carrierSfx
	 */
	public String getCarrierSfx() {
		return carrierSfx;
	}
	/**
	 * @param carrierSfx the carrierSfx to set
	 */
	public void setCarrierSfx(String carrierSfx) {
		this.carrierSfx = carrierSfx;
	}
	/**
	 * @return the ediFlag
	 */
	public Integer getEdiFlag() {
		return ediFlag;
	}
	/**
	 * @param ediFlag the ediFlag to set
	 */
	public void setEdiFlag(Integer ediFlag) {
		this.ediFlag = ediFlag;
	}
	/**
	 * @return the pocVendorId
	 */
	public Integer getPocVendorId() {
		return pocVendorId;
	}
	/**
	 * @param pocVendorId the pocVendorId to set
	 */
	public void setPocVendorId(Integer pocVendorId) {
		this.pocVendorId = pocVendorId;
	}
	/**
	 * @return the pocVendorName
	 */
	public String getPocVendorName() {
		return pocVendorName;
	}
	/**
	 * @param pocVendorName the pocVendorName to set
	 */
	public void setPocVendorName(String pocVendorName) {
		this.pocVendorName = pocVendorName;
	}
	/**
	 * @return the carrAddressList
	 */
	public List<CarrierAddress> getCarrAddressList() {
		return carrAddressList;
	}
	/**
	 * @param carrAddressList the carrAddressList to set
	 */
	public void setCarrAddressList(List<CarrierAddress> carrAddressList) {
		this.carrAddressList = carrAddressList;
	}
	/**
	 * @return the error
	 */
	public String getError() {
		return error;
	}
	/**
	 * @param error the error to set
	 */
	public void setError(String error) {
		this.error = error;
	}
	/**
	 * @return the success
	 */
	public Boolean getSuccess() {
		return success;
	}
	/**
	 * @param success the success to set
	 */
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}
	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}
	public Date getCloseDate() {
		return closeDate;
	}
	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "CarrierMaster [carrierId=" + carrierId + ", carrierType=" + carrierType + ", carrierName=" + carrierName
				+ ", relatedCarrierId=" + relatedCarrierId + ", commerceInsId=" + commerceInsId + ", status=" + status
				+ ", originalDate=" + originalDate + ", userId=" + userId + ", createdDate=" + createdDate
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", carrierFein="
				+ carrierFein + ", carrierSfx=" + carrierSfx + ", ediFlag=" + ediFlag + ", pocVendorId=" + pocVendorId
				+ ", pocVendorName=" + pocVendorName + ", carrAddressList=" + carrAddressList + ", error=" + error
				+ ", success=" + success + ", action=" + action + "]";
	}
	
	
	
	
}
