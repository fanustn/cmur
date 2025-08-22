package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name="MessagesMasterEntity")
@Table(name="TNC_GET_MESSAGES")
public class MessagesMasterEntity  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "MSG_CDE")
	private Integer messageCode;
	@Column(name = "MSG_TYP")
	private Integer messageType;
	@Column(name = "MSG_TXT")
	private String messageText;
	
	public Integer getMessageCode() {
		return messageCode;
	}
	public void setMessageCode(Integer messageCode) {
		this.messageCode = messageCode;
	}
	public Integer getMessageType() {
		return messageType;
	}
	public void setMessageType(Integer messageType) {
		this.messageType = messageType;
	}
	public String getMessageText() {
		return messageText;
	}
	public void setMessageText(String messageText) {
		this.messageText = messageText;
	}
	@Override
	public String toString() {
		return "MessagesMasterEntity [messageCode=" + messageCode + ", messageType=" + messageType + ", messageText="
				+ messageText + "]";
	}
	
	/*@Column(name = "USERID", length = 10,updatable=false)
	private String userId;

	@Temporal(TemporalType.DATE)
    @Column(name = "DTE_CRTE", nullable = false, updatable=false)
    private Date createdDate;

	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "DTE_LAST_UPDT", nullable = false)
    private Date lastUpdatedDate;
*/
		 

	

}
