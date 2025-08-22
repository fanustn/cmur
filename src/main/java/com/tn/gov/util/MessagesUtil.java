package com.tn.gov.util;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

@Component
public class MessagesUtil {
	@Autowired
	private MessageSource messageSource;
	
	public  String message (String keyName) {
		String messageValue = messageSource.getMessage(keyName, null, keyName, Locale.US);
		return messageValue;
	}
	
	public  String formattedMessage (String keyName, String ... args) {
		String messageValue = messageSource.getMessage(keyName, args, keyName, Locale.US);
		return messageValue;
	}
}
