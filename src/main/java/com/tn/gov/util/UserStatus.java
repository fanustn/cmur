package com.tn.gov.util;

public class UserStatus {
	public static String getStatus(String code) {
	    switch(code) {
	        case "A":
	            return "Active";
	        case "I":
	            return "InActive";
	        case "L":
	        	return "Locked";
	        case "C":
	            return "Closed";
	        default:
	            return "";
	    }
	}
}
