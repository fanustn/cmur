package com.tn.gov.model;

import java.io.Serializable;

import javax.persistence.Transient;

public class StatusDescriptionMaster  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int statusId;
	
	private String tableName;
	
	private String columnName;
	
	private Integer value;
	
	private String statusDescription;
	
	private String valueCharacter;
	
	public int getStatusId() {
		return statusId;
	}
	public void setStatusId(int statusId) {
		this.statusId = statusId;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getColumnName() {
		return columnName;
	}
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}
	
	public Integer getValue() {
		return value;
	}
	public void setValue(Integer value) {
		this.value = value;
	}
	public String getStatusDescription() {
		return statusDescription;
	}
	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}
	public String getValueCharacter() {
		return valueCharacter;
	}
	public void setValueCharacter(String valueCharacter) {
		this.valueCharacter = valueCharacter;
	}
	
	/*public String getColumnNameValue() {
		return columnNameValue;
	}
	public void setColumnNameValue(String columnNameValue) {
		this.columnNameValue = columnNameValue;
	}*/
	
	@Override
	public String toString() {
		return "StatusDescriptionMaster [statusId=" + statusId + ", tableName=" + tableName + ", columnName="
				+ columnName + ", value=" + value + ", statusDescription=" + statusDescription + ", valueCharacter="
				+ valueCharacter + "]";
	}
	
	/*@Override
	public String toString() {
		return "StatusDescriptionMaster [statusId=" + statusId + ", tableName=" + tableName + ", columnName="
				+ columnName + ", value=" + value + ", statusDescription=" + statusDescription + ", valueCharacter="
				+ valueCharacter + ", columnNameValue=" + columnNameValue + "]";
	}*/

	

}
