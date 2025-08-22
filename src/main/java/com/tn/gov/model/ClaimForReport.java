package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ClaimForReport implements Serializable, Comparable<ClaimForReport> {

	private static final long serialVersionUID = -8482911895861326952L;
	private Long claimId;
	private String docketNo;
	private String pbdRecDate;
	private String dcnRecDate;
	private String acknowDate;
	private String refCreateDate;
	private String resolvedDate;
	private Long daysToRes;
	private String petitionFor;
	private String mediator;
	private String resolved;
	private Long docketStatusId;
	private String docketStatusCode;
	private String docketStatusDesc;
	private Long mostStatusId;
	private String mostStatusCode;
	private String mostStatusDesc;
	
	private String tcStatusCode;
	private String tcStatusDesc;
	private String employeeId;
	private String employeeAttorneyId;
	private String action;
	private String error;
	private boolean success;
	private String createBy;
	private String updateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	private Date createDate;
	private String expireDays;
	private String sifAttyName;
	private String sifAttyId;
	private String sifAttyEmail = "";
	private String ombudsmanId;
	private String ombudsmanName;
	private String ombudsmanEmail = "";
	private String dcnCloseDate;
	private String dcnCloseReason;
	private String employeeRfaId;
	private String trialCtSts;
	private String appealCtSts;
	
	private String trialCtAssignedJudge;
	private String appealCtAssignedJudge;
	private String dateAsgnToTrCtJdg;
	private String dateAsgnToAplCtJdg;
	
	private String applRequested;
	private String applReqToSupCt;
	
	private String dateApplPackSent;
	private String dateApplReceived;
	private String dateTrCtRes;
	private String dateAppCtRes;
	private Long daysAppCtToRes;
	private Long daysTrCtToRes;
	
	private String aBlegalAssistantNames;
	private String tClegalAssistantNames;
	private String appealCtAssignedJudgeName;
	private String trialCtAssignedJudgeName;
	private String mediatorName;
	
	private String dcnSaveDate;
	private String dcnAISaveDate;
	private String dcnSentOutDate;
	private String dcnAISentOutDate;
	
	private String dateFirstAppealReceived;
	
	private Date docketReOpenDate;
	private String docketReOpenReason;
	private String docketReOpenedBy;
	
	private String docketName;
	
	private String appellant;
	
	private String appellantAttorney;
	
	private String appellee;
	
	private String appelleeAttorney;
	
	private String appelleeAppellant;
	
	private String appelleeAppellantAttorney;
	
	private String tcJudgeNameForGD;
	
	private String tcJudgeLocationForGD;
	
	private String loginUserId;
	
	
	private String employeeFirstName;
	private String employeeLastName;
	
	private List<Claim> claimList = new ArrayList<Claim> ();
	private List<ClaimForCSV> claimCSVList = new ArrayList<ClaimForCSV> ();
	
	
	public List<Claim> getClaimList() {
		return claimList;
	}

	public void setClaimList(List<Claim> claimList) {
		this.claimList = claimList;
	}

	public List<ClaimForCSV> getClaimCSVList() {
		return claimCSVList;
	}

	public void setClaimCSVList(List<ClaimForCSV> claimCSVList) {
		this.claimCSVList = claimCSVList;
	}

	public String getEmployeeFirstName() {
		return employeeFirstName;
	}

	public void setEmployeeFirstName(String employeeFirstName) {
		this.employeeFirstName = employeeFirstName;
	}

	public String getEmployeeLastName() {
		return employeeLastName;
	}

	public void setEmployeeLastName(String employeeLastName) {
		this.employeeLastName = employeeLastName;
	}

	public String getLoginUserId() {
		return loginUserId;
	}

	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
	}


	public String getAppelleeAppellant() {
		return appelleeAppellant;
	}

	public void setAppelleeAppellant(String appelleeAppellant) {
		this.appelleeAppellant = appelleeAppellant;
	}

	public String getAppelleeAppellantAttorney() {
		return appelleeAppellantAttorney;
	}

	public void setAppelleeAppellantAttorney(String appelleeAppellantAttorney) {
		this.appelleeAppellantAttorney = appelleeAppellantAttorney;
	}

	public String getTcJudgeLocationForGD() {
		return tcJudgeLocationForGD;
	}

	public void setTcJudgeLocationForGD(String tcJudgeLocationForGD) {
		this.tcJudgeLocationForGD = tcJudgeLocationForGD;
	}

	public String getTcJudgeNameForGD() {
		return tcJudgeNameForGD;
	}

	public void setTcJudgeNameForGD(String tcJudgeNameForGD) {
		this.tcJudgeNameForGD = tcJudgeNameForGD;
	}


	public String getDocketName() {
		return docketName;
	}

	public void setDocketName(String docketName) {
		this.docketName = docketName;
	}

	public String getAppellant() {
		return appellant;
	}

	public void setAppellant(String appellant) {
		this.appellant = appellant;
	}

	public String getAppellantAttorney() {
		return appellantAttorney;
	}

	public void setAppellantAttorney(String appellantAttorney) {
		this.appellantAttorney = appellantAttorney;
	}

	public String getAppellee() {
		return appellee;
	}

	public void setAppellee(String appellee) {
		this.appellee = appellee;
	}

	public String getAppelleeAttorney() {
		return appelleeAttorney;
	}

	public String getOmbudsmanId() {
		return ombudsmanId;
	}

	public void setOmbudsmanId(String ombudsmanId) {
		this.ombudsmanId = ombudsmanId;
	}

	public String getOmbudsmanName() {
		return ombudsmanName;
	}

	public void setOmbudsmanName(String ombudsmanName) {
		this.ombudsmanName = ombudsmanName;
	}

	public String getOmbudsmanEmail() {
		return ombudsmanEmail;
	}

	public void setOmbudsmanEmail(String ombudsmanEmail) {
		this.ombudsmanEmail = ombudsmanEmail;
	}

	public void setAppelleeAttorney(String appelleeAttorney) {
		this.appelleeAttorney = appelleeAttorney;
	}

	public Date getDocketReOpenDate() {
		return docketReOpenDate;
	}

	public void setDocketReOpenDate(Date docketReOpenDate) {
		this.docketReOpenDate = docketReOpenDate;
	}

	public String getDocketReOpenReason() {
		return docketReOpenReason;
	}

	public void setDocketReOpenReason(String docketReOpenReason) {
		this.docketReOpenReason = docketReOpenReason;
	}

	public String getDocketReOpenedBy() {
		return docketReOpenedBy;
	}

	public void setDocketReOpenedBy(String docketReOpenedBy) {
		this.docketReOpenedBy = docketReOpenedBy;
	}


	public String getDateFirstAppealReceived() {
		return dateFirstAppealReceived;
	}

	public void setDateFirstAppealReceived(String dateFirstAppealReceived) {
		this.dateFirstAppealReceived = dateFirstAppealReceived;
	}

	
	

	public String getMediatorName() {
		return mediatorName;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getDcnSaveDate() {
		return dcnSaveDate;
	}

	public void setMediatorName(String mediatorName) {
		this.mediatorName = mediatorName;
	}
	public void setDcnSaveDate(String dcnSaveDate) {
		this.dcnSaveDate = dcnSaveDate;
	}

	public String getDcnAISaveDate() {
		return dcnAISaveDate;
	}

	public void setDcnAISaveDate(String dcnAISaveDate) {
		this.dcnAISaveDate = dcnAISaveDate;
	}

	public String getDcnSentOutDate() {
		return dcnSentOutDate;
	}

	public void setDcnSentOutDate(String dcnSentOutDate) {
		this.dcnSentOutDate = dcnSentOutDate;
	}

	public String getDcnAISentOutDate() {
		return dcnAISentOutDate;
	}

	public void setDcnAISentOutDate(String dcnAISentOutDate) {
		this.dcnAISentOutDate = dcnAISentOutDate;
	}

	public String getAppealCtAssignedJudgeName() {
		return appealCtAssignedJudgeName;
	}

	public void setAppealCtAssignedJudgeName(String appealCtAssignedJudgeName) {
		this.appealCtAssignedJudgeName = appealCtAssignedJudgeName;
	}

	public String getTrialCtAssignedJudgeName() {
		return trialCtAssignedJudgeName;
	}

	public void setTrialCtAssignedJudgeName(String trialCtAssignedJudgeName) {
		this.trialCtAssignedJudgeName = trialCtAssignedJudgeName;
	}

	public String getTcStatusCode() {
		return tcStatusCode;
	}

	public void setTcStatusCode(String tcStatusCode) {
		this.tcStatusCode = tcStatusCode;
	}

	public String getTcStatusDesc() {
		return tcStatusDesc;
	}

	public void setTcStatusDesc(String tcStatusDesc) {
		this.tcStatusDesc = tcStatusDesc;
	}

	public String getDocketStatusCode() {
		return docketStatusCode;
	}

	public void setDocketStatusCode(String docketStatusCode) {
		this.docketStatusCode = docketStatusCode;
	}

	public String getMostStatusCode() {
		return mostStatusCode;
	}

	public void setMostStatusCode(String mostStatusCode) {
		this.mostStatusCode = mostStatusCode;
	}

	public String getMostStatusDesc() {
		return mostStatusDesc;
	}

	public void setMostStatusDesc(String mostStatusDesc) {
		this.mostStatusDesc = mostStatusDesc;
	}

	public String getaBlegalAssistantNames() {
		return aBlegalAssistantNames;
	}

	public void setaBlegalAssistantNames(String aBlegalAssistantNames) {
		this.aBlegalAssistantNames = aBlegalAssistantNames;
	}

	public String gettClegalAssistantNames() {
		return tClegalAssistantNames;
	}

	public void settClegalAssistantNames(String tClegalAssistantNames) {
		this.tClegalAssistantNames = tClegalAssistantNames;
	}


	public Long getMostStatusId() {
		return mostStatusId;
	}

	public void setMostStatusId(Long mostStatusId) {
		this.mostStatusId = mostStatusId;
	}

	public String getDateAsgnToTrCtJdg() {
		return dateAsgnToTrCtJdg;
	}

	public void setDateAsgnToTrCtJdg(String dateAsgnToTrCtJdg) {
		this.dateAsgnToTrCtJdg = dateAsgnToTrCtJdg;
	}

	public String getDateAsgnToAplCtJdg() {
		return dateAsgnToAplCtJdg;
	}

	public void setDateAsgnToAplCtJdg(String dateAsgnToAplCtJdg) {
		this.dateAsgnToAplCtJdg = dateAsgnToAplCtJdg;
	}

	public String getApplRequested() {
		return applRequested;
	}

	public void setApplRequested(String applRequested) {
		this.applRequested = applRequested;
	}

	public String getApplReqToSupCt() {
		return applReqToSupCt;
	}

	public void setApplReqToSupCt(String applReqToSupCt) {
		this.applReqToSupCt = applReqToSupCt;
	}

	public String getDateApplPackSent() {
		return dateApplPackSent;
	}

	public void setDateApplPackSent(String dateApplPackSent) {
		this.dateApplPackSent = dateApplPackSent;
	}

	public String getDateApplReceived() {
		return dateApplReceived;
	}

	public void setDateApplReceived(String dateApplReceived) {
		this.dateApplReceived = dateApplReceived;
	}

	public String getDateTrCtRes() {
		return dateTrCtRes;
	}

	public void setDateTrCtRes(String dateTrCtRes) {
		this.dateTrCtRes = dateTrCtRes;
	}

	public String getDateAppCtRes() {
		return dateAppCtRes;
	}

	public void setDateAppCtRes(String dateAppCtRes) {
		this.dateAppCtRes = dateAppCtRes;
	}

	public Long getDaysTrCtToRes() {
		return daysTrCtToRes;
	}

	public void setDaysTrCtToRes(Long daysTrCtToRes) {
		this.daysTrCtToRes = daysTrCtToRes;
	}

	public Long getDaysAppCtToRes() {
		return daysAppCtToRes;
	}

	public void setDaysAppCtToRes(Long daysAppCtToRes) {
		this.daysAppCtToRes = daysAppCtToRes;
	}

	public String getTrialCtAssignedJudge() {
		return trialCtAssignedJudge;
	}

	public void setTrialCtAssignedJudge(String trialCtAssignedJudge) {
		this.trialCtAssignedJudge = trialCtAssignedJudge;
	}

	public String getAppealCtAssignedJudge() {
		return appealCtAssignedJudge;
	}

	public void setAppealCtAssignedJudge(String appealCtAssignedJudge) {
		this.appealCtAssignedJudge = appealCtAssignedJudge;
	}

	public String getEmployeeRfaId() {
		return employeeRfaId;
	}

	public String getTrialCtSts() {
		return trialCtSts;
	}

	public void setTrialCtSts(String trialCtSts) {
		this.trialCtSts = trialCtSts;
	}

	public String getAppealCtSts() {
		return appealCtSts;
	}

	public void setAppealCtSts(String appealCtSts) {
		this.appealCtSts = appealCtSts;
	}

	public void setEmployeeRfaId(String employeeRfaId) {
		this.employeeRfaId = employeeRfaId;
	}

	public String getDcnCloseDate() {
		return dcnCloseDate;
	}

	public void setDcnCloseDate(String dcnCloseDate) {
		this.dcnCloseDate = dcnCloseDate;
	}

	public String getDcnCloseReason() {
		return dcnCloseReason;
	}

	public void setDcnCloseReason(String dcnCloseReason) {
		this.dcnCloseReason = dcnCloseReason;
	}

	public String getSifAttyId() {
		return sifAttyId;
	}

	public void setSifAttyId(String sifAttyId) {
		this.sifAttyId = sifAttyId;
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

	
	public String getPbdRecDate() {
		return pbdRecDate;
	}

	public void setPbdRecDate(String pbdRecDate) {
		this.pbdRecDate = pbdRecDate;
	}

	public String getDcnRecDate() {
		return dcnRecDate;
	}

	public void setDcnRecDate(String dcnRecDate) {
		this.dcnRecDate = dcnRecDate;
	}

	public String getAcknowDate() {
		return acknowDate;
	}

	public void setAcknowDate(String acknowDate) {
		this.acknowDate = acknowDate;
	}

	public String getRefCreateDate() {
		return refCreateDate;
	}

	public void setRefCreateDate(String refCreateDate) {
		this.refCreateDate = refCreateDate;
	}

	public String getResolvedDate() {
		return resolvedDate;
	}

	public void setResolvedDate(String resolvedDate) {
		this.resolvedDate = resolvedDate;
	}

	public Long getDaysToRes() {
		return daysToRes;
	}

	public void setDaysToRes(Long daysToRes) {
		this.daysToRes = daysToRes;
	}

	public String getPetitionFor() {
		return petitionFor;
	}
	public void setPetitionFor(String petitionFor) {
		this.petitionFor = petitionFor;
	}

	public String getMediator() {
		return mediator;
	}

	public void setMediator(String mediator) {
		this.mediator = mediator;
	}
	public String getResolved() {
		return resolved;
	}

	public void setResolved(String resolved) {
		this.resolved = resolved;
	}
	public Long getDocketStatusId() {
		return docketStatusId;
	}
	public void setDocketStatusId(Long docketStatusId) {
		this.docketStatusId = docketStatusId;
	}
	public String getDocketStatusDesc() {
		return docketStatusDesc;
	}
	public void setDocketStatusDesc(String docketStatusDesc) {
		this.docketStatusDesc = docketStatusDesc;
	}
	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeAttorneyId() {
		return employeeAttorneyId;
	}

	public void setEmployeeAttorneyId(String employeeAttorneyId) {
		this.employeeAttorneyId = employeeAttorneyId;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getExpireDays() {
		return expireDays;
	}

	public void setExpireDays(String expireDays) {
		this.expireDays = expireDays;
	}
	
	public String getSifAttyName() {
		return sifAttyName;
	}

	public void setSifAttyName(String sifAttyName) {
		this.sifAttyName = sifAttyName;
	}

	public String getSifAttyEmail() {
		return sifAttyEmail;
	}

	public void setSifAttyEmail(String sifAttyEmail) {
		this.sifAttyEmail = sifAttyEmail;
	}
	
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((aBlegalAssistantNames == null) ? 0 : aBlegalAssistantNames.hashCode());
		result = prime * result + ((acknowDate == null) ? 0 : acknowDate.hashCode());
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((appealCtAssignedJudge == null) ? 0 : appealCtAssignedJudge.hashCode());
		result = prime * result + ((appealCtAssignedJudgeName == null) ? 0 : appealCtAssignedJudgeName.hashCode());
		result = prime * result + ((appealCtSts == null) ? 0 : appealCtSts.hashCode());
		result = prime * result + ((appellant == null) ? 0 : appellant.hashCode());
		result = prime * result + ((appellantAttorney == null) ? 0 : appellantAttorney.hashCode());
		result = prime * result + ((appellee == null) ? 0 : appellee.hashCode());
		result = prime * result + ((appelleeAppellant == null) ? 0 : appelleeAppellant.hashCode());
		result = prime * result + ((appelleeAppellantAttorney == null) ? 0 : appelleeAppellantAttorney.hashCode());
		result = prime * result + ((appelleeAttorney == null) ? 0 : appelleeAttorney.hashCode());
		result = prime * result + ((applReqToSupCt == null) ? 0 : applReqToSupCt.hashCode());
		result = prime * result + ((applRequested == null) ? 0 : applRequested.hashCode());
		result = prime * result + ((claimCSVList == null) ? 0 : claimCSVList.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result + ((claimList == null) ? 0 : claimList.hashCode());
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((dateAppCtRes == null) ? 0 : dateAppCtRes.hashCode());
		result = prime * result + ((dateApplPackSent == null) ? 0 : dateApplPackSent.hashCode());
		result = prime * result + ((dateApplReceived == null) ? 0 : dateApplReceived.hashCode());
		result = prime * result + ((dateAsgnToAplCtJdg == null) ? 0 : dateAsgnToAplCtJdg.hashCode());
		result = prime * result + ((dateAsgnToTrCtJdg == null) ? 0 : dateAsgnToTrCtJdg.hashCode());
		result = prime * result + ((dateFirstAppealReceived == null) ? 0 : dateFirstAppealReceived.hashCode());
		result = prime * result + ((dateTrCtRes == null) ? 0 : dateTrCtRes.hashCode());
		result = prime * result + ((daysAppCtToRes == null) ? 0 : daysAppCtToRes.hashCode());
		result = prime * result + ((daysToRes == null) ? 0 : daysToRes.hashCode());
		result = prime * result + ((daysTrCtToRes == null) ? 0 : daysTrCtToRes.hashCode());
		result = prime * result + ((dcnAISaveDate == null) ? 0 : dcnAISaveDate.hashCode());
		result = prime * result + ((dcnAISentOutDate == null) ? 0 : dcnAISentOutDate.hashCode());
		result = prime * result + ((dcnCloseDate == null) ? 0 : dcnCloseDate.hashCode());
		result = prime * result + ((dcnCloseReason == null) ? 0 : dcnCloseReason.hashCode());
		result = prime * result + ((dcnRecDate == null) ? 0 : dcnRecDate.hashCode());
		result = prime * result + ((dcnSaveDate == null) ? 0 : dcnSaveDate.hashCode());
		result = prime * result + ((dcnSentOutDate == null) ? 0 : dcnSentOutDate.hashCode());
		result = prime * result + ((docketName == null) ? 0 : docketName.hashCode());
		result = prime * result + ((docketNo == null) ? 0 : docketNo.hashCode());
		result = prime * result + ((docketReOpenDate == null) ? 0 : docketReOpenDate.hashCode());
		result = prime * result + ((docketReOpenReason == null) ? 0 : docketReOpenReason.hashCode());
		result = prime * result + ((docketReOpenedBy == null) ? 0 : docketReOpenedBy.hashCode());
		result = prime * result + ((docketStatusCode == null) ? 0 : docketStatusCode.hashCode());
		result = prime * result + ((docketStatusDesc == null) ? 0 : docketStatusDesc.hashCode());
		result = prime * result + ((docketStatusId == null) ? 0 : docketStatusId.hashCode());
		result = prime * result + ((employeeAttorneyId == null) ? 0 : employeeAttorneyId.hashCode());
		result = prime * result + ((employeeFirstName == null) ? 0 : employeeFirstName.hashCode());
		result = prime * result + ((employeeId == null) ? 0 : employeeId.hashCode());
		result = prime * result + ((employeeLastName == null) ? 0 : employeeLastName.hashCode());
		result = prime * result + ((employeeRfaId == null) ? 0 : employeeRfaId.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((expireDays == null) ? 0 : expireDays.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((loginUserId == null) ? 0 : loginUserId.hashCode());
		result = prime * result + ((mediator == null) ? 0 : mediator.hashCode());
		result = prime * result + ((mediatorName == null) ? 0 : mediatorName.hashCode());
		result = prime * result + ((mostStatusCode == null) ? 0 : mostStatusCode.hashCode());
		result = prime * result + ((mostStatusDesc == null) ? 0 : mostStatusDesc.hashCode());
		result = prime * result + ((mostStatusId == null) ? 0 : mostStatusId.hashCode());
		result = prime * result + ((ombudsmanEmail == null) ? 0 : ombudsmanEmail.hashCode());
		result = prime * result + ((ombudsmanId == null) ? 0 : ombudsmanId.hashCode());
		result = prime * result + ((ombudsmanName == null) ? 0 : ombudsmanName.hashCode());
		result = prime * result + ((pbdRecDate == null) ? 0 : pbdRecDate.hashCode());
		result = prime * result + ((petitionFor == null) ? 0 : petitionFor.hashCode());
		result = prime * result + ((refCreateDate == null) ? 0 : refCreateDate.hashCode());
		result = prime * result + ((resolved == null) ? 0 : resolved.hashCode());
		result = prime * result + ((resolvedDate == null) ? 0 : resolvedDate.hashCode());
		result = prime * result + ((sifAttyEmail == null) ? 0 : sifAttyEmail.hashCode());
		result = prime * result + ((sifAttyId == null) ? 0 : sifAttyId.hashCode());
		result = prime * result + ((sifAttyName == null) ? 0 : sifAttyName.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result + ((tClegalAssistantNames == null) ? 0 : tClegalAssistantNames.hashCode());
		result = prime * result + ((tcJudgeLocationForGD == null) ? 0 : tcJudgeLocationForGD.hashCode());
		result = prime * result + ((tcJudgeNameForGD == null) ? 0 : tcJudgeNameForGD.hashCode());
		result = prime * result + ((tcStatusCode == null) ? 0 : tcStatusCode.hashCode());
		result = prime * result + ((tcStatusDesc == null) ? 0 : tcStatusDesc.hashCode());
		result = prime * result + ((trialCtAssignedJudge == null) ? 0 : trialCtAssignedJudge.hashCode());
		result = prime * result + ((trialCtAssignedJudgeName == null) ? 0 : trialCtAssignedJudgeName.hashCode());
		result = prime * result + ((trialCtSts == null) ? 0 : trialCtSts.hashCode());
		result = prime * result + ((updateBy == null) ? 0 : updateBy.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ClaimForReport other = (ClaimForReport) obj;
		if (aBlegalAssistantNames == null) {
			if (other.aBlegalAssistantNames != null)
				return false;
		} else if (!aBlegalAssistantNames.equals(other.aBlegalAssistantNames))
			return false;
		if (acknowDate == null) {
			if (other.acknowDate != null)
				return false;
		} else if (!acknowDate.equals(other.acknowDate))
			return false;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (appealCtAssignedJudge == null) {
			if (other.appealCtAssignedJudge != null)
				return false;
		} else if (!appealCtAssignedJudge.equals(other.appealCtAssignedJudge))
			return false;
		if (appealCtAssignedJudgeName == null) {
			if (other.appealCtAssignedJudgeName != null)
				return false;
		} else if (!appealCtAssignedJudgeName.equals(other.appealCtAssignedJudgeName))
			return false;
		if (appealCtSts == null) {
			if (other.appealCtSts != null)
				return false;
		} else if (!appealCtSts.equals(other.appealCtSts))
			return false;
		if (appellant == null) {
			if (other.appellant != null)
				return false;
		} else if (!appellant.equals(other.appellant))
			return false;
		if (appellantAttorney == null) {
			if (other.appellantAttorney != null)
				return false;
		} else if (!appellantAttorney.equals(other.appellantAttorney))
			return false;
		if (appellee == null) {
			if (other.appellee != null)
				return false;
		} else if (!appellee.equals(other.appellee))
			return false;
		if (appelleeAppellant == null) {
			if (other.appelleeAppellant != null)
				return false;
		} else if (!appelleeAppellant.equals(other.appelleeAppellant))
			return false;
		if (appelleeAppellantAttorney == null) {
			if (other.appelleeAppellantAttorney != null)
				return false;
		} else if (!appelleeAppellantAttorney.equals(other.appelleeAppellantAttorney))
			return false;
		if (appelleeAttorney == null) {
			if (other.appelleeAttorney != null)
				return false;
		} else if (!appelleeAttorney.equals(other.appelleeAttorney))
			return false;
		if (applReqToSupCt == null) {
			if (other.applReqToSupCt != null)
				return false;
		} else if (!applReqToSupCt.equals(other.applReqToSupCt))
			return false;
		if (applRequested == null) {
			if (other.applRequested != null)
				return false;
		} else if (!applRequested.equals(other.applRequested))
			return false;
		if (claimCSVList == null) {
			if (other.claimCSVList != null)
				return false;
		} else if (!claimCSVList.equals(other.claimCSVList))
			return false;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
			return false;
		if (claimList == null) {
			if (other.claimList != null)
				return false;
		} else if (!claimList.equals(other.claimList))
			return false;
		if (createBy == null) {
			if (other.createBy != null)
				return false;
		} else if (!createBy.equals(other.createBy))
			return false;
		if (createDate == null) {
			if (other.createDate != null)
				return false;
		} else if (!createDate.equals(other.createDate))
			return false;
		if (dateAppCtRes == null) {
			if (other.dateAppCtRes != null)
				return false;
		} else if (!dateAppCtRes.equals(other.dateAppCtRes))
			return false;
		if (dateApplPackSent == null) {
			if (other.dateApplPackSent != null)
				return false;
		} else if (!dateApplPackSent.equals(other.dateApplPackSent))
			return false;
		if (dateApplReceived == null) {
			if (other.dateApplReceived != null)
				return false;
		} else if (!dateApplReceived.equals(other.dateApplReceived))
			return false;
		if (dateAsgnToAplCtJdg == null) {
			if (other.dateAsgnToAplCtJdg != null)
				return false;
		} else if (!dateAsgnToAplCtJdg.equals(other.dateAsgnToAplCtJdg))
			return false;
		if (dateAsgnToTrCtJdg == null) {
			if (other.dateAsgnToTrCtJdg != null)
				return false;
		} else if (!dateAsgnToTrCtJdg.equals(other.dateAsgnToTrCtJdg))
			return false;
		if (dateFirstAppealReceived == null) {
			if (other.dateFirstAppealReceived != null)
				return false;
		} else if (!dateFirstAppealReceived.equals(other.dateFirstAppealReceived))
			return false;
		if (dateTrCtRes == null) {
			if (other.dateTrCtRes != null)
				return false;
		} else if (!dateTrCtRes.equals(other.dateTrCtRes))
			return false;
		if (daysAppCtToRes == null) {
			if (other.daysAppCtToRes != null)
				return false;
		} else if (!daysAppCtToRes.equals(other.daysAppCtToRes))
			return false;
		if (daysToRes == null) {
			if (other.daysToRes != null)
				return false;
		} else if (!daysToRes.equals(other.daysToRes))
			return false;
		if (daysTrCtToRes == null) {
			if (other.daysTrCtToRes != null)
				return false;
		} else if (!daysTrCtToRes.equals(other.daysTrCtToRes))
			return false;
		if (dcnAISaveDate == null) {
			if (other.dcnAISaveDate != null)
				return false;
		} else if (!dcnAISaveDate.equals(other.dcnAISaveDate))
			return false;
		if (dcnAISentOutDate == null) {
			if (other.dcnAISentOutDate != null)
				return false;
		} else if (!dcnAISentOutDate.equals(other.dcnAISentOutDate))
			return false;
		if (dcnCloseDate == null) {
			if (other.dcnCloseDate != null)
				return false;
		} else if (!dcnCloseDate.equals(other.dcnCloseDate))
			return false;
		if (dcnCloseReason == null) {
			if (other.dcnCloseReason != null)
				return false;
		} else if (!dcnCloseReason.equals(other.dcnCloseReason))
			return false;
		if (dcnRecDate == null) {
			if (other.dcnRecDate != null)
				return false;
		} else if (!dcnRecDate.equals(other.dcnRecDate))
			return false;
		if (dcnSaveDate == null) {
			if (other.dcnSaveDate != null)
				return false;
		} else if (!dcnSaveDate.equals(other.dcnSaveDate))
			return false;
		if (dcnSentOutDate == null) {
			if (other.dcnSentOutDate != null)
				return false;
		} else if (!dcnSentOutDate.equals(other.dcnSentOutDate))
			return false;
		if (docketName == null) {
			if (other.docketName != null)
				return false;
		} else if (!docketName.equals(other.docketName))
			return false;
		if (docketNo == null) {
			if (other.docketNo != null)
				return false;
		} else if (!docketNo.equals(other.docketNo))
			return false;
		if (docketReOpenDate == null) {
			if (other.docketReOpenDate != null)
				return false;
		} else if (!docketReOpenDate.equals(other.docketReOpenDate))
			return false;
		if (docketReOpenReason == null) {
			if (other.docketReOpenReason != null)
				return false;
		} else if (!docketReOpenReason.equals(other.docketReOpenReason))
			return false;
		if (docketReOpenedBy == null) {
			if (other.docketReOpenedBy != null)
				return false;
		} else if (!docketReOpenedBy.equals(other.docketReOpenedBy))
			return false;
		if (docketStatusCode == null) {
			if (other.docketStatusCode != null)
				return false;
		} else if (!docketStatusCode.equals(other.docketStatusCode))
			return false;
		if (docketStatusDesc == null) {
			if (other.docketStatusDesc != null)
				return false;
		} else if (!docketStatusDesc.equals(other.docketStatusDesc))
			return false;
		if (docketStatusId == null) {
			if (other.docketStatusId != null)
				return false;
		} else if (!docketStatusId.equals(other.docketStatusId))
			return false;
		if (employeeAttorneyId == null) {
			if (other.employeeAttorneyId != null)
				return false;
		} else if (!employeeAttorneyId.equals(other.employeeAttorneyId))
			return false;
		if (employeeFirstName == null) {
			if (other.employeeFirstName != null)
				return false;
		} else if (!employeeFirstName.equals(other.employeeFirstName))
			return false;
		if (employeeId == null) {
			if (other.employeeId != null)
				return false;
		} else if (!employeeId.equals(other.employeeId))
			return false;
		if (employeeLastName == null) {
			if (other.employeeLastName != null)
				return false;
		} else if (!employeeLastName.equals(other.employeeLastName))
			return false;
		if (employeeRfaId == null) {
			if (other.employeeRfaId != null)
				return false;
		} else if (!employeeRfaId.equals(other.employeeRfaId))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (expireDays == null) {
			if (other.expireDays != null)
				return false;
		} else if (!expireDays.equals(other.expireDays))
			return false;
		if (lastUpdateDate == null) {
			if (other.lastUpdateDate != null)
				return false;
		} else if (!lastUpdateDate.equals(other.lastUpdateDate))
			return false;
		if (loginUserId == null) {
			if (other.loginUserId != null)
				return false;
		} else if (!loginUserId.equals(other.loginUserId))
			return false;
		if (mediator == null) {
			if (other.mediator != null)
				return false;
		} else if (!mediator.equals(other.mediator))
			return false;
		if (mediatorName == null) {
			if (other.mediatorName != null)
				return false;
		} else if (!mediatorName.equals(other.mediatorName))
			return false;
		if (mostStatusCode == null) {
			if (other.mostStatusCode != null)
				return false;
		} else if (!mostStatusCode.equals(other.mostStatusCode))
			return false;
		if (mostStatusDesc == null) {
			if (other.mostStatusDesc != null)
				return false;
		} else if (!mostStatusDesc.equals(other.mostStatusDesc))
			return false;
		if (mostStatusId == null) {
			if (other.mostStatusId != null)
				return false;
		} else if (!mostStatusId.equals(other.mostStatusId))
			return false;
		if (ombudsmanEmail == null) {
			if (other.ombudsmanEmail != null)
				return false;
		} else if (!ombudsmanEmail.equals(other.ombudsmanEmail))
			return false;
		if (ombudsmanId == null) {
			if (other.ombudsmanId != null)
				return false;
		} else if (!ombudsmanId.equals(other.ombudsmanId))
			return false;
		if (ombudsmanName == null) {
			if (other.ombudsmanName != null)
				return false;
		} else if (!ombudsmanName.equals(other.ombudsmanName))
			return false;
		if (pbdRecDate == null) {
			if (other.pbdRecDate != null)
				return false;
		} else if (!pbdRecDate.equals(other.pbdRecDate))
			return false;
		if (petitionFor == null) {
			if (other.petitionFor != null)
				return false;
		} else if (!petitionFor.equals(other.petitionFor))
			return false;
		if (refCreateDate == null) {
			if (other.refCreateDate != null)
				return false;
		} else if (!refCreateDate.equals(other.refCreateDate))
			return false;
		if (resolved == null) {
			if (other.resolved != null)
				return false;
		} else if (!resolved.equals(other.resolved))
			return false;
		if (resolvedDate == null) {
			if (other.resolvedDate != null)
				return false;
		} else if (!resolvedDate.equals(other.resolvedDate))
			return false;
		if (sifAttyEmail == null) {
			if (other.sifAttyEmail != null)
				return false;
		} else if (!sifAttyEmail.equals(other.sifAttyEmail))
			return false;
		if (sifAttyId == null) {
			if (other.sifAttyId != null)
				return false;
		} else if (!sifAttyId.equals(other.sifAttyId))
			return false;
		if (sifAttyName == null) {
			if (other.sifAttyName != null)
				return false;
		} else if (!sifAttyName.equals(other.sifAttyName))
			return false;
		if (success != other.success)
			return false;
		if (tClegalAssistantNames == null) {
			if (other.tClegalAssistantNames != null)
				return false;
		} else if (!tClegalAssistantNames.equals(other.tClegalAssistantNames))
			return false;
		if (tcJudgeLocationForGD == null) {
			if (other.tcJudgeLocationForGD != null)
				return false;
		} else if (!tcJudgeLocationForGD.equals(other.tcJudgeLocationForGD))
			return false;
		if (tcJudgeNameForGD == null) {
			if (other.tcJudgeNameForGD != null)
				return false;
		} else if (!tcJudgeNameForGD.equals(other.tcJudgeNameForGD))
			return false;
		if (tcStatusCode == null) {
			if (other.tcStatusCode != null)
				return false;
		} else if (!tcStatusCode.equals(other.tcStatusCode))
			return false;
		if (tcStatusDesc == null) {
			if (other.tcStatusDesc != null)
				return false;
		} else if (!tcStatusDesc.equals(other.tcStatusDesc))
			return false;
		if (trialCtAssignedJudge == null) {
			if (other.trialCtAssignedJudge != null)
				return false;
		} else if (!trialCtAssignedJudge.equals(other.trialCtAssignedJudge))
			return false;
		if (trialCtAssignedJudgeName == null) {
			if (other.trialCtAssignedJudgeName != null)
				return false;
		} else if (!trialCtAssignedJudgeName.equals(other.trialCtAssignedJudgeName))
			return false;
		if (trialCtSts == null) {
			if (other.trialCtSts != null)
				return false;
		} else if (!trialCtSts.equals(other.trialCtSts))
			return false;
		if (updateBy == null) {
			if (other.updateBy != null)
				return false;
		} else if (!updateBy.equals(other.updateBy))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "ClaimForReport [claimId=" + claimId + ", docketNo=" + docketNo + ", pbdRecDate=" + pbdRecDate
				+ ", dcnRecDate=" + dcnRecDate + ", acknowDate=" + acknowDate + ", refCreateDate=" + refCreateDate
				+ ", resolvedDate=" + resolvedDate + ", daysToRes=" + daysToRes + ", petitionFor=" + petitionFor
				+ ", mediator=" + mediator + ", resolved=" + resolved + ", docketStatusId=" + docketStatusId
				+ ", docketStatusCode=" + docketStatusCode + ", docketStatusDesc=" + docketStatusDesc
				+ ", mostStatusId=" + mostStatusId + ", mostStatusCode=" + mostStatusCode + ", mostStatusDesc="
				+ mostStatusDesc + ", tcStatusCode=" + tcStatusCode + ", tcStatusDesc=" + tcStatusDesc + ", employeeId="
				+ employeeId + ", employeeAttorneyId=" + employeeAttorneyId + ", action=" + action + ", error=" + error
				+ ", success=" + success + ", createBy=" + createBy + ", updateBy=" + updateBy + ", lastUpdateDate="
				+ lastUpdateDate + ", createDate=" + createDate + ", expireDays=" + expireDays + ", sifAttyName="
				+ sifAttyName + ", sifAttyId=" + sifAttyId + ", sifAttyEmail=" + sifAttyEmail + ", ombudsmanId="
				+ ombudsmanId + ", ombudsmanName=" + ombudsmanName + ", ombudsmanEmail=" + ombudsmanEmail
				+ ", dcnCloseDate=" + dcnCloseDate + ", dcnCloseReason=" + dcnCloseReason + ", employeeRfaId="
				+ employeeRfaId + ", trialCtSts=" + trialCtSts + ", appealCtSts=" + appealCtSts
				+ ", trialCtAssignedJudge=" + trialCtAssignedJudge + ", appealCtAssignedJudge=" + appealCtAssignedJudge
				+ ", dateAsgnToTrCtJdg=" + dateAsgnToTrCtJdg + ", dateAsgnToAplCtJdg=" + dateAsgnToAplCtJdg
				+ ", applRequested=" + applRequested + ", applReqToSupCt=" + applReqToSupCt + ", dateApplPackSent="
				+ dateApplPackSent + ", dateApplReceived=" + dateApplReceived + ", dateTrCtRes=" + dateTrCtRes
				+ ", dateAppCtRes=" + dateAppCtRes + ", daysAppCtToRes=" + daysAppCtToRes + ", daysTrCtToRes="
				+ daysTrCtToRes + ", aBlegalAssistantNames=" + aBlegalAssistantNames + ", tClegalAssistantNames="
				+ tClegalAssistantNames + ", appealCtAssignedJudgeName=" + appealCtAssignedJudgeName
				+ ", trialCtAssignedJudgeName=" + trialCtAssignedJudgeName + ", mediatorName=" + mediatorName
				+ ", dcnSaveDate=" + dcnSaveDate + ", dcnAISaveDate=" + dcnAISaveDate + ", dcnSentOutDate="
				+ dcnSentOutDate + ", dcnAISentOutDate=" + dcnAISentOutDate + ", dateFirstAppealReceived="
				+ dateFirstAppealReceived + ", docketReOpenDate=" + docketReOpenDate + ", docketReOpenReason="
				+ docketReOpenReason + ", docketReOpenedBy=" + docketReOpenedBy + ", docketName=" + docketName
				+ ", appellant=" + appellant + ", appellantAttorney=" + appellantAttorney + ", appellee=" + appellee
				+ ", appelleeAttorney=" + appelleeAttorney + ", appelleeAppellant=" + appelleeAppellant
				+ ", appelleeAppellantAttorney=" + appelleeAppellantAttorney + ", tcJudgeNameForGD=" + tcJudgeNameForGD
				+ ", tcJudgeLocationForGD=" + tcJudgeLocationForGD + ", loginUserId=" + loginUserId
				+ ", employeeFirstName=" + employeeFirstName + ", employeeLastName=" + employeeLastName + ", claimList="
				+ claimList + ", claimCSVList=" + claimCSVList + "]";
	}

	@Override
	public int compareTo(ClaimForReport o) {
		return this.getClaimId().compareTo(o.getClaimId());
	}

	
	
}
