package com.tn.gov.entity.most;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "StaffMasterEntity")
@Table(name = "TNC_BRT_BR_STAFF_MASTER")
public class StaffMasterEntity implements Serializable {

	private static final long serialVersionUID = 616955989162072868L;

	
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BRT_BR_STAFF_MSTR_SEQ")
	//@SequenceGenerator(name="TNC_BRT_BR_STAFF_MSTR_SEQ", sequenceName="TNC_BRT_BR_STAFF_MSTR_SEQ", allocationSize=1)
	@Column(name = "STAFF_ID", nullable = false)
	private String staffId;
	
	@Column(name = "AREA_OFFC_ID")
	private Long areaOfficeId;
	
	@Column(name = "PSTN_ID")
	private Long positionId;

	@Column(name = "BR_STAFF_FIRST_NME")
	private String staffFirstName;
	
	@Column(name = "BR_STAFF_MID_INIT")
	private String staffMiddleInitial;
	
	@Column(name = "BR_STAFF_LAST_NME")
	private String staffLastName;

	@Column(name = "BR_STAFF_NKNME")
	private String staffKnownName;
	
	@Column(name = "PHNE_NBR")
	private Long phoneNumber;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	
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
	
	@Column(name = "STF_SEQ_NBR")
	private Long staffSequenceNumber;

	@Column(name = "NBR_CNFR")
	private Long numberConference;
	
	@Column(name = "MED_ALLWD")
	private Long medAllowed;
	
	@Column(name = "APPR_ALLWD")
	private Long apprAllowed;
	
	@Transient
	private String action;

	public String getStaffId() {
		return staffId;
	}

	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}

	public Long getAreaOfficeId() {
		return areaOfficeId;
	}

	public void setAreaOfficeId(Long areaOfficeId) {
		this.areaOfficeId = areaOfficeId;
	}

	public Long getPositionId() {
		return positionId;
	}

	public void setPositionId(Long positionId) {
		this.positionId = positionId;
	}

	public String getStaffFirstName() {
		return staffFirstName;
	}

	public void setStaffFirstName(String staffFirstName) {
		this.staffFirstName = staffFirstName;
	}

	public String getStaffMiddleInitial() {
		return staffMiddleInitial;
	}

	public void setStaffMiddleInitial(String staffMiddleInitial) {
		this.staffMiddleInitial = staffMiddleInitial;
	}

	public String getStaffLastName() {
		return staffLastName;
	}

	public void setStaffLastName(String staffLastName) {
		this.staffLastName = staffLastName;
	}

	public String getStaffKnownName() {
		return staffKnownName;
	}

	public void setStaffKnownName(String staffKnownName) {
		this.staffKnownName = staffKnownName;
	}

	public Long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Date getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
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

	public Long getStaffSequenceNumber() {
		return staffSequenceNumber;
	}

	public void setStaffSequenceNumber(Long staffSequenceNumber) {
		this.staffSequenceNumber = staffSequenceNumber;
	}

	public Long getNumberConference() {
		return numberConference;
	}

	public void setNumberConference(Long numberConference) {
		this.numberConference = numberConference;
	}

	public Long getMedAllowed() {
		return medAllowed;
	}

	public void setMedAllowed(Long medAllowed) {
		this.medAllowed = medAllowed;
	}

	public Long getApprAllowed() {
		return apprAllowed;
	}

	public void setApprAllowed(Long apprAllowed) {
		this.apprAllowed = apprAllowed;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}
	
	@Override
	public String toString() {
		return "StaffMasterEntity [staffId=" + staffId + ", areaOfficeId="
				+ areaOfficeId + ", positionId=" + positionId + ", staffFirstName=" + staffFirstName
				+ ", staffMiddleInitial=" + staffMiddleInitial + ", staffLastName=" + staffLastName 
				+ ", staffKnownName=" + staffKnownName + ", phoneNumber=" + phoneNumber
				+ ", closeDate=" + closeDate + ", userId="
				+ userId + ", dateCreated=" + dateCreated
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate 
				+ ", staffSequenceNumber=" + staffSequenceNumber + ", numberConference=" + numberConference
				+ ", medAllowed=" + medAllowed + ", apprAllowed=" + apprAllowed
				+ ", action=" + action + "]";
	}
	
}
