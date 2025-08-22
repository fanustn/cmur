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

@Entity(name="DCNAIEntity")
@Table(name="TNC_CT_DCN_AI_MSTR")
public class DCNAIEntity extends AbstractDateEntity implements Serializable {
	
	private static final long serialVersionUID = 8775967166378571292L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="DCN_AI_MSTR_SEQ")
	@SequenceGenerator(name="DCN_AI_MSTR_SEQ", sequenceName="DCN_AI_MSTR_SEQ", allocationSize=1)
	@Column(name = "DCNAI_ID")
	private Long dcnAIId;	

	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "ADD_ISS_INCL")
	private Boolean additionalIssuesIncluded;
	
/*	@Column(name = "ADD_ISS_INCL_PRTY1_NME")
	private String party1Name;
	
	@Column(name = "ADD_ISS_INCL_PRTY1_DTE")
	private Date party1Date;
	
	@Column(name = "ADD_ISS_INCL_PRTY1_PAGE_NO")
	private Integer party1PageAmount;
	
	@Column(name = "ADD_ISS_INCL_PRTY2_NME")
	private String party2Name;
	
	@Column(name = "ADD_ISS_INCL_PRTY2_DTE")
	private Date party2Date;
	
	@Column(name = "ADD_ISS_INCL_PRTY2_PAGE_NO")
	private Integer party2PageAmount;
	
	@Column(name = "ADD_ISS_INCL_PRTY3_NME")
	private String party3Name;
	
	@Column(name = "ADD_ISS_INCL_PRTY3_DTE")
	private Date party3Date;
	
	@Column(name = "ADD_ISS_INCL_PRTY3_PAGE_NO")
	private Integer party3PageAmount;*/	
	
	@Column(name = "DCN_ATCH_PBD")
	private Boolean attachedPBD;
	
	@Column(name = "DCN_ATCH_PSTN_STMT")
	private Boolean attachedPositionStatements;
	
	@Column(name = "DCN_ATCH_DEPSTN")
	private Boolean attachedDepositions;
	
	@Column(name = "DCN_ATCH_ST_FORM")
	private Boolean attachedStateForms;
	
	@Column(name = "DCN_ATCH_PRSNL_RCD")
	private Boolean attachedPersonelRecords;
	
	@Column(name = "DCN_ATCH_STIP_PARTY")
	private Boolean attachedStipParties;
	
	@Column(name = "DCN_ATCH_AFFDVT")
	private Boolean attachedAffidavits;
	
	@Column(name = "DCN_ATCH_WGE_STMT")
	private Boolean attachedWageStatement;
	
	@Column(name = "DCN_ATCH_MED_RCD")
	private Boolean attachedMedicalRecords;
	
	@Column(name = "DCN_ATCH_ADDL_ISS")
	private Boolean attachedAdditionalIssues;
	
	@Column(name = "DCN_ATCH_DFNS")
	private Boolean attachedDefensesRaised;
	
	@Column(name = "DCN_ATCH_OTHR")
	private Boolean attachedOthers;
	
	@Column(name = "DCN_ATCH_OTHR_CMNT")
	private String attachedOthersComments;
	
	@Column(name = "DCN_PG_AMT")
	private Integer dcnPagesAmount;
	
	@Column(name = "DCN_SEND_DTE")
	private Date dcnSentDate;


	public Long getDcnAIId() {
		return dcnAIId;
	}

	public void setDcnAIId(Long dcnAIId) {
		this.dcnAIId = dcnAIId;
	}

	public Boolean getAdditionalIssuesIncluded() {
		return additionalIssuesIncluded;
	}

	public void setAdditionalIssuesIncluded(Boolean additionalIssuesIncluded) {
		this.additionalIssuesIncluded = additionalIssuesIncluded;
	}

/*	public String getParty1Name() {
		return party1Name;
	}

	public void setParty1Name(String party1Name) {
		this.party1Name = party1Name;
	}

	public Date getParty1Date() {
		return party1Date;
	}

	public void setParty1Date(Date party1Date) {
		this.party1Date = party1Date;
	}

	public String getParty2Name() {
		return party2Name;
	}

	public void setParty2Name(String party2Name) {
		this.party2Name = party2Name;
	}

	public Date getParty2Date() {
		return party2Date;
	}

	public void setParty2Date(Date party2Date) {
		this.party2Date = party2Date;
	}


	public String getParty3Name() {
		return party3Name;
	}

	public void setParty3Name(String party3Name) {
		this.party3Name = party3Name;
	}

	public Date getParty3Date() {
		return party3Date;
	}

	public void setParty3Date(Date party3Date) {
		this.party3Date = party3Date;
	}

	public Integer getParty1PageAmount() {
		return party1PageAmount;
	}

	public void setParty1PageAmount(Integer party1PageAmount) {
		this.party1PageAmount = party1PageAmount;
	}

	public Integer getParty2PageAmount() {
		return party2PageAmount;
	}

	public void setParty2PageAmount(Integer party2PageAmount) {
		this.party2PageAmount = party2PageAmount;
	}

	public Integer getParty3PageAmount() {
		return party3PageAmount;
	}

	public void setParty3PageAmount(Integer party3PageAmount) {
		this.party3PageAmount = party3PageAmount;
	}
*/
	public Boolean getAttachedPBD() {
		return attachedPBD;
	}

	public void setAttachedPBD(Boolean attachedPBD) {
		this.attachedPBD = attachedPBD;
	}

	public Boolean getAttachedWageStatement() {
		return attachedWageStatement;
	}

	public void setAttachedWageStatement(Boolean attachedWageStatement) {
		this.attachedWageStatement = attachedWageStatement;
	}

	public Boolean getAttachedMedicalRecords() {
		return attachedMedicalRecords;
	}

	public void setAttachedMedicalRecords(Boolean attachedMedicalRecords) {
		this.attachedMedicalRecords = attachedMedicalRecords;
	}

	public Boolean getAttachedAdditionalIssues() {
		return attachedAdditionalIssues;
	}

	public void setAttachedAdditionalIssues(Boolean attachedAdditionalIssues) {
		this.attachedAdditionalIssues = attachedAdditionalIssues;
	}

	public Boolean getAttachedDefensesRaised() {
		return attachedDefensesRaised;
	}

	public void setAttachedDefensesRaised(Boolean attachedDefensesRaised) {
		this.attachedDefensesRaised = attachedDefensesRaised;
	}

	public Boolean getAttachedOthers() {
		return attachedOthers;
	}

	public void setAttachedOthers(Boolean attachedOthers) {
		this.attachedOthers = attachedOthers;
	}

	public Integer getDcnPagesAmount() {
		return dcnPagesAmount;
	}

	public void setDcnPagesAmount(Integer dcnPagesAmount) {
		this.dcnPagesAmount = dcnPagesAmount;
	}

	public Date getDcnSentDate() {
		return dcnSentDate;
	}

	public void setDcnSentDate(Date dcnSentDate) {
		this.dcnSentDate = dcnSentDate;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	
	

	public Boolean getAttachedPositionStatements() {
		return attachedPositionStatements;
	}

	public void setAttachedPositionStatements(Boolean attachedPositionStatements) {
		this.attachedPositionStatements = attachedPositionStatements;
	}

	public Boolean getAttachedDepositions() {
		return attachedDepositions;
	}

	public void setAttachedDepositions(Boolean attachedDepositions) {
		this.attachedDepositions = attachedDepositions;
	}

	public Boolean getAttachedStateForms() {
		return attachedStateForms;
	}

	public void setAttachedStateForms(Boolean attachedStateForms) {
		this.attachedStateForms = attachedStateForms;
	}

	public Boolean getAttachedPersonelRecords() {
		return attachedPersonelRecords;
	}

	public void setAttachedPersonelRecords(Boolean attachedPersonelRecords) {
		this.attachedPersonelRecords = attachedPersonelRecords;
	}

	public Boolean getAttachedStipParties() {
		return attachedStipParties;
	}

	public void setAttachedStipParties(Boolean attachedStipParties) {
		this.attachedStipParties = attachedStipParties;
	}

	public Boolean getAttachedAffidavits() {
		return attachedAffidavits;
	}

	public void setAttachedAffidavits(Boolean attachedAffidavits) {
		this.attachedAffidavits = attachedAffidavits;
	}

	public String getAttachedOthersComments() {
		return attachedOthersComments;
	}

	public void setAttachedOthersComments(String attachedOthersComments) {
		this.attachedOthersComments = attachedOthersComments;
	}

	@Override
	public String toString() {
		return "DCNAIEntity [dcnAIId=" + dcnAIId + ", claimId=" + claimId
				+ ", additionalIssuesIncluded=" + additionalIssuesIncluded
				+ ", attachedPBD="
				+ attachedPBD + ", attachedPositionStatements="
				+ attachedPositionStatements + ", attachedDepositions="
				+ attachedDepositions + ", attachedStateForms="
				+ attachedStateForms + ", attachedPersonelRecords="
				+ attachedPersonelRecords + ", attachedStipParties="
				+ attachedStipParties + ", attachedAffidavits="
				+ attachedAffidavits + ", attachedWageStatement="
				+ attachedWageStatement + ", attachedMedicalRecords="
				+ attachedMedicalRecords + ", attachedAdditionalIssues="
				+ attachedAdditionalIssues + ", attachedDefensesRaised="
				+ attachedDefensesRaised + ", attachedOthers=" + attachedOthers
				+ ", attachedOthersComments=" + attachedOthersComments
				+ ", dcnPagesAmount=" + dcnPagesAmount + ", dcnSentDate="
				+ dcnSentDate + ", getDcnAIId()=" + getDcnAIId()
				+ ", getAdditionalIssuesIncluded()="
				+ getAdditionalIssuesIncluded()
				+ ", getAttachedPBD()=" + getAttachedPBD()
				+ ", getAttachedWageStatement()=" + getAttachedWageStatement()
				+ ", getAttachedMedicalRecords()="
				+ getAttachedMedicalRecords()
				+ ", getAttachedAdditionalIssues()="
				+ getAttachedAdditionalIssues()
				+ ", getAttachedDefensesRaised()="
				+ getAttachedDefensesRaised() + ", getAttachedOthers()="
				+ getAttachedOthers() + ", getDcnPagesAmount()="
				+ getDcnPagesAmount() + ", getDcnSentDate()="
				+ getDcnSentDate() + ", getClaimId()=" + getClaimId()
				+ ", getAttachedPositionStatements()="
				+ getAttachedPositionStatements()
				+ ", getAttachedDepositions()=" + getAttachedDepositions()
				+ ", getAttachedStateForms()=" + getAttachedStateForms()
				+ ", getAttachedPersonelRecords()="
				+ getAttachedPersonelRecords() + ", getAttachedStipParties()="
				+ getAttachedStipParties() + ", getAttachedAffidavits()="
				+ getAttachedAffidavits() + ", getAttachedOthersComments()="
				+ getAttachedOthersComments() + ", getCreateDate()="
				+ getCreateDate() + ", getLastUpdateDate()="
				+ getLastUpdateDate() + ", getCreateBy()=" + getCreateBy()
				+ ", getLastUpdateBy()=" + getLastUpdateBy() + ", hashCode()="
				+ hashCode() + ", getClass()=" + getClass() + ", toString()="
				+ super.toString() + "]";
	}

	

}
