package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "URClosureTreatmentEntity")
@Table(name = "TNC_CUT_UR_CLOS_TREATMENT") 
public class URClosureTreatmentEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id
	@Column(name = "UR_CLOS_ID")
	private Long urClosureId;

	@Column(name = "OP_MEDS_IND")
	private Long outPatMedsInd;

	@Column(name = "OP_MEDS_CMNT")
	private String outPatMedsComment;

	@Column(name = "OP_MEDS_APPRV_IND")
	private Long outPatMedsApprovInd;

	@Column(name = "OP_MEDS_MOD_IND")
	private Long outPatMedsModInd;

	@Column(name = "OP_MEDS_MOD_CMNT")
	private String outPatMedsModComment;

	@Column(name = "OP_MEDS_DENY_IND")
	private Long outPatMedsDenyInd;

	@Column(name = "OP_MEDS_DENY_CMNT")
	private String outPatMedsDenyComment;

	@Column(name = "NOP_MEDS_IND")
	private Long nonOPMedsInd;

	@Column(name = "NOP_MEDS_CMNT")
	private String nonOPMedsComment;

	@Column(name = "NOP_MEDS_APPRV_IND")
	private Long nonOPMedsApproveInd;

	@Column(name = "NOP_MEDS_MOD_IND")
	private Long nonOPMedsModInd;

	@Column(name = "NOP_MEDS_MOD_CMNT")
	private String nonOPMedsModComment;

	@Column(name = "NOP_MEDS_DENY_IND")
	private Long nonOPMedsDenyInd;

	@Column(name = "NOP_MEDS_DENY_CMNT")
	private String nonOPMedsDenyComment;

	@Column(name = "THER_IND")
	private Long therapyInd;

	@Column(name = "THER_CMNT")
	private String therapyComment;

	@Column(name = "THER_PROC_ID")
	private String therapyProcId;

	@Column(name = "THER_APPRV_IND")
	private Long therapyApprInd;

	@Column(name = "THER_MOD_IND")
	private Long therapyModInd;

	@Column(name = "THER_MOD_CMNT")
	private String therapyModComment;

	@Column(name = "THER_DENY_IND")
	private Long therapyDenyInd;

	@Column(name = "THER_DENY_CMNT")
	private String therapyDenyComment;

	@Column(name = "PAIN_PROC_IND")
	private Long painProcInd;

	@Column(name = "PAIN_CMNT")
	private String painComment;

	@Column(name = "PAIN_PROC_ID")
	private Long painProcId;

	@Column(name = "PAIN_APPRV_IND")
	private Long painApprvInd;

	@Column(name = "PAIN_MOD_IND")
	private Long painModInd;

	@Column(name = "PAIN_MOD_CMNT")
	private String painModComment;

	@Column(name = "PAIN_DENY_IND")
	private Long painDenyInd;

	@Column(name = "PAIN_DENY_CMNT")
	private String painDenyComment;

	@Column(name = "ALL_PROC_IND")
	private Long allProcInd;

	@Column(name = "ALL_CMNT")
	private String allComment;

	@Column(name = "ALL_PROC_ID")
	private Long allProcId;

	@Column(name = "ALL_APPRV_IND")
	private Long allApprovInd;

	@Column(name = "ALL_MOD_IND")
	private Long allModInd;

	@Column(name = "ALL_MOD_CMNT")
	private String allModComment;

	@Column(name = "ALL_DENY_IND")
	private Long allDenyInd;

	@Column(name = "ALL_DENY_CMNT")
	private String allDenyComment;

	@Column(name = "OTH_PROC_IND")
	private Long othProcInd;

	@Column(name = "OTH_CMNT")
	private String othComment;

	@Column(name = "OTH_PROC_ID")
	private Long othProcId;

	@Column(name = "OTH_APPRV_IND")
	private Long othApprovInd;

	@Column(name = "OTH_MOD_IND")
	private Long othModInd;

	@Column(name = "OTH_MOD_CMNT")
	private String othModComment;

	@Column(name = "OTH_DENY_IND")
	private Long othDenyInd;

	@Column(name = "OTH_DENY_CMNT")
	private String othDenyComment;

	@Column(name = "INFO_IND")
	private Long infoInd;

	@Column(name = "RQST_SUB_IND")
	private Long requestSubInd;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "RQST_SUB_DTE")
	private Date requestSubDate;

	@Column(name = "RQST_RESP_IND")
	private Long requestRespInd;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "RQST_RESP_DTE")
	private Date requestRespDate;

	@Column(name = "CMNT")
	private String comment;

	@Column(name = "SUBMIT_BY")
	private String submitBy;

	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getUrClosureId() {
		return urClosureId;
	}

	public void setUrClosureId(Long urClosureId) {
		this.urClosureId = urClosureId;
	}

	public Long getOutPatMedsInd() {
		return outPatMedsInd;
	}

	public void setOutPatMedsInd(Long outPatMedsInd) {
		this.outPatMedsInd = outPatMedsInd;
	}

	public String getOutPatMedsComment() {
		return outPatMedsComment;
	}

	public void setOutPatMedsComment(String outPatMedsComment) {
		this.outPatMedsComment = outPatMedsComment;
	}

	public Long getOutPatMedsApprovInd() {
		return outPatMedsApprovInd;
	}

	public void setOutPatMedsApprovInd(Long outPatMedsApprovInd) {
		this.outPatMedsApprovInd = outPatMedsApprovInd;
	}

	public Long getOutPatMedsModInd() {
		return outPatMedsModInd;
	}

	public void setOutPatMedsModInd(Long outPatMedsModInd) {
		this.outPatMedsModInd = outPatMedsModInd;
	}

	public String getOutPatMedsModComment() {
		return outPatMedsModComment;
	}

	public void setOutPatMedsModComment(String outPatMedsModComment) {
		this.outPatMedsModComment = outPatMedsModComment;
	}

	public Long getOutPatMedsDenyInd() {
		return outPatMedsDenyInd;
	}

	public void setOutPatMedsDenyInd(Long outPatMedsDenyInd) {
		this.outPatMedsDenyInd = outPatMedsDenyInd;
	}

	public String getOutPatMedsDenyComment() {
		return outPatMedsDenyComment;
	}

	public void setOutPatMedsDenyComment(String outPatMedsDenyComment) {
		this.outPatMedsDenyComment = outPatMedsDenyComment;
	}

	public Long getNonOPMedsInd() {
		return nonOPMedsInd;
	}

	public void setNonOPMedsInd(Long nonOPMedsInd) {
		this.nonOPMedsInd = nonOPMedsInd;
	}

	public String getNonOPMedsComment() {
		return nonOPMedsComment;
	}

	public void setNonOPMedsComment(String nonOPMedsComment) {
		this.nonOPMedsComment = nonOPMedsComment;
	}

	public Long getNonOPMedsApproveInd() {
		return nonOPMedsApproveInd;
	}

	public void setNonOPMedsApproveInd(Long nonOPMedsApproveInd) {
		this.nonOPMedsApproveInd = nonOPMedsApproveInd;
	}

	public Long getNonOPMedsModInd() {
		return nonOPMedsModInd;
	}

	public void setNonOPMedsModInd(Long nonOPMedsModInd) {
		this.nonOPMedsModInd = nonOPMedsModInd;
	}

	public String getNonOPMedsModComment() {
		return nonOPMedsModComment;
	}

	public void setNonOPMedsModComment(String nonOPMedsModComment) {
		this.nonOPMedsModComment = nonOPMedsModComment;
	}

	public Long getNonOPMedsDenyInd() {
		return nonOPMedsDenyInd;
	}

	public void setNonOPMedsDenyInd(Long nonOPMedsDenyInd) {
		this.nonOPMedsDenyInd = nonOPMedsDenyInd;
	}

	public String getNonOPMedsDenyComment() {
		return nonOPMedsDenyComment;
	}

	public void setNonOPMedsDenyComment(String nonOPMedsDenyComment) {
		this.nonOPMedsDenyComment = nonOPMedsDenyComment;
	}

	public Long getTherapyInd() {
		return therapyInd;
	}

	public void setTherapyInd(Long therapyInd) {
		this.therapyInd = therapyInd;
	}

	public String getTherapyComment() {
		return therapyComment;
	}

	public void setTherapyComment(String therapyComment) {
		this.therapyComment = therapyComment;
	}

	public String getTherapyProcId() {
		return therapyProcId;
	}

	public void setTherapyProcId(String therapyProcId) {
		this.therapyProcId = therapyProcId;
	}

	public Long getTherapyApprInd() {
		return therapyApprInd;
	}

	public void setTherapyApprInd(Long therapyApprInd) {
		this.therapyApprInd = therapyApprInd;
	}

	public Long getTherapyModInd() {
		return therapyModInd;
	}

	public void setTherapyModInd(Long therapyModInd) {
		this.therapyModInd = therapyModInd;
	}

	public String getTherapyModComment() {
		return therapyModComment;
	}

	public void setTherapyModComment(String therapyModComment) {
		this.therapyModComment = therapyModComment;
	}

	public Long getTherapyDenyInd() {
		return therapyDenyInd;
	}

	public void setTherapyDenyInd(Long therapyDenyInd) {
		this.therapyDenyInd = therapyDenyInd;
	}

	public String getTherapyDenyComment() {
		return therapyDenyComment;
	}

	public void setTherapyDenyComment(String therapyDenyComment) {
		this.therapyDenyComment = therapyDenyComment;
	}

	public Long getPainProcInd() {
		return painProcInd;
	}

	public void setPainProcInd(Long painProcInd) {
		this.painProcInd = painProcInd;
	}

	public String getPainComment() {
		return painComment;
	}

	public void setPainComment(String painComment) {
		this.painComment = painComment;
	}

	public Long getPainProcId() {
		return painProcId;
	}

	public void setPainProcId(Long painProcId) {
		this.painProcId = painProcId;
	}

	public Long getPainApprvInd() {
		return painApprvInd;
	}

	public void setPainApprvInd(Long painApprvInd) {
		this.painApprvInd = painApprvInd;
	}

	public Long getPainModInd() {
		return painModInd;
	}

	public void setPainModInd(Long painModInd) {
		this.painModInd = painModInd;
	}

	public String getPainModComment() {
		return painModComment;
	}

	public void setPainModComment(String painModComment) {
		this.painModComment = painModComment;
	}

	public Long getPainDenyInd() {
		return painDenyInd;
	}

	public void setPainDenyInd(Long painDenyInd) {
		this.painDenyInd = painDenyInd;
	}

	public String getPainDenyComment() {
		return painDenyComment;
	}

	public void setPainDenyComment(String painDenyComment) {
		this.painDenyComment = painDenyComment;
	}

	public Long getAllProcInd() {
		return allProcInd;
	}

	public void setAllProcInd(Long allProcInd) {
		this.allProcInd = allProcInd;
	}

	public String getAllComment() {
		return allComment;
	}

	public void setAllComment(String allComment) {
		this.allComment = allComment;
	}

	public Long getAllProcId() {
		return allProcId;
	}

	public void setAllProcId(Long allProcId) {
		this.allProcId = allProcId;
	}

	public Long getAllApprovInd() {
		return allApprovInd;
	}

	public void setAllApprovInd(Long allApprovInd) {
		this.allApprovInd = allApprovInd;
	}

	public Long getAllModInd() {
		return allModInd;
	}

	public void setAllModInd(Long allModInd) {
		this.allModInd = allModInd;
	}

	public String getAllModComment() {
		return allModComment;
	}

	public void setAllModComment(String allModComment) {
		this.allModComment = allModComment;
	}

	public Long getAllDenyInd() {
		return allDenyInd;
	}

	public void setAllDenyInd(Long allDenyInd) {
		this.allDenyInd = allDenyInd;
	}

	public String getAllDenyComment() {
		return allDenyComment;
	}

	public void setAllDenyComment(String allDenyComment) {
		this.allDenyComment = allDenyComment;
	}

	public Long getOthProcInd() {
		return othProcInd;
	}

	public void setOthProcInd(Long othProcInd) {
		this.othProcInd = othProcInd;
	}

	public String getOthComment() {
		return othComment;
	}

	public void setOthComment(String othComment) {
		this.othComment = othComment;
	}

	public Long getOthProcId() {
		return othProcId;
	}

	public void setOthProcId(Long othProcId) {
		this.othProcId = othProcId;
	}

	public Long getOthApprovInd() {
		return othApprovInd;
	}

	public void setOthApprovInd(Long othApprovInd) {
		this.othApprovInd = othApprovInd;
	}

	public Long getOthModInd() {
		return othModInd;
	}

	public void setOthModInd(Long othModInd) {
		this.othModInd = othModInd;
	}

	public String getOthModComment() {
		return othModComment;
	}

	public void setOthModComment(String othModComment) {
		this.othModComment = othModComment;
	}

	public Long getOthDenyInd() {
		return othDenyInd;
	}

	public void setOthDenyInd(Long othDenyInd) {
		this.othDenyInd = othDenyInd;
	}

	public String getOthDenyComment() {
		return othDenyComment;
	}

	public void setOthDenyComment(String othDenyComment) {
		this.othDenyComment = othDenyComment;
	}

	public Long getInfoInd() {
		return infoInd;
	}

	public void setInfoInd(Long infoInd) {
		this.infoInd = infoInd;
	}

	public Long getRequestSubInd() {
		return requestSubInd;
	}

	public void setRequestSubInd(Long requestSubInd) {
		this.requestSubInd = requestSubInd;
	}

	public Date getRequestSubDate() {
		return requestSubDate;
	}

	public void setRequestSubDate(Date requestSubDate) {
		this.requestSubDate = requestSubDate;
	}

	public Long getRequestRespInd() {
		return requestRespInd;
	}

	public void setRequestRespInd(Long requestRespInd) {
		this.requestRespInd = requestRespInd;
	}

	public Date getRequestRespDate() {
		return requestRespDate;
	}

	public void setRequestRespDate(Date requestRespDate) {
		this.requestRespDate = requestRespDate;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getSubmitBy() {
		return submitBy;
	}

	public void setSubmitBy(String submitBy) {
		this.submitBy = submitBy;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
		this.success = success;
	}

}
