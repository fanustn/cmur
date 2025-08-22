package com.tn.gov.model.coverage;

import java.io.Serializable;
import java.util.Date;

public class CoverageEDIVendor implements Serializable {

	private static final long serialVersionUID = 1L;	
	
	private Long vendorId;
	private String vendorName;
	private String vendorFein;
	private String vendorStr1;	
	private String vendorStr2;	
	private String vendorCity;	
	private String vendorState;	
	private Integer vendZip1;	
	private Integer vendZip2;	
	private String vendEmail;	
	private Integer initLoadFlag;	
	private Integer procSw;	
	private Integer zipFlg;	
	private Date closDte;	
	private String userId;	
    private Date createdDate;
	private String lastUpdatedBy;	
    private Date lastUpdatedDate;	
	private String vendorCode;
	private Integer maintainFileSeq;
	private Date lastFileProcessedDt;	
	private String action;	
	private boolean success;	
	private String error;
	/**
	 * @return the vendorId
	 */
	public Long getVendorId() {
		return vendorId;
	}
	/**
	 * @param vendorId the vendorId to set
	 */
	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}
	/**
	 * @return the vendorName
	 */
	public String getVendorName() {
		return vendorName;
	}
	/**
	 * @param vendorName the vendorName to set
	 */
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	/**
	 * @return the vendorFein
	 */
	public String getVendorFein() {
		return vendorFein;
	}
	/**
	 * @param vendorFein the vendorFein to set
	 */
	public void setVendorFein(String vendorFein) {
		this.vendorFein = vendorFein;
	}
	/**
	 * @return the vendorStr1
	 */
	public String getVendorStr1() {
		return vendorStr1;
	}
	/**
	 * @param vendorStr1 the vendorStr1 to set
	 */
	public void setVendorStr1(String vendorStr1) {
		this.vendorStr1 = vendorStr1;
	}
	/**
	 * @return the vendorStr2
	 */
	public String getVendorStr2() {
		return vendorStr2;
	}
	/**
	 * @param vendorStr2 the vendorStr2 to set
	 */
	public void setVendorStr2(String vendorStr2) {
		this.vendorStr2 = vendorStr2;
	}
	/**
	 * @return the vendorCity
	 */
	public String getVendorCity() {
		return vendorCity;
	}
	/**
	 * @param vendorCity the vendorCity to set
	 */
	public void setVendorCity(String vendorCity) {
		this.vendorCity = vendorCity;
	}
	/**
	 * @return the vendorState
	 */
	public String getVendorState() {
		return vendorState;
	}
	/**
	 * @param vendorState the vendorState to set
	 */
	public void setVendorState(String vendorState) {
		this.vendorState = vendorState;
	}
	/**
	 * @return the vendZip1
	 */
	public Integer getVendZip1() {
		return vendZip1;
	}
	/**
	 * @param vendZip1 the vendZip1 to set
	 */
	public void setVendZip1(Integer vendZip1) {
		this.vendZip1 = vendZip1;
	}
	/**
	 * @return the vendZip2
	 */
	public Integer getVendZip2() {
		return vendZip2;
	}
	/**
	 * @param vendZip2 the vendZip2 to set
	 */
	public void setVendZip2(Integer vendZip2) {
		this.vendZip2 = vendZip2;
	}
	/**
	 * @return the vendEmail
	 */
	public String getVendEmail() {
		return vendEmail;
	}
	/**
	 * @param vendEmail the vendEmail to set
	 */
	public void setVendEmail(String vendEmail) {
		this.vendEmail = vendEmail;
	}
	/**
	 * @return the initLoadFlag
	 */
	public Integer getInitLoadFlag() {
		return initLoadFlag;
	}
	/**
	 * @param initLoadFlag the initLoadFlag to set
	 */
	public void setInitLoadFlag(Integer initLoadFlag) {
		this.initLoadFlag = initLoadFlag;
	}
	/**
	 * @return the procSw
	 */
	public Integer getProcSw() {
		return procSw;
	}
	/**
	 * @param procSw the procSw to set
	 */
	public void setProcSw(Integer procSw) {
		this.procSw = procSw;
	}
	/**
	 * @return the zipFlg
	 */
	public Integer getZipFlg() {
		return zipFlg;
	}
	/**
	 * @param zipFlg the zipFlg to set
	 */
	public void setZipFlg(Integer zipFlg) {
		this.zipFlg = zipFlg;
	}
	/**
	 * @return the closDte
	 */
	public Date getClosDte() {
		return closDte;
	}
	/**
	 * @param closDte the closDte to set
	 */
	public void setClosDte(Date closDte) {
		this.closDte = closDte;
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
	 * @return the vendorCode
	 */
	public String getVendorCode() {
		return vendorCode;
	}
	/**
	 * @param vendorCode the vendorCode to set
	 */
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	/**
	 * @return the maintainFileSeq
	 */
	public Integer getMaintainFileSeq() {
		return maintainFileSeq;
	}
	/**
	 * @param maintainFileSeq the maintainFileSeq to set
	 */
	public void setMaintainFileSeq(Integer maintainFileSeq) {
		this.maintainFileSeq = maintainFileSeq;
	}
	/**
	 * @return the lastFileProcessedDt
	 */
	public Date getLastFileProcessedDt() {
		return lastFileProcessedDt;
	}
	/**
	 * @param lastFileProcessedDt the lastFileProcessedDt to set
	 */
	public void setLastFileProcessedDt(Date lastFileProcessedDt) {
		this.lastFileProcessedDt = lastFileProcessedDt;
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
	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}
	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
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
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "CoverageEDIVendor [vendorId=" + vendorId + ", vendorName=" + vendorName + ", vendorFein=" + vendorFein
				+ ", vendorStr1=" + vendorStr1 + ", vendorStr2=" + vendorStr2 + ", vendorCity=" + vendorCity
				+ ", vendorState=" + vendorState + ", vendZip1=" + vendZip1 + ", vendZip2=" + vendZip2 + ", vendEmail="
				+ vendEmail + ", initLoadFlag=" + initLoadFlag + ", procSw=" + procSw + ", zipFlg=" + zipFlg
				+ ", closDte=" + closDte + ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy="
				+ lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", vendorCode=" + vendorCode
				+ ", maintainFileSeq=" + maintainFileSeq + ", lastFileProcessedDt=" + lastFileProcessedDt + ", action="
				+ action + ", success=" + success + ", error=" + error + "]";
	}
	

	
}
