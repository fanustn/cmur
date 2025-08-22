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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "BRTRFATransEntity")
@Table(name = "TNC_BRT_RFA_TRANS")
public class BRTRFATransEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BRT_RFA_TRANS_SEQ")
	@SequenceGenerator(name="TNC_BRT_RFA_TRANS_SEQ", sequenceName="TNC_BRT_RFA_TRANS_SEQ", allocationSize=1)
	@Column(name = "RFA_ID", nullable = false)
	private Long rfaId;
	
	@Column(name = "RFA_STA", nullable = false)
	private Long rfaStatus;
	
	@Column(name = "RFA_CAT_ID", nullable = false)
	private Long rfaCatId;
	
	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;
	
	@Column(name = "ADJ_NME")
	private String adjName;
	
	@Column(name = "EMPL_REP_BY_ATTY")
	private Long employeeRepByAtty;
	
	@Column(name = "EMP_ATTY_ID")
	private Long empAttyId;
	
	@Column(name = "FIVE_OR_MORE_EMPL")
	private Long fiveOrMoreEmpl;
	
	@Column(name = "NATR_OF_INJR_ID")
	private Long natureOfInjuryId;
	
	@Column(name = "INJR_OCCR")
	private String injuryOccur;
	@Column(name = "EMPL_CMPLT_OFF_WRK")
	private Long emplCmpltOffWork;
	
	@Column(name = "EMPL_RPT_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date employeeReportedDate;
	
	@Column(name = "EMPL_RPT_TO_WHOM")
	private String employeeReportedToWhom;
	
	@Column(name = "PERS_TTL")
	private String persTtl;
	
	@Column(name = "DUR_WRK_YRS")
	private Long durationWorkYears;
	
	@Column(name = "DUR_WRK_MTHS")
	private Long durationWorkMths;
	
	@Column(name = "CNTY_OF_INJR")
	private Long countyOfInjury;
	
	@Column(name = "EMPL_CHOICE_OF_DR")
	private Long employeeChoiceOfDoctor;
	
	@Column(name = "NME_OF_DR")
	private String NameOfDoctor;
	
	@Column(name = "EMPL_ON_LDWR")
	private Long employeeOnLdwr;
	

	@Column(name = "DR_NME")
	private String doctorName;
	
	@Column(name = "REM")
	private String remark;
	
	@Column(name = "DTE_RCV")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateReceived;
	
	@Column(name = "DTE_CLOS")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateClose;
	
	@Column(name = "STFF_ID")
	private String staff;
	
	@Column(name = "AREA_OFFC_ID")
	private Long areaOffcId;
	
	@Column(name = "BR_RPT_RECD_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date brReportReceivedDate;
	
	@Column(name = "SUIT_FILE")
	private Long suitFile;
	
	@Column(name = "MMI_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date mmiDate;
	
	@Column(name = "RQST_PARTY")
	private String requestedParty;
	
	@Column(name = "SIG_IND")
	private Long sigInd;
	
	@Column(name = "RQST_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date requestedDate;
	
	@Column(name = "ST_EMP_CLM")
	private Long stEmpClaim;
	
	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date createdDate;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Transient
	private String action;
	
	@Transient
	private String success;

	public Long getRfaId() {
		return rfaId;
	}

	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}

	public Long getRfaStatus() {
		return rfaStatus;
	}

	public void setRfaStatus(Long rfaStatus) {
		this.rfaStatus = rfaStatus;
	}

	public Long getRfaCatId() {
		return rfaCatId;
	}

	public void setRfaCatId(Long rfaCatId) {
		this.rfaCatId = rfaCatId;
	}

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public String getAdjName() {
		return adjName;
	}

	public void setAdjName(String adjName) {
		this.adjName = adjName;
	}

	public Long getEmployeeRepByAtty() {
		return employeeRepByAtty;
	}

	public void setEmployeeRepByAtty(Long employeeRepByAtty) {
		this.employeeRepByAtty = employeeRepByAtty;
	}

	public Long getEmpAttyId() {
		return empAttyId;
	}

	public void setEmpAttyId(Long empAttyId) {
		this.empAttyId = empAttyId;
	}

	public Long getFiveOrMoreEmpl() {
		return fiveOrMoreEmpl;
	}

	public void setFiveOrMoreEmpl(Long fiveOrMoreEmpl) {
		this.fiveOrMoreEmpl = fiveOrMoreEmpl;
	}

	public Long getNatureOfInjuryId() {
		return natureOfInjuryId;
	}

	public void setNatureOfInjuryId(Long natureOfInjuryId) {
		this.natureOfInjuryId = natureOfInjuryId;
	}

	public String getInjuryOccur() {
		return injuryOccur;
	}

	public void setInjuryOccur(String injuryOccur) {
		this.injuryOccur = injuryOccur;
	}

	public Date getEmployeeReportedDate() {
		return employeeReportedDate;
	}

	public void setEmployeeReportedDate(Date employeeReportedDate) {
		this.employeeReportedDate = employeeReportedDate;
	}

	public String getEmployeeReportedToWhom() {
		return employeeReportedToWhom;
	}

	public void setEmployeeReportedToWhom(String employeeReportedToWhom) {
		this.employeeReportedToWhom = employeeReportedToWhom;
	}

	public String getPersTtl() {
		return persTtl;
	}

	public void setPersTtl(String persTtl) {
		this.persTtl = persTtl;
	}

	public Long getDurationWorkYears() {
		return durationWorkYears;
	}

	public void setDurationWorkYears(Long durationWorkYears) {
		this.durationWorkYears = durationWorkYears;
	}

	public Long getDurationWorkMths() {
		return durationWorkMths;
	}

	public void setDurationWorkMths(Long durationWorkMths) {
		this.durationWorkMths = durationWorkMths;
	}

	public Long getCountyOfInjury() {
		return countyOfInjury;
	}

	public void setCountyOfInjury(Long countyOfInjury) {
		this.countyOfInjury = countyOfInjury;
	}

	public Long getEmployeeChoiceOfDoctor() {
		return employeeChoiceOfDoctor;
	}

	public void setEmployeeChoiceOfDoctor(Long employeeChoiceOfDoctor) {
		this.employeeChoiceOfDoctor = employeeChoiceOfDoctor;
	}

	public String getNameOfDoctor() {
		return NameOfDoctor;
	}

	public void setNameOfDoctor(String nameOfDoctor) {
		NameOfDoctor = nameOfDoctor;
	}

	public Long getEmployeeOnLdwr() {
		return employeeOnLdwr;
	}

	public void setEmployeeOnLdwr(Long employeeOnLdwr) {
		this.employeeOnLdwr = employeeOnLdwr;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Date getDateReceived() {
		return dateReceived;
	}

	public void setDateReceived(Date dateReceived) {
		this.dateReceived = dateReceived;
	}

	public Date getDateClose() {
		return dateClose;
	}

	public void setDateClose(Date dateClose) {
		this.dateClose = dateClose;
	}

	public String getStaff() {
		return staff;
	}

	public void setStaff(String staff) {
		this.staff = staff;
	}

	public Long getAreaOffcId() {
		return areaOffcId;
	}

	public void setAreaOffcId(Long areaOffcId) {
		this.areaOffcId = areaOffcId;
	}

	public Date getBrReportReceivedDate() {
		return brReportReceivedDate;
	}

	public void setBrReportReceivedDate(Date brReportReceivedDate) {
		this.brReportReceivedDate = brReportReceivedDate;
	}

	public Long getSuitFile() {
		return suitFile;
	}

	public void setSuitFile(Long suitFile) {
		this.suitFile = suitFile;
	}

	public Date getMmiDate() {
		return mmiDate;
	}

	public void setMmiDate(Date mmiDate) {
		this.mmiDate = mmiDate;
	}

	public String getRequestedParty() {
		return requestedParty;
	}

	public void setRequestedParty(String requestedParty) {
		this.requestedParty = requestedParty;
	}

	public Long getSigInd() {
		return sigInd;
	}

	public void setSigInd(Long sigInd) {
		this.sigInd = sigInd;
	}

	public Date getRequestedDate() {
		return requestedDate;
	}

	public void setRequestedDate(Date requestedDate) {
		this.requestedDate = requestedDate;
	}

	public Long getStEmpClaim() {
		return stEmpClaim;
	}

	public void setStEmpClaim(Long stEmpClaim) {
		this.stEmpClaim = stEmpClaim;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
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

	public Long getEmplCmpltOffWork() {
		return emplCmpltOffWork;
	}

	public void setEmplCmpltOffWork(Long emplCmpltOffWork) {
		this.emplCmpltOffWork = emplCmpltOffWork;
	}

	
	

}
