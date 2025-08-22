package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class ZipCountyMapPKEntity implements Serializable {

	private static final long serialVersionUID = 8712345666378678192L;
	
	
	@Column(name = "ZIP")
	private String zip;
	
	@Column(name = "ST_CDE")
	private String stateCode;
	
	@Column(name = "CNTY_CDE")
	private Long countyCode;
	

	public ZipCountyMapPKEntity() {}


	public ZipCountyMapPKEntity(String zip, String stateCode, Long countyCode) {
		this.zip = zip;
		this.stateCode = stateCode;
		this.countyCode = countyCode;
	}


	public String getZip() {
		return zip;
	}


	public void setZip(String zip) {
		this.zip = zip;
	}


	public String getStateCode() {
		return stateCode;
	}


	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}


	public Long getCountyCode() {
		return countyCode;
	}


	@Override
	public String toString() {
		return "ZipCountyMapPKEntity [zip=" + zip + ", stateCode=" + stateCode + ", countyCode=" + countyCode + "]";
	}


	public void setCountyCode(Long countyCode) {
		this.countyCode = countyCode;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((countyCode == null) ? 0 : countyCode.hashCode());
		result = prime * result + ((stateCode == null) ? 0 : stateCode.hashCode());
		result = prime * result + ((zip == null) ? 0 : zip.hashCode());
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
		ZipCountyMapPKEntity other = (ZipCountyMapPKEntity) obj;
		if (countyCode == null) {
			if (other.countyCode != null)
				return false;
		} else if (!countyCode.equals(other.countyCode))
			return false;
		if (stateCode == null) {
			if (other.stateCode != null)
				return false;
		} else if (!stateCode.equals(other.stateCode))
			return false;
		if (zip == null) {
			if (other.zip != null)
				return false;
		} else if (!zip.equals(other.zip))
			return false;
		return true;
	}
	
	
	
}
