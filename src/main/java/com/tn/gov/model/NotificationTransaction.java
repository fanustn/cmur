package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class NotificationTransaction implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long claimId;
	
	private Long noteTransId;
	
	private Long transId;
	
	private String transModule;
	
	private byte[] noteTransaction;
	
	private String createBy;
	//@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd-MM-yyyy")
	private Date createDate;
	private String createDateStr;
	private String lastUpdateBy;
	//@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	
	private String createByName;
	
	
	
	public String getCreateByName() {
		return createByName;
	}
	public void setCreateByName(String createByName) {
		this.createByName = createByName;
	}
	public String getCreateDateStr() {
		return createDateStr;
	}
	public void setCreateDateStr(String createDateStr) {
		this.createDateStr = createDateStr;
	}
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public Long getNoteTransId() {
		return noteTransId;
	}
	public void setNoteTransId(Long noteTransId) {
		this.noteTransId = noteTransId;
	}
	public Long getTransId() {
		return transId;
	}
	public void setTransId(Long transId) {
		this.transId = transId;
	}
	public String getTransModule() {
		return transModule;
	}
	public void setTransModule(String transModule) {
		this.transModule = transModule;
	}
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public String getLastUpdateBy() {
		return lastUpdateBy;
	}
	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}
	
	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	
	
		
	public byte[] getNoteTransaction() {
		return noteTransaction;
	}
	public void setNoteTransaction(byte[] noteTransaction) {
		this.noteTransaction = noteTransaction;
	}
	@Override
	public String toString() {
		return "NotificationTransaction [claimId=" + claimId + ", noteTransId="
				+ noteTransId + ", transId=" + transId + ", transModule="
				+ transModule + ", createBy=" + createBy + ", createDate="
				+ createDate + ", lastUpdateBy=" + lastUpdateBy
				+ ", lastUpdateDate=" + lastUpdateDate + "]";
	}
	
	

}
