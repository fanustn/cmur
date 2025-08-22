package com.tn.gov;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import org.springframework.web.util.WebUtils;

@Component
public class UserInterceptor extends HandlerInterceptorAdapter {
	@Override
	public boolean preHandle(HttpServletRequest request,
	  HttpServletResponse response, Object object) throws Exception {
		Cookie userCookie = WebUtils.getCookie(request, "globals");
		if(userCookie != null) {
			String userVal = userCookie.getValue();
		}
		
		return true;
	}
	
	@Override
	public void postHandle(
	  HttpServletRequest req, 
	  HttpServletResponse res,
	  Object o, 
	  ModelAndView model) throws Exception {
		
	}
}