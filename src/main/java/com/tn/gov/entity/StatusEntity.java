package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name="StatusEntity")
@Table(name="TNC_CT_STA_CDE_MSTR")
public class StatusEntity extends AbstractDateEntity implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "STA_CDE" , length = 5)
    private String statusCode;

    @Column(name = "STA_DESC", length = 40)
	private String statusDescription;

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getStatusDescription() {
		return statusDescription;
	}

	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}

	@Override
	public String toString() {
		return "StatusEntity [statusCode=" + statusCode
				+ ", statusDescription=" + statusDescription + "]";
	}
    
    
    
    
    
    

}
