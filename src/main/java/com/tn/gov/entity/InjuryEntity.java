package com.tn.gov.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "InjuryEntity")
@Table(name = "TNC_CLT_INJURY")
public class InjuryEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_INJR_SEQ")
	//@SequenceGenerator(name="TNC_CLT_INJR_SEQ", sequenceName="TNC_CLT_INJR_SEQ", allocationSize=1)
	@Column(name = "CLM_TRAN_NBR", nullable = false)
	private Long claimTranNumber;

	@Column(name = "CLM_SRCE")
	private String claimSource;

	@Column(name = "MDUL_ID")
	private String moduleId;

	@Column(name = "ST_FILE_NBR")
	private Long stateFileNumber;

	@Column(name = "ST_FILE_YR")
	private Integer stateFileYear;

	@Column(name = "ST_FILE_SRCE")
	private String stateFileSource;

	@Column(name = "C20_FORM_STA")
	private String c20FormStatus;

	@Column(name = "CLM_STA")
	private String ClaimStatus;

	@Column(name = "EMPR_ID")
	private Long employerId;

	@Column(name = "EMPR_ADDR_ID")
	private Long employerAddressId;

	@Column(name = "CARR_ID")
	private Long carrierId;

	@Column(name = "CARR_ADDR_ID")
	private Long carrierAddressId;

	@Column(name = "TPA_ID")
	private Long tpaId;

	@Column(name = "TPA_ADDR_ID")
	private Long tpaAddressId;

	@Column(name = "CLMNT_ID")
	private Long claimantId;

	@Column(name = "CLM_EMPR_NME")
	private String claimEmployerName;

	@Column(name = "EMPL_FRST_NME")
	private String employeeFirstName;

	@Column(name = "EMPL_MID_INIT")
	private String employeeMiddleInit;

	@Column(name = "EMPL_LAST_NME")
	private String employeeLastName;

	@Column(name = "EMPL_SSN")
	private Long employeeSSN;

	@Column(name = "EMPL_MRTL_STA")
	private Integer employeemaritalStatus;

	@Column(name = "EMPL_AGE")
	private Integer employeeAge;

	@Column(name = "EMPL_JOB_TTL")
	private String employeeJobTitle;

	@Column(name = "EMPL_DEPT")
	private String employeeDepartment;

	@Column(name = "HR_WRK_PER_DAY")
	private BigDecimal hourWorkPerDay;

	@Column(name = "HR_WRK_PER_WK")
	private BigDecimal hourWorkPerWeek;

	@Column(name = "DAYS_PER_WK")
	private Integer daysPerWeek;

	@Column(name = "WGE_PER_HR")
	private BigDecimal wagePerHour;

	@Column(name = "WGE_PER_WK")
	private BigDecimal wagePerWeek;

	@Column(name = "WGE_PER_DAY")
	private BigDecimal wagePerDay;

	@Column(name = "XTRA_WGE")
	private BigDecimal extraWage;

	@Column(name = "DTE_OF_INJR")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateofInjury;

	@Column(name = "TME_OF_INJR")
	private String timeofInjury;

	@Column(name = "DTE_EMPR_INFO")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateEmployerInfo;

	@Column(name = "INJR_EMPR_PRMIS")
	private Integer injuryEmployerPromise;

	@Column(name = "INJR_OCCR_TN")
	private Integer InjuryOccursTN;

	@Column(name = "TN_CNTY_OF_INJR")
	private Integer tnCountyOfInjury;

	@Column(name = "CLMNT_ACTV_INJR")
	private String claimantActiveInjury;

	@Column(name = "INJR_OCCR_RSN")
	private String injuryOccurRSN;

	@Column(name = "INJR_EXPSR_DESC")
	private String injuryExpsrDescription;

	@Column(name = "EMPL_PD_NO_ACTV")
	private Integer employeePDNoActive;

	@Column(name = "EMPL_PD_DTE_INJR")
	@Temporal(TemporalType.TIMESTAMP)
	private Date employeePDDateInjury;

	@Column(name = "LOST_MORE_7_DAY")
	private Integer lostMore7Day;

	@Column(name = "FRST_DTE_OUT_WRK")
	@Temporal(TemporalType.TIMESTAMP)
	private Date firstDateOutWork;

	@Column(name = "RTRN_WRK_IND")
	private Integer returnWorkInd;

	@Column(name = "RTRN_WRK_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date returnWorkDate;

	@Column(name = "RTRN_WGE_PER_HR")
	private BigDecimal returnWagePerHr;

	@Column(name = "RTRN_WGE_PER_DAY")
	private BigDecimal returnWagePerDay;

	@Column(name = "RTRN_WGE_PER_WK")
	private BigDecimal returnWagePerWeek;

	@Column(name = "FATAL_IND")
	private Integer fatalInd;

	@Column(name = "DTE_OF_DTH")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateofDeath;

	@Column(name = "TOT_MED_EXP_PD")
	private BigDecimal totalMedicalExpensePD;

	@Column(name = "NBR_OF_DAY_LOST")
	private BigDecimal numberOfDayLost;

	@Column(name = "DTE_C20_PREP")
	private Date dateC20Prep;

	@Column(name = "PREP_BY_NME")
	private String prepareByName;

	@Column(name = "TTL_PSTN")
	private String titlePSTN;

	@Column(name = "EMPL_SIGN_IND")
	private Integer employeeSignInd;

	@Column(name = "RFUS_TO_SIGN_RSN")
	private String refuseToSignRSN;

	@Column(name = "CTTN_GIN_IND")
	private Integer cottonGinnerInd;

	@Column(name = "COAL_MNER_IND")
	private Integer coalMineInd;

	@Column(name = "OCCP_DSES_IND")
	private Integer occpDsesInd;

	@Column(name = "DTH_WRK_RLT_IND")
	private Integer deathWorkRelativeInd;

	@Column(name = "SEC_INJR_IND")
	private Integer secInjuryInd;

	@Column(name = "CLM_CLOS_RSN_CDE")
	private Integer claimCloseRsnCode;

	@Column(name = "INSR_CLM_NBR")
	private String insurerClaimNumber;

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

	@Column(name = "CMNT")
	private String comment;

	@Column(name = "SELF_INSD_IND")
	private String selfInsuredInd;

	@Column(name = "SELF_INSD_EMPR_ID")
	private Long selfInsuredEmployerId;

	@Column(name = "SELF_INSD_EMPR_ADDR_ID")
	private Long selfInsuredEmployerAddressId;

	@Column(name = "INSD_NME")
	private String insuredName;

	@Column(name = "WGE_BI_WKLY")
	private BigDecimal wageBiWeekly;

	@Column(name = "WGE_MO")
	private BigDecimal wageMonthly;

	@Column(name = "EDI_FLG")
	private Integer ediFlag;

	@Column(name = "LAST_DTE_WRKD")
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastDateWorked;

	@Column(name = "DTE_DSBL_BEG")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dateDsblBegin;
	
	@Transient
	private String action;
	
	@Transient
	private String success;

	public Long getClaimTranNumber() {
		return claimTranNumber;
	}

	public void setClaimTranNumber(Long claimTranNumber) {
		this.claimTranNumber = claimTranNumber;
	}

	public String getClaimSource() {
		return claimSource;
	}

	public void setClaimSource(String claimSource) {
		this.claimSource = claimSource;
	}

	public String getModuleId() {
		return moduleId;
	}

	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}

	public Long getStateFileNumber() {
		return stateFileNumber;
	}

	public void setStateFileNumber(Long stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}

	public Integer getStateFileYear() {
		return stateFileYear;
	}

	public void setStateFileYear(Integer stateFileYear) {
		this.stateFileYear = stateFileYear;
	}

	public String getStateFileSource() {
		return stateFileSource;
	}

	public void setStateFileSource(String stateFileSource) {
		this.stateFileSource = stateFileSource;
	}

	public String getC20FormStatus() {
		return c20FormStatus;
	}

	public void setC20FormStatus(String c20FormStatus) {
		this.c20FormStatus = c20FormStatus;
	}

	public String getClaimStatus() {
		return ClaimStatus;
	}

	public void setClaimStatus(String claimStatus) {
		ClaimStatus = claimStatus;
	}

	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}

	public Long getEmployerAddressId() {
		return employerAddressId;
	}

	public void setEmployerAddressId(Long employerAddressId) {
		this.employerAddressId = employerAddressId;
	}

	public Long getCarrierId() {
		return carrierId;
	}

	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	public Long getCarrierAddressId() {
		return carrierAddressId;
	}

	public void setCarrierAddressId(Long carrierAddressId) {
		this.carrierAddressId = carrierAddressId;
	}

	public Long getTpaId() {
		return tpaId;
	}

	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}

	public Long getTpaAddressId() {
		return tpaAddressId;
	}

	public void setTpaAddressId(Long tpaAddressId) {
		this.tpaAddressId = tpaAddressId;
	}

	public Long getClaimantId() {
		return claimantId;
	}

	public void setClaimantId(Long claimantId) {
		this.claimantId = claimantId;
	}

	public String getClaimEmployerName() {
		return claimEmployerName;
	}

	public void setClaimEmployerName(String claimEmployerName) {
		this.claimEmployerName = claimEmployerName;
	}

	public String getEmployeeFirstName() {
		return employeeFirstName;
	}

	public void setEmployeeFirstName(String employeeFirstName) {
		this.employeeFirstName = employeeFirstName;
	}

	public String getEmployeeMiddleInit() {
		return employeeMiddleInit;
	}

	public void setEmployeeMiddleInit(String employeeMiddleInit) {
		this.employeeMiddleInit = employeeMiddleInit;
	}

	public String getEmployeeLastName() {
		return employeeLastName;
	}

	public void setEmployeeLastName(String employeeLastName) {
		this.employeeLastName = employeeLastName;
	}

	public Long getEmployeeSSN() {
		return employeeSSN;
	}

	public void setEmployeeSSN(Long employeeSSN) {
		this.employeeSSN = employeeSSN;
	}

	public Integer getEmployeemaritalStatus() {
		return employeemaritalStatus;
	}

	public void setEmployeemaritalStatus(Integer employeemaritalStatus) {
		this.employeemaritalStatus = employeemaritalStatus;
	}

	public Integer getEmployeeAge() {
		return employeeAge;
	}

	public void setEmployeeAge(Integer employeeAge) {
		this.employeeAge = employeeAge;
	}

	public String getEmployeeJobTitle() {
		return employeeJobTitle;
	}

	public void setEmployeeJobTitle(String employeeJobTitle) {
		this.employeeJobTitle = employeeJobTitle;
	}

	public String getEmployeeDepartment() {
		return employeeDepartment;
	}

	public void setEmployeeDepartment(String employeeDepartment) {
		this.employeeDepartment = employeeDepartment;
	}

	
	public Integer getDaysPerWeek() {
		return daysPerWeek;
	}

	public void setDaysPerWeek(Integer daysPerWeek) {
		this.daysPerWeek = daysPerWeek;
	}

	
	
	

	public Date getDateofInjury() {
		return dateofInjury;
	}

	public void setDateofInjury(Date dateofInjury) {
		this.dateofInjury = dateofInjury;
	}

	public String getTimeofInjury() {
		return timeofInjury;
	}

	public void setTimeofInjury(String timeofInjury) {
		this.timeofInjury = timeofInjury;
	}

	public Date getDateEmployerInfo() {
		return dateEmployerInfo;
	}

	public void setDateEmployerInfo(Date dateEmployerInfo) {
		this.dateEmployerInfo = dateEmployerInfo;
	}

	public Integer getInjuryEmployerPromise() {
		return injuryEmployerPromise;
	}

	public void setInjuryEmployerPromise(Integer injuryEmployerPromise) {
		this.injuryEmployerPromise = injuryEmployerPromise;
	}

	public Integer getInjuryOccursTN() {
		return InjuryOccursTN;
	}

	public void setInjuryOccursTN(Integer injuryOccursTN) {
		InjuryOccursTN = injuryOccursTN;
	}

	public Integer getTnCountyOfInjury() {
		return tnCountyOfInjury;
	}

	public void setTnCountyOfInjury(Integer tnCountyOfInjury) {
		this.tnCountyOfInjury = tnCountyOfInjury;
	}

	public String getClaimantActiveInjury() {
		return claimantActiveInjury;
	}

	public void setClaimantActiveInjury(String claimantActiveInjury) {
		this.claimantActiveInjury = claimantActiveInjury;
	}

	public String getInjuryOccurRSN() {
		return injuryOccurRSN;
	}

	public void setInjuryOccurRSN(String injuryOccurRSN) {
		this.injuryOccurRSN = injuryOccurRSN;
	}

	public String getInjuryExpsrDescription() {
		return injuryExpsrDescription;
	}

	public void setInjuryExpsrDescription(String injuryExpsrDescription) {
		this.injuryExpsrDescription = injuryExpsrDescription;
	}

	public Integer getEmployeePDNoActive() {
		return employeePDNoActive;
	}

	public void setEmployeePDNoActive(Integer employeePDNoActive) {
		this.employeePDNoActive = employeePDNoActive;
	}

	public Date getEmployeePDDateInjury() {
		return employeePDDateInjury;
	}

	public void setEmployeePDDateInjury(Date employeePDDateInjury) {
		this.employeePDDateInjury = employeePDDateInjury;
	}

	public Integer getLostMore7Day() {
		return lostMore7Day;
	}

	public void setLostMore7Day(Integer lostMore7Day) {
		this.lostMore7Day = lostMore7Day;
	}

	public Date getFirstDateOutWork() {
		return firstDateOutWork;
	}

	public void setFirstDateOutWork(Date firstDateOutWork) {
		this.firstDateOutWork = firstDateOutWork;
	}

	public Integer getReturnWorkInd() {
		return returnWorkInd;
	}

	public void setReturnWorkInd(Integer returnWorkInd) {
		this.returnWorkInd = returnWorkInd;
	}

	public Date getReturnWorkDate() {
		return returnWorkDate;
	}

	public void setReturnWorkDate(Date returnWorkDate) {
		this.returnWorkDate = returnWorkDate;
	}

	
	

	public Integer getFatalInd() {
		return fatalInd;
	}

	public void setFatalInd(Integer fatalInd) {
		this.fatalInd = fatalInd;
	}

	public Date getDateofDeath() {
		return dateofDeath;
	}

	public void setDateofDeath(Date dateofDeath) {
		this.dateofDeath = dateofDeath;
	}

	

	public Date getDateC20Prep() {
		return dateC20Prep;
	}

	public void setDateC20Prep(Date dateC20Prep) {
		this.dateC20Prep = dateC20Prep;
	}

	public String getPrepareByName() {
		return prepareByName;
	}

	public void setPrepareByName(String prepareByName) {
		this.prepareByName = prepareByName;
	}

	public String getTitlePSTN() {
		return titlePSTN;
	}

	public void setTitlePSTN(String titlePSTN) {
		this.titlePSTN = titlePSTN;
	}

	public Integer getEmployeeSignInd() {
		return employeeSignInd;
	}

	public void setEmployeeSignInd(Integer employeeSignInd) {
		this.employeeSignInd = employeeSignInd;
	}

	public String getRefuseToSignRSN() {
		return refuseToSignRSN;
	}

	public void setRefuseToSignRSN(String refuseToSignRSN) {
		this.refuseToSignRSN = refuseToSignRSN;
	}

	public Integer getCottonGinnerInd() {
		return cottonGinnerInd;
	}

	public void setCottonGinnerInd(Integer cottonGinnerInd) {
		this.cottonGinnerInd = cottonGinnerInd;
	}

	public Integer getCoalMineInd() {
		return coalMineInd;
	}

	public void setCoalMineInd(Integer coalMineInd) {
		this.coalMineInd = coalMineInd;
	}

	public Integer getOccpDsesInd() {
		return occpDsesInd;
	}

	public void setOccpDsesInd(Integer occpDsesInd) {
		this.occpDsesInd = occpDsesInd;
	}

	public Integer getDeathWorkRelativeInd() {
		return deathWorkRelativeInd;
	}

	public void setDeathWorkRelativeInd(Integer deathWorkRelativeInd) {
		this.deathWorkRelativeInd = deathWorkRelativeInd;
	}

	public Integer getSecInjuryInd() {
		return secInjuryInd;
	}

	public void setSecInjuryInd(Integer secInjuryInd) {
		this.secInjuryInd = secInjuryInd;
	}

	public Integer getClaimCloseRsnCode() {
		return claimCloseRsnCode;
	}

	public void setClaimCloseRsnCode(Integer claimCloseRsnCode) {
		this.claimCloseRsnCode = claimCloseRsnCode;
	}

	public String getInsurerClaimNumber() {
		return insurerClaimNumber;
	}

	public void setInsurerClaimNumber(String insurerClaimNumber) {
		this.insurerClaimNumber = insurerClaimNumber;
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

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	

	public Long getSelfInsuredEmployerId() {
		return selfInsuredEmployerId;
	}

	public void setSelfInsuredEmployerId(Long selfInsuredEmployerId) {
		this.selfInsuredEmployerId = selfInsuredEmployerId;
	}

	public Long getSelfInsuredEmployerAddressId() {
		return selfInsuredEmployerAddressId;
	}

	public void setSelfInsuredEmployerAddressId(Long selfInsuredEmployerAddressId) {
		this.selfInsuredEmployerAddressId = selfInsuredEmployerAddressId;
	}

	public String getInsuredName() {
		return insuredName;
	}

	public void setInsuredName(String insuredName) {
		this.insuredName = insuredName;
	}

	

	public Integer getEdiFlag() {
		return ediFlag;
	}

	public void setEdiFlag(Integer ediFlag) {
		this.ediFlag = ediFlag;
	}

	public Date getLastDateWorked() {
		return lastDateWorked;
	}

	public void setLastDateWorked(Date lastDateWorked) {
		this.lastDateWorked = lastDateWorked;
	}

	public Date getDateDsblBegin() {
		return dateDsblBegin;
	}

	public void setDateDsblBegin(Date dateDsblBegin) {
		this.dateDsblBegin = dateDsblBegin;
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

	public String getSelfInsuredInd() {
		return selfInsuredInd;
	}

	public void setSelfInsuredInd(String selfInsuredInd) {
		this.selfInsuredInd = selfInsuredInd;
	}

	public BigDecimal getReturnWagePerHr() {
		return returnWagePerHr;
	}

	public void setReturnWagePerHr(BigDecimal returnWagePerHr) {
		this.returnWagePerHr = returnWagePerHr;
	}

	public BigDecimal getReturnWagePerDay() {
		return returnWagePerDay;
	}

	public void setReturnWagePerDay(BigDecimal returnWagePerDay) {
		this.returnWagePerDay = returnWagePerDay;
	}

	public BigDecimal getReturnWagePerWeek() {
		return returnWagePerWeek;
	}

	public void setReturnWagePerWeek(BigDecimal returnWagePerWeek) {
		this.returnWagePerWeek = returnWagePerWeek;
	}

	public BigDecimal getTotalMedicalExpensePD() {
		return totalMedicalExpensePD;
	}

	public void setTotalMedicalExpensePD(BigDecimal totalMedicalExpensePD) {
		this.totalMedicalExpensePD = totalMedicalExpensePD;
	}

	public BigDecimal getNumberOfDayLost() {
		return numberOfDayLost;
	}

	public void setNumberOfDayLost(BigDecimal numberOfDayLost) {
		this.numberOfDayLost = numberOfDayLost;
	}

	public BigDecimal getWageBiWeekly() {
		return wageBiWeekly;
	}

	public void setWageBiWeekly(BigDecimal wageBiWeekly) {
		this.wageBiWeekly = wageBiWeekly;
	}

	public BigDecimal getWageMonthly() {
		return wageMonthly;
	}

	public void setWageMonthly(BigDecimal wageMonthly) {
		this.wageMonthly = wageMonthly;
	}

	public BigDecimal getHourWorkPerDay() {
		return hourWorkPerDay;
	}

	public void setHourWorkPerDay(BigDecimal hourWorkPerDay) {
		this.hourWorkPerDay = hourWorkPerDay;
	}

	public BigDecimal getHourWorkPerWeek() {
		return hourWorkPerWeek;
	}

	public void setHourWorkPerWeek(BigDecimal hourWorkPerWeek) {
		this.hourWorkPerWeek = hourWorkPerWeek;
	}

	public BigDecimal getWagePerHour() {
		return wagePerHour;
	}

	public void setWagePerHour(BigDecimal wagePerHour) {
		this.wagePerHour = wagePerHour;
	}

	public BigDecimal getWagePerWeek() {
		return wagePerWeek;
	}

	public void setWagePerWeek(BigDecimal wagePerWeek) {
		this.wagePerWeek = wagePerWeek;
	}

	public BigDecimal getWagePerDay() {
		return wagePerDay;
	}

	public void setWagePerDay(BigDecimal wagePerDay) {
		this.wagePerDay = wagePerDay;
	}

	public BigDecimal getExtraWage() {
		return extraWage;
	}

	public void setExtraWage(BigDecimal extraWage) {
		this.extraWage = extraWage;
	}

	
	

}
