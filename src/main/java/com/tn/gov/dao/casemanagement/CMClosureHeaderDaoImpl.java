package com.tn.gov.dao.casemanagement;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tn.gov.dao.CourtOrderDao;
import com.tn.gov.entity.CMCloseHeaderEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("cmClosureHeaderDao")

public class CMClosureHeaderDaoImpl extends CustomHibernateDaoSupport implements CMClosureHeaderDao {
	private static final Logger log = LogManager.getLogger(CMClosureHeaderDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	@Autowired
	private CourtOrderDao courtOrderDao;

	@Override
	public CMCloseHeaderEntity createOrUpdateClosureHeader(CMCloseHeaderEntity cmCloseHeaderEntity)
			throws ApplicationException {

		Session newSession = null;
		Date newDate = new Date();
		String seqName = "TNC_CUT_CM_CLOS_H_SEQ";
		List<CMCloseHeaderEntity> cmCloseHeaderUpdateList = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			if (cmCloseHeaderEntity.getAction().equalsIgnoreCase("New")) {

				cmCloseHeaderEntity.setClosureId(courtOrderDao.getNewSequenceId(seqName));
				cmCloseHeaderEntity.setCreatedDate(newDate);
				cmCloseHeaderEntity.setLastUpdatedDate(newDate);
				newSession.save(cmCloseHeaderEntity);
			} else if (cmCloseHeaderEntity.getAction().equalsIgnoreCase("Edit")) {
				cmCloseHeaderUpdateList = (List<CMCloseHeaderEntity>) newSession.createCriteria(CMCloseHeaderEntity.class).add(Restrictions.eq("cmClosureId", cmCloseHeaderEntity.getCmClosureId())).list();
				CMCloseHeaderEntity cmCloseHeaderUpdateEntity = cmCloseHeaderUpdateList.get(0);
				if (cmCloseHeaderUpdateEntity.getClosureId() != null) {
					cmCloseHeaderUpdateEntity.setConformationNbr(cmCloseHeaderEntity.getConformationNbr());
					cmCloseHeaderUpdateEntity.setCmNoteId(cmCloseHeaderEntity.getCmNoteId());
					cmCloseHeaderUpdateEntity.setDateCseClosure(cmCloseHeaderEntity.getDateCseClosure());
					cmCloseHeaderUpdateEntity.setNbrOfWksOpn(cmCloseHeaderEntity.getNbrOfWksOpn());
					cmCloseHeaderUpdateEntity.setClosureCode(cmCloseHeaderEntity.getClosureCode());
					cmCloseHeaderUpdateEntity.setMedSvgsAmount(cmCloseHeaderEntity.getMedSvgsAmount());
					cmCloseHeaderUpdateEntity.setIdmtySvgsAmount(cmCloseHeaderEntity.getIdmtySvgsAmount());
					cmCloseHeaderUpdateEntity.setCmPrvrRgstId(cmCloseHeaderEntity.getCmPrvrRgstId());
					cmCloseHeaderUpdateEntity.setMedSvgsComment(cmCloseHeaderEntity.getMedSvgsComment());
					cmCloseHeaderUpdateEntity.setIdmtySvgsComment(cmCloseHeaderEntity.getIdmtySvgsComment());
					cmCloseHeaderUpdateEntity.setDateStReceived(cmCloseHeaderEntity.getDateStReceived());
					cmCloseHeaderUpdateEntity.setRtwDate(cmCloseHeaderEntity.getRtwDate());
					cmCloseHeaderUpdateEntity.setPhysicalTherpInd(cmCloseHeaderEntity.getPhysicalTherpInd());
					cmCloseHeaderUpdateEntity.setComment(cmCloseHeaderEntity.getComment());

					cmCloseHeaderUpdateEntity.setLastUpdatedDate(newDate);
					newSession.saveOrUpdate(cmCloseHeaderUpdateEntity);
				}
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("createOrUpdateClosureHeader => Unable to createOrUpdateClosureHeader: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmCloseHeaderEntity;
	}

}
