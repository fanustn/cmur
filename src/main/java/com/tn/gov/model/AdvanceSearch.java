package com.tn.gov.model;

import java.io.Serializable;

public class AdvanceSearch implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String docketNo;
	
	private String docketStatusCode;
	
	private String mostStatusCode;
	
	private String tcStatusCode;
	
	private String pbdRecDateFrom;
	
	private String pbdRecDateTo;
	
	private String dcnRecDateFrom;
	
	private String dcnRecDateTo;
	private String[] trialCtAssignedJudge;
	
	
	private String[] appealCtAssignedJudge;
	
	private String tcAssignedJudgeDatefrom;
	
	private String tcAssignedJudgeDateTo;
	
	private String abAssignedJudgeDatefrom;
	
	private String abAssignedJudgeDateTo;
	
	private String loginUserId;
	
	private String moduleName;
	
	private String actAs;
	
	private String moduleRole;
	
	
	

	public String getModuleRole() {
		return moduleRole;
	}

	public void setModuleRole(String moduleRole) {
		this.moduleRole = moduleRole;
	}

	public String getActAs() {
		return actAs;
	}

	public void setActAs(String actAs) {
		this.actAs = actAs;
	}

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	public String getLoginUserId() {
		return loginUserId;
	}

	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
	}

	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}

	public String getDocketStatusCode() {
		return docketStatusCode;
	}

	public void setDocketStatusCode(String docketStatusCode) {
		this.docketStatusCode = docketStatusCode;
	}
	
	

	public String getPbdRecDateFrom() {
		return pbdRecDateFrom;
	}

	public void setPbdRecDateFrom(String pbdRecDateFrom) {
		this.pbdRecDateFrom = pbdRecDateFrom;
	}

	public String getPbdRecDateTo() {
		return pbdRecDateTo;
	}

	public void setPbdRecDateTo(String pbdRecDateTo) {
		this.pbdRecDateTo = pbdRecDateTo;
	}
	
	

	public String getMostStatusCode() {
		return mostStatusCode;
	}

	public void setMostStatusCode(String mostStatusCode) {
		this.mostStatusCode = mostStatusCode;
	}
	
	

	public String getTcStatusCode() {
		return tcStatusCode;
	}

	public void setTcStatusCode(String tcStatusCode) {
		this.tcStatusCode = tcStatusCode;
	}
	
	

	public String getDcnRecDateFrom() {
		return dcnRecDateFrom;
	}

	public void setDcnRecDateFrom(String dcnRecDateFrom) {
		this.dcnRecDateFrom = dcnRecDateFrom;
	}

	public String getDcnRecDateTo() {
		return dcnRecDateTo;
	}

	public void setDcnRecDateTo(String dcnRecDateTo) {
		this.dcnRecDateTo = dcnRecDateTo;
	}
	
	

	public String[] getTrialCtAssignedJudge() {
		return trialCtAssignedJudge;
	}

	public void setTrialCtAssignedJudge(String[] trialCtAssignedJudge) {
		this.trialCtAssignedJudge = trialCtAssignedJudge;
	}

	public String[] getAppealCtAssignedJudge() {
		return appealCtAssignedJudge;
	}

	public void setAppealCtAssignedJudge(String[] appealCtAssignedJudge) {
		this.appealCtAssignedJudge = appealCtAssignedJudge;
	}
	
	

	public String getTcAssignedJudgeDatefrom() {
		return tcAssignedJudgeDatefrom;
	}

	public void setTcAssignedJudgeDatefrom(String tcAssignedJudgeDatefrom) {
		this.tcAssignedJudgeDatefrom = tcAssignedJudgeDatefrom;
	}

	public String getTcAssignedJudgeDateTo() {
		return tcAssignedJudgeDateTo;
	}

	public void setTcAssignedJudgeDateTo(String tcAssignedJudgeDateTo) {
		this.tcAssignedJudgeDateTo = tcAssignedJudgeDateTo;
	}

	public String getAbAssignedJudgeDatefrom() {
		return abAssignedJudgeDatefrom;
	}

	public void setAbAssignedJudgeDatefrom(String abAssignedJudgeDatefrom) {
		this.abAssignedJudgeDatefrom = abAssignedJudgeDatefrom;
	}

	public String getAbAssignedJudgeDateTo() {
		return abAssignedJudgeDateTo;
	}

	public void setAbAssignedJudgeDateTo(String abAssignedJudgeDateTo) {
		this.abAssignedJudgeDateTo = abAssignedJudgeDateTo;
	}

	@Override
	public String toString() {
		return "AdvanceSearch [docketNo=" + docketNo + ", docketStatusCode="
				+ docketStatusCode + ", mostStatusCode=" + mostStatusCode
				+ ", tcStatusCode=" + tcStatusCode + ", pbdRecDateFrom="
				+ pbdRecDateFrom + ", pbdRecDateTo=" + pbdRecDateTo
				+ ", dcnRecDateFrom=" + dcnRecDateFrom + ", dcnRecDateTo="
				+ dcnRecDateTo + ", trialCtAssignedJudge="
				+ trialCtAssignedJudge + ", appealCtAssignedJudge="
				+ appealCtAssignedJudge + ", tcAssignedJudgeDatefrom="
				+ tcAssignedJudgeDatefrom + ", tcAssignedJudgeDateTo="
				+ tcAssignedJudgeDateTo + ", abAssignedJudgeDatefrom="
				+ abAssignedJudgeDatefrom + ", abAssignedJudgeDateTo="
				+ abAssignedJudgeDateTo + ", getDocketNo()=" + getDocketNo()
				+ ", getDocketStatusCode()=" + getDocketStatusCode()
				+ ", getPbdRecDateFrom()=" + getPbdRecDateFrom()
				+ ", getPbdRecDateTo()=" + getPbdRecDateTo()
				+ ", getMostStatusCode()=" + getMostStatusCode()
				+ ", getTcStatusCode()=" + getTcStatusCode()
				+ ", getDcnRecDateFrom()=" + getDcnRecDateFrom()
				+ ", getDcnRecDateTo()=" + getDcnRecDateTo()
				+ ", getTrialCtAssignedJudge()=" + getTrialCtAssignedJudge()
				+ ", getAppealCtAssignedJudge()=" + getAppealCtAssignedJudge()
				+ ", getTcAssignedJudgeDatefrom()="
				+ getTcAssignedJudgeDatefrom()
				+ ", getTcAssignedJudgeDateTo()=" + getTcAssignedJudgeDateTo()
				+ ", getAbAssignedJudgeDatefrom()="
				+ getAbAssignedJudgeDatefrom()
				+ ", getAbAssignedJudgeDateTo()=" + getAbAssignedJudgeDateTo()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	
	


	
	
	

}
