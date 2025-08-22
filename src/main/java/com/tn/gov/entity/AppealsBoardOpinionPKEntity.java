package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class AppealsBoardOpinionPKEntity implements Serializable {

	private static final long serialVersionUID = 8775969786378979214L;

	@Column(name = "TC_DCSN_ID", length = 15)
	protected Long trialCourtDecisionId;
	
	@Column(name = "AB_JUD")	
	protected String judge;

	public AppealsBoardOpinionPKEntity() {}
	
	public AppealsBoardOpinionPKEntity(Long trialCourtDecisionId, String judge) {
		this.trialCourtDecisionId = trialCourtDecisionId;
		this.judge = judge;
	}

	public Long getTrialCourtDecisionId() {
		return trialCourtDecisionId;
	}

	public void setTrialCourtDecisionId(Long trialCourtDecisionId) {
		this.trialCourtDecisionId = trialCourtDecisionId;
	}

	public String getJudge() {
		return judge;
	}

	public void setJudge(String judge) {
		this.judge = judge;
	}

	@Override
	public String toString() {
		return "AppealsBoardOpinionPKEntity [trialCourtDecisionId="
				+ trialCourtDecisionId + ", judge=" + judge + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((judge == null) ? 0 : judge.hashCode());
		result = prime * result + ((trialCourtDecisionId == null) ? 0 : trialCourtDecisionId.hashCode());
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
		AppealsBoardOpinionPKEntity other = (AppealsBoardOpinionPKEntity) obj;
		if (judge == null) {
			if (other.judge != null)
				return false;
		} else if (!judge.equals(other.judge))
			return false;
		if (trialCourtDecisionId == null) {
			if (other.trialCourtDecisionId != null)
				return false;
		} else if (!trialCourtDecisionId.equals(other.trialCourtDecisionId))
			return false;
		return true;
	}
	
	

}
