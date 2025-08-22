package com.tn.gov.entity;

import java.io.Serializable;
import java.sql.Blob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "AttachmentEntity")
@Table(name = "TNC_CT_ATCH_MSTR")
public class AttachmentEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 7878486973024947621L;

	
	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "DCKT_NBR")
	private String docketNo;
	@Column(name = "ST_FILE_NBR")
	private String stateFileNumber;
	@Column(name = "ST_FILE_YR")
	private String stateFileYear;
	@Column(name = "RFA_ID")
	private String rfaId;
	@Column(name = "SSN")
	private String ssn;
	@Column(name = "DTE_OF_INJR")
	private Date dateOfInjury;
	@Column(name = "FORM_TYP")
	private String formType;
	@Column(name = "WC_TYP")
	private String wcType;
	@Column(name = "WC_SUB_TYP")
	private String wcSubType;
	@Column(name = "WC_DESC")
	private String wcDescription;
	@Id
	@Column(name = "DOCM_ID")
	private String docId;
	@Column(name = "DOCM_HASH")
	private String docHash;
	@Column(name = "UPLD_MDUL")
	private String updatedModule;
	@Column(name = "PURP")
	private String purpose;
	
	
	public String getSsn() {
		return ssn;
	}
	public void setSsn(String ssn) {
		this.ssn = ssn;
	}
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public String getDocketNo() {
		return docketNo;
	}
	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}
	public String getStateFileNumber() {
		return stateFileNumber;
	}
	public void setStateFileNumber(String stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}
	public String getStateFileYear() {
		return stateFileYear;
	}
	public void setStateFileYear(String stateFileYear) {
		this.stateFileYear = stateFileYear;
	}
	public String getRfaId() {
		return rfaId;
	}
	public void setRfaId(String rfaId) {
		this.rfaId = rfaId;
	}
	public Date getDateOfInjury() {
		return dateOfInjury;
	}
	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}
	public String getFormType() {
		return formType;
	}
	public void setFormType(String formType) {
		this.formType = formType;
	}
	public String getWcType() {
		return wcType;
	}
	public void setWcType(String wcType) {
		this.wcType = wcType;
	}
	public String getWcSubType() {
		return wcSubType;
	}
	public void setWcSubType(String wcSubType) {
		this.wcSubType = wcSubType;
	}
	public String getWcDescription() {
		return wcDescription;
	}
	public void setWcDescription(String wcDescription) {
		this.wcDescription = wcDescription;
	}
	public String getDocId() {
		return docId;
	}
	public void setDocId(String docId) {
		this.docId = docId;
	}
	public String getDocHash() {
		return docHash;
	}
	public void setDocHash(String docHash) {
		this.docHash = docHash;
	}
	public String getUpdatedModule() {
		return updatedModule;
	}
	public void setUpdatedModule(String updatedModule) {
		this.updatedModule = updatedModule;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	@Override
	public String toString() {
		return "AttachmentEntity [claimId=" + claimId + ", docketNo="
				+ docketNo + ", stateFileNumber=" + stateFileNumber
				+ ", stateFileYear=" + stateFileYear + ", rfaId=" + rfaId
				+ ", dateOfInjury=" + dateOfInjury + ", formType=" + formType
				+ ", wcType=" + wcType + ", wcSubType=" + wcSubType
				+ ", wcDescription=" + wcDescription + ", docId=" + docId
				+ ", docHash=" + docHash + ", updatedModule=" + updatedModule
				+ ", purpose=" + purpose + "]";
	}
	
	
	
}
