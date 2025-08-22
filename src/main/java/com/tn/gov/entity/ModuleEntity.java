package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.Size;

@Entity(name="ModuleEntity")
@Table(name="TNC_MAIN_MDUL_MSTR")
public class ModuleEntity extends AbstractDateEntity implements Serializable {	
	private static final long serialVersionUID = -4793073829977547005L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="MDUL_MSTR_SEQ")
	@SequenceGenerator(name="MDUL_MSTR_SEQ", sequenceName="MDUL_MSTR_SEQ", allocationSize=1)
	@Column(name = "MDUL_ID")
    private Long moduleId;
	
	@Size(max=40)
    @Column(name = "MDUL_NME", nullable = false)
	private String moduleName;

	@Size(max=40)
    @Column(name = "MDUL_LINK", nullable = false)
	private String link;

	public Long getModuleId() {
		return moduleId;
	}

	public void setModuleId(Long moduleId) {
		this.moduleId = moduleId;
	}

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	@Override
	public String toString() {
		return "ModuleEntity [moduleId=" + moduleId + ", moduleName="
				+ moduleName + ", link=" + link + "]";
	}	

}