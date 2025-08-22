package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class NotificationDocketInfo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String oralArgumentDate;
	private String oralArgumentTimeFrom;
	
	
	private String courtRoomInfo;
	
	private List<Claim> claimsByOATimeSession;
	
	
	private boolean success;
	
	private String error;

	public String getOralArgumentDate() {
		return oralArgumentDate;
	}

	public void setOralArgumentDate(String oralArgumentDate) {
		this.oralArgumentDate = oralArgumentDate;
	}

	public String getOralArgumentTimeFrom() {
		return oralArgumentTimeFrom;
	}

	public void setOralArgumentTimeFrom(String oralArgumentTimeFrom) {
		this.oralArgumentTimeFrom = oralArgumentTimeFrom;
	}

	public String getCourtRoomInfo() {
		return courtRoomInfo;
	}

	public void setCourtRoomInfo(String courtRoomInfo) {
		this.courtRoomInfo = courtRoomInfo;
	}

	public List<Claim> getClaimsByOATimeSession() {
		return claimsByOATimeSession;
	}
	
	public void addClaimByOATimeSession(Claim claim){
		if(null == this.getClaimsByOATimeSession()){
			this.setClaimsByOATimeSession(new ArrayList<Claim>());
		}
		this.getClaimsByOATimeSession().add(claim);
		
	}

	public void setClaimsByOATimeSession(List<Claim> claimsByOATimeSession) {
		this.claimsByOATimeSession = claimsByOATimeSession;
	}

	public boolean isSuccess() {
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
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((claimsByOATimeSession == null) ? 0 : claimsByOATimeSession
						.hashCode());
		result = prime
				* result
				+ ((oralArgumentDate == null) ? 0 : oralArgumentDate.hashCode());
		result = prime
				* result
				+ ((oralArgumentTimeFrom == null) ? 0 : oralArgumentTimeFrom
						.hashCode());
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
		NotificationDocketInfo other = (NotificationDocketInfo) obj;
		if (claimsByOATimeSession == null) {
			if (other.claimsByOATimeSession != null)
				return false;
		} else if (!claimsByOATimeSession.equals(other.claimsByOATimeSession))
			return false;
		if (oralArgumentDate == null) {
			if (other.oralArgumentDate != null)
				return false;
		} else if (!oralArgumentDate.equals(other.oralArgumentDate))
			return false;
		if (oralArgumentTimeFrom == null) {
			if (other.oralArgumentTimeFrom != null)
				return false;
		} else if (!oralArgumentTimeFrom.equals(other.oralArgumentTimeFrom))
			return false;
		return true;
	}
	
	

}
