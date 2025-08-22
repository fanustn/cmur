package com.tn.gov.model;

import java.io.Serializable;

public class AddressItem implements Serializable {
	private static final long serialVersionUID = -1546786228193358525L;
	
	private String address1;
	private String address2;
	
	private String city;
	private String stateCode;
	private Integer zip1;
	private Integer zip2;
	
	private Double latitude;
	private Double longitude;
	private boolean success;
	private String error;
	
	public Double getLatitude() {
		return latitude;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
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
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	public Integer getZip1() {
		return zip1;
	}
	public void setZip1(Integer zip1) {
		this.zip1 = zip1;
	}
	public Integer getZip2() {
		return zip2;
	}
	public void setZip2(Integer zip2) {
		this.zip2 = zip2;
	}
	public boolean getSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	@Override
	public String toString() {
		return "AddressItem [address1=" + address1 + ", address2=" + address2 + ", city=" + city + ", stateCode="
				+ stateCode + ", zip1=" + zip1 + ", zip2=" + zip2 + ", latitude=" + latitude + ", longitude="
				+ longitude + ", success=" + success + ", error=" + error + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((address1 == null) ? 0 : address1.hashCode());
		result = prime * result + ((address2 == null) ? 0 : address2.hashCode());
		result = prime * result + ((city == null) ? 0 : city.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((latitude == null) ? 0 : latitude.hashCode());
		result = prime * result + ((longitude == null) ? 0 : longitude.hashCode());
		result = prime * result + ((stateCode == null) ? 0 : stateCode.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result + ((zip1 == null) ? 0 : zip1.hashCode());
		result = prime * result + ((zip2 == null) ? 0 : zip2.hashCode());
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
		AddressItem other = (AddressItem) obj;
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
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (latitude == null) {
			if (other.latitude != null)
				return false;
		} else if (!latitude.equals(other.latitude))
			return false;
		if (longitude == null) {
			if (other.longitude != null)
				return false;
		} else if (!longitude.equals(other.longitude))
			return false;
		if (stateCode == null) {
			if (other.stateCode != null)
				return false;
		} else if (!stateCode.equals(other.stateCode))
			return false;
		if (success != other.success)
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
		return true;
	}
	
	
	
}
