package com.tn.gov.dao.casemanagement;

import java.math.BigDecimal;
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

import com.tn.gov.entity.CMCloseHeaderEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMIndividualRegisterEntity;
import com.tn.gov.entity.cm.CMPrvrRegistrationEntity;
import com.tn.gov.entity.cm.CmClosureD1Entity;
import com.tn.gov.entity.cm.CmClosureD2Entity;
import com.tn.gov.entity.cm.CmClosureD3Entity;
import com.tn.gov.entity.cm.CmClosureD4Entity;
import com.tn.gov.entity.cm.CmClosureD6Entity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.CMCaseManagers;
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;
import com.tn.gov.model.casemanagement.CMURInquiryMain;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("cmurInquiryDao")
@Transactional
public class CMURInquiryDaoImpl extends CustomHibernateDaoSupport implements CMURInquiryDao {
	private static final Logger log = LogManager.getLogger(CMURInquiryDaoImpl.class);
	@Autowired
	private MessagesUtil messageUtil;
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	/**
	 * This method is used to retrieve a list of CMURInquiryMain objects for the
	 * given CMURInquiryMain object.
	 * 
	 * @author cg10934
	 * @param cmurInquiry of type CMURInquiryMain
	 * @return List<CMURInquiryMain> list of CMURInquiryMain objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<CMURInquiryMain> getCMURInquirySearchList(CMURInquiryMain cmurInquiry)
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
	
	private static final String LIST_QUERY = "SELECT DISTINCT   							     " + 
			"	    INJ.st_file_nbr,                       " + 
			"	   INJ.st_file_yr,                         " + 
			"	   INJ.empl_ssn,                           " + 
			"	   INJ.dte_of_injr,                        " + 
			"	   INJ.clm_tran_nbr,                       " + 
			"	   INJ.empl_frst_nme,                      " + 
			"	   INJ.empl_mid_init,                      " + 
			"	   INJ.empl_last_nme,                      " + 
			"	   CLM.clmnt_frst_nme,                   " + 
			"	   CLM.clmnt_mid_init,                   " + 
			"	   CLM.clmnt_last_nme,                   " + 
			"	   CLM.clmnt_dob,                        " + 
			"	   INJ.tn_cnty_of_injr,                    " + 
			"	   CLM.clmnt_gndr,                       " + 
			"	   INJ.empl_job_ttl,                       " + 
			"	   INJ.insr_clm_nbr,                       " + 
			"	   EMP.fein,                             " + 
			"	   INJ.empr_addr_id,                       " + 
			"	   INJ.clm_empr_nme,                       " + 
			"	   EMPAD.str1       estr1,         " + 
			"	   EMPAD.str2       estr2,         " + 
			"	   EMPAD.cty_nme    ecty_nme,      " + 
			"	   tnc_emt_state_a.st_nme              st_nmea,       " + 
			"	   EMPAD.zip1       ezip1,         " + 
			"	   EMPAD.zip2       ezip2,         " + 
			"	   INJ.carr_id,                            " + 
			"	   CRRAD.str1        cstr1,         " + 
			"	   CRRAD.str2        cstr2,         " + 
			"	   CRRAD.cty_nme     ccty_nme,      " + 
			"	   tnc_emt_state_b.st_nme              st_nmeb,       " + 
			"	   CRRAD.zip1        czip1,         " + 
			"	   CRRAD.zip2        czip2,         " + 
			"	   INJ.tpa_id,                             " + 
			"	   TPA.str1,                          " + 
			"	   TPA.str2,                            " + 
			"	   TPA.cty_nme         tcty_nme,    " + 
			"	   tnc_emt_state_c.st_nme              st_nmec,     " + 
			"	   TPA.zip1            tzip1,       " + 
			"	   TPA.zip2            tzip2,       " + 
			"	   CCH.cnfrm_nbr,                     " + 
			"	   CCH.cm_clos_id,                    " + 
			"	   CCH.cm_note_id,                    " + 
			"	   CCH.cm_prvr_rgst_id,               " + 
			"	   CCH.dte_cse_clos,                  " + 
			"	   CCH.asgn_cost,                     " + 
			"	   CCH.nbr_of_wks_opn,                " + 
			"	   CCH.clos_cde,                      " + 
			"	   CCH.med_svgs_amt,                  " + 
			"	   CCH.idmty_svgs_amt,                " + 
			"	   RGST.cm_prvr_co_nme,             " + 
			"	   CCH.med_svgs_cmnt,                 " + 
			"	   CCH.idmty_svgs_cmnt,               " + 
			"	   CCH.cmnt,                          " + 
			"	   CCH.dte_st_rcv,                    " + 
			"	   CCH.rtw_dte,                       " + 
			"	   CCH.phys_therp_ind,                " + 
			"	   D4.med_care_frst_nme,         " + 
			"	   D4.med_care_mid_ini,          " + 
			"	   D4.med_care_last_nme,         " + 
			"	   D4.spcl_cde,                  " + 
			"	   D4.lic_nbr,                   " + 
			"	   D1.diag_cde_ch,               " + 
			"	   D2.proc_id,                   " + 
			"	   savingmaster.sve_acpl,                           " + 
			"	   indv_pri.RGST_NBR,                                                                 " + 
			"	   D6.cm_pri_rgst_nbr,             " + 
			"	   D6.cm_sec_rgst_nbr,             " + 
			"	   D6.cm_ter_rgst_nbr,             " + 
			"	   D6.ee_able_rtw_ind,             " + 
			"	   D6.ee_able_rtw,                 " + 
			"	   D6.ee_note_clm_clos_ind,        " + 
			"	   D6.ee_note_clm_clos,            " + 
			"	   D6.ee_prscr_opioids_ind,        " + 
			"	   D6.ee_prscr_opioids ,            " + 
			"	    indv_pri.indv_frst_nme indv_pri_frst_nme,                            " + 
			"	   indv_pri.indv_mid_init  indv_pri_mid_init,                            " + 
			"	   indv_pri.indv_last_nme  indv_pri_last_nme,                            " + 
			"	   indv_sec.indv_frst_nme indv_sec_frst_nme,                            " + 
			"	   indv_sec.indv_mid_init indv_sec_mid_init,                            " + 
			"	   indv_sec.indv_last_nme indv_sec_last_nme,                            " + 
			"	   indv_ter.indv_frst_nme indv_ter_frst_nme,                            " + 
			"	   indv_ter.indv_mid_init indv_ter_mid_init,                            " + 
			"	   indv_ter.indv_last_nme indv_ter_last_nme,                           " + 
			"	    idcMaster.DIAG_DESC_10,   " + 
			"	   EMP.empr_id, 					   " + 
			"		 CLM.clmnt_id,					   " + 
			"		 CRRAD.carr_addr_id,		  " + 
			"		 TPA.thrd_party_addr_id,	  " + 
			"		 indv_pri.cm_indv_rgst_id,	  " + 
			"		 RGST.cm_prvr_rgst_id  prvrId,    " + 
			"		 D1.cm_clos_id d1CMClosureId,	  " + 
			"		 D6.cm_clos_id d6CMClosureId,	  " + 
			"		 D4.cm_clos_id d4CMClosureId,	  " + 
			"		 D2.cm_clos_id d2CMClosureId,	  " + 
			"		 D3.cm_clos_id d3CMClosureId,	  " + 
			"		 D6.ACCESS_TO_CARE,        " + 
			"		 D6.ACCESS_TO_CARE_IND ,           " + 
			"	    indv_pri.cm_indv_rgst_id  cmindvrgstid,            " + 
			"	   indv_ter.cm_indv_rgst_id cm_indv_sec_rgst_id,                            " + 
			"	   indv_sec.cm_indv_rgst_id cm_indv_ter_rgst_id                           " + 
			"	    " + 
			"	    FROM                                                 " + 
			"	   tnc_cut_cm_clos_h CCH  " + 
			"		INNER JOIN tnc_clt_injury INJ ON INJ.clm_tran_nbr = CCH.clm_tran_nbr  " + 
			"		INNER JOIN tnc_clt_claimant CLM ON CLM.clmnt_id = INJ.clmnt_id  " + 
			"		INNER JOIN tnc_cut_cm_prvr_rgst RGST ON RGST.cm_prvr_rgst_id = CCH.cm_prvr_rgst_id  " + 
			"		INNER JOIN tnc_cut_cm_closure_d1 D1 ON CCH.cm_clos_id = D1.cm_clos_id  " + 
			"		INNER JOIN tnc_cut_cm_closure_d2 D2 ON D1.cm_clos_id = D2.cm_clos_id   " + 
			"		INNER JOIN tnc_cut_cm_closure_d3 D3 ON D1.cm_clos_id = D3.cm_clos_id  " + 
			"		INNER JOIN tnc_cut_cm_closure_d4 D4 ON CCH.cm_clos_id = D4.cm_clos_id  " + 
			"		INNER JOIN tnc_cut_cm_closure_d6 D6 ON CCH.cm_clos_id = D6.cm_clos_id  " + 
			"		INNER JOIN tnc_cut_cm_indv_rgst_h indv_pri ON indv_pri.cm_indv_rgst_id = D6.cm_sec_rgst_id  " + 
			"		INNER JOIN tnc_cut_cm_indv_rgst_h indv_sec ON indv_sec.cm_indv_rgst_id = D6.cm_pri_rgst_id  " + 
			"		INNER JOIN tnc_cut_cm_indv_rgst_h indv_ter ON indv_ter.cm_indv_rgst_id = D6.cm_pri_rgst_id  " + 
			"		INNER JOIN tnc_cut_diagnosis_icd10_master idcmaster ON idcmaster.diag_cde_ch_10 = D1.diag_cde_ch_10  " + 
			"		INNER JOIN tnc_cut_saving_reason_master savingmaster ON savingmaster.rsn_id = D3.rsn_id  " + 
			"		  " + 
			"		LEFT JOIN tnc_cot_tpa_address TPA ON TPA.thrd_party_addr_id = INJ.tpa_addr_id   " + 
			"	    LEFT JOIN tnc_cot_carrier_address CRRAD ON CRRAD.carr_addr_id = INJ.carr_addr_id     " + 
			"		LEFT JOIN tnc_emt_employer EMP ON EMP.empr_id = INJ.empr_id                          		  " + 
			"		LEFT JOIN tnc_emt_employer_address EMPAD ON EMPAD.addr_id = INJ.empr_addr_id                        		  " + 
			"		LEFT JOIN tnc_emt_state tnc_emt_state_a ON tnc_emt_state_a.st_cde = EMPAD.st_cde  " + 
			"		LEFT JOIN tnc_emt_state tnc_emt_state_b ON tnc_emt_state_b.st_cde = CRRAD.st_cde  " + 
			"		LEFT JOIN tnc_emt_state tnc_emt_state_c ON tnc_emt_state_c.st_cde = TPA.st_cde  " + 
			"       " ;
	
	@Override
	public List<CMClosureWorkList> getSearchList(CMClosureMain cmClosureMain) throws ApplicationException {
	Session cmClosureSession=null;
	
	
	StringBuilder sbQuery = new StringBuilder(LIST_QUERY);
	
	
     String   and=" WHERE  ";
     
	if(cmClosureMain.getSsn() != null){
		sbQuery.append(and)
		.append(" CLM.CLMNT_SSN = ").append(cmClosureMain.getSsn()).append(" ");
		and = " AND ";
	}
	if(cmClosureMain.getStateFileYear() != null){
		sbQuery.append(and)
		.append(" INJ.ST_FILE_YR = ").append(cmClosureMain.getStateFileYear()).append(" ");
		and = " AND ";
	}
	
	if(cmClosureMain.getLastName() != null){
		sbQuery.append(and)
		.append(" UPPER(CLM.CLMNT_LAST_NME) LIKE '%").append(cmClosureMain.getLastName().toUpperCase()).append("%' ");
		and = " AND ";
	}
	if(cmClosureMain.getEmprAddId() != null){
		sbQuery.append(and)
		.append(" INJ.EMPR_ADDR_ID = ").append(cmClosureMain.getEmprAddId()).append("  ");
		and = " AND ";
	}
	if(cmClosureMain.getDateOfInjury() != null){
		sbQuery.append(and)
		.append(" TO_CHAR(INJ.DTE_OF_INJR,'mm-dd-yyyy') = '")
		.append(format.format(cmClosureMain.getDateOfInjury())).append("' ");
		and = " AND ";
	}
	if(cmClosureMain.getClaimTrnNumber() != null){
		sbQuery.append(and)
		.append(" INJ.CLM_TRAN_NBR =").append( cmClosureMain.getClaimTrnNumber()).append(" ");
		and = " AND ";
		
	}
	if(cmClosureMain.getFein() != null){
		sbQuery.append(and)
		.append(" EMP.FEIN LIKE '%").append(cmClosureMain.getFein()).append("%' ");
		and = " AND ";
		
	}
	
	if (cmClosureMain.getDba() != null) {
		sbQuery.append(" AND ");
		sbQuery.append("(EMP.EMPR_NME='" + cmClosureMain.getDba() + "')");
	}
	
	cmClosureSession = getSession();
	List<CMClosureWorkList> cmClosureDetails = new ArrayList<CMClosureWorkList>();
	Query query = cmClosureSession.createSQLQuery(sbQuery.toString());
	
	List<Object[]> clmHstObjects = (List<Object[]>) query.list();
	
	for (Object[] object : clmHstObjects) {
		CMClosureWorkList cmClousreDtls = new CMClosureWorkList();
		InjuryEntity injuryEntity = new InjuryEntity();
		ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
		EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
		EmployerMasterEntity employerMasterEntity = new EmployerMasterEntity();
		StateMasterEntity stateMasterEntity = new StateMasterEntity();
		CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
		TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
		CMPrvrRegistrationEntity cmPrvrRegistrationEntity=new  CMPrvrRegistrationEntity();
		CMCloseHeaderEntity cmCloseHeaderEntity=new CMCloseHeaderEntity();
		CmClosureD1Entity cmDiagnosisD1Entity = new CmClosureD1Entity();
		CmClosureD2Entity cmProcedureD2Entity = new CmClosureD2Entity();
		CmClosureD4Entity physicanD4Entity=new CmClosureD4Entity();
		CmClosureD3Entity savingD3Entity =new CmClosureD3Entity();
		CmClosureD6Entity caseManagerD6Entity = new CmClosureD6Entity();
		CMCaseManagers cmCaseManagerSecondaryAndTertiary=new CMCaseManagers();
		CMIndividualRegisterEntity individualRegisterEntity =new CMIndividualRegisterEntity();
		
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
			claimantMasterEntity.setClaimantDob((Date) object[11]);
		}
		if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
			injuryEntity.setTnCountyOfInjury(Integer.valueOf(TnCompUtil.nullCheck(object[12])));
		}
		if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
			claimantMasterEntity.setClaimantGender(Integer.valueOf(TnCompUtil.nullCheck(object[13])));
		}
		if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
			injuryEntity.setEmployeeJobTitle(String.valueOf(TnCompUtil.nullCheck(object[14])));
		}
		
		
		if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
			injuryEntity.setInsurerClaimNumber(String.valueOf(TnCompUtil.nullCheck(object[15])));
		}
		
		if (TnCompUtil.nullCheck(object[16]).trim().length() > 0) {
			employerMasterEntity.setRelatedFein(String.valueOf(TnCompUtil.nullCheck(object[16])));
		}
		
		if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
			employerAddressEntity.setAddressId(Long.valueOf(TnCompUtil.nullCheck(object[17])));
		}
		if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
			injuryEntity.setClaimEmployerName(String.valueOf(TnCompUtil.nullCheck(object[18])));
		}
		
		if (TnCompUtil.nullCheck(object[19]).trim().length() > 0) {
			employerAddressEntity.setAddress1(String.valueOf(TnCompUtil.nullCheck(object[19])));
		}
		if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
			employerAddressEntity.setAddress2(String.valueOf(TnCompUtil.nullCheck(object[20])));
		}
		if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
			employerAddressEntity.setCity(String.valueOf(TnCompUtil.nullCheck(object[21])));
		}
		if (TnCompUtil.nullCheck(object[22]).trim().length() > 0) {
			stateMasterEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[22])));
		}
		if (TnCompUtil.nullCheck(object[23]).trim().length() > 0) {
			employerAddressEntity.setZip1(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[23]))));
		}
		if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
			employerAddressEntity.setZip2(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[24]))));
		}
		
		
		if (TnCompUtil.nullCheck(object[25]).trim().length() > 0) {
			injuryEntity.setCarrierId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[25]))));
		}

		if (TnCompUtil.nullCheck(object[26]).trim().length() > 0) {
			carrierAddressEntity.setStreet1(String.valueOf((TnCompUtil.nullCheck(object[26]))));
		}
		if (TnCompUtil.nullCheck(object[27]).trim().length() > 0) {
			carrierAddressEntity.setStreet2(String.valueOf((TnCompUtil.nullCheck(object[27]))));
		}

		if (TnCompUtil.nullCheck(object[28]).trim().length() > 0) {
			carrierAddressEntity.setCityName(String.valueOf(TnCompUtil.nullCheck(object[28])));
		}

		if (TnCompUtil.nullCheck(object[29]).trim().length() > 0) {
			carrierAddressEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[29])));
		}

		if (TnCompUtil.nullCheck(object[30]).trim().length() > 0) {
			carrierAddressEntity.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[30])));
		}

		if (TnCompUtil.nullCheck(object[31]).trim().length() > 0) {
			carrierAddressEntity.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[31])));
		}
		
		
		if (TnCompUtil.nullCheck(object[32]).trim().length() > 0) {
			injuryEntity.setTpaId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[32]))));
		}

		if (TnCompUtil.nullCheck(object[33]).trim().length() > 0) {
			tpaMasterAddressEntity.setStreet1((String.valueOf(TnCompUtil.nullCheck(object[33]))));
		}
		if (TnCompUtil.nullCheck(object[34]).trim().length() > 0) {
			tpaMasterAddressEntity.setStreet2((String.valueOf(TnCompUtil.nullCheck(object[34]))));
		}
		if (TnCompUtil.nullCheck(object[35]).trim().length() > 0) {
			tpaMasterAddressEntity.setCityName((String.valueOf(TnCompUtil.nullCheck(object[35]))));
		}

		if (TnCompUtil.nullCheck(object[36]).trim().length() > 0) {
		employerAddressEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[36])));
		}
		if (TnCompUtil.nullCheck(object[37]).trim().length() > 0) {
			tpaMasterAddressEntity.setZip1(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[37]))));
		}
		if (TnCompUtil.nullCheck(object[38]).trim().length() > 0) {
			tpaMasterAddressEntity.setZip2(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[38]))));
		}
		
		if (TnCompUtil.nullCheck(object[39]).trim().length() > 0) {
			cmCloseHeaderEntity.setConformationNbr(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[39]))));
		}
		if (TnCompUtil.nullCheck(object[40]).trim().length() > 0) {
	    	cmCloseHeaderEntity.setCmClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[40]))));
		}
		if (TnCompUtil.nullCheck(object[41]).trim().length() > 0) {
			cmCloseHeaderEntity.setCmNoteId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[41]))));
		}
		if (TnCompUtil.nullCheck(object[42]).trim().length() > 0) {
			cmCloseHeaderEntity.setCmPrvrRgstId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[42]))));
		}
		if (TnCompUtil.nullCheck(object[43]).trim().length() > 0) {
			cmCloseHeaderEntity.setDateCseClosure((Date) object[43]);
		}
			
		if (TnCompUtil.nullCheck(object[44]).trim().length() > 0) {
			cmCloseHeaderEntity.setAssnCost(new BigDecimal(String.valueOf(TnCompUtil.nullCheck(object[44]))));
		}
		if (TnCompUtil.nullCheck(object[45]).trim().length() > 0) {
			cmCloseHeaderEntity.setNbrOfWksOpn(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[45]))));
		}
		if (TnCompUtil.nullCheck(object[46]).trim().length() > 0) {
			cmCloseHeaderEntity.setClosureCode(String.valueOf(TnCompUtil.nullCheck(object[46])));
		}
		if (TnCompUtil.nullCheck(object[47]).trim().length() > 0) {
			cmCloseHeaderEntity.setMedSvgsAmount(new BigDecimal(String.valueOf(TnCompUtil.nullCheck(object[47]))));
		}
		if (TnCompUtil.nullCheck(object[48]).trim().length() > 0) {
			cmCloseHeaderEntity.setIdmtySvgsAmount(new BigDecimal(String.valueOf(TnCompUtil.nullCheck(object[48])))); 
		}
		if (TnCompUtil.nullCheck(object[49]).trim().length() > 0) {
			cmPrvrRegistrationEntity.setProviderCompanyName(String.valueOf(TnCompUtil.nullCheck(object[49])));
		}			
		if (TnCompUtil.nullCheck(object[50]).trim().length() > 0) {
			cmCloseHeaderEntity.setMedSvgsComment(String.valueOf(TnCompUtil.nullCheck(object[50])));
		}
		if (TnCompUtil.nullCheck(object[51]).trim().length() > 0) {
			cmCloseHeaderEntity.setIdmtySvgsComment(String.valueOf(TnCompUtil.nullCheck(object[51])));
		}
		if (TnCompUtil.nullCheck(object[52]).trim().length() > 0) {
			cmCloseHeaderEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[52])));
		}
		if (TnCompUtil.nullCheck(object[53]).trim().length() > 0) {
			cmCloseHeaderEntity.setDateStReceived((Date) object[53]);
		}
		if (TnCompUtil.nullCheck(object[54]).trim().length() > 0) {
			cmCloseHeaderEntity.setRtwDate((Date) object[54]);
		}
		
		if (TnCompUtil.nullCheck(object[55]).trim().length() > 0) {
			cmCloseHeaderEntity.setPhysicalTherpInd(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[55]))));
		}
		if (TnCompUtil.nullCheck(object[56]).trim().length() > 0) {
			physicanD4Entity.setCmMedCarweFirstName(String.valueOf(TnCompUtil.nullCheck(object[56])));
		}
		if (TnCompUtil.nullCheck(object[57]).trim().length() > 0) {
			physicanD4Entity.setCmMedCarweMidInit(String.valueOf(TnCompUtil.nullCheck(object[57])));
		}
		if (TnCompUtil.nullCheck(object[58]).trim().length() > 0) {
			physicanD4Entity.setCmMedCarweLastName(String.valueOf(TnCompUtil.nullCheck(object[58])));
		}
		if (TnCompUtil.nullCheck(object[59]).trim().length() > 0) {
			physicanD4Entity.setCmSpecialCode(String.valueOf(TnCompUtil.nullCheck(object[59])));
		}
		if (TnCompUtil.nullCheck(object[60]).trim().length() > 0) {
			physicanD4Entity.setCmLicNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[60]))));  //cmDiagnosisD1Entity
		}
		if (TnCompUtil.nullCheck(object[61]).trim().length() > 0) {
			cmDiagnosisD1Entity.setCmDiagnosisCodeCh(String.valueOf(TnCompUtil.nullCheck(object[61])));
		}
		if (TnCompUtil.nullCheck(object[62]).trim().length() > 0) {
			cmProcedureD2Entity.setProcedureCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[62]))));
		}
		if (TnCompUtil.nullCheck(object[63]).trim().length() > 0) {
			savingD3Entity.setSaveAcpl(String.valueOf(TnCompUtil.nullCheck(object[63])));
		}

		if (TnCompUtil.nullCheck(object[64]).trim().length() > 0) {
			individualRegisterEntity.setRegisteredNumber(String.valueOf(TnCompUtil.nullCheck(object[64])));
		}
		
		if (TnCompUtil.nullCheck(object[65]).trim().length() > 0) {
			caseManagerD6Entity.setCmPriRegNum(String.valueOf(TnCompUtil.nullCheck(object[65])));
		}
		if (TnCompUtil.nullCheck(object[66]).trim().length() > 0) {
			caseManagerD6Entity.setCmSecRegNbr(String.valueOf(TnCompUtil.nullCheck(object[66])));
		}
		if (TnCompUtil.nullCheck(object[67]).trim().length() > 0) {
			caseManagerD6Entity.setCmTerRegNbr(String.valueOf(TnCompUtil.nullCheck(object[67])));
		}
		
		if (TnCompUtil.nullCheck(object[68]).trim().length() > 0) {
			caseManagerD6Entity.setEmpAbleReturnInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[68]))));
		}
		if (TnCompUtil.nullCheck(object[69]).trim().length() > 0) {
			caseManagerD6Entity.setEmpAbleRtw(String.valueOf(TnCompUtil.nullCheck(object[69])));
		}

		if (TnCompUtil.nullCheck(object[70]).trim().length() > 0) {
			caseManagerD6Entity.setEeNoteClmClosureInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[70]))));
		}
		
		if (TnCompUtil.nullCheck(object[71]).trim().length() > 0) {
			caseManagerD6Entity.setEeNoteClaimClosure(String.valueOf(TnCompUtil.nullCheck(object[71])));
		}
		
		if (TnCompUtil.nullCheck(object[72]).trim().length() > 0) {
			caseManagerD6Entity.setEmpPrscrOpiodsInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[72]))));
		}
		
		if (TnCompUtil.nullCheck(object[73]).trim().length() > 0) {
			caseManagerD6Entity.setEmprPrscrOpiods(String.valueOf(TnCompUtil.nullCheck(object[73])));
		}

		if (TnCompUtil.nullCheck(object[74]).trim().length() > 0) {
			individualRegisterEntity.setIndividualFisrtName(String.valueOf(TnCompUtil.nullCheck(object[74])));
		}
		if (TnCompUtil.nullCheck(object[75]).trim().length() > 0) {
			individualRegisterEntity.setIndividualMidIntial(String.valueOf(TnCompUtil.nullCheck(object[75])));
		}
		if (TnCompUtil.nullCheck(object[76]).trim().length() > 0) {
			individualRegisterEntity.setIndividualLastName(String.valueOf(TnCompUtil.nullCheck(object[76])));
		}
		if (TnCompUtil.nullCheck(object[77]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualSecFisrtName(String.valueOf(TnCompUtil.nullCheck(object[77])));
		}
		if (TnCompUtil.nullCheck(object[78]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualSecMidIntial(String.valueOf(TnCompUtil.nullCheck(object[78])));
		}
		if (TnCompUtil.nullCheck(object[79]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualSecLastName(String.valueOf(TnCompUtil.nullCheck(object[79])));
		}			
		if (TnCompUtil.nullCheck(object[80]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualTerFisrtName(String.valueOf(TnCompUtil.nullCheck(object[80])));
		}
		if (TnCompUtil.nullCheck(object[81]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualTerMidIntial(String.valueOf(TnCompUtil.nullCheck(object[81])));
		}
		if (TnCompUtil.nullCheck(object[82]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualTerLastName(String.valueOf(TnCompUtil.nullCheck(object[82])));
		}	
		
		if (TnCompUtil.nullCheck(object[83]).trim().length() > 0) {
			cmDiagnosisD1Entity.setDescription(String.valueOf(TnCompUtil.nullCheck(object[83])));
	    }			
		if (TnCompUtil.nullCheck(object[84]).trim().length() > 0) {
			employerMasterEntity.setEmployerId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[84]))));
		}
		if (TnCompUtil.nullCheck(object[85]).trim().length() > 0) {
			claimantMasterEntity.setClaimantId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[85]))));
		}
		if (TnCompUtil.nullCheck(object[86]).trim().length() > 0) {
			carrierAddressEntity.setCarrierAddrId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[86]))));
		}
		if (TnCompUtil.nullCheck(object[87]).trim().length() > 0) {
			tpaMasterAddressEntity.setTpaId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[87]))));
		}
		if (TnCompUtil.nullCheck(object[88]).trim().length() > 0) {
			cmPrvrRegistrationEntity.setRegistrationID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[88]))));
		}
		if (TnCompUtil.nullCheck(object[89]).trim().length() > 0) {
			cmDiagnosisD1Entity.setCmClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[89]))));
		}
		if (TnCompUtil.nullCheck(object[90]).trim().length() > 0) {
			caseManagerD6Entity.setCmClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[90]))));
		}
		if (TnCompUtil.nullCheck(object[91]).trim().length() > 0) {
			physicanD4Entity.setCmClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[91]))));
		}
		if (TnCompUtil.nullCheck(object[92]).trim().length() > 0) {
			cmDiagnosisD1Entity.setCmClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[92]))));
		}
		if (TnCompUtil.nullCheck(object[93]).trim().length() > 0) {
			cmProcedureD2Entity.setCmClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[93]))));
		}
		if (TnCompUtil.nullCheck(object[94]).trim().length() > 0) {
			savingD3Entity.setCmClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[94]))));
		}
		if (TnCompUtil.nullCheck(object[95]).trim().length() > 0) {
			caseManagerD6Entity.setAccessToCare(String.valueOf(TnCompUtil.nullCheck(object[95])));
		}
		
		if (TnCompUtil.nullCheck(object[96]).trim().length() > 0) {
			caseManagerD6Entity.setAccessToCareInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[96]))));
		}
		
		if (TnCompUtil.nullCheck(object[97]).trim().length() > 0) {
			individualRegisterEntity.setIndividualRegisterID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[97]))));
		}
		if (TnCompUtil.nullCheck(object[98]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualSecRegisterID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[98]))));
		}
		if (TnCompUtil.nullCheck(object[99]).trim().length() > 0) {
			cmCaseManagerSecondaryAndTertiary.setIndividualTerRegisterID(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[99]))));
		}
		
		cmClousreDtls.setInjuryEntity(injuryEntity);
		cmClousreDtls.setCarrierAddressEntity(carrierAddressEntity);
		cmClousreDtls.setClaimantMasterEntity(claimantMasterEntity);
		cmClousreDtls.setEmployerAddressEntity(employerAddressEntity);
		cmClousreDtls.setEmployerMasterEntity(employerMasterEntity);
		cmClousreDtls.setStateMasterEntity(stateMasterEntity);
		cmClousreDtls.setCarrierAddressEntity(carrierAddressEntity);
		cmClousreDtls.setTpaMasterAddressEntity(tpaMasterAddressEntity);
		cmClousreDtls.setCmIndividualRegisterEntity(individualRegisterEntity);
		cmClousreDtls.setCmProviderRegisterEntity(cmPrvrRegistrationEntity);
		cmClousreDtls.setCmCloseHeaderEntity(cmCloseHeaderEntity);
		cmClousreDtls.setCmClosureD1Entity(cmDiagnosisD1Entity);
		cmClousreDtls.setCmClosureD2Entity(cmProcedureD2Entity);
		cmClousreDtls.setCmClosureD3Entity(savingD3Entity);
		cmClousreDtls.setCmClosureD4Entity(physicanD4Entity);
		cmClousreDtls.setCmClosureD6Entity(caseManagerD6Entity);
		cmClousreDtls.setCmCaseManagers(cmCaseManagerSecondaryAndTertiary);
		
		cmClosureDetails.add(cmClousreDtls);
}
	return  cmClosureDetails;
}


}