package com.tn.gov.dao;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Hibernate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.entity.NotificationTemplateEntity;
import com.tn.gov.entity.NotificationTransactionEntity;
import com.tn.gov.entity.TNCompStaticValueEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ExternalWCSubType;
import com.tn.gov.model.ExternalWCType;
import com.tn.gov.model.FormType;
import com.tn.gov.model.NotificationTransaction;
import com.tn.gov.model.WCSubType;
import com.tn.gov.model.WCType;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;
@Repository("tnCompDao")
@Transactional
public class TNCompDaoImpl extends CustomHibernateDaoSupport implements TNCompDao {
	private static final Logger log = LogManager.getLogger(TNCompDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	@SuppressWarnings("unchecked")
	@Override
	public List<NotificationTemplateEntity> getNotificationTemplateEntities() throws ApplicationException {
		Session newSession = getSession();
		List<NotificationTemplateEntity> list = new ArrayList<NotificationTemplateEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from NotificationTemplateEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("TNCompDaoImpl::geNotificationTemplates => Unable to fetch Notification Templates ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			//newSession.close();
			closeSession(newSession);
		}
		return list;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<TNCompStaticValueEntity> getTNCompStaticValueEntities() throws ApplicationException {
		Session newSession = getSession();
		List<TNCompStaticValueEntity> list = new ArrayList<TNCompStaticValueEntity>();
		try {
			newSession.beginTransaction();
			Query query = newSession.createQuery("from TNCompStaticValueEntity");
			list = query.list();
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("TNCompDaoImpl::getTNCompStaticValueEntities => Unable to fetch Static Values ", e);
			throw new ApplicationException(messageUtil.message("crt.fetch.type.error"));
		} finally {
			//newSession.close();
			closeSession(newSession);
		}
		return list;
	}

	@Override
	public NotificationTemplateEntity getNotificationTemplateEntityById(Long id) throws ApplicationException {
		Session newSession = getSession();
		NotificationTemplateEntity entity = new NotificationTemplateEntity();
		try {
			newSession.beginTransaction();
			entity = (NotificationTemplateEntity) newSession.get(NotificationTemplateEntity.class, id);
			newSession.getTransaction().commit();			
		} catch (Exception e) {
			log.error("TNCompDaoImpl::getNotificationTemplateEntityById => Unable to fetch Notification Templates ", e);
			throw new ApplicationException(messageUtil.message("Unable to fetch Notification Templates"));
		} finally {
			//newSession.close();
			closeSession(newSession);
		}
		
		return entity;
	}

	@Override
	
	public NotificationTemplateEntity updateNotificationTemplateEntity(
			NotificationTemplateEntity entity) throws ApplicationException {
		Session newSession = getSession();
		try {
			newSession.beginTransaction();
			entity.setLastUpdateDate(new Date());
			//newSession.update(entity);
			Query query = newSession.createQuery("update NotificationTemplateEntity set lastUpdateDate = :lastUpdateDate, "
					+ " lastUpdateBy = :lastUpdateBy ," +  " header = :header, " +
					 " content = :content, " +
					 " footer = :footer " +
					" where noteTemplateId = :noteTemplateId");
			query.setParameter("lastUpdateDate", new Date());
			query.setParameter("lastUpdateBy", entity.getLastUpdateBy());
			query.setParameter("header", entity.getHeader());
			query.setParameter("content", entity.getContent());
			query.setParameter("footer", entity.getFooter());
			query.setParameter("noteTemplateId", entity.getNoteTemplateId());
			query.executeUpdate();
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("Error while updating a DCN", e);
			throw new ApplicationException(messageUtil.message("claim.dcn.save.error"), e);
		} finally {
			//newSession.close();
			closeSession(newSession);
		}
	return entity;
	}

	@Override
	public void createNotificationTransactionEntity(
			NotificationTransactionEntity notificationTransactionEntity,
			NotificationTransaction notificationTransaction)
			throws ApplicationException {

		Session newSession = null;
		try {
				log.info("TNCompDAO::createNotificationTransactionEntity => NotificationTransactionEntity data" );
				Date newDate = new Date();
			
				newSession = getSession();
				newSession.beginTransaction();
				
				notificationTransactionEntity.setCreateDate(newDate);
				notificationTransactionEntity.setLastUpdateDate(newDate);
				InputStream input = new ByteArrayInputStream(notificationTransaction.getNoteTransaction());
				//notificationTransactionEntity.setNoteTranSend(Hibernate.getLobCreator(newSession).createBlob(input,notificationTransaction.getNoteTransaction().length));
				notificationTransactionEntity.setNoteTranSend(notificationTransaction.getNoteTransaction());
				newSession.save(notificationTransactionEntity);
				newSession.getTransaction().commit();
		}  catch (Exception ex) {
			log.error("TNCompDAO::createNotificationTransactionEntity => Unable to create/update Notification Transaction: " + ex);
			throw new ApplicationException(messageUtil.message("adm.user.save.error"), ex);
		} finally{
			closeSession(newSession);
		
	}
	}

	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<FormType> getFormTypeList(String moduleName) throws ApplicationException {
		List<FormType> formTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT F.FORM_TYP_ID, F.MDUL_ID,  "
					+ "F.FORM_TYP_DESC FROM TNC_MAIN_FORM_TYP_MSTR F "
					+ "LEFT OUTER JOIN TNC_MAIN_MDUL_MSTR M ON M.MDUL_ID=F.MDUL_ID "
								+ " ");
			sbQuery.append(" WHERE  M.MDUL_NME = '"+moduleName +"'");
		
			formTypeList = new ArrayList<FormType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> formTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : formTypesObjects) {
				FormType formType = new FormType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					formType.setFormTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					formType.setModuleId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				formType.setFormTypeDesc(TnCompUtil.nullCheck(object[2]));
			
				formTypeList.add(formType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getFormTypeList => Unable to fetch FormTypes: " + ex);
			throw new ApplicationException("Form Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return formTypeList;
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<WCType> getWCTypeList(Long formTypeId)
			throws ApplicationException {
		
		List<WCType> wcTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WC.WC_TYP_ID, WC.FORM_TYP_ID,  "
					+ " WC.WC_TYP_DESC FROM TNC_MAIN_WC_TYP_MSTR WC "
					+ "LEFT OUTER JOIN TNC_MAIN_FORM_TYP_MSTR F ON WC.FORM_TYP_ID=F.FORM_TYP_ID   "
								+ " ");
			sbQuery.append(" WHERE  F.FORM_TYP_ID = "+formTypeId + " AND WC.CLOS_DTE IS NULL ORDER BY WC.WC_TYP_DESC ASC ");
		
			wcTypeList = new ArrayList<WCType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcTypesObjects) {
				WCType wcType = new WCType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcType.setFormTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcType.setWcTypeDesc(TnCompUtil.nullCheck(object[2]));
			
				wcTypeList.add(wcType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getWCTypeList => Unable to fetch WCTypes: " + ex);
			throw new ApplicationException("WC Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcTypeList;
	}
	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<ExternalWCType> getExternalWCTypeList(Long formTypeId)
			throws ApplicationException {
		
		List<ExternalWCType> wcTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WC.WC_TYP_ID, WC.FORM_TYP_ID,  "
					+ " WC.WC_TYP_DESC, WC.EXTRN_ACCESS, WC.EXTRN_UPLD_ACCESS, "
					+ "WC.EXTRN_DWNLD_ACCESS   FROM TNC_EXTRN_WC_TYP_MSTR WC "
					+ "LEFT OUTER JOIN TNC_MAIN_FORM_TYP_MSTR F ON WC.FORM_TYP_ID=F.FORM_TYP_ID   "
								+ " ");
			sbQuery.append(" WHERE  F.FORM_TYP_ID = "+formTypeId +"  AND WC.EXTRN_ACCESS = " + "1" + " ORDER BY WC.WC_TYP_DESC ASC ");//+"  AND WS.EXTRN_UPLD_ACCESS = " + "1"
		
			wcTypeList = new ArrayList<ExternalWCType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcTypesObjects) {
				ExternalWCType wcType = new ExternalWCType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcType.setFormTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcType.setWcTypeDesc(TnCompUtil.nullCheck(object[2]));
			
				wcType.setIsExternalAccess(object[3].equals("1")? true:false);
				wcType.setIsExternalUploadAccess(object[4].equals("1")? true:false);
				wcType.setIsExternalDownloadAccess(object[5].equals("1")? true:false);	
				
				wcTypeList.add(wcType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getWCTypeList => Unable to fetch WCTypes: " + ex);
			throw new ApplicationException("WC Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcTypeList;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public List<ExternalWCType> getExternalWCTypeListForUpload(Long formTypeId)
			throws ApplicationException {
		
		List<ExternalWCType> wcTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WC.WC_TYP_ID, WC.FORM_TYP_ID,  "
					+ " WC.WC_TYP_DESC, WC.EXTRN_ACCESS, WC.EXTRN_UPLD_ACCESS, "
					+ "WC.EXTRN_DWNLD_ACCESS   FROM TNC_EXTRN_WC_TYP_MSTR WC "
					+ "LEFT OUTER JOIN TNC_MAIN_FORM_TYP_MSTR F ON WC.FORM_TYP_ID=F.FORM_TYP_ID   "
								+ " ");
			sbQuery.append(" WHERE  F.FORM_TYP_ID = "+formTypeId +"  AND WC.EXTRN_ACCESS = " + "1"+"  AND WC.EXTRN_UPLD_ACCESS = " + "1" + " ORDER BY WC.WC_TYP_DESC ASC ");
		
			wcTypeList = new ArrayList<ExternalWCType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcTypesObjects) {
				ExternalWCType wcType = new ExternalWCType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcType.setFormTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcType.setWcTypeDesc(TnCompUtil.nullCheck(object[2]));
			
				wcType.setIsExternalAccess(object[3].equals("1")? true:false);
				wcType.setIsExternalUploadAccess(object[4].equals("1")? true:false);
				wcType.setIsExternalDownloadAccess(object[5].equals("1")? true:false);	
				
				
				wcTypeList.add(wcType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getWCTypeList => Unable to fetch WCTypes: " + ex);
			throw new ApplicationException("WC Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcTypeList;
	}

	
	@Override
	@SuppressWarnings("unchecked")
	public List<ExternalWCType> getExternalWCTypeListForDownload()
			throws ApplicationException {
		
		List<ExternalWCType> wcTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WC.WC_TYP_ID, WC.FORM_TYP_ID,  "
					+ " WC.WC_TYP_DESC, WC.EXTRN_ACCESS, WC.EXTRN_UPLD_ACCESS, "
					+ "WC.EXTRN_DWNLD_ACCESS   FROM TNC_EXTRN_WC_TYP_MSTR WC "
					+ "LEFT OUTER JOIN TNC_MAIN_FORM_TYP_MSTR F ON WC.FORM_TYP_ID=F.FORM_TYP_ID   "
								+ " ");
			sbQuery.append(" WHERE   WC.EXTRN_ACCESS = " + "1"+"  AND WC.EXTRN_DWNLD_ACCESS = " + "1" + " ORDER BY WC.WC_TYP_DESC ASC ");
		
			wcTypeList = new ArrayList<ExternalWCType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcTypesObjects) {
				ExternalWCType wcType = new ExternalWCType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcType.setFormTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcType.setWcTypeDesc(TnCompUtil.nullCheck(object[2]));
			
				wcType.setIsExternalAccess(object[3].equals("1")? true:false);
				wcType.setIsExternalUploadAccess(object[4].equals("1")? true:false);
				wcType.setIsExternalDownloadAccess(object[5].equals("1")? true:false);	
				
				
				wcTypeList.add(wcType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getWCTypeList => Unable to fetch WCTypes: " + ex);
			throw new ApplicationException("WC Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcTypeList;
	}
	

	
	@Override
	@SuppressWarnings("unchecked")
	public List<WCSubType> getWCSubTypeList(Long wcTypeId)
			throws ApplicationException {
		List<WCSubType> wcSubTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WS.WC_SUB_TYP_ID, WS.WC_TYP_ID,  "
					+ " WS.WC_SUB_TYP_DESC FROM TNC_MAIN_WC_SUB_TYP_MSTR WS "
					+ "LEFT OUTER JOIN TNC_MAIN_WC_TYP_MSTR WC ON WS.WC_TYP_ID=WC.WC_TYP_ID  "
								+ " ");
			sbQuery.append(" WHERE  WC.WC_TYP_ID =  "+wcTypeId + " AND WS.CLOS_DTE IS NULL ORDER BY WS.WC_SUB_TYP_DESC ASC ");
		
			wcSubTypeList = new ArrayList<WCSubType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcSubTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcSubTypesObjects) {
				WCSubType wcSubType = new WCSubType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcSubType.setWcSubTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcSubType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcSubType.setWcSubTypeDesc(TnCompUtil.nullCheck(object[2]));
			
				if(!wcSubType.getWcSubTypeDesc().equalsIgnoreCase("DCN")){
					wcSubTypeList.add(wcSubType);
				}
				
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getWCSubTypeList => Unable to fetch WCSubTypes: " + ex);
			throw new ApplicationException("WC Sub Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcSubTypeList;
	}
	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<ExternalWCSubType> getExternalWCSubTypeList(Long wcTypeId)
			throws ApplicationException {
		List<ExternalWCSubType> wcSubTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WS.WC_SUB_TYP_ID, WS.WC_TYP_ID,  "
					+ " WS.WC_SUB_TYP_DESC, WS.EXTRN_ACCESS, WS.EXTRN_UPLD_ACCESS, "
					+ "WS.EXTRN_DWNLD_ACCESS FROM TNC_EXTRN_WC_SUB_TYP_MSTR WS "
					+ "LEFT OUTER JOIN TNC_MAIN_WC_TYP_MSTR WC ON WS.WC_TYP_ID=WC.WC_TYP_ID  "
								+ " ");
			sbQuery.append(" WHERE  WC.WC_TYP_ID =  "+wcTypeId +"  AND WS.EXTRN_ACCESS = " + "1" +  " ORDER BY WS.WC_SUB_TYP_DESC ASC ");
		
			wcSubTypeList = new ArrayList<ExternalWCSubType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcSubTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcSubTypesObjects) {
				ExternalWCSubType wcSubType = new ExternalWCSubType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcSubType.setWcSubTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcSubType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcSubType.setWcSubTypeDesc(TnCompUtil.nullCheck(object[2]));
				wcSubType.setIsExternalAccess(object[3].equals("1")? true:false);
				wcSubType.setIsExternalUploadAccess(object[4].equals("1")? true:false);
				wcSubType.setIsExternalDownloadAccess(object[5].equals("1")? true:false);		
				
				wcSubTypeList.add(wcSubType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getExternalWCSubTypeList => Unable to fetch ExternalWCSubTypes: " + ex);
			throw new ApplicationException("External WC Sub Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcSubTypeList;
	}
	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<ExternalWCSubType> getExternalWCSubTypeListForUpload(Long wcTypeId)
			throws ApplicationException {
		List<ExternalWCSubType> wcSubTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WS.WC_SUB_TYP_ID, WS.WC_TYP_ID,  "
					+ " WS.WC_SUB_TYP_DESC, WS.EXTRN_ACCESS, WS.EXTRN_UPLD_ACCESS, "
					+ "WS.EXTRN_DWNLD_ACCESS FROM TNC_EXTRN_WC_SUB_TYP_MSTR WS "
					+ "LEFT OUTER JOIN TNC_MAIN_WC_TYP_MSTR WC ON WS.WC_TYP_ID=WC.WC_TYP_ID  "
								+ " ");
			sbQuery.append(" WHERE  WC.WC_TYP_ID =  "+wcTypeId + "  AND WS.EXTRN_ACCESS = " + "1" +"  AND WS.EXTRN_UPLD_ACCESS = " + "1" +  " ORDER BY WS.WC_SUB_TYP_DESC ASC ");
		
			wcSubTypeList = new ArrayList<ExternalWCSubType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcSubTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcSubTypesObjects) {
				ExternalWCSubType wcSubType = new ExternalWCSubType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcSubType.setWcSubTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcSubType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcSubType.setWcSubTypeDesc(TnCompUtil.nullCheck(object[2]));
				wcSubType.setIsExternalAccess(object[3].equals("1")? true:false);
				wcSubType.setIsExternalUploadAccess(object[4].equals("1")? true:false);
				wcSubType.setIsExternalDownloadAccess(object[5].equals("1")? true:false);		
				
				wcSubTypeList.add(wcSubType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getExternalWCSubTypeList => Unable to fetch ExternalWCSubTypes: " + ex);
			throw new ApplicationException("External WC Sub Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcSubTypeList;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public List<ExternalWCSubType> getExternalWCSubTypeListForDownload()
			throws ApplicationException {
		List<ExternalWCSubType> wcSubTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WS.WC_SUB_TYP_ID, WS.WC_TYP_ID,  "
					+ " WS.WC_SUB_TYP_DESC, WS.EXTRN_ACCESS, WS.EXTRN_UPLD_ACCESS, "
					+ "WS.EXTRN_DWNLD_ACCESS FROM TNC_EXTRN_WC_SUB_TYP_MSTR WS "
					+ "LEFT OUTER JOIN TNC_MAIN_WC_TYP_MSTR WC ON WS.WC_TYP_ID=WC.WC_TYP_ID  "
								+ " ");
			sbQuery.append(" WHERE   WS.EXTRN_ACCESS = " + "1" +"  AND WS.EXTRN_DWNLD_ACCESS = " + "1" +  " ORDER BY WS.WC_SUB_TYP_DESC ASC ");
		
			wcSubTypeList = new ArrayList<ExternalWCSubType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcSubTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcSubTypesObjects) {
				ExternalWCSubType wcSubType = new ExternalWCSubType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcSubType.setWcSubTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcSubType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcSubType.setWcSubTypeDesc(TnCompUtil.nullCheck(object[2]));
				wcSubType.setIsExternalAccess(object[3].equals("1")? true:false);
				wcSubType.setIsExternalUploadAccess(object[4].equals("1")? true:false);
				wcSubType.setIsExternalDownloadAccess(object[5].equals("1")? true:false);		
				
				wcSubTypeList.add(wcSubType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getExternalWCSubTypeList => Unable to fetch ExternalWCSubTypes: " + ex);
			throw new ApplicationException("External WC Sub Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcSubTypeList;
	}
	
	
	
	@Override
	@SuppressWarnings("unchecked")
	public List<WCSubType> getWCSubTypeListComplete()
			throws ApplicationException {
		List<WCSubType> wcSubTypeList = null;
		Session newSession = null;
		try {
			
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT WS.WC_SUB_TYP_ID, WS.WC_TYP_ID,  "
					+ " WS.WC_SUB_TYP_DESC FROM TNC_MAIN_WC_SUB_TYP_MSTR WS "
					+ "LEFT OUTER JOIN TNC_MAIN_WC_TYP_MSTR WC ON WS.WC_TYP_ID=WC.WC_TYP_ID WHERE WS.CLOS_DTE IS NULL  "
								+  " ORDER BY WS.WC_SUB_TYP_DESC ASC ");
			//sbQuery.append(" WHERE  WC.WC_TYP_ID =  "+wcTypeId +"");
		
			wcSubTypeList = new ArrayList<WCSubType>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> wcSubTypesObjects = (List<Object[]>) query.list();
			newSession.getTransaction().commit();
			for (Object[] object : wcSubTypesObjects) {
				WCSubType wcSubType = new WCSubType();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					wcSubType.setWcSubTypeId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					wcSubType.setWcTypeId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				wcSubType.setWcSubTypeDesc(TnCompUtil.nullCheck(object[2]));
			
				wcSubTypeList.add(wcSubType);
			}
		} catch (Exception ex) {
			log.error("TNCompDAO::getWCSubTypeListComplete => Unable to fetch WCSubTypes: " + ex);
			throw new ApplicationException("WC Sub Types not Found", ex);
		} finally {
			closeSession(newSession);
		}
		return wcSubTypeList;
	}
	
	
	
	
}