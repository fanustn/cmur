package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity(name = "CMIndividualEntity")
@Table(name = "TNC_CUT_CM_INDV_RGST_H")
public class CMIndividualEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "CM_INDV_RGST_ID")
	private Long individualRegisterID;
	
	@Column(name = "RGST_STA")
	private Long registerSTA;
	
	@Column(name = "DTE_FORM_RCV")
	private Date dateFormRecieved;
	
	@Column(name = "CM_PRVR_RGST_ID")
	private Long previousRegisteredID;
	
	@Column(name = "INDV_FRST_NME")
	private String individualFisrtName;
	
	@Column(name = "INDV_MID_INIT")
	private String individualMidIntial;	
	
    @Column(name = "INDV_LAST_NME")
    private String individualLastName;
	
	@Column(name = "SSN")
	private Long ssn;
	
	@Column(name = "PHNE_NBR")
	private String phoneNumber;

	@Column(name = "TTL")
	private Long title;
	
	@Column(name = "JOB_TTL")
	private String jobTitle;
	
	@Column(name = "PRO")
	private Long pro;

	@Column(name = "LIC_NBR")
	private Long licNumber;

	@Column(name = "LIC_TYP")
	private Long licType;
	
	@Column(name = "EXPR_DTE")
	private Date expiryDate;
	
	@Column(name = "PRVR_SLF_CTRCT")
	private String prvrSelfCotrtr;

	@Column(name = "SIG_IND")
	private Long signatureInd;
	
	@Column(name = "RGST_NBR")
	private String registeredNumber;
	
	@Column(name = "RGST_STA_CMNT")
	private String registeredStaCmnt;

	@Column(name = "CMNT")
	private String cmnt;

	@Column(name = "DTE_RGST_LTR_SEND")
	private Date dateRegisteredLtrSend;
	
	@Column(name = "CLOS_DTE")
	private Date closingDate;
	

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;
	
	@Column(name = "REINS")
	private Long reins;

	@Column(name = "PRN_UPD")
	private Long prnUpd;

	// @Temporal(TemporalType.DATE) Temporal is not for Long 7.17.25
	@Column(name = "REINS_PRN_UPD")
	private Long reinsPrnUpd;
	
	@Column(name = "PSWD")
	private String password;
	
	@Column(name = "CMPT_ST")
	private String cmptSt;

	public Long getIndividualRegisterID() {
		return individualRegisterID;
	}

	public void setIndividualRegisterID(Long individualRegisterID) {
		this.individualRegisterID = individualRegisterID;
	}

	public Long getRegisterSTA() {
		return registerSTA;
	}

	public void setRegisterSTA(Long registerSTA) {
		this.registerSTA = registerSTA;
	}

	public Date getDateFormRecieved() {
		return dateFormRecieved;
	}

	public void setDateFormRecieved(Date dateFormRecieved) {
		this.dateFormRecieved = dateFormRecieved;
	}

	public Long getPreviousRegisteredID() {
		return previousRegisteredID;
	}

	public void setPreviousRegisteredID(Long previousRegisteredID) {
		this.previousRegisteredID = previousRegisteredID;
	}

	public String getIndividualFisrtName() {
		return individualFisrtName;
	}

	public void setIndividualFisrtName(String individualFisrtName) {
		this.individualFisrtName = individualFisrtName;
	}

	public String getNdividualMidIntial() {
		return individualMidIntial;
	}

	public void setNdividualMidIntial(String individualMidIntial) {
		this.individualMidIntial = individualMidIntial;
	}

	public String getIndividualLastName() {
		return individualLastName;
	}

	public void setIndividualLastName(String individualLastName) {
		this.individualLastName = individualLastName;
	}

	public Long getSsn() {
		return ssn;
	}

	public void setSsn(Long ssn) {
		this.ssn = ssn;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Long getTitle() {
		return title;
	}

	public void setTitle(Long title) {
		this.title = title;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public Long getPro() {
		return pro;
	}

	public void setPro(Long pro) {
		this.pro = pro;
	}

	public Long getLicNumber() {
		return licNumber;
	}

	public void setLicNumber(Long licNumber) {
		this.licNumber = licNumber;
	}

	public Long getLicType() {
		return licType;
	}

	public void setLicType(Long licType) {
		this.licType = licType;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getPrvrSelfCotrtr() {
		return prvrSelfCotrtr;
	}

	public void setPrvrSelfCotrtr(String prvrSelfCotrtr) {
		this.prvrSelfCotrtr = prvrSelfCotrtr;
	}

	public Long getSignatureInd() {
		return signatureInd;
	}

	public void setSignatureInd(Long signatureInd) {
		this.signatureInd = signatureInd;
	}

	public String getRegisteredNumber() {
		return registeredNumber;
	}

	public void setRegisteredNumber(String registeredNumber) {
		this.registeredNumber = registeredNumber;
	}

	public String getRegisteredStaCmnt() {
		return registeredStaCmnt;
	}

	public void setRegisteredStaCmnt(String registeredStaCmnt) {
		this.registeredStaCmnt = registeredStaCmnt;
	}

	public String getCmnt() {
		return cmnt;
	}

	public void setCmnt(String cmnt) {
		this.cmnt = cmnt;
	}

	public Date getDateRegisteredLtrSend() {
		return dateRegisteredLtrSend;
	}

	public void setDateRegisteredLtrSend(Date dateRegisteredLtrSend) {
		this.dateRegisteredLtrSend = dateRegisteredLtrSend;
	}

	public Date getClosingDate() {
		return closingDate;
	}

	public void setClosingDate(Date closingDate) {
		this.closingDate = closingDate;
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

	public Long getReins() {
		return reins;
	}

	public void setReins(Long reins) {
		this.reins = reins;
	}

	public Long getPrnUpd() {
		return prnUpd;
	}

	public void setPrnUpd(Long prnUpd) {
		this.prnUpd = prnUpd;
	}

	public Long getReinsPrnUpd() {
		return reinsPrnUpd;
	}

	public void setReinsPrnUpd(Long reinsPrnUpd) {
		this.reinsPrnUpd = reinsPrnUpd;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getCmptSt() {
		return cmptSt;
	}

	public void setCmptSt(String cmptSt) {
		this.cmptSt = cmptSt;
	}

}