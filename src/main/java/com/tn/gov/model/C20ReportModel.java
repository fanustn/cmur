package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

public class C20ReportModel implements Serializable{

	private static final long serialVersionUID = 1L;
	private String tpaAddress1 = "";
	private String tpaAddress2 = "";
	private String tpaCity = "";
	private String tpaStateCode = "";
	private String tpaZip1 = "";
	private String tpaZip2 = "";
	
	private String daughtercount = "0";
	private String sistercount = "0";
	private String soncount = "0";
	private String brothercount = "0";
	private String handicappedchildcount = "0";
	private String nbrOfDependents = "0";
	private String lastDteWrkd = "";
	private String dteOfDth = "";
	private String rtrnWrkDte = "";
	private String emplSsn = "";
	private String emplFrstNme = "";
	private String emplMidInit = "";
	private String emplLastNme = "";
	private String emplJobTtl = "";
	private String emplDept = "";
	private String insuredName = "";
	private String dateofInjury = "";
	private String dateC20Prep = "";
	private String prepareByName = "";
	private String titlePSTN = "";
	private String emprAdd1 = "";
	private String emprAdd2 = "";
	private String fein = "";
	private String emprCity = "";
	private String emprState = "";
	private String emprZip = "";
	private String clmEmprName = "";
	private String hospitaladdress1 = "";
	private String hospitaladdress2 = "";
	private String city = "";
	private String  stateCode = "";
	private String zip1 = "";
	private String  zip2 = "";
	private String emprZip4 = "";
	private String physicianaddress1 = "";
	private String physicianaddress2 = "";
	private String physiciancity = "";
	private String physicianstateCode = "";
	private String physicianzip1 = "";
	private String physicianzip2 = "";
	private String dateDsblBegin = "";
	private String dateRptToClaimAdmin = "";
	private String dateEmployerInfo = "";
	private String carrierFein = "";
	private String carrierName = "";
	private String street1 = "";
	private String street2 = "";
	private String carriercity = "";
	private String carrierstate = "";
	private String carrierzip1 = "";
	private String carrierzip2 = "";
	private String phoneNumber = "";
	private String locName = "";
	private String mailingAddress1 = "";
	private String mailingAddress2 = "";
	private String employeecity = "";
	private String employeestate = "";
	private String employeezip = "";
	private String employeezip4 = "";
	private String dateOfBirth = "";
	private String dateOfHire = "";
	private String employeephoneNumber = "";
	private String employmentClassCode = "";
	private String jurclaim = "";
	private String admclaim = "";
	private String oshalog = "";
	private String adminname = "";
	private String clmsfein = "";
	private String clmsphone = "";
	private String siccode = "";
	private String nob = "";
	private String  insuredreport = "";
	private String policyno = "";
	private String effdate = "";
	private String expdate = "";
	private String daysPerWeek = "";
	private String wage = "";
	private String injrExpsrDesc = "";
	private String natureOfInjuryId = "";
	private String bodyPartId = "";
	private String causeofinjury = "";
	private String injuryaddress1 = "";
	private String injuryaddress2 = "";
	private String injurycity = "";
	private String injurystate = "";
	private String injuryzip = "";
	private String injuryzip4 = "";
	private String injurycounty = "";
	private String hospitalname = "";
	private String preparercmpynme = "";
	private String preparerphone = "";
	private String physicianName = "";
	
	
	private String  claimTypMedOnly = "";
	private String  iNdclaimTyp = "";
	private String  becameclaimTyp = "";
	private String  becameLostClaimTyp = "";
	private String  notifyClaimTyp = "";
	private String  transClaimTyp = "";
	
	private String empMarried = "";
	private String empUnMarried = "";
	private String  empSep = "";
	private String empMarriedUnknow = "";
	

	private String noMedicalTreat = "";
	private String minorByEmployer = "";
	private String hospitalizedLess24 = "";
	private String emergencyCare = "";
	private String futureMajor = "";
	private String timeOfInjuryAm = "";
	private String timeOfInjuryPm = "";
	private String timeOfInjuryCouldNtDeter = "";
	private String timeOfInjuryHr = "";
	private String timeOfInjuryMin = "";
	private String injuryOccurReason = "";

	private String timeOfEmployeeBeganAm = "";
	private String timeOfEmployeeBeganPm = "";

	private String 	didInjuryYes = "";
	private String didInjuryNo = "";
	private String widow = "";
	private String widower = "";
	private String mother = "";
	private String selfInsuredYes = "";
	private String selfInsuredNo = "";
	private String fullTIme = "";
	private String pOartTIme = "";
	private String pieceWorker = "";
	private String seasonal = "";
	private String volunteer = "";
	private String apprenticeFull = "";
	private String apprenticePart = "";
	private String empMale = "";
	private String empFemale = "";
	private String empUnknown = "";
	private String salaryYes = "";
	private String salaryNo = "";
	private String fullWagePainYes = "";
	private String fullWagePainNo = "";
	private String wagePerHr = "";
	private String wagePerDay = "";
	private String wagePerWeek = "";
	private String wagePerBiWeek = "";
	private String wagePerMonthly = "";
	private String minorByClinic = "";
	
	public String getMinorByClinic() {
		return minorByClinic;
	}

	public void setMinorByClinic(String minorByClinic) {
		this.minorByClinic = minorByClinic;
	}

	public String getWagePerHr() {
		return wagePerHr;
	}

	public void setWagePerHr(String wagePerHr) {
		this.wagePerHr = wagePerHr;
	}

	public String getWagePerDay() {
		return wagePerDay;
	}

	public void setWagePerDay(String wagePerDay) {
		this.wagePerDay = wagePerDay;
	}

	public String getWagePerWeek() {
		return wagePerWeek;
	}

	public void setWagePerWeek(String wagePerWeek) {
		this.wagePerWeek = wagePerWeek;
	}

	public String getWagePerBiWeek() {
		return wagePerBiWeek;
	}

	public void setWagePerBiWeek(String wagePerBiWeek) {
		this.wagePerBiWeek = wagePerBiWeek;
	}

	public String getWagePerMonthly() {
		return wagePerMonthly;
	}

	public void setWagePerMonthly(String wagePerMonthly) {
		this.wagePerMonthly = wagePerMonthly;
	}

	public String getFullWagePainYes() {
		return fullWagePainYes;
	}

	public void setFullWagePainYes(String fullWagePainYes) {
		this.fullWagePainYes = fullWagePainYes;
	}

	public String getFullWagePainNo() {
		return fullWagePainNo;
	}

	public void setFullWagePainNo(String fullWagePainNo) {
		this.fullWagePainNo = fullWagePainNo;
	}






	public String getpOartTIme() {
		return pOartTIme;
	}

	public void setpOartTIme(String pOartTIme) {
		this.pOartTIme = pOartTIme;
	}

	public String getPieceWorker() {
		return pieceWorker;
	}

	public void setPieceWorker(String pieceWorker) {
		this.pieceWorker = pieceWorker;
	}

	public String getSeasonal() {
		return seasonal;
	}

	public void setSeasonal(String seasonal) {
		this.seasonal = seasonal;
	}

	public String getVolunteer() {
		return volunteer;
	}

	public void setVolunteer(String volunteer) {
		this.volunteer = volunteer;
	}


	public String getEmpMarried() {
		return empMarried;
	}

	public void setEmpMarried(String empMarried) {
		this.empMarried = empMarried;
	}

	public String getEmpUnMarried() {
		return empUnMarried;
	}

	public void setEmpUnMarried(String empUnMarried) {
		this.empUnMarried = empUnMarried;
	}

	public String getEmpSep() {
		return empSep;
	}

	public void setEmpSep(String empSep) {
		this.empSep = empSep;
	}



	public String getNoMedicalTreat() {
		return noMedicalTreat;
	}

	public void setNoMedicalTreat(String noMedicalTreat) {
		this.noMedicalTreat = noMedicalTreat;
	}

	public String getMinorByEmployer() {
		return minorByEmployer;
	}

	public void setMinorByEmployer(String minorByEmployer) {
		this.minorByEmployer = minorByEmployer;
	}

	public String getHospitalizedLess24() {
		return hospitalizedLess24;
	}

	public void setHospitalizedLess24(String hospitalizedLess24) {
		this.hospitalizedLess24 = hospitalizedLess24;
	}

	public String getEmergencyCare() {
		return emergencyCare;
	}

	public void setEmergencyCare(String emergencyCare) {
		this.emergencyCare = emergencyCare;
	}

	public String getFutureMajor() {
		return futureMajor;
	}

	public void setFutureMajor(String futureMajor) {
		this.futureMajor = futureMajor;
	}

	public String getTimeOfInjuryAm() {
		return timeOfInjuryAm;
	}

	public void setTimeOfInjuryAm(String timeOfInjuryAm) {
		this.timeOfInjuryAm = timeOfInjuryAm;
	}

	public String getTimeOfInjuryPm() {
		return timeOfInjuryPm;
	}

	public void setTimeOfInjuryPm(String timeOfInjuryPm) {
		this.timeOfInjuryPm = timeOfInjuryPm;
	}

	public String getTimeOfInjuryCouldNtDeter() {
		return timeOfInjuryCouldNtDeter;
	}

	public void setTimeOfInjuryCouldNtDeter(String timeOfInjuryCouldNtDeter) {
		this.timeOfInjuryCouldNtDeter = timeOfInjuryCouldNtDeter;
	}

	public String getTimeOfEmployeeBeganAm() {
		return timeOfEmployeeBeganAm;
	}

	public void setTimeOfEmployeeBeganAm(String timeOfEmployeeBeganAm) {
		this.timeOfEmployeeBeganAm = timeOfEmployeeBeganAm;
	}

	public String getTimeOfEmployeeBeganPm() {
		return timeOfEmployeeBeganPm;
	}

	public void setTimeOfEmployeeBeganPm(String timeOfEmployeeBeganPm) {
		this.timeOfEmployeeBeganPm = timeOfEmployeeBeganPm;
	}

	public String getDidInjuryYes() {
		return didInjuryYes;
	}

	public void setDidInjuryYes(String didInjuryYes) {
		this.didInjuryYes = didInjuryYes;
	}

	public String getDidInjuryNo() {
		return didInjuryNo;
	}

	public void setDidInjuryNo(String didInjuryNo) {
		this.didInjuryNo = didInjuryNo;
	}

	public String getWidow() {
		return widow;
	}

	public void setWidow(String widow) {
		this.widow = widow;
	}

	public String getWidower() {
		return widower;
	}

	public void setWidower(String widower) {
		this.widower = widower;
	}

	public String getMother() {
		return mother;
	}

	public void setMother(String mother) {
		this.mother = mother;
	}

	public String getSelfInsuredYes() {
		return selfInsuredYes;
	}

	public void setSelfInsuredYes(String selfInsuredYes) {
		this.selfInsuredYes = selfInsuredYes;
	}

	public String getSelfInsuredNo() {
		return selfInsuredNo;
	}

	public void setSelfInsuredNo(String selfInsuredNo) {
		this.selfInsuredNo = selfInsuredNo;
	}

	public String getFullTIme() {
		return fullTIme;
	}

	public void setFullTIme(String fullTIme) {
		this.fullTIme = fullTIme;
	}

	

	public String getApprenticeFull() {
		return apprenticeFull;
	}

	public void setApprenticeFull(String apprenticeFull) {
		this.apprenticeFull = apprenticeFull;
	}

	public String getApprenticePart() {
		return apprenticePart;
	}

	public void setApprenticePart(String apprenticePart) {
		this.apprenticePart = apprenticePart;
	}

	public String getEmpMale() {
		return empMale;
	}

	public void setEmpMale(String empMale) {
		this.empMale = empMale;
	}

	public String getEmpFemale() {
		return empFemale;
	}

	public void setEmpFemale(String empFemale) {
		this.empFemale = empFemale;
	}

	public String getEmpUnknown() {
		return empUnknown;
	}

	public void setEmpUnknown(String empUnknown) {
		this.empUnknown = empUnknown;
	}

	public String getSalaryYes() {
		return salaryYes;
	}

	public void setSalaryYes(String salaryYes) {
		this.salaryYes = salaryYes;
	}

	public String getSalaryNo() {
		return salaryNo;
	}

	public void setSalaryNo(String salaryNo) {
		this.salaryNo = salaryNo;
	}

	public String getClaimTypMedOnly() {
		return claimTypMedOnly;
	}

	public void setClaimTypMedOnly(String claimTypMedOnly) {
		this.claimTypMedOnly = claimTypMedOnly;
	}
	public String getiNdclaimTyp() {
	return iNdclaimTyp;
	}

	public void setiNdclaimTyp(String iNdclaimTyp) {
		this.iNdclaimTyp = iNdclaimTyp;
	}

	public String getBecameclaimTyp() {
		return becameclaimTyp;
	}

	public void setBecameclaimTyp(String becameclaimTyp) {
		this.becameclaimTyp = becameclaimTyp;
	}

	public String getBecameLostClaimTyp() {
		return becameLostClaimTyp;
	}

	public void setBecameLostClaimTyp(String becameLostClaimTyp) {
		this.becameLostClaimTyp = becameLostClaimTyp;
	}

	public String getNotifyClaimTyp() {
		return notifyClaimTyp;
	}

	public void setNotifyClaimTyp(String notifyClaimTyp) {
		this.notifyClaimTyp = notifyClaimTyp;
	}

	public String getTransClaimTyp() {
		return transClaimTyp;
	}
	public void setTransClaimTyp(String transClaimTyp) {
		this.transClaimTyp = transClaimTyp;
	}

	public String getPhysicianName() {
		return physicianName;
	}

	public void setPhysicianName(String physicianName) {
		this.physicianName = physicianName;
	}

	public String getDaughtercount() {
		return daughtercount;
	}

	public void setDaughtercount(String daughtercount) {
		this.daughtercount = daughtercount;
	}

	public String getSistercount() {
		return sistercount;
	}

	public void setSistercount(String sistercount) {
		this.sistercount = sistercount;
	}

	public String getSoncount() {
		return soncount;
	}

	public void setSoncount(String soncount) {
		this.soncount = soncount;
	}

	public String getBrothercount() {
		return brothercount;
	}

	public void setBrothercount(String brothercount) {
		this.brothercount = brothercount;
	}

	public String getHandicappedchildcount() {
		return handicappedchildcount;
	}

	public void setHandicappedchildcount(String handicappedchildcount) {
		this.handicappedchildcount = handicappedchildcount;
	}

	public String getNbrOfDependents() {
		return nbrOfDependents;
	}

	public void setNbrOfDependents(String nbrOfDependents) {
		this.nbrOfDependents = nbrOfDependents;
	}

	public String getLastDteWrkd() {
		return lastDteWrkd;
	}

	public void setLastDteWrkd(String lastDteWrkd) {
		this.lastDteWrkd = lastDteWrkd;
	}

	public String getDteOfDth() {
		return dteOfDth;
	}

	public void setDteOfDth(String dteOfDth) {
		this.dteOfDth = dteOfDth;
	}

	public String getRtrnWrkDte() {
		return rtrnWrkDte;
	}

	public void setRtrnWrkDte(String rtrnWrkDte) {
		this.rtrnWrkDte = rtrnWrkDte;
	}

	public String getEmplSsn() {
		return emplSsn;
	}

	public void setEmplSsn(String emplSsn) {
		this.emplSsn = emplSsn;
	}

	public String getEmplFrstNme() {
		return emplFrstNme;
	}

	public void setEmplFrstNme(String emplFrstNme) {
		this.emplFrstNme = emplFrstNme;
	}

	public String getEmplMidInit() {
		return emplMidInit;
	}

	public void setEmplMidInit(String emplMidInit) {
		this.emplMidInit = emplMidInit;
	}

	public String getEmplLastNme() {
		return emplLastNme;
	}

	public void setEmplLastNme(String emplLastNme) {
		this.emplLastNme = emplLastNme;
	}

	public String getEmplJobTtl() {
		return emplJobTtl;
	}

	public void setEmplJobTtl(String emplJobTtl) {
		this.emplJobTtl = emplJobTtl;
	}

	public String getEmplDept() {
		return emplDept;
	}

	public void setEmplDept(String emplDept) {
		this.emplDept = emplDept;
	}

	public String getInsuredName() {
		return insuredName;
	}

	public void setInsuredName(String insuredName) {
		this.insuredName = insuredName;
	}

	public String getDateofInjury() {
		return dateofInjury;
	}

	public void setDateofInjury(String dateofInjury) {
		this.dateofInjury = dateofInjury;
	}

	public String getDateC20Prep() {
		return dateC20Prep;
	}

	public void setDateC20Prep(String dateC20Prep) {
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

	public String getEmprAdd1() {
		return emprAdd1;
	}

	public void setEmprAdd1(String emprAdd1) {
		this.emprAdd1 = emprAdd1;
	}

	public String getEmprAdd2() {
		return emprAdd2;
	}

	public void setEmprAdd2(String emprAdd2) {
		this.emprAdd2 = emprAdd2;
	}

	public String getFein() {
		return fein;
	}

	public void setFein(String fein) {
		this.fein = fein;
	}

	public String getEmprCity() {
		return emprCity;
	}

	public void setEmprCity(String emprCity) {
		this.emprCity = emprCity;
	}

	public String getEmprState() {
		return emprState;
	}

	public void setEmprState(String emprState) {
		this.emprState = emprState;
	}

	public String getEmprZip() {
		return emprZip;
	}

	public void setEmprZip(String emprZip) {
		this.emprZip = emprZip;
	}

	public String getClmEmprName() {
		return clmEmprName;
	}

	public void setClmEmprName(String clmEmprName) {
		this.clmEmprName = clmEmprName;
	}

	public String getHospitaladdress1() {
		return hospitaladdress1;
	}

	public void setHospitaladdress1(String hospitaladdress1) {
		this.hospitaladdress1 = hospitaladdress1;
	}

	public String getHospitaladdress2() {
		return hospitaladdress2;
	}

	public void setHospitaladdress2(String hospitaladdress2) {
		this.hospitaladdress2 = hospitaladdress2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getZip1() {
		return zip1;
	}

	public void setZip1(String zip1) {
		this.zip1 = zip1;
	}

	public String getZip2() {
		return zip2;
	}

	public void setZip2(String zip2) {
		this.zip2 = zip2;
	}

	public String getEmprZip4() {
		return emprZip4;
	}

	public void setEmprZip4(String emprZip4) {
		this.emprZip4 = emprZip4;
	}

	public String getPhysicianaddress1() {
		return physicianaddress1;
	}

	public void setPhysicianaddress1(String physicianaddress1) {
		this.physicianaddress1 = physicianaddress1;
	}

	public String getPhysicianaddress2() {
		return physicianaddress2;
	}

	public void setPhysicianaddress2(String physicianaddress2) {
		this.physicianaddress2 = physicianaddress2;
	}

	public String getPhysiciancity() {
		return physiciancity;
	}

	public void setPhysiciancity(String physiciancity) {
		this.physiciancity = physiciancity;
	}

	public String getPhysicianstateCode() {
		return physicianstateCode;
	}

	public void setPhysicianstateCode(String physicianstateCode) {
		this.physicianstateCode = physicianstateCode;
	}

	public String getPhysicianzip1() {
		return physicianzip1;
	}

	public void setPhysicianzip1(String physicianzip1) {
		this.physicianzip1 = physicianzip1;
	}

	public String getPhysicianzip2() {
		return physicianzip2;
	}

	public void setPhysicianzip2(String physicianzip2) {
		this.physicianzip2 = physicianzip2;
	}

	public String getDateDsblBegin() {
		return dateDsblBegin;
	}

	public void setDateDsblBegin(String dateDsblBegin) {
		this.dateDsblBegin = dateDsblBegin;
	}

	public String getDateRptToClaimAdmin() {
		return dateRptToClaimAdmin;
	}

	public void setDateRptToClaimAdmin(String dateRptToClaimAdmin) {
		this.dateRptToClaimAdmin = dateRptToClaimAdmin;
	}

	public String getDateEmployerInfo() {
		return dateEmployerInfo;
	}

	public void setDateEmployerInfo(String dateEmployerInfo) {
		this.dateEmployerInfo = dateEmployerInfo;
	}

	public String getCarrierFein() {
		return carrierFein;
	}

	public void setCarrierFein(String carrierFein) {
		this.carrierFein = carrierFein;
	}

	public String getCarrierName() {
		return carrierName;
	}

	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}

	public String getStreet1() {
		return street1;
	}

	public void setStreet1(String street1) {
		this.street1 = street1;
	}

	public String getStreet2() {
		return street2;
	}

	public void setStreet2(String street2) {
		this.street2 = street2;
	}

	public String getCarriercity() {
		return carriercity;
	}

	public void setCarriercity(String carriercity) {
		this.carriercity = carriercity;
	}

	public String getCarrierstate() {
		return carrierstate;
	}

	public void setCarrierstate(String carrierstate) {
		this.carrierstate = carrierstate;
	}

	public String getCarrierzip1() {
		return carrierzip1;
	}

	public void setCarrierzip1(String carrierzip1) {
		this.carrierzip1 = carrierzip1;
	}

	public String getCarrierzip2() {
		return carrierzip2;
	}

	public void setCarrierzip2(String carrierzip2) {
		this.carrierzip2 = carrierzip2;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getLocName() {
		return locName;
	}

	public void setLocName(String locName) {
		this.locName = locName;
	}

	public String getMailingAddress1() {
		return mailingAddress1;
	}

	public void setMailingAddress1(String mailingAddress1) {
		this.mailingAddress1 = mailingAddress1;
	}

	public String getMailingAddress2() {
		return mailingAddress2;
	}

	public void setMailingAddress2(String mailingAddress2) {
		this.mailingAddress2 = mailingAddress2;
	}

	public String getEmployeecity() {
		return employeecity;
	}

	public void setEmployeecity(String employeecity) {
		this.employeecity = employeecity;
	}

	public String getEmployeestate() {
		return employeestate;
	}

	public void setEmployeestate(String employeestate) {
		this.employeestate = employeestate;
	}

	public String getEmployeezip() {
		return employeezip;
	}

	public void setEmployeezip(String employeezip) {
		this.employeezip = employeezip;
	}

	public String getEmployeezip4() {
		return employeezip4;
	}

	public void setEmployeezip4(String employeezip4) {
		this.employeezip4 = employeezip4;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getDateOfHire() {
		return dateOfHire;
	}

	public void setDateOfHire(String dateOfHire) {
		this.dateOfHire = dateOfHire;
	}

	public String getEmployeephoneNumber() {
		return employeephoneNumber;
	}

	public void setEmployeephoneNumber(String employeephoneNumber) {
		this.employeephoneNumber = employeephoneNumber;
	}

	public String getEmploymentClassCode() {
		return employmentClassCode;
	}

	public void setEmploymentClassCode(String employmentClassCode) {
		this.employmentClassCode = employmentClassCode;
	}

	public String getJurclaim() {
		return jurclaim;
	}

	public void setJurclaim(String jurclaim) {
		this.jurclaim = jurclaim;
	}

	public String getAdmclaim() {
		return admclaim;
	}

	public void setAdmclaim(String admclaim) {
		this.admclaim = admclaim;
	}

	public String getOshalog() {
		return oshalog;
	}

	public void setOshalog(String oshalog) {
		this.oshalog = oshalog;
	}

	public String getAdminname() {
		return adminname;
	}

	public void setAdminname(String adminname) {
		this.adminname = adminname;
	}

	public String getClmsfein() {
		return clmsfein;
	}

	public void setClmsfein(String clmsfein) {
		this.clmsfein = clmsfein;
	}

	public String getClmsphone() {
		return clmsphone;
	}

	public void setClmsphone(String clmsphone) {
		this.clmsphone = clmsphone;
	}

	public String getSiccode() {
		return siccode;
	}

	public void setSiccode(String siccode) {
		this.siccode = siccode;
	}

	public String getNob() {
		return nob;
	}

	public void setNob(String nob) {
		this.nob = nob;
	}

	public String getInsuredreport() {
		return insuredreport;
	}

	public void setInsuredreport(String insuredreport) {
		this.insuredreport = insuredreport;
	}

	public String getPolicyno() {
		return policyno;
	}

	public void setPolicyno(String policyno) {
		this.policyno = policyno;
	}

	public String getEffdate() {
		return effdate;
	}

	public void setEffdate(String effdate) {
		this.effdate = effdate;
	}

	public String getExpdate() {
		return expdate;
	}

	public void setExpdate(String expdate) {
		this.expdate = expdate;
	}

	public String getDaysPerWeek() {
		return daysPerWeek;
	}

	public void setDaysPerWeek(String daysPerWeek) {
		this.daysPerWeek = daysPerWeek;
	}

	public String getWage() {
		return wage;
	}

	public void setWage(String wage) {
		this.wage = wage;
	}

	public String getInjrExpsrDesc() {
		return injrExpsrDesc;
	}

	public void setInjrExpsrDesc(String injrExpsrDesc) {
		this.injrExpsrDesc = injrExpsrDesc;
	}

	public String getNatureOfInjuryId() {
		return natureOfInjuryId;
	}

	public void setNatureOfInjuryId(String natureOfInjuryId) {
		this.natureOfInjuryId = natureOfInjuryId;
	}

	public String getBodyPartId() {
		return bodyPartId;
	}

	public void setBodyPartId(String bodyPartId) {
		this.bodyPartId = bodyPartId;
	}

	public String getCauseofinjury() {
		return causeofinjury;
	}

	public void setCauseofinjury(String causeofinjury) {
		this.causeofinjury = causeofinjury;
	}

	public String getInjuryaddress1() {
		return injuryaddress1;
	}

	public void setInjuryaddress1(String injuryaddress1) {
		this.injuryaddress1 = injuryaddress1;
	}

	public String getInjuryaddress2() {
		return injuryaddress2;
	}

	public void setInjuryaddress2(String injuryaddress2) {
		this.injuryaddress2 = injuryaddress2;
	}

	public String getInjurycity() {
		return injurycity;
	}

	public void setInjurycity(String injurycity) {
		this.injurycity = injurycity;
	}

	public String getInjurystate() {
		return injurystate;
	}

	public void setInjurystate(String injurystate) {
		this.injurystate = injurystate;
	}

	public String getInjuryzip() {
		return injuryzip;
	}

	public void setInjuryzip(String injuryzip) {
		this.injuryzip = injuryzip;
	}

	public String getInjuryzip4() {
		return injuryzip4;
	}

	public void setInjuryzip4(String injuryzip4) {
		this.injuryzip4 = injuryzip4;
	}

	public String getInjurycounty() {
		return injurycounty;
	}

	public void setInjurycounty(String injurycounty) {
		this.injurycounty = injurycounty;
	}

	public String getHospitalname() {
		return hospitalname;
	}

	public void setHospitalname(String hospitalname) {
		this.hospitalname = hospitalname;
	}

	public String getPreparercmpynme() {
		return preparercmpynme;
	}

	public void setPreparercmpynme(String preparercmpynme) {
		this.preparercmpynme = preparercmpynme;
	}

	public String getPreparerphone() {
		return preparerphone;
	}

	public void setPreparerphone(String preparerphone) {
		this.preparerphone = preparerphone;
	}

	public String getEmpMarriedUnknow() {
		return empMarriedUnknow;
	}

	public void setEmpMarriedUnknow(String empMarriedUnknow) {
		this.empMarriedUnknow = empMarriedUnknow;
	}

	public String getTpaAddress1() {
		return tpaAddress1;
	}

	public void setTpaAddress1(String tpaAddress1) {
		this.tpaAddress1 = tpaAddress1;
	}

	public String getTpaAddress2() {
		return tpaAddress2;
	}

	public void setTpaAddress2(String tpaAddress2) {
		this.tpaAddress2 = tpaAddress2;
	}

	public String getTpaCity() {
		return tpaCity;
	}

	public void setTpaCity(String tpaCity) {
		this.tpaCity = tpaCity;
	}

	public String getTpaStateCode() {
		return tpaStateCode;
	}

	public void setTpaStateCode(String tpaStateCode) {
		this.tpaStateCode = tpaStateCode;
	}

	public String getTpaZip1() {
		return tpaZip1;
	}

	public void setTpaZip1(String tpaZip1) {
		this.tpaZip1 = tpaZip1;
	}

	public String getTpaZip2() {
		return tpaZip2;
	}

	public void setTpaZip2(String tpaZip2) {
		this.tpaZip2 = tpaZip2;
	}

	public String getTimeOfInjuryHr() {
		return timeOfInjuryHr;
	}

	public void setTimeOfInjuryHr(String timeOfInjuryHr) {
		this.timeOfInjuryHr = timeOfInjuryHr;
	}

	public String getTimeOfInjuryMin() {
		return timeOfInjuryMin;
	}

	public void setTimeOfInjuryMin(String timeOfInjuryMin) {
		this.timeOfInjuryMin = timeOfInjuryMin;
	}

	public String getInjuryOccurReason() {
		return injuryOccurReason;	
	}

	public void setInjuryOccurReason(String injuryOccurReason) {
		this.injuryOccurReason = injuryOccurReason;
	}

}
