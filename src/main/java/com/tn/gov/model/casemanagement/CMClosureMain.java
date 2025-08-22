package com.tn.gov.model.casemanagement;

import java.io.Serializable;
import java.util.Date;

public class CMClosureMain implements Serializable {

	private static final long serialVersionUID = 8054592L;

	private Long ssn;
	private Date dateOfInjury;
	private String dba;
	private String cmName;
	private Long stateFileNumber;
	private Integer stateFileYear;
	private String lastName;
	private Long claimTrnNumber;
	private String fein;
	private String carrierName;
	private Date receivedDate;
	private String cmLastName;
	private Long emprAddId;
	
	
	
	
	public Long getSsn() {
		return ssn;
	}
	public void setSsn(Long ssn) {
		this.ssn = ssn;
	}
	public Date getDateOfInjury() {
		return dateOfInjury;
	}
	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}
	public String getDba() {
		return dba;
	}
	public void setDba(String dba) {
		this.dba = dba;
	}
	public String getCmName() {
		return cmName;
	}
	public void setCmName(String cmName) {
		this.cmName = cmName;
	}
	public Long getStateFileNumber() {
		return stateFileNumber;
	}
	public void setStateFileNumber(Long stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}
	public Integer getStateFileYear() {
		return stateFileYear;
	}
	public void setStateFileYear(Integer stateFileYear) {
		this.stateFileYear = stateFileYear;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public Long getClaimTrnNumber() {
		return claimTrnNumber;
	}
	public void setClaimTrnNumber(Long claimTrnNumber) {
		this.claimTrnNumber = claimTrnNumber;
	}
	public String getFein() {
		return fein;
	}
	public void setFein(String fein) {
		this.fein = fein;
	}
	public String getCarrierName() {
		return carrierName;
	}
	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}
	public Date getReceivedDate() {
		return receivedDate;
	}
	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}
	public String getCmLastName() {
		return cmLastName;
	}
	public void setCmLastName(String cmLastName) {
		this.cmLastName = cmLastName;
	}
	public Long getEmprAddId() {
		return emprAddId;
	}
	public void setEmprAddId(Long emprAddId) {
		this.emprAddId = emprAddId;
	}
	
	
	
}
