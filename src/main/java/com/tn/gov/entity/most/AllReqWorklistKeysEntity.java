package com.tn.gov.entity.most;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "AllReqWorklistKeysEntity")
@Table(name = "TNC_BRT_WORKLIST_KEYS")
public class AllReqWorklistKeysEntity implements Serializable {

	private static final long serialVersionUID = 2969218378532739093L;
	
	@Id	
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BRT_WORKLIST_KEYS_SEQ")
	@SequenceGenerator(name="TNC_BRT_WORKLIST_KEYS_SEQ", sequenceName="TNC_BRT_WORKLIST_KEYS_SEQ", allocationSize=1)
	@Column(name = "REQUEST_ID", nullable = false)
	private Long requestId;
	
	@Column(name = "CLAIM_ID")
	private Long claimId;
	
	@Column(name = "CLM_TRAN_NBR")
	private Long claimTransactionNbr;
	
	@Column(name = "RFA_ID")
	private Long rfaId;
	
	@Column(name = "EMPL_SSN")
	private String employeeSSN;
	
	@Column(name = "EMPLOYER_ID")
	private Long employerId;
	
	@Column(name = "EMPR_ADDR_ID")
	private Long employerAddressId;
	
	@Column(name = "CARRIER_ID")
	private Long carrierId;
	
	@Column(name = "CARR_ADDR_ID")
	private Long carrierAddressId;
	
	@Column(name = "TPA_ID")
	private Long tpaId;
	
	@Column(name = "TPA_ADDR_ID")
	private Long tpaAddressId;
	
	@Column(name = "EE_ATTORNEY_ID")
	private Long employeeAttorneyId;
	
	@Column(name = "EE_ATTORNEY_ADDR_ID")
	private Long employeeAttorneyAddressId;
	
	@Column(name = "ER_ATTORNEY_ID")
	private Long employerAttorneyId;
	
	@Column(name = "ER_ATTORNEY_ADDR_ID")
	private Long employerAttorneyAddressId;
	
	@Column(name = "CARR_CMPY_ADJ_ID")
	private Long carrierAdjusterId;
	
	@Column(name = "CARR_INDV_ADJ_ID")
	private Long carrierIndvAdjusterId;
	
	@Column(name = "TPA_CMPY_ADJ_ID")
	private Long tpaAdjusterId;
	
	@Column(name = "TPA_INDV_ADJ_ID")
	private Long tpaIndvAdjusterId;
	
	@Column(name = "OPEN_CLOS")
	private Long openCloseInd;
	
	@Column(name = "ASSIGNED")
	private String assignedInd;
	
	@Column(name = "WORKLIST")
	private String worklist;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	
	@Column(name = "USERID")
	private String userId;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;
	
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;
	
	@Column(name = "EMPL_ID")
	private Long employeeId;

	@Column(name = "FIND_INS")
	private Integer findingInsurance;
	
	@Column(name = "RSA_ID")
	private Long rsaId;
	
	@Column(name = "FORM_TYP")
	private String formType;
	
	@Column(name = "DCKT_NBR")
	private String docketNo;
	
	@Column(name = "SIF_ATTY_ID")
	private String sifAttyId;
	
	@Transient
	private String action;

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public Long getClaimTransactionNbr() {
		return claimTransactionNbr;
	}

	public void setClaimTransactionNbr(Long claimTransactionNbr) {
		this.claimTransactionNbr = claimTransactionNbr;
	}

	public Long getRfaId() {
		return rfaId;
	}

	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}

	public String getEmployeeSSN() {
		return employeeSSN;
	}

	public void setEmployeeSSN(String employeeSSN) {
		this.employeeSSN = employeeSSN;
	}

	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}

	public Long getEmployerAddressId() {
		return employerAddressId;
	}

	public void setEmployerAddressId(Long employerAddressId) {
		this.employerAddressId = employerAddressId;
	}

	public Long getCarrierId() {
		return carrierId;
	}

	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	public Long getCarrierAddressId() {
		return carrierAddressId;
	}

	public void setCarrierAddressId(Long carrierAddressId) {
		this.carrierAddressId = carrierAddressId;
	}

	public Long getTpaId() {
		return tpaId;
	}

	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}

	public Long getTpaAddressId() {
		return tpaAddressId;
	}

	public void setTpaAddressId(Long tpaAddressId) {
		this.tpaAddressId = tpaAddressId;
	}

	public Long getEmployeeAttorneyId() {
		return employeeAttorneyId;
	}

	public void setEmployeeAttorneyId(Long employeeAttorneyId) {
		this.employeeAttorneyId = employeeAttorneyId;
	}

	public Long getEmployeeAttorneyAddressId() {
		return employeeAttorneyAddressId;
	}

	public void setEmployeeAttorneyAddressId(Long employeeAttorneyAddressId) {
		this.employeeAttorneyAddressId = employeeAttorneyAddressId;
	}
	
	public Long getEmployerAttorneyId() {
		return employerAttorneyId;
	}

	public void setEmployerAttorneyId(Long employerAttorneyId) {
		this.employerAttorneyId = employerAttorneyId;
	}

	public Long getEmployerAttorneyAddressId() {
		return employerAttorneyAddressId;
	}

	public void setEmployerAttorneyAddressId(Long employerAttorneyAddressId) {
		this.employerAttorneyAddressId = employerAttorneyAddressId;
	}

	public Long getCarrierAdjusterId() {
		return carrierAdjusterId;
	}

	public void setCarrierAdjusterId(Long carrierAdjusterId) {
		this.carrierAdjusterId = carrierAdjusterId;
	}

	public Long getCarrierIndvAdjusterId() {
		return carrierIndvAdjusterId;
	}

	public void setCarrierIndvAdjusterId(Long carrierIndvAdjusterId) {
		this.carrierIndvAdjusterId = carrierIndvAdjusterId;
	}

	public Long getTpaAdjusterId() {
		return tpaAdjusterId;
	}

	public void setTpaAdjusterId(Long tpaAdjusterId) {
		this.tpaAdjusterId = tpaAdjusterId;
	}

	public Long getTpaIndvAdjusterId() {
		return tpaIndvAdjusterId;
	}

	public void setTpaIndvAdjusterId(Long tpaIndvAdjusterId) {
		this.tpaIndvAdjusterId = tpaIndvAdjusterId;
	}

	public Long getOpenCloseInd() {
		return openCloseInd;
	}

	public void setOpenCloseInd(Long openCloseInd) {
		this.openCloseInd = openCloseInd;
	}

	public String getAssignedInd() {
		return assignedInd;
	}

	public void setAssignedInd(String assignedInd) {
		this.assignedInd = assignedInd;
	}

	public String getWorklist() {
		return worklist;
	}

	public void setWorklist(String worklist) {
		this.worklist = worklist;
	}

	public Date getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	
	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public Integer getFindingInsurance() {
		return findingInsurance;
	}

	public void setFindingInsurance(Integer findingInsurance) {
		this.findingInsurance = findingInsurance;
	}

	public Long getRsaId() {
		return rsaId;
	}

	public void setRsaId(Long rsaId) {
		this.rsaId = rsaId;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}
	

	@Override
	public String toString() {
		return "AllReqWorklistKeysEntity [requestId=" + requestId + ", claimId=" + claimId + ", claimTransactionNbr=" + claimTransactionNbr 
				+ ", rfaId=" + rfaId + ", employeeSSN=" + employeeSSN + ", employerId=" + employerId 
				+ ", employerAddressId=" + employerAddressId  + ", carrierId=" + carrierId + ", carrierAddressId=" + carrierAddressId
				+ ", tpaId=" + tpaId + ", tpaAddressId=" + tpaAddressId  + ", employeeAttorneyId=" + employeeAttorneyId + ", employeeAttorneyAddressId=" + employeeAttorneyAddressId
				+ ", employerAttorneyId=" + employerAttorneyId + ", employerAttorneyAddressId=" + employerAttorneyAddressId
				+ ", carrierAdjusterId=" + carrierAdjusterId + ", carrierIndvAdjusterId=" + carrierIndvAdjusterId + ", tpaAdjusterId=" + tpaAdjusterId
				+ ", tpaIndvAdjusterId=" + tpaIndvAdjusterId + ", openCloseInd=" + openCloseInd + ", assignedInd=" + assignedInd + ", worklist=" + worklist
				+ ", closeDate=" + closeDate + ", userId=" + userId 
				+ ", dateCreated=" + dateCreated + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate
				+ ", employeeId=" + employeeId + ", findingInsurance=" + findingInsurance + ", rsaId=" + rsaId
				+ ", formType=" + formType + ", action=" + action + "]";
	}
}
