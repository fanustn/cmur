package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "PetitionEntity")
@Table(name = "TNC_CT_PTTN_MSTR")
public class PetitionEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "PTTN_ID", length = 3)
	private String petitionId;
	@Column(name = "PTTN_DESC", length = 100)
	private String petitionDesc;
	
	public String getPetitionId() {
		return petitionId;
	}
	public void setPetitionId(String petitionId) {
		this.petitionId = petitionId;
	}
	public String getPetitionDesc() {
		return petitionDesc;
	}
	public void setPetitionDesc(String petitionDesc) {
		this.petitionDesc = petitionDesc;
	}
	
	@Override
	public String toString() {
		return "PetitionEntity [petitionId=" + petitionId + ", petitionDesc="
				+ petitionDesc + "]";
	}
	
	
}
