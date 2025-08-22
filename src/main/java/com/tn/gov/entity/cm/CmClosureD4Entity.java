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

@Entity(name = "CmClosureD4Entity")
@Table(name = "TNC_CUT_CM_CLOSURE_D4")
public class CmClosureD4Entity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

     @Id
	@Column(name = "CM_CLOS_ID")
	private Long cmClosureId;

	@Column(name = "MED_CARE_ID")
	private Long cmMedCareId;

	@Column(name = "SPCL_CDE")
	private String cmSpecialCode;

	@Column(name = "CM_SEC_RGST_ID")
	private Long cmSecRegId;

	@Column(name = "USERID")
	private Long cmUserId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Column(name = "MED_CARE_FRST_NME")
	private String cmMedCarweFirstName;

	@Column(name = "MED_CARE_MID_INI")
	private String cmMedCarweMidInit;

	@Column(name = "MED_CARE_LAST_NME")
	private String cmMedCarweLastName;

	@Column(name = "LIC_NBR")
	private Long cmLicNumber;
	@Transient
	private String action;

	@Transient
	private String success;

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

	public Long getCmClosureId() {
		return cmClosureId;
	}

	public void setCmClosureId(Long cmClosureId) {
		this.cmClosureId = cmClosureId;
	}

	public Long getCmMedCareId() {
		return cmMedCareId;
	}

	public void setCmMedCareId(Long cmMedCareId) {
		this.cmMedCareId = cmMedCareId;
	}

	public String getCmSpecialCode() {
		return cmSpecialCode;
	}

	public void setCmSpecialCode(String cmSpecialCode) {
		this.cmSpecialCode = cmSpecialCode;
	}

	public Long getCmSecRegId() {
		return cmSecRegId;
	}

	public void setCmSecRegId(Long cmSecRegId) {
		this.cmSecRegId = cmSecRegId;
	}

	public Long getCmUserId() {
		return cmUserId;
	}

	public void setCmUserId(Long cmUserId) {
		this.cmUserId = cmUserId;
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

	public String getCmMedCarweFirstName() {
		return cmMedCarweFirstName;
	}

	public void setCmMedCarweFirstName(String cmMedCarweFirstName) {
		this.cmMedCarweFirstName = cmMedCarweFirstName;
	}

	public String getCmMedCarweMidInit() {
		return cmMedCarweMidInit;
	}

	public void setCmMedCarweMidInit(String cmMedCarweMidInit) {
		this.cmMedCarweMidInit = cmMedCarweMidInit;
	}

	public String getCmMedCarweLastName() {
		return cmMedCarweLastName;
	}

	public void setCmMedCarweLastName(String cmMedCarweLastName) {
		this.cmMedCarweLastName = cmMedCarweLastName;
	}

	public Long getCmLicNumber() {
		return cmLicNumber;
	}

	public void setCmLicNumber(Long cmLicNumber) {
		this.cmLicNumber = cmLicNumber;
	}

}
