package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "PartyAdditionalIssuesInclusionEntity")
@Table(name = "TNC_PRTY_ADD_ISS_INC_MSTR")
public class PartyAdditionalIssuesInclusionEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = -1544926228193358525L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PRTY_ADD_ISS_INC_MSTR_SEQ")
	@SequenceGenerator(name = "PRTY_ADD_ISS_INC_MSTR_SEQ", sequenceName = "PRTY_ADD_ISS_INC_MSTR_SEQ", allocationSize = 1)
	@Column(name = "PRTY_ID", length = 15)
	private Long partyId;
	
	@Column(name = "PRTY_ROLE", length = 50)
	private String partyRole;
	@Column(name = "PRTY_NME", length = 50)
	private String partyName;
	@Column(name = "DCNAI_ID", length = 15)
	private Long dcnAIId;
	@Column(name = "PRTY_PG_NBR", length = 3)
	private Integer partyPageNos;
	/*@Column(name = "PRTY_USER_ID", length = 15)*/
	/*private Long partyUserId;*/
	
	public Long getPartyId() {
		return partyId;
	}
	public void setPartyId(Long partyId) {
		this.partyId = partyId;
	}
	public String getPartyRole() {
		return partyRole;
	}
	public void setPartyRole(String partyRole) {
		this.partyRole = partyRole;
	}
	public String getPartyName() {
		return partyName;
	}
	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}
	public Long getDcnAIId() {
		return dcnAIId;
	}
	public void setDcnAIId(Long dcnAIId) {
		this.dcnAIId = dcnAIId;
	}
	public Integer getPartyPageNos() {
		return partyPageNos;
	}
	public void setPartyPageNos(Integer partyPageNos) {
		this.partyPageNos = partyPageNos;
	}
	/*public Long getPartyUserId() {
		return partyUserId;
	}
	public void setPartyUserId(Long partyUserId) {
		this.partyUserId = partyUserId;
	}*/
	@Override
	public String toString() {
		return "PartyAdditionalIssuesInclusionEntity [partyId=" + partyId
				+ ", partyRole=" + partyRole + ", partyName=" + partyName
				+ ", dcnAIId=" + dcnAIId + ", partyPageNos=" + partyPageNos
				+ /*", partyUserId=" + partyUserId +*/ "]";
	}
	
}
