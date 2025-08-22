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

@Entity(name = "URClosureHEntity")
@Table(name = "TNC_CUT_UR_CLOSURE_H")
public class URClosureHEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "UR_CLOS_ID")
	private Long urClosureId;

	@Column(name = "CLM_TRAN_NBR")
	private Long claimTranNumber;

	@Column(name = "UR_NOTE_ID")
	private Long urNotificationId;

	@Column(name = "FAC_ID")
	private Long facId;

	@Column(name = "UR_RGST_ID")
	private Long urRegistrationId;

	@Column(name = "MED_CARE_ID")
	private Long medCareId;

	@Column(name = "SPCL_CDE")
	private String specialCode;

	@Column(name = "UR_COST")
	private Long urCost;

	@Column(name = "RVW_NME")
	private String revName;

	@Column(name = "NO_ACTN_TKEN_IND")
	private Long noActionTakenInd;

	@Column(name = "DTE_ST_RCV")
	private Date dateStateRecieved;

	@Column(name = "CNCUR_RVW_IND")
	private Long cncurReviewInd;

	@Column(name = "PHYS_THERP_RVW_IND")
	private Long physicalTherepyReviewInd;

	@Column(name = "ADMS_RVW_IND")
	private Long admaReviewInd;

	@Column(name = "CHIRO_RVW_IND")
	private Long chiroReviewInd;

	@Column(name = "RTRSPT_RVW_IND")
	private Long rtrsprReviewInd;

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Column(name = "CMNT")
	private String comment;

	@Column(name = "AT_PHYSN_ID")
	private Long atPhysicianId;

	@Column(name = "DTE_UR_RECVD")
	private Date dateUrRecieved;

	@Column(name = "DTE_EE_ATTY_ATP_NOTIFY")
	private Date dateEeAttyAtpNotifiy;

	@Column(name = "DTE_UR_RPT")
	private Date dateUrRpt;

	@Column(name = "DTE_C35A_SENT")
	private Date dateC35aSent;

	@Column(name = "TREAT_DESC")
	private String treatmentDescreption;

	@Column(name = "DIAG_CDE_CH_10")
	private String diagCodeCh10;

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

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public Long getUrNotificationId() {
		return urNotificationId;
	}

	public void setUrNotificationId(Long urNotificationId) {
		this.urNotificationId = urNotificationId;
	}

	public Long getFacId() {
		return facId;
	}

	public void setFacId(Long facId) {
		this.facId = facId;
	}

	public Long getUrRegistrationId() {
		return urRegistrationId;
	}

	public void setUrRegistrationId(Long urRegistrationId) {
		this.urRegistrationId = urRegistrationId;
	}

	public Long getMedCareId() {
		return medCareId;
	}

	public void setMedCareId(Long medCareId) {
		this.medCareId = medCareId;
	}

	public String getSpecialCode() {
		return specialCode;
	}

	public void setSpecialCode(String specialCode) {
		this.specialCode = specialCode;
	}

	public Long getUrCost() {
		return urCost;
	}

	public void setUrCost(Long urCost) {
		this.urCost = urCost;
	}

	public String getRevName() {
		return revName;
	}

	public void setRevName(String revName) {
		this.revName = revName;
	}

	public Long getNoActionTakenInd() {
		return noActionTakenInd;
	}

	public void setNoActionTakenInd(Long noActionTakenInd) {
		this.noActionTakenInd = noActionTakenInd;
	}

	public Date getDateStateRecieved() {
		return dateStateRecieved;
	}

	public void setDateStateRecieved(Date dateStateRecieved) {
		this.dateStateRecieved = dateStateRecieved;
	}

	public Long getCncurReviewInd() {
		return cncurReviewInd;
	}

	public void setCncurReviewInd(Long cncurReviewInd) {
		this.cncurReviewInd = cncurReviewInd;
	}

	public Long getPhysicalTherepyReviewInd() {
		return physicalTherepyReviewInd;
	}

	public void setPhysicalTherepyReviewInd(Long physicalTherepyReviewInd) {
		this.physicalTherepyReviewInd = physicalTherepyReviewInd;
	}

	public Long getAdmaReviewInd() {
		return admaReviewInd;
	}

	public void setAdmaReviewInd(Long admaReviewInd) {
		this.admaReviewInd = admaReviewInd;
	}

	public Long getChiroReviewInd() {
		return chiroReviewInd;
	}

	public void setChiroReviewInd(Long chiroReviewInd) {
		this.chiroReviewInd = chiroReviewInd;
	}

	public Long getRtrsprReviewInd() {
		return rtrsprReviewInd;
	}

	public void setRtrsprReviewInd(Long rtrsprReviewInd) {
		this.rtrsprReviewInd = rtrsprReviewInd;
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

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Long getAtPhysicianId() {
		return atPhysicianId;
	}

	public void setAtPhysicianId(Long atPhysicianId) {
		this.atPhysicianId = atPhysicianId;
	}

	public Date getDateUrRecieved() {
		return dateUrRecieved;
	}

	public void setDateUrRecieved(Date dateUrRecieved) {
		this.dateUrRecieved = dateUrRecieved;
	}

	public Date getDateEeAttyAtpNotifiy() {
		return dateEeAttyAtpNotifiy;
	}

	public void setDateEeAttyAtpNotifiy(Date dateEeAttyAtpNotifiy) {
		this.dateEeAttyAtpNotifiy = dateEeAttyAtpNotifiy;
	}

	public Date getDateUrRpt() {
		return dateUrRpt;
	}

	public void setDateUrRpt(Date dateUrRpt) {
		this.dateUrRpt = dateUrRpt;
	}

	public Date getDateC35aSent() {
		return dateC35aSent;
	}

	public void setDateC35aSent(Date dateC35aSent) {
		this.dateC35aSent = dateC35aSent;
	}

	public String getTreatmentDescreption() {
		return treatmentDescreption;
	}

	public void setTreatmentDescreption(String treatmentDescreption) {
		this.treatmentDescreption = treatmentDescreption;
	}

	public String getDiagCodeCh10() {
		return diagCodeCh10;
	}

	public void setDiagCodeCh10(String diagCodeCh10) {
		this.diagCodeCh10 = diagCodeCh10;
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