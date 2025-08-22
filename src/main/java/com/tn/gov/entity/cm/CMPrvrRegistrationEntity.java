package com.tn.gov.entity.cm;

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

@Entity(name = "CMPrvrRegistrationEntity")
@Table(name = "TNC_CUT_CM_PRVR_RGST")
public class CMPrvrRegistrationEntity implements Serializable {

	private static final long serialVersionUID = 4721943350054925L;

	@Id
	@Column(name = "CM_PRVR_RGST_ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CUT_CM_PRVR_RGST_SEQ")
	@SequenceGenerator(name = "TNC_CUT_CM_PRVR_RGST_SEQ", sequenceName = "TNC_CUT_CM_PRVR_RGST_SEQ", allocationSize =1) 
	// added this allocationSize =1 to avoid could not initiate id generator 7.18.25
	private Long registrationID;

	@Column(name = "RGST_STA")
	private Long registerSTA;

	@Column(name = "DTE_FORM_RCV")
	private Date dateFormRecieved;

	@Column(name = "CM_PRVR_CO_NME")
	private String providerCompanyName;

	@Column(name = "STR_1")
	private String street1;

	@Column(name = "STR_2")
	private String street2;

	@Column(name = "CTY")
	private String city;

	@Column(name = "ST")
	private String state;

	@Column(name = "ZIP1")
	private Long zip1;

	@Column(name = "ZIP2")
	private Long zip2;

	@Column(name = "PHNE_NBR")
	private String officePhoneNbr;

	@Column(name = "FAX_NBR")
	private String faxNbr;

	@Column(name = "EMAIL")
	private String email;

	@Column(name = "RGST_NBR")
	private String registrationNbr;

	@Column(name = "CMNT")
	private String cmnt;

	@Column(name = "SIG_IND")
	private Long sigInd;

	@Column(name = "DTE_RGST_LTR_SEND")
	private Date dateRgstLetterSend;
	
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
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CLOS_DTE")
	private Date closeDate;

	@Column(name = "VLDT")
	private Long vldt;

	@Column(name = "CMPT_ST")
	private String cmptSt;
	
	@Column(name = "COMPLY_OFFCR_NME")
	private String complianceOffcrName;
	
	@Column(name = "COMPLY_OFFCR_PHNE")
	private Long complianceOffcrPhone;
	
	@Column(name = "COMPLY_OFFCR_EMAIL")
	private String complianceOffcrEmail;
	
	@Column(name = "NBR_OF_CM_EMP")
	private Long nbrCaseMgrEmployees;
	
	@Transient
	private String action;
	

	
	public Long getRegistrationID() {
		return registrationID;
	}

	public void setRegistrationID(Long registrationID) {
		this.registrationID = registrationID;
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

	public String getProviderCompanyName() {
		return providerCompanyName;
	}

	public void setProviderCompanyName(String providerCompanyName) {
		this.providerCompanyName = providerCompanyName;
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

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Long getZip1() {
		return zip1;
	}

	public void setZip1(Long zip1) {
		this.zip1 = zip1;
	}

	public Long getZip2() {
		return zip2;
	}

	public void setZip2(Long zip2) {
		this.zip2 = zip2;
	}

	public String getOfficePhoneNbr() {
		return officePhoneNbr;
	}

	public void setOfficePhoneNbr(String officePhoneNbr) {
		this.officePhoneNbr = officePhoneNbr;
	}

	public String getFaxNbr() {
		return faxNbr;
	}

	public void setFaxNbr(String faxNbr) {
		this.faxNbr = faxNbr;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRegistrationNbr() {
		return registrationNbr;
	}

	public void setRegistrationNbr(String registrationNbr) {
		this.registrationNbr = registrationNbr;
	}

	public String getCmnt() {
		return cmnt;
	}

	public void setCmnt(String cmnt) {
		this.cmnt = cmnt;
	}

	public Long getSigInd() {
		return sigInd;
	}

	public void setSigInd(Long sigInd) {
		this.sigInd = sigInd;
	}

	public Date getDateRgstLetterSend() {
		return dateRgstLetterSend;
	}

	public void setDateRgstLetterSend(Date dateRgstLetterSend) {
		this.dateRgstLetterSend = dateRgstLetterSend;
	}

	public Long getVldt() {
		return vldt;
	}

	public void setVldt(Long vldt) {
		this.vldt = vldt;
	}

	public String getCmptSt() {
		return cmptSt;
	}

	public void setCmptSt(String cmptSt) {
		this.cmptSt = cmptSt;
	}

	public String getComplianceOffcrName() {
		return complianceOffcrName;
	}

	public void setComplianceOffcrName(String complianceOffcrName) {
		this.complianceOffcrName = complianceOffcrName;
	}

	public Long getComplianceOffcrPhone() {
		return complianceOffcrPhone;
	}

	public void setComplianceOffcrPhone(Long complianceOffcrPhone) {
		this.complianceOffcrPhone = complianceOffcrPhone;
	}

	public String getComplianceOffcrEmail() {
		return complianceOffcrEmail;
	}

	public void setComplianceOffcrEmail(String complianceOffcrEmail) {
		this.complianceOffcrEmail = complianceOffcrEmail;
	}

	public Long getNbrCaseMgrEmployees() {
		return nbrCaseMgrEmployees;
	}

	public void setNbrCaseMgrEmployees(Long nbrCaseMgrEmployees) {
		this.nbrCaseMgrEmployees = nbrCaseMgrEmployees;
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
	
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "CMPrvrRegisterEntity [registrationID=" + registrationID + ", registerSTA=" + registerSTA
				+ ", dateFormRecieved=" + dateFormRecieved + ", providerCompanyName=" + providerCompanyName
				+ ", street1=" + street1 + ", street2=" + street2 + ", city=" + city + ", state="
				+ state + ", zip1=" + zip1 + ", zip2=" + zip2 + ", officePhoneNbr=" + officePhoneNbr
				+ ", faxNbr=" + faxNbr + ", email=" + email + ", registrationNbr=" + registrationNbr
				+ ", cmnt=" + cmnt + ", sigInd=" + sigInd + ", dateRgstLetterSend="
				+ dateRgstLetterSend + ", userId=" + userId + ", dateCreated=" + dateCreated + ", lastUpdatedBy="
				+ lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", closeDate=" + closeDate
				+ ", vldt=" + vldt + ", cmptSt=" + cmptSt 
				+ ", complianceOffcrName=" + complianceOffcrName + ", complianceOffcrPhone=" + complianceOffcrPhone
				+ ", complianceOffcrEmail=" + complianceOffcrEmail + ", nbrCaseMgrEmployees=" + nbrCaseMgrEmployees
				+ ", action=" + action + "]";
	}	
}
