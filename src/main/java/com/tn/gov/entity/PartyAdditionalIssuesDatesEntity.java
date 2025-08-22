package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "PartyAdditionalIssuesDatesEntity")
@Table(name = "TNC_PRTY_ADD_ISS_DTE_MSTR")
public class PartyAdditionalIssuesDatesEntity extends AbstractDateEntity implements Serializable {
	private static final long serialVersionUID = -1544926228193358845L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PRTY_ADD_ISS_DTE_MSTR_SEQ")
	@SequenceGenerator(name = "PRTY_ADD_ISS_DTE_MSTR_SEQ", sequenceName = "PRTY_ADD_ISS_DTE_MSTR_SEQ", allocationSize = 1)
	@Column(name = "PRTY_DTE_ID", length = 15)
	private Long partyDatesId;
	
	@Column(name = "PRTY_ID", length = 15)
	private Long partyId;
	
	@Column(name = "PRTY_ADD_ISS_DTE")
	private Date partyAdditionalIssuesDate;
	
	public Long getPartyId() {
		return partyId;
	}
	public void setPartyId(Long partyId) {
		this.partyId = partyId;
	}
	public Long getPartyDatesId() {
		return partyDatesId;
	}
	public void setPartyDatesId(Long partyDatesId) {
		this.partyDatesId = partyDatesId;
	}
	public Date getPartyAdditionalIssuesDate() {
		return partyAdditionalIssuesDate;
	}
	public void setPartyAdditionalIssuesDate(Date partyAdditionalIssuesDate) {
		this.partyAdditionalIssuesDate = partyAdditionalIssuesDate;
	}
	@Override
	public String toString() {
		return "PartyAdditionalIssuesDatesEntity [partyDatesId=" + partyDatesId
				+ ", partyId=" + partyId + ", partyAdditionalIssuesDate="
				+ partyAdditionalIssuesDate + "]";
	}
	
	
}
