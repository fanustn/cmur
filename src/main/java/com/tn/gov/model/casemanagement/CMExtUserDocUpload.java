package com.tn.gov.model.casemanagement;

import java.io.File;
import java.io.Serializable;

public class CMExtUserDocUpload implements Serializable {

	private static final long serialVersionUID = 4763240803103567753L;
	
	private String documentType;
	private String documentDesc;
	//private File file;
	
	public String getDocumentType() {
		return documentType;
	}

	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}

	public String getDocumentDesc() {
		return documentDesc;
	}

	public void setDocumentDesc(String documentDesc) {
		this.documentDesc = documentDesc;
	}
/*
	public File getFile() {
		return file;
	}

	public void setFile(File file) {
		this.file = file;
	}
*/

	@Override
	public String toString() {
		return "CMExtUserDocUpload [documentType=" + documentType + ", documentDesc=" + documentDesc
				//+ ", file=" + file
				+ "]";
		}
}
