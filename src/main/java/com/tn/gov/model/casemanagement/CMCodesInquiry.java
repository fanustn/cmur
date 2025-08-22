package com.tn.gov.model.casemanagement;

import java.io.Serializable;

public class CMCodesInquiry implements Serializable {

    private static final long serialVersionUID = 65049009858L;
    
    private String codeType;
    private String code;
    private String description;
    
	public String getCodeType() {
		return codeType;
	}
	public void setCodeType(String codeType) {
		this.codeType = codeType;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
    
    
}