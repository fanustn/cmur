package com.tn.gov.dao;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.commons.collections.CollectionUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.tn.gov.entity.AppealsBoardDecisionEntity;
import com.tn.gov.entity.AppealsBoardDecisionHistoryEntity;
import com.tn.gov.entity.AppealsBoardOpinionEntity;
import com.tn.gov.entity.AppealsBoardOpinionPKEntity;
import com.tn.gov.entity.SupplementalDecisionInfoEntity;
import com.tn.gov.exception.ApplicationException;
//import com.tn.gov.model.Claim;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("appealsBoardDecisionDao")
@Transactional
public class AppealsBoardDecisionDaoImpl extends CustomHibernateDaoSupport implements AppealsBoardDecisionDao {
	private static final Logger log = LogManager.getLogger(AppealsBoardDecisionDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	
	@Override
	public AppealsBoardDecisionEntity findByAppealsBoardDecisionId(Long appealsBoardDecisionId)
			throws ApplicationException {
		AppealsBoardDecisionEntity decisionEntity = null;
		Session newSession = null;
		try {
			log.info("AppealsBoardDecisionDaoImpl::findByAppealsBoardDecisionId => appealCourtDecisionId: " + appealsBoardDecisionId);
			newSession = getSession();
			newSession.beginTransaction();
			@SuppressWarnings("unchecked")
			List<AppealsBoardDecisionEntity> decisionList = (List<AppealsBoardDecisionEntity>) newSession.createCriteria(AppealsBoardDecisionEntity.class)
					.add(Restrictions.eq("appealsBoardDecisionId", appealsBoardDecisionId))					
					.list();

			if (decisionList != null && decisionList.size() > 0) {
				decisionEntity = decisionList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("AppealsBoardDecisionDaoImpl::findByAppealsBoardDecisionId => Unable to fetch Decision: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return decisionEntity;
	}
	
	/*@Override
	public AppealsBoardOpinionEntity findByAppealsBoardOpinionId(Long appealsBoardOpinionId)
			throws ApplicationException {
		AppealsBoardOpinionEntity opinionEntity = null;
		Session newSession = null;
		try {
			log.info("AppealsBoardOpinionDaoImpl::findByAppealsBoardOpinionId => appealCourtOpinionId: " + appealsBoardOpinionId);
			newSession = getSession();
			@SuppressWarnings("unchecked")
			List<AppealsBoardOpinionEntity> opinionList = (List<AppealsBoardOpinionEntity>) newSession.createCriteria(AppealsBoardOpinionEntity.class)
					.add(Restrictions.eq("appealsBoardOpinionId", appealsBoardOpinionId))					
					.list();

			if (opinionList != null && opinionList.size() > 0) {
				opinionEntity = opinionList.get(0);
			} 
		} catch (Exception ex) {
			log.error("AppealsBoardOpinionDaoImpl::findByAppealsBoardOpinionId => Unable to fetch Opinion: " + ex);
			throw new ApplicationException(messageUtil.message("crt.opinion.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return opinionEntity;
	}*/
	
	@Override
	public AppealsBoardDecisionEntity findAppealsBoardDecisionByDecisionDetailId(Long trialCourtDecisionDetailId)
			throws ApplicationException {
		AppealsBoardDecisionEntity decisionEntity = null;
		Session newSession = null;
		try {
			log.info("AppealsBoardDecisionDaoImpl::findAppealsBoardDecisionByDecisionDetailId => trialCourtDecisionDetailId: " + trialCourtDecisionDetailId);
			newSession = getSession();
			newSession.beginTransaction();
			@SuppressWarnings("unchecked")
			List<AppealsBoardDecisionEntity> decisionList = (List<AppealsBoardDecisionEntity>) newSession.createCriteria(AppealsBoardDecisionEntity.class)
					.add(Restrictions.eq("trialCourtDecisionDetailId", trialCourtDecisionDetailId))					
					.list();

			if (decisionList != null && decisionList.size() > 0) {
				decisionEntity = decisionList.get(0);
			} 
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("AppealsBoardDecisionDaoImpl::findAppealsBoardDecisionByDecisionDetailId => Unable to fetch Decision: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return decisionEntity;
	}
	
	@Override
	public AppealsBoardOpinionEntity findAppealsBoardOpinionByDecisionId(Long trialCourtDecisionId, String judge)
			throws ApplicationException {
		AppealsBoardOpinionEntity opinionEntity = null;
		Session newSession = null;
		try {
			log.info("AppealsBoardOpinionDaoImpl::findAppealsBoardOpinionByDecisionId => trialCourtDecisionId: " + trialCourtDecisionId + " judge: " + judge);
			newSession = getSession();
			newSession.beginTransaction();
			List<AppealsBoardOpinionEntity> list = new ArrayList<AppealsBoardOpinionEntity>();

				StringBuilder sbQuery = new StringBuilder();
				sbQuery.append(" SELECT AB_JUD, OPNN_DTE, OPNN_SBMT_DTE, OPNN_NOTE, CRTE_DTE, CRTE_BY, LAST_UPDT_DTE, LAST_UPDT_BY, STA_CDE, TC_DCSN_ID, OPNN_DCSN_TYP_ID, OPNN_SUPPL_DCSN_INFO_ID FROM TNC_AB_OPNN_MSTR WHERE TC_DCSN_ID = :trialCourtDecisionId AND AB_JUD = :judge ");	
				
				Query query = newSession.createSQLQuery(sbQuery.toString()).setString("trialCourtDecisionId", trialCourtDecisionId.toString())
						.setString("judge", judge);
				List<Object[]> appealsBoardOpinionEntityObjects = (List<Object[]>) query.list();
				
				for (Object[] object : appealsBoardOpinionEntityObjects) {
					AppealsBoardOpinionEntity appealsBoardOpinionEntity = new AppealsBoardOpinionEntity();
					AppealsBoardOpinionPKEntity appealsBoardOpinionPKEntity = new AppealsBoardOpinionPKEntity();
					appealsBoardOpinionPKEntity.setJudge(TnCompUtil.nullCheck(object[0]));
					if(object[1]!=null){
						appealsBoardOpinionEntity.setOpinionDate(((Date)object[1]));
					}
					if(object[2]!=null){
						appealsBoardOpinionEntity.setOpinionSubmittedDate(((Date)object[2]));
					}
					appealsBoardOpinionEntity.setOpinionNote(TnCompUtil.nullCheck(object[3]));
					if(object[4]!=null){
						appealsBoardOpinionEntity.setCreateDate(((Date)object[4]));
					}
					appealsBoardOpinionEntity.setCreateBy(TnCompUtil.nullCheck(object[5]));
					if(object[6]!=null){
						appealsBoardOpinionEntity.setLastUpdateDate(((Date)object[6]));
					}
					appealsBoardOpinionEntity.setLastUpdateBy(TnCompUtil.nullCheck(object[7]));
					appealsBoardOpinionEntity.setStatusCode(TnCompUtil.nullCheck(object[8]));
					if(object[9]!=null){
						appealsBoardOpinionPKEntity.setTrialCourtDecisionId(new Long(TnCompUtil.nullCheck(object[9])));
					}
					if(object[10]!=null){
						appealsBoardOpinionEntity.setOpinionDecisionTypeId(new Long(TnCompUtil.nullCheck(object[10])));
					}
					if(object[11]!=null){
						appealsBoardOpinionEntity.setOpinionSupplementalDecisionInfoId(new Long(TnCompUtil.nullCheck(object[11])));
					}
					appealsBoardOpinionEntity.setAppealsBoardOpinionPKId(appealsBoardOpinionPKEntity);
					list.add(appealsBoardOpinionEntity);
				}
				
				if(CollectionUtils.isNotEmpty(list)){
					opinionEntity = list.get(0);
				}else {
					opinionEntity = null;
					//throw new ApplicationException(messageUtil.message("crt.opinion.fetch.error"));
				}
				newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("AppealsBoardOpinionDaoImpl::findAppealsBoardOpinionByDecisionId => Unable to fetch Opinion: " + ex);
			throw new ApplicationException(messageUtil.message("crt.opinion.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return opinionEntity;
	}
	
	@Override
	public AppealsBoardDecisionEntity createOrUpdateAppealsBoardDecision(AppealsBoardDecisionEntity decisionEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("AppealsBoardDecisionDaoImpl::createOrUpdateAppealsBoardDecision => AppealsBoardDecisionEntity data=" + decisionEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(decisionEntity.getAction())) {
				decisionEntity.setCreateDate(newDate);
				decisionEntity.setLastUpdateDate(newDate);
			} else {
				decisionEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(decisionEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("AppealsBoardDecisionDaoImpl::createOrUpdateAppealsBoardDecision => Unable to create/update AppealsBoardDecision: " + ex);
			throw new ApplicationException(messageUtil.message("crt.decision.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return decisionEntity;
	}

	@Override
	public AppealsBoardOpinionEntity createOrUpdateAppealsBoardOpinion(AppealsBoardOpinionEntity opinionEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("AppealsBoardOpinionDaoImpl::createOrUpdateAppealsBoardOpinion => AppealsBoardOpinionEntity data=" + opinionEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(opinionEntity.getAction())) {
				opinionEntity.setCreateDate(newDate);
				opinionEntity.setLastUpdateDate(newDate);
			} else {
				opinionEntity.setLastUpdateDate(newDate);
			}
			newSession.saveOrUpdate(opinionEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("AppealsBoardOpinionDaoImpl::createOrUpdateAppealsBoardOpinion => Unable to create/update AppealsBoardOpinion: " + ex);
			throw new ApplicationException(messageUtil.message("crt.opinion.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return opinionEntity;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SupplementalDecisionInfoEntity> getSupplementalDecisionInfoList()
			throws ApplicationException {
		Session newSession = getSession();
		List<SupplementalDecisionInfoEntity> list = new ArrayList<SupplementalDecisionInfoEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from SupplementalDecisionInfoEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("AppealsBoardDecisionDaoImpl::getSupplementalDecisionInfoList => Unable to fetch SupplementalDecisionInfoList ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	@Override
	public List<AppealsBoardDecisionHistoryEntity> getAppealsBoardDecisionHistoryList(String appealsBoardDecisionId)
			throws ApplicationException {
		Session newSession = getSession();
		Long aplBrdDecnId = null;
		List<AppealsBoardDecisionHistoryEntity> list = new ArrayList<AppealsBoardDecisionHistoryEntity>();
		if (appealsBoardDecisionId.trim().length() > 0) {
			aplBrdDecnId = (Long.parseLong(appealsBoardDecisionId));
		}
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from AppealsBoardDecisionHistoryEntity A where A.appealsBoardDecisionId = :appealsBoardDecisionId");
			query.setParameter("appealsBoardDecisionId", aplBrdDecnId);
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("AppealsBoardDecisionDaoImpl::getAppealsBoardDecisionHistoryList => Unable to fetch Appeals Board Decision History List ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	

	@Override
	public List<AppealsBoardOpinionEntity> getAppealsBoardOpinionList(String trialCourtDecisionId)
			throws ApplicationException {
		Session newSession = getSession();
		Long trlCrtDecnId = null;
		List<AppealsBoardOpinionEntity> list = new ArrayList<AppealsBoardOpinionEntity>();
		if (trialCourtDecisionId.trim().length() > 0) {
			trlCrtDecnId = (Long.parseLong(trialCourtDecisionId));
		}
		try {
			newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT AB_JUD, OPNN_DTE, OPNN_SBMT_DTE, OPNN_NOTE, OPNN_DCSN_TYP_ID, OPNN_SUPPL_DCSN_INFO_ID FROM TNC_AB_OPNN_MSTR WHERE TC_DCSN_ID = :trialCourtDecisionId  ");	
			
			Query query = newSession.createSQLQuery(sbQuery.toString()).setString("trialCourtDecisionId", trlCrtDecnId.toString());;
			List<Object[]> appealsBoardOpinionEntityObjects = (List<Object[]>) query.list();
			
			for (Object[] object : appealsBoardOpinionEntityObjects) {
				AppealsBoardOpinionEntity appealsBoardOpinionEntity = new AppealsBoardOpinionEntity();
				AppealsBoardOpinionPKEntity appealsBoardOpinionPKEntity = new AppealsBoardOpinionPKEntity();
				appealsBoardOpinionPKEntity.setJudge(TnCompUtil.nullCheck(object[0]));
				if(object[1]!=null){
					appealsBoardOpinionEntity.setOpinionDate(((Date)object[1]));
				}
				if(object[2]!=null){
					appealsBoardOpinionEntity.setOpinionSubmittedDate(((Date)object[2]));
				}
				appealsBoardOpinionEntity.setOpinionNote(TnCompUtil.nullCheck(object[3]));
				appealsBoardOpinionPKEntity.setTrialCourtDecisionId(trlCrtDecnId);
				if(object[4]!=null){
					appealsBoardOpinionEntity.setOpinionDecisionTypeId(new Long(TnCompUtil.nullCheck(object[4])));
				}
				if(object[5]!=null){
					appealsBoardOpinionEntity.setOpinionSupplementalDecisionInfoId(new Long(TnCompUtil.nullCheck(object[5])));
				}
				appealsBoardOpinionEntity.setAppealsBoardOpinionPKId(appealsBoardOpinionPKEntity);
				list.add(appealsBoardOpinionEntity);
			}
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("AppealsBoardDecisionDaoImpl::getAppealsBoardOpinionList => Unable to fetch Appeals Board Opinion List ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			closeSession(newSession);
		}
		return list;
	}
	
	
	
}