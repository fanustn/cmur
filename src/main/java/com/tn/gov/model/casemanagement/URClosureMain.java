package com.tn.gov.model.casemanagement;

import java.io.Serializable;
import java.util.Date;

public class URClosureMain implements Serializable {

	private static final long serialVersionUID = 8054592L;

	private Long claimantSsn;
	private Date dateOfInjury;
	private String dba;
	private String cmName;
	private Long stateFileNumber;
	private Integer stateFileYear;
	private String claimantLastName;
	private Long claimTrnNumber;
	private String fein;
	private String carrierName;
	private Date recievedDate;
	private String cmLastName;
	private Long emprAddId;
	private String providerName;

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
		return recievedDate;
	}

	public void setReceivedDate(Date recievedDate) {
		this.recievedDate = recievedDate;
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

	public Long getClaimantSsn() {
		return claimantSsn;
	}

	public void setClaimantSsn(Long claimantSsn) {
		this.claimantSsn = claimantSsn;
	}

	public String getClaimantLastName() {
		return claimantLastName;
	}

	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}

	public String getProviderName() {
		return providerName;
	}

	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}

}
