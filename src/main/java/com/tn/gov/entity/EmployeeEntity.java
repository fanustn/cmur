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
import javax.persistence.Transient;

@Entity(name="EmployeeEntity")
@Table(name="TNC_CT_EMPL_MSTR")
public class EmployeeEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = 8775967166378971292L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="EMPL_MSTR_SEQ")
	@SequenceGenerator(name="EMPL_MSTR_SEQ", sequenceName="EMPL_MSTR_SEQ", allocationSize=1)
	@Column(name = "EMPL_ID", length = 10)
	private Long employeeId;
	@Column(name = "FRST_NME", length = 40)
	private String firstName;
	@Column(name = "LAST_NME", length = 40)
	private String lastName;
	@Column(name = "MID_INIT", length = 2)
	private String middleInit;
	@Column(name = "EMAIL", length = 100)
	private String email;
	@Column(name = "SSN", length = 11)
	private String ssn;
	@Column(name = "ADDR1", length = 60)
	private String address1;
	@Column(name = "ADDR2", length = 60)
	private String address2;
	@Column(name = "CTY", length = 40)
	private String city;
	@Column(name = "CNTY", length = 40)
	private String county;
	@Column(name = "ST", length = 2)
	private String state;	
	@Column(name = "ZIP", length = 9)
	private String zip;
	@Column(name = "ZIP2", length = 4)
	private String zip2;
	@Column(name = "HME_PHNE_NBR", length = 20)
	private String homePhoneNo;
	@Column(name = "CELL_PHNE_NBR", length = 20)
	private String cellPhoneNo;
	@Column(name = "WRK_PHNE_NBR", length = 20)
	private String workPhoneNo;
	@Column(name = "SERV_BY", length = 5)
	private String serviceBy;
	@Column(name = "FAX_NBR", length = 20)
	private String faxNo;
	@Column(name = "DOB")
	private Date dob;
	/*private String middleInit;
	private String address2;*/
	@Column(name = "EE_NOTE_SPNSH")
	private Boolean isEeNoteInSpanish;
	
	@Transient
	private String action;
	
	
			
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

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getSsn() {
		return ssn;
	}


	public void setSsn(String ssn) {
		this.ssn = ssn;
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

	

	public String getHomePhoneNo() {
		return homePhoneNo;
	}

	public void setHomePhoneNo(String homePhoneNo) {
		this.homePhoneNo = homePhoneNo;
	}

	public String getCellPhoneNo() {
		return cellPhoneNo;
	}

	public void setCellPhoneNo(String cellPhoneNo) {
		this.cellPhoneNo = cellPhoneNo;
	}

	public String getWorkPhoneNo() {
		return workPhoneNo;
	}

	public void setWorkPhoneNo(String workPhoneNo) {
		this.workPhoneNo = workPhoneNo;
	}

	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}

	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}
	

	public String getMiddleInit() {
		return middleInit;
	}

	public void setMiddleInit(String middleInit) {
		this.middleInit = middleInit;
	}

	public String getZip2() {
		return zip2;
	}

	public void setZip2(String zip2) {
		this.zip2 = zip2;
	}

	public String getServiceBy() {
		return serviceBy;
	}

	public void setServiceBy(String serviceBy) {
		this.serviceBy = serviceBy;
	}

	public Boolean getIsEeNoteInSpanish() {
		return isEeNoteInSpanish;
	}

	public void setIsEeNoteInSpanish(Boolean isEeNoteInSpanish) {
		this.isEeNoteInSpanish = isEeNoteInSpanish;
	}
	
	@Override
	public String toString() {
		return "EmployeeEntity [employeeId=" + employeeId + ", firstName="
				+ firstName + ", lastName=" + lastName + ", middleInit="
				+ middleInit + ", email=" + email + ", ssn=" + ssn
				+ ", address1=" + address1 + ", address2=" + address2
				+ ", city=" + city + ", county=" + county + ", state=" + state
				+ ", zip=" + zip + ", zip2=" + zip2 + ", homePhoneNo="
				+ homePhoneNo + ", cellPhoneNo=" + cellPhoneNo
				+ ", workPhoneNo=" + workPhoneNo + ", serviceBy=" + serviceBy
				+ ", faxNo=" + faxNo + ", dob=" + dob + ", isEeNoteInSpanish=" + isEeNoteInSpanish 
				+ ", action=" + action	+ "]";
	}

	

	

	
}
