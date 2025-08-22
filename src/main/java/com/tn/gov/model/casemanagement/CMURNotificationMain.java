package com.tn.gov.model.casemanagement;

import java.util.Date;

public class CMURNotificationMain {

	private static final Long serialVersionUID = 8054592L;

	private String claimantSsn;
	private Date dateOfInjury;
	private String dba;
	private String stateFileNumber;
	private Integer stateFileYear;
	private String claimantLastName;
	private String claimTrnNumber;
	private String fein;
	private String carrierName;
	private Date recievedDate;
	private String providerName;

	public String getClaimantSsn() {
		return claimantSsn;
	}

	public void setClaimantSsn(String claimantSsn) {
		this.claimantSsn = claimantSsn;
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

	public String getStateFileNumber() {
		return stateFileNumber;
	}

	public void setStateFileNumber(String stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}

	public Integer getStateFileYear() {
		return stateFileYear;
	}

	public void setStateFileYear(Integer stateFileYear) {
		this.stateFileYear = stateFileYear;
	}

	public String getClaimantLastName() {
		return claimantLastName;
	}

	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}

	public String getClaimTrnNumber() {
		return claimTrnNumber;
	}

	public void setClaimTrnNumber(String claimTrnNumber) {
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

	public Date getRecievedDate() {
		return recievedDate;
	}

	public void setRecievedDate(Date recievedDate) {
		this.recievedDate = recievedDate;
	}

	public String getProviderName() {
		return providerName;
	}

	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}

}
