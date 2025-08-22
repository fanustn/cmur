package com.tn.gov.entity;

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

@Entity(name="AttorneyMasterEntity")
@Table(name="TNC_CLT_ATTORNEY")
public class AttorneyMasterEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935612468971292L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_ATTORNEY_SEQ")
	@SequenceGenerator(name="TNC_CLT_ATTORNEY_SEQ", sequenceName="TNC_CLT_ATTORNEY_SEQ", allocationSize=1)
	@Column(name = "ATTY_ID")
	private Long attorneyId;	
	@Column(name = "ATTY_NME")
	private String attorneyName;	
	@Column(name = "ATTY_ADDR1")
	private String address1;
	@Column(name = "ATTY_ADDR2")
	private String address2;
	@Column(name = "ATTY_CTY")
	private String city;
	@Column(name = "ATTY_ST")
	private String stateCode;
	@Column(name = "ATTY_CNTY_CDE")
	private Long countyCode;
	@Column(name = "ATTY_ZIP1")
	private Integer zip1;
	@Column(name = "ATTY_ZIP2")
	private Integer zip2;
	@Column(name = "ST_ATTY_IND")
	private Integer stAttyInd;	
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
    @Column(name = "LIC_NBR")
	private String licNumber;
	@Column(name = "VLDT")
	private Integer validated;
	@Transient
	private String action;
	/**
	 * @return the attorneyId
	 */
	public Long getAttorneyId() {
		return attorneyId;
	}
	/**
	 * @param attorneyId the attorneyId to set
	 */
	public void setAttorneyId(Long attorneyId) {
		this.attorneyId = attorneyId;
	}
	/**
	 * @return the attorneyName
	 */
	public String getAttorneyName() {
		return attorneyName;
	}
	/**
	 * @param attorneyName the attorneyName to set
	 */
	public void setAttorneyName(String attorneyName) {
		this.attorneyName = attorneyName;
	}
	/**
	 * @return the address1
	 */
	public String getAddress1() {
		return address1;
	}
	/**
	 * @param address1 the address1 to set
	 */
	public void setAddress1(String address1) {
		this.address1 = address1;
	}
	/**
	 * @return the address2
	 */
	public String getAddress2() {
		return address2;
	}
	/**
	 * @param address2 the address2 to set
	 */
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}
	/**
	 * @param city the city to set
	 */
	public void setCity(String city) {
		this.city = city;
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
	 * @return the stAttyInd
	 */
	public Integer getStAttyInd() {
		return stAttyInd;
	}
	/**
	 * @param stAttyInd the stAttyInd to set
	 */
	public void setStAttyInd(Integer stAttyInd) {
		this.stAttyInd = stAttyInd;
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
	 * @return the licNumber
	 */
	public String getLicNumber() {
		return licNumber;
	}
	/**
	 * @param licNumber the licNumber to set
	 */
	public void setLicNumber(String licNumber) {
		this.licNumber = licNumber;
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
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;		
		result = prime * result + ((attorneyId == null) ? 0 : attorneyId.hashCode());
		result = prime * result + ((attorneyName == null) ? 0 : attorneyName.hashCode());
		result = prime * result + ((address1 == null) ? 0 : address1.hashCode());
		result = prime * result + ((address2 == null) ? 0 : address2.hashCode());
		result = prime * result + ((city == null) ? 0 : city.hashCode());
		result = prime * result + ((stateCode == null) ? 0 : stateCode.hashCode());
		result = prime * result + ((countyCode == null) ? 0 : countyCode.hashCode());
		result = prime * result + ((zip1 == null) ? 0 : zip1.hashCode());
		result = prime * result + ((zip2 == null) ? 0 : zip2.hashCode());
		result = prime * result + ((stAttyInd == null) ? 0 : stAttyInd.hashCode());				
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((licNumber == null) ? 0 : licNumber.hashCode());
		result = prime * result + ((validated == null) ? 0 : validated.hashCode());		
		result = prime * result + ((action == null) ? 0 : action.hashCode());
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
		AttorneyMasterEntity other = (AttorneyMasterEntity) obj;
		if (attorneyId == null) {
			if (other.attorneyId != null)
				return false;			
		} else if (!attorneyId.equals(other.attorneyId))
			return false;		
		if (attorneyName == null) {
			if (other.attorneyName != null)
				return false;
		} else if (!attorneyName.equals(other.attorneyName))
			return false;		
		if (address1 == null) {
			if (other.address1 != null)
				return false;
		} else if (!address1.equals(other.address1))
			return false;		
		if (address2 == null) {
			if (other.address2 != null)
				return false;
		} else if (!address2.equals(other.address2))
			return false;			
		if (city == null) {
			if (other.city != null)
				return false;
		} else if (!city.equals(other.city))
			return false;		
		if (stateCode == null) {
			if (other.stateCode != null)
				return false;
		} else if (!stateCode.equals(other.stateCode))
			return false;		
		if (countyCode == null) {
			if (other.countyCode != null)
				return false;
		} else if (!countyCode.equals(other.countyCode))
			return false;		
		if (zip1 == null) {
			if (other.zip1 != null)
				return false;
		} else if (!zip1.equals(other.zip1))
			return false;		
		if (zip2 == null) {
			if (other.zip2 != null)
				return false;
		} else if (!zip2.equals(other.zip2))
			return false;		
		if (stAttyInd == null) {
			if (other.stAttyInd != null)
				return false;
		} else if (!stAttyInd.equals(other.stAttyInd))
			return false;		
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;		
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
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
		if (licNumber == null) {
			if (other.licNumber != null)
				return false;
		} else if (!licNumber.equals(other.licNumber))
			return false;		
		if (validated == null) {
			if (other.validated != null)
				return false;
		} else if (!validated.equals(other.validated))
			return false;		
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;		
		return true;
	}

	
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "AttorneyMasterEntity [attorneyId=" + attorneyId + ", attorneyName=" + attorneyName + ", address1="
				+ address1 + ", address2=" + address2 + ", city=" + city + ", stateCode=" + stateCode + ", countyCode="
				+ countyCode + ", zip1=" + zip1 + ", zip2=" + zip2 + ", stAttyInd=" + stAttyInd + ", closeDate="
				+ closeDate + ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", licNumber=" + licNumber + ", validated=" + validated
				+ ", action=" + action + "]";
	}




}
