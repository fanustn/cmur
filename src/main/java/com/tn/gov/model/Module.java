package com.tn.gov.model;

import java.io.Serializable;
import java.util.List;

public class Module implements Serializable {
	private static final long serialVersionUID = -5093161150774984168L;
	private Long moduleId;
	private Long roleId;
	private String moduleName;
	private String moduleStatus;
	private String statusType;
	private String link;
	private List<Role> roles;
	private String headline1;
	private String moduleStatusHeadline1;
	private String statusTypeHeadline1;
	private String headline2;
	private String moduleStatusHeadline2;
	private String statusTypeHeadline2;
	private String headline3;
	private String moduleStatusHeadline3;
	private String statusTypeHeadline3;
	private String headline4;
	private String moduleStatusHeadline4;
	private String statusTypeHeadline4;
	private String headline5;
	private String moduleStatusHeadline5;
	private String statusTypeHeadline5;	
	private String headline6;
	private String moduleStatusHeadline6;
	private String statusTypeHeadline6;

	private String managerId;
	private String assignedRole;
	
	private String moduleFlag;
	
	public String getHeadline6() {
		return headline6;
	}
	public void setHeadline6(String headline6) {
		this.headline6 = headline6;
	}
	public String getModuleStatusHeadline6() {
		return moduleStatusHeadline6;
	}
	public void setModuleStatusHeadline6(String moduleStatusHeadline6) {
		this.moduleStatusHeadline6 = moduleStatusHeadline6;
	}
	public String getStatusTypeHeadline6() {
		return statusTypeHeadline6;
	}
	public void setStatusTypeHeadline6(String statusTypeHeadline6) {
		this.statusTypeHeadline6 = statusTypeHeadline6;
	}

	public String getAssignedRole() {
		return assignedRole;
	}
	public void setAssignedRole(String assignedRole) {
		this.assignedRole = assignedRole;
	}
	public String getHeadline4() {
		return headline4;
	}
	public void setHeadline4(String headline4) {
		this.headline4 = headline4;
	}
	public String getModuleStatusHeadline4() {
		return moduleStatusHeadline4;
	}
	public void setModuleStatusHeadline4(String moduleStatusHeadline4) {
		this.moduleStatusHeadline4 = moduleStatusHeadline4;
	}
	public String getStatusTypeHeadline4() {
		return statusTypeHeadline4;
	}
	public void setStatusTypeHeadline4(String statusTypeHeadline4) {
		this.statusTypeHeadline4 = statusTypeHeadline4;
	}
	public String getHeadline5() {
		return headline5;
	}
	public void setHeadline5(String headline5) {
		this.headline5 = headline5;
	}
	public String getModuleStatusHeadline5() {
		return moduleStatusHeadline5;
	}
	public void setModuleStatusHeadline5(String moduleStatusHeadline5) {
		this.moduleStatusHeadline5 = moduleStatusHeadline5;
	}
	public String getStatusTypeHeadline5() {
		return statusTypeHeadline5;
	}
	public void setStatusTypeHeadline5(String statusTypeHeadline5) {
		this.statusTypeHeadline5 = statusTypeHeadline5;
	}
	public String getModuleStatus() {
		return moduleStatus;
	}
	public void setModuleStatus(String moduleStatus) {
		this.moduleStatus = moduleStatus;
	}
	public String getStatusType() {
		return statusType;
	}
	public void setStatusType(String statusType) {
		this.statusType = statusType;
	}
	public String getStatusTypeHeadline1() {
		return statusTypeHeadline1;
	}
	public void setStatusTypeHeadline1(String statusTypeHeadline1) {
		this.statusTypeHeadline1 = statusTypeHeadline1;
	}
	public String getStatusTypeHeadline2() {
		return statusTypeHeadline2;
	}
	public void setStatusTypeHeadline2(String statusTypeHeadline2) {
		this.statusTypeHeadline2 = statusTypeHeadline2;
	}
	public String getStatusTypeHeadline3() {
		return statusTypeHeadline3;
	}
	public void setStatusTypeHeadline3(String statusTypeHeadline3) {
		this.statusTypeHeadline3 = statusTypeHeadline3;
	}
	public String getModuleStatusHeadline1() {
		return moduleStatusHeadline1;
	}
	public void setModuleStatusHeadline1(String moduleStatusHeadline1) {
		this.moduleStatusHeadline1 = moduleStatusHeadline1;
	}
	public String getModuleStatusHeadline2() {
		return moduleStatusHeadline2;
	}
	public void setModuleStatusHeadline2(String moduleStatusHeadline2) {
		this.moduleStatusHeadline2 = moduleStatusHeadline2;
	}
	public String getModuleStatusHeadline3() {
		return moduleStatusHeadline3;
	}
	public void setModuleStatusHeadline3(String moduleStatusHeadline3) {
		this.moduleStatusHeadline3 = moduleStatusHeadline3;
	}
	public String getManagerId() {
		return managerId;
	}
	public void setManagerId(String managerId) {
		this.managerId = managerId;
	}
	public Long getModuleId() {
		return moduleId;
	}
	public void setModuleId(Long moduleId) {
		this.moduleId = moduleId;
	}
	public Long getRoleId() {
		return roleId;
	}
	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}
	public List<Role> getRoles() {
		return roles;
	}
	public void setRoles(List<Role> roles) {
		this.roles = roles;
	}

	public String getLink() {
		return link;
	}
	public void setLink(String link) {
		this.link = link;
	}
	public String getHeadline1() {
		return headline1;
	}
	public void setHeadline1(String headline1) {
		this.headline1 = headline1;
	}
	public String getHeadline2() {
		return headline2;
	}
	public void setHeadline2(String headline2) {
		this.headline2 = headline2;
	}
	public String getHeadline3() {
		return headline3;
	}
	public void setHeadline3(String headline3) {
		this.headline3 = headline3;
	}
	
	public String getModuleFlag() {
		return moduleFlag;
	}
	public void setModuleFlag(String moduleFlag) {
		this.moduleFlag = moduleFlag;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((assignedRole == null) ? 0 : assignedRole.hashCode());
		result = prime * result + ((headline1 == null) ? 0 : headline1.hashCode());
		result = prime * result + ((headline2 == null) ? 0 : headline2.hashCode());
		result = prime * result + ((headline3 == null) ? 0 : headline3.hashCode());
		result = prime * result + ((headline4 == null) ? 0 : headline4.hashCode());
		result = prime * result + ((headline5 == null) ? 0 : headline5.hashCode());
		result = prime * result + ((headline6 == null) ? 0 : headline6.hashCode());
		result = prime * result + ((link == null) ? 0 : link.hashCode());
		result = prime * result + ((managerId == null) ? 0 : managerId.hashCode());
		result = prime * result + ((moduleId == null) ? 0 : moduleId.hashCode());
		result = prime * result + ((moduleName == null) ? 0 : moduleName.hashCode());
		result = prime * result + ((moduleStatus == null) ? 0 : moduleStatus.hashCode());
		result = prime * result + ((moduleStatusHeadline1 == null) ? 0 : moduleStatusHeadline1.hashCode());
		result = prime * result + ((moduleStatusHeadline2 == null) ? 0 : moduleStatusHeadline2.hashCode());
		result = prime * result + ((moduleStatusHeadline3 == null) ? 0 : moduleStatusHeadline3.hashCode());
		result = prime * result + ((moduleStatusHeadline4 == null) ? 0 : moduleStatusHeadline4.hashCode());
		result = prime * result + ((moduleStatusHeadline5 == null) ? 0 : moduleStatusHeadline5.hashCode());
		result = prime * result + ((moduleStatusHeadline6 == null) ? 0 : moduleStatusHeadline6.hashCode());
		result = prime * result + ((roleId == null) ? 0 : roleId.hashCode());
		result = prime * result + ((roles == null) ? 0 : roles.hashCode());
		result = prime * result + ((statusType == null) ? 0 : statusType.hashCode());
		result = prime * result + ((statusTypeHeadline1 == null) ? 0 : statusTypeHeadline1.hashCode());
		result = prime * result + ((statusTypeHeadline2 == null) ? 0 : statusTypeHeadline2.hashCode());
		result = prime * result + ((statusTypeHeadline3 == null) ? 0 : statusTypeHeadline3.hashCode());
		result = prime * result + ((statusTypeHeadline4 == null) ? 0 : statusTypeHeadline4.hashCode());
		result = prime * result + ((statusTypeHeadline5 == null) ? 0 : statusTypeHeadline5.hashCode());
		result = prime * result + ((statusTypeHeadline6 == null) ? 0 : statusTypeHeadline6.hashCode());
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
		Module other = (Module) obj;
		if (assignedRole == null) {
			if (other.assignedRole != null)
				return false;
		} else if (!assignedRole.equals(other.assignedRole))
			return false;
		if (headline1 == null) {
			if (other.headline1 != null)
				return false;
		} else if (!headline1.equals(other.headline1))
			return false;
		if (headline2 == null) {
			if (other.headline2 != null)
				return false;
		} else if (!headline2.equals(other.headline2))
			return false;
		if (headline3 == null) {
			if (other.headline3 != null)
				return false;
		} else if (!headline3.equals(other.headline3))
			return false;
		if (headline4 == null) {
			if (other.headline4 != null)
				return false;
		} else if (!headline4.equals(other.headline4))
			return false;
		if (headline5 == null) {
			if (other.headline5 != null)
				return false;
		} else if (!headline5.equals(other.headline5))
			return false;
		if (headline6 == null) {
			if (other.headline6 != null)
				return false;
		} else if (!headline6.equals(other.headline6))
			return false;
		if (link == null) {
			if (other.link != null)
				return false;
		} else if (!link.equals(other.link))
			return false;
		if (managerId == null) {
			if (other.managerId != null)
				return false;
		} else if (!managerId.equals(other.managerId))
			return false;
		if (moduleId == null) {
			if (other.moduleId != null)
				return false;
		} else if (!moduleId.equals(other.moduleId))
			return false;
		if (moduleName == null) {
			if (other.moduleName != null)
				return false;
		} else if (!moduleName.equals(other.moduleName))
			return false;
		if (moduleStatus == null) {
			if (other.moduleStatus != null)
				return false;
		} else if (!moduleStatus.equals(other.moduleStatus))
			return false;
		if (moduleStatusHeadline1 == null) {
			if (other.moduleStatusHeadline1 != null)
				return false;
		} else if (!moduleStatusHeadline1.equals(other.moduleStatusHeadline1))
			return false;
		if (moduleStatusHeadline2 == null) {
			if (other.moduleStatusHeadline2 != null)
				return false;
		} else if (!moduleStatusHeadline2.equals(other.moduleStatusHeadline2))
			return false;
		if (moduleStatusHeadline3 == null) {
			if (other.moduleStatusHeadline3 != null)
				return false;
		} else if (!moduleStatusHeadline3.equals(other.moduleStatusHeadline3))
			return false;
		if (moduleStatusHeadline4 == null) {
			if (other.moduleStatusHeadline4 != null)
				return false;
		} else if (!moduleStatusHeadline4.equals(other.moduleStatusHeadline4))
			return false;
		if (moduleStatusHeadline5 == null) {
			if (other.moduleStatusHeadline5 != null)
				return false;
		} else if (!moduleStatusHeadline5.equals(other.moduleStatusHeadline5))
			return false;
		if (moduleStatusHeadline6 == null) {
			if (other.moduleStatusHeadline6 != null)
				return false;
		} else if (!moduleStatusHeadline6.equals(other.moduleStatusHeadline6))
			return false;
		if (roleId == null) {
			if (other.roleId != null)
				return false;
		} else if (!roleId.equals(other.roleId))
			return false;
		if (roles == null) {
			if (other.roles != null)
				return false;
		} else if (!roles.equals(other.roles))
			return false;
		if (statusType == null) {
			if (other.statusType != null)
				return false;
		} else if (!statusType.equals(other.statusType))
			return false;
		if (statusTypeHeadline1 == null) {
			if (other.statusTypeHeadline1 != null)
				return false;
		} else if (!statusTypeHeadline1.equals(other.statusTypeHeadline1))
			return false;
		if (statusTypeHeadline2 == null) {
			if (other.statusTypeHeadline2 != null)
				return false;
		} else if (!statusTypeHeadline2.equals(other.statusTypeHeadline2))
			return false;
		if (statusTypeHeadline3 == null) {
			if (other.statusTypeHeadline3 != null)
				return false;
		} else if (!statusTypeHeadline3.equals(other.statusTypeHeadline3))
			return false;
		if (statusTypeHeadline4 == null) {
			if (other.statusTypeHeadline4 != null)
				return false;
		} else if (!statusTypeHeadline4.equals(other.statusTypeHeadline4))
			return false;
		if (statusTypeHeadline5 == null) {
			if (other.statusTypeHeadline5 != null)
				return false;
		} else if (!statusTypeHeadline5.equals(other.statusTypeHeadline5))
			return false;
		if (statusTypeHeadline6 == null) {
			if (other.statusTypeHeadline6 != null)
				return false;
		} else if (!statusTypeHeadline6.equals(other.statusTypeHeadline6))
			return false;
		return true;
	}
	
	@Override
	public String toString() {
		return "Module [moduleId=" + moduleId + ", roleId=" + roleId + ", moduleName=" + moduleName + ", moduleStatus="
				+ moduleStatus + ", statusType=" + statusType + ", link=" + link + ", roles=" + roles + ", headline1="
				+ headline1 + ", moduleStatusHeadline1=" + moduleStatusHeadline1 + ", statusTypeHeadline1="
				+ statusTypeHeadline1 + ", headline2=" + headline2 + ", moduleStatusHeadline2=" + moduleStatusHeadline2
				+ ", statusTypeHeadline2=" + statusTypeHeadline2 + ", headline3=" + headline3
				+ ", moduleStatusHeadline3=" + moduleStatusHeadline3 + ", statusTypeHeadline3=" + statusTypeHeadline3
				+ ", headline4=" + headline4 + ", moduleStatusHeadline4=" + moduleStatusHeadline4
				+ ", statusTypeHeadline4=" + statusTypeHeadline4 + ", headline5=" + headline5
				+ ", moduleStatusHeadline5=" + moduleStatusHeadline5 + ", statusTypeHeadline5=" + statusTypeHeadline5
				+ ", headline6=" + headline6 + ", moduleStatusHeadline6=" + moduleStatusHeadline6
				+ ", statusTypeHeadline6=" + statusTypeHeadline6 + ", managerId=" + managerId + ", assignedRole="
				+ assignedRole + "]";
	}
	
}
