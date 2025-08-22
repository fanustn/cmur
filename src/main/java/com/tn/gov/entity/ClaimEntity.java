package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name="ClaimEntity")
@Table(name="TNC_CT_CLM_MSTR")
public class ClaimEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="CLM_MSTR_SEQ")
	@SequenceGenerator(name="CLM_MSTR_SEQ", sequenceName="CLM_MSTR_SEQ", allocationSize=1)
	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "DCKT_NBR")
	private String docketNo;
	@Column(name = "PBD_RCV_DTE")
	private Date pbdRecDate; //date claim was submitted
	@Column(name = "DCN_RCV_DTE")
	private Date dcnRecDate;
	@Column(name = "DCN_ACK_DTE")
	private Date acknowDate;
	@Column(name = "REF_CRTE_DTE")
	private Date refCreateDate;
	@Column(name = "RSLV_DTE")
	private Date resolvedDate;
	@Column(name = "PTTN_RCV_FOR")
	private String petitionFor;
	@Column(name = "MED")
	private String mediator;

	@Column(name = "IS_RSLV")
	private String resolved;
	/*
	@Column(name = "DOCKET_STA_ID")
	private Long docketStatusId;*/
	@Column(name = "EMPL_ID")
	private String employeeId;
	@Column(name = "EMPL_ATTY_ID")
	private String employeeAttorneyId;
	
	@Column(name = "SIF_ATTY_ID")
	private String sifAttyId;
	
	@Column(name = "OMBUDS_ID")
	private String ombudsmanId;
	
	@Transient
	private String action;
	@Column(name = "DCN_CLOS_DTE")
	private Date dcnCloseDate;
	@Column(name = "DCN_CLOS_RSN")
	private String dcnCloseReason;
	@Column(name = "EMPL_RFA_ID")
	private String employeeRfaId;
/*	@Column(name = "TRL_CRT_STS")	
	private String trialCtSts;
	@Column(name = "APPL_CRT_STS")	
	private String appealCtSts;*/
	
	@Column(name = "TRIAL_CT_ASGN_JUD")	
	private String trialCtAssignedJudge;
	@Column(name = "APPL_CT_ASGN_JUD")	
	private String appealCtAssignedJudge;
	@Column(name = "DTE_ASGN_TRIAL_CT_JUD")
	private Date dateAsgnToTrCtJdg;
	@Column(name = "DTE_ASGN_APPL_CT_JUD")
	private Date dateAsgnToAplCtJdg;
	@Column(name = "APPL_RQST")
	private String applRequested;
	@Column(name = "APPL_RQST_TO_SPRM_CT")
	private String applReqToSupCt;
	@Column(name = "DTE_APPL_PKG_SEND")
	private Date dateApplPackSent;
	@Column(name = "DTE_APPL_RCV")
	private Date dateApplReceived;
	@Column(name = "DTE_TRIAL_CT_RSPN")
	private Date dateTrCtRes;
	@Column(name = "DTE_APPL_CT_RSPN")
	private Date dateAppCtRes;
	@Column(name = "DAYS_APPL_CT_TO_RSPN")
	private Long daysAppCtToRes;
	@Column(name = "DAYS_TRIAL_CT_TO_RSPN")
	private Long daysTrCtToRes;

	
/*	@Column(name = "MOST_STA_ID")
	private Long mostStatusId;*/
	
	@Column(name = "DCKT_STA_CDE")
	private String docketStatusCode;
	
	@Column(name = "MOST_STA_CDE")
	private String mostStatusCode;
	
	@Column(name = "TRIAL_STA_CDE")
	private String tcStatusCode;
	
	@Column(name = "DCN_SVE_DTE")
	private Date dcnSaveDate;
	@Column(name = "DCN_AI_SVE_DTE")
	private Date dcnAISaveDate;
	@Column(name = "DCN_SEND_OUT_DTE")
	private Date dcnSentOutDate;
	@Column(name = "DCN_AI_SEND_OUT_DTE")
	private Date dcnAISentOutDate;
	
	@Column(name = "IS_EMPL_EXST")
	private Boolean isEmployeeExists;
	@Column(name = "IS_EMPR_EXST")
	private Boolean isEmployerExists;
	@Column(name = "DTE_FRST_APPL_RCV")
	private Date dateFirstAppealReceived;
	
	@Column(name = "DCKT_REOPN_DTE")
	private Date docketReOpenDate;
	@Column(name = "DCKT_REOPN_RSN")
	private String docketReOpenReason;
	@Column(name = "DCKT_REOPN_BY")
	private String docketReOpenedBy;
	
	
	@Column(name = "TRIAL_CT_RE_ASGN_JUD")	
	private String trialCtReAssignedJudge;

	@Column(name = "DTE_RE_ASGN_TRIAL_CT_JUD")
	private Date dateReAsgnToTrCtJdg;
	
	
	
	public String getTrialCtReAssignedJudge() {
		return trialCtReAssignedJudge;
	}
	public void setTrialCtReAssignedJudge(String trialCtReAssignedJudge) {
		this.trialCtReAssignedJudge = trialCtReAssignedJudge;
	}
	public Date getDateReAsgnToTrCtJdg() {
		return dateReAsgnToTrCtJdg;
	}
	public void setDateReAsgnToTrCtJdg(Date dateReAsgnToTrCtJdg) {
		this.dateReAsgnToTrCtJdg = dateReAsgnToTrCtJdg;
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
	public Date getDateFirstAppealReceived() {
		return dateFirstAppealReceived;
	}
	public void setDateFirstAppealReceived(Date dateFirstAppealReceived) {
		this.dateFirstAppealReceived = dateFirstAppealReceived;
	}
	
	public Boolean getIsEmployeeExists() {
		return isEmployeeExists;
	}
	public void setIsEmployeeExists(Boolean isEmployeeExists) {
		this.isEmployeeExists = isEmployeeExists;
	}
	public Boolean getIsEmployerExists() {
		return isEmployerExists;
	}
	public void setIsEmployerExists(Boolean isEmployerExists) {
		this.isEmployerExists = isEmployerExists;
	}
	public String getTcStatusCode() {
		return tcStatusCode;
	}
	public Date getDcnSaveDate() {
		return dcnSaveDate;
	}
	public void setDcnSaveDate(Date dcnSaveDate) {
		this.dcnSaveDate = dcnSaveDate;
	}
	public Date getDcnAISaveDate() {
		return dcnAISaveDate;
	}
	public void setDcnAISaveDate(Date dcnAISaveDate) {
		this.dcnAISaveDate = dcnAISaveDate;
	}
	public Date getDcnSentOutDate() {
		return dcnSentOutDate;
	}
	public void setDcnSentOutDate(Date dcnSentOutDate) {
		this.dcnSentOutDate = dcnSentOutDate;
	}
	public Date getDcnAISentOutDate() {
		return dcnAISentOutDate;
	}
	public void setDcnAISentOutDate(Date dcnAISentOutDate) {
		this.dcnAISentOutDate = dcnAISentOutDate;
	}
	public void setTcStatusCode(String tcStatusCode) {
		this.tcStatusCode = tcStatusCode;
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
/*	public Long getMostStatusId() {
		return mostStatusId;
	}
	public void setMostStatusId(Long mostStatusId) {
		this.mostStatusId = mostStatusId;
	}*/
	public Date getDateAsgnToTrCtJdg() {
		return dateAsgnToTrCtJdg;
	}
	public void setDateAsgnToTrCtJdg(Date dateAsgnToTrCtJdg) {
		this.dateAsgnToTrCtJdg = dateAsgnToTrCtJdg;
	}
	public Date getDateAsgnToAplCtJdg() {
		return dateAsgnToAplCtJdg;
	}
	public void setDateAsgnToAplCtJdg(Date dateAsgnToAplCtJdg) {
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
	public Date getDateApplPackSent() {
		return dateApplPackSent;
	}
	public void setDateApplPackSent(Date dateApplPackSent) {
		this.dateApplPackSent = dateApplPackSent;
	}
	public Date getDateApplReceived() {
		return dateApplReceived;
	}
	public void setDateApplReceived(Date dateApplReceived) {
		this.dateApplReceived = dateApplReceived;
	}
	public Date getDateTrCtRes() {
		return dateTrCtRes;
	}
	public void setDateTrCtRes(Date dateTrCtRes) {
		this.dateTrCtRes = dateTrCtRes;
	}
	public Date getDateAppCtRes() {
		return dateAppCtRes;
	}
	public void setDateAppCtRes(Date dateAppCtRes) {
		this.dateAppCtRes = dateAppCtRes;
	}
	public Long getDaysAppCtToRes() {
		return daysAppCtToRes;
	}
	public void setDaysAppCtToRes(Long daysAppCtToRes) {
		this.daysAppCtToRes = daysAppCtToRes;
	}
	public Long getDaysTrCtToRes() {
		return daysTrCtToRes;
	}
	public void setDaysTrCtToRes(Long daysTrCtToRes) {
		this.daysTrCtToRes = daysTrCtToRes;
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
/*	public String getTrialCtSts() {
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
	}*/
	public String getEmployeeRfaId() {
		return employeeRfaId;
	}
	public void setEmployeeRfaId(String employeeRfaId) {
		this.employeeRfaId = employeeRfaId;
	}
	public Date getDcnCloseDate() {
		return dcnCloseDate;
	}
	public void setDcnCloseDate(Date dcnCloseDate) {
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
	public Date getDcnRecDate() {
		return dcnRecDate;
	}
	public void setDcnRecDate(Date dcnRecDate) {
		this.dcnRecDate = dcnRecDate;
	}
	public Date getAcknowDate() {
		return acknowDate;
	}
	public void setAcknowDate(Date acknowDate) {
		this.acknowDate = acknowDate;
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

	public Date getPbdRecDate() {
		return pbdRecDate;
	}
	public void setPbdRecDate(Date pbdRecDate) {
		this.pbdRecDate = pbdRecDate;
	}
	public Date getRefCreateDate() {
		return refCreateDate;
	}
	public void setRefCreateDate(Date refCreateDate) {
		this.refCreateDate = refCreateDate;
	}
	public Date getResolvedDate() {
		return resolvedDate;
	}
	public void setResolvedDate(Date resolvedDate) {
		this.resolvedDate = resolvedDate;
	}
	public String getPetitionFor() {
		return petitionFor;
	}
	public void setPetitionFor(String petitionRecFor) {
		this.petitionFor = petitionRecFor;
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
/*	public Long getDocketStatusId() {
		return docketStatusId;
	}
	public void setDocketStatusId(Long docketStatusId) {
		this.docketStatusId = docketStatusId;
	}*/
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	
	
	public String getOmbudsmanId() {
		return ombudsmanId;
	}
	public void setOmbudsmanId(String ombudsmanId) {
		this.ombudsmanId = ombudsmanId;
	}
	@Override
	public String toString() {
		return "ClaimEntity [claimId=" + claimId + ", docketNo=" + docketNo + ", pbdRecDate=" + pbdRecDate
				+ ", dcnRecDate=" + dcnRecDate + ", acknowDate=" + acknowDate + ", refCreateDate=" + refCreateDate
				+ ", resolvedDate=" + resolvedDate + ", petitionFor=" + petitionFor + ", mediator=" + mediator
				+ ", resolved=" + resolved + ", employeeId=" + employeeId + ", employeeAttorneyId=" + employeeAttorneyId
				+ ", sifAttyId=" + sifAttyId + ", ombudsmanId=" + ombudsmanId + ", action=" + action + ", dcnCloseDate="
				+ dcnCloseDate + ", dcnCloseReason=" + dcnCloseReason + ", employeeRfaId=" + employeeRfaId
				+ ", trialCtAssignedJudge=" + trialCtAssignedJudge + ", appealCtAssignedJudge=" + appealCtAssignedJudge
				+ ", dateAsgnToTrCtJdg=" + dateAsgnToTrCtJdg + ", dateAsgnToAplCtJdg=" + dateAsgnToAplCtJdg
				+ ", applRequested=" + applRequested + ", applReqToSupCt=" + applReqToSupCt + ", dateApplPackSent="
				+ dateApplPackSent + ", dateApplReceived=" + dateApplReceived + ", dateTrCtRes=" + dateTrCtRes
				+ ", dateAppCtRes=" + dateAppCtRes + ", daysAppCtToRes=" + daysAppCtToRes + ", daysTrCtToRes="
				+ daysTrCtToRes + ", docketStatusCode=" + docketStatusCode + ", mostStatusCode=" + mostStatusCode
				+ ", tcStatusCode=" + tcStatusCode + ", dcnSaveDate=" + dcnSaveDate + ", dcnAISaveDate=" + dcnAISaveDate
				+ ", dcnSentOutDate=" + dcnSentOutDate + ", dcnAISentOutDate=" + dcnAISentOutDate
				+ ", isEmployeeExists=" + isEmployeeExists + ", isEmployerExists=" + isEmployerExists
				+ ", dateFirstAppealReceived=" + dateFirstAppealReceived + ", docketReOpenDate=" + docketReOpenDate
				+ ", docketReOpenReason=" + docketReOpenReason + ", docketReOpenedBy=" + docketReOpenedBy
				+ ", trialCtReAssignedJudge=" + trialCtReAssignedJudge + ", dateReAsgnToTrCtJdg=" + dateReAsgnToTrCtJdg
				+ "]";
	}
	
	
	
}
