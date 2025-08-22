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
import com.tn.gov.entity.OmbudsmanEntity;
import com.tn.gov.entity.SIFAttorneyEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("sifAttorneyDao")
@Transactional
public class SIFAttorneyDaoImpl extends CustomHibernateDaoSupport implements SIFAttorneyDao {

	
	private static final Logger log = LogManager.getLogger(CourtDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	
	@Override
	@SuppressWarnings("unchecked")
	public List<SIFAttorneyEntity> getSIFAttorneyList() throws ApplicationException {
		Session newSession = getSession();
		List<SIFAttorneyEntity> list = new ArrayList<SIFAttorneyEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from SIFAttorneyEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("SIFAttorneyDaoImpl::getSIFAttorneyList => Unable to fetch SIF Attorneys ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.sifattorney.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<OmbudsmanEntity> getOmbudsmanList() throws ApplicationException {
		Session newSession = getSession();
		List<OmbudsmanEntity> list = new ArrayList<OmbudsmanEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from OmbudsmanEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("OmbudsmanDaoImpl::getOmbudsmanList => Unable to fetch Ombudsman List ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.ombudsman.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}

}
