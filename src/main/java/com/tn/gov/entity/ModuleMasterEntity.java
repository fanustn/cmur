package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name="ModuleMasterEntity")
@Table(name="TNC_GET_MODULE")
public class ModuleMasterEntity implements Serializable {	
	private static final long serialVersionUID = 3793073829977547005L;
	

	@Id
	@Column(name = "MDUL_ID", nullable = false)
    private String moduleId;
	
    @Column(name = "MDUL_DESC")
	private String moduleDescription;


	public String getModuleId() {
		return moduleId;
	}

	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}

	

	@Override
	public String toString() {
		return "ModuleMasterEntity [moduleId=" + moduleId + ", moduleDescription=" + moduleDescription + "]";
	}

	public String getModuleDescription() {
		return moduleDescription;
	}

	public void setModuleDescription(String moduleDescription) {
		this.moduleDescription = moduleDescription;
	}


}