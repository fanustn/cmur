package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity(name="ZipCountyMapEntity")
@Table(name="TNC_GET_ZIP_CNTY_MAP")
public class ZipCountyMapEntity implements Serializable {

	private static final long serialVersionUID = 8712345666378678192L;
		
	@EmbeddedId
	private ZipCountyMapPKEntity zipCountyMapPKEntity;
	
	@Column(name = "CNTY_NME")
	private Long countyName;

	public ZipCountyMapPKEntity getZipCountyMapPKEntity() {
		return zipCountyMapPKEntity;
	}

	public void setZipCountyMapPKEntity(ZipCountyMapPKEntity zipCountyMapPKEntity) {
		this.zipCountyMapPKEntity = zipCountyMapPKEntity;
	}

	public Long getCountyName() {
		return countyName;
	}

	public void setCountyName(Long countyName) {
		this.countyName = countyName;
	}

	@Override
	public String toString() {
		return "ZipCountyMapEntity [zipCountyMapPKEntity=" + zipCountyMapPKEntity + ", countyName=" + countyName + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((countyName == null) ? 0 : countyName.hashCode());
		result = prime * result + ((zipCountyMapPKEntity == null) ? 0 : zipCountyMapPKEntity.hashCode());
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
		ZipCountyMapEntity other = (ZipCountyMapEntity) obj;
		if (countyName == null) {
			if (other.countyName != null)
				return false;
		} else if (!countyName.equals(other.countyName))
			return false;
		if (zipCountyMapPKEntity == null) {
			if (other.zipCountyMapPKEntity != null)
				return false;
		} else if (!zipCountyMapPKEntity.equals(other.zipCountyMapPKEntity))
			return false;
		return true;
	}
	

}
