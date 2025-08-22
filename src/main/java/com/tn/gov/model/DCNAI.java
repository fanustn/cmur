package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DCNAI implements Serializable {

	private static final long serialVersionUID = 647465945770471874L;

	private Long dcnAIId;

	private Long claimId;

	private Long dcnId;

	private Boolean additionalIssuesIncluded;

	

	private Boolean attachedPBD;

	private Boolean attachedWageStatement;

	private Boolean attachedMedicalRecords;

	private Boolean attachedAdditionalIssues;

	private Boolean attachedDefensesRaised;

	private Boolean attachedOthers;
	
	private String attachedOthersComments;
	
	private Boolean attachedPositionStatements;
	
	private Boolean attachedDepositions;
	
	private Boolean attachedStateForms;
	
	private Boolean attachedPersonelRecords;
	
	private Boolean attachedStipParties;
	
	private Boolean attachedAffidavits;
	
	
	
	private Integer dcnPagesAmount;

	private String dcnSentDate;

	private Date createDate;

	private Date lastUpdateDate;

	private String createBy;

	private String lastUpdateBy;
	
	private PartyAdditionalIssuesInclusion partyAI = new PartyAdditionalIssuesInclusion();
	private List<PartyAdditionalIssuesInclusion> partyAIList = new ArrayList<PartyAdditionalIssuesInclusion> ();
	private List<PartyAdditionalIssuesDates> partyAIDatesList = new ArrayList<PartyAdditionalIssuesDates> ();
	private String error;


    private List<AppealItem> appealRequestList = new ArrayList<AppealItem>();

    private List<AppealItem> appealItemForRole = new ArrayList<AppealItem>();
    
	public List<AppealItem> getAppealRequestList() {
		return appealRequestList;
	}

	public void setAppealRequestList(List<AppealItem> appealRequestList) {
		this.appealRequestList = appealRequestList;
	}

	public List<AppealItem> getAppealItemForRole() {
		return appealItemForRole;
	}

	public void setAppealItemForRole(List<AppealItem> appealItemForRole) {
		this.appealItemForRole = appealItemForRole;
	}

	public PartyAdditionalIssuesInclusion getPartyAI() {
		return partyAI;
	}

	public List<PartyAdditionalIssuesDates> getPartyAIDatesList() {
		return partyAIDatesList;
	}

	public void setPartyAIDatesList(List<PartyAdditionalIssuesDates> partyAIDatesList) {
		this.partyAIDatesList = partyAIDatesList;
	}

	public void setPartyAI(PartyAdditionalIssuesInclusion partyAI) {
		this.partyAI = partyAI;
	}

	public List<PartyAdditionalIssuesInclusion> getPartyAIList() {
		return partyAIList;
	}

	public void setPartyAIList(List<PartyAdditionalIssuesInclusion> partyAIList) {
		this.partyAIList = partyAIList;
	}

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
	
	

	public String getAttachedOthersComments() {
		return attachedOthersComments;
	}

	public void setAttachedOthersComments(String attachedOthersComments) {
		this.attachedOthersComments = attachedOthersComments;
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

	public Integer getDcnPagesAmount() {
		return dcnPagesAmount;
	}

	public void setDcnPagesAmount(Integer dcnPagesAmount) {
		this.dcnPagesAmount = dcnPagesAmount;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getLastUpdateBy() {
		return lastUpdateBy;
	}

	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	
	public String getDcnSentDate() {
		return dcnSentDate;
	}

	public void setDcnSentDate(String dcnSentDate) {
		this.dcnSentDate = dcnSentDate;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public Long getDcnId() {
		return dcnId;
	}

	public void setDcnId(Long dcnId) {
		this.dcnId = dcnId;
	}

	@Override
	public String toString() {
		return "DCNAI [dcnAIId=" + dcnAIId + ", claimId=" + claimId
				+ ", dcnId=" + dcnId + ", additionalIssuesIncluded="
				+ additionalIssuesIncluded + ", attachedPBD=" + attachedPBD
				+ ", attachedWageStatement=" + attachedWageStatement
				+ ", attachedMedicalRecords=" + attachedMedicalRecords
				+ ", attachedAdditionalIssues=" + attachedAdditionalIssues
				+ ", attachedDefensesRaised=" + attachedDefensesRaised
				+ ", attachedOthers=" + attachedOthers
				+ ", attachedOthersComments=" + attachedOthersComments
				+ ", attachedPositionStatements=" + attachedPositionStatements
				+ ", attachedDepositions=" + attachedDepositions
				+ ", attachedStateForms=" + attachedStateForms
				+ ", attachedPersonelRecords=" + attachedPersonelRecords
				+ ", attachedStipParties=" + attachedStipParties
				+ ", attachedAffidavits=" + attachedAffidavits
				+ ", dcnPagesAmount=" + dcnPagesAmount + ", dcnSentDate="
				+ dcnSentDate + ", createDate=" + createDate
				+ ", lastUpdateDate=" + lastUpdateDate + ", createBy=" + createBy
				+ ", lastUpdateBy=" + lastUpdateBy + ", partyAI=" + partyAI
				+ ", partyAIList=" + partyAIList + ", partyAIDatesList="
				+ partyAIDatesList + ", error=" + error
				+ ", appealRequestList=" + appealRequestList
				+ ", appealItemForRole=" + appealItemForRole + "]";
	}

	

	

}
