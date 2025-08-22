/**
 * 
 */
package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author cg10947
 *
 */
public class CourtOrderDetail implements Serializable {

	private static final long serialVersionUID = -1369031414570332070L;

	private Long courtOrderDtlId;
	private Long courtOrderId;
	private Long attyId;
	private String attyName;
	private Long attyType;
	private String attyTypeDesc;
	private String attyLicNo;
	private String attyAddress1;
	private String attyAddress2;
	private String attyCity;
	private String attyStateCode;
	private Integer attyZip1;
	private Integer attyZip2;
	private Long county;	
	private String userId;
	private Date createdDate;
	private String lastUpdatedBy;
	private Date lastUpdatedDate;
	private String error;
	private Boolean success;
	private String action;
	/**
	 * @return the courtOrderDtlId
	 */
	public Long getCourtOrderDtlId() {
		return courtOrderDtlId;
	}
	/**
	 * @param courtOrderDtlId the courtOrderDtlId to set
	 */
	public void setCourtOrderDtlId(Long courtOrderDtlId) {
		this.courtOrderDtlId = courtOrderDtlId;
	}
	/**
	 * @return the courtOrderId
	 */
	public Long getCourtOrderId() {
		return courtOrderId;
	}
	/**
	 * @param courtOrderId the courtOrderId to set
	 */
	public void setCourtOrderId(Long courtOrderId) {
		this.courtOrderId = courtOrderId;
	}
	/**
	 * @return the attyId
	 */
	public Long getAttyId() {
		return attyId;
	}
	/**
	 * @param attyId the attyId to set
	 */
	public void setAttyId(Long attyId) {
		this.attyId = attyId;
	}
	/**
	 * @return the attyName
	 */
	public String getAttyName() {
		return attyName;
	}
	/**
	 * @param attyName the attyName to set
	 */
	public void setAttyName(String attyName) {
		this.attyName = attyName;
	}
	/**
	 * @return the attyType
	 */
	public Long getAttyType() {
		return attyType;
	}
	/**
	 * @param attyType the attyType to set
	 */
	public void setAttyType(Long attyType) {
		this.attyType = attyType;
	}
	/**
	 * @return the attyTypeDesc
	 */
	public String getAttyTypeDesc() {
		return attyTypeDesc;
	}
	/**
	 * @param attyTypeDesc the attyTypeDesc to set
	 */
	public void setAttyTypeDesc(String attyTypeDesc) {
		this.attyTypeDesc = attyTypeDesc;
	}
	/**
	 * @return the attyLicNo
	 */
	public String getAttyLicNo() {
		return attyLicNo;
	}
	/**
	 * @param attyLicNo the attyLicNo to set
	 */
	public void setAttyLicNo(String attyLicNo) {
		this.attyLicNo = attyLicNo;
	}
	/**
	 * @return the attyAddress1
	 */
	public String getAttyAddress1() {
		return attyAddress1;
	}
	/**
	 * @param attyAddress1 the attyAddress1 to set
	 */
	public void setAttyAddress1(String attyAddress1) {
		this.attyAddress1 = attyAddress1;
	}
	/**
	 * @return the attyAddress2
	 */
	public String getAttyAddress2() {
		return attyAddress2;
	}
	/**
	 * @param attyAddress2 the attyAddress2 to set
	 */
	public void setAttyAddress2(String attyAddress2) {
		this.attyAddress2 = attyAddress2;
	}
	/**
	 * @return the attyCity
	 */
	public String getAttyCity() {
		return attyCity;
	}
	/**
	 * @param attyCity the attyCity to set
	 */
	public void setAttyCity(String attyCity) {
		this.attyCity = attyCity;
	}
	/**
	 * @return the attyStateCode
	 */
	public String getAttyStateCode() {
		return attyStateCode;
	}
	/**
	 * @param attyStateCode the attyStateCode to set
	 */
	public void setAttyStateCode(String attyStateCode) {
		this.attyStateCode = attyStateCode;
	}
	/**
	 * @return the attyZip1
	 */
	public Integer getAttyZip1() {
		return attyZip1;
	}
	/**
	 * @param attyZip1 the attyZip1 to set
	 */
	public void setAttyZip1(Integer attyZip1) {
		this.attyZip1 = attyZip1;
	}
	/**
	 * @return the attyZip2
	 */
	public Integer getAttyZip2() {
		return attyZip2;
	}
	/**
	 * @param attyZip2 the attyZip2 to set
	 */
	public void setAttyZip2(Integer attyZip2) {
		this.attyZip2 = attyZip2;
	}
	/**
	 * @return the county
	 */
	public Long getCounty() {
		return county;
	}
	/**
	 * @param county the county to set
	 */
	public void setCounty(Long county) {
		this.county = county;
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
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "CourtOrderDetail [courtOrderDtlId=" + courtOrderDtlId + ", courtOrderId=" + courtOrderId + ", attyId="
				+ attyId + ", attyName=" + attyName + ", attyType=" + attyType + ", attyTypeDesc=" + attyTypeDesc
				+ ", attyLicNo=" + attyLicNo + ", attyAddress1=" + attyAddress1 + ", attyAddress2=" + attyAddress2
				+ ", attyCity=" + attyCity + ", attyStateCode=" + attyStateCode + ", attyZip1=" + attyZip1
				+ ", attyZip2=" + attyZip2 + ", county=" + county + ", userId=" + userId + ", createdDate="
				+ createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", error="
				+ error + ", success=" + success + ", action=" + action + "]";
	}	

}
