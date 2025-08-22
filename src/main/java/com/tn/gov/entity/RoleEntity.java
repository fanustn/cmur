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

@Entity(name="RoleEntity")
@Table(name="TNC_MAIN_ROLE_MSTR")
public class RoleEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 2L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="ROLE_MSTR_SEQ")
	@SequenceGenerator(name="ROLE_MSTR_SEQ", sequenceName="ROLE_MSTR_SEQ", allocationSize=1)
	@Column(name = "ROLE_ID")
    private Long roleId;
	
	@Size(min=3, max=40)
    @Column(name = "ROLE_NME", nullable = false)
	private String roleName;
	
    @Column(name = "MDUL_ID", nullable = false)
	private Long moduleId;
	
	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public Long getModuleId() {
		return moduleId;
	}

	public void setModuleId(Long moduleId) {
		this.moduleId = moduleId;
	}

	@Override
	public String toString() {
		return "RoleEntity [roleId=" + roleId + ", roleName=" + roleName
				+ ", moduleId=" + moduleId + "]";
	}
}
