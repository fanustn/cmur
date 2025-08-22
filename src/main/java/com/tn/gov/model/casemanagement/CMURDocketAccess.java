package com.tn.gov.model.casemanagement;

import java.util.List;

import com.tn.gov.entity.ExternalUserRequestDocketAccessEntity;
import com.tn.gov.entity.ExternalUserRequestDocketAccessHistoryEntity;
import com.tn.gov.model.ExternalUser;


public class CMURDocketAccess {

	private ExternalUserRequestDocketAccessEntity entity;
	private ExternalUser user;
	private List<ExternalUserRequestDocketAccessHistoryEntity> history;
	private Boolean isAccessEligible;
	
	public ExternalUserRequestDocketAccessEntity getEntity() {
		return entity;
	}
	public void setEntity(ExternalUserRequestDocketAccessEntity entity) {
		this.entity = entity;
	}
	public ExternalUser getUser() {
		return user;
	}
	public void setUser(ExternalUser user) {
		this.user = user;
	}
	public List<ExternalUserRequestDocketAccessHistoryEntity> getHistory() {
		return history;
	}
	public void setHistory(List<ExternalUserRequestDocketAccessHistoryEntity> history) {
		this.history = history;
	}
	public Boolean getIsAccessEligible() {
		return isAccessEligible;
	}
	public void setIsAccessEligible(Boolean isAccessEligible) {
		this.isAccessEligible = isAccessEligible;
	}
	
	
}
