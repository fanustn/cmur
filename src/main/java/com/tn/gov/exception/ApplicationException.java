package com.tn.gov.exception;

public class ApplicationException extends Exception {
	private static final long serialVersionUID = 1676714025124085025L;

	public ApplicationException(String message) {
        super(message);
    }
    
    public ApplicationException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
