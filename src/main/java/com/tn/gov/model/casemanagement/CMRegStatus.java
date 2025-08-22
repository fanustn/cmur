package com.tn.gov.model.casemanagement;

import java.io.Serializable;

public class CMRegStatus implements Serializable {

    private static final long serialVersionUID = 65049832438538L;
    
    private Long rgstId;
    private Long rgstSta;
	private String rgstNbr;
	private String comments;
	
	public Long getRgstId() {
		return rgstId;
	}
	public void setRgstId(Long rgstId) {
		this.rgstId = rgstId;
	}
	public Long getRgstSta() {
		return rgstSta;
	}
	public void setRgstSta(Long rgstSta) {
		this.rgstSta = rgstSta;
	}
	public String getRgstNbr() {
		return rgstNbr;
	}
	public void setRgstNbr(String rgstNbr) {
		this.rgstNbr = rgstNbr;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	
	
}