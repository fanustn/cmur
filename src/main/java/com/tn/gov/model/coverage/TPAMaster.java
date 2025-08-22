package com.tn.gov.model.coverage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Transient;

public class TPAMaster implements Serializable {

	private static final long serialVersionUID = 8308126628371619510L;
	private Long tpaId;
	private String tpaName;
	private String tpaFein;
	private Long relatedTPAId;
	private String userId;
	private Date createdDate;
	private String lastUpdatedBy;
	private Date lastUpdatedDate;
	private Integer ediFlag;
	private Integer status;
	private List<TPAMasterAddress> tpaAddressList = new ArrayList<TPAMasterAddress>();	
	private String error;
	private Boolean success;	
	private String action;
	private Date closeDate;
	/**
	 * @return the tpaId
	 */
	public Long getTpaId() {
		return tpaId;
	}
	/**
	 * @param tpaId the tpaId to set
	 */
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}
	/**
	 * @return the tpaName
	 */
	public String getTpaName() {
		return tpaName;
	}
	/**
	 * @param tpaName the tpaName to set
	 */
	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}
	/**
	 * @return the tpaFein
	 */
	public String getTpaFein() {
		return tpaFein;
	}
	/**
	 * @param tpaFein the tpaFein to set
	 */
	public void setTpaFein(String tpaFein) {
		this.tpaFein = tpaFein;
	}
	/**
	 * @return the relatedTPAId
	 */
	public Long getRelatedTPAId() {
		return relatedTPAId;
	}

	/**
	 * @param relatedTPAId the relatedTPAId to set
	 */
	public void setRelatedTPAId(Long relatedTPAId) {
		this.relatedTPAId = relatedTPAId;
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
	 * @return the tpaAddressList
	 */
	public List<TPAMasterAddress> getTpaAddressList() {
		return tpaAddressList;
	}
	/**
	 * @param tpaAddressList the tpaAddressList to set
	 */
	public void setTpaAddressList(List<TPAMasterAddress> tpaAddressList) {
		this.tpaAddressList = tpaAddressList;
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
		return "TPAMaster [tpaId=" + tpaId + ", tpaName=" + tpaName + ", tpaFein=" + tpaFein + ", relatedTPAId="
				+ relatedTPAId + ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy="
				+ lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", ediFlag=" + ediFlag + ", status=" + status
				+ ", tpaAddressList=" + tpaAddressList + ", error=" + error + ", success=" + success + ", action="
				+ action + "]";
	}

}
