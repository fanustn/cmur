package com.tn.gov.dao.casemanagement;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tn.gov.entity.cm.CmClosureD2Entity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("cmClosureD2Dao")


public class CMClosureD2DaoImpl extends CustomHibernateDaoSupport implements CMClosureD2Dao {
	private static final Logger log = LogManager.getLogger(CMClosureD2DaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	@Override
	public CmClosureD2Entity createOrUpdateClosureDignosis(CmClosureD2Entity cmClosureD2Entity)
			throws ApplicationException {

		Session newSession = null;
		Date newDate = new Date();
		List<CmClosureD2Entity> cmCloseHeaderUpdateList = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			if (cmClosureD2Entity.getAction().equalsIgnoreCase("New")) {

				cmClosureD2Entity.setCmClosureId(cmClosureD2Entity.getCmClosureId());
				cmClosureD2Entity.setDateCreated(cmClosureD2Entity.getDateCreated());
				cmClosureD2Entity.setLastUpdatedDate(newDate);
				newSession.save(cmClosureD2Entity);
			} else if (cmClosureD2Entity.getAction().equalsIgnoreCase("EDIT")) {
				cmCloseHeaderUpdateList = (List<CmClosureD2Entity>) newSession.createCriteria(CmClosureD2Entity.class).add(Restrictions.eq("cmClosureId", cmClosureD2Entity.getCmClosureId())).list();
				CmClosureD2Entity cmCloseD2updateEntity = cmCloseHeaderUpdateList.get(0);
				if (cmClosureD2Entity.getCmClosureId() != null) {
					cmCloseD2updateEntity.setProcedureCode(cmClosureD2Entity.getProcedureCode());
					cmCloseD2updateEntity.setLastUpdatedDate(newDate);
					newSession.saveOrUpdate(cmCloseD2updateEntity);
				}
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("createOrUpdateClosureHeader => Unable to cmClosureD2Entity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmClosureD2Entity;
	}


}
