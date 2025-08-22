package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name="CourtStatusEntity")
@Table(name="TNC_CRT_STA_MSTR")
public class CourtStatusEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "STA_ID")
    private Long statusId;

    @Column(name = "STA_DESC", length = 40)
	private String statusDescription;

	public Long getStatusId() {
		return statusId;
	}

	public void setStatusId(Long statusId) {
		this.statusId = statusId;
	}

	public String getStatusDescription() {
		return statusDescription;
	}

	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}

	@Override
	public String toString() {
		return "StatusEntity [statusId=" + statusId + ", statusDescription="
				+ statusDescription + "]";
	}
	
    
}
