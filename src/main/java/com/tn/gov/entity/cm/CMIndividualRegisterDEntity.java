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

@Entity(name = "CMIndividualRegisterDEntity")
@Table(name = "TNC_CUT_CM_INDV_REG_D")
public class CMIndividualRegisterDEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CUT_CM_INDV_RGST_D_SEQ")
	@SequenceGenerator(name = "TNC_CUT_CM_INDV_RGST_D_SEQ", sequenceName = "TNC_CUT_CM_INDV_RGST_D_SEQ", allocationSize=1)
	@Column(name = "CM_INDV_RGST_ID", nullable = false)
	private Long individualRegisterID;

	@Column(name = "CRDNT_CDE")
	private Integer crdntCode;

	@Column(name = "CERT_NBR")
	private String certNumber;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_ISS")
	private Date dateIssued;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_EXPR")
	private Date expiryDate;
	
	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	public Long getIndividualRegisterID() {
		return individualRegisterID;
	}

	public void setIndividualRegisterID(Long individualRegisterID) {
		this.individualRegisterID = individualRegisterID;
	}

	public Integer getCrdntCode() {
		return crdntCode;
	}

	public void setCrdntCode(Integer crdntCode) {
		this.crdntCode = crdntCode;
	}

	public String getCertNumber() {
		return certNumber;
	}

	public void setCertNumber(String certNumber) {
		this.certNumber = certNumber;
	}

	public Date getDateIssued() {
		return dateIssued;
	}

	public void setDateIssued(Date dateIssued) {
		this.dateIssued = dateIssued;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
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
		return "CMIndividualRegisterDEntity [individualRegisterID=" + individualRegisterID + ", crdntCode=" + crdntCode
				+ ", certNumber=" + certNumber + ", dateIssued=" + dateIssued + ", expiryDate=" + expiryDate
				+ ", userId=" + userId + ", dateCreated=" + dateCreated + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + "]";
	}
}