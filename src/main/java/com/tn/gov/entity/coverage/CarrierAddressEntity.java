package com.tn.gov.entity.coverage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "CarrierAddressEntity")
@Table(name = "TNC_COT_CARRIER_ADDRESS")
public class CarrierAddressEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "CARR_ADDR_ID", nullable = false)
	private Long carrierAddrId;	
	@Column(name = "ADDR_TYP")
	private Integer addrType;	
	@Column(name = "ST_CDE")
	private String stateCode;	
	@Column(name = "CTY_NME")
	private String cityName;	
	@Column(name = "CARR_ID")
	private Long carrierId;	
	@Column(name = "RLT_CARR_ID")
	private Long relatedCarrierId;	
	@Column(name = "STR1")
	private String street1;	
	@Column(name = "STR2")
	private String street2;
	@Column(name = "CNTY_CDE")
	private Long countyCode;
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
	@Column(name = "USERID")
	private String userId;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_CRTE")
	private Date createdDate;
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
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
	 * @return the carrierAddrId
	 */
	public Long getCarrierAddrId() {
		return carrierAddrId;
	}

	/**
	 * @param carrierAddrId the carrierAddrId to set
	 */
	public void setCarrierAddrId(Long carrierAddrId) {
		this.carrierAddrId = carrierAddrId;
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
	 * @return the carrierId
	 */
	public Long getCarrierId() {
		return carrierId;
	}

	/**
	 * @param carrierId the carrierId to set
	 */
	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	/**
	 * @return the relatedCarrierId
	 */
	public Long getRelatedCarrierId() {
		return relatedCarrierId;
	}

	/**
	 * @param relatedCarrierId the relatedCarrierId to set
	 */
	public void setRelatedCarrierId(Long relatedCarrierId) {
		this.relatedCarrierId = relatedCarrierId;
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
		return "CarrierAddressEntity [carrierAddrId=" + carrierAddrId + ", addrType=" + addrType + ", stateCode="
				+ stateCode + ", cityName=" + cityName + ", carrierId=" + carrierId + ", relatedCarrierId="
				+ relatedCarrierId + ", street1=" + street1 + ", street2=" + street2 + ", countyCode=" + countyCode
				+ ", zip1=" + zip1 + ", zip2=" + zip2 + ", telephone=" + telephone + ", fax=" + fax + ", email=" + email
				+ ", outOfCountryAddress=" + outOfCountryAddress + ", closeDate=" + closeDate + ", userId=" + userId
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", historyFlag=" + historyFlag + ", validated=" + validated + ", ediFlag=" + ediFlag
				+ ", action=" + action + "]";
	}

	

	
}
