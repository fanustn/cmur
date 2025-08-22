package com.tn.gov.model.casemanagement;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class CMStatusOverride implements Serializable {

    private static final long serialVersionUID = 6504983838538L;
    
    private Map<Short, String> statusList;
	private List<CMRegStatus> regDetailList;
	
	public Map<Short, String> getStatusList() {
		return statusList;
	}
	public void setStatusList(Map<Short, String> statusList) {
		this.statusList = statusList;
	}
	public List<CMRegStatus> getRegDetailList() {
		return regDetailList;
	}
	public void setRegDetailList(List<CMRegStatus> regDetailList) {
		this.regDetailList = regDetailList;
	}
	
	
	
	
}