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

@Entity(name = "URRegistrationEntity")
@Table(name = "TNC_CUT_UR_PRVR_RGST_H")
public class URPrvrRegistrationHEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id	
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CUT_UR_PRVR_RGST_H_SEQ")
	@SequenceGenerator(name = "TNC_CUT_UR_PRVR_RGST_H_SEQ", sequenceName = "TNC_CUT_UR_PRVR_RGST_H_SEQ", allocationSize = 1)
	@Column(name = "UR_RGST_ID")
	private Long urRegistrationID;

	@Column(name = "RGST_STA")
	private Long registerSTA;

	@Column(name = "DTE_FORM_RCV")
	private Date dateFormRecieved;

	@Column(name = "UR_PRVR_CO_NME")
	private String urProviderCompanyName;

	@Column(name = "STR_1")
	private String urStreet1;

	@Column(name = "STR_2")
	private String urStreet2;

	@Column(name = "CTY")
	private String urCity;

	@Column(name = "ST")
	private String urState;

	@Column(name = "ZIP1")
	private Long urZip1;

	@Column(name = "ZIP2")
	private Long urZip2;

	@Column(name = "OFF_PHNE_NBR")
	private String urOfficePhoneNbr;

	@Column(name = "FAX_NBR")
	private String urFaxNbr;

	@Column(name = "EMAIL")
	private String urEmail;

	@Column(name = "RGST_NBR")
	private String urRegistrationNbr;

	@Column(name = "RGST_STA_CMNT")
	private String urRgstStaCmnt;

	@Column(name = "CMNT")
	private String urCmnt;

	@Column(name = "DTE_RGST_LTR_SENT")
	private Date urDateRgstLetterSent;

	@Column(name = "CMRCE_INS_LIC_NBR")
	private Long urCmrceInsLicNbr;

	@Column(name = "PRVR_SUB_CTRCT")
	private String urPrvrSubContract;

	@Column(name = "SBMT_BY")
	private String urSubmitBy;

	@Column(name = "TTL")
	private String urTitle;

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

	@Column(name = "PSWD")
	private String password;

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getUrRegistrationID() {
		return urRegistrationID;
	}

	public void setUrRegistrationID(Long urRegistrationID) {
		this.urRegistrationID = urRegistrationID;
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

	public String getUrProviderCompanyName() {
		return urProviderCompanyName;
	}

	public void setUrProviderCompanyName(String urProviderCompanyName) {
		this.urProviderCompanyName = urProviderCompanyName;
	}

	public String getUrStreet1() {
		return urStreet1;
	}

	public void setUrStreet1(String urStreet1) {
		this.urStreet1 = urStreet1;
	}

	public String getUrStreet2() {
		return urStreet2;
	}

	public void setUrStreet2(String urStreet2) {
		this.urStreet2 = urStreet2;
	}

	public String getUrCity() {
		return urCity;
	}

	public void setUrCity(String urCity) {
		this.urCity = urCity;
	}

	public String getUrState() {
		return urState;
	}

	public void setUrState(String urState) {
		this.urState = urState;
	}

	public Long getUrZip1() {
		return urZip1;
	}

	public void setUrZip1(Long urZip1) {
		this.urZip1 = urZip1;
	}

	public Long getUrZip2() {
		return urZip2;
	}

	public void setUrZip2(Long urZip2) {
		this.urZip2 = urZip2;
	}

	public String getUrOfficePhoneNbr() {
		return urOfficePhoneNbr;
	}

	public void setUrOfficePhoneNbr(String urOfficePhoneNbr) {
		this.urOfficePhoneNbr = urOfficePhoneNbr;
	}

	public String getUrFaxNbr() {
		return urFaxNbr;
	}

	public void setUrFaxNbr(String urFaxNbr) {
		this.urFaxNbr = urFaxNbr;
	}

	public String getUrEmail() {
		return urEmail;
	}

	public void setUrEmail(String urEmail) {
		this.urEmail = urEmail;
	}

	public String getUrRegistrationNbr() {
		return urRegistrationNbr;
	}

	public void setUrRegistrationNbr(String urRegistrationNbr) {
		this.urRegistrationNbr = urRegistrationNbr;
	}

	public String getUrRgstStaCmnt() {
		return urRgstStaCmnt;
	}

	public void setUrRgstStaCmnt(String urRgstStaCmnt) {
		this.urRgstStaCmnt = urRgstStaCmnt;
	}

	public String getUrCmnt() {
		return urCmnt;
	}

	public void setUrCmnt(String urCmnt) {
		this.urCmnt = urCmnt;
	}

	public Date getUrDateRgstLetterSent() {
		return urDateRgstLetterSent;
	}

	public void setUrDateRgstLetterSent(Date urDateRgstLetterSent) {
		this.urDateRgstLetterSent = urDateRgstLetterSent;
	}

	public Long getUrCmrceInsLicNbr() {
		return urCmrceInsLicNbr;
	}

	public void setUrCmrceInsLicNbr(Long urCmrceInsLicNbr) {
		this.urCmrceInsLicNbr = urCmrceInsLicNbr;
	}

	public String getUrPrvrSubContract() {
		return urPrvrSubContract;
	}

	public void setUrPrvrSubContract(String urPrvrSubContract) {
		this.urPrvrSubContract = urPrvrSubContract;
	}

	public String getUrSubmitBy() {
		return urSubmitBy;
	}

	public void setUrSubmitBy(String urSubmitBy) {
		this.urSubmitBy = urSubmitBy;
	}

	public String getUrTitle() {
		return urTitle;
	}

	public void setUrTitle(String urTitle) {
		this.urTitle = urTitle;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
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

	@Override
	public String toString() {
		return "URRegistrationEntity [urRegistrationID=" + urRegistrationID + ", registerSTA=" + registerSTA
				+ ", dateFormRecieved=" + dateFormRecieved + ", urProviderCompanyName=" + urProviderCompanyName
				+ ", urStreet1=" + urStreet1 + ", urStreet2=" + urStreet2 + ", urCity=" + urCity + ", urState="
				+ urState + ", urZip1=" + urZip1 + ", urZip2=" + urZip2 + ", urOfficePhoneNbr=" + urOfficePhoneNbr
				+ ", urFaxNbr=" + urFaxNbr + ", urEmail=" + urEmail + ", urRegistrationNbr=" + urRegistrationNbr
				+ ", urRgstStaCmnt=" + urRgstStaCmnt + ", urCmnt=" + urCmnt + ", urDateRgstLetterSent="
				+ urDateRgstLetterSent + ", urCmrceInsLicNbr=" + urCmrceInsLicNbr + ", urPrvrSubContract="
				+ urPrvrSubContract + ", urSubmitBy=" + urSubmitBy + ", urTitle=" + urTitle + ", closeDate=" + closeDate
				+ ", userId=" + userId + ", dateCreated=" + dateCreated + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", password=" + password + "]";
	}
}
