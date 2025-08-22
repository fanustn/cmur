package com.tn.gov.dao.casemanagement;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tn.gov.entity.cm.CmClosureD3Entity;
//import com.tn.gov.entity.cm.CmClosureD6Entity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("cmClosureD3Dao")


public class CMClosureD3DaoImpl extends CustomHibernateDaoSupport implements CMClosureD3Dao {
	private static final Logger log = LogManager.getLogger(CMClosureD3DaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	@Override
	public CmClosureD3Entity createOrUpdateCmClosureSaving(CmClosureD3Entity cmClosureD3Entity)
			throws ApplicationException {

		Session newSession = null;
		Date newDate = new Date();
		List<CmClosureD3Entity> cmCloseHeaderUpdateList = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			if (cmClosureD3Entity.getAction().equalsIgnoreCase("New")) {

				cmClosureD3Entity.setCmClosureId(cmClosureD3Entity.getCmClosureId());
				cmClosureD3Entity.setDateCreated(cmClosureD3Entity.getDateCreated());
				cmClosureD3Entity.setLastUpdatedDate(newDate);
				cmClosureD3Entity.setCmRsnId(cmClosureD3Entity.getCmRsnId());
				newSession.save(cmClosureD3Entity);
			} else if (cmClosureD3Entity.getAction().equalsIgnoreCase("EDIT")) {
				cmCloseHeaderUpdateList = (List<CmClosureD3Entity>) newSession.createCriteria(CmClosureD3Entity.class).add(Restrictions.eq("cmClosureId", cmClosureD3Entity.getCmClosureId())).list();
				CmClosureD3Entity cmCloseD3UpdateEntity = cmCloseHeaderUpdateList.get(0);
				if (cmCloseD3UpdateEntity.getCmClosureId() != null) {
					cmCloseD3UpdateEntity.setCmClosureId(cmClosureD3Entity.getCmClosureId());
					cmCloseD3UpdateEntity.setCmRsnId(cmClosureD3Entity.getCmRsnId());
					cmCloseD3UpdateEntity.setLastUpdatedDate(newDate);
					newSession.saveOrUpdate(cmCloseD3UpdateEntity);
				}
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("createOrUpdateClosureHeader => Unable to cmClosureD1Entity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmClosureD3Entity;
	}

	

}
