package com.tn.gov.dao.casemanagement;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tn.gov.entity.cm.CmClosureD6Entity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("cmClosureD6Dao")


public class CMClosureD6DaoImpl extends CustomHibernateDaoSupport implements CMClosureD6Dao {
	private static final Logger log = LogManager.getLogger(CMClosureD6DaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	@Override
	public CmClosureD6Entity createOrUpdateCaseManagement(CmClosureD6Entity cmClosureD6Entity)
			throws ApplicationException {

		Session newSession = null;
		Date newDate = new Date();
		List<CmClosureD6Entity> cmCloseHeaderUpdateList = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			if (cmClosureD6Entity.getAction().equalsIgnoreCase("New")) {

				cmClosureD6Entity.setCmClosureId(cmClosureD6Entity.getCmClosureId());
				cmClosureD6Entity.setDateCreated(cmClosureD6Entity.getDateCreated());
				cmClosureD6Entity.setLastUpdatedDate(newDate);
				newSession.save(cmClosureD6Entity);
			} else if (cmClosureD6Entity.getAction().equalsIgnoreCase("EDIT")) {
				cmCloseHeaderUpdateList = (List<CmClosureD6Entity>) newSession.createCriteria(CmClosureD6Entity.class).add(Restrictions.eq("cmClosureId", cmClosureD6Entity.getCmClosureId())).list();
				CmClosureD6Entity cmCloseD6UpdateEntity = cmCloseHeaderUpdateList.get(0);
				if (cmCloseD6UpdateEntity.getCmClosureId() != null) {
					cmCloseD6UpdateEntity.setCmClosureId(cmClosureD6Entity.getCmClosureId());
					cmCloseD6UpdateEntity.setCmPriRegNum(cmClosureD6Entity.getCmPriRegNum());
					cmCloseD6UpdateEntity.setCmSecRegNbr(cmClosureD6Entity.getCmSecRegNbr());
					cmCloseD6UpdateEntity.setCmTerRegNbr(cmClosureD6Entity.getCmTerRegNbr());
					cmCloseD6UpdateEntity.setEmpAbleReturnInd(cmClosureD6Entity.getEmpAbleReturnInd());
					cmCloseD6UpdateEntity.setEmpAbleRtw(cmClosureD6Entity.getEmpAbleRtw());
					cmCloseD6UpdateEntity.setEmpPrscrOpiodsInd(cmClosureD6Entity.getEmpPrscrOpiodsInd());
					cmCloseD6UpdateEntity.setEmprPrscrOpiods(cmClosureD6Entity.getEmprPrscrOpiods());
					cmCloseD6UpdateEntity.setEeNoteClmClosureInd(cmClosureD6Entity.getEeNoteClmClosureInd());
					cmCloseD6UpdateEntity.setEeNoteClaimClosure(cmClosureD6Entity.getEeNoteClaimClosure());
					cmCloseD6UpdateEntity.setLastUpdatedDate(newDate);
					newSession.saveOrUpdate(cmCloseD6UpdateEntity);
				}
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("createOrUpdateClosureHeader => Unable to cmClosureD1Entity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmClosureD6Entity;
	}


}
