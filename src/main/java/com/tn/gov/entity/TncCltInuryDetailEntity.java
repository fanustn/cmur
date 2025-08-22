package com.tn.gov.entity;
import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name="TncCltInuryDetailEntity")
@Table(name="TNC_CLT_INJURY_DETAIL")
public class TncCltInuryDetailEntity implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1777094995092561357L;
	
	@Id
	@Column(name = "INJR_DTL_ID")
	private Long injrDtlId;
	
	@Column(name = "CLM_TRAN_NBR")
	private Long claimTranNbr;
	
	@Column(name = "INJR_BODY_PART_ID")
	private String injrBodyPartId;
	
	@Column(name = "NATR_OF_INJR")
	private Long natrOfInjr;
	
	@Column(name = "TYP")
	private String typ;
	
	@Column(name = "SRCE")
	private String source;
	
	@Column(name = "AGY")
	private String agency;
	
	@Column(name = "DSBL")
	private String disable;
	
	@Column(name = "USERID",length = 10,updatable=false)
	private String userId;
	
	@Column(name = "DTE_CRTE", nullable = false, updatable=false)
	private Date createdDate;
	
	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
	@Column(name = "DTE_LAST_UPDT", nullable = false)
	private Date lastUpdatedDate;
	
	@Column(name="IA_BODY_PART_CAT_ID")
	private String iaBodyPartCatId;
	
	@Column(name="IA_SRCE_CAT_ID")
	private String idSrceCatId;
	
	@Column(name="EDI_FLG")
	private Integer ediFlag;
	
	@Transient
	private String action;
	
	@Transient
	private String iaBodyPartCatDesc;
	
	@Transient
	private String idBodyPartDesc;
	
	@Transient
	private String natrOfInrDesc;
	
	@Transient
	private String iaSrceCatDesc;
	
	@Transient
	private String iaSrceDesc;

	public Long getInjrDtlId() {
		return injrDtlId;
	}

	public void setInjrDtlId(Long injrDtlId) {
		this.injrDtlId = injrDtlId;
	}

	public Long getClaimTranNbr() {
		return claimTranNbr;
	}

	public void setClaimTranNbr(Long claimTranNbr) {
		this.claimTranNbr = claimTranNbr;
	}

	public String getInjrBodyPartId() {
		return injrBodyPartId;
	}

	public void setInjrBodyPartId(String injrBodyPartId) {
		this.injrBodyPartId = injrBodyPartId;
	}

	public Long getNatrOfInjr() {
		return natrOfInjr;
	}

	public void setNatrOfInjr(Long natrOfInjr) {
		this.natrOfInjr = natrOfInjr;
	}

	public String getTyp() {
		return typ;
	}

	public void setTyp(String typ) {
		this.typ = typ;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getAgency() {
		return agency;
	}

	public void setAgency(String agency) {
		this.agency = agency;
	}

	public String getDisable() {
		return disable;
	}

	public void setDisable(String disable) {
		this.disable = disable;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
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

	public String getIaBodyPartCatId() {
		return iaBodyPartCatId;
	}

	public void setIaBodyPartCatId(String iaBodyPartCatId) {
		this.iaBodyPartCatId = iaBodyPartCatId;
	}

	public String getIdSrceCatId() {
		return idSrceCatId;
	}

	public void setIdSrceCatId(String idSrceCatId) {
		this.idSrceCatId = idSrceCatId;
	}

	public Integer getEdiFlag() {
		return ediFlag;
	}

	public void setEdiFlag(Integer ediFlag) {
		this.ediFlag = ediFlag;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getIaBodyPartCatDesc() {
		return iaBodyPartCatDesc;
	}

	public void setIaBodyPartCatDesc(String iaBodyPartCatDesc) {
		this.iaBodyPartCatDesc = iaBodyPartCatDesc;
	}

	public String getIdBodyPartDesc() {
		return idBodyPartDesc;
	}

	public void setIdBodyPartDesc(String idBodyPartDesc) {
		this.idBodyPartDesc = idBodyPartDesc;
	}

	public String getNatrOfInrDesc() {
		return natrOfInrDesc;
	}

	public void setNatrOfInrDesc(String natrOfInrDesc) {
		this.natrOfInrDesc = natrOfInrDesc;
	}

	public String getIaSrceCatDesc() {
		return iaSrceCatDesc;
	}

	public void setIaSrceCatDesc(String iaSrceCatDesc) {
		this.iaSrceCatDesc = iaSrceCatDesc;
	}

	public String getIaSrceDesc() {
		return iaSrceDesc;
	}

	public void setIaSrceDesc(String iaSrceDesc) {
		this.iaSrceDesc = iaSrceDesc;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((agency == null) ? 0 : agency.hashCode());
		result = prime * result + ((claimTranNbr == null) ? 0 : claimTranNbr.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((disable == null) ? 0 : disable.hashCode());
		result = prime * result + ((ediFlag == null) ? 0 : ediFlag.hashCode());
		result = prime * result + ((iaBodyPartCatDesc == null) ? 0 : iaBodyPartCatDesc.hashCode());
		result = prime * result + ((iaBodyPartCatId == null) ? 0 : iaBodyPartCatId.hashCode());
		result = prime * result + ((iaSrceCatDesc == null) ? 0 : iaSrceCatDesc.hashCode());
		result = prime * result + ((iaSrceDesc == null) ? 0 : iaSrceDesc.hashCode());
		result = prime * result + ((idBodyPartDesc == null) ? 0 : idBodyPartDesc.hashCode());
		result = prime * result + ((idSrceCatId == null) ? 0 : idSrceCatId.hashCode());
		result = prime * result + ((injrBodyPartId == null) ? 0 : injrBodyPartId.hashCode());
		result = prime * result + ((injrDtlId == null) ? 0 : injrDtlId.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((natrOfInjr == null) ? 0 : natrOfInjr.hashCode());
		result = prime * result + ((natrOfInrDesc == null) ? 0 : natrOfInrDesc.hashCode());
		result = prime * result + ((source == null) ? 0 : source.hashCode());
		result = prime * result + ((typ == null) ? 0 : typ.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TncCltInuryDetailEntity other = (TncCltInuryDetailEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (agency == null) {
			if (other.agency != null)
				return false;
		} else if (!agency.equals(other.agency))
			return false;
		if (claimTranNbr == null) {
			if (other.claimTranNbr != null)
				return false;
		} else if (!claimTranNbr.equals(other.claimTranNbr))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (disable == null) {
			if (other.disable != null)
				return false;
		} else if (!disable.equals(other.disable))
			return false;
		if (ediFlag == null) {
			if (other.ediFlag != null)
				return false;
		} else if (!ediFlag.equals(other.ediFlag))
			return false;
		if (iaBodyPartCatDesc == null) {
			if (other.iaBodyPartCatDesc != null)
				return false;
		} else if (!iaBodyPartCatDesc.equals(other.iaBodyPartCatDesc))
			return false;
		if (iaBodyPartCatId == null) {
			if (other.iaBodyPartCatId != null)
				return false;
		} else if (!iaBodyPartCatId.equals(other.iaBodyPartCatId))
			return false;
		if (iaSrceCatDesc == null) {
			if (other.iaSrceCatDesc != null)
				return false;
		} else if (!iaSrceCatDesc.equals(other.iaSrceCatDesc))
			return false;
		if (iaSrceDesc == null) {
			if (other.iaSrceDesc != null)
				return false;
		} else if (!iaSrceDesc.equals(other.iaSrceDesc))
			return false;
		if (idBodyPartDesc == null) {
			if (other.idBodyPartDesc != null)
				return false;
		} else if (!idBodyPartDesc.equals(other.idBodyPartDesc))
			return false;
		if (idSrceCatId == null) {
			if (other.idSrceCatId != null)
				return false;
		} else if (!idSrceCatId.equals(other.idSrceCatId))
			return false;
		if (injrBodyPartId == null) {
			if (other.injrBodyPartId != null)
				return false;
		} else if (!injrBodyPartId.equals(other.injrBodyPartId))
			return false;
		if (injrDtlId == null) {
			if (other.injrDtlId != null)
				return false;
		} else if (!injrDtlId.equals(other.injrDtlId))
			return false;
		if (lastUpdatedBy == null) {
			if (other.lastUpdatedBy != null)
				return false;
		} else if (!lastUpdatedBy.equals(other.lastUpdatedBy))
			return false;
		if (lastUpdatedDate == null) {
			if (other.lastUpdatedDate != null)
				return false;
		} else if (!lastUpdatedDate.equals(other.lastUpdatedDate))
			return false;
		if (natrOfInjr == null) {
			if (other.natrOfInjr != null)
				return false;
		} else if (!natrOfInjr.equals(other.natrOfInjr))
			return false;
		if (natrOfInrDesc == null) {
			if (other.natrOfInrDesc != null)
				return false;
		} else if (!natrOfInrDesc.equals(other.natrOfInrDesc))
			return false;
		if (source == null) {
			if (other.source != null)
				return false;
		} else if (!source.equals(other.source))
			return false;
		if (typ == null) {
			if (other.typ != null)
				return false;
		} else if (!typ.equals(other.typ))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "TncCltInuryDetailEntity [injrDtlId=" + injrDtlId + ", claimTranNbr=" + claimTranNbr
				+ ", injrBodyPartId=" + injrBodyPartId + ", natrOfInjr=" + natrOfInjr + ", typ=" + typ + ", source="
				+ source + ", agency=" + agency + ", disable=" + disable + ", userId=" + userId + ", createdDate="
				+ createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate
				+ ", iaBodyPartCatId=" + iaBodyPartCatId + ", idSrceCatId=" + idSrceCatId + ", ediFlag=" + ediFlag
				+ ", action=" + action + ", iaBodyPartCatDesc=" + iaBodyPartCatDesc + ", idBodyPartDesc="
				+ idBodyPartDesc + ", natrOfInrDesc=" + natrOfInrDesc + ", iaSrceCatDesc=" + iaSrceCatDesc
				+ ", iaSrceDesc=" + iaSrceDesc + "]";
	}

}
