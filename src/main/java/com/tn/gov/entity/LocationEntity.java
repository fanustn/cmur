package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name="LocationEntity")
@Table(name="TNC_MAIN_LOC_MSTR")
public class LocationEntity extends AbstractDateEntity implements Serializable {	
	private static final long serialVersionUID = 2475730366536695976L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="LOC_MSTR_SEQ")
	@SequenceGenerator(name="LOC_MSTR_SEQ", sequenceName="LOC_MSTR_SEQ", allocationSize=1)
	@Column(name = "LOC_ID")
    private Long locationId;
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
	@Column(name = "PHNE_NBR", length = 20)
	private String phoneNo;
	@Column(name = "FAX_NBR", length = 20)
	private String faxNo;
	
	public String getCounty() {
		return county;
	}
	public void setCounty(String county) {
		this.county = county;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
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
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getFaxNo() {
		return faxNo;
	}
	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}
	@Override
	public String toString() {
		return "LocationEntity [locationId=" + locationId + ", address="
				+ address + ", city=" + city + ", county=" + county
				+ ", state=" + state + ", zip=" + zip + ", phoneNo=" + phoneNo
				+ ", faxNo=" + faxNo + "]";
	}
}