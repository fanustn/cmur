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

@Entity(name = "ABMotionBriefEntity")
@Table(name = "TNC_AB_MTN_BRF_MSTR")
public class ABMotionBriefEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AB_MTN_BRF_SEQ")
	@SequenceGenerator(name = "AB_MTN_BRF_SEQ", sequenceName = "AB_MTN_BRF_SEQ", allocationSize = 1)
	@Column(name = "MTN_BRF_ID")
	private Long briefId;
	@Column(name = "MTN_ID")
	private Long motionId;
	@Column(name = "SCHD_ID")
	private Long scheduleId;
	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "DCKT_NBR")
	private String docketNumber;
	@Column(name = "FORM_TYP_ID")
	private Long formTypeId;
	@Column(name = "WC_TYP_ID")
	private Long wcTypeId;
	@Column(name = "WC_SUB_TYP_ID")
	private Long wcSubTypeId;
	@Column(name = "BRF_RQST_RCV_FRM", length = 50)
	private String motionRequestReceivedFrom;
	@Column(name = "BRF_RQST_RCV_FRM_ROLE", length = 50)
	private String motionRequestReceivedFromRole;
	@Column(name = "BRF_RCV_DTE")
	private Date motionReceivedDate;
	
	@Column(name = "RFA_ID")
	private Long rfaId;
	@Column(name = "ST_FILE_NBR")
	private String stateFileNo;
	@Column(name = "ST_FILE_YR")
	private String stateFileyr;
	 @Column(name = "DTE_OF_INJR")
	 private Date dateOfInjury;
	
	
	@Transient
	private String action;

	
	

	public Long getBriefId() {
		return briefId;
	}


	public void setBriefId(Long briefId) {
		this.briefId = briefId;
	}


	public Long getRfaId() {
		return rfaId;
	}


	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}


	public String getStateFileNo() {
		return stateFileNo;
	}


	public void setStateFileNo(String stateFileNo) {
		this.stateFileNo = stateFileNo;
	}


	public String getStateFileyr() {
		return stateFileyr;
	}


	public void setStateFileyr(String stateFileyr) {
		this.stateFileyr = stateFileyr;
	}


	public Date getDateOfInjury() {
		return dateOfInjury;
	}


	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}


	public Long getMotionId() {
		return motionId;
	}


	public void setMotionId(Long motionId) {
		this.motionId = motionId;
	}


	public Long getScheduleId() {
		return scheduleId;
	}


	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}


	public Long getClaimId() {
		return claimId;
	}


	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}


	public String getDocketNumber() {
		return docketNumber;
	}


	public void setDocketNumber(String docketNumber) {
		this.docketNumber = docketNumber;
	}


	public Long getFormTypeId() {
		return formTypeId;
	}


	public void setFormTypeId(Long formTypeId) {
		this.formTypeId = formTypeId;
	}


	public Long getWcTypeId() {
		return wcTypeId;
	}


	public void setWcTypeId(Long wcTypeId) {
		this.wcTypeId = wcTypeId;
	}


	public Long getWcSubTypeId() {
		return wcSubTypeId;
	}


	public void setWcSubTypeId(Long wcSubTypeId) {
		this.wcSubTypeId = wcSubTypeId;
	}


	


	public String getMotionRequestReceivedFrom() {
		return motionRequestReceivedFrom;
	}


	public void setMotionRequestReceivedFrom(String motionRequestReceivedFrom) {
		this.motionRequestReceivedFrom = motionRequestReceivedFrom;
	}


	public String getMotionRequestReceivedFromRole() {
		return motionRequestReceivedFromRole;
	}


	public void setMotionRequestReceivedFromRole(
			String motionRequestReceivedFromRole) {
		this.motionRequestReceivedFromRole = motionRequestReceivedFromRole;
	}


	public Date getMotionReceivedDate() {
		return motionReceivedDate;
	}


	public void setMotionReceivedDate(Date motionReceivedDate) {
		this.motionReceivedDate = motionReceivedDate;
	}


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;

	}


	@Override
	public String toString() {
		return "ABMotionEntity [motionId=" + motionId + ", scheduleId="
				+ scheduleId + ", claimId=" + claimId + ", docketNumber="
				+ docketNumber + ", formTypeId=" + formTypeId + ", wcTypeId="
				+ wcTypeId + ", wcSubTypeId=" + wcSubTypeId
				+ ", motionRequestReceivedFrom=" + motionRequestReceivedFrom
				+ ", motionRequestReceivedFromRole="
				+ motionRequestReceivedFromRole + ", motionReceivedDate="
				+ motionReceivedDate + ", action=" + action
				+ ", getMotionId()=" + getMotionId() + ", getScheduleId()="
				+ getScheduleId() + ", getClaimId()=" + getClaimId()
				+ ", getDocketNumber()=" + getDocketNumber()
				+ ", getFormTypeId()=" + getFormTypeId() + ", getWcTypeId()="
				+ getWcTypeId() + ", getWcSubTypeId()=" + getWcSubTypeId()
				+ ", getMotionRequestReceivedFrom()="
				+ getMotionRequestReceivedFrom()
				+ ", getMotionRequestReceivedFromRole()="
				+ getMotionRequestReceivedFromRole()
				+ ", getMotionReceivedDate()=" + getMotionReceivedDate()
				+ ", getAction()=" + getAction() + ", getCreateDate()="
				+ getCreateDate() + ", getLastUpdateDate()="
				+ getLastUpdateDate() + ", getCreateBy()=" + getCreateBy()
				+ ", getLastUpdateBy()=" + getLastUpdateBy() + ", hashCode()="
				+ hashCode() + ", getClass()=" + getClass() + ", toString()="
				+ super.toString() + "]";
	}



	
	
	

	
}
	
	
	