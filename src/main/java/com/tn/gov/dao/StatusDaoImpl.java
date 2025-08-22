package com.tn.gov.dao;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.entity.StatusEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;


@Repository("statusDao")
@Transactional
public class StatusDaoImpl extends CustomHibernateDaoSupport implements StatusDao {

	private static final Logger log = LogManager.getLogger(StatusDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	
	@Override
	@SuppressWarnings("unchecked")
	public List<StatusEntity> getStatusList() throws ApplicationException {
		Session newSession = getSession();
		List<StatusEntity> list = new ArrayList<StatusEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from StatusEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("StatusDaoImpl::getStatusList => Unable to fetch CourtStatus ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.courtStatus.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	

}
