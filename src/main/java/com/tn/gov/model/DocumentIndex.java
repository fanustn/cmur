package com.tn.gov.model;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Date;

public class DocumentIndex  implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String docId;
	private Integer docIdInt;

	private String docHash;
	private Integer stateFileNumberId;
	private String stateFileNumberValue;
	private Integer stateFileYearId;
	private String stateFileYearValue;
	private Integer docketNumberId;
	private String docketNumberValue;
	private Integer formTypeId;
	private String formTypeValue;
	private Integer wcTypeId;
	private String wcTypeValue;
	private Integer wcSubTypeId;
	private String wcSubTypeValue;
	private Integer dateOfInjuryId;
	private String dateOfInjuryValue;
	private Integer rfaId;
	private String rfaValue;
	private Integer disassociateId;
	private String disassociateValue;
	private String deletePages;
	private Integer ssnId;
	private String ssnValue;
	private Integer userNameId;
	private String userNameValue;
	private Integer receiveDateId;
	private String receivedDateValue;
	private Date receivedDateValueDT;
	private Date dateOfInjuryValueDT;
	private Boolean isSelected = false;
	
	private String selectedFormType;
	private String selectedWCType;
	
	private String error = "";
	
	
	
	public Integer getDocIdInt() {
		return docIdInt;
	}
	public void setDocIdInt(Integer docIdInt) {
		this.docIdInt = docIdInt;
	}
	public Date getDateOfInjuryValueDT() {
		return dateOfInjuryValueDT;
	}
	public void setDateOfInjuryValueDT(Date dateOfInjuryValueDT) {
		this.dateOfInjuryValueDT = dateOfInjuryValueDT;
	}
	public Date getReceivedDateValueDT() {
		return receivedDateValueDT;
	}
	public void setReceivedDateValueDT(Date receivedDateValueDT) {
		this.receivedDateValueDT = receivedDateValueDT;
	}
	public String getSelectedFormType() {
		return selectedFormType;
	}
	public void setSelectedFormType(String selectedFormType) {
		this.selectedFormType = selectedFormType;
	}
	public String getSelectedWCType() {
		return selectedWCType;
	}
	public void setSelectedWCType(String selectedWCType) {
		this.selectedWCType = selectedWCType;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public Integer getUserNameId() {
		return userNameId;
	}
	public void setUserNameId(Integer userNameId) {
		this.userNameId = userNameId;
	}
	public String getUserNameValue() {
		return userNameValue;
	}
	public void setUserNameValue(String userNameValue) {
		this.userNameValue = userNameValue;
	}
	public Integer getReceiveDateId() {
		return receiveDateId;
	}
	public void setReceiveDateId(Integer receiveDateId) {
		this.receiveDateId = receiveDateId;
	}
	public String getReceivedDateValue() {
		return receivedDateValue;
	}
	public void setReceivedDateValue(String receivedDateValue) {
		this.receivedDateValue = receivedDateValue;
	}
	public Boolean getIsSelected() {
		return isSelected;
	}
	public void setIsSelected(Boolean isSelected) {
		this.isSelected = isSelected;
	}
	public String getDeletePages() {
		return deletePages;
	}
	public void setDeletePages(String deletePages) {
		this.deletePages = deletePages;
	}
	public Integer getDisassociateId() {
		return disassociateId;
	}
	public void setDisassociateId(Integer disassociateId) {
		this.disassociateId = disassociateId;
	}
	public String getDisassociateValue() {
		return disassociateValue;
	}
	public void setDisassociateValue(String disassociateValue) {
		this.disassociateValue = disassociateValue;
	}
	public String getDocId() {
		return docId;
	}
	public void setDocId(String docId) {
		this.docId = docId;
	}
	public String getDocHash() {
		return docHash;
	}
	public void setDocHash(String docHash) {
		this.docHash = docHash;
	}
	public Integer getStateFileNumberId() {
		return stateFileNumberId;
	}
	public void setStateFileNumberId(Integer stateFileNumberId) {
		this.stateFileNumberId = stateFileNumberId;
	}
	public String getStateFileNumberValue() {
		return stateFileNumberValue;
	}
	public void setStateFileNumberValue(String stateFileNumberValue) {
		this.stateFileNumberValue = stateFileNumberValue;
	}
	public Integer getStateFileYearId() {
		return stateFileYearId;
	}
	public void setStateFileYearId(Integer stateFileYearId) {
		this.stateFileYearId = stateFileYearId;
	}
	public String getStateFileYearValue() {
		return stateFileYearValue;
	}
	public void setStateFileYearValue(String stateFileYearValue) {
		this.stateFileYearValue = stateFileYearValue;
	}
	public Integer getDocketNumberId() {
		return docketNumberId;
	}
	public void setDocketNumberId(Integer docketNumberId) {
		this.docketNumberId = docketNumberId;
	}
	public String getDocketNumberValue() {
		return docketNumberValue;
	}
	public void setDocketNumberValue(String docketNumberValue) {
		this.docketNumberValue = docketNumberValue;
	}
	public Integer getFormTypeId() {
		return formTypeId;
	}
	public void setFormTypeId(Integer formTypeId) {
		this.formTypeId = formTypeId;
	}
	public String getFormTypeValue() {
		return formTypeValue;
	}
	public void setFormTypeValue(String formTypeValue) {
		this.formTypeValue = formTypeValue;
	}
	
	public Integer getDateOfInjuryId() {
		return dateOfInjuryId;
	}
	public void setDateOfInjuryId(Integer dateOfInjuryId) {
		this.dateOfInjuryId = dateOfInjuryId;
	}
	
	public String getDateOfInjuryValue() {
		return dateOfInjuryValue;
	}
	public void setDateOfInjuryValue(String dateOfInjuryValue) {
		this.dateOfInjuryValue = dateOfInjuryValue;
	}
	public Integer getRfaId() {
		return rfaId;
	}
	public void setRfaId(Integer rfaId) {
		this.rfaId = rfaId;
	}
	public String getRfaValue() {
		return rfaValue;
	}
	public void setRfaValue(String rfaValue) {
		this.rfaValue = rfaValue;
	}
	public Integer getWcTypeId() {
		return wcTypeId;
	}
	public void setWcTypeId(Integer wcTypeId) {
		this.wcTypeId = wcTypeId;
	}
	public String getWcTypeValue() {
		return wcTypeValue;
	}
	public void setWcTypeValue(String wcTypeValue) {
		this.wcTypeValue = wcTypeValue;
	}
	public Integer getWcSubTypeId() {
		return wcSubTypeId;
	}
	public void setWcSubTypeId(Integer wcSubTypeId) {
		this.wcSubTypeId = wcSubTypeId;
	}
	public String getWcSubTypeValue() {
		return wcSubTypeValue;
	}
	public void setWcSubTypeValue(String wcSubTypeValue) {
		this.wcSubTypeValue = wcSubTypeValue;
	}
	public Integer getSsnId() {
		return ssnId;
	}
	public void setSsnId(Integer ssnId) {
		this.ssnId = ssnId;
	}
	public String getSsnValue() {
		return ssnValue;
	}
	public void setSsnValue(String ssnValue) {
		this.ssnValue = ssnValue;
	}
	@Override
	public String toString() {
		return "DocumentIndex [docId=" + docId + ", docHash=" + docHash
				+ ", stateFileNumberId=" + stateFileNumberId
				+ ", stateFileNumberValue=" + stateFileNumberValue
				+ ", stateFileYearId=" + stateFileYearId
				+ ", stateFileYearValue=" + stateFileYearValue
				+ ", docketNumberId=" + docketNumberId + ", docketNumberValue="
				+ docketNumberValue + ", formTypeId=" + formTypeId
				+ ", formTypeValue=" + formTypeValue + ", wcTypeId=" + wcTypeId
				+ ", wcTypeValue=" + wcTypeValue + ", wcSubTypeId="
				+ wcSubTypeId + ", wcSubTypeValue=" + wcSubTypeValue
				+ ", dateOfInjuryId=" + dateOfInjuryId + ", dateOfInjuryValue="
				+ dateOfInjuryValue + ", rfaId=" + rfaId + ", rfaValue="
				+ rfaValue + ", ssnId=" + ssnId + ", ssnValue=" + ssnValue
				+ "]";
	}
	
	
	
	
	public static Comparator<DocumentIndex> ReceivedDateComparator = new Comparator<DocumentIndex> () {
		public int compare(DocumentIndex d1, DocumentIndex d2) {
			
			Date receivedDate1 = d1.getReceivedDateValueDT();
			Date receivedDate2 = d2.getReceivedDateValueDT();
			if(receivedDate1==null && receivedDate2 == null){
				return 0;
			} 
			if(receivedDate1==null){
				return 1;
			}
			if(receivedDate2 == null){
				return -1;
			}
			return receivedDate2.compareTo(receivedDate1);
			
		}
	};
	
	

}
