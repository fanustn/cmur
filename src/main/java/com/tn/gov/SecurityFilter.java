package com.tn.gov;


import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.util.WebUtils;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SecurityFilter implements Filter {
	private static ObjectMapper mapper = new ObjectMapper();
	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest request = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest();
		Cookie userCookie = WebUtils.getCookie(request, "globals");
		LoginUser user = null;
		try {
			
			if(null != userCookie) {
			 user = mapper.readValue(URLDecoder.decode(userCookie.getValue(), StandardCharsets.UTF_8.name()), LoginUser.class);
			System.out.println(URLDecoder.decode(userCookie.getValue(), StandardCharsets.UTF_8.name()));
		
			}
			
		} catch (Exception e) {
		e.printStackTrace();
		}
	System.out.println(request.getRequestURI());
		
		
		if(null != user 
				        || request.getRequestURI().indexOf("/authenticate") > -1 
				        || request.getRequestURI().indexOf(".html") > -1 
				        || request.getRequestURI().equalsIgnoreCase("/TNComp/") ) {
			
		chain.doFilter(req, res); 
		}
		else {
			((HttpServletResponse)res).sendRedirect("/TNComp/#/login");
		}
		
	}

	@Override
	public void init(FilterConfig arg0) throws ServletException {
		// TODO Auto-generated method stub
		
	}

}
