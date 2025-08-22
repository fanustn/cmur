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
import com.tn.gov.entity.PetitionEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("petitionDao")
@Transactional
public class PetitionDaoImpl extends CustomHibernateDaoSupport implements PetitionDao {

	private static final Logger log = LogManager.getLogger(PetitionDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	
	@Override
	@SuppressWarnings("unchecked")
	public List<PetitionEntity> getPetitionList() throws ApplicationException {
		Session newSession = getSession();
		List<PetitionEntity> list = new ArrayList<PetitionEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from PetitionEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("PetitionDaoImpl::getPetitionList => Unable to fetch Petitions ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.petition.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}


}
