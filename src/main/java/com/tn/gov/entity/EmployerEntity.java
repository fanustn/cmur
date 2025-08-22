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

@Entity(name="EmployerEntity")
@Table(name="TNC_CT_EMPR_MSTR")
public class EmployerEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="EMPR_MSTR_SEQ")
	@SequenceGenerator(name="EMPR_MSTR_SEQ", sequenceName="EMPR_MSTR_SEQ", allocationSize=1)
	@Column(name = "EMPR_ID", length = 10)
	private Long employerId;	
	@Column(name = "EMPR_NME", length = 60)
	private String employerName;
	@Column(name = "ADDR", length = 60)
	private String address;	
	@Column(name = "CTY", length = 40)
	private String city;
	@Column(name = "CNTY", length = 40)
	private String county;
	@Column(name = "ST", length = 2)
	private String state;	
	@Column(name = "ZIP", length = 9)
	private String zip;	
	@Column(name = "HME_PHNE_NBR", length = 20)
	private String homePhoneNo;
	@Column(name = "FAX_NBR", length = 20)
	private String faxNo;
	@Column(name = "EMAIL", length = 100)
	private String email;
	//@Temporal(TemporalType.DATE)
    // @Column(name = "DTE_CRTE")
    //private Date createdDate;
	//@Column(name = "CRTE_BY", length = 10)
	//private String createdBy;
	//@Temporal(TemporalType.DATE)
    //@Column(name = "DTE_LAST_UPDT")
    //private Date lastUpdatedDate;
	//@Column(name = "LAST_UPDT_BY", length = 10)
	//private String lastUpdatedBy;
	@Column(name = "FEIN", length = 10)
	private String fein;
	@Column(name = "ADDR2", length = 60)
	private String address2;
	@Column(name = "ZIP2", length = 4)
	private String zip2;   
	@Column(name = "CELL_PHNE_NBR", length = 20)
	private String mobilePhoneNo;
	@Column(name = "WRK_PHNE_NBR", length = 20)
	private String workPhoneNo;
	@Column(name = "SERV_BY", length = 5)
	private String serviceBy;
	@Column(name = "IS_CLOS")
	private Boolean isClosed;
	@Column(name = "EMPR_CLOS_DTE")
	private Date emplrClsDate;
	@Column(name = "EMPR_CLOS_RSN", length = 100)
	private String emplrClsReason;
	@Column(name = "ER_NOTE_SPNSH")
	private Boolean isErNoteInSpanish;

	@Transient
	private String action;
	
	
	
	
	public Boolean getIsClosed() {
		return isClosed;
	}

	public void setIsClosed(Boolean isClosed) {
		this.isClosed = isClosed;
	}

	public Date getEmplrClsDate() {
		return emplrClsDate;
	}

	public void setEmplrClsDate(Date emplrClsDate) {
		this.emplrClsDate = emplrClsDate;
	}

	public String getEmplrClsReason() {
		return emplrClsReason;
	}

	public void setEmplrClsReason(String emplrClsReason) {
		this.emplrClsReason = emplrClsReason;
	}
	
	public String getServiceBy() {
		return serviceBy;
	}
	public void setServiceBy(String serviceBy) {
		this.serviceBy = serviceBy;
	}
	public String getFein() {
		return fein;
	}
	public void setFein(String fein) {
		this.fein = fein;
	}
	public String getAddress2() {
		return address2;
	}
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	public String getZip2() {
		return zip2;
	}
	public void setZip2(String zip2) {
		this.zip2 = zip2;
	}
	public String getHomePhoneNo() {
		return homePhoneNo;
	}
	public void setHomePhoneNo(String homePhoneNo) {
		this.homePhoneNo = homePhoneNo;
	}
	public String getMobilePhoneNo() {
		return mobilePhoneNo;
	}
	public void setMobilePhoneNo(String mobilePhoneNo) {
		this.mobilePhoneNo = mobilePhoneNo;
	}
	public String getWorkPhoneNo() {
		return workPhoneNo;
	}
	public void setWorkPhoneNo(String workPhoneNo) {
		this.workPhoneNo = workPhoneNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	
	public Long getEmployerId() {
		return employerId;
	}
	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}
	public String getEmployerName() {
		return employerName;
	}
	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getCounty() {
		return county;
	}
	public void setCounty(String county) {
		this.county = county;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getZip() {
		return zip;
	}
	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getFaxNo() {
		return faxNo;
	}
	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}
	/*public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	*/

	public Boolean getIsErNoteInSpanish() {
		return isErNoteInSpanish;
	}

	public void setIsErNoteInSpanish(Boolean isErNoteInSpanish) {
		this.isErNoteInSpanish = isErNoteInSpanish;
	}

	@Override
	public String toString() {
		return "EmployerEntity [employerId=" + employerId 
				+ ", fein=" + fein
				+ ", employerName=" + employerName + ", address=" + address
				+ ", address2=" + address2 + ", city=" + city + ", county="
				+ county + ", state=" + state + ", zip=" + zip + ", zip2="
				+ zip2 + ", homePhoneNo=" + homePhoneNo + ", faxNo=" + faxNo
				+ ", mobilePhoneNo=" + mobilePhoneNo + ", workPhoneNo="
				+ workPhoneNo + ", serviceBy=" + serviceBy + ", email=" + email
				+ ", isClosed=" + isClosed + ", isErNoteInSpanish=" + isErNoteInSpanish
				+ ", emplrClsDate=" + emplrClsDate + ", emplrClsReason="
				+ emplrClsReason + ", action=" + action + "]";
	}
	
	
}
