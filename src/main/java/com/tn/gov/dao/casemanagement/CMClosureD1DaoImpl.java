package com.tn.gov.dao.casemanagement;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tn.gov.entity.cm.CmClosureD1Entity;
//import com.tn.gov.entity.cm.CmClosureD4Entity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("cmClosureD1Dao")


public class CMClosureD1DaoImpl extends CustomHibernateDaoSupport implements CMClosureD1Dao {
	private static final Logger log = LogManager.getLogger(CMClosureD1DaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	@Override
	public CmClosureD1Entity createOrUpdateClosureDignosis(CmClosureD1Entity cmClosureD1Entity)
			throws ApplicationException {

		Session newSession = null;
		Date newDate = new Date();
		List<CmClosureD1Entity> cmCloseHeaderUpdateList = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			if (cmClosureD1Entity.getAction().equalsIgnoreCase("New")) {

				cmClosureD1Entity.setCmClosureId(cmClosureD1Entity.getCmClosureId());
				cmClosureD1Entity.setDateCreated(cmClosureD1Entity.getDateCreated());
				cmClosureD1Entity.setLastUpdatedDate(newDate);
				newSession.save(cmClosureD1Entity);
			} else if (cmClosureD1Entity.getAction().equalsIgnoreCase("EDIT")) {
				cmCloseHeaderUpdateList = (List<CmClosureD1Entity>) newSession.createCriteria(CmClosureD1Entity.class).add(Restrictions.eq("cmClosureId", cmClosureD1Entity.getCmClosureId())).list();
				CmClosureD1Entity cmCloseD1UpdateEntity = cmCloseHeaderUpdateList.get(0);
				if (cmCloseD1UpdateEntity.getCmClosureId() != null) {
					cmCloseD1UpdateEntity.setCmDiagnosisCodeCh10(cmClosureD1Entity.getCmDiagnosisCodeCh10());
					cmClosureD1Entity.setDescription(cmClosureD1Entity.getDescription());
					cmCloseD1UpdateEntity.setLastUpdatedDate(newDate);
					newSession.saveOrUpdate(cmCloseD1UpdateEntity);
				}
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("createOrUpdateClosureHeader => Unable to cmClosureD1Entity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmClosureD1Entity;
	}


}
