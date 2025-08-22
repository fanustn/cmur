package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity(name = "TNCompStaticValueEntity")
@Table(name = "TNC_STTC_VAL_MSTR")
public class TNCompStaticValueEntity extends AbstractDateEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "STTC_ID")
	private Long staticValId;
	@Column(name = "STTC_NME")
	private String staticValName;
	@Column(name = "MDUL_ID")
	private String moduleId;
	
	
	public Long getStaticValId() {
		return staticValId;
	}
	public void setStaticValId(Long staticValId) {
		this.staticValId = staticValId;
	}
	
	public String getStaticValName() {
		return staticValName;
	}
	public void setStaticValName(String staticValName) {
		this.staticValName = staticValName;
	}
	public String getModuleId() {
		return moduleId;
	}
	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}
	@Override
	public String toString() {
		return "TNCompStaticValueEntity [staticValId=" + staticValId
				+ ", staticValName=" + staticValName + ", moduleId=" + moduleId
				+ ", getStaticValId()=" + getStaticValId()
				+ ", getStaticValName()=" + getStaticValName()
				+ ", getModuleId()=" + getModuleId() + ", getCreateDate()="
				+ getCreateDate() + ", getLastUpdateDate()="
				+ getLastUpdateDate() + ", getCreateBy()=" + getCreateBy()
				+ ", getLastUpdateBy()=" + getLastUpdateBy() + ", hashCode()="
				+ hashCode() + ", getClass()=" + getClass() + ", toString()="
				+ super.toString() + "]";
	}
	
	
	
	
	
	

}
