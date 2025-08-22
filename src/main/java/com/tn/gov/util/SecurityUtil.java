package com.tn.gov.util;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.security.crypto.codec.Base64; 
import java.nio.charset.StandardCharsets;
import com.tn.gov.dao.ClaimsDaoImpl;


public class SecurityUtil {	
	private static final String ALGORITHM="MD5";
	private static final String CHARSET="UTF-16";
	private static final Logger log = LogManager.getLogger(ClaimsDaoImpl.class);
	
	public static String base64Encode(String token) {
		byte[] encodedBytes = Base64.encode(token.getBytes());
		return new String(encodedBytes);
	}


	public static String base64Decode(String token) {
	    byte[] decodedBytes = Base64.decode(token.getBytes());
	    return new String(decodedBytes);
	}

	public static String encrypt(String plainText)	throws Exception {
		MessageDigest msgDigest = null;
		String hashValue = null;
		try {
			msgDigest = MessageDigest.getInstance(ALGORITHM);
			msgDigest.update(plainText.getBytes(CHARSET));
			byte rawByte[] = msgDigest.digest();
			byte[] encodedBytes = Base64.encode(rawByte);
			hashValue = new String(encodedBytes);
		} catch (NoSuchAlgorithmException e) {
			log.error("No Such Algorithm Exists");
		} catch (UnsupportedEncodingException ue) {
			log.error("The Encoding is not Supported");
		}
		return hashValue;
	}
}