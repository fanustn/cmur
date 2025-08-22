package com.tn.gov.dao.casemanagement;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.tn.gov.exception.ApplicationException;

import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.TnCompUtil;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.UserUtil;
import com.tn.gov.entity.CMNotificationDetailsEntity;
import com.tn.gov.entity.CMNotificationEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerLocationEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.IndividualMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.model.ClaimsHistoryInquiryMain;
import com.tn.gov.model.casemanagement.CMCodesInquiry;
import com.tn.gov.model.casemanagement.CMNotificationClaimHandler;
import com.tn.gov.model.casemanagement.CMNotificationInsurerClaim;
import com.tn.gov.model.casemanagement.CMNotificationSearchForm;
import com.tn.gov.model.casemanagement.CMNotificationWorkList;
import com.tn.gov.model.casemanagement.CMRegStatus;
import com.tn.gov.model.casemanagement.CMStatusOverride;
import com.tn.gov.model.casemanagement.CMURInquiryMain;
import com.tn.gov.model.casemanagement.Notifications;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.model.casemanagement.CMRegistration;
import com.tn.gov.entity.cm.CMThresholdEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.entity.cm.URNotificationDetailsEntity;
import com.tn.gov.entity.cm.URNotificationEntity;

@Repository("CaseManagementDao")
@Transactional
public class CaseManagementDaoImpl extends CustomHibernateDaoSupport implements CaseManagementDao {

	private static final Logger log = LogManager.getLogger(CaseManagementDaoImpl.class);

	private static final String FETCH_INDV_REG = "SELECT CM_INDV_RGST_ID, RGST_STA, RGST_NBR, RGST_STA_CMNT FROM TNC_CUT_CM_INDV_RGST_H ";
	private static final String FETCH_CMP_REG = " SELECT CM_PRVR_RGST_ID, RGST_STA, RGST_NBR FROM TNC_CUT_CM_PRVR_RGST ";
	private static final String FETCH_URP_REG = " SELECT UR_RGST_ID, RGST_STA, RGST_NBR, RGST_STA_CMNT FROM TNC_CUT_UR_PRVR_RGST_H ";

	private static final String UPD_URP_REG = " UPDATE TNC_CUT_UR_PRVR_RGST_H SET TNC_CUT_UR_PRVR_RGST_H.RGST_STA = :sts, "
			+ " TNC_CUT_UR_PRVR_RGST_H.RGST_STA_CMNT = :cmt WHERE UR_RGST_ID = :id AND RGST_NBR = :nbr ";

	private static final String UPD_INDV_REG = " UPDATE TNC_CUT_CM_INDV_RGST_H SET TNC_CUT_CM_INDV_RGST_H.RGST_STA = :sts, "
			+ " TNC_CUT_CM_INDV_RGST_H.RGST_STA_CMNT = :cmt WHERE CM_INDV_RGST_ID = :id AND RGST_NBR = :nbr ";

	private static final String UPD_CMP_REG = " UPDATE TNC_CUT_CM_PRVR_RGST SET TNC_CUT_CM_PRVR_RGST.RGST_STA = :sts "
			+ " WHERE CM_PRVR_RGST_ID = :id AND RGST_NBR = :nbr ";

	private static final String FETCH_REG_STATUS = " SELECT VAL, STA_DESC FROM TNC_GET_STATUS_DESC "
			+ " WHERE TBL_NME = 'TNC_CUT_CM_INDV_RGST_H' AND COL_NME = 'RGST_STA' ";

	@Autowired
	private MessagesUtil messageUtil;

	@Override
	public List<Notifications> getNotificationsEntity(Notifications request) throws ApplicationException {
		List<Notifications> results = new ArrayList<Notifications>();
		Session newSession = null;

		try {
			log.info("getNotificationsEntity start");
			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					"select note.STATE_FILE_NBR, note.CNFRM_NBR, note.CNFRM_DTE, note.CLMNT_FIRST_NAME,EMPR_NAME, clossure.CNFRM_NBR as CCNFRM_NBR, clossure.CNFRM_DTE as CCNFRM_DTE, summ.EVNT_DESC, summ.EVNT_DTE, rgst.RGST_STA from TNC_CUT_CM_NOTIFICATION_SUBMIT note join TNC_CUT_CM_CLOSURE_SUBMIT clossure on note.CM_INDV_RGST_ID = clossure.CM_INDV_RGST_ID join TNC_CUT_CM_FORMS_EVENT_SUMMARY summ on summ.REQUEST_ID = note.CM_INDV_RGST_ID join TNC_CUT_CM_INDV_RGST_H rgst on rgst.CM_INDV_RGST_ID = note.CM_INDV_RGST_ID");

			log.info(sbQuery.toString());

			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> requestObjects = (List<Object[]>) query.list();

			log.info("query got successs");
			newSession.getTransaction().commit();

			for (Object[] object : requestObjects) {
				Notifications entity = new Notifications();
				entity.setStatefilenbr(TnCompUtil.nullCheck(object[0]));
				entity.setCnfrmnbr(TnCompUtil.nullCheck(object[1]));
				if (null != object[2]) {
					entity.setCnfrmdte((Date) object[2]);
				}
				entity.setClmntfirstname(TnCompUtil.nullCheck(object[3]));
				entity.setEmprname(TnCompUtil.nullCheck(object[4]));
				entity.setCCnfrmnbr(TnCompUtil.nullCheck(object[5]));
				if (null != object[6]) {
					entity.setCCnfrmdte((Date) object[6]);
				}
				entity.setEvntdesc(TnCompUtil.nullCheck(object[7]));
				if (null != object[8]) {
					entity.setEvntdte((Date) object[8]);
				}
				entity.setRgststa(TnCompUtil.nullCheck(object[9]));
				log.info("============================== classsss ");
				results.add(entity);
			}

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getNotificationsEntity => Unable to create/update scheduling: " + ex);
			throw new ApplicationException(messageUtil.message("crt.scheduling.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return results;
	}

	@Override
	public List<EmployerMasterEntity> getDoingBusinessAsByEmployerMasterEntity(String fein)
			throws ApplicationException {

		List<EmployerMasterEntity> employerMasterEntityList = null;
		Session newSession = null;
		try {

			newSession = getSession();

			employerMasterEntityList = (List<EmployerMasterEntity>) newSession
					.createCriteria(EmployerMasterEntity.class).add(Restrictions.eq("fein", fein + " ")).list();

		} catch (Exception ex) {
			log.error("CaseManagementDaoImpl::getEmployerMasterEntity => Unable to fetch EmployerMasterEntity : " + ex);
			throw new ApplicationException(messageUtil.message("employerMasterEntity.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return employerMasterEntityList;

	}

	@Override
	public List<String> getCarrierNamesByCarrierMasterEntity(String carrierFein) throws ApplicationException {

		List<String> carrierMasterEntityList = new ArrayList<String>();

		Session newSession = null;

		try {
			log.info("getCarrierMasterEntityByCarrierFein start");
			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					"select carr_nme from tnc_cot_carrier where carr_id in(select carr_id from tnc_clt_injury where empr_id in (select empr_id from tnc_emt_employer  where fein='"
							+ carrierFein + "'))");

			log.info(sbQuery.toString());

			Query query = newSession.createSQLQuery(sbQuery.toString());
			carrierMasterEntityList = (List<String>) query.list();

			log.info("query got successs");
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCarrierMasterEntityByCarrierFein => get: " + ex);
			throw new ApplicationException(messageUtil.message("getCarrierMasterEntityByCarrierFein.get"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrierMasterEntityList;
	}
	
	// changes on 8/11/25
	@SuppressWarnings("unchecked")
	@Override
	public List<StateMasterEntity> getStateList() throws ApplicationException {
		List<StateMasterEntity> stateMasterList = new ArrayList<StateMasterEntity>();
		Session newSession = null;
		try {
			log.info("CasemanagementDaoImpl::getStateList  ");
			newSession = getSession();
			stateMasterList = (List<StateMasterEntity>) newSession
					.createQuery("from StateMasterEntity order by stateName").setMaxResults(101).list();

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getStateList => Unable to fetch state list: " + ex);
			throw new ApplicationException(messageUtil.message("casemanagement.state.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateMasterList;
	}

	@Override
	public List<CMIndividualRegisterEntity> getCaseManagerNamesByIndividualRegisterEntity(String carrierFein)
			throws ApplicationException {

		List<CMIndividualRegisterEntity> cmIndividualRegisterList = new ArrayList<CMIndividualRegisterEntity>();
		;

		Session newSession = null;

		try {
			log.info("getCarrierMasterEntityByCarrierFein start");
			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					"SELECT indv_frst_nme, indv_mid_init, indv_last_nme FROM tnc_cut_cm_indv_rgst_h WHERE cm_indv_rgst_id IN ( SELECT cm_indv_rgst_id FROM tnc_cut_cm_notification_h WHERE clm_tran_nbr IN ( SELECT clm_tran_nbr FROM tnc_clt_injury WHERE empr_id IN ( SELECT empr_id FROM tnc_emt_employer WHERE fein = '"
							+ carrierFein + "')))");

			log.info(sbQuery.toString());

			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> requestObjects = (List<Object[]>) query.list();

			log.info("query got successs");
			newSession.getTransaction().commit();

			for (Object[] object : requestObjects) {
				CMIndividualRegisterEntity entity = new CMIndividualRegisterEntity();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					entity.setIndividualFisrtName(String.valueOf(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					entity.setIndividualMidIntial(String.valueOf(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					entity.setIndividualLastName(String.valueOf(TnCompUtil.nullCheck(object[2])));
				}
				cmIndividualRegisterList.add(entity);
			}

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCarrierMasterEntityByCarrierFein => get: " + ex);
			throw new ApplicationException(messageUtil.message("getCarrierMasterEntityByCarrierFein.get"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmIndividualRegisterList;
	}

	@Override
	public List<CMNotificationWorkList> getCMNotificationWorkListSearch(
			CMNotificationSearchForm cmNotificationSearchForm) throws ApplicationException {
		List<CMNotificationWorkList> cmNotificationList = new ArrayList<CMNotificationWorkList>();
		DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
		Session newSession = null;
		try {
			log.info("ClaimsHistoryInquiryDaoImpl::getClaimsHistoryInquiryMainSearchList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("  select distinct tnc_clt_injury.st_file_nbr,\r\n"
					+ "        tnc_clt_injury.st_file_yr,\r\n" + "        tnc_clt_injury.empl_ssn,\r\n"
					+ "        tnc_clt_injury.dte_of_injr,\r\n" + "        tnc_clt_injury.clm_tran_nbr,\r\n"
					+ "        tnc_clt_injury.empl_frst_nme,\r\n" + "        tnc_clt_injury.empl_mid_init,\r\n"
					+ "        tnc_clt_injury.empl_last_nme,\r\n" + "        tnc_clt_claimant.clmnt_frst_nme,\r\n"
					+ "        tnc_clt_claimant.clmnt_mid_init,\r\n" + "        tnc_clt_claimant.clmnt_last_nme,\r\n"
					+ "        tnc_clt_injury.insr_clm_nbr,\r\n" + "        tnc_emt_employer.fein,\r\n"
					+ "        tnc_clt_injury.empr_addr_id,\r\n" + "        tnc_clt_injury.clm_empr_nme,\r\n"
					+ "        tnc_emt_employer_address.str1,\r\n" + "        tnc_emt_employer_address.str2,\r\n"
					+ "        tnc_emt_employer_address.cty_nme,\r\n" + "        tnc_emt_state_a.st_nme,\r\n"
					+ "        tnc_emt_employer_address.zip1,\r\n" + "        tnc_emt_employer_address.zip2,\r\n"
					+ "        tnc_clt_injury.carr_id,\r\n" + "        tnc_cot_carrier_address.str1 carrierStr1,\r\n"
					+ "        tnc_cot_carrier_address.str2  carrierStr2,\r\n"
					+ "        tnc_cot_carrier_address.cty_nme  carrierctyName,\r\n"
					+ "        tnc_emt_state_b.st_nme stateName,\r\n"
					+ "        tnc_cot_carrier_address.zip1 carrierAddresszip1,\r\n"
					+ "        tnc_cot_carrier_address.zip2 carrierAddresszip2,\r\n"
					+ "        tnc_clt_injury.tpa_id,\r\n" + "        tnc_cot_tpa_address.str1 tpaAddressstr1 ,\r\n"
					+ "        tnc_cot_tpa_address.str2 tpaAddressstr2,\r\n"
					+ "        tnc_cot_tpa_address.cty_nme tpaAddressctyName,\r\n"
					+ "        tnc_emt_state_c.st_nme tpaAddressStName,\r\n"
					+ "        tnc_cot_tpa_address.zip1 tpaAddresszip1,\r\n"
					+ "        tnc_cot_tpa_address.zip2 tpaAddresszip2,\r\n" + "        tnc_clt_injury.clm_srce,\r\n"
					+ "        tnc_clt_injury.mdul_id,\r\n" + "        tnc_clt_injury.clm_sta,\r\n"
					+ "        tnc_clt_injury.empr_id,\r\n" + "        tnc_clt_injury.carr_addr_id,\r\n"
					+ "        tnc_clt_injury.tpa_addr_id,\r\n" + "        tnc_clt_injury.clmnt_id,\r\n"
					+ "        tnc_clt_claimant.clmnt_id claimantId,\r\n" + "        tnc_clt_claimant.clmnt_ssn,\r\n"
					+ "        tnc_clt_injury.c20_form_sta,\r\n" + "        tnc_cut_cm_prvr_rgst.cm_prvr_co_nme,\r\n"
					+ "        tnc_cut_cm_prvr_rgst.cm_prvr_rgst_id,\r\n" + "        tnc_cut_cm_prvr_rgst.cty,\r\n"
					+ "        tnc_cut_cm_prvr_rgst.st,\r\n"
					+ "        tnc_cut_cm_prvr_rgst.zip1 providerRegisZip1,\r\n"
					+ "        tnc_cut_cm_prvr_rgst.zip2 providerRegisZip2,\r\n"
					+ "        tnc_cut_cm_prvr_rgst.fax_nbr,\r\n" + "        tnc_cut_cm_prvr_rgst.phne_nbr,\r\n"
					+ "        tnc_cut_cm_prvr_rgst.email,\r\n" + "        tnc_cut_cm_notification_h.thrld_cmnt,\r\n"
					+ "        tnc_cut_cm_notification_h.ref_dte,\r\n"
					+ "        tnc_cut_cm_notification_h.dte_st_rcv,\r\n"
					+ "        tnc_cut_cm_notification_h.dte_fce_mtg,\r\n"
					+ "        tnc_cut_cm_indv_rgst_h.indv_frst_nme,\r\n"
					+ "        tnc_cut_cm_indv_rgst_h.indv_mid_init,\r\n"
					+ "        tnc_cut_cm_indv_rgst_h.indv_last_nme,\r\n" + "        tnc_cut_cm_indv_rgst_h.cmnt,\r\n"
					+ "        tnc_cut_cm_indv_rgst_h.rgst_sta,\r\n" + "        tnc_cut_cm_addl_dtls.cm_note_id,\r\n"
					+ "        tnc_cut_cm_addl_dtls.why_clm_ref_cm,\r\n"
					+ "        tnc_cut_cm_addl_dtls.occp_demands,\r\n"
					+ "        tnc_cut_cm_addl_dtls.dte_of_injr_job,\r\n"
					+ "        tnc_cut_cm_addl_dtls.ee_cur_wrk_sta,\r\n"
					+ "        tnc_cut_cm_addl_dtls.high_grd_comp,\r\n" + "        tnc_cut_cm_addl_dtls.voc_goal,\r\n"
					+ "        tnc_cut_cm_addl_dtls.interpreter,\r\n" + "        tnc_clt_injury.edi_flg, \r\n"
					+ "        tnc_cot_carrier.carr_nme," + " 		 tnc_emt_employer_address.addr_id,"
					+ "		 tnc_cot_tpa_address.thrd_party_addr_id," + "		 tnc_emt_state_a.st_cde,"
					+ "		 tnc_cot_carrier_address.carr_addr_id carrierAddrId,"
					+ "		 tnc_cut_cm_indv_rgst_h.cm_indv_rgst_id,"
					+ "		 tnc_emt_employer_address.empr_id employerAddressId,"
					+ "		 tnc_emt_employer.empr_id employerId,"
					+ "        tnc_cut_cm_notification_h.cm_note_id cmNotificationId,"
					+ "        tnc_cot_carrier.carr_id carrierId, tnc_emt_employer_location.loc_id"
					+ " from tnc_cut_cm_prvr_rgst,\r\n" + "         tnc_cut_cm_indv_rgst_h,\r\n"
					+ "         tnc_cut_cm_addl_dtls,\r\n" + "         tnc_cut_cm_notification_h,\r\n"
					+ "         tnc_clt_claimant,\r\n" + "         tnc_clt_injury,\r\n"
					+ "         tnc_cot_carrier_address,\r\n" + "         tnc_cot_tpa_address,\r\n"
					+ "		  tnc_cot_carrier,\r\n" + "         tnc_emt_employer,\r\n"
					+ "         tnc_emt_employer_address,\r\n tnc_emt_employer_location,"
					+ "         TNC_EMT_STATE TNC_EMT_STATE_A,    \r\n"
					+ "         TNC_EMT_STATE TNC_EMT_STATE_B,    \r\n" + "         TNC_EMT_STATE TNC_EMT_STATE_C\r\n"
					+ "   WHERE  (tnc_clt_injury.clm_tran_nbr = tnc_cut_cm_notification_h.clm_tran_nbr (+)) and   \r\n"
					+ "         (tnc_emt_employer.empr_id (+) = tnc_clt_injury.empr_id) and   \r\n"
					+ "         (tnc_emt_employer_address.addr_id (+) = tnc_clt_injury.empr_addr_id) and   \r\n"
					+ "         (tnc_cot_carrier_address.carr_addr_id (+) = tnc_clt_injury.carr_addr_id) and   \r\n"
					+ "         (tnc_cot_tpa_address.thrd_party_addr_id (+) = tnc_clt_injury.tpa_addr_id) and   \r\n"
					+ "         (tnc_emt_state_a.st_cde (+) = tnc_emt_employer_address.st_cde) and   \r\n"
					+ "    ( tnc_emt_employer_location.addr_id = tnc_emt_employer_address.addr_id) and"
					+ "         (tnc_emt_state_b.st_cde (+) = tnc_cot_carrier_address.st_cde) and   \r\n"
					+ "         (tnc_emt_state_c.st_cde (+) = tnc_cot_tpa_address.st_cde) and \r\n"
					+ "         (tnc_cut_cm_prvr_rgst.cm_prvr_rgst_id (+) = tnc_cut_cm_notification_h.cm_prvr_rgst_id) and\r\n"
					+ "         (tnc_cut_cm_addl_dtls.cm_note_id (+) = tnc_cut_cm_notification_h.cm_note_id) and\r\n"
					+ "         (tnc_cut_cm_prvr_rgst.rgst_sta  = tnc_cut_cm_indv_rgst_h.rgst_sta (+)) and \r\n"
					+ "         (tnc_clt_claimant.clmnt_id (+) = tnc_clt_injury.clmnt_id) and\r\n"
					+ "		  (tnc_cot_carrier.carr_id (+) = tnc_cot_carrier_address.carr_id)");
			StringBuilder sbQueryWhere = new StringBuilder();
			if (cmNotificationSearchForm.getClaimTrnNumber() != null) {
				sbQueryWhere.append(" AND ");
				sbQueryWhere.append(
						"(TNC_CLT_INJURY.CLM_TRAN_NBR ='" + cmNotificationSearchForm.getClaimTrnNumber() + "') ");
			}
			if (cmNotificationSearchForm.getFein() != null) {
				sbQueryWhere.append(" AND ");

				sbQueryWhere.append("( TNC_EMT_EMPLOYER.FEIN = '" + cmNotificationSearchForm.getFein() + "')");
			}
			if (cmNotificationSearchForm.getStateFileYear() != null) {
				sbQueryWhere.append(" AND ");

				sbQueryWhere
						.append("(TNC_CLT_INJURY.ST_FILE_YR='" + cmNotificationSearchForm.getStateFileYear() + "')");
			}
			if (cmNotificationSearchForm.getDateOfInjury() != null) {
				sbQueryWhere.append(" AND ");
				sbQueryWhere.append(" TO_CHAR(TNC_CLT_INJURY.DTE_OF_INJR,'mm-dd-yyyy') = '");
				sbQueryWhere.append(format.format(cmNotificationSearchForm.getDateOfInjury())).append("' ");

			}
			if (cmNotificationSearchForm.getSsn() != null) {
				sbQueryWhere.append(" AND ");

				sbQueryWhere.append("(TNC_CLT_CLAIMANT.CLMNT_SSN='" + cmNotificationSearchForm.getSsn() + "')");
			}
			if (cmNotificationSearchForm.getLastName() != null) {
				sbQueryWhere.append(" AND ");

				sbQueryWhere
						.append("(TNC_CLT_CLAIMANT.CLMNT_LAST_NME='" + cmNotificationSearchForm.getLastName() + "')");
			}
			if (cmNotificationSearchForm.getStateFileNumber() != null) {

				sbQueryWhere.append(" AND ");

				sbQueryWhere
						.append("(TNC_CLT_INJURY.ST_FILE_NBR='" + cmNotificationSearchForm.getStateFileNumber() + "')");
			}
			if (cmNotificationSearchForm.getDba() != null) {
				sbQueryWhere.append(" AND ");

				sbQueryWhere.append("(TNC_EMT_EMPLOYER.EMPR_NME='" + cmNotificationSearchForm.getDba() + "')");
			}
			if (cmNotificationSearchForm.getCarrierName() != null) {
				sbQueryWhere.append(" AND ");

				sbQueryWhere.append("(TNC_COT_CARRIER.CARR_NME='" + cmNotificationSearchForm.getCarrierName() + "')");
			}
			if (cmNotificationSearchForm.getCmName() != null) {
				String[] cmNames = cmNotificationSearchForm.getCmName().split(" ");

				sbQueryWhere.append(" AND ");

				sbQueryWhere.append("(TNC_CUT_CM_INDV_RGST_H.INDV_FRST_NME='" + cmNames[0] + "')");

				sbQueryWhere.append(" AND ");

				sbQueryWhere.append("(TNC_CUT_CM_INDV_RGST_H.INDV_MID_INIT='" + cmNames[1] + "')");

				sbQueryWhere.append(" AND ");

				sbQueryWhere.append("(TNC_CUT_CM_INDV_RGST_H.INDV_LAST_NME='" + cmNames[2] + "')");

			}

			sbQueryWhere.append(" AND tnc_cot_carrier_address.carr_addr_id IS NOT NULL");
			sbQueryWhere.append(" AND tnc_clt_injury.tpa_id IS NOT NULL");
			sbQueryWhere.append(" AND tnc_clt_injury.TPA_ADDR_ID IS NOT NULL");

			sbQuery.append(sbQueryWhere);

			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> clmHstObjects = (List<Object[]>) query.list();
			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			for (Object[] object : clmHstObjects) {
				CMNotificationWorkList cmNotificationWorkList = new CMNotificationWorkList();
				InjuryEntity injuryEntity = new InjuryEntity();
				ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
				EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
				EmployerMasterEntity employerMasterEntity = new EmployerMasterEntity();
				StateMasterEntity stateMasterEntity = new StateMasterEntity();
				CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
				TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
				CMNotificationEntity cmNotificationEntity = new CMNotificationEntity();
				CMIndividualRegisterEntity cmIndividualRegisterEntity = new CMIndividualRegisterEntity();
				CMPrvrRegistrationEntity CMPrvrRegistrationEntity = new CMPrvrRegistrationEntity();
				CMAdditionalDetailsEntity cmAdditionalDetailsEntity = new CMAdditionalDetailsEntity();
				CarrierMasterEntity carrierMasterEntity = new CarrierMasterEntity();
				EmployerLocationEntity employerLocationEntity = new EmployerLocationEntity();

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
					injuryEntity.setEmployeeAge(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[13]))));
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
					injuryEntity.setTpaId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[28]))));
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
				//
				if (TnCompUtil.nullCheck(object[35]).trim().length() > 0) {
					injuryEntity.setClaimSource((String.valueOf(TnCompUtil.nullCheck(object[35]))));
				}
				if (TnCompUtil.nullCheck(object[36]).trim().length() > 0) {
					injuryEntity.setModuleId((String.valueOf(TnCompUtil.nullCheck(object[36]))));
				}
				if (TnCompUtil.nullCheck(object[37]).trim().length() > 0) {
					injuryEntity.setClaimStatus((String.valueOf(TnCompUtil.nullCheck(object[37]))));
				}
				if (TnCompUtil.nullCheck(object[38]).trim().length() > 0) {
					injuryEntity.setEmployerId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[38]))));
				}
				if (TnCompUtil.nullCheck(object[39]).trim().length() > 0) {
					injuryEntity.setCarrierAddressId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[39]))));
				}
				if (TnCompUtil.nullCheck(object[40]).trim().length() > 0) {
					injuryEntity.setTpaId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[40]))));
				}
				if (TnCompUtil.nullCheck(object[41]).trim().length() > 0) {
					injuryEntity.setClaimantId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[41]))));
				}
				// --
				if (TnCompUtil.nullCheck(object[42]).trim().length() > 0) {
					claimantMasterEntity
							.setClaimantId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[42]))));
				}
				if (TnCompUtil.nullCheck(object[43]).trim().length() > 0) {
					claimantMasterEntity.setClaimantSsn((Long.parseLong(TnCompUtil.nullCheck(object[43]))));
				}
				if (TnCompUtil.nullCheck(object[44]).trim().length() > 0) {
					injuryEntity.setC20FormStatus(String.valueOf(TnCompUtil.nullCheck(object[44])));
				}
				if (TnCompUtil.nullCheck(object[45]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setProviderCompanyName(String.valueOf(TnCompUtil.nullCheck(object[45])));
				}
				if (TnCompUtil.nullCheck(object[46]).trim().length() > 0) {
					CMPrvrRegistrationEntity
							.setRegistrationID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[46]))));
				}
				if (TnCompUtil.nullCheck(object[47]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setCity(String.valueOf(TnCompUtil.nullCheck(object[47])));
				}
				if (TnCompUtil.nullCheck(object[48]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setState(String.valueOf(TnCompUtil.nullCheck(object[48])));
				}
				if (TnCompUtil.nullCheck(object[49]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setZip1(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[49]))));
				}
				if (TnCompUtil.nullCheck(object[50]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setZip2(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[50]))));
				}
				if (TnCompUtil.nullCheck(object[51]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setFaxNbr(String.valueOf(TnCompUtil.nullCheck(object[51])));
				}
				if (TnCompUtil.nullCheck(object[52]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setOfficePhoneNbr(String.valueOf(TnCompUtil.nullCheck(object[52])));
				}
				if (TnCompUtil.nullCheck(object[53]).trim().length() > 0) {
					CMPrvrRegistrationEntity.setEmail(String.valueOf(TnCompUtil.nullCheck(object[53])));
				}

				// --
				if (TnCompUtil.nullCheck(object[54]).trim().length() > 0) {
					cmNotificationEntity.setThresholdComments(String.valueOf(TnCompUtil.nullCheck(object[54])));
				}
				if (TnCompUtil.nullCheck(object[55]).trim().length() > 0) {
					cmNotificationEntity.setRefDate((Date) object[55]);
				}
				if (TnCompUtil.nullCheck(object[56]).trim().length() > 0) {
					cmNotificationEntity.setDateStReceived((Date) object[56]);
				}
				if (TnCompUtil.nullCheck(object[57]).trim().length() > 0) {
					cmNotificationEntity.setDateFceMtg((Date) object[57]);
				}

				if (TnCompUtil.nullCheck(object[58]).trim().length() > 0) {
					cmIndividualRegisterEntity.setIndividualFisrtName(String.valueOf(TnCompUtil.nullCheck(object[58])));
				}
				if (TnCompUtil.nullCheck(object[59]).trim().length() > 0) {
					cmIndividualRegisterEntity.setIndividualMidIntial(String.valueOf(TnCompUtil.nullCheck(object[59])));
				}
				if (TnCompUtil.nullCheck(object[60]).trim().length() > 0) {
					cmIndividualRegisterEntity.setIndividualLastName(String.valueOf(TnCompUtil.nullCheck(object[60])));
				}
				if (TnCompUtil.nullCheck(object[61]).trim().length() > 0) {
					cmIndividualRegisterEntity.setCmnt(String.valueOf(TnCompUtil.nullCheck(object[61])));
				}
				if (TnCompUtil.nullCheck(object[62]).trim().length() > 0) {
					cmIndividualRegisterEntity
							.setRegisterSTA(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[62]))));
				}
				if (TnCompUtil.nullCheck(object[63]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setCmNoteID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[63]))));
				}
				if (TnCompUtil.nullCheck(object[64]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setWhyClaimReferredToCaseManager(String.valueOf(TnCompUtil.nullCheck(object[64])));
				}
				if (TnCompUtil.nullCheck(object[65]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setOccupationDemands(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[65]))));
				}
				if (TnCompUtil.nullCheck(object[66]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setDateOfInjuryJob(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[66]))));
				}
				if (TnCompUtil.nullCheck(object[67]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setCurrentWorkStatus(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[67]))));
				}
				if (TnCompUtil.nullCheck(object[68]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setHighGradeComp(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[68]))));
				}
				if (TnCompUtil.nullCheck(object[69]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setVocationalGoal(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[69]))));
				}
				if (TnCompUtil.nullCheck(object[70]).trim().length() > 0) {
					cmAdditionalDetailsEntity
							.setInterpreter(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[70]))));
				}
				if (TnCompUtil.nullCheck(object[71]).trim().length() > 0) {
					injuryEntity.setEdiFlag(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[71]))));
				}
				if (TnCompUtil.nullCheck(object[72]).trim().length() > 0) {
					carrierMasterEntity.setCarrierName(String.valueOf(TnCompUtil.nullCheck(object[72])));
				}
				if (TnCompUtil.nullCheck(object[73]).trim().length() > 0) {
					employerAddressEntity
							.setAddressId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[73]))));
				}
				if (TnCompUtil.nullCheck(object[74]).trim().length() > 0) {
					tpaMasterAddressEntity
							.setAddressId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[74]))));
				}
				if (TnCompUtil.nullCheck(object[75]).trim().length() > 0) {
					stateMasterEntity.setStateCode((String.valueOf(TnCompUtil.nullCheck(object[75]))));
				}
				if (TnCompUtil.nullCheck(object[76]).trim().length() > 0) {
					carrierAddressEntity
							.setCarrierAddrId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[76]))));
				}
				if (TnCompUtil.nullCheck(object[77]).trim().length() > 0) {
					cmIndividualRegisterEntity
							.setIndividualRegisterID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[77]))));
				}
				if (TnCompUtil.nullCheck(object[78]).trim().length() > 0) {
					employerAddressEntity
							.setEmployerId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[78]))));
				}
				if (TnCompUtil.nullCheck(object[79]).trim().length() > 0) {
					employerMasterEntity
							.setEmployerId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[79]))));
				}
				if (TnCompUtil.nullCheck(object[80]).trim().length() > 0) {
					cmNotificationEntity
							.setCmNotificationId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[80]))));
				}
				if (TnCompUtil.nullCheck(object[81]).trim().length() > 0) {
					carrierMasterEntity.setCarrierId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[81]))));
				}
				if (TnCompUtil.nullCheck(object[82]).trim().length() > 0) {
					employerLocationEntity
							.setLocationId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[82]))));
				}

				cmNotificationWorkList.setInjuryEntity(injuryEntity);
				cmNotificationWorkList.setClaimantMasterEntity(claimantMasterEntity);
				cmNotificationWorkList.setEmployerAddressEntity(employerAddressEntity);
				cmNotificationWorkList.setEmployerMasterEntity(employerMasterEntity);
				cmNotificationWorkList.setStateMasterEntity(stateMasterEntity);
				cmNotificationWorkList.setCarrierAddressEntity(carrierAddressEntity);
				cmNotificationWorkList.setTpaMasterAddressEntity(tpaMasterAddressEntity);
				cmNotificationWorkList.setCmNotificationEntity(cmNotificationEntity);
				cmNotificationWorkList.setCmIndividualRegisterEntity(cmIndividualRegisterEntity);
				cmNotificationWorkList.setCmProviderRegisterEntity(CMPrvrRegistrationEntity);
				cmNotificationWorkList.setCmAdditionalDetailsEntity(cmAdditionalDetailsEntity);
				cmNotificationWorkList.setCarrierMasterEntity(carrierMasterEntity);
				cmNotificationWorkList.setEmployerLocationEntity(employerLocationEntity);

				cmNotificationList.add(cmNotificationWorkList);

			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			closeSession(newSession);
			log.error(
					"ClaimsHistoryInquiryDaoImpl::getClaimsHistoryInquiryMainSearchList => Unable to fetch ClaimsHistoryInquiryMain List: "
							+ ex);
			throw new ApplicationException(messageUtil.message("clmHstInqMainlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmNotificationList;

	}

	@Override
	public List<CMRegistration> getCMRegistrationSearchEntity(CMRegistration request)
			throws ApplicationException {
		List<CMRegistration> results = new ArrayList<CMRegistration>();
		Session newSession = null;

		try {
			log.info("getNotificationsEntity start");
			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					"select indv.CM_INDV_RGST_ID, indv.RGST_STA, indv.INDV_FRST_NME, indv.TTL, indv.LIC_NBR, indv.LIC_TYP, indv.EXPR_DTE, indv.PRO, cut.CM_PRVR_CO_NME from TNC_CUT_CM_INDV_RGST_H indv join TNC_CUT_CM_PRVR_RGST cut on cut.CM_PRVR_RGST_ID = indv.CM_PRVR_RGST_ID");

			log.info(sbQuery.toString());

			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> requestObjects = (List<Object[]>) query.list();

			log.info("query got successs");
			newSession.getTransaction().commit();

			for (Object[] object : requestObjects) {
				CMRegistration entity = new CMRegistration();
				entity.setRgstnbr(TnCompUtil.nullCheck(object[0]));
				entity.setRgststa(TnCompUtil.nullCheck(object[1]));
				entity.setIndvfirstname(TnCompUtil.nullCheck(object[2]));
				entity.setTtl(TnCompUtil.nullCheck(object[3]));
				entity.setLicnbr(TnCompUtil.nullCheck(object[4]));
				entity.setLictyp(TnCompUtil.nullCheck(object[5]));
				if (null != object[6]) {
					entity.setExpDate((Date) object[6]);
				}
				entity.setPro(TnCompUtil.nullCheck(object[7]));
				entity.setCmprvrconme(TnCompUtil.nullCheck(object[8]));
				log.info("============================== classsss ");
				results.add(entity);
			}

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCMRegistrationSearchEntity => Unable to create/update scheduling: "
					+ ex);
			throw new ApplicationException(messageUtil.message("crt.scheduling.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return results;
	}

	@Override
	public List<CMRegistration> getCMRegistrationDetails(String request) throws ApplicationException {
		List<CMRegistration> results = new ArrayList<CMRegistration>();
		Session newSession = null;

		try {
			log.info("getCMRegistrationDetails start");
			newSession = getSession();
			newSession.beginTransaction();

			Query query = getSession().createSQLQuery(
					"select indv.CM_INDV_RGST_ID, indv.RGST_STA,indv.SSN, indv.INDV_FRST_NME, indv.TTL,indv.JOB_TTL, indv.LIC_NBR, indv.EXPR_DTE,indv.INDV_MID_INIT, indv.INDV_LAST_NME, indv.CMPT_ST,indv.DTE_FORM_RCV, indv.CMNT, indv.SIG_IND,cut.CM_PRVR_CO_NME, cut.STR_1, cut.STR_2, cut.CTY, cut.ST,cut.ZIP1,cut.ZIP2, cut.PHNE_NBR, cut.FAX_NBR,cut.EMAIL, cut.RGST_NBR,indv.PRO,indv.LIC_TYP,indv.PRVR_SLF_CTRCT from TNC_CUT_CM_INDV_RGST_H indv join TNC_CUT_CM_PRVR_RGST cut on cut.CM_PRVR_RGST_ID = indv.CM_PRVR_RGST_ID and indv.CM_INDV_RGST_ID =:CMINDVRGSTID");
			query.setParameter("CMINDVRGSTID", request);

			// Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> requestObjects = (List<Object[]>) query.list();

			log.info("query got successs");
			newSession.getTransaction().commit();

			for (Object[] object : requestObjects) {
				CMRegistration entity = new CMRegistration();
				entity.setCmindvrgstid(TnCompUtil.nullCheck(object[0]));
				entity.setRgststa(TnCompUtil.nullCheck(object[1]));
				entity.setSsn(TnCompUtil.nullCheck(object[2]));
				entity.setIndvfirstname(TnCompUtil.nullCheck(object[3]));
				entity.setTtl(TnCompUtil.nullCheck(object[4]));
				entity.setJobttl(TnCompUtil.nullCheck(object[5]));
				entity.setLicnbr(TnCompUtil.nullCheck(object[6]));
				if (null != object[7]) {
					entity.setExpDate((Date) object[7]);
				}
				entity.setIndvmidinit(TnCompUtil.nullCheck(object[8]));
				entity.setIndvlastnme(TnCompUtil.nullCheck(object[9]));
				entity.setCmptst(TnCompUtil.nullCheck(object[10]));
				if (null != object[11]) {
					entity.setDteformrcv((Date) object[11]);
				}
				entity.setCmnt(TnCompUtil.nullCheck(object[12]));
				entity.setSigind(TnCompUtil.nullCheck(object[13]));
				entity.setCmprvrconme(TnCompUtil.nullCheck(object[14]));
				entity.setStr1(TnCompUtil.nullCheck(object[15]));
				entity.setStr2(TnCompUtil.nullCheck(object[16]));
				entity.setCty(TnCompUtil.nullCheck(object[17]));
				entity.setSt(TnCompUtil.nullCheck(object[18]));
				entity.setZip1(TnCompUtil.nullCheck(object[19]));
				entity.setZip2(TnCompUtil.nullCheck(object[20]));
				entity.setPhnenbr(TnCompUtil.nullCheck(object[21]));
				entity.setFaxnbr(TnCompUtil.nullCheck(object[22]));
				entity.setEmail(TnCompUtil.nullCheck(object[23]));
				entity.setRgstnbr(TnCompUtil.nullCheck(object[24]));
				entity.setPro(TnCompUtil.nullCheck(object[25]));
				entity.setLictyp(TnCompUtil.nullCheck(object[26]));
				entity.setPrvrslfctrct(TnCompUtil.nullCheck(object[27]));

				log.info("============================== classsss ");
				results.add(entity);
			}

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCMRegistrationDetails => Unable to create/update scheduling: " + ex);
			throw new ApplicationException(messageUtil.message("crt.scheduling.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return results;
	}

	@Override
	public List<CMRegistration> getCMRegistrationSave(CMRegistration request) throws ApplicationException {
		List<CMRegistration> results = new ArrayList<CMRegistration>();
		Session newSession= null;

		try {		
			newSession = getSession();
			newSession.beginTransaction();	

			Query query;
			// Query query1;
			if ("New".equalsIgnoreCase(request.getAction())) {	
				Random newrandom = new Random();
				request.setCmprvrrgstid(newrandom.toString());
				query = getSession().createSQLQuery("INSERT INTO TNC_CUT_CM_INDV_RGST_H (CM_INDV_RGST_ID, RGST_STA, SSN) " 
				+ "VALUES "
				+ "(:CMINDVRGSTID, :RGSTSTA, :SSN)");
				// query = getSession().createSQLQuery("INSERT INTO TNC_CUT_CM_INDV_RGST_H (CM_INDV_RGST_ID, RGST_STA, SSN, INDV_FRST_NME, TTL, JOB_TTL, LIC_NBR, INDV_MID_INIT, INDV_LAST_NME, CMPT_ST, CMNT, SIG_IND, PRO, LIC_TYP, PRVR_SLF_CTRCT, CM_PRVR_RGST_ID) " 
				// + "VALUES "
				// + "(:CMINDVRGSTID, :RGSTSTA, :SSN, :INDVFRSTNME, :TTL, :JOBTTL, :LICNBR, :INDVMIDINIT, :INDVLASTNME, :CMPTST,  :CMNT, :SIGIND, :PRO, :LICTYP, :PRVRSLFCTRCT, :CMPRVRRGSTID)");

				// query1 = getSession().createSQLQuery("INSERT INTO TNC_CUT_CM_PRVR_RGST (CM_PRVR_CO_NME, STR_1, STR_2, CTY, ST, ZIP1,ZIP2, PHNE_NBR, FAX_NBR, EMAIL, GST_NBR, CM_PRVR_RGST_ID, CM_INDV_RGST_ID) "
				// + "VALUES "
				// + "(:CMPRVRCONME, :STR1, :STR2, :CTY, :ST, :ZIP1, :ZIP2, :PHNENBR, :FAXNBR, :EMAIL, :GSTNBR, :CMPRVRRGSTID, :CMINDVRGSTID)");

			} else {
				query = getSession().createSQLQuery("UPDATE TNC_CUT_CM_INDV_RGST_H  SET RGST_STA = :RGSTSTA, SSN =:SSN, INDV_FRST_NME = :INDVFRSTNME, TTL = :TTL, JOB_TTL = :JOBTTL, LIC_NBR = :LICNBR, EXPR_DTE = :EXPRDTE, INDV_MID_INIT = :INDVMIDINIT, INDV_LAST_NME = :INDVLASTNME, CMPT_ST = :CMPTST, DTE_FORM_RCV = :DTEFORMRCV, CMNT = :CMNT, SIG_IND = :SIGIND, PRO = :PRO, LIC_TYP = :LICTYP, PRVR_SLF_CTRCT = :PRVRSLFCTRCT WHERE CM_PRVR_RGST_ID = :CMPRVRRGSTID AND CM_INDV_RGST_ID= :CMINDVRGSTID" );

               //query1 = getSession().createSQLQuery("UPDATE INTO TNC_CUT_CM_PRVR_RGST SET CM_PRVR_CO_NME = :CMPRVRCONME, STR_1 = :STR1, STR_2 = :STR2, CTY = :CTY, ST = :ST, ZIP1 = :ZIP1, ZIP2 = :ZIP2, PHNE_NBR = :PHNENBR, FAX_NBR = :FAXNBR, EMAIL = :EMAIL, GST_NBR = :GSTNBR, CM_PRVR_RGST_ID = :CMPRVRRGSTID, CM_INDV_RGST_ID = :CMINDVRGSTID");
			}

			// query.setParameter("CMINDVRGSTID", Integer.parseInt(request.getCmindvrgstid()));
			query.setParameter("CMINDVRGSTID", 2299002);
			query.setParameter("RGSTSTA", Integer.parseInt(request.getRgststa()));
			// query.setParameter("SSN", request.getSsn());

			query.setParameter("SSN", Integer.parseInt(request.getSsn()));

			query.setParameter("INDVFRSTNME", request.getIndvfirstname());
			// query.setParameter("TTL", request.getTtl());
			// query.setParameter("JOBTTL", request.getJobttl());
			// query.setParameter("LICNBR", request.getLicnbr());

			// query.setParameter("EXPRDTE", request.getExpDate());
			// query.setParameter("EXPRDTE", null);

			// query.setParameter("INDVMIDINIT", request.getIndvmidinit());
			// query.setParameter("INDVLASTNME", request.getIndvmidinit());
			// query.setParameter("CMPTST", request.getCmptst());

			// query.setParameter("DTEFORMRCV", request.getDteformrcv());
			// query.setParameter("DTEFORMRCV", null);

			// query.setParameter("CMNT", request.getCmnt());
			// query.setParameter("SIGIND", request.getSigind());
			// query.setParameter("PRO", request.getPro());
			// query.setParameter("LICTYP", request.getLictyp());
			// query.setParameter("PRVRSLFCTRCT", request.getPrvrslfctrct());
			// query.setParameter("CMPRVRRGSTID", request.getCmprvrrgstid());


			// query1.setParameter("CMPRVRCONME", request.getCmprvrconme());
			// query1.setParameter("STR1", request.getStr1());
			// query1.setParameter("STR2", request.getStr2());
			// query1.setParameter("CTY", request.getCty());
			// query1.setParameter("ST", request.getSt());
			// query1.setParameter("ZIP1", request.getZip1());
			// query1.setParameter("ZIP2", request.getZip2());
			// query1.setParameter("PHNENBR", request.getPhnenbr());
			// query1.setParameter("FAXNBR", request.getFaxnbr());
			// query1.setParameter("EMAIL", request.getEmail());
			// query1.setParameter("GSTNBR", request.getRgstnbr());
			// query1.setParameter("CMINDVRGSTID", request.getCmindvrgstid());
			// query1.setParameter("CMPRVRRGSTID", request.getCmprvrrgstid());
							
			query.executeUpdate();
			// query1.executeUpdate();
			newSession.getTransaction().commit();
			
		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCMRegistrationSaveorUpdateorUpdate => Unable to create/update scheduling: " + ex);
			throw new ApplicationException(messageUtil.message("crt.scheduling.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return results;
	}

	private static final Map<String, String[]> FETCH_CODES_INQUIRY = new HashMap<String, String[]>();
	static {
		FETCH_CODES_INQUIRY.put("ICD-9",
				new String[] { " select DIAG_CDE_CH,DIAG_DESC from TNC_CUT_DIAGNOSIS_ICD9_MASTER ",
						" UPPER(DIAG_CDE_CH) like '%%%s%%' ", " UPPER(DIAG_DESC) like '%%%s%%' " });
		FETCH_CODES_INQUIRY.put("ICD-10",
				new String[] { " select DIAG_CDE_CH_10, DIAG_FULL_DESC from TNC_CUT_DIAGNOSIS_ICD10_MASTER ",
						" UPPER(DIAG_CDE_CH_10) like '%%%s%%' ", " UPPER(DIAG_FULL_DESC) like '%%%s%%' " });
		FETCH_CODES_INQUIRY.put("CPT", new String[] { " select CPT_CDE, PROC_DESC from TNC_CUT_PROCEDURE_CPT_MASTER ",
				" CPT_CDE = %s ", " UPPER(PROC_DESC) like '%%%s%%' " });
	}

	// As per below query we got value for CM & CMA
	// select * from TNC_GET_STATUS_DESC where TBL_NME = 'TNC_CUT_CM_INDV_RGST_H'
	// 0 CASE MANAGER
	// 1 CASE MANAGER ASSISTANT
	// WHERE TTL =
	@SuppressWarnings("unchecked")
	private Map<Short, String> fetchRegStatusList(Session newSession) throws ApplicationException {
		Map<Short, String> results = new HashMap<Short, String>();

		try {
			log.info("fetchRegStatusList start");
			Query query = newSession.createSQLQuery(FETCH_REG_STATUS);
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					results.put(Short.parseShort(TnCompUtil.nullCheck(dataRow[0])),
							TnCompUtil.nullCheck(dataRow[1]).trim());
				}
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchRegStatusList => Unable to get list: ", ex);
			throw new ApplicationException(messageUtil.message("crt.scheduling.save.error"), ex);
		} finally {
			log.info("fetchRegStatusList ends ");
		}
		return results;
	}

	@SuppressWarnings("unchecked")
	@Override
	public CMStatusOverride fetchCMPRegDetails() throws ApplicationException {
		CMStatusOverride results = new CMStatusOverride();
		Session newSession = null;

		try {
			log.info("fetchCMPRegDetails start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(FETCH_CMP_REG);
			List<Object[]> dataRows = (List<Object[]>) query.list();
			List<CMRegStatus> regStatusList = new ArrayList<CMRegStatus>();

			dataRows.stream().forEach(dataRow -> {
				CMRegStatus entity = new CMRegStatus();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					entity.setRgstId(Long.parseLong(TnCompUtil.nullCheck(dataRow[0])));
				}

				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					entity.setRgstSta(Long.parseLong(TnCompUtil.nullCheck(dataRow[1])));
				}
				entity.setRgstNbr(TnCompUtil.nullCheck(dataRow[2]));

				regStatusList.add(entity);
			});

			results.setRegDetailList(regStatusList);
			results.setStatusList(fetchRegStatusList(newSession));

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchCMPRegDetails => Unable to get list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::fetchCMPRegDetails => Unable to get list: ", ex);
		} finally {
			closeSession(newSession);
			log.info("fetchCMPRegDetails ends ");
		}

		return results;
	}

	@Override
	public void updateCMPRegStatus(CMRegStatus regStatus) throws ApplicationException {
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			Query query = newSession.createSQLQuery(UPD_CMP_REG);
			query.setParameter("sts", regStatus.getRgstSta());
			query.setParameter("id", regStatus.getRgstId());
			query.setParameter("nbr", regStatus.getRgstNbr());
			query.executeUpdate();
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			String err = "CaseManagementDaoImpl::updateCMPRegStatus => Unable to save CMPrvrRegistrationEntity : "
					+ " registrationID = " + regStatus.getRgstId() + " registrationNbr = " + regStatus.getRgstNbr();
			log.error(err, ex);
			throw new ApplicationException(err, ex);
		} finally {
			closeSession(newSession);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public CMStatusOverride fetchCMARegDetails() throws ApplicationException {
		CMStatusOverride results = new CMStatusOverride();
		Session newSession = null;

		try {
			log.info("fetchCMARegDetails start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(FETCH_INDV_REG);
			List<Object[]> dataRows = (List<Object[]>) query.list();
			List<CMRegStatus> regStatusList = new ArrayList<CMRegStatus>();

			dataRows.stream().forEach(dataRow -> {
				CMRegStatus entity = new CMRegStatus();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					entity.setRgstId(Long.parseLong(TnCompUtil.nullCheck(dataRow[0])));
				}

				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					entity.setRgstSta(Long.parseLong(TnCompUtil.nullCheck(dataRow[1])));
				}
				entity.setRgstNbr(TnCompUtil.nullCheck(dataRow[2]));
				entity.setComments(TnCompUtil.nullCheck(dataRow[3]));

				regStatusList.add(entity);
			});

			results.setRegDetailList(regStatusList);
			results.setStatusList(fetchRegStatusList(newSession));

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchCMARegDetails => Unable to get list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::fetchCMARegDetails => Unable to get list: ", ex);
		} finally {
			closeSession(newSession);
			log.info("fetchCMARegDetails ends ");
		}

		return results;
	}

	@Override
	public void updateCMARegStatus(CMRegStatus regStatus) throws ApplicationException {
		Session newSession = null;
		try {

			newSession = getSession();
			newSession.beginTransaction();

			Query query = newSession.createSQLQuery(UPD_INDV_REG);
			query.setParameter("sts", regStatus.getRgstSta());
			query.setParameter("cmt", regStatus.getComments());
			query.setParameter("id", regStatus.getRgstId());
			query.setParameter("nbr", regStatus.getRgstNbr());
			query.executeUpdate();
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			String err = "CaseManagementDaoImpl::updateCMARegStatus => Unable to save CMIndividualEntity : "
					+ " registrationID = " + regStatus.getRgstId() + " registrationNbr = " + regStatus.getRgstNbr();
			log.error(err, ex);
			throw new ApplicationException(err, ex);
		} finally {
			closeSession(newSession);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public CMStatusOverride fetchURPRegDetails() throws ApplicationException {
		CMStatusOverride results = new CMStatusOverride();
		Session newSession = null;

		try {
			log.info("fetchURPRegDetails start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(FETCH_URP_REG);
			List<Object[]> dataRows = (List<Object[]>) query.list();
			List<CMRegStatus> regStatusList = new ArrayList<CMRegStatus>();

			dataRows.stream().forEach(dataRow -> {
				CMRegStatus entity = new CMRegStatus();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					entity.setRgstId(Long.parseLong(TnCompUtil.nullCheck(dataRow[0])));
				}

				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					entity.setRgstSta(Long.parseLong(TnCompUtil.nullCheck(dataRow[1])));
				}
				entity.setRgstNbr(TnCompUtil.nullCheck(dataRow[2]));
				entity.setComments(TnCompUtil.nullCheck(dataRow[3]));

				regStatusList.add(entity);
			});

			results.setRegDetailList(regStatusList);
			results.setStatusList(fetchRegStatusList(newSession));

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchURPRegDetails => Unable to get list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::fetchURPRegDetails => Unable to get list: ", ex);
		} finally {
			closeSession(newSession);
			log.info("fetchURPRegDetails ends ");
		}

		return results;
	}

	public List<CMPrvrRegistrationEntity> getCMProviderNameANdIds(Long cmNotificationId) throws ApplicationException {
		List<CMPrvrRegistrationEntity> cmPrvrRegistrationEntityList = new ArrayList<CMPrvrRegistrationEntity>();
		Session newSession = null;

		try {
			log.info("getCMProviderNameANdIds start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(
					"SELECT DISTINCT CM_PRVR_CO_NME,RGST_NBR FROM tnc_cut_cm_prvr_rgst where RGST_STA in (SELECT RGST_STA FROM tnc_cut_cm_indv_rgst_h where CM_INDV_RGST_ID=(select CM_INDV_RGST_ID from tnc_cut_cm_notification_h where cm_note_id ='"
							+ cmNotificationId + "'))");
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				CMPrvrRegistrationEntity cmPrvrRegistrationEntity = new CMPrvrRegistrationEntity();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					cmPrvrRegistrationEntity.setProviderCompanyName(TnCompUtil.nullCheck(dataRow[0]));
				}

				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					cmPrvrRegistrationEntity.setRegistrationNbr((TnCompUtil.nullCheck(dataRow[1])));
				}

				cmPrvrRegistrationEntityList.add(cmPrvrRegistrationEntity);
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCMProviderNameANdIds => Unable to get list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::getCMProviderNameANdIds => Unable to get list: ",
					ex);
		} finally {
			closeSession(newSession);
			log.info("getCMProviderNameANdIds ends ");
		}

		return cmPrvrRegistrationEntityList;
	}

	public List<CMNotificationInsurerClaim> getInsurerCarrierDetails(String insurerClaimId)
			throws ApplicationException {
		List<CMNotificationInsurerClaim> cmNotificationInsurerClaimList = new ArrayList<CMNotificationInsurerClaim>();
		Session newSession = null;

		try {
			log.info("getInsurerCarrierDetails start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(
					"select tnc_cot_carrier.CARR_NME,tnc_cot_carrier_address.str1,tnc_cot_carrier_address.str2,tnc_cot_carrier.CARR_ID from tnc_cot_carrier,tnc_cot_carrier_address where tnc_cot_carrier.CARR_ID=tnc_cot_carrier_address.CARR_ID and \r\n"
							+ "tnc_cot_carrier.carr_id in (select CARR_ID from TNC_CLT_INJURY where INSR_CLM_NBR='"
							+ insurerClaimId + "')\r\n"
							+ "and tnc_cot_carrier_address.CARR_ADDR_ID  in (select CARR_ADDR_ID from TNC_CLT_INJURY where INSR_CLM_NBR='"
							+ insurerClaimId + "')");
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				CMNotificationInsurerClaim cmNotificationInsurerClaim = new CMNotificationInsurerClaim();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					cmNotificationInsurerClaim.setInsurerCarrierName(TnCompUtil.nullCheck(dataRow[0]));
				}

				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					cmNotificationInsurerClaim.setInsurerCarrierAddress((TnCompUtil.nullCheck(dataRow[1])));
				}

				if (TnCompUtil.nullCheck(dataRow[3]).trim().length() > 0) {
					cmNotificationInsurerClaim.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(dataRow[3])));
				}

				cmNotificationInsurerClaimList.add(cmNotificationInsurerClaim);
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getInsurerCarrierDetails => Unable to get list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::getInsurerCarrierDetails => Unable to get list: ",
					ex);
		} finally {
			closeSession(newSession);
			log.info("getInsurerCarrierDetails ends ");
		}

		return cmNotificationInsurerClaimList;
	}

	public List<CMThresholdEntity> getCMInstitutedReasonsDropdown(String insurerClaimId) throws ApplicationException {
		List<CMThresholdEntity> cmThresholdEntityList = new ArrayList<CMThresholdEntity>();
		Session newSession = null;

		try {
			log.info("getCMInstitutedReasonsDropdown start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(
					"select DISTINCT TNC_CUT_THRLD.TRHLD_ID,TNC_CUT_THRLD.TRHLD_DESC from TNC_CUT_CM_NOTIFICATION_D,TNC_CUT_CM_NOTIFICATION_H,TNC_CUT_THRLD where "
					+ " TNC_CUT_CM_NOTIFICATION_D.CM_NOTE_ID=TNC_CUT_CM_NOTIFICATION_H.CM_NOTE_ID  and TNC_CUT_THRLD.TRHLD_TYP='0'");
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				CMThresholdEntity cmThresholdEntity = new CMThresholdEntity();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					cmThresholdEntity.setThresholdId(Long.parseLong(TnCompUtil.nullCheck(dataRow[0])));
				}

				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					cmThresholdEntity.setThresholdDescription((TnCompUtil.nullCheck(dataRow[1])));
				}

				cmThresholdEntityList.add(cmThresholdEntity);
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCMInstitutedReasonsDropdown => Unable to get list: ", ex);
			throw new ApplicationException(
					"CasemanagementDaoImpl::getCMInstitutedReasonsDropdown => Unable to get list: ", ex);
		} finally {
			closeSession(newSession);
			log.info("getInsurerCarrierDetails ends ");
		}

		return cmThresholdEntityList;
	}

	public List<CMThresholdEntity> getCMInstitutedReasonsByNoteId(String cmNoteId) throws ApplicationException {
		List<CMThresholdEntity> cmThresholdEntityList = new ArrayList<CMThresholdEntity>();
		Session newSession = null;

		try {
			log.info("getCMInstitutedReasonsByNoteId start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(
					"select TRHLD_ID,TRHLD_DESC,TRHLD_TYP from TNC_CUT_THRLD where TRHLD_ID in (select TRHLD_ID from TNC_CUT_CM_NOTIFICATION_D,TNC_CUT_CM_NOTIFICATION_H where \r\n"
							+ "TNC_CUT_CM_NOTIFICATION_H.CM_NOTE_ID=TNC_CUT_CM_NOTIFICATION_D.CM_NOTE_ID   and  TNC_CUT_CM_NOTIFICATION_H.CM_NOTE_ID='"
							+ cmNoteId + "')");
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				CMThresholdEntity cmThresholdEntity = new CMThresholdEntity();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					cmThresholdEntity.setThresholdId(Long.parseLong(TnCompUtil.nullCheck(dataRow[0])));
				}
				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					cmThresholdEntity.setThresholdDescription((TnCompUtil.nullCheck(dataRow[1])));
				}

				if (TnCompUtil.nullCheck(dataRow[2]).trim().length() > 0) {
					cmThresholdEntity.setThresholdType(Long.parseLong(TnCompUtil.nullCheck(dataRow[2])));
				}

				cmThresholdEntityList.add(cmThresholdEntity);
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getCMInstitutedReasonsByNoteId => Unable to get list: ", ex);
			throw new ApplicationException(
					"CasemanagementDaoImpl::getCMInstitutedReasonsByNoteId => Unable to get list: ", ex);
		} finally {
			closeSession(newSession);
			log.info("getCMInstitutedReasonsByNoteId ends ");
		}

		return cmThresholdEntityList;
	}

	public List<CMNotificationClaimHandler> getClaimHandlerDetails(String insurerClaimId) throws ApplicationException {
		List<CMNotificationClaimHandler> cmNotificationClaimHandlerList = new ArrayList<CMNotificationClaimHandler>();
		Session newSession = null;

		try {
			log.info("getClaimHandlerDetails start");
			newSession = getSession();

			Query query = newSession.createSQLQuery(
					"select distinct tnc_cot_tpa.THRD_PARTY_ADM_NME,tnc_cot_tpa_address.str1,tnc_cot_tpa.THRD_PARTY_ADM_ID from tnc_cot_tpa_address,tnc_cot_tpa where \r\n"
							+ " tnc_cot_tpa_address.thrd_party_addr_id in(select thrd_party_addr_id from TNC_CLT_INJURY where INSR_CLM_NBR='"
							+ insurerClaimId + "') and rownum< 10");
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				CMNotificationClaimHandler cmNotificationClaimHandler = new CMNotificationClaimHandler();

				if (TnCompUtil.nullCheck(dataRow[0]).trim().length() > 0) {
					cmNotificationClaimHandler.setClaimHandlerName(TnCompUtil.nullCheck(dataRow[0]));
				}

				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					cmNotificationClaimHandler.setClaimHandlerAddress(TnCompUtil.nullCheck(dataRow[1]));
				}

				if (TnCompUtil.nullCheck(dataRow[2]).trim().length() > 0) {
					cmNotificationClaimHandler.setThirdPartyId(Long.parseLong(TnCompUtil.nullCheck(dataRow[2])));
				}

				cmNotificationClaimHandlerList.add(cmNotificationClaimHandler);
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::getClaimHandlerDetails => Unable to get list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::getClaimHandlerDetails => Unable to get list: ", ex);
		} finally {
			closeSession(newSession);
			log.info("getClaimHandlerDetails ends ");
		}

		return cmNotificationClaimHandlerList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void updateURPRegStatus(CMRegStatus regStatus) throws ApplicationException {
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();

			Query query = newSession.createSQLQuery(UPD_URP_REG);
			query.setParameter("sts", regStatus.getRgstSta());
			query.setParameter("cmt", regStatus.getComments());
			query.setParameter("id", regStatus.getRgstId());
			query.setParameter("nbr", regStatus.getRgstNbr());
			query.executeUpdate();
			/*
			 * List<URPrvrRegistrationHEntity> entityList =
			 * (List<URPrvrRegistrationHEntity>)
			 * newSession.createCriteria(URPrvrRegistrationHEntity.class)
			 * .add(Restrictions.eq("urRegistrationID", regStatus.getRgstId()))
			 * .add(Restrictions.like("urRegistrationNbr", regStatus.getRgstNbr())).list();
			 * 
			 * if(entityList.size() != 1) { String err =
			 * "CaseManagementDaoImpl::updateURPRegStatus => Unable to save URPrvrRegistrationHEntity Since "
			 * + " entityList size is not 1 for registrationID = " + regStatus.getRgstId() +
			 * " registrationNbr = " + regStatus.getRgstNbr(); log.error(err); throw new
			 * ApplicationException(err); }
			 * 
			 * URPrvrRegistrationHEntity entity = entityList.get(0);
			 * entity.setRegisterSTA(regStatus.getRgstSta());
			 * entity.setUrRegistrationNbr(regStatus.getComments());
			 * newSession.update(entity);
			 */
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			String err = "CaseManagementDaoImpl::updateURPRegStatus => Unable to save URPrvrRegistrationHEntity : "
					+ " registrationID = " + regStatus.getRgstId() + " registrationNbr = " + regStatus.getRgstNbr();
			log.error(err, ex);
			throw new ApplicationException(err, ex);
		} finally {
			closeSession(newSession);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CMCodesInquiry> fetchCodesInquiry(CMCodesInquiry codesInq) throws ApplicationException {
		List<CMCodesInquiry> results = new ArrayList<CMCodesInquiry>();
		Session newSession = null;

		try {
			log.info("fetchCodesInquiry start");
			newSession = getSession();
			String[] querySet = FETCH_CODES_INQUIRY.get(codesInq.getCodeType().toUpperCase());
			String sql = querySet[0];
			String whereAnd = " WHERE ";
			if (!StringUtils.isEmpty(codesInq.getCode())) {
				sql += whereAnd + String.format(querySet[1], codesInq.getCode().replaceAll("'", "''").toUpperCase());
				whereAnd = " AND ";
			}
			if (!StringUtils.isEmpty(codesInq.getDescription())) {
				sql += whereAnd
						+ String.format(querySet[2], codesInq.getDescription().replaceAll("'", "''").toUpperCase());
				whereAnd = " AND ";
			}

			Query query = newSession.createSQLQuery(sql + " FETCH FIRST 101 ROWS ONLY ");
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				CMCodesInquiry entity = new CMCodesInquiry();

				entity.setCode(TnCompUtil.nullCheck(dataRow[0]));
				entity.setDescription(TnCompUtil.nullCheck(dataRow[1]));
				results.add(entity);
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchCodesInquiry => Unable to get list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::fetchCodesInquiry => Unable to get list: ", ex);
		} finally {
			closeSession(newSession);
			log.info("fetchCodesInquiry ends ");
		}

		return results;
	}

	private static final String FETCH_Prvr_Reg = "SELECT CM_PRVR_RGST_ID,   " + "         RGST_NBR,   "
			+ "         RGST_STA,   " + "         CM_PRVR_CO_NME,   " + "         STR_1,   " + "         STR_2,   "
			+ "         CTY,   " + "         ST,   " + "         ZIP1,   " + "         ZIP2,   "
			+ "         PHNE_NBR,   " + "         FAX_NBR,   " + "   		 EMAIL,   " + "         SIG_IND,   "
			+ "         CMNT,   " + "         DTE_FORM_RCV,   " + "         CLOS_DTE  "
			+ "    FROM TNC_CUT_CM_PRVR_RGST  ";

	@Override
	public List<CMPrvrRegistrationEntity> fetchPrvrReg(CMPrvrRegistrationEntity request) throws ApplicationException {
		List<CMPrvrRegistrationEntity> results = new ArrayList<CMPrvrRegistrationEntity>();
		Session newSession = null;

		try {
			log.info("fetchPrvrReg start");
			newSession = getSession();
			StringBuilder sbQuery = new StringBuilder(FETCH_Prvr_Reg);
			String whereAnd = " WHERE ";

			if (request.getRegisterSTA() != null) {
				sbQuery.append(whereAnd).append(" RGST_STA = ").append(request.getRegisterSTA());
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getCity())) {
				sbQuery.append(whereAnd).append(" UPPER(CTY) like '%").append(request.getCity().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getRegistrationNbr())) {
				sbQuery.append(whereAnd).append(" UPPER(RGST_NBR) like '%")
						.append(request.getRegistrationNbr().toUpperCase()).append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getProviderCompanyName())) {
				sbQuery.append(whereAnd).append(" UPPER(CM_PRVR_CO_NME) like '%")
						.append(request.getProviderCompanyName().toUpperCase()).append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getState())) {
				sbQuery.append(whereAnd).append(" UPPER(ST) like '%").append(request.getState().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}

			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> requestObjects = (List<Object[]>) query.list();

			for (Object[] object : requestObjects) {
				CMPrvrRegistrationEntity entity = new CMPrvrRegistrationEntity();

				entity.setRegistrationID(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				entity.setRegistrationNbr(TnCompUtil.nullCheck(object[1]));
				entity.setRegisterSTA(Long.parseLong(TnCompUtil.nullCheck(object[2])));
				entity.setProviderCompanyName(TnCompUtil.nullCheck(object[3]));
				entity.setStreet1(TnCompUtil.nullCheck(object[4]));
				entity.setStreet2(TnCompUtil.nullCheck(object[5]));
				entity.setCity(TnCompUtil.nullCheck(object[6]));
				entity.setState(TnCompUtil.nullCheck(object[7]));

				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					entity.setZip1(Long.parseLong(TnCompUtil.nullCheck(object[8])));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					entity.setZip2(Long.parseLong(TnCompUtil.nullCheck(object[9])));
				}

				entity.setOfficePhoneNbr(TnCompUtil.nullCheck(object[10]));
				entity.setFaxNbr(TnCompUtil.nullCheck(object[11]));
				entity.setEmail(TnCompUtil.nullCheck(object[12]));

				if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
					entity.setSigInd(Long.parseLong(TnCompUtil.nullCheck(object[13])));
				}

				entity.setCmnt(TnCompUtil.nullCheck(object[14]));

				if (null != object[15]) {
					entity.setDateFormRecieved((Date) object[15]);
				}

				if (null != object[16]) {
					entity.setCloseDate((Date) object[16]);
				}

				results.add(entity);
			}

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchPrvrReg => Unable to fetch list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::fetchPrvrReg => Unable to fetch list: ", ex);
		} finally {
			closeSession(newSession);
		}
		return results;
	}

	@Override
	public CMPrvrRegistrationEntity savePrvrReg(CMPrvrRegistrationEntity request) throws ApplicationException {
		Session newSession = null;

		if (request.getRegistrationID() == null || request.getRegistrationID() == 0) {
			request.setUserId(UserUtil.getUserId());
			request.setDateCreated(new Date());
		} else {
			request.setLastUpdatedBy(UserUtil.getUserId());
			request.setLastUpdatedDate(new Date());
		}

		try {
			newSession = getSession();
			newSession.beginTransaction();
			newSession.saveOrUpdate(request);
			newSession.getTransaction().commit();
			return request;
		} catch (Exception ex) {
			String err = "CaseManagementDaoImpl::savePrvrReg => Unable to save CMPrvrRegistrationEntity : ";
			log.error(err, ex);
			throw new ApplicationException(err, ex);
		} finally {
			closeSession(newSession);
		}
	}

	public void createOrUpdateCMNotificationEntity(CMNotificationEntity cmNotificationHistoryEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("createOrUpdateCMNotificationEntity => CMNotificationEntity data="
					+ cmNotificationHistoryEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			
			List<CMNotificationEntity> cMNotificationEntityList = null;
			if (cmNotificationHistoryEntity.getAction().equalsIgnoreCase("New")) {
				
				Long claimTrnNumberSeq=getNewClaimTranNumber();
				Long providerRegisterIdSeq=getCMPrvrRegistrationSeq();
				Long indvRegisterIdSeq=getCMIndividualRegisterSeq();
				saveInjuryEntity(claimTrnNumberSeq);
				saveCMPrvrRegistrationEntity(providerRegisterIdSeq);
				saveIndividualRegisterEntity(indvRegisterIdSeq);
				cmNotificationHistoryEntity.setCmNotificationId( getCMNotificationSeq());
				cmNotificationHistoryEntity.setClaimTranNumber(claimTrnNumberSeq);
				cmNotificationHistoryEntity.setCmPrvrRgstId(providerRegisterIdSeq);
				cmNotificationHistoryEntity.setCmIndvRgstId(indvRegisterIdSeq);
				cmNotificationHistoryEntity.setUserId(UserUtil.getUserId());
				cmNotificationHistoryEntity.setCreatedDate(newDate);
				cmNotificationHistoryEntity.setLastUpdatedDate(newDate);
				newSession.save(cmNotificationHistoryEntity);
				newSession.getTransaction().commit(); 	
				
			} else if (cmNotificationHistoryEntity.getAction().equalsIgnoreCase("EDIT")) {
				newSession.beginTransaction();
				cMNotificationEntityList = (List<CMNotificationEntity>) newSession
						.createCriteria(CMNotificationEntity.class)
						.add(Restrictions.eq("cmNotificationId", cmNotificationHistoryEntity.getCmNotificationId()))
						.list();
				CMNotificationEntity cMNotificationEntity = cMNotificationEntityList.get(0);
				cMNotificationEntity.setThresholdComments(cmNotificationHistoryEntity.getThresholdComments());
				cMNotificationEntity.setRefDate(cmNotificationHistoryEntity.getRefDate());
				cMNotificationEntity.setDateFceMtg(cmNotificationHistoryEntity.getDateFceMtg());
				cMNotificationEntity.setDateStReceived(cmNotificationHistoryEntity.getDateStReceived());
				cMNotificationEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(cMNotificationEntity);
				newSession.getTransaction().commit(); // CMIndividualRegisterEntity
			}

			
		} catch (Exception ex) {

			log.error(":createOrUpdateCMNotificationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMNotificationEntity error", ex);
		} finally {
			closeSession(newSession);
		}

	}

	private void saveCMNotification(CMNotificationEntity cmNotificationHistoryEntity,Long claimTrnNumberSeq,Long providerRegisterIdSeq,Long indvRegisterIdSeq)throws ApplicationException {
		Date newDate = new Date();
		Session newSession = null;
		try {
			log.info("createOrUpdateCMNotificationEntity => CMNotificationEntity data="
					+ cmNotificationHistoryEntity.toString());

			newSession = getSession();
			newSession.beginTransaction();
			cmNotificationHistoryEntity.setCmNotificationId( getCMNotificationSeq());
			cmNotificationHistoryEntity.setClaimTranNumber(claimTrnNumberSeq);
			cmNotificationHistoryEntity.setCmPrvrRgstId(providerRegisterIdSeq);
			cmNotificationHistoryEntity.setCmIndvRgstId(indvRegisterIdSeq);
			cmNotificationHistoryEntity.setUserId(UserUtil.getUserId());
			cmNotificationHistoryEntity.setCreatedDate(newDate);
			cmNotificationHistoryEntity.setLastUpdatedDate(newDate);
			newSession.save(cmNotificationHistoryEntity);
			newSession.getTransaction().commit(); 
		} catch (Exception ex) {

			log.error(":createOrUpdateCMNotificationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMNotificationEntity error", ex);
		} finally {
			closeSession(newSession);
		}

	}
	private void saveInjuryEntity(Long claimTrnNumberSeq)throws ApplicationException {
		Date newDate = new Date();
		Session newSession = null;
		try {
			log.info("createOrUpdateCMNotificationEntity => saveInjuryEntity data="+ claimTrnNumberSeq);

			newSession = getSession();
			newSession.beginTransaction();
			InjuryEntity injuryEntity=new InjuryEntity();
			injuryEntity.setCreatedDate(newDate);
			injuryEntity.setClaimTranNumber(claimTrnNumberSeq);
			newSession.save(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {

			log.error(":createOrUpdateCMNotificationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMNotificationEntity error", ex);
		} finally {
			closeSession(newSession);
		}

	}
	
	private void saveIndividualRegisterEntity(Long indvRegisterIdSeq)throws ApplicationException {
		Date newDate = new Date();
		Session newSession = null;
		try {
			log.info("createOrUpdateCMNotificationEntity => saveInjuryEntity data="+ indvRegisterIdSeq);

			newSession = getSession();
			newSession.beginTransaction();
			CMIndividualRegisterEntity cmIndividualRegisterEntity=new CMIndividualRegisterEntity();
			cmIndividualRegisterEntity.setIndividualRegisterID(indvRegisterIdSeq);
			cmIndividualRegisterEntity.setRegisterSTA(1);
			cmIndividualRegisterEntity.setLastUpdatedDate(newDate);
			cmIndividualRegisterEntity.setDateFormRecieved(newDate);
			cmIndividualRegisterEntity.setUserId(UserUtil.getUserId());
			cmIndividualRegisterEntity.setDateCreated(new Date());
			newSession.save(cmIndividualRegisterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {

			log.error(":createOrUpdateCMNotificationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMNotificationEntity error", ex);
		} finally {
			closeSession(newSession);
		}

	}
	private void saveCMPrvrRegistrationEntity(Long providerRegisterIdSeq)throws ApplicationException {
		Date newDate = new Date();
		Session newSession = null;
		try {
			log.info("createOrUpdateCMNotificationEntity => saveInjuryEntity data="+ providerRegisterIdSeq);

			newSession = getSession();
			newSession.beginTransaction();
			CMPrvrRegistrationEntity CMPrvrRegistrationEntity=new CMPrvrRegistrationEntity();
			CMPrvrRegistrationEntity.setRegistrationID(providerRegisterIdSeq);
			CMPrvrRegistrationEntity.setRegisterSTA(1l);
			CMPrvrRegistrationEntity.setDateFormRecieved(newDate);
			CMPrvrRegistrationEntity.setLastUpdatedDate(newDate);
			newSession.save(CMPrvrRegistrationEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {

			log.error(":saveCMPrvrRegistrationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create saveCMPrvrRegistrationEntity error", ex);
		} finally {
			closeSession(newSession);
		}

	}

	private void saveCMNotificationDetail(Long seqNotificationId) throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		try {
			log.info("saveCMNotificationDetail => CMNotificationDetailsEntity");
			newSession = getSession();
			newSession.beginTransaction();
			CMNotificationDetailsEntity cmNotificationDetailsEntity = new CMNotificationDetailsEntity();
			cmNotificationDetailsEntity.setCmNotificationId(seqNotificationId);
			cmNotificationDetailsEntity.setUserId(UserUtil.getUserId());
			cmNotificationDetailsEntity.setCmThresholdId(1);
			cmNotificationDetailsEntity.setCreatedDate(newDate);
			cmNotificationDetailsEntity.setLastUpdatedDate(newDate);
			newSession.save(cmNotificationDetailsEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {

			log.error(":saveCMNotificationDetail => Unable to create/update  : " + ex);
			throw new ApplicationException("create saveCMNotificationDetail error", ex);
		} finally {
			closeSession(newSession);
		}

	}

	public void createOrUpdateCMIndividualRegisterEntity(CMIndividualRegisterEntity cmIndividualRegisterEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("createOrUpdateCMIndividualRegisterEntity => CMIndividualRegisterEntity data="
					+ cmIndividualRegisterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			List<CMIndividualRegisterEntity> cmIndividualRegisterEntityList = null;
			if (cmIndividualRegisterEntity.getAction().equalsIgnoreCase("New")) {
				cmIndividualRegisterEntity.setIndividualRegisterID(getCMIndividualRegisterSeq());
				cmIndividualRegisterEntity.setRegisterSTA(1);
				cmIndividualRegisterEntity.setLastUpdatedDate(newDate);
				cmIndividualRegisterEntity.setDateFormRecieved(newDate);
				cmIndividualRegisterEntity.setUserId(UserUtil.getUserId());
				cmIndividualRegisterEntity.setDateCreated(new Date());
				newSession.saveOrUpdate(cmIndividualRegisterEntity);
			} else if (cmIndividualRegisterEntity.getAction().equalsIgnoreCase("EDIT")) {
				cmIndividualRegisterEntityList = (List<CMIndividualRegisterEntity>) newSession
						.createCriteria(CMIndividualRegisterEntity.class).add(Restrictions.eq("individualRegisterID",
								cmIndividualRegisterEntity.getIndividualRegisterID()))						.list();
				CMIndividualRegisterEntity cMIndividualRegisterEntity = cmIndividualRegisterEntityList.get(0);
				cMIndividualRegisterEntity.setIndividualLastName(cmIndividualRegisterEntity.getIndividualLastName());
				cMIndividualRegisterEntity.setIndividualFisrtName(cmIndividualRegisterEntity.getIndividualFisrtName());
				cMIndividualRegisterEntity.setIndividualMidIntial(cmIndividualRegisterEntity.getIndividualMidIntial());
				cMIndividualRegisterEntity.setCmnt(cmIndividualRegisterEntity.getCmnt());

				cMIndividualRegisterEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(cMIndividualRegisterEntity);
			}

			newSession.getTransaction().commit(); // CMIndividualRegisterEntity
		} catch (Exception ex) {

			log.error(":createOrUpdateCMIndividualRegisterEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMIndividualRegister error", ex);
		} finally {
			closeSession(newSession);

		}

	}

	@Override
	public void createOrUpdateCMPrvrRegistrationEntity(CMPrvrRegistrationEntity CMPrvrRegistrationEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("createOrUpdateCMPrvrRegistrationEntity => createOrUpdateCMPrvrRegistrationEntity data="
					+ CMPrvrRegistrationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			List<CMPrvrRegistrationEntity> CMPrvrRegistrationEntityList = null;
			if (CMPrvrRegistrationEntity.getAction().equalsIgnoreCase("New")) {
				CMPrvrRegistrationEntity.setRegistrationID(getCMPrvrRegistrationSeq());
				CMPrvrRegistrationEntity.setRegisterSTA(1l);
				CMPrvrRegistrationEntity.setDateFormRecieved(newDate);
				CMPrvrRegistrationEntity.setLastUpdatedDate(newDate);
				newSession.save(CMPrvrRegistrationEntity);
			} else if (CMPrvrRegistrationEntity.getAction().equalsIgnoreCase("EDIT")) {
				CMPrvrRegistrationEntityList = (List<CMPrvrRegistrationEntity>) newSession
						.createCriteria(CMPrvrRegistrationEntity.class)
						.add(Restrictions.eq("registrationID", CMPrvrRegistrationEntity.getRegistrationID())).list();
				CMPrvrRegistrationEntity cmPrvrRegistrationEntity = CMPrvrRegistrationEntityList.get(0);
				cmPrvrRegistrationEntity.setProviderCompanyName(cmPrvrRegistrationEntity.getProviderCompanyName());
				cmPrvrRegistrationEntity.setStreet1(cmPrvrRegistrationEntity.getStreet1());
				cmPrvrRegistrationEntity.setStreet2(cmPrvrRegistrationEntity.getStreet2());
				cmPrvrRegistrationEntity.setCity(cmPrvrRegistrationEntity.getCity());
				cmPrvrRegistrationEntity.setState(cmPrvrRegistrationEntity.getState());
				cmPrvrRegistrationEntity.setZip1(cmPrvrRegistrationEntity.getZip1());
				cmPrvrRegistrationEntity.setZip2(cmPrvrRegistrationEntity.getZip2());
				cmPrvrRegistrationEntity.setFaxNbr(cmPrvrRegistrationEntity.getFaxNbr());
				cmPrvrRegistrationEntity.setOfficePhoneNbr(cmPrvrRegistrationEntity.getOfficePhoneNbr());
				cmPrvrRegistrationEntity.setEmail(cmPrvrRegistrationEntity.getEmail());
				cmPrvrRegistrationEntity.setRegistrationNbr(cmPrvrRegistrationEntity.getRegistrationNbr());
				cmPrvrRegistrationEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(cmPrvrRegistrationEntity);
			}

			newSession.getTransaction().commit();
		} catch (Exception ex) {

			log.error(":createOrUpdateCMPrvrRegistrationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMPRVRRegister  error", ex);
		} finally {
			closeSession(newSession);

		}

	}

	@SuppressWarnings("unchecked")
	@Override
	public void createOrUpdateCMAdditionalDetailsEntity(CMAdditionalDetailsEntity cmAdditionalDetailsEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("createOrUpdateCMAdditionalDetailsEntity => CMAdditionalDetailsEntity data="
					+ cmAdditionalDetailsEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			List<CMAdditionalDetailsEntity> cmAdditionalDetailsEntityList = null;
			if (cmAdditionalDetailsEntity.getAction().equalsIgnoreCase("New")) {
				cmAdditionalDetailsEntity.setCmNoteID(getCMAdditionalDetailsIdSequence());
				cmAdditionalDetailsEntity.setLastUpdatedDate(newDate);
				newSession.save(cmAdditionalDetailsEntity);
			} else if (cmAdditionalDetailsEntity.getAction().equalsIgnoreCase("EDIT")) {
				cmAdditionalDetailsEntityList = (List<CMAdditionalDetailsEntity>) newSession
						.createCriteria(CMAdditionalDetailsEntity.class)
						.add(Restrictions.eq("cmNoteID", cmAdditionalDetailsEntity.getCmNoteID())).list();

				CMAdditionalDetailsEntity cmadditionalDetailsEntity = cmAdditionalDetailsEntityList.get(0);

				cmadditionalDetailsEntity
						.setWhyClaimReferredToCaseManager(cmAdditionalDetailsEntity.getWhyClaimReferredToCaseManager());
				cmadditionalDetailsEntity.setOccupationDemands(cmAdditionalDetailsEntity.getOccupationDemands());
				cmadditionalDetailsEntity.setDateOfInjuryJob(cmAdditionalDetailsEntity.getDateOfInjuryJob());
				cmadditionalDetailsEntity.setCurrentWorkStatus(cmAdditionalDetailsEntity.getCurrentWorkStatus());
				cmadditionalDetailsEntity.setHighGradeComp(cmAdditionalDetailsEntity.getHighGradeComp());
				cmadditionalDetailsEntity.setVocationalGoal(cmAdditionalDetailsEntity.getVocationalGoal());
				cmadditionalDetailsEntity.setInterpreter(cmAdditionalDetailsEntity.getInterpreter());

				cmadditionalDetailsEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(cmadditionalDetailsEntity);
			}

			newSession.getTransaction().commit();
		} catch (Exception ex) {

			log.error(":createOrUpdateCMPrvrRegistrationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMAdditionalDetailsEntity  error", ex);
		} finally {
			closeSession(newSession);

		}
	}

	public CMNotificationWorkList saveOrUpdateCMNotification(CMNotificationWorkList cmNotificationWorkForm)
			throws ApplicationException {
//
//		try {
//			ClaimantMasterEntity claimantMasterEntity=new ClaimantMasterEntity();
//			claimantMasterEntity.setClaimantFirstName(cmNotificationWorkForm.getClaimantFirstName());
//			claimantMasterEntity.setClaimantMiddleInitial(cmNotificationWorkForm.getClaimantMidInitial());
//			claimantMasterEntity.setClaimantLastName(cmNotificationWorkForm.getCltClimantLastName());
//			claimantMasterEntity.setAction(cmNotificationWorkForm.getAction());
//			claimantMasterEntity.setClaimantSsn(cmNotificationWorkForm.getCltClaimantClaimantSsn());
//			claimantMasterEntity.setClaimantId(Long.parseLong(cmNotificationWorkForm.getCltClaimantClaimantId()));
//		
//				AddressItem address = new AddressItem();
//				address.setAddress1(cmNotificationWorkForm.getClaimantAddress1());
//				address.setAddress2(cmNotificationWorkForm.getClaimantAddress2());
//				address.setCity(cmNotificationWorkForm.getClaimantCity());
//				address.setStateCode(cmNotificationWorkForm.getClaimantStateCode());
//				address.setZip1(Integer.parseInt(cmNotificationWorkForm.getClaimantZip1()));
//				address.setZip2(Integer.parseInt(cmNotificationWorkForm.getClaimantZip2()));
//				
//				address = TnCompUtil.standardizeAddressItem(address);
//				
//				claimantMasterEntity.setClaimantAddress1(address.getAddress1());
//				claimantMasterEntity.setClaimantAddress2(address.getAddress2());
//				claimantMasterEntity.setClaimantCity(address.getCity());
//				claimantMasterEntity.setClaimantStateCode(address.getStateCode());
//				claimantMasterEntity.setClaimantZip1(address.getZip1());
//				claimantMasterEntity.setClaimantZip2(address.getZip2());
//			
//			claimantMasterEntity=createOrUpdateClaimantMaster(claimantMasterEntity);
//			
//			InjuryEntity injuryEntity=new InjuryEntity();
//			
//			injuryEntity.setStateFileNumber(Long.parseLong(cmNotificationWorkForm.getCltInjuryStateFileNumber()));
//			injuryEntity.setStateFileYear(Integer.parseInt(cmNotificationWorkForm.getCltInjuryStateFileYear()));
//			injuryEntity.setEmployeeSSN(Long.parseLong(cmNotificationWorkForm.getCltInjuryEmployeSsn()));
//			injuryEntity.setClaimantId(Long.parseLong(cmNotificationWorkForm.getCltInjuryClaimantId()));
//			injuryEntity.setClaimTranNumber(Long.parseLong(cmNotificationWorkForm.getCltInjuryClaimTrnNUmber()));
//			injuryEntity.setEmployeeFirstName(cmNotificationWorkForm.getCltInjuryEmployeFirstName());
//			injuryEntity.setEmployeeMiddleInit(cmNotificationWorkForm.getCltInjuryEmployeMidInitial());
//			injuryEntity.setEmployeeLastName(cmNotificationWorkForm.getCltInjuryEmployeLastName());
//			injuryEntity.setAction(cmNotificationWorkForm.getAction());
//			injuryEntity= createOrUpdateInjury(injuryEntity);
//			cmNotificationWorkForm.setSuccess(true);
//		} catch (Exception e) {
//			
//			e.printStackTrace();
//		}
//		return cmNotificationWorkForm;
//	}
		return null;
	}

	@Override
	public InjuryEntity createOrUpdateInjury(InjuryEntity injuryEntity) throws ApplicationException {
		Session newSession = null;

		try {
			log.info("worklistFormEntryDao::createOrUpdateInjury => injuryEntity data=" + injuryEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(injuryEntity.getAction())) {
				injuryEntity.setCreatedDate(newDate);
				injuryEntity.setClaimTranNumber(getNewClaimTranNumber());
			}
			injuryEntity.setLastUpdatedDate(newDate);
			injuryEntity.setUserId(UserUtil.getUserId());
			newSession.saveOrUpdate(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("worklistFormEntryDao::createOrUpdateInjury => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return injuryEntity;
	}

	private Long getNewClaimTranNumber() throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		try {
			newSession = getSession();
			log.info("worklistFormEntryDao::getNewClaimTranNumber ");
			claimTranQuery = newSession.createSQLQuery(
					"SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CLT_INJURY_SEQ.NEXTVAL, 6, '0') )  FROM DUAL");
			Object claimTranObj = claimTranQuery.uniqueResult();
			claimTranNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimTranNumber;
	}

	private Long getCMPrvrRegistrationSeq() throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		try {
			newSession = getSession();
			log.info("worklistFormEntryDao::getNewClaimTranNumber ");
			claimTranQuery = newSession.createSQLQuery(
					"SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CUT_CM_PRVR_RGST_SEQ.NEXTVAL, 1) )  FROM DUAL");
			Object claimTranObj = claimTranQuery.uniqueResult();
			claimTranNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimTranNumber;
	}

	private Long getCMNotificationSeq() throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		try {
			newSession = getSession();
			log.info("worklistFormEntryDao::getCMNotificationSeq ");
			claimTranQuery = newSession.createSQLQuery(
					"SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CUT_CM_NOTIFICATION_H_SEQ.NEXTVAL, 1) )  FROM DUAL");
			Object claimTranObj = claimTranQuery.uniqueResult();
			claimTranNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimTranNumber;
	}

	private Long getCMIndividualRegisterSeq() throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		try {
			newSession = getSession();
			log.info("worklistFormEntryDao::getCMIndividualRegisterSeq ");
			claimTranQuery = newSession.createSQLQuery(
					"SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CUT_CM_INDV_RGST_H_SEQ.NEXTVAL, 1) )  FROM DUAL");
			Object claimTranObj = claimTranQuery.uniqueResult();
			claimTranNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimTranNumber;
	}

	private Long getCMAdditionalDetailsIdSequence() throws ApplicationException {
		Session newSession = null;
		Query cmAdditionalDetailsSeqId = null;
		Long genaratedId = null;
		try {
			newSession = getSession();
			log.info("worklistFormEntryDao::getCMAdditionalDetailsIdSequence ");
			cmAdditionalDetailsSeqId = newSession.createSQLQuery(
					"SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CUT_CM_ADDL_DTLS_SEQ.NEXTVAL, 6, '0') )  FROM DUAL");
			Object claimTranObj = cmAdditionalDetailsSeqId.uniqueResult();
			genaratedId = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return genaratedId;
	}

	@Override
	public ClaimantMasterEntity createOrUpdateClaimantMaster(ClaimantMasterEntity claimantMasterEntity)
			throws ApplicationException {
		Session newSession = null;
		// ClaimantMasterEntity claimantMasterEntity1;
		try {
			log.info("ClaimantMasterDaoImpl::createOrUpdateClaimantMaster => ClaimantMasterEntity data="
					+ claimantMasterEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();

			if ("New".equalsIgnoreCase(claimantMasterEntity.getAction())) {

				ClaimantMasterEntity existingClaimantEntity = getClaimantMasterBySSN(
						claimantMasterEntity.getClaimantSsn().toString());
				if (existingClaimantEntity != null && existingClaimantEntity.getClaimantId() != null) {
					throw new ApplicationException("Claimant already exists with the same SSN");
				}
				// Added sequence logic per wcs
				Long longClmntId = Long.valueOf(newSession.createSQLQuery(
						" Select concat(to_char(sysdate,'yyyy'), lpad(TNC_CLT_CLMNT_SEQ.NextVal,6,0)) From Dual ")
						.uniqueResult().toString());

				claimantMasterEntity.setClaimantId(longClmntId);
				claimantMasterEntity.setCreatedDate(newDate);
				claimantMasterEntity.setLastUpdatedDate(newDate);
			} else {
				claimantMasterEntity.setLastUpdatedDate(newDate);
			}
			newSession.saveOrUpdate(claimantMasterEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"ClaimantMasterDaoImpl::createOrUpdateClaimantMaster => Unable to create/update claimant : " + ex);
			throw new ApplicationException(ex.getMessage());
		} finally {
			closeSession(newSession);
		}
		return claimantMasterEntity;
	}

	public ClaimantMasterEntity getClaimantMasterBySSN(String claimantSsn) throws ApplicationException {
		List<ClaimantMasterEntity> claimantMasterEntityList = new ArrayList<ClaimantMasterEntity>();
		ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
		Session newSession = null;
		try {
			newSession = getSession();

			claimantMasterEntityList = (List<ClaimantMasterEntity>) newSession
					.createCriteria(ClaimantMasterEntity.class).add(Restrictions.eq("claimantSsn", claimantSsn)).list();

			if (claimantMasterEntityList != null && claimantMasterEntityList.size() > 0) {
				claimantMasterEntity = claimantMasterEntityList.get(0);
			}

		} catch (Exception ex) {
			log.error("ClaimantMasterDaoImpl::getClaimantMasterBySSN => Unable to fetch claimantMaster: " + ex);
			throw new ApplicationException(messageUtil.message("claimant.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimantMasterEntity;
	}

	private static final String Fetch_Treating_Facility = "SELECT FAC_ID,   " + "         FAC_NME,   "
			+ "         STR_LINE_1,   " + "         STR_LINE_2,   " + "         CTY,   " + "         STATE,   "
			+ "         ZIP_1,   " + "         ZIP_2,   " + "         CLOS_DTE,   " + "         FAC_CDE,   "
			+ "         CNTY_CDE,   " + "         EXTRN_IND,   " + "   		 LIC_NBR,   " + "         PROF_CDE   "
			+ "    FROM TNC_CUT_UR_TREATING_FACILITY  ";

	@Override
	public List<CMTreatingFacilityEntity> fetchTreatingFacility(CMTreatingFacilityEntity request)
			throws ApplicationException {
		List<CMTreatingFacilityEntity> results = new ArrayList<CMTreatingFacilityEntity>();
		Session newSession = null;

		try {
			log.info("fetchTreatingFacility start");
			newSession = getSession();
			StringBuilder sbQuery = new StringBuilder(Fetch_Treating_Facility);
			String whereAnd = " WHERE ";

			if (!StringUtils.isEmpty(request.getFacilityName())) {
				sbQuery.append(whereAnd).append(" UPPER(FAC_NME) like '%")
						.append(request.getFacilityName().toUpperCase()).append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getCity())) {
				sbQuery.append(whereAnd).append(" UPPER(CTY) like '%").append(request.getCity().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getState())) {
				sbQuery.append(whereAnd).append(" STATE = '").append(request.getState()).append("' ");
				whereAnd = " AND ";
			}

			if (request.getExternalInd() != null) {
				sbQuery.append(whereAnd).append(" EXTRN_IND = ").append(request.getExternalInd()).append(" ");
				whereAnd = " AND ";
			}

			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> requestObjects = (List<Object[]>) query.list();

			for (Object[] object : requestObjects) {
				CMTreatingFacilityEntity entity = new CMTreatingFacilityEntity();

				entity.setFacilityId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				entity.setFacilityName(TnCompUtil.nullCheck(object[1]));
				entity.setStreet1(TnCompUtil.nullCheck(object[2]));
				entity.setStreet2(TnCompUtil.nullCheck(object[3]));
				entity.setCity(TnCompUtil.nullCheck(object[4]));
				entity.setState(TnCompUtil.nullCheck(object[5]));

				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					entity.setZip1(Long.parseLong(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					entity.setZip2(Long.parseLong(TnCompUtil.nullCheck(object[7])));
				}

				if (null != object[8]) {
					entity.setCloseDate((Date) object[8]);
				}

				entity.setFacilityCode(TnCompUtil.nullCheck(object[9]));

				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					entity.setCntyCode(Long.parseLong(TnCompUtil.nullCheck(object[10])));
				}

				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					entity.setExternalInd(Long.parseLong(TnCompUtil.nullCheck(object[11])));
				}

				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					entity.setLicenseNbr(Long.parseLong(TnCompUtil.nullCheck(object[12])));
				}

				if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
					entity.setProfCode(Long.parseLong(TnCompUtil.nullCheck(object[13])));
				}

				results.add(entity);
			}

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchTreatingFacility => Unable to fetch list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::fetchTreatingFacility => Unable to fetch list: ",
					ex);
		} finally {
			closeSession(newSession);
		}
		return results;
	}

	@Override
	public CMTreatingFacilityEntity saveTreatingFacilit(CMTreatingFacilityEntity request) throws ApplicationException {
		Session newSession = null;

		if ("edit".equalsIgnoreCase(request.getAction())) {

		} else if ("inactive".equalsIgnoreCase(request.getAction())) {
			request.setCloseDate(new Date());

		} else if ("reactive".equalsIgnoreCase(request.getAction())) {
			request.setCloseDate(null);
		} else {
			// new
		}

		if (request.getFacilityId() == null || request.getFacilityId() == 0) {
			request.setUserId(UserUtil.getUserId());
			request.setDateCreated(new Date());
		} else {
			request.setLastUpdatedBy(UserUtil.getUserId());
			request.setLastUpdatedDate(new Date());
		}

		try {
			newSession = getSession();
			newSession.beginTransaction();
			newSession.saveOrUpdate(request);
			newSession.getTransaction().commit();
			return request;
		} catch (Exception ex) {
			String err = "CaseManagementDaoImpl::saveTreatingFacilit => Unable to save CMTreatingFacilityEntity : ";
			log.error(err, ex);
			throw new ApplicationException(err, ex);
		} finally {
			closeSession(newSession);
		}
	}

	private static final String Fetch_MediCarePrvr = "SELECT "
			+ " MED_CARE_ID, MED_CARE_FRST_NME, MED_CARE_MID_INI, MED_CARE_LAST_NME, " + 
			" LIC_NBR, CNTY_OF_INJR, CLOS_DTE, USERID, DTE_CRTE, LAST_UPDT_BY, " + 
			" DTE_LAST_UPDT, SPCL_CDE, CNTY_CDE, STR1, STR2, CTY_NME, ST_CDE, ZIP1, ZIP2," + 
			" EXP_DTE, ORG_LIC_ISS_DTE, VLDT, FILE_NBR, OUT_CTRY_ADDR, EXTRN_IND   " + 
			"    FROM TNC_CUT_CM_MED_CARE_PROV  ";
	
	private static final String FETCH_SPECIALTY_CODE = 
	"SELECT SPCL_CDE, SPCL_DESC FROM TNC_CUT_CM_SPECIALTY_CODE WHERE CLOS_DTE IS NULL"; 
	
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	@Override
	public List<CMMediCarePrvrEntity> fetchMediCarePrvr(CMMediCarePrvrEntity request) throws ApplicationException {
		List<CMMediCarePrvrEntity> results = new ArrayList<CMMediCarePrvrEntity>();
		Session newSession = null;

		try {
			log.info("fetchMediCarePrvr start");
			newSession = getSession();
			StringBuilder sbQuery = new StringBuilder(Fetch_MediCarePrvr);
			String whereAnd = " WHERE ";

			if (request.getMedCareId() != null) {
				sbQuery.append(whereAnd).append(" MED_CARE_ID = ").append(request.getMedCareId()).append(" ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getFileNbr())) {
				sbQuery.append(whereAnd).append(" UPPER(FILE_NBR) like '%").append(request.getFileNbr().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}
			if (!StringUtils.isEmpty(request.getFirstName())) {
				sbQuery.append(whereAnd).append(" UPPER(MED_CARE_FRST_NME) like '%")
						.append(request.getFirstName().toUpperCase()).append("%' ");
				whereAnd = " AND ";
			}
			if (!StringUtils.isEmpty(request.getMiddleName())) {
				sbQuery.append(whereAnd).append(" UPPER(MED_CARE_MID_INI) = '")
						.append(request.getMiddleName().toUpperCase()).append("' ");
				whereAnd = " AND ";
			}
			if (!StringUtils.isEmpty(request.getLastName())) {
				sbQuery.append(whereAnd).append(" UPPER(MED_CARE_LAST_NME) like '%")
						.append(request.getLastName().toUpperCase()).append("%' ");
				whereAnd = " AND ";
			}

			if (request.getLicenseNbr() != null) {
				sbQuery.append(whereAnd).append(" CNTY_CDE = ").append(request.getLicenseNbr()).append(" ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getSpclCode())) {
				sbQuery.append(whereAnd).append(" UPPER(SPCL_CDE) like '%").append(request.getSpclCode().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}

			if (request.getCntyOfInjr() != null) {
				sbQuery.append(whereAnd).append(" CNTY_OF_INJR = ").append(request.getCntyOfInjr()).append(" ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getStreet1())) {
				sbQuery.append(whereAnd).append(" UPPER(STR1) like '%").append(request.getStreet1().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getStreet2())) {
				sbQuery.append(whereAnd).append(" UPPER(STR2) like '%").append(request.getStreet2().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getCity())) {
				sbQuery.append(whereAnd).append(" UPPER(CTY_NME) like '%").append(request.getCity().toUpperCase())
						.append("%' ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getState())) {
				sbQuery.append(whereAnd).append(" ST_CDE = '").append(request.getState()).append("' ");
				whereAnd = " AND ";
			}

			if (request.getZip1() != null) {
				sbQuery.append(whereAnd).append(" ZIP1 = ").append(request.getZip1()).append(" ");
				whereAnd = " AND ";
			}

			if (request.getZip2() != null) {
				sbQuery.append(whereAnd).append(" ZIP2 = ").append(request.getZip2()).append(" ");
				whereAnd = " AND ";
			}

			if (!StringUtils.isEmpty(request.getOutCtryAddress())) {
				sbQuery.append(whereAnd).append(" UPPER(OUT_CTRY_ADDR) like '%")
						.append(request.getOutCtryAddress().toUpperCase()).append("%' ");
				whereAnd = " AND ";
			}

			if (request.getLicenseDate() != null) {
				sbQuery.append(whereAnd).append("  TO_CHAR(ORG_LIC_ISS_DTE,'mm-dd-yyyy') = '")
						.append(format.format(request.getLicenseDate())).append("' ");
				whereAnd = " AND ";
			}

			if (request.getExpDate() != null) {
				sbQuery.append(whereAnd).append("  TO_CHAR(EXP_DTE,'mm-dd-yyyy') = '")
						.append(format.format(request.getExpDate())).append("' ");
				whereAnd = " AND ";
			}

			if (request.getExternalInd() != null) {
				sbQuery.append(whereAnd).append(" EXTRN_IND = ").append(request.getExternalInd()).append(" ");
				whereAnd = " AND ";
			}

			Query query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> requestObjects = (List<Object[]>) query.list();

			for (Object[] object : requestObjects) {
				CMMediCarePrvrEntity entity = new CMMediCarePrvrEntity();

				entity.setMedCareId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				entity.setFirstName(TnCompUtil.nullCheck(object[1]));
				entity.setMiddleName(TnCompUtil.nullCheck(object[2]));
				entity.setLastName(TnCompUtil.nullCheck(object[3]));

				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					entity.setLicenseNbr(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}

				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					entity.setCntyOfInjr(Long.parseLong(TnCompUtil.nullCheck(object[5])));
				}

				if (null != object[6]) {
					entity.setCloseDate((Date) object[6]);
				}

				entity.setUserId(TnCompUtil.nullCheck(object[7]));

				if (null != object[8]) {
					entity.setDateCreated((Date) object[8]);
				}
				entity.setLastUpdatedBy(TnCompUtil.nullCheck(object[9]));

				if (null != object[10]) {
					entity.setLastUpdatedDate((Date) object[10]);
				}

				entity.setSpclCode(TnCompUtil.nullCheck(object[11]));

				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					entity.setCntyCode(Long.parseLong(TnCompUtil.nullCheck(object[12])));
				}

				entity.setStreet1(TnCompUtil.nullCheck(object[13]));
				entity.setStreet2(TnCompUtil.nullCheck(object[14]));
				entity.setCity(TnCompUtil.nullCheck(object[15]));
				entity.setState(TnCompUtil.nullCheck(object[16]));

				if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
					entity.setZip1(Long.parseLong(TnCompUtil.nullCheck(object[17])));
				}
				if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
					entity.setZip2(Long.parseLong(TnCompUtil.nullCheck(object[18])));
				}

				if (null != object[19]) {
					entity.setExpDate((Date) object[19]);
				}

				if (null != object[20]) {
					entity.setLicenseDate((Date) object[20]);
				}

				if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
					entity.setVldt(Long.parseLong(TnCompUtil.nullCheck(object[21])));
				}

				entity.setFileNbr(TnCompUtil.nullCheck(object[22]));
				entity.setOutCtryAddress(TnCompUtil.nullCheck(object[23]));

				if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
					entity.setExternalInd(Long.parseLong(TnCompUtil.nullCheck(object[24])));
				}

				results.add(entity);
			}

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchMediCarePrvr => Unable to fetch list: ", ex);
			throw new ApplicationException("CasemanagementDaoImpl::fetchMediCarePrvr => Unable to fetch list: ", ex);
		} finally {
			closeSession(newSession);
		}
		return results;
	}

	@Override
	public CMMediCarePrvrEntity saveMediCarePrvr(CMMediCarePrvrEntity request) throws ApplicationException {
		Session newSession = null;

		if ("edit".equalsIgnoreCase(request.getAction())) {

		} else if ("inactive".equalsIgnoreCase(request.getAction())) {
			request.setCloseDate(new Date());

		} else if ("reactive".equalsIgnoreCase(request.getAction())) {
			request.setCloseDate(null);
		} else {
			// new
		}

		if (request.getMedCareId() == null || request.getMedCareId() == 0) {
			request.setUserId(UserUtil.getUserId());
			request.setDateCreated(new Date());
		} else {
			request.setLastUpdatedBy(UserUtil.getUserId());
			request.setLastUpdatedDate(new Date());
		}

		try {
			newSession = getSession();
			newSession.beginTransaction();
			newSession.saveOrUpdate(request);
			newSession.getTransaction().commit();
			return request;
		} catch (Exception ex) {
			String err = "CaseManagementDaoImpl::saveMediCarePrvr => Unable to save CMMediCarePrvrEntity : ";
			log.error(err, ex);
			throw new ApplicationException(err, ex);
		} finally {
			closeSession(newSession);
		}
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Map<String, String> fetchSplCodeList() throws ApplicationException {
		Map<String, String> results = new HashMap<String, String>();

		Session newSession = null;
		try {
			newSession = getSession();
			log.info("fetchSplCodeList start");
			Query query = newSession.createSQLQuery(FETCH_SPECIALTY_CODE);
			List<Object[]> dataRows = (List<Object[]>) query.list();

			dataRows.stream().forEach(dataRow -> {
				if (TnCompUtil.nullCheck(dataRow[1]).trim().length() > 0) {
					results.put(TnCompUtil.nullCheck(dataRow[0]),
							TnCompUtil.nullCheck(dataRow[1]).trim());
				}
			});

		} catch (Exception ex) {
			log.error("CasemanagementDaoImpl::fetchSplCodeList => Unable to get list: ", ex);
			throw new ApplicationException(messageUtil.message("CasemanagementDaoImpl::fetchSplCodeList => Unable to get list: "), ex);
		} finally {
			closeSession(newSession);
			log.info("fetchRegStatusList ends ");
		}
		return results;
	}
	public void createOrUpdateURNotificationEntity(URNotificationEntity urNotificationEntity,URNotificationDetailsEntity urNotificationDetailsEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("createOrUpdateURNotificationEntity => URNotificationEntity data="
					+ urNotificationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			List<URNotificationEntity> urNotificationEntityList = null;
			List<URNotificationDetailsEntity> urNotificationDetailsEntityList=null;
			if (urNotificationEntity.getAction().equalsIgnoreCase("New")) {
				Long urNotificationId=getURNotificationSequenceId();
				urNotificationEntity.setUrNotificationId(urNotificationId);
				urNotificationDetailsEntity.setUrNotificationId(urNotificationId);
				urNotificationEntity.setClaimTranNumber(getNewClaimTranNumber());
				urNotificationEntity.setUrPrvrRgstId(getCMPrvrRegistrationSeq());
				urNotificationEntity.setCreatedDate(newDate);
				urNotificationEntity.setLastUpdatedDate(newDate);
				newSession.save(urNotificationEntity);
				newSession.save(urNotificationDetailsEntity);
			} else if (urNotificationEntity.getAction().equalsIgnoreCase("Edit")) {
				urNotificationEntityList = (List<URNotificationEntity>) newSession
						.createCriteria(URNotificationEntity.class)
						.add(Restrictions.eq("urNotificationId", urNotificationEntity.getUrNotificationId())).list();
				
				urNotificationDetailsEntityList = (List<URNotificationDetailsEntity>) newSession
						.createCriteria(URNotificationDetailsEntity.class)
						.add(Restrictions.eq("urNotificationId", urNotificationEntity.getUrNotificationId())).list();
				
				URNotificationEntity urNotificationEnty = urNotificationEntityList.get(0);
				URNotificationDetailsEntity URNotificationDetailsEntity=urNotificationDetailsEntityList.get(0);
				URNotificationDetailsEntity.setThresholdId(urNotificationDetailsEntity.getThresholdId());
				urNotificationEnty.setThresholdComments(urNotificationEntity.getThresholdComments());
				urNotificationEnty.setInitDate((urNotificationEntity.getInitDate()));
				urNotificationEnty.setComment(urNotificationEntity.getComment());
				urNotificationEnty.setDateStReceived(urNotificationEntity.getDateStReceived());
				urNotificationEnty.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urNotificationEnty);
				newSession.saveOrUpdate(URNotificationDetailsEntity);
			}
			urNotificationEntity.setSuccess("true");
			newSession.getTransaction().commit(); // CMIndividualRegisterEntity
		} catch (Exception ex) {

			log.error(":createOrUpdateCMNotificationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMNotificationEntity error", ex);
		} finally {
			closeSession(newSession);
		}

	}
	
	@Override
	public void createOrUpdateURPrvrRegistrationEntity(URPrvrRegistrationHEntity urPrvrRegistrationEntity)
			throws ApplicationException {
		Session newSession = null;
		try {
			log.info("createOrUpdateURPrvrRegistrationEntity => URPrvrRegistrationHEntity data="
					+ urPrvrRegistrationEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			List<URPrvrRegistrationHEntity> urPrvrRegistrationEntityList = null;
			if (urPrvrRegistrationEntity.getAction().equalsIgnoreCase("New")) {
				// cmNotificationEntity.setAddressId();
				urPrvrRegistrationEntity.setUrRegistrationID(getURProviderSequenceId());
				urPrvrRegistrationEntity.setLastUpdatedDate(newDate);
				newSession.save(urPrvrRegistrationEntity);
			} else if (urPrvrRegistrationEntity.getAction().equalsIgnoreCase("EDIT")) {
				urPrvrRegistrationEntityList = (List<URPrvrRegistrationHEntity>) newSession
						.createCriteria(URPrvrRegistrationHEntity.class)
						.add(Restrictions.eq("urRegistrationID", urPrvrRegistrationEntity.getUrRegistrationID())).list();
				URPrvrRegistrationHEntity urPrvrRegistrationEnty = urPrvrRegistrationEntityList.get(0);
				urPrvrRegistrationEnty.setUrProviderCompanyName(urPrvrRegistrationEntity.getUrProviderCompanyName());
				urPrvrRegistrationEnty.setUrStreet1(urPrvrRegistrationEntity.getUrStreet1());
				urPrvrRegistrationEnty.setUrStreet2(urPrvrRegistrationEntity.getUrStreet2());
				urPrvrRegistrationEnty.setUrCity(urPrvrRegistrationEntity.getUrCity());
				urPrvrRegistrationEnty.setUrState(urPrvrRegistrationEntity.getUrState());
				urPrvrRegistrationEnty.setUrZip1(urPrvrRegistrationEntity.getUrZip1());
				urPrvrRegistrationEnty.setUrZip2(urPrvrRegistrationEntity.getUrZip2());
				urPrvrRegistrationEnty.setUrFaxNbr(urPrvrRegistrationEntity.getUrFaxNbr());
				urPrvrRegistrationEnty.setUrOfficePhoneNbr(urPrvrRegistrationEntity.getUrOfficePhoneNbr());
				urPrvrRegistrationEnty.setUrEmail(urPrvrRegistrationEntity.getUrEmail());
				urPrvrRegistrationEnty.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urPrvrRegistrationEnty);
			}
			urPrvrRegistrationEntity.setSuccess("true");
			newSession.getTransaction().commit();
		} catch (Exception ex) {

			log.error(":createOrUpdateCMPrvrRegistrationEntity => Unable to create/update  : " + ex);
			throw new ApplicationException("create CMPRVRRegister  error", ex);
		} finally {
			closeSession(newSession);

		}

	}
	
	public Long getURNotificationSequenceId() throws ApplicationException {
		Session newSession = null;
		Query urNotifiactionIdSeq = null;
		Long genaratedId = null;
		try {
			newSession = getSession();
			log.info("SequenceUtil::getURProviderSequenceId ");
			urNotifiactionIdSeq = newSession.createSQLQuery("SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CUT_UR_NOTE_H_SEQ.NEXTVAL, 6, '0') )  FROM DUAL");
			Object claimTranObj = urNotifiactionIdSeq.uniqueResult();
			genaratedId = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getURProviderSequenceId => Unable to get  ur sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return genaratedId;
	}
	public Long getURProviderSequenceId() throws ApplicationException {
		Session newSession = null;
		Query urProviderRegstIdSeq = null;
		Long genaratedId = null;
		try {
			newSession = getSession();
			log.info("SequenceUtil::getURProviderSequenceId ");
			urProviderRegstIdSeq = newSession.createSQLQuery("SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(TNC_CUT_UR_PRVR_RGST_H_SEQ.NEXTVAL, 6, '0') )  FROM DUAL");
			Object claimTranObj = urProviderRegstIdSeq.uniqueResult();
			genaratedId = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getURProviderSequenceId => Unable to get  ur sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return genaratedId;
	}
	
	
	public List<CMURInquiryMain> getCMRegIndvList(CMURInquiryMain cmurInquiry)
			throws ApplicationException {
		List<CMURInquiryMain> cmurInquiryList = new ArrayList<CMURInquiryMain>();
		Session newSession = null;
		try {
			log.info("ClaimsHistoryInquiryDaoImpl::getClaimsHistoryInquiryMainSearchList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT FORM_LOG_ID, CLM_TRAN_NBR, FORM_TYP, FORM_TRAN_NBR, CNFRM_NBR "
					+ " FROM TNC_CUT_PORTAL_FORM_LOG WHERE  ");

			String and = " ";
			if (cmurInquiry.getClaimTranNumber() != null) {
				sbQuery.append(and).append(" CLM_TRAN_NBR = ").append(cmurInquiry.getClaimTranNumber()).append(" ");
				and = " AND ";
			}
			if (cmurInquiry.getFormLogId() != null) {
				sbQuery.append(and).append(" FORM_LOG_ID = ").append(cmurInquiry.getFormLogId()).append(" ");
				and = " AND ";
			}
			if (cmurInquiry.getFormTranNumber() != null) {
				sbQuery.append(and).append(" FORM_TRAN_NBR = ").append(cmurInquiry.getFormTranNumber()).append(" ");
				and = " AND ";
			}
			if (cmurInquiry.getPortalConfNumber() != null) {
				sbQuery.append(and).append(" CNFRM_NBR LIKE '%").append(cmurInquiry.getPortalConfNumber())
						.append("%' ");
				and = " AND ";
			}
			if (cmurInquiry.getFormType() != null) {
				sbQuery.append(and).append(" UPPER(FORM_TYP) LIKE '%").append(cmurInquiry.getFormType().toUpperCase())
						.append("%' ");
				and = " AND ";

			}

			newSession = getSession();

			Query query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> clmHstObjects = (List<Object[]>) query.list();

			for (Object[] object : clmHstObjects) {
				CMURInquiryMain clmHstInq = new CMURInquiryMain();

				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					clmHstInq.setFormLogId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					clmHstInq.setClaimTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					clmHstInq.setFormTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}

				clmHstInq.setFormType(TnCompUtil.nullCheck(object[2]));
				clmHstInq.setPortalConfNumber(TnCompUtil.nullCheck(object[4]));

				cmurInquiryList.add(clmHstInq);

			}

		} catch (Exception ex) {
			log.error(
					"ClaimsHistoryInquiryDaoImpl::getClaimsHistoryInquiryMainSearchList => Unable to fetch ClaimsHistoryInquiryMain List: "
							+ ex);
			throw new ApplicationException(messageUtil.message("clmHstInqMainlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return cmurInquiryList;
	}




}
