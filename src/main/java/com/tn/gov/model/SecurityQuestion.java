package com.tn.gov.model;

import java.io.Serializable;

public class SecurityQuestion implements Serializable {

	private static final long serialVersionUID = 4326967179123412655L;
	private Long questionId;
	private String text;

	public Long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	@Override
	public String toString() {
		return "SecurityQuestion [questionId=" + questionId + ", text=" + text + "]";
	}

}
