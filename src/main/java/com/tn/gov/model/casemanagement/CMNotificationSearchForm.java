package com.tn.gov.model.casemanagement;

import java.io.Serializable;

public class CMNotificationSearchForm implements Serializable {

	private static final long serialVersionUID = 1L;

	private String carrierName;
	private String claimTrnNumber;
	private String cmName;
	private String dateOfInjury;
	private String emprAddId;
	private String fein;
	private String lastName;
	private String ssn;
	private String stateFileNumber;
	private String stateFileYear;
	private String dba;
	public String getDba() {
		return dba;
	}

	public void setDba(String dba) {
		this.dba = dba;
	}

	public String getCaseManagerName() {
		return caseManagerName;
	}

	public void setCaseManagerName(String caseManagerName) {
		this.caseManagerName = caseManagerName;
	}

	private String caseManagerName;
 

	public String getCarrierName() {
		return carrierName;
	}

	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}

	public String getClaimTrnNumber() {
		return claimTrnNumber;
	}

	public void setClaimTrnNumber(String claimTrnNumber) {
		this.claimTrnNumber = claimTrnNumber;
	}

	public String getCmName() {
		return cmName;
	}

	public void setCmName(String cmName) {
		this.cmName = cmName;
	}

	public String getDateOfInjury() {
		return dateOfInjury;
	}

	public void setDateOfInjury(String dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}

	public String getEmprAddId() {
		return emprAddId;
	}

	public void setEmprAddId(String emprAddId) {
		this.emprAddId = emprAddId;
	}

	public String getFein() {
		return fein;
	}

	public void setFein(String fein) {
		this.fein = fein;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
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

}