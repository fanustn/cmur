package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "SIFAttorneyEntity")
@Table(name = "TNC_MAIN_SIF_ATTY_MSTR")
public class SIFAttorneyEntity extends AbstractDateEntity implements Serializable{

	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "SIF_ATTY_ID", length = 10)
	private String sifAttorneyId;
	@Column(name = "SIF_ATTY_LAST_NME", length = 60)
	private String sifAttorneyLastName;
	@Column(name = "SIF_ATTY_FRST_NME", length = 60)
	private String sifAttorneyFirstName;
	@Column(name = "PHNE_NBR", length = 20)
	private String phoneNo;
	@Column(name = "OFFC_CTY", length = 40)
	private String officeCity;
	@Column(name = "EMAIL", length = 100)
	private String sifAttorneyEmail;
	


	public String getSifAttorneyId() {
		return sifAttorneyId;
	}

	public void setSifAttorneyId(String sifAttorneyId) {
		this.sifAttorneyId = sifAttorneyId;
	}

	public String getSifAttorneyLastName() {
		return sifAttorneyLastName;
	}

	public void setSifAttorneyLastName(String sifAttorneyLastName) {
		this.sifAttorneyLastName = sifAttorneyLastName;
	}

	public String getSifAttorneyFirstName() {
		return sifAttorneyFirstName;
	}

	public void setSifAttorneyFirstName(String sifAttorneyFirstName) {
		this.sifAttorneyFirstName = sifAttorneyFirstName;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getOfficeCity() {
		return officeCity;
	}

	public void setOfficeCity(String officeCity) {
		this.officeCity = officeCity;
	}

	public String getSifAttorneyEmail() {
		return sifAttorneyEmail;
	}

	public void setSifAttorneyEmail(String sifAttorneyEmail) {
		this.sifAttorneyEmail = sifAttorneyEmail;
	}

	@Override
	public String toString() {
		return "SIFAttorneyEntity [sifAttorneyId=" + sifAttorneyId
				+ ", sifAttorneyLastName=" + sifAttorneyLastName
				+ ", sifAttorneyFirstName=" + sifAttorneyFirstName
				+ ", phoneNo=" + phoneNo + ", officeCity=" + officeCity
				+ ", sifAttorneyEmail=" + sifAttorneyEmail + "]";
	}



	
	

}
