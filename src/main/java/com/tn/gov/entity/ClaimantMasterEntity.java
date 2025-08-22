
package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name="ClaimantMasterEntity")
@Table(name="TNC_CLT_CLAIMANT")
public class ClaimantMasterEntity implements Serializable {
	
	private static final long serialVersionUID = 8775212345375047292L;
	
	
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_CLMNT_SEQ")
	//@SequenceGenerator(name="TNC_CLT_CLMNT_SEQ", sequenceName="TNC_CLT_CLMNT_SEQ", allocationSize=1)
	@Id
	@Column(name = "CLMNT_ID")
	private Long claimantId;
	
	@Column(name = "EMPL_ID")
	private Long employeeId;
	
	@Column(name = "CLMNT_FRST_NME")
	private String claimantFirstName;
	@Column(name = "CLMNT_MID_INIT")
	private String claimantMiddleInitial;
	@Column(name = "CLMNT_LAST_NME")
	private String claimantLastName;  
	@Column(name = "EMPL_ID_TYP_QUAL")
	private String emplIdTypeQual;
	@Column(name = "SECURITY_ID")
	private String securityId;
	
	@Column(name = "CLMNT_SSN")
	private Long claimantSsn;
	
	@Column(name = "CLMNT_DOB")
	private Date claimantDob;
	@Column(name = "CLMNT_PHNE")
	private String claimantPhone;

	@Column(name = "CLMNT_GNDR")
	private Integer claimantGender;
	@Column(name = "CLMNT_ADDR1")
	private String claimantAddress1;
	@Column(name = "CLMNT_ADDR2")
	private String claimantAddress2;
	@Column(name = "CLMNT_CTY")
	private String claimantCity;
	@Column(name = "CLMNT_ST_CDE")
	private String claimantStateCode;
	
	@Column(name = "CLMNT_LST_NME_SUFF")
	private String claimantLastNameSuff;

	@Column(name = "CLMNT_ZIP1")
	private Integer claimantZip1;	
	@Column(name = "CLMNT_ZIP2")
	private Integer claimantZip2;
	@Column(name = "CLMNT_OUT_CNTRY")
	private String claimantOutOfCountry;
	@Column(name = "CLMNT_CNTY")
	private Integer claimantCounty;
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	
	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;

	 
	@Temporal(TemporalType.DATE)
    @Column(name = "DTE_CRTE", nullable = false, updatable=false)
    private Date createdDate;

	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "DTE_LAST_UPDT", nullable = false)
    private Date lastUpdatedDate;

    @Column(name = "VLDT")
	private Integer validated;

	@Transient
	private String action;

	public Long getClaimantId() {
		return claimantId;
	}

	public void setClaimantId(Long claimantId) {
		this.claimantId = claimantId;
	}

	public String getClaimantFirstName() {
		return claimantFirstName;
	}

	public void setClaimantFirstName(String claimantFirstName) {
		this.claimantFirstName = claimantFirstName;
	}

	public String getClaimantMiddleInitial() {
		return claimantMiddleInitial;
	}

	public void setClaimantMiddleInitial(String claimantMiddleInitial) {
		this.claimantMiddleInitial = claimantMiddleInitial;
	}

	public String getClaimantLastName() {
		return claimantLastName;
	}

	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}

	public Long getClaimantSsn() {
		return claimantSsn;
	}

	public void setClaimantSsn(Long claimantSsn) {
		this.claimantSsn = claimantSsn;
	}

	public Date getClaimantDob() {
		return claimantDob;
	}

	public void setClaimantDob(Date claimantDob) {
		this.claimantDob = claimantDob;
	}

	public String getClaimantPhone() {
		return claimantPhone;
	}

	public void setClaimantPhone(String claimantPhone) {
		this.claimantPhone = claimantPhone;
	}

	public String getEmplIdTypeQual() {
		return emplIdTypeQual;
	}

	public void setEmplIdTypeQual(String emplIdTypeQual) {
		this.emplIdTypeQual = emplIdTypeQual;
	}

	public String getSecurityId() {
		return securityId;
	}

	public void setSecurityId(String securityId) {
		this.securityId = securityId;
	}

		public String getClaimantLastNameSuff() {
		return claimantLastNameSuff;
	}

	public void setClaimantLastNameSuff(String claimantLastNameSuff) {
		this.claimantLastNameSuff = claimantLastNameSuff;
	}

	public Integer getClaimantGender() {
		return claimantGender;
	}

	public void setClaimantGender(Integer claimantGender) {
		this.claimantGender = claimantGender;
	}

	public String getClaimantAddress1() {
		return claimantAddress1;
	}

	public void setClaimantAddress1(String claimantAddress1) {
		this.claimantAddress1 = claimantAddress1;
	}

	public String getClaimantAddress2() {
		return claimantAddress2;
	}

	public void setClaimantAddress2(String claimantAddress2) {
		this.claimantAddress2 = claimantAddress2;
	}

	public String getClaimantCity() {
		return claimantCity;
	}

	public void setClaimantCity(String claimantCity) {
		this.claimantCity = claimantCity;
	}

	public String getClaimantStateCode() {
		return claimantStateCode;
	}

	public void setClaimantStateCode(String claimantStateCode) {
		this.claimantStateCode = claimantStateCode;
	}

	public Integer getClaimantZip1() {
		return claimantZip1;
	}

	public void setClaimantZip1(Integer claimantZip1) {
		this.claimantZip1 = claimantZip1;
	}

	public Integer getClaimantZip2() {
		return claimantZip2;
	}

	public void setClaimantZip2(Integer claimantZip2) {
		this.claimantZip2 = claimantZip2;
	}

	public String getClaimantOutOfCountry() {
		return claimantOutOfCountry;
	}

	public void setClaimantOutOfCountry(String claimantOutOfCountry) {
		this.claimantOutOfCountry = claimantOutOfCountry;
	}

	public Integer getClaimantCounty() {
		return claimantCounty;
	}

	public void setClaimantCounty(Integer claimantCounty) {
		this.claimantCounty = claimantCounty;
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

	public Integer getValidated() {
		return validated;
	}

	public void setValidated(Integer validated) {
		this.validated = validated;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}
	@Override
	public String toString() {
		return "ClaimantMasterEntity [claimantId=" + claimantId + ", claimantFirstName=" + claimantFirstName
				+ ", claimantMiddleInitial=" + claimantMiddleInitial + ", claimantLastName=" + claimantLastName + ", claimantLastNameSuff=" + claimantLastNameSuff
				+ ", claimantSsn=" + claimantSsn + ", claimantDob=" + claimantDob + ", claimantPhone=" + claimantPhone
				+ ", claimantGender=" + claimantGender + ", claimantAddress1=" + claimantAddress1
				+ ", claimantAddress2=" + claimantAddress2 + ", claimantCity=" + claimantCity + ", claimantStateCode="
				+ claimantStateCode + ", claimantZip1=" + claimantZip1 + ", claimantZip2=" + claimantZip2
				+ ", claimantOutOfCountry=" + claimantOutOfCountry + ", claimantCounty=" + claimantCounty
				+ ", closeDate=" + closeDate + ", userId=" + userId + ", createdDate=" + createdDate
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", validated="
				+ validated + ", action=" + action + ", getClaimantId()=" + getClaimantId()
				+ ", getClaimantFirstName()=" + getClaimantFirstName() + ", getClaimantMiddleInitial()="
				+ getClaimantMiddleInitial() + ", getClaimantLastName()=" + getClaimantLastName() + ", getClaimantLastNameSuff()=" + getClaimantLastNameSuff()
				+ ", getClaimantSsn()=" + getClaimantSsn() + ", getClaimantDob()=" + getClaimantDob()
				+ ", getClaimantPhone()=" + getClaimantPhone() + ", getClaimantGender()=" + getClaimantGender()
				+ ", getClaimantAddress1()=" + getClaimantAddress1() + ", getClaimantAddress2()="
				+ getClaimantAddress2() + ", getClaimantCity()=" + getClaimantCity() + ", getClaimantStateCode()="
				+ getClaimantStateCode() + ", getClaimantZip1()=" + getClaimantZip1() + ", getClaimantZip2()="
				+ getClaimantZip2() + ", getClaimantOutOfCountry()=" + getClaimantOutOfCountry()
				+ ", getClaimantCounty()=" + getClaimantCounty() + ", getCloseDate()=" + getCloseDate()
				+ ", getUserId()=" + getUserId() + ", getCreatedDate()=" + getCreatedDate() + ", getLastUpdatedBy()="
				+ getLastUpdatedBy() + ", getLastUpdatedDate()=" + getLastUpdatedDate() + ", getValidated()="
				+ getValidated() + ", getAction()=" + getAction() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((claimantAddress1 == null) ? 0 : claimantAddress1.hashCode());
		result = prime * result + ((claimantAddress2 == null) ? 0 : claimantAddress2.hashCode());
		result = prime * result + ((claimantCity == null) ? 0 : claimantCity.hashCode());
		result = prime * result + ((claimantCounty == null) ? 0 : claimantCounty.hashCode());
		result = prime * result + ((claimantDob == null) ? 0 : claimantDob.hashCode());
		result = prime * result + ((claimantFirstName == null) ? 0 : claimantFirstName.hashCode());
		result = prime * result + ((claimantGender == null) ? 0 : claimantGender.hashCode());
		result = prime * result + ((claimantId == null) ? 0 : claimantId.hashCode());
		result = prime * result + ((claimantLastName == null) ? 0 : claimantLastName.hashCode());
		result = prime * result + ((claimantMiddleInitial == null) ? 0 : claimantMiddleInitial.hashCode());
		result = prime * result + ((claimantOutOfCountry == null) ? 0 : claimantOutOfCountry.hashCode());
		result = prime * result + ((claimantPhone == null) ? 0 : claimantPhone.hashCode());
		result = prime * result + ((claimantSsn == null) ? 0 : claimantSsn.hashCode());
		result = prime * result + ((claimantStateCode == null) ? 0 : claimantStateCode.hashCode());
		result = prime * result + ((claimantZip1 == null) ? 0 : claimantZip1.hashCode());
		result = prime * result + ((claimantZip2 == null) ? 0 : claimantZip2.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((validated == null) ? 0 : validated.hashCode());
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
		ClaimantMasterEntity other = (ClaimantMasterEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (claimantAddress1 == null) {
			if (other.claimantAddress1 != null)
				return false;
		} else if (!claimantAddress1.equals(other.claimantAddress1))
			return false;
		if (claimantAddress2 == null) {
			if (other.claimantAddress2 != null)
				return false;
		} else if (!claimantAddress2.equals(other.claimantAddress2))
			return false;
		if (claimantCity == null) {
			if (other.claimantCity != null)
				return false;
		} else if (!claimantCity.equals(other.claimantCity))
			return false;
		if (claimantCounty == null) {
			if (other.claimantCounty != null)
				return false;
		} else if (!claimantCounty.equals(other.claimantCounty))
			return false;
		if (claimantDob == null) {
			if (other.claimantDob != null)
				return false;
		} else if (!claimantDob.equals(other.claimantDob))
			return false;
		if (claimantFirstName == null) {
			if (other.claimantFirstName != null)
				return false;
		} else if (!claimantFirstName.equals(other.claimantFirstName))
			return false;
		if (claimantGender == null) {
			if (other.claimantGender != null)
				return false;
		} else if (!claimantGender.equals(other.claimantGender))
			return false;
		if (claimantId == null) {
			if (other.claimantId != null)
				return false;
		} else if (!claimantId.equals(other.claimantId))
			return false;
		if (claimantLastName == null) {
			if (other.claimantLastName != null)
				return false;
		} else if (!claimantLastName.equals(other.claimantLastName))
			return false;
		if (claimantMiddleInitial == null) {
			if (other.claimantMiddleInitial != null)
				return false;
		} else if (!claimantMiddleInitial.equals(other.claimantMiddleInitial))
			return false;
		if (claimantOutOfCountry == null) {
			if (other.claimantOutOfCountry != null)
				return false;
		} else if (!claimantOutOfCountry.equals(other.claimantOutOfCountry))
			return false;
		if (claimantPhone == null) {
			if (other.claimantPhone != null)
				return false;
		} else if (!claimantPhone.equals(other.claimantPhone))
			return false;
		if (claimantSsn == null) {
			if (other.claimantSsn != null)
				return false;
		} else if (!claimantSsn.equals(other.claimantSsn))
			return false;
		if (claimantStateCode == null) {
			if (other.claimantStateCode != null)
				return false;
		} else if (!claimantStateCode.equals(other.claimantStateCode))
			return false;
		if (claimantZip1 == null) {
			if (other.claimantZip1 != null)
				return false;
		} else if (!claimantZip1.equals(other.claimantZip1))
			return false;
		if (claimantZip2 == null) {
			if (other.claimantZip2 != null)
				return false;
		} else if (!claimantZip2.equals(other.claimantZip2))
			return false;
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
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
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		if (validated == null) {
			if (other.validated != null)
				return false;
		} else if (!validated.equals(other.validated))
			return false;
		return true;
	}




}

