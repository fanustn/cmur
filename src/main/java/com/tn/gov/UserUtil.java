package com.tn.gov;

//import java.io.IOException;
//import java.net.URLDecoder;
//import java.nio.charset.StandardCharsets;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.WebUtils;

//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.tn.gov.util.JwtUtil;

public class UserUtil {

//	private static ObjectMapper mapper = new ObjectMapper();
	
	/*@Autowired
	private static JwtUtil jwtUtil;*/
	
	public static String getUserName() {
		LoginUser user = getUser();
		if(user != null) {
			return user.getCurrentUser().getName();
		}
		return "";
	}
	
	public static String getUserId() {
		LoginUser user = getUser();
		if(user != null) {
			return user.getCurrentUser().getUserId();
		}
		return "";
	}
	
	/*private static LoginUser getUser() {
		String tokenValue = "";
		String username = "";
		JwtUtil jwtUtil = new JwtUtil();
		LoginUser user = new LoginUser();
		CurrentUser currentUser = new CurrentUser();
		try {
			HttpServletRequest request = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest();
			Cookie userCookie = WebUtils.getCookie(request, "token");
			tokenValue = userCookie.getValue();
			username = jwtUtil.extractUsername(tokenValue);
			
			currentUser.setUserId(username);
			user.setCurrentUser(currentUser);
			
//			LoginUser user = mapper.readValue(URLDecoder.decode(userCookie.getValue(), StandardCharsets.UTF_8.name()), LoginUser.class);
			return user;
		} catch (Exception e) {
			return null;
		}
		}
		*/
	
	private static LoginUser getUser() {
		HttpServletRequest request = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest();
		Cookie userCookie = WebUtils.getCookie(request, "userId");
		LoginUser user = new LoginUser(); 
		CurrentUser currentUser = new CurrentUser();
		try {
			if(null != userCookie) {
				currentUser.setUserId(userCookie.getValue().replace("%22", ""));
			 user.setCurrentUser(currentUser); 
			}
			/*if(user== null) {
				user = mapper.readValue(URLDecoder.decode(request.getHeader("userId"), StandardCharsets.UTF_8.name()), LoginUser.class);
			}*/
			return user;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
}