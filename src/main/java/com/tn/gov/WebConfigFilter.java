package com.tn.gov;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import com.tn.gov.model.User;
import com.tn.gov.util.JwtUtil;
import io.jsonwebtoken.ExpiredJwtException;

//@WebFilter("/*")

public class WebConfigFilter implements Filter {
	private static final Logger log = LogManager.getLogger(WebConfigFilter.class);

	@Autowired
	private JwtUtil jwtUtil;

	@Override
	public void destroy() {
		// TODO Auto-generated method stub

	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest httpServletRequest = (HttpServletRequest) request;
		jwtUtil = new JwtUtil();
		String authorizationHeader = httpServletRequest.getHeader("Cookie");

		Cookie cookies[] = httpServletRequest.getCookies();
		String tokenValue = "";
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if ("token".equals(cookie.getName())) {
					tokenValue = cookie.getValue();
				}
			}
		}

		if (httpServletRequest.getRequestURI().contains(".css") || httpServletRequest.getRequestURI().contains(".js")
				|| httpServletRequest.getRequestURI().contains(".html")
				|| httpServletRequest.getRequestURI().contains(".map")
				|| httpServletRequest.getRequestURI().contains(".woff2")
				|| httpServletRequest.getRequestURI().contains("authenticate")
				|| httpServletRequest.getRequestURI().contains("getEnvironment") 
				|| httpServletRequest.getRequestURI().contains("bannerAlertDetails")
				|| httpServletRequest.getRequestURI().contains("forgot")
				|| httpServletRequest.getRequestURI().contains("questions")
				|| httpServletRequest.getRequestURI().contains("userRegister")
				|| httpServletRequest.getRequestURI().matches("/(.*)/extUser/(.*)")
				|| httpServletRequest.getRequestURI().contains("claims/getStates")
				|| httpServletRequest.getRequestURI().contains("claims/getCounties")
				
				) {
			chain.doFilter(request, response);
		} else {
			String username = null;
			tokenValue = tokenValue.replace("%22", "");
			User userDetails = null;


//			Swetha -  test for null and remove the null check if(tokenValue != null && !tokenValue.isEmpty())  
				if (!tokenValue.isEmpty()){
				userDetails = new User();
				try {
					username = jwtUtil.extractUsername(tokenValue);
					userDetails.setUserId(username);
					if (jwtUtil.validateToken(tokenValue, userDetails)) {
						chain.doFilter(request, response);
					} else {
						((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED);
					}
				} catch (ExpiredJwtException e) {
					
					log.error("token expired, please relogin");
					((HttpServletResponse) response).sendRedirect("/TNComp/logout");

				}
			} else {
				if (httpServletRequest.getRequestURI().equals("/TNComp/")) {
					chain.doFilter(request, response);
				} else {
					// ((HttpServletResponse)response).sendRedirect("/TNComp/#/login");
					((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED);
				}
			}
		}
	}

	@Override
	public void init(FilterConfig arg0) throws ServletException {
		// TODO Auto-generated method stub

	}

}
