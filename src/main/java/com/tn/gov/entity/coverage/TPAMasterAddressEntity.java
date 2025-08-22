package com.tn.gov.entity.coverage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "TPAMasterAddressEntity")
@Table(name = "TNC_COT_TPA_ADDRESS")
public class TPAMasterAddressEntity implements Serializable {

	private static final long serialVersionUID = 8775935638578971292L;
	@Id
	//@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_COT_TPA_ADDR_SEQ")
	//@SequenceGenerator(name = "TNC_COT_TPA_ADDR_SEQ", sequenceName = "TNC_COT_TPA_ADDR_SEQ", allocationSize = 1)
	@Column(name = "THRD_PARTY_ADDR_ID")
	private Long addressId;

	@Column(name = "ADDR_TYP")
	private Integer addrType;

	@Column(name = "THRD_PARTY_ADM_ID")
	private Long tpaId;

	@Column(name = "RLT_THRD_PARTY_ADM_ID")
	private Long relatedTPAId;

	@Column(name = "STR1")
	private String street1;
	@Column(name = "STR2")
	private String street2;
	@Column(name = "ST_CDE")
	private String stateCode;
	@Column(name = "CNTY_CDE")
	private Long countyCode;
	@Column(name = "CTY_NME")
	private String cityName;	
	@Column(name = "ZIP1")
	private Integer zip1;
	@Column(name = "ZIP2")
	private Integer zip2;
	@Column(name = "PHNE")
	private String telephone;
	@Column(name = "FAX")
	private String fax;
	@Column(name = "EMAIL")
	private String email;
	@Column(name = "OUT_CTRY_ADDR")
	private String outOfCountryAddress;	
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	@Column(name = "USERID", length = 10, updatable = false)
	private String userId;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_CRTE", nullable = false, updatable = false)
	private Date createdDate;
	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT", nullable = false)
	private Date lastUpdatedDate;
	@Column(name = "HST_FLG")
	private Integer historyFlag;
	@Column(name = "VLDT")
	private Integer validated;
	@Column(name = "EDI_FLG")
	private Integer ediFlag;

	@Transient
	private String action;
	
	@Transient
	private String stateName;

	/**
	 * @return the addressId
	 */
	public Long getAddressId() {
		return addressId;
	}

	/**
	 * @param addressId the addressId to set
	 */
	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}

	/**
	 * @return the addrType
	 */
	public Integer getAddrType() {
		return addrType;
	}

	/**
	 * @param addrType the addrType to set
	 */
	public void setAddrType(Integer addrType) {
		this.addrType = addrType;
	}

	/**
	 * @return the tpaId
	 */
	public Long getTpaId() {
		return tpaId;
	}

	/**
	 * @param tpaId the tpaId to set
	 */
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}

	/**
	 * @return the relatedTPAId
	 */
	public Long getRelatedTPAId() {
		return relatedTPAId;
	}

	/**
	 * @param relatedTPAId the relatedTPAId to set
	 */
	public void setRelatedTPAId(Long relatedTPAId) {
		this.relatedTPAId = relatedTPAId;
	}

	/**
	 * @return the street1
	 */
	public String getStreet1() {
		return street1;
	}

	/**
	 * @param street1 the street1 to set
	 */
	public void setStreet1(String street1) {
		this.street1 = street1;
	}

	/**
	 * @return the street2
	 */
	public String getStreet2() {
		return street2;
	}

	/**
	 * @param street2 the street2 to set
	 */
	public void setStreet2(String street2) {
		this.street2 = street2;
	}

	/**
	 * @return the stateCode
	 */
	public String getStateCode() {
		return stateCode;
	}

	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 * @return the countyCode
	 */
	public Long getCountyCode() {
		return countyCode;
	}

	/**
	 * @param countyCode the countyCode to set
	 */
	public void setCountyCode(Long countyCode) {
		this.countyCode = countyCode;
	}

	/**
	 * @return the cityName
	 */
	public String getCityName() {
		return cityName;
	}

	/**
	 * @param cityName the cityName to set
	 */
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	/**
	 * @return the zip1
	 */
	public Integer getZip1() {
		return zip1;
	}

	/**
	 * @param zip1 the zip1 to set
	 */
	public void setZip1(Integer zip1) {
		this.zip1 = zip1;
	}

	/**
	 * @return the zip2
	 */
	public Integer getZip2() {
		return zip2;
	}

	/**
	 * @param zip2 the zip2 to set
	 */
	public void setZip2(Integer zip2) {
		this.zip2 = zip2;
	}

	/**
	 * @return the telephone
	 */
	public String getTelephone() {
		return telephone;
	}

	/**
	 * @param telephone the telephone to set
	 */
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	/**
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}

	/**
	 * @param fax the fax to set
	 */
	public void setFax(String fax) {
		this.fax = fax;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return the outOfCountryAddress
	 */
	public String getOutOfCountryAddress() {
		return outOfCountryAddress;
	}

	/**
	 * @param outOfCountryAddress the outOfCountryAddress to set
	 */
	public void setOutOfCountryAddress(String outOfCountryAddress) {
		this.outOfCountryAddress = outOfCountryAddress;
	}

	/**
	 * @return the closeDate
	 */
	public Date getCloseDate() {
		return closeDate;
	}

	/**
	 * @param closeDate the closeDate to set
	 */
	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}

	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * @return the createdDate
	 */
	public Date getCreatedDate() {
		return createdDate;
	}

	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	/**
	 * @return the lastUpdatedDate
	 */
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	/**
	 * @param lastUpdatedDate the lastUpdatedDate to set
	 */
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	/**
	 * @return the historyFlag
	 */
	public Integer getHistoryFlag() {
		return historyFlag;
	}

	/**
	 * @param historyFlag the historyFlag to set
	 */
	public void setHistoryFlag(Integer historyFlag) {
		this.historyFlag = historyFlag;
	}

	/**
	 * @return the validated
	 */
	public Integer getValidated() {
		return validated;
	}

	/**
	 * @param validated the validated to set
	 */
	public void setValidated(Integer validated) {
		this.validated = validated;
	}

	/**
	 * @return the ediFlag
	 */
	public Integer getEdiFlag() {
		return ediFlag;
	}

	/**
	 * @param ediFlag the ediFlag to set
	 */
	public void setEdiFlag(Integer ediFlag) {
		this.ediFlag = ediFlag;
	}

	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}
	

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "TPAMasterAddressEntity [addressId=" + addressId + ", addrType=" + addrType + ", tpaId=" + tpaId
				+ ", relatedTPAId=" + relatedTPAId + ", street1=" + street1 + ", street2=" + street2 + ", stateCode="
				+ stateCode + ", countyCode=" + countyCode + ", cityName=" + cityName + ", zip1=" + zip1 + ", zip2="
				+ zip2 + ", telephone=" + telephone + ", fax=" + fax + ", email=" + email + ", outOfCountryAddress="
				+ outOfCountryAddress + ", closeDate=" + closeDate + ", userId=" + userId + ", createdDate="
				+ createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate
				+ ", historyFlag=" + historyFlag + ", validated=" + validated + ", ediFlag=" + ediFlag + ", action="
				+ action + "]";
	}

	
	

}
