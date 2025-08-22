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

@Entity(name="ActionEntity")
@Table(name="TNC_MAIN_ACTN_MSTR")
public class ActionEntity extends AbstractDateEntity implements Serializable, Comparable<ActionEntity> {
	
	private static final long serialVersionUID = 2L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="ACTN_MSTR_SEQ")
	@SequenceGenerator(name="ACTN_MSTR_SEQ", sequenceName="ACTN_MSTR_SEQ", allocationSize=1)
	@Column(name = "ACTN_ID")
    private Integer actionId;
	
    @Column(name = "MDUL_ID", nullable = false)
	private Integer moduleId;
	
	@Size(max=40)
    @Column(name = "ACTN_NME", nullable = false)
	private String actionName;

	public Integer getActionId() {
		return actionId;
	}

	public void setActionId(Integer actionId) {
		this.actionId = actionId;
	}

	public String getActionName() {
		return actionName;
	}

	public void setActionName(String actionName) {
		this.actionName = actionName;
	}

	public Integer getModuleId() {
		return moduleId;
	}

	public void setModuleId(Integer moduleId) {
		this.moduleId = moduleId;
	}


	@Override
	public int compareTo(ActionEntity o) {		
		return this.actionId.compareTo(o.actionId);
	}

	@Override
	public String toString() {
		return "ActionEntity [actionId=" + actionId + ", moduleId=" + moduleId + ", actionName=" + actionName
				+ ", getCreateDate()=" + getCreateDate() + ", getLastUpdateDate()=" + getLastUpdateDate()
				+ ", getCreateBy()=" + getCreateBy() + ", getLastUpdateBy()=" + getLastUpdateBy() + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((actionId == null) ? 0 : actionId.hashCode());
		result = prime * result + ((actionName == null) ? 0 : actionName.hashCode());
		result = prime * result + ((moduleId == null) ? 0 : moduleId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		ActionEntity other = (ActionEntity) obj;
		if (actionId == null) {
			if (other.actionId != null)
				return false;
		} else if (!actionId.equals(other.actionId))
			return false;
		if (actionName == null) {
			if (other.actionName != null)
				return false;
		} else if (!actionName.equals(other.actionName))
			return false;
		if (moduleId == null) {
			if (other.moduleId != null)
				return false;
		} else if (!moduleId.equals(other.moduleId))
			return false;
		return true;
	}

}
