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

@Entity(name = "CarrierMasterEntity")
@Table(name = "TNC_COT_CARRIER")
public class CarrierMasterEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	/*@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="CARR_ID_SEQ")
	@SequenceGenerator(name="CARR_ID_SEQ", sequenceName="CARR_ID_SEQ", allocationSize=1)*/
	@Column(name = "CARR_ID", nullable = false)
	private Long carrierId;
	
	@Column(name = "CARR_TYP")
	private Integer carrierType;
	
	@Column(name = "CARR_NME")
	private String carrierName;
	
	@Column(name = "RLT_CARR_ID")
	private Long relatedCarrierId;
	
	@Column(name = "CMRCE_INS_ID")
	private Integer commerceInsId;
	
	@Column(name = "STA")
	private Integer status;	
	
	@Temporal(TemporalType.DATE)
    @Column(name = "ORIG_DTE")
    private Date originalDate;
	
	@Column(name = "CARR_FEIN")
	private String carrierFein;
	
	@Column(name = "CARR_SFX")
	private String carrierSfx;
	
	@Column(name = "EDI_FLG")
	private Integer ediFlag;

	@Column(name = "COT_ITEM")
	private Long carrierItem;
	
	@Column(name = "POC_VEND_ID")
	private Integer pocVendorId;
	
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
    
    @Transient
	private String action;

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
	 * @return the carrierType
	 */
	public Integer getCarrierType() {
		return carrierType;
	}

	/**
	 * @param carrierType the carrierType to set
	 */
	public void setCarrierType(Integer carrierType) {
		this.carrierType = carrierType;
	}

	/**
	 * @return the carrierName
	 */
	public String getCarrierName() {
		return carrierName;
	}

	/**
	 * @param carrierName the carrierName to set
	 */
	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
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
	 * @return the commerceInsId
	 */
	public Integer getCommerceInsId() {
		return commerceInsId;
	}

	/**
	 * @param commerceInsId the commerceInsId to set
	 */
	public void setCommerceInsId(Integer commerceInsId) {
		this.commerceInsId = commerceInsId;
	}

	/**
	 * @return the status
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * @return the originalDate
	 */
	public Date getOriginalDate() {
		return originalDate;
	}

	/**
	 * @param originalDate the originalDate to set
	 */
	public void setOriginalDate(Date originalDate) {
		this.originalDate = originalDate;
	}

	/**
	 * @return the carrierFein
	 */
	public String getCarrierFein() {
		return carrierFein;
	}

	/**
	 * @param carrierFein the carrierFein to set
	 */
	public void setCarrierFein(String carrierFein) {
		this.carrierFein = carrierFein;
	}

	/**
	 * @return the carrierSfx
	 */
	public String getCarrierSfx() {
		return carrierSfx;
	}

	/**
	 * @param carrierSfx the carrierSfx to set
	 */
	public void setCarrierSfx(String carrierSfx) {
		this.carrierSfx = carrierSfx;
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
	 * @return the carrierItem
	 */
	public Long getCarrierItem() {
		return carrierItem;
	}

	/**
	 * @param carrierItem the carrierItem to set
	 */
	public void setCarrierItem(Long carrierItem) {
		this.carrierItem = carrierItem;
	}

	/**
	 * @return the pocVendorId
	 */
	public Integer getPocVendorId() {
		return pocVendorId;
	}

	/**
	 * @param pocVendorId the pocVendorId to set
	 */
	public void setPocVendorId(Integer pocVendorId) {
		this.pocVendorId = pocVendorId;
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

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "CarrierMasterEntity [carrierId=" + carrierId + ", carrierType=" + carrierType + ", carrierName="
				+ carrierName + ", relatedCarrierId=" + relatedCarrierId + ", commerceInsId=" + commerceInsId
				+ ", status=" + status + ", originalDate=" + originalDate + ", carrierFein=" + carrierFein
				+ ", carrierSfx=" + carrierSfx + ", ediFlag=" + ediFlag + ", pocVendorId=" + pocVendorId + ", userId="
				+ userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", action=" + action + ", getCarrierId()=" + getCarrierId() + ", getCarrierType()="
				+ getCarrierType() + ", getCarrierName()=" + getCarrierName() + ", getRelatedCarrierId()="
				+ getRelatedCarrierId() + ", getCommerceInsId()=" + getCommerceInsId() + ", getStatus()=" + getStatus()
				+ ", getOriginalDate()=" + getOriginalDate() + ", getCarrierFein()=" + getCarrierFein()
				+ ", getCarrierSfx()=" + getCarrierSfx() + ", getEdiFlag()=" + getEdiFlag() + ", getPocVendorId()="
				
				+ getPocVendorId() + ", getCarrierItem()=" + getCarrierItem() + ", getUserId()=" + getUserId() + ", getCreatedDate()=" + getCreatedDate()
				+ ", getLastUpdatedBy()=" + getLastUpdatedBy() + ", getLastUpdatedDate()=" + getLastUpdatedDate()
				+ ", getAction()=" + getAction() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
	
	
	
}
