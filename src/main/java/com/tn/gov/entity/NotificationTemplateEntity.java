package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name = "NotificationTemplateEntity")
@Table(name = "TNC_NOTE_TMPLT_MSTR")
public class NotificationTemplateEntity extends AbstractDateEntity implements Serializable {

	/**
	 * 
	 */
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="NOTE_TMPLT_MSTR_SEQ")
	@SequenceGenerator(name="NOTE_TMPLT_MSTR_SEQ", sequenceName="NOTE_TMPLT_MSTR_SEQ", allocationSize=1)
	@Column(name = "NOTE_TMPLT_ID")
	private Long noteTemplateId;
	@Column(name = "NOTE_TMPLT_NME")
	private String noteTemplateName;
	@Column(name = "NOTE_TMPLT_HDR")
	private String header;
	@Column(name = "NOTE_TMPLT_CNTNT")
	private String content;
	@Column(name = "NOTE_TMPLT_FOOTER")
	private String footer;
	@Column(name = "NOTE_TMPLT_TYP")
	private String noteTemplateType;
	@Column(name = "NOTE_TMPLT_SUBJ")
	private String subject;
	
	
	
	
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getNoteTemplateType() {
		return noteTemplateType;
	}
	public void setNoteTemplateType(String noteTemplateType) {
		this.noteTemplateType = noteTemplateType;
	}
	public Long getNoteTemplateId() {
		return noteTemplateId;
	}
	public void setNoteTemplateId(Long noteTemplateId) {
		this.noteTemplateId = noteTemplateId;
	}
	public String getNoteTemplateName() {
		return noteTemplateName;
	}
	public void setNoteTemplateName(String noteTemplateName) {
		this.noteTemplateName = noteTemplateName;
	}
	public String getHeader() {
		return header;
	}
	public void setHeader(String header) {
		this.header = header;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getFooter() {
		return footer;
	}
	public void setFooter(String footer) {
		this.footer = footer;
	}
	
	
	
	
}
