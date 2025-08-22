package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EmployerMaster implements Serializable {
	
	private static final long serialVersionUID = 8775935666378971229L;

	private Long employerId;
	private String employerName;
	private Long relatedEmployerId;
	private Integer ssnFlag;
	private Integer businessType;
	private String businessDescription;
	private Integer ownershipType;
	private String ownershipTypeDesc;
	private String fein;
	private String relatedFein;
	private String moduleId;
	private String formId;
	private String remarks;	
	private Long ciIndicator;
	private String userId;	 
    private Date createdDate;
	private String lastUpdatedBy;	
    private Date lastUpdatedDate;
	private Date closeDate;	
	private Boolean ediFlag;
	private String error;
	private Boolean success;
	private EmployerIndividual employerIndividual;
	private CountyMaster countyMaster;
	private ZipMaster zipMaster;
	private StateMaster stateMaster;
	private List<EmployerIndividual> employerIndividuals = new ArrayList<EmployerIndividual>();
	private List<CountyMaster> countyMasters = new ArrayList<CountyMaster>();
	private List<ZipMaster> zipMasters = new ArrayList<ZipMaster>();
	private List<StateMaster> stateMasters = new ArrayList<StateMaster>();
	private EmployerOwnerMapping employerOwnerMapping;
	private EmployerLocation employerLocation;
	private EmployerAddress employerAddress;
	private List<EmployerAddress> employerAddressList = new ArrayList<EmployerAddress>();
	private List<EmployerLocation> employerLocationList = new ArrayList<EmployerLocation>();
	private List<EmployerLocationProgram> employerLocationProgramList = new ArrayList<EmployerLocationProgram>();
	private List<EmployerLocationSICCode> employerLocationSICCodeList = new ArrayList<EmployerLocationSICCode>();

	private List<EmployerMaster> employerParentList = new ArrayList<EmployerMaster>();
	private List<EmployerMaster> relatedEmployerList = new ArrayList<EmployerMaster>();
	
	private EmployerLocationProgram employerLocationProgram;
	private EmployerLocationSICCode employerLocationSICCode;
	private SelfInsuredEmployerH selfInsuredEmployerH;
	private SelfInsuredEmployerD selfInsuredEmployerD;
	
	private SICCategoriesMaster sicCategoriesMaster;
	private SICCodesMaster sicCodesMaster;
	private List<SICCategoriesMaster> sicCategoriesMasterList = new ArrayList<SICCategoriesMaster>();
	private List<SICCodesMaster> sicCodesMasterList = new ArrayList<SICCodesMaster>();
	private ModuleMaster moduleMaster;
	private List<ModuleMaster> moduleMasterList = new ArrayList<ModuleMaster>();

	private String relatedEmployerAddress;
	private Boolean ownerFlag = false;
	private Boolean parentFlag = false;
	private String action;
	/**
	 * @return the employerId
	 */
	public Long getEmployerId() {
		return employerId;
	}
	/**
	 * @param employerId the employerId to set
	 */
	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}
	/**
	 * @return the employerName
	 */
	public String getEmployerName() {
		return employerName;
	}
	/**
	 * @param employerName the employerName to set
	 */
	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}
	/**
	 * @return the relatedEmployerId
	 */
	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}
	/**
	 * @param relatedEmployerId the relatedEmployerId to set
	 */
	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}
	/**
	 * @return the ssnFlag
	 */
	public Integer getSsnFlag() {
		return ssnFlag;
	}
	/**
	 * @param ssnFlag the ssnFlag to set
	 */
	public void setSsnFlag(Integer ssnFlag) {
		this.ssnFlag = ssnFlag;
	}
	/**
	 * @return the businessType
	 */
	public Integer getBusinessType() {
		return businessType;
	}
	/**
	 * @param businessType the businessType to set
	 */
	public void setBusinessType(Integer businessType) {
		this.businessType = businessType;
	}
	/**
	 * @return the businessDescription
	 */
	public String getBusinessDescription() {
		return businessDescription;
	}
	/**
	 * @param businessDescription the businessDescription to set
	 */
	public void setBusinessDescription(String businessDescription) {
		this.businessDescription = businessDescription;
	}
	/**
	 * @return the ownershipType
	 */
	public Integer getOwnershipType() {
		return ownershipType;
	}
	/**
	 * @param ownershipType the ownershipType to set
	 */
	public void setOwnershipType(Integer ownershipType) {
		this.ownershipType = ownershipType;
	}
	/**
	 * @return the ownershipTypeDesc
	 */
	public String getOwnershipTypeDesc() {
		return ownershipTypeDesc;
	}
	/**
	 * @param ownershipTypeDesc the ownershipTypeDesc to set
	 */
	public void setOwnershipTypeDesc(String ownershipTypeDesc) {
		this.ownershipTypeDesc = ownershipTypeDesc;
	}
	/**
	 * @return the fein
	 */
	public String getFein() {
		return fein;
	}
	/**
	 * @param fein the fein to set
	 */
	public void setFein(String fein) {
		this.fein = fein;
	}
	/**
	 * @return the relatedFein
	 */
	public String getRelatedFein() {
		return relatedFein;
	}
	/**
	 * @param relatedFein the relatedFein to set
	 */
	public void setRelatedFein(String relatedFein) {
		this.relatedFein = relatedFein;
	}
	/**
	 * @return the moduleId
	 */
	public String getModuleId() {
		return moduleId;
	}
	/**
	 * @param moduleId the moduleId to set
	 */
	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}
	/**
	 * @return the formId
	 */
	public String getFormId() {
		return formId;
	}
	/**
	 * @param formId the formId to set
	 */
	public void setFormId(String formId) {
		this.formId = formId;
	}
	/**
	 * @return the remarks
	 */
	public String getRemarks() {
		return remarks;
	}
	/**
	 * @param remarks the remarks to set
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * @return the ciIndicator
	 */
	public Long getciIndicator() {
		return ciIndicator;
	}
	/**
	 * @param ciIndicator the ciIndicator to set
	 */
	public void setciIndicator(Long ciIndicator) {
		this.ciIndicator = ciIndicator;
	}
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}
	/**
	 * @return the createdDate
	 */
	public Date getCreatedDate() {
		return createdDate;
	}
	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	/**
	 * @return the lastUpdatedDate
	 */
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	/**
	 * @param lastUpdatedDate the lastUpdatedDate to set
	 */
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	/**
	 * @return the closeDate
	 */
	public Date getCloseDate() {
		return closeDate;
	}
	/**
	 * @param closeDate the closeDate to set
	 */
	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}
	/**
	 * @return the ediFlag
	 */
	public Boolean getEdiFlag() {
		return ediFlag;
	}
	/**
	 * @param ediFlag the ediFlag to set
	 */
	public void setEdiFlag(Boolean ediFlag) {
		this.ediFlag = ediFlag;
	}
	/**
	 * @return the error
	 */
	public String getError() {
		return error;
	}
	/**
	 * @param error the error to set
	 */
	public void setError(String error) {
		this.error = error;
	}
	/**
	 * @return the success
	 */
	public Boolean getSuccess() {
		return success;
	}
	/**
	 * @param success the success to set
	 */
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	/**
	 * @return the employerIndividual
	 */
	public EmployerIndividual getEmployerIndividual() {
		return employerIndividual;
	}
	/**
	 * @param employerIndividual the employerIndividual to set
	 */
	public void setEmployerIndividual(EmployerIndividual employerIndividual) {
		this.employerIndividual = employerIndividual;
	}
	/**
	 * @return the countyMaster
	 */
	public CountyMaster getCountyMaster() {
		return countyMaster;
	}
	/**
	 * @param countyMaster the countyMaster to set
	 */
	public void setCountyMaster(CountyMaster countyMaster) {
		this.countyMaster = countyMaster;
	}
	/**
	 * @return the zipMaster
	 */
	public ZipMaster getZipMaster() {
		return zipMaster;
	}
	/**
	 * @param zipMaster the zipMaster to set
	 */
	public void setZipMaster(ZipMaster zipMaster) {
		this.zipMaster = zipMaster;
	}
	/**
	 * @return the stateMaster
	 */
	public StateMaster getStateMaster() {
		return stateMaster;
	}
	/**
	 * @param stateMaster the stateMaster to set
	 */
	public void setStateMaster(StateMaster stateMaster) {
		this.stateMaster = stateMaster;
	}
	/**
	 * @return the employerIndividuals
	 */
	public List<EmployerIndividual> getEmployerIndividuals() {
		return employerIndividuals;
	}
	/**
	 * @param employerIndividuals the employerIndividuals to set
	 */
	public void setEmployerIndividuals(List<EmployerIndividual> employerIndividuals) {
		this.employerIndividuals = employerIndividuals;
	}
	/**
	 * @return the countyMasters
	 */
	public List<CountyMaster> getCountyMasters() {
		return countyMasters;
	}
	/**
	 * @param countyMasters the countyMasters to set
	 */
	public void setCountyMasters(List<CountyMaster> countyMasters) {
		this.countyMasters = countyMasters;
	}
	/**
	 * @return the zipMasters
	 */
	public List<ZipMaster> getZipMasters() {
		return zipMasters;
	}
	/**
	 * @param zipMasters the zipMasters to set
	 */
	public void setZipMasters(List<ZipMaster> zipMasters) {
		this.zipMasters = zipMasters;
	}
	/**
	 * @return the stateMasters
	 */
	public List<StateMaster> getStateMasters() {
		return stateMasters;
	}
	/**
	 * @param stateMasters the stateMasters to set
	 */
	public void setStateMasters(List<StateMaster> stateMasters) {
		this.stateMasters = stateMasters;
	}
	/**
	 * @return the employerOwnerMapping
	 */
	public EmployerOwnerMapping getEmployerOwnerMapping() {
		return employerOwnerMapping;
	}
	/**
	 * @param employerOwnerMapping the employerOwnerMapping to set
	 */
	public void setEmployerOwnerMapping(EmployerOwnerMapping employerOwnerMapping) {
		this.employerOwnerMapping = employerOwnerMapping;
	}
	/**
	 * @return the employerLocation
	 */
	public EmployerLocation getEmployerLocation() {
		return employerLocation;
	}
	/**
	 * @param employerLocation the employerLocation to set
	 */
	public void setEmployerLocation(EmployerLocation employerLocation) {
		this.employerLocation = employerLocation;
	}
	/**
	 * @return the employerAddress
	 */
	public EmployerAddress getEmployerAddress() {
		return employerAddress;
	}
	/**
	 * @param employerAddress the employerAddress to set
	 */
	public void setEmployerAddress(EmployerAddress employerAddress) {
		this.employerAddress = employerAddress;
	}
	/**
	 * @return the employerAddressList
	 */
	public List<EmployerAddress> getEmployerAddressList() {
		return employerAddressList;
	}
	/**
	 * @param employerAddressList the employerAddressList to set
	 */
	public void setEmployerAddressList(List<EmployerAddress> employerAddressList) {
		this.employerAddressList = employerAddressList;
	}
	/**
	 * @return the employerLocationList
	 */
	public List<EmployerLocation> getEmployerLocationList() {
		return employerLocationList;
	}
	/**
	 * @param employerLocationList the employerLocationList to set
	 */
	public void setEmployerLocationList(List<EmployerLocation> employerLocationList) {
		this.employerLocationList = employerLocationList;
	}
	/**
	 * @return the employerLocationProgramList
	 */
	public List<EmployerLocationProgram> getEmployerLocationProgramList() {
		return employerLocationProgramList;
	}
	/**
	 * @param employerLocationProgramList the employerLocationProgramList to set
	 */
	public void setEmployerLocationProgramList(List<EmployerLocationProgram> employerLocationProgramList) {
		this.employerLocationProgramList = employerLocationProgramList;
	}
	/**
	 * @return the employerLocationSICCodeList
	 */
	public List<EmployerLocationSICCode> getEmployerLocationSICCodeList() {
		return employerLocationSICCodeList;
	}
	/**
	 * @param employerLocationSICCodeList the employerLocationSICCodeList to set
	 */
	public void setEmployerLocationSICCodeList(List<EmployerLocationSICCode> employerLocationSICCodeList) {
		this.employerLocationSICCodeList = employerLocationSICCodeList;
	}
	/**
	 * @return the employerParentList
	 */
	public List<EmployerMaster> getEmployerParentList() {
		return employerParentList;
	}
	/**
	 * @param employerParentList the employerParentList to set
	 */
	public void setEmployerParentList(List<EmployerMaster> employerParentList) {
		this.employerParentList = employerParentList;
	}
	/**
	 * @return the relatedEmployerList
	 */
	public List<EmployerMaster> getRelatedEmployerList() {
		return relatedEmployerList;
	}
	/**
	 * @param relatedEmployerList the relatedEmployerList to set
	 */
	public void setRelatedEmployerList(List<EmployerMaster> relatedEmployerList) {
		this.relatedEmployerList = relatedEmployerList;
	}
	/**
	 * @return the employerLocationProgram
	 */
	public EmployerLocationProgram getEmployerLocationProgram() {
		return employerLocationProgram;
	}
	/**
	 * @param employerLocationProgram the employerLocationProgram to set
	 */
	public void setEmployerLocationProgram(EmployerLocationProgram employerLocationProgram) {
		this.employerLocationProgram = employerLocationProgram;
	}
	/**
	 * @return the employerLocationSICCode
	 */
	public EmployerLocationSICCode getEmployerLocationSICCode() {
		return employerLocationSICCode;
	}
	/**
	 * @param employerLocationSICCode the employerLocationSICCode to set
	 */
	public void setEmployerLocationSICCode(EmployerLocationSICCode employerLocationSICCode) {
		this.employerLocationSICCode = employerLocationSICCode;
	}
	/**
	 * @return the selfInsuredEmployerH
	 */
	public SelfInsuredEmployerH getSelfInsuredEmployerH() {
		return selfInsuredEmployerH;
	}
	/**
	 * @param selfInsuredEmployerH the selfInsuredEmployerH to set
	 */
	public void setSelfInsuredEmployerH(SelfInsuredEmployerH selfInsuredEmployerH) {
		this.selfInsuredEmployerH = selfInsuredEmployerH;
	}
	/**
	 * @return the selfInsuredEmployerD
	 */
	public SelfInsuredEmployerD getSelfInsuredEmployerD() {
		return selfInsuredEmployerD;
	}
	/**
	 * @param selfInsuredEmployerD the selfInsuredEmployerD to set
	 */
	public void setSelfInsuredEmployerD(SelfInsuredEmployerD selfInsuredEmployerD) {
		this.selfInsuredEmployerD = selfInsuredEmployerD;
	}
	/**
	 * @return the sicCategoriesMaster
	 */
	public SICCategoriesMaster getSicCategoriesMaster() {
		return sicCategoriesMaster;
	}
	/**
	 * @param sicCategoriesMaster the sicCategoriesMaster to set
	 */
	public void setSicCategoriesMaster(SICCategoriesMaster sicCategoriesMaster) {
		this.sicCategoriesMaster = sicCategoriesMaster;
	}
	/**
	 * @return the sicCodesMaster
	 */
	public SICCodesMaster getSicCodesMaster() {
		return sicCodesMaster;
	}
	/**
	 * @param sicCodesMaster the sicCodesMaster to set
	 */
	public void setSicCodesMaster(SICCodesMaster sicCodesMaster) {
		this.sicCodesMaster = sicCodesMaster;
	}
	/**
	 * @return the sicCategoriesMasterList
	 */
	public List<SICCategoriesMaster> getSicCategoriesMasterList() {
		return sicCategoriesMasterList;
	}
	/**
	 * @param sicCategoriesMasterList the sicCategoriesMasterList to set
	 */
	public void setSicCategoriesMasterList(List<SICCategoriesMaster> sicCategoriesMasterList) {
		this.sicCategoriesMasterList = sicCategoriesMasterList;
	}
	/**
	 * @return the sicCodesMasterList
	 */
	public List<SICCodesMaster> getSicCodesMasterList() {
		return sicCodesMasterList;
	}
	/**
	 * @param sicCodesMasterList the sicCodesMasterList to set
	 */
	public void setSicCodesMasterList(List<SICCodesMaster> sicCodesMasterList) {
		this.sicCodesMasterList = sicCodesMasterList;
	}
	/**
	 * @return the moduleMaster
	 */
	public ModuleMaster getModuleMaster() {
		return moduleMaster;
	}
	/**
	 * @param moduleMaster the moduleMaster to set
	 */
	public void setModuleMaster(ModuleMaster moduleMaster) {
		this.moduleMaster = moduleMaster;
	}
	/**
	 * @return the moduleMasterList
	 */
	public List<ModuleMaster> getModuleMasterList() {
		return moduleMasterList;
	}
	/**
	 * @param moduleMasterList the moduleMasterList to set
	 */
	public void setModuleMasterList(List<ModuleMaster> moduleMasterList) {
		this.moduleMasterList = moduleMasterList;
	}
	/**
	 * @return the relatedEmployerAddress
	 */
	public String getRelatedEmployerAddress() {
		return relatedEmployerAddress;
	}
	/**
	 * @param relatedEmployerAddress the relatedEmployerAddress to set
	 */
	public void setRelatedEmployerAddress(String relatedEmployerAddress) {
		this.relatedEmployerAddress = relatedEmployerAddress;
	}
	/**
	 * @return the ownerFlag
	 */
	public Boolean getOwnerFlag() {
		return ownerFlag;
	}
	/**
	 * @param ownerFlag the ownerFlag to set
	 */
	public void setOwnerFlag(Boolean ownerFlag) {
		this.ownerFlag = ownerFlag;
	}
	/**
	 * @return the parentFlag
	 */
	public Boolean getParentFlag() {
		return parentFlag;
	}
	/**
	 * @param parentFlag the parentFlag to set
	 */
	public void setParentFlag(Boolean parentFlag) {
		this.parentFlag = parentFlag;
	}
	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}
	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "EmployerMaster [employerId=" + employerId + ", employerName=" + employerName + ", relatedEmployerId="
				+ relatedEmployerId + ", ssnFlag=" + ssnFlag + ", businessType=" + businessType
				+ ", businessDescription=" + businessDescription + ", ownershipType=" + ownershipType
				+ ", ownershipTypeDesc=" + ownershipTypeDesc + ", fein=" + fein + ", relatedFein=" + relatedFein
				+ ", moduleId=" + moduleId + ", formId=" + formId + ", remarks=" + remarks + ", userId=" + userId
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", closeDate=" + closeDate + ", ediFlag=" + ediFlag + ", error=" + error
				+ ", success=" + success + ", employerIndividual=" + employerIndividual + ", countyMaster="
				+ countyMaster + ", zipMaster=" + zipMaster + ", stateMaster=" + stateMaster + ", employerIndividuals="
				+ employerIndividuals + ", countyMasters=" + countyMasters + ", zipMasters=" + zipMasters
				+ ", stateMasters=" + stateMasters + ", employerOwnerMapping=" + employerOwnerMapping
				+ ", employerLocation=" + employerLocation + ", employerAddress=" + employerAddress
				+ ", employerAddressList=" + employerAddressList + ", employerLocationList=" + employerLocationList
				+ ", employerLocationProgramList=" + employerLocationProgramList + ", employerLocationSICCodeList="
				+ employerLocationSICCodeList + ", employerParentList=" + employerParentList + ", relatedEmployerList="
				+ relatedEmployerList + ", employerLocationProgram=" + employerLocationProgram
				+ ", employerLocationSICCode=" + employerLocationSICCode + ", selfInsuredEmployerH="
				+ selfInsuredEmployerH + ", selfInsuredEmployerD=" + selfInsuredEmployerD + ", sicCategoriesMaster="
				+ sicCategoriesMaster + ", sicCodesMaster=" + sicCodesMaster + ", sicCategoriesMasterList="
				+ sicCategoriesMasterList + ", sicCodesMasterList=" + sicCodesMasterList + ", moduleMaster="
				+ moduleMaster + ", moduleMasterList=" + moduleMasterList + ", relatedEmployerAddress="
				+ relatedEmployerAddress + ", ownerFlag=" + ownerFlag + ", parentFlag=" + parentFlag + ", action="
				+ action + "]";
	}




	
	
}
