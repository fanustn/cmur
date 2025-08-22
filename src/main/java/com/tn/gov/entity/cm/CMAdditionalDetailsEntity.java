package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;


@Entity(name = "CMAdditionalDetailsEntity")  
@Table(name = "TNC_CUT_CM_ADDL_DTLS")  
public class CMAdditionalDetailsEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	@Id
	@Column(name = "CM_NOTE_ID") 
	private  Long cmNoteID;
	
	@Column(name = "WHR_MTG_HLD")  
	private String whereMeetingHeld;
	
	@Column(name = "EE_NOTIFIED_ER_CM") 
	private String eeNotifiedErCm;
	
	@Column(name = "WHY_CLM_REF_CM")  
	private String whyClaimReferredToCaseManager;
	
	@Column(name = "EE_NOTE_ER_CM_IND") 	 
	private  Integer eeNoteErCmInd;
	
	@Column(name = "WHY_CLM_REF_CM_IND") 
	private  Integer whyClainReftoCmInd;	
	
    @Column(name = "OCCP_DEMANDS") 
    private  Integer occupationDemands;
	
	@Column(name = "DTE_OF_INJR_JOB")  
	private  Integer dateOfInjuryJob;
	
	@Column(name = "EE_CUR_WRK_STA") 
	private  Integer currentWorkStatus;

	@Column(name = "HIGH_GRD_COMP") 
	private  Integer highGradeComp;
	
	@Column(name = "VOC_GOAL") 
	private  Integer vocationalGoal;
	
	@Column(name = "INTERPRETER")  
	private  Integer interpreter;

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date dateCreated;
	
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;
	
	@Transient
	private String action;

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	

	public  Long getCmNoteID() {
		return cmNoteID;
	}

	public void setCmNoteID( Long cmNoteID) {
		this.cmNoteID = cmNoteID;
	}

	public String getWhereMeetingHeld() {
		return whereMeetingHeld;
	}

	public void setWhereMeetingHeld(String whereMeetingHeld) {
		this.whereMeetingHeld = whereMeetingHeld;
	}

	public String getEeNotifiedErCm() {
		return eeNotifiedErCm;
	}

	public void setEeNotifiedErCm(String eeNotifiedErCm) {
		this.eeNotifiedErCm = eeNotifiedErCm;
	}

	public String getWhyClaimReferredToCaseManager() {
		return whyClaimReferredToCaseManager;
	}

	public void setWhyClaimReferredToCaseManager(String whyClaimReferredToCaseManager) {
		this.whyClaimReferredToCaseManager = whyClaimReferredToCaseManager;
	}

	public  Integer getEeNoteErCmInd() {
		return eeNoteErCmInd;
	}

	public void setEeNoteErCmInd( Integer eeNoteErCmInd) {
		this.eeNoteErCmInd = eeNoteErCmInd;
	}

	public  Integer getWhyClainReftoCmInd() {
		return whyClainReftoCmInd;
	}

	public void setWhyClainReftoCmInd( Integer whyClainReftoCmInd) {
		this.whyClainReftoCmInd = whyClainReftoCmInd;
	}

	public  Integer getOccupationDemands() {
		return occupationDemands;
	}

	public void setOccupationDemands( Integer occupationDemands) {
		this.occupationDemands = occupationDemands;
	}

	public  Integer getDateOfInjuryJob() {
		return dateOfInjuryJob;
	}

	public void setDateOfInjuryJob( Integer dateOfInjuryJob) {
		this.dateOfInjuryJob = dateOfInjuryJob;
	}

	public  Integer getCurrentWorkStatus() {
		return currentWorkStatus;
	}

	public void setCurrentWorkStatus( Integer currentWorkStatus) {
		this.currentWorkStatus = currentWorkStatus;
	}

	public  Integer getHighGradeComp() {
		return highGradeComp;
	}

	public void setHighGradeComp( Integer highGradeComp) {
		this.highGradeComp = highGradeComp;
	}

	public  Integer getVocationalGoal() {
		return vocationalGoal;
	}

	public void setVocationalGoal( Integer vocationalGoal) {
		this.vocationalGoal = vocationalGoal;
	}

	public  Integer getInterpreter() {
		return interpreter;
	}

	public void setInterpreter( Integer interpreter) {
		this.interpreter = interpreter;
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
	
	@Override
	public String toString() {
		return "CMAdditionalDetailsEntity [cmNoteID=" + cmNoteID + ", whereMeetingHeld=" + whereMeetingHeld
				+ ", eeNotifiedErCm=" + eeNotifiedErCm + ", whyClaimReferredToCaseManager="
				+ whyClaimReferredToCaseManager + ", eeNoteErCmInd=" + eeNoteErCmInd + ", whyClainReftoCmInd="
				+ whyClainReftoCmInd + ", occupationDemands=" + occupationDemands + ", dateOfInjuryJob="
				+ dateOfInjuryJob + ", currentWorkStatus=" + currentWorkStatus + ", highGradeComp=" + highGradeComp
				+ ", vocationalGoal=" + vocationalGoal + ", interpreter=" + interpreter + ", userId=" + userId
				+ ", dateCreated=" + dateCreated + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", action=" + action + "]";
	}
	
	
}