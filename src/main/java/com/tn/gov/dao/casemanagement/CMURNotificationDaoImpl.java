package com.tn.gov.dao.casemanagement;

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

import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.PortalFormLogEntity;
import com.tn.gov.entity.cm.URNotificationDetailsEntity;
import com.tn.gov.entity.cm.URNotificationEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.exception.ApplicationException;
//import com.tn.gov.model.casemanagement.CMNotificationWorkList;
import com.tn.gov.model.casemanagement.CMURNotificationMain;
import com.tn.gov.model.casemanagement.CMURNotificationWorkList;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.QueryUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("cmurNotificationDao")
@Transactional
public class CMURNotificationDaoImpl extends CustomHibernateDaoSupport implements CMURNotificationDao {
	private static final Logger log = LogManager.getLogger(CMURNotificationDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	
	@Autowired
	private QueryUtil queryUtil;
	
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	@Override
	public List<CMURNotificationWorkList> getCMURNotificationSearchList(CMURNotificationMain cmURNotification)
			throws ApplicationException {
		List<CMURNotificationWorkList> cmurNotificationList = new ArrayList<CMURNotificationWorkList>();
		
	     StringBuilder sbQuery = queryUtil.getCMURNotificaionSearchQuery();
		
		Session newSession = null;
		try {
			log.info("CMURNotificationDaoImpl::getCMURNotificationSearchList");

			String and = " AND ";
			if (cmURNotification.getClaimantSsn() != null) {
				sbQuery.append(and).append("  TNC_CLT_CLAIMANT.CLMNT_SSN = ").append(cmURNotification.getClaimantSsn()).append(" ");
				and = " AND ";
			}
			if (cmURNotification.getStateFileYear()!= null) {
				sbQuery.append(and).append("  TNC_CLT_INJURY.ST_FILE_YR  = ").append(cmURNotification.getStateFileYear()).append(" ");
				and = " AND ";
			}
			if (cmURNotification.getStateFileNumber() != null) {
				sbQuery.append(and).append(" TNC_CLT_INJURY.ST_FILE_NBR = ").append(cmURNotification.getStateFileNumber())
						.append(" ");
				and = " AND ";
			}
			if (cmURNotification.getClaimantLastName() != null) {
				sbQuery.append(and).append(" UPPER(TNC_CLT_CLAIMANT.CLMNT_LAST_NME) LIKE '%")
						.append(cmURNotification.getClaimantLastName().toUpperCase()).append("%' ");
				and = " AND ";
			}
			if (cmURNotification.getDateOfInjury() != null) {
				sbQuery.append(and).append(" TO_CHAR(TNC_CLT_INJURY.DTE_OF_INJR,'mm-dd-yyyy') = '")
						.append(format.format(cmURNotification.getDateOfInjury())).append("' ");
				and = " AND ";
			}
			if (cmURNotification.getClaimTrnNumber() != null) {
				sbQuery.append(and).append(" TNC_CLT_INJURY.CLM_TRAN_NBR =").append(cmURNotification.getClaimTrnNumber()).append(" ");
				and = " AND ";

			}
			if (cmURNotification.getFein() != null) {
				sbQuery.append(and).append(" TNC_EMT_EMPLOYER.FEIN LIKE '%").append(cmURNotification.getFein()).append("%' ");
				and = " AND ";

			}
			
			if (cmURNotification.getDba() != null) {
				sbQuery.append(" AND ");

				sbQuery.append("(TNC_EMT_EMPLOYER.EMPR_NME='" + cmURNotification.getDba() + "')");
			}
			if (cmURNotification.getCarrierName() != null) {
				sbQuery.append(and).append(" UPPER(CRR.CARR_NME) LIKE '%")
						.append(cmURNotification.getCarrierName().toUpperCase()).append("%' ");
				and = " AND ";
			}
			// Commenting since there is no ref. column for Case Manager Name
			/*
			 * if(cmClosureMain.getCmName() != null){ sbQuery.append(and)
			 * .append(" UPPER(CLH. CASE MGR NAME) LIKE '%").append(cmClosureMain.getCmName(
			 * ).toUpperCase()).append("%' "); and = " AND "; }
			 */

			newSession = getSession();
		System.out.println(sbQuery.toString());
			Query query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> clmHstObjects = (List<Object[]>) query.list();

			for (Object[] object : clmHstObjects) {
				CMURNotificationWorkList urNotificationWorkList = new CMURNotificationWorkList();
				InjuryEntity injuryEntity = new InjuryEntity();
				ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
				EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
				EmployerMasterEntity employerMasterEntity = new EmployerMasterEntity();
				StateMasterEntity stateMasterEntity = new StateMasterEntity();
				CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
				TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
				URNotificationEntity urNotificationEntity = new URNotificationEntity();
				URPrvrRegistrationHEntity urPrvrRegistrationEntity = new URPrvrRegistrationHEntity();
				PortalFormLogEntity portalFormLogEntity = new PortalFormLogEntity();
				CarrierMasterEntity carrierMasterEntity=new CarrierMasterEntity();
				URNotificationDetailsEntity urNotificationDetailsEntity=new URNotificationDetailsEntity();
				
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					injuryEntity.setStateFileNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[0]))));
				}

				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					injuryEntity.setStateFileYear(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[1]))));
				}

				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					injuryEntity.setEmployeeSSN(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[2]))));
				}

				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					injuryEntity.setDateofInjury((Date) object[3]);
				}

				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					injuryEntity.setClaimTranNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[4]))));
				}

				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					injuryEntity.setEmployeeFirstName(String.valueOf(TnCompUtil.nullCheck(object[5])));
				}

				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					injuryEntity.setEmployeeMiddleInit(String.valueOf(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					injuryEntity.setEmployeeLastName(String.valueOf(TnCompUtil.nullCheck(object[7])));
				}
				
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					claimantMasterEntity.setClaimantFirstName(String.valueOf(TnCompUtil.nullCheck(object[8])));
				}

				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					claimantMasterEntity.setClaimantMiddleInitial(String.valueOf(TnCompUtil.nullCheck(object[9])));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					claimantMasterEntity.setClaimantLastName(String.valueOf(TnCompUtil.nullCheck(object[10])));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					injuryEntity.setInsurerClaimNumber(String.valueOf(TnCompUtil.nullCheck(object[11])));
				}
				
				
				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					employerMasterEntity.setFein(String.valueOf(TnCompUtil.nullCheck(object[12])));
				}
				
				if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
					employerAddressEntity.setAddressId(Long.valueOf(TnCompUtil.nullCheck(object[13])));
				}
				if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
					injuryEntity.setClaimEmployerName(String.valueOf(TnCompUtil.nullCheck(object[14])));
				}
				
				if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
					employerAddressEntity.setAddress1(String.valueOf(TnCompUtil.nullCheck(object[15])));
				}
				if (TnCompUtil.nullCheck(object[16]).trim().length() > 0) {
					employerAddressEntity.setAddress2(String.valueOf(TnCompUtil.nullCheck(object[16])));
				}
				if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
					employerAddressEntity.setCity(String.valueOf(TnCompUtil.nullCheck(object[17])));
				}
				if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
					stateMasterEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[18])));
				}
				if (TnCompUtil.nullCheck(object[19]).trim().length() > 0) {
					employerAddressEntity.setZip1(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[19]))));
				}
				if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
					employerAddressEntity.setZip2(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[20]))));
				}
				
				
				if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
					injuryEntity.setCarrierId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[21]))));
				}

				if (TnCompUtil.nullCheck(object[22]).trim().length() > 0) {
					carrierAddressEntity.setStreet1(String.valueOf((TnCompUtil.nullCheck(object[22]))));
				}
				if (TnCompUtil.nullCheck(object[23]).trim().length() > 0) {
					carrierAddressEntity.setStreet2(String.valueOf((TnCompUtil.nullCheck(object[23]))));
				}

				if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
					carrierAddressEntity.setCityName(String.valueOf(TnCompUtil.nullCheck(object[24])));
				}

				if (TnCompUtil.nullCheck(object[25]).trim().length() > 0) {
					carrierAddressEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[25])));
				}

				if (TnCompUtil.nullCheck(object[26]).trim().length() > 0) {
					carrierAddressEntity.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[26])));
				}

				if (TnCompUtil.nullCheck(object[27]).trim().length() > 0) {
					carrierAddressEntity.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[27])));
				}
				
				
				if (TnCompUtil.nullCheck(object[28]).trim().length() > 0) {
					injuryEntity.setTpaAddressId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[28]))));
				}

				if (TnCompUtil.nullCheck(object[29]).trim().length() > 0) {
					tpaMasterAddressEntity.setStreet1((String.valueOf(TnCompUtil.nullCheck(object[29]))));
				}
				if (TnCompUtil.nullCheck(object[30]).trim().length() > 0) {
					tpaMasterAddressEntity.setStreet2((String.valueOf(TnCompUtil.nullCheck(object[30]))));
				}
				if (TnCompUtil.nullCheck(object[31]).trim().length() > 0) {
					tpaMasterAddressEntity.setCityName((String.valueOf(TnCompUtil.nullCheck(object[31]))));
				}

				if (TnCompUtil.nullCheck(object[32]).trim().length() > 0) {
				employerAddressEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[32])));
				}
				if (TnCompUtil.nullCheck(object[33]).trim().length() > 0) {
					tpaMasterAddressEntity.setZip1(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[33]))));
				}
				if (TnCompUtil.nullCheck(object[34]).trim().length() > 0) {
					tpaMasterAddressEntity.setZip2(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[34]))));
				}
				
				if (TnCompUtil.nullCheck(object[35]).trim().length() > 0) {
					urNotificationEntity.setUrNotificationId(Long.valueOf(TnCompUtil.nullCheck(object[35])));
				}
				if (TnCompUtil.nullCheck(object[36]).trim().length() > 0) {
					portalFormLogEntity.setConformNum(String.valueOf(TnCompUtil.nullCheck(object[36])));
				}
				
				if (TnCompUtil.nullCheck(object[37]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrProviderCompanyName(String.valueOf(TnCompUtil.nullCheck(object[37])));
				}
				if (TnCompUtil.nullCheck(object[38]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrRegistrationNbr(String.valueOf(TnCompUtil.nullCheck(object[38])));
				}
				if (TnCompUtil.nullCheck(object[39]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrStreet1((String.valueOf(TnCompUtil.nullCheck(object[39]))));
				}
				if (TnCompUtil.nullCheck(object[40]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrStreet2((String.valueOf(TnCompUtil.nullCheck(object[40]))));
				}
				
				if (TnCompUtil.nullCheck(object[41]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrCity(String.valueOf(TnCompUtil.nullCheck(object[41])));
				}
				if (TnCompUtil.nullCheck(object[42]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrState(String.valueOf(TnCompUtil.nullCheck(object[42])));
				}
				if (TnCompUtil.nullCheck(object[43]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrZip1(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[43]))));
				}
				if (TnCompUtil.nullCheck(object[44]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrZip2(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[44]))));
				}
				
				if (TnCompUtil.nullCheck(object[45]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrOfficePhoneNbr(String.valueOf(TnCompUtil.nullCheck(object[45])));
				}
				if (TnCompUtil.nullCheck(object[46]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrFaxNbr(String.valueOf(TnCompUtil.nullCheck(object[46])));
				}
				
				if (TnCompUtil.nullCheck(object[47]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrEmail(String.valueOf(TnCompUtil.nullCheck(object[47])));
				}
				
				if (TnCompUtil.nullCheck(object[48]).trim().length() > 0) {
					urNotificationEntity.setPrvrCntctPerson(String.valueOf(TnCompUtil.nullCheck(object[48])));
				}
				
				if (TnCompUtil.nullCheck(object[49]).trim().length() > 0) {
					urNotificationEntity.setInitDate((Date) object[49]);
				}
				if (TnCompUtil.nullCheck(object[50]).trim().length() > 0) {
					urNotificationEntity.setDateStReceived((Date) object[50]);
				}
				if (TnCompUtil.nullCheck(object[51]).trim().length() > 0) {
					urNotificationEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[51])));
				}
				
				if (TnCompUtil.nullCheck(object[52]).trim().length() > 0) {
					urNotificationEntity.setThresholdComments(String.valueOf(TnCompUtil.nullCheck(object[52])));
				}				
				
				if (TnCompUtil.nullCheck(object[53]).trim().length() > 0) {
					carrierMasterEntity.setCarrierName(String.valueOf(TnCompUtil.nullCheck(object[53])));
				}
				if (TnCompUtil.nullCheck(object[54]).trim().length() > 0) {
					carrierAddressEntity.setCarrierAddrId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[54]))));
				}
				if (TnCompUtil.nullCheck(object[55]).trim().length() > 0) {
					carrierMasterEntity.setCarrierId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[55]))));
				}
				if (TnCompUtil.nullCheck(object[56]).trim().length() > 0) {
					claimantMasterEntity.setClaimantId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[56]))));
				}
				if (TnCompUtil.nullCheck(object[57]).trim().length() > 0) {
					employerMasterEntity.setEmployerId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[57]))));
				}
				if (TnCompUtil.nullCheck(object[58]).trim().length() > 0) {
					tpaMasterAddressEntity.setTpaId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[58]))));
				}
				if (TnCompUtil.nullCheck(object[59]).trim().length() > 0) {
					urPrvrRegistrationEntity.setUrRegistrationID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[59]))));
				}
				if (TnCompUtil.nullCheck(object[60]).trim().length() > 0) {
					portalFormLogEntity.setFormLogId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[60]))));
				}
				if (TnCompUtil.nullCheck(object[61]).trim().length() > 0) {
					claimantMasterEntity.setClaimantSsn(Long.parseLong(TnCompUtil.nullCheck(object[61])));
				}
				if (TnCompUtil.nullCheck(object[62]).trim().length() > 0) {
					urNotificationDetailsEntity.setThresholdId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[62]))));
				}
				
			
				urNotificationWorkList.setInjuryEntity(injuryEntity);
				urNotificationWorkList.setEmployerAddressEntity(employerAddressEntity);
				urNotificationWorkList.setCarrierAddressEntity(carrierAddressEntity);
				urNotificationWorkList.setStateMasterEntity(stateMasterEntity);
				urNotificationWorkList.setTpaMasterAddressEntity(tpaMasterAddressEntity);
				urNotificationWorkList.setUrPortalFormLogEntity(portalFormLogEntity);;
				urNotificationWorkList.setUrNotificationEntity(urNotificationEntity);
				urNotificationWorkList.setUrProviderRegisterEntity(urPrvrRegistrationEntity);
				urNotificationWorkList.setClaimantMasterEntity(claimantMasterEntity);
				urNotificationWorkList.setEmployerMasterEntity(employerMasterEntity);
				urNotificationWorkList.setCarrierMasterEntity(carrierMasterEntity);
				urNotificationWorkList.setUrNotificationDetailsEntity(urNotificationDetailsEntity);
				cmurNotificationList.add(urNotificationWorkList);
			}
			
		}

		catch (Exception ex) {
			log.error(
					"CMURNotificationDaoImpl::getCMURNotificationSearchList => Unable to fetch getCMURNotificationSearchList List: "
							+ ex);
			throw new ApplicationException(messageUtil.message("clmHstInqMainlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmurNotificationList;
	}

	@Override
	public void saveOrUpdateURNotification(CMURNotificationWorkList cmURNotificationWorkList)
			throws ApplicationException {
	
		
		
	}
	
	
	
	

}