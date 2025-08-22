package com.tn.gov.entity.most;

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

@Entity(name = "AdjusterEntity")
@Table(name = "TNC_CT_ADJ_MSTR")
public class AdjusterEntity implements Serializable {
	
	private static final long serialVersionUID = 6147994029169725807L;
	
	@Id	
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CT_ADJ_MSTR_SEQ")
	@SequenceGenerator(name="TNC_CT_ADJ_MSTR_SEQ", sequenceName="TNC_CT_ADJ_MSTR_SEQ", allocationSize=1)
	@Column(name = "ADJ_ID", nullable = false)
	private Long adjusterId;
	
	@Column(name = "INS_TPA_IND")
	private Integer insTpaAdjIndicator;
	
	@Column(name = "NME")
	private String adjustername;
	
	@Column(name = "ADDR1")
	private String address1;
	
	@Column(name = "ADDR2")
	private String address2;
	
	@Column(name = "CITY")
	private String city;
	
	@Column(name = "ST")
	private String state;
	
	@Column(name = "ZIP")
	private String zip;
	
	@Column(name = "ZIP2")
	private String zip2;
	
	@Column(name = "CNTY")
	private String county;
	
	@Column(name = "WRK_PHNE")
	private String adjWorkPhone;
	
	@Column(name = "CELL_PHNE")
	private String adjMobilePhone;
	
	@Column(name = "HME_PHNE")
	private String adjHomePhone;
	
	@Column(name = "FAX")
	private String adjFaxNbr;
	
	@Column(name = "EMAIL")
	private String adjEmail;
	
	@Column(name = "SERV_BY")
	private String adjServiceBy;
	
	@Column(name = "CRTE_BY", nullable = false, updatable=false)
	private String createdBy;

	@Temporal(TemporalType.DATE)
    @Column(name = "CRTE_DTE", nullable = false, updatable=false)
    private Date createdDate;
	
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "LAST_UPDT_DTE")
    private Date lastUpdatedDate;
    
    @Transient
	private String action;
    
    public Long getAdjusterId() {
		return adjusterId;
	}

	public void setAdjusterId(Long adjusterId) {
		this.adjusterId = adjusterId;
	}

	public Integer getInsTpaAdjIndicator() {
		return insTpaAdjIndicator;
	}

	public void setInsTpaAdjIndicator(Integer insTpaAdjIndicator) {
		this.insTpaAdjIndicator = insTpaAdjIndicator;
	}

	public String getAdjustername() {
		return adjustername;
	}

	public void setAdjustername(String adjustername) {
		this.adjustername = adjustername;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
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

	public String getZip2() {
		return zip2;
	}

	public void setZip2(String zip2) {
		this.zip2 = zip2;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public String getAdjWorkPhone() {
		return adjWorkPhone;
	}

	public void setAdjWorkPhone(String adjWorkPhone) {
		this.adjWorkPhone = adjWorkPhone;
	}

	public String getAdjMobilePhone() {
		return adjMobilePhone;
	}

	public void setAdjMobilePhone(String adjMobilePhone) {
		this.adjMobilePhone = adjMobilePhone;
	}

	public String getAdjHomePhone() {
		return adjHomePhone;
	}

	public void setAdjHomePhone(String adjHomePhone) {
		this.adjHomePhone = adjHomePhone;
	}

	public String getAdjFaxNbr() {
		return adjFaxNbr;
	}

	public void setAdjFaxNbr(String adjFaxNbr) {
		this.adjFaxNbr = adjFaxNbr;
	}

	public String getAdjEmail() {
		return adjEmail;
	}

	public void setAdjEmail(String adjEmail) {
		this.adjEmail = adjEmail;
	}

	public String getAdjServiceBy() {
		return adjServiceBy;
	}

	public void setAdjServiceBy(String adjServiceBy) {
		this.adjServiceBy = adjServiceBy;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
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

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "AdjusterEntity [adjusterId=" + adjusterId + ", insTpaAdjIndicator=" + insTpaAdjIndicator + ", adjustername=" + adjustername 
				+ ", address1=" + address1 + ", address2=" + address2 + ", city=" + city 
				+ ", state=" + state  + ", zip=" + zip + ", zip2=" + zip2
				+ ", county=" + county + ", adjWorkPhone=" + adjWorkPhone + ", adjMobilePhone=" + adjMobilePhone 
				+ ", adjHomePhone=" + adjHomePhone + ", adjFaxNbr=" + adjFaxNbr + ", adjEmail=" + adjEmail + ", adjServiceBy=" + adjServiceBy  
				+ ", createdBy=" + createdBy + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy 
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", action=" + action + "]";
	}
}

