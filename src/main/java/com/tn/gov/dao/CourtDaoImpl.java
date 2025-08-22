package com.tn.gov.dao;

import java.sql.Blob;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.NotificationTransaction;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("courtDao")
@Transactional
public class CourtDaoImpl extends CustomHibernateDaoSupport implements CourtDao {
	private static final Logger log = LogManager.getLogger(CourtDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;

	@SuppressWarnings("unchecked")
	public List<NotificationTransaction> getNotificationList(String claimId) throws ApplicationException {
		List<NotificationTransaction> notificationList = null;
		Session newSession = null;
		try {
			log.info("CourtDaoImpl::getNotificationList => claimId: " + claimId);
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT N.NOTE_TRAN_ID, N.CLM_ID, N.TRAN_ID, N.TRAN_MDUL, N.NOTE_TRAN_SEND,"+
					"N.CRTE_DTE,N.CRTE_BY, N.LAST_UPDT_DTE, N.LAST_UPDT_BY FROM TNC_NOTE_TRAN_MSTR N ");
			sbQuery.append("WHERE N.CLM_ID="+claimId+" ORDER BY N.CRTE_DTE DESC");
			 DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
			notificationList = new ArrayList<NotificationTransaction>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> claimsObjects = (List<Object[]>) query.list();

			for (Object[] object : claimsObjects) {
				NotificationTransaction notification = new NotificationTransaction();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					notification.setNoteTransId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					notification.setClaimId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					notification.setTransId(Long.parseLong(TnCompUtil.nullCheck(object[2])));
				}
				notification.setTransModule(TnCompUtil.nullCheck(object[3]));
				if(null != object[4]){
					
					int	blobLength = (int) ((Blob)object[4]).length();
						byte[] blobAsBytes = ((Blob)object[4]).getBytes(1, blobLength);
						notification.setNoteTransaction((byte[])blobAsBytes);
				}
				if(null != object[5]){
					notification.setCreateDateStr(format.format((Date)object[5]));
					notification.setCreateDate((Date)object[5]);
					
				}
				notification.setCreateBy(TnCompUtil.nullCheck(object[6]));
				
				if(null != object[7]){
					notification.setLastUpdateDate((Date)object[7]);
					
				}
				
				notification.setLastUpdateBy(TnCompUtil.nullCheck(object[8]));

				
		    	notificationList.add(notification);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CourtDaoImpl::getNotificationList => Unable to fetch NotificationList: " + ex);
			throw new ApplicationException(messageUtil.message("notification.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return notificationList;
	}
}