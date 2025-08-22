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
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.QueryUtil;
import com.tn.gov.util.TnCompUtil;


@Repository("cmClosureDao")
@Transactional
public class CMClosureDaoImpl extends CustomHibernateDaoSupport implements CMClosureDao {
	
	private static final Logger log = LogManager.getLogger(CMClosureDaoImpl.class);
	
	@Autowired
	private MessagesUtil messageUtil;
	
	@Autowired
	private QueryUtil queryUtil;
	
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	
	private static final String SEARCH_SQL = 
			 " SELECT distinct CLH.DTE_ST_RCV, '' as CMLastName, CLMN.CLMNT_SSN, INJ.DTE_OF_INJR, "
					 + " INJ.ST_FILE_NBR, INJ.ST_FILE_YR, INJ.CLM_TRAN_NBR, EMPR.FEIN, "
					 + " CLMN.CLMNT_LAST_NME, INJ.EMPR_ADDR_ID, INJ.CLM_EMPR_NME, CRR.CARR_NME,  "
					 + " INJ.EMPL_FRST_NME, INJ.EMPL_MID_INIT, INJ.EMPL_LAST_NME, "
					 + " CLMN.CLMNT_FRST_NME, CLMN.CLMNT_MID_INIT,   "
					 + " CLMN.CLMNT_DOB, INJ.EMPL_JOB_TTL, INJ.TN_CNTY_OF_INJR, "
					 + " CLMN.CLMNT_GNDR, INJ.INSR_CLM_NBR, INJ.EMPL_SSN,  "
					 + " EMPADD.STR1 as EMPSTR1, EMPADD.STR2 as EMPSTR2, EMPADD.CTY_NME as EMPCIT_NAME, STA.ST_NME  as EMPST_NME, "
					 + " EMPADD.ZIP1 as EMPZIP1, EMPADD.ZIP2 as EMPZIP2, INJ.CARR_ID, "
					 + " CRRADD.STR1 as CRRSTR1, CRRADD.STR2 as CRRSTR2, CRRADD.CTY_NME as CRRCTY_NME, "
					 + " STB.ST_NME as CRRST_NME, CRRADD.ZIP1 as CRRZIP1, CRRADD.ZIP2 as CRRZIP2, "
					 + " INJ.TPA_ID, TPAADD.STR1 as TPASTR1, TPAADD.STR2 as TPASTR2, "
					 + " TPAADD.CTY_NME as TPACTY_NME, STC.ST_NME as TPAST_NME, TPAADD.ZIP1 as TPAZIP1, "
					 + " TPAADD.ZIP2 as TPAZIP2, INJ.CLM_SRCE, INJ.MDUL_ID, "
					 + " INJ.CLM_STA, INJ.EMPR_ID, INJ.CARR_ADDR_ID, "
					 + " INJ.TPA_ADDR_ID, INJ.CLMNT_ID, "
					 + " INJ.C20_FORM_STA, INJ.EDI_FLG "
					 + " FROM TNC_CUT_CM_CLOS_H CLH "
					 + " INNER JOIN TNC_CLT_INJURY INJ ON INJ.CLM_TRAN_NBR = CLH.CLM_TRAN_NBR "
					 + " INNER JOIN TNC_CLT_CLAIMANT CLMN ON CLMN.CLMNT_ID  = INJ.CLMNT_ID "
					 + " LEFT JOIN TNC_COT_CARRIER_ADDRESS CRRADD ON CRRADD.CARR_ADDR_ID  = INJ.CARR_ADDR_ID "
					 + " LEFT JOIN TNC_COT_TPA_ADDRESS TPAADD ON TPAADD.THRD_PARTY_ADDR_ID  = INJ.TPA_ADDR_ID "
					 + " LEFT JOIN TNC_EMT_EMPLOYER EMPR ON EMPR.EMPR_ID  = INJ.EMPR_ID "
					 + " LEFT JOIN TNC_EMT_EMPLOYER_ADDRESS EMPADD ON EMPADD.ADDR_ID  = INJ.EMPR_ADDR_ID "
					 + " LEFT JOIN TNC_EMT_STATE STA ON STA.ST_CDE  = EMPADD.ST_CDE "
					 + " LEFT JOIN TNC_EMT_STATE STB ON STB.ST_CDE  = CRRADD.ST_CDE "
					 + " LEFT JOIN TNC_EMT_STATE STC ON STC.ST_CDE  = TPAADD.ST_CDE "
					 + " LEFT JOIN TNC_COT_CARRIER CRR ON CRR.CARR_ID  = INJ.CARR_ID ";
	


	@Override
	public List<CMClosureWorkList> getSearchList(CMClosureMain cmClosureMain) throws ApplicationException {
		Session cmClosureSession=null;
		
		
		StringBuilder sbQuery = queryUtil.getCMClosureQuery();
		log.info("Closure Query :  "+sbQuery);
		
	     String   and=" AND ";
	     
		if(cmClosureMain.getSsn() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_CLAIMANT.CLMNT_SSN = ").append(cmClosureMain.getSsn()).append(" ");
			and = " AND ";
		}
		if(cmClosureMain.getStateFileYear() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_INJURY.ST_FILE_YR = ").append(cmClosureMain.getStateFileYear()).append(" ");
			and = " AND ";
		}
		
		if(cmClosureMain.getLastName() != null){
			sbQuery.append(and)
			.append(" UPPER(TNC_CLT_CLAIMANT.CLMNT_LAST_NME) LIKE '%").append(cmClosureMain.getLastName().toUpperCase()).append("%' ");
			and = " AND ";
		}
		if(cmClosureMain.getEmprAddId() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_INJURY.EMPR_ADDR_ID = ").append(cmClosureMain.getEmprAddId()).append("  ");
			and = " AND ";
		}
		if(cmClosureMain.getDateOfInjury() != null){
			sbQuery.append(and)
			.append(" TO_CHAR(TNC_CLT_INJURY.DTE_OF_INJR,'mm-dd-yyyy') = '")
			.append(format.format(cmClosureMain.getDateOfInjury())).append("' ");
			and = " AND ";
		}
		if(cmClosureMain.getClaimTrnNumber() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_INJURY.CLM_TRAN_NBR =").append( cmClosureMain.getClaimTrnNumber()).append(" ");
			and = " AND ";
			
		}
		if(cmClosureMain.getFein() != null){
			sbQuery.append(and)
			.append(" TNC_EMT_EMPLOYER.FEIN LIKE '%").append(cmClosureMain.getFein()).append("%' ");
			and = " AND ";
			
		}
		
		if (cmClosureMain.getDba() != null) {
			sbQuery.append(" AND ");

			sbQuery.append("(TNC_EMT_EMPLOYER.EMPR_NME='" + cmClosureMain.getDba() + "')");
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
	
