package com.tn.gov.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Transient;

public class FroiInjuryInfo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long claimTransNumber;

	private String timeOfInjury;
	private Date dateEmployerInfo;
	private Integer injuryEmployerpremises;
	private Integer injuryOccurTN;
	private Integer tnCountyofInjury;
	private String injuryOccurReason;
	private Integer occupationalDiseaseInd;
	private Integer employeePaidNoActv;
	private Integer lostMore7Day;
	private Integer secondaryInjuryInd;
	private Integer returnWorkedInd;
	private Date returnWorkedDate;
	private BigDecimal returnWagePerHour;
	private BigDecimal returnWagePerDay;
	private BigDecimal returnWagePerWeek;
	private Integer fatalInd;
	private BigDecimal hourWorkedPerDay;
	private BigDecimal hourWorkedPerWeek;
	private Integer daysPerWeek;
	private BigDecimal wagePerHour;
	private BigDecimal wagePerDay;
	private BigDecimal wagePerWeek;
	private BigDecimal extraWage;
	private Date dateC20Prep;
	private String prepByName;
	private String titlePstn;
	private Integer employeeSignInd;
	private String refuseToSignReason;
	private BigDecimal wageBiWeekly;
	private BigDecimal wageMonthly;
	private Date lastDateWorked;
	private Date dateDsblBegin;
	private Date dateOfDeath;
	private Integer deathWorkRelated;
	
	private Date dateRptToClaimAdmin;
	private String pstlInjurySite;
	private String salaryPaidForComp;
	private Integer nbrOfDependents;
	private String initTmnt;
	private Integer salaryContinedInd;
	private String claimType;
	
	private boolean success;
	private String error;
	@Transient
	private String action;
	
	
	public Long getClaimTransNumber() {
		return claimTransNumber;
	}
	public void setClaimTransNumber(Long claimTransNumber) {
		this.claimTransNumber = claimTransNumber;
	}
	public String getTimeOfInjury() {
		return timeOfInjury;
	}
	public void setTimeOfInjury(String timeOfInjury) {
		this.timeOfInjury = timeOfInjury;
	}
	public Date getDateEmployerInfo() {
		return dateEmployerInfo;
	}
	public void setDateEmployerInfo(Date dateEmployerInfo) {
		this.dateEmployerInfo = dateEmployerInfo;
	}
	public Integer getInjuryEmployerpremises() {
		return injuryEmployerpremises;
	}
	public void setInjuryEmployerpremises(Integer injuryEmployerpremises) {
		this.injuryEmployerpremises = injuryEmployerpremises;
	}
	public Integer getInjuryOccurTN() {
		return injuryOccurTN;
	}
	public void setInjuryOccurTN(Integer injuryOccurTN) {
		this.injuryOccurTN = injuryOccurTN;
	}
	public Integer getTnCountyofInjury() {
		return tnCountyofInjury;
	}
	public void setTnCountyofInjury(Integer tnCountyofInjury) {
		this.tnCountyofInjury = tnCountyofInjury;
	}
	public String getInjuryOccurReason() {
		return injuryOccurReason;
	}
	public void setInjuryOccurReason(String injuryOccurReason) {
		this.injuryOccurReason = injuryOccurReason;
	}
	public Integer getOccupationalDiseaseInd() {
		return occupationalDiseaseInd;
	}
	public void setOccupationalDiseaseInd(Integer occupationalDiseaseInd) {
		this.occupationalDiseaseInd = occupationalDiseaseInd;
	}
	public Integer getEmployeePaidNoActv() {
		return employeePaidNoActv;
	}
	public void setEmployeePaidNoActv(Integer employeePaidNoActv) {
		this.employeePaidNoActv = employeePaidNoActv;
	}
	public Integer getLostMore7Day() {
		return lostMore7Day;
	}
	public void setLostMore7Day(Integer lostMore7Day) {
		this.lostMore7Day = lostMore7Day;
	}
	public Integer getSecondaryInjuryInd() {
		return secondaryInjuryInd;
	}
	public void setSecondaryInjuryInd(Integer secondaryInjuryInd) {
		this.secondaryInjuryInd = secondaryInjuryInd;
	}
	public Integer getReturnWorkedInd() {
		return returnWorkedInd;
	}
	public void setReturnWorkedInd(Integer returnWorkedInd) {
		this.returnWorkedInd = returnWorkedInd;
	}
	public Date getReturnWorkedDate() {
		return returnWorkedDate;
	}
	public void setReturnWorkedDate(Date returnWorkedDate) {
		this.returnWorkedDate = returnWorkedDate;
	}
	public BigDecimal getReturnWagePerHour() {
		return returnWagePerHour;
	}
	public void setReturnWagePerHour(BigDecimal returnWagePerHour) {
		this.returnWagePerHour = returnWagePerHour;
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
	public Integer getFatalInd() {
		return fatalInd;
	}
	public void setFatalInd(Integer fatalInd) {
		this.fatalInd = fatalInd;
	}
	public BigDecimal getHourWorkedPerDay() {
		return hourWorkedPerDay;
	}
	public void setHourWorkedPerDay(BigDecimal hourWorkedPerDay) {
		this.hourWorkedPerDay = hourWorkedPerDay;
	}
	public BigDecimal getHourWorkedPerWeek() {
		return hourWorkedPerWeek;
	}
	public void setHourWorkedPerWeek(BigDecimal hourWorkedPerWeek) {
		this.hourWorkedPerWeek = hourWorkedPerWeek;
	}
	public Integer getDaysPerWeek() {
		return daysPerWeek;
	}
	public void setDaysPerWeek(Integer daysPerWeek) {
		this.daysPerWeek = daysPerWeek;
	}
	public BigDecimal getWagePerHour() {
		return wagePerHour;
	}
	public void setWagePerHour(BigDecimal wagePerHour) {
		this.wagePerHour = wagePerHour;
	}
	public BigDecimal getWagePerDay() {
		return wagePerDay;
	}
	public void setWagePerDay(BigDecimal wagePerDay) {
		this.wagePerDay = wagePerDay;
	}
	public BigDecimal getWagePerWeek() {
		return wagePerWeek;
	}
	public void setWagePerWeek(BigDecimal wagePerWeek) {
		this.wagePerWeek = wagePerWeek;
	}
	public BigDecimal getExtraWage() {
		return extraWage;
	}
	public void setExtraWage(BigDecimal extraWage) {
		this.extraWage = extraWage;
	}
	public Date getDateC20Prep() {
		return dateC20Prep;
	}
	public void setDateC20Prep(Date dateC20Prep) {
		this.dateC20Prep = dateC20Prep;
	}
	public String getPrepByName() {
		return prepByName;
	}
	public void setPrepByName(String prepByName) {
		this.prepByName = prepByName;
	}
	public String getTitlePstn() {
		return titlePstn;
	}
	public void setTitlePstn(String titlePstn) {
		this.titlePstn = titlePstn;
	}
	public Integer getEmployeeSignInd() {
		return employeeSignInd;
	}
	public void setEmployeeSignInd(Integer employeeSignInd) {
		this.employeeSignInd = employeeSignInd;
	}
	public String getRefuseToSignReason() {
		return refuseToSignReason;
	}
	public void setRefuseToSignReason(String refuseToSignReason) {
		this.refuseToSignReason = refuseToSignReason;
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
	public Date getDateOfDeath() {
		return dateOfDeath;
	}
	public void setDateOfDeath(Date dateOfDeath) {
		this.dateOfDeath = dateOfDeath;
	}
	public Integer getDeathWorkRelated() {
		return deathWorkRelated;
	}
	public void setDeathWorkRelated(Integer deathWorkRelated) {
		this.deathWorkRelated = deathWorkRelated;
	}
	public Date getDateRptToClaimAdmin() {
		return dateRptToClaimAdmin;
	}
	public void setDateRptToClaimAdmin(Date dateRptToClaimAdmin) {
		this.dateRptToClaimAdmin = dateRptToClaimAdmin;
	}
	public String getPstlInjurySite() {
		return pstlInjurySite;
	}
	public void setPstlInjurySite(String pstlInjurySite) {
		this.pstlInjurySite = pstlInjurySite;
	}
	
	public String getSalaryPaidForComp() {
		return salaryPaidForComp;
	}
	public void setSalaryPaidForComp(String salaryPaidForComp) {
		this.salaryPaidForComp = salaryPaidForComp;
	}
	public Integer getNbrOfDependents() {
		return nbrOfDependents;
	}
	public void setNbrOfDependents(Integer nbrOfDependents) {
		this.nbrOfDependents = nbrOfDependents;
	}
	public String getInitTmnt() {
		return initTmnt;
	}
	public void setInitTmnt(String initTmnt) {
		this.initTmnt = initTmnt;
	}
	public Integer getSalaryContinedInd() {
		return salaryContinedInd;
	}
	public void setSalaryContinedInd(Integer salaryContinedInd) {
		this.salaryContinedInd = salaryContinedInd;
	}
	public String getClaimType() {
		return claimType;
	}
	public void setClaimType(String claimType) {
		this.claimType = claimType;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	
	
	

}
