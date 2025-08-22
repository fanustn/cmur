package com.tn.gov.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;

public class CustomHibernateDaoSupport {    
	@Autowired
	SessionFactory sessionFactory;
	
	@Autowired
	SessionFactory wcsSessionFactory;
	
    public Session getSession()
    {
    	return sessionFactory.openSession();
    }
    
    public Session getWCSSession()
    {
        return wcsSessionFactory.openSession();
    }
    
    public void closeSession(Session session) {
    	if (session != null && session.isOpen()) {
			session.flush();
    		session.close();
		}
    	if (session != null && session.isOpen()) {
			session.disconnect();
    		
		}
    }
  
}
