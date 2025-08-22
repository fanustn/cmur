package com.tn.gov.entity;

import java.io.Serializable;
import java.sql.Blob;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "NotificationTransactionEntity")
@Table(name = "TNC_NOTE_TRAN_MSTR")
public class NotificationTransactionEntity extends AbstractDateEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="NOTE_TRAN_SEQ")
	@SequenceGenerator(name="NOTE_TRAN_SEQ", sequenceName="NOTE_TRAN_SEQ", allocationSize=1)
	@Column(name = "NOTE_TRAN_ID")
	private Long noteTranId;
	
	@Column(name = "CLM_ID")
	private Long claimId;
	
	@Column(name = "TRAN_ID")
	private Long tranId;
	
	@Column(name = "TRAN_MDUL")
	private String transModule;
	
	@Column(name = "NOTE_TRAN_SEND")
	@Lob
	private byte[] noteTranSend;

	public Long getNoteTranId() {
		return noteTranId;
	}

	public void setNoteTranId(Long noteTranId) {
		this.noteTranId = noteTranId;
	}

	

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public Long getTranId() {
		return tranId;
	}

	public void setTranId(Long tranId) {
		this.tranId = tranId;
	}

	public String getTransModule() {
		return transModule;
	}

	public void setTransModule(String transModule) {
		this.transModule = transModule;
	}

	public byte[] getNoteTranSend() {
		return noteTranSend;
	}

	public void setNoteTranSend(byte[] noteTranSend) {
		this.noteTranSend = noteTranSend;
	}

	




	
	
	

}
