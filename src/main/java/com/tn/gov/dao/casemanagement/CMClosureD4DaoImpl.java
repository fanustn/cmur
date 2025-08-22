package com.tn.gov.dao.casemanagement;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tn.gov.entity.cm.CmClosureD4Entity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("cmClosureD4Dao")

public class CMClosureD4DaoImpl extends CustomHibernateDaoSupport implements CMClosureD4Dao {
	private static final Logger log = LogManager.getLogger(CMClosureD4DaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	@Override
	public CmClosureD4Entity createOrUpdateClosurePhysician(CmClosureD4Entity cmClosureD4Entity)
			throws ApplicationException {

		Session newSession = null;
		Date newDate = new Date();
		List<CmClosureD4Entity> cmCloseHeaderUpdateList = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			if (cmClosureD4Entity.getAction().equalsIgnoreCase("New")) {

				cmClosureD4Entity.setCmClosureId(cmClosureD4Entity.getCmClosureId());
				cmClosureD4Entity.setCmMedCareId(cmClosureD4Entity.getCmMedCareId());
				cmClosureD4Entity.setDateCreated(cmClosureD4Entity.getDateCreated());
				cmClosureD4Entity.setLastUpdatedDate(newDate);
				newSession.save(cmClosureD4Entity);
			} else if (cmClosureD4Entity.getAction().equalsIgnoreCase("EDIT")) {
				cmCloseHeaderUpdateList = (List<CmClosureD4Entity>) newSession.createCriteria(CmClosureD4Entity.class)
						.add(Restrictions.eq("cmClosureId", cmClosureD4Entity.getCmClosureId())).list();
				CmClosureD4Entity cmCloseD4UpdateEntity = cmCloseHeaderUpdateList.get(0);
				if (cmCloseD4UpdateEntity.getCmClosureId() != null) {
					cmCloseD4UpdateEntity.setCmMedCarweFirstName(cmClosureD4Entity.getCmMedCarweFirstName());
					cmCloseD4UpdateEntity.setCmMedCarweMidInit(cmClosureD4Entity.getCmMedCarweMidInit());
					cmCloseD4UpdateEntity.setCmMedCarweLastName(cmClosureD4Entity.getCmMedCarweLastName());
					cmCloseD4UpdateEntity.setCmMedCarweFirstName(cmClosureD4Entity.getCmMedCarweFirstName());
					// cmCloseD4UpdateEntity.setCmLicNumber(cmClosureD4Entity.getCmLicNumber());
					// cmCloseD4UpdateEntity.setCmMedCareId(cmClosureD4Entity.getCmMedCareId());
					cmCloseD4UpdateEntity.setLastUpdatedDate(newDate);
					newSession.saveOrUpdate(cmCloseD4UpdateEntity);
				}
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("createOrUpdateClosureHeader => Unable to cmClosureD4Entity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmClosureD4Entity;
	}

}