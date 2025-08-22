package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity(name="StatusDescriptionMasterEntity")
@Table(name="TNC_GET_STATUS_DESC")
public class StatusDescriptionMasterEntity  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "STA_ID")
	private int statusId;
	@Column(name = "TBL_NME")
	private String tableName;
	@Column(name = "COL_NME")
	private String columnName;
	@Column(name = "VAL")
	private Integer value;
	@Column(name = "STA_DESC")
	private String statusDescription;
	@Column(name = "VAL_CHAR")
	private String valueCharacter;
	
	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;

	@Temporal(TemporalType.DATE)
    @Column(name = "DTE_CRTE", nullable = false, updatable=false)
    private Date createdDate;

	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "DTE_LAST_UPDT", nullable = false)
    private Date lastUpdatedDate;

		 
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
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
	@Override
	public String toString() {
		return "StatusDescriptionMasterEntity [statusId=" + statusId + ", tableName=" + tableName + ", columnName="
				+ columnName + ", value=" + value + ", statusDescription=" + statusDescription + ", valueCharacter="
				+ valueCharacter + "]";
	}

	

}
