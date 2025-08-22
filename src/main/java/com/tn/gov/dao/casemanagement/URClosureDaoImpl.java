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

//import com.tn.gov.entity.URCloseHeaderEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.MedCareProviderMasterEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.entity.cm.CmClosureD1Entity;
import com.tn.gov.entity.cm.CmClosureD2Entity;
import com.tn.gov.entity.cm.PortalFormLogEntity;
import com.tn.gov.entity.cm.URAuthTreatingPhysicianEntity;
import com.tn.gov.entity.cm.URClosureChiroDEntity;
import com.tn.gov.entity.cm.URClosureChiroHEntity;
import com.tn.gov.entity.cm.URClosureConcurrentDEntity;
import com.tn.gov.entity.cm.URClosureHEntity;
import com.tn.gov.entity.cm.URClosurePreAdmissionDEntity;
import com.tn.gov.entity.cm.URClosureRetroHEntity;
import com.tn.gov.entity.cm.URClosureTreatmentEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.entity.cm.UrClosureAdjusterEntity;
import com.tn.gov.entity.cm.UrClosureDiagDEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherDEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherHEntity;
import com.tn.gov.entity.cm.UrClosureRetroDEntity;
//import com.tn.gov.entity.UR.URIndividualRegisterEntity;
//import com.tn.gov.entity.UR.URPrvrRegistrationEntity;
//import com.tn.gov.entity.UR.URClosureD1Entity;
//import com.tn.gov.entity.UR.URClosureD2Entity;
//import com.tn.gov.entity.UR.URClosureD3Entity;
//import com.tn.gov.entity.UR.URClosureD4Entity;
//import com.tn.gov.entity.UR.URClosureD6Entity;
import com.tn.gov.entity.coverage.CarrierAddressEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.entity.coverage.TPAMasterAddressEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.casemanagement.URClosureDetails;
import com.tn.gov.model.casemanagement.URClosureMain;
import com.tn.gov.model.casemanagement.URClosureWorkList;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.QueryUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("urClosureDao")
@Transactional
public class URClosureDaoImpl extends CustomHibernateDaoSupport implements URClosureDao {

	private static final Logger log = LogManager.getLogger(URClosureDaoImpl.class);

	@Autowired
	private MessagesUtil messageUtil;

	@Autowired
	private QueryUtil queryUtil ;

	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	private static final String SEARCH_SQL = " SELECT distinct CLH.DTE_ST_RCV, '' as URLastName, CLMN.CLMNT_SSN, INJ.DTE_OF_INJR, "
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
			+ " TPAADD.ZIP2 as TPAZIP2, INJ.CLM_SRCE, INJ.MDUL_ID, " + " INJ.CLM_STA, INJ.EMPR_ID, INJ.CARR_ADDR_ID, "
			+ " INJ.TPA_ADDR_ID, INJ.CLMNT_ID, " + " INJ.C20_FORM_STA, INJ.EDI_FLG " + " FROM TNC_CUT_UR_CLOSURE_H CLH "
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
	public List<URClosureWorkList> getSearchList(URClosureMain urClosureMain) throws ApplicationException {
		Session URClosureSession=null;
		
		
		StringBuilder sbQuery = queryUtil.getURClosureQuery();
		log.info("Closure Query :  "+sbQuery);
		
	     String   and=" AND ";
	     
		if(urClosureMain.getClaimantSsn() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_INJURY.EMPL_SSN = ").append(urClosureMain.getClaimantSsn()).append(" ");
			and = " AND ";
		}
		if(urClosureMain.getStateFileYear() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_INJURY.ST_FILE_YR = ").append(urClosureMain.getStateFileYear()).append(" ");
			and = " AND ";
		}
		
		if(urClosureMain.getClaimantLastName() != null){
			sbQuery.append(and)
			.append(" UPPER(TNC_CLT_CLAIMANT.CLMNT_LAST_NME) LIKE '%").append(urClosureMain.getClaimantLastName().toUpperCase()).append("%' ");
			and = " AND ";
		}
		if(urClosureMain.getEmprAddId() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_INJURY.EMPR_ADDR_ID = ").append(urClosureMain.getEmprAddId()).append("  ");
			and = " AND ";
		}
		if(urClosureMain.getDateOfInjury() != null){
			sbQuery.append(and)
			.append(" TO_CHAR(TNC_CLT_INJURY.DTE_OF_INJR,'mm-dd-yyyy') = '")
			.append(format.format(urClosureMain.getDateOfInjury())).append("' ");
			and = " AND ";
		}
		if(urClosureMain.getClaimTrnNumber() != null){
			sbQuery.append(and)
			.append(" TNC_CLT_INJURY.CLM_TRAN_NBR =").append( urClosureMain.getClaimTrnNumber()).append(" ");
			and = " AND ";
			
		}
		if(urClosureMain.getFein() != null){
			sbQuery.append(and)
			.append(" TNC_EMT_EMPLOYER.FEIN LIKE '%").append(urClosureMain.getFein()).append("%' ");
			and = " AND ";
			
		}
		
		if (urClosureMain.getDba() != null) {
			sbQuery.append(" AND ");

			sbQuery.append("(TNC_EMT_EMPLOYER.EMPR_NME='" + urClosureMain.getDba() + "')");
		}
		
		URClosureSession = getSession();
		List<URClosureWorkList> URClosureDetails = new ArrayList<URClosureWorkList>();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());
		
		List<Object[]> clmHstObjects = (List<Object[]>) query.list();
		
		for (Object[] object : clmHstObjects) {
			URClosureWorkList URClousreDtls = new URClosureWorkList();
			InjuryEntity injuryEntity = new InjuryEntity();
			ClaimantMasterEntity claimantMasterEntity = new ClaimantMasterEntity();
			EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
			EmployerMasterEntity employerMasterEntity = new EmployerMasterEntity();
			StateMasterEntity stateMasterEntity = new StateMasterEntity();
			CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
			TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
			CarrierMasterEntity carrierMasterEntity=new CarrierMasterEntity();
			UrClosureAdjusterEntity urClosureAdjusterEntity = new UrClosureAdjusterEntity();
			URClosureHEntity urClosureHEntity = new URClosureHEntity();
			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				injuryEntity.setEmployeeSSN(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[0]))));
			}
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				injuryEntity.setDateofInjury((Date) object[1]);
			}
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				injuryEntity.setEmployeeFirstName(String.valueOf(TnCompUtil.nullCheck(object[2])));
			}

			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				injuryEntity.setEmployeeMiddleInit(String.valueOf(TnCompUtil.nullCheck(object[3])));
			}
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				injuryEntity.setEmployeeLastName(String.valueOf(TnCompUtil.nullCheck(object[4])));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				claimantMasterEntity.setClaimantFirstName(String.valueOf(TnCompUtil.nullCheck(object[5])));
			}

			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				claimantMasterEntity.setClaimantMiddleInitial(String.valueOf(TnCompUtil.nullCheck(object[6])));
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				claimantMasterEntity.setClaimantLastName(String.valueOf(TnCompUtil.nullCheck(object[7])));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				claimantMasterEntity.setClaimantDob((Date) object[8]);
			}
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				claimantMasterEntity.setClaimantGender(Integer.valueOf(TnCompUtil.nullCheck(object[9])));
			}
			if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
				injuryEntity.setInsurerClaimNumber(String.valueOf(TnCompUtil.nullCheck(object[10])));
			}			
			if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
				employerMasterEntity.setFein(String.valueOf(TnCompUtil.nullCheck(object[11])));
			}
			if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
				injuryEntity.setEmployerAddressId(Long.valueOf(TnCompUtil.nullCheck(object[12])));
			}
			if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
				injuryEntity.setClaimEmployerName(String.valueOf(TnCompUtil.nullCheck(object[13])));
			}
			if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
				employerAddressEntity.setAddress1(String.valueOf(TnCompUtil.nullCheck(object[14])));
			}
			if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
				employerAddressEntity.setAddress2(String.valueOf(TnCompUtil.nullCheck(object[15])));
			}
			if (TnCompUtil.nullCheck(object[16]).trim().length() > 0) {
				employerAddressEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[16])));
			}

			if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
				employerAddressEntity.setCity(String.valueOf(TnCompUtil.nullCheck(object[17])));
			}
			if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
				injuryEntity.setCarrierId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[18]))));
			}
			if (TnCompUtil.nullCheck(object[19]).trim().length() > 0) {
				carrierAddressEntity.setStreet1(String.valueOf((TnCompUtil.nullCheck(object[19]))));
			}
			if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
				carrierAddressEntity.setStreet2(String.valueOf((TnCompUtil.nullCheck(object[20]))));
			}

			if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
				carrierAddressEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[21])));
			}

			if (TnCompUtil.nullCheck(object[22]).trim().length() > 0) {
				carrierAddressEntity.setCityName(String.valueOf(TnCompUtil.nullCheck(object[22])));
			}
			if (TnCompUtil.nullCheck(object[23]).trim().length() > 0) {
				injuryEntity.setTpaId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[23]))));
			}			
			if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
				tpaMasterAddressEntity.setStreet1(String.valueOf(TnCompUtil.nullCheck(object[24])));
			}
			if (TnCompUtil.nullCheck(object[25]).trim().length() > 0) {
				tpaMasterAddressEntity.setStreet2(String.valueOf(TnCompUtil.nullCheck(object[25])));
			}
			if (TnCompUtil.nullCheck(object[26]).trim().length() > 0) {
				tpaMasterAddressEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[26])));
			}			
			if (TnCompUtil.nullCheck(object[27]).trim().length() > 0) {
				tpaMasterAddressEntity.setCityName(String.valueOf(TnCompUtil.nullCheck(object[27])));
			}
			if (TnCompUtil.nullCheck(object[28]).trim().length() > 0) {
				injuryEntity.setClaimTranNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[28]))));
			}
			if (TnCompUtil.nullCheck(object[29]).trim().length() > 0) {
				injuryEntity.setStateFileNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[29]))));
			}
			
			if (TnCompUtil.nullCheck(object[30]).trim().length() > 0) {
				injuryEntity.setStateFileYear(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[30]))));
			}
			if (TnCompUtil.nullCheck(object[31]).trim().length() > 0) {
				injuryEntity.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[31])));
			}

			if (TnCompUtil.nullCheck(object[32]).trim().length() > 0) {
				injuryEntity.setCarrierAddressId(Long.parseLong(TnCompUtil.nullCheck(object[32])));
			}
			
			if (TnCompUtil.nullCheck(object[33]).trim().length() > 0) {
				injuryEntity.setTpaAddressId(Long.parseLong(TnCompUtil.nullCheck(object[33])));
			}
			if (TnCompUtil.nullCheck(object[34]).trim().length() > 0) {
				injuryEntity.setClaimantId(Long.parseLong(TnCompUtil.nullCheck(object[34])));
			}
			
			if (TnCompUtil.nullCheck(object[35]).trim().length() > 0) {
				carrierAddressEntity.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[35])));
			}
			if (TnCompUtil.nullCheck(object[36]).trim().length() > 0) {
				carrierAddressEntity.setZip2(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[36]))));
			}
			if (TnCompUtil.nullCheck(object[37]).trim().length() > 0) {
				tpaMasterAddressEntity.setZip1(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[37]))));
			}
			if (TnCompUtil.nullCheck(object[38]).trim().length() > 0) {
				tpaMasterAddressEntity.setZip2(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[38]))));
			}
			if (TnCompUtil.nullCheck(object[39]).trim().length() > 0) {
				employerAddressEntity.setZip1(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[39]))));
			}
			if (TnCompUtil.nullCheck(object[40]).trim().length() > 0) {
				employerAddressEntity.setZip2(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[40]))));
			}
			if (TnCompUtil.nullCheck(object[41]).trim().length() > 0) {
				injuryEntity.setModuleId(String.valueOf(TnCompUtil.nullCheck(object[41])));
			}
			if (TnCompUtil.nullCheck(object[42]).trim().length() > 0) {
				injuryEntity.setClaimSource(String.valueOf(TnCompUtil.nullCheck(object[42])));
			}
			if (TnCompUtil.nullCheck(object[43]).trim().length() > 0) {
				injuryEntity.setClaimStatus(String.valueOf(TnCompUtil.nullCheck(object[43])));
			}
			if (TnCompUtil.nullCheck(object[44]).trim().length() > 0) {
				injuryEntity.setEdiFlag(Integer.parseInt(String.valueOf(TnCompUtil.nullCheck(object[44]))));
			}
			if (TnCompUtil.nullCheck(object[45]).trim().length() > 0) {
				tpaMasterAddressEntity.setTpaId(Long.getLong(String.valueOf(TnCompUtil.nullCheck(object[45]))));  
			}
			if (TnCompUtil.nullCheck(object[46]).trim().length() > 0) {
				urClosureAdjusterEntity.setUrTransId(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[46]))));
			}
			if (TnCompUtil.nullCheck(object[47]).trim().length() > 0) {
				urClosureAdjusterEntity.setModuleId(String.valueOf(TnCompUtil.nullCheck(object[47])));
			}
			if (TnCompUtil.nullCheck(object[48]).trim().length() > 0) {
				urClosureAdjusterEntity.setAdjusterName(String.valueOf(TnCompUtil.nullCheck(object[48])));
			}
			if (TnCompUtil.nullCheck(object[49]).trim().length() > 0) {
				urClosureAdjusterEntity.setAdjusterEmail(String.valueOf(TnCompUtil.nullCheck(object[49])));
			}
			if (TnCompUtil.nullCheck(object[50]).trim().length() > 0) {
				urClosureAdjusterEntity.setCmplyEmail(String.valueOf(TnCompUtil.nullCheck(object[50])));
			}
			if (TnCompUtil.nullCheck(object[51]).trim().length() > 0) {
				urClosureAdjusterEntity.setPhoneNumber(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[51]))));
			}
			if (TnCompUtil.nullCheck(object[52]).trim().length() > 0) {
				urClosureAdjusterEntity.setFaxNumber(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[52]))));
			}   
			if (TnCompUtil.nullCheck(object[53]).trim().length() > 0) {
				urClosureHEntity.setUrClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[53]))));
			}
			if (TnCompUtil.nullCheck(object[54]).trim().length() > 0) {
				carrierMasterEntity.setCarrierName(String.valueOf(TnCompUtil.nullCheck(object[54])));
			}
			if (TnCompUtil.nullCheck(object[55]).trim().length() > 0) {
				employerMasterEntity.setEmployerName(String.valueOf(TnCompUtil.nullCheck(object[55])));
			}
			if (TnCompUtil.nullCheck(object[56]).trim().length() > 0) {
				employerAddressEntity.setStateCode(String.valueOf(TnCompUtil.nullCheck(object[56])));
			}
			if (TnCompUtil.nullCheck(object[57]).trim().length() > 0) {
				carrierAddressEntity.setStateCode(String.valueOf(TnCompUtil.nullCheck(object[57])));
			}
			if (TnCompUtil.nullCheck(object[58]).trim().length() > 0) {
				tpaMasterAddressEntity.setStateCode(String.valueOf(TnCompUtil.nullCheck(object[58])));
			}
			
			URClousreDtls.setInjuryEntity(injuryEntity);
			URClousreDtls.setCarrierAddressEntity(carrierAddressEntity);
			URClousreDtls.setEmployerAddressEntity(employerAddressEntity);
			URClousreDtls.setEmployerMasterEntity(employerMasterEntity);
			URClousreDtls.setStateMasterEntity(stateMasterEntity);
			URClousreDtls.setCarrierAddressEntity(carrierAddressEntity);
			URClousreDtls.setTpaMasterAddressEntity(tpaMasterAddressEntity);
			URClousreDtls.setClaimantMasterEntity(claimantMasterEntity);
			URClousreDtls.setCarrierMasterEntity(carrierMasterEntity);
			URClousreDtls.setUrClosureAdjusterEntity(urClosureAdjusterEntity);
			URClousreDtls.setUrClosureHEntity(urClosureHEntity);
			
			URClosureDetails.add(URClousreDtls);
	}
		return  URClosureDetails;
	}


	@Override
	public URClosureDetails getCaseManagementClosureDetails(URClosureMain URClosureMain) throws ApplicationException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public URClosureWorkList getURClosureUtilizationReview(URClosureMain urClosureMain)
			throws ApplicationException {
		Session URClosureSession = null;
		StringBuilder sbQuery = queryUtil.getURUtilizationReviewQuery();
		log.info("Closure Query :  " + sbQuery);

		sbQuery = searchCriteria(urClosureMain, sbQuery);

		URClosureSession = getSession();
	    URClosureWorkList urClosureDetails = new URClosureWorkList();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());

		List<Object[]> clmHstObjects = (List<Object[]>) query.list();

		for (Object[] object : clmHstObjects) {

			PortalFormLogEntity portalEntity = new PortalFormLogEntity();
			CMTreatingFacilityEntity treatingEntity = new CMTreatingFacilityEntity();
			StateMasterEntity stateMasterEntity = new StateMasterEntity();
			MedCareProviderMasterEntity medCareProviderMasterEntity = new MedCareProviderMasterEntity();
			URClosureHEntity urClosureHEntity=new URClosureHEntity();
			URAuthTreatingPhysicianEntity urAuthTreatingPhysicianEntity = new URAuthTreatingPhysicianEntity();

			URPrvrRegistrationHEntity urPrvrRegistrationHEntity = new URPrvrRegistrationHEntity();

			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				portalEntity.setClaimTranNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[0]))));
			}			
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				urClosureHEntity.setUrNotificationId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[1]))));
			}			
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				urClosureHEntity.setUrRegistrationId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[2]))));
			}
			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				urClosureHEntity.setUrClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[3]))));
			}
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				urPrvrRegistrationHEntity.setUrRegistrationNbr(String.valueOf(TnCompUtil.nullCheck(object[4])));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				medCareProviderMasterEntity.setMedCareFirstName(String.valueOf(TnCompUtil.nullCheck(object[5])));
			}
			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				medCareProviderMasterEntity.setMedCareMiddleInitial(String.valueOf(TnCompUtil.nullCheck(object[6])));
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				medCareProviderMasterEntity.setMedCareLastName(String.valueOf(TnCompUtil.nullCheck(object[7])));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				urClosureHEntity.setSpecialCode(String.valueOf(TnCompUtil.nullCheck(object[8])));
			}
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				medCareProviderMasterEntity.setLicenseNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[9]))));
			}
			if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
				urClosureHEntity.setFacId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[10]))));
			}
			if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
				treatingEntity.setStreet1(String.valueOf(TnCompUtil.nullCheck(object[11])));
			}
			if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
				treatingEntity.setStreet2(String.valueOf(TnCompUtil.nullCheck(object[12])));
			}

			if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
				treatingEntity.setCity(String.valueOf(TnCompUtil.nullCheck(object[13])));
			}
			if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
				stateMasterEntity.setStateName(String.valueOf(TnCompUtil.nullCheck(object[14])));
			}
			if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
				treatingEntity.setZip1(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[15]))));
			}

			if (TnCompUtil.nullCheck(object[16]).trim().length() > 0) {
				treatingEntity.setZip2(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[16]))));
			}
			if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthPhysicianId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[17]))));
			}	
			
			if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthStreet1(String.valueOf(TnCompUtil.nullCheck(object[18])));
			}
			if (TnCompUtil.nullCheck(object[19]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthStreet2(String.valueOf(TnCompUtil.nullCheck(object[19])));
			}
			if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthCity(String.valueOf(TnCompUtil.nullCheck(object[20])));
			}
			if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthState(String.valueOf(TnCompUtil.nullCheck(object[21])));
			}
			if (TnCompUtil.nullCheck(object[22]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthZip1(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[22]))));
			}	
			if (TnCompUtil.nullCheck(object[23]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthZip2(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[23]))));
			}	
			if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthPhNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[24]))));
			}	
			if (TnCompUtil.nullCheck(object[25]).trim().length() > 0) {
				urAuthTreatingPhysicianEntity.setAuthFax(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[25]))));
			}	
			if (TnCompUtil.nullCheck(object[26]).trim().length() > 0) {
				urClosureHEntity.setAdmaReviewInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[26]))));
			}
			if (TnCompUtil.nullCheck(object[27]).trim().length() > 0) {
				urClosureHEntity.setCncurReviewInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[27]))));
			}
			if (TnCompUtil.nullCheck(object[28]).trim().length() > 0) {
				urClosureHEntity.setRtrsprReviewInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[28]))));
			}
			if (TnCompUtil.nullCheck(object[29]).trim().length() > 0) {
				urClosureHEntity.setChiroReviewInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[29]))));
			}			
			if (TnCompUtil.nullCheck(object[30]).trim().length() > 0) {
				urClosureHEntity.setPhysicalTherepyReviewInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[30]))));
			}
			if (TnCompUtil.nullCheck(object[31]).trim().length() > 0) {
				urClosureHEntity.setNoActionTakenInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[31]))));
			}
			if (TnCompUtil.nullCheck(object[32]).trim().length() > 0) {
				urClosureHEntity.setUrCost(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[32]))));
			}
			if (TnCompUtil.nullCheck(object[33]).trim().length() > 0) {
				urClosureHEntity.setRevName(String.valueOf(TnCompUtil.nullCheck(object[33])));
			}
			if (TnCompUtil.nullCheck(object[34]).trim().length() > 0) {
				urClosureHEntity.setDateStateRecieved((Date) object[34]);
			}
			if (TnCompUtil.nullCheck(object[35]).trim().length() > 0) {
				urClosureHEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[35])));
			}
			if (TnCompUtil.nullCheck(object[36]).trim().length() > 0) {
				urClosureHEntity.setMedCareId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[36]))));
			}
			if (TnCompUtil.nullCheck(object[37]).trim().length() > 0) {
				urClosureHEntity.setClaimTranNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[37]))));
			}
			
			
			urClosureDetails.setPortalFormLogEntity(portalEntity);
			urClosureDetails.setCmTreatingFacilityEntity(treatingEntity);
			urClosureDetails.setStateMasterEntity(stateMasterEntity);
			urClosureDetails.setMedCareProviderMasterEntity(medCareProviderMasterEntity);
			urClosureDetails.setUrClosureHEntity(urClosureHEntity);  //URAuthTreatingPhysicianEntity
			urClosureDetails.setUrAuthTreatingPhysicianEntity(urAuthTreatingPhysicianEntity);
		}

		return urClosureDetails;
	}
	
	
	
	public URClosureWorkList getURClosurePreAdmissionReview(URClosureMain urClosureMain)
			throws ApplicationException {
		Session URClosureSession = null;
		StringBuilder sbQuery = queryUtil.getURClosurePreAdmissionReviewQuery();
		log.info("Closure Query :  " + sbQuery);

		sbQuery = searchCriteria(urClosureMain, sbQuery);

		URClosureSession = getSession();
		URClosureWorkList urClosureDetails = new URClosureWorkList();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());

		List<Object[]> clmHstObjects = (List<Object[]>) query.list();

		for (Object[] object : clmHstObjects) {
			
			URClosurePreAdmissionDEntity urClosurePreAdmissionDEntity = new URClosurePreAdmissionDEntity();
			
			
			URClosureHEntity urClosureHEntity = new URClosureHEntity();
			UrClosureDiagDEntity urClosureDiagDEntity = new UrClosureDiagDEntity();
			
			
			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				urClosureDiagDEntity.setCmDiagnosisCodeCh10(String.valueOf(TnCompUtil.nullCheck(object[0])));;
			}
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				urClosureDiagDEntity.setDescreption(String.valueOf(TnCompUtil.nullCheck(object[1])));;
			}
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setRqstLengthStay(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[2]))));
			}
			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setAuthLengthStay(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[3]))));
			}
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setActualLengthStay(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[4]))));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setDateFrom((Date) object[5]);
			}
			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setDateTo((Date) object[6]);
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setDespencyCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[7]))));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setInPetientSavings(new BigDecimal(String.valueOf(TnCompUtil.nullCheck(object[8]))));
			}
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[9])));
			}	
			if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
				urClosurePreAdmissionDEntity.setUrClosureTd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[10]))));
			}
			if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
				urClosureHEntity.setClaimTranNumber(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[11]))));
			}
			
			urClosureDetails.setUrClosureDiagDEntity(urClosureDiagDEntity);
			urClosureDetails.setUrClosurePreAdmissionDEntity(urClosurePreAdmissionDEntity);
			urClosureDetails.setUrClosureHEntity(urClosureHEntity);
			
		}
		return urClosureDetails;
		}

	@Override
	public URClosureWorkList getURClosureConcurrentReview(URClosureMain urClosureMain)

			throws ApplicationException {
		Session URClosureSession = null;
		StringBuilder sbQuery = queryUtil.getURConcurrentReviewQuery();
		log.info("Closure Query :  " + sbQuery);

		sbQuery = searchCriteria(urClosureMain, sbQuery);

		URClosureSession = getSession();
		URClosureWorkList urClosureDetails = new URClosureWorkList();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());

		List<Object[]> clmHstObjects = (List<Object[]>) query.list();

		for (Object[] object : clmHstObjects) {
			
			URClosureConcurrentDEntity   urClosureConcurrentDEntity=new URClosureConcurrentDEntity();
			UrClosureDiagDEntity urClosureDiagDEntity= new UrClosureDiagDEntity();
		
			
			URClosureRetroHEntity urClosureRetroHEntity=new  URClosureRetroHEntity();
			
			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				urClosureDiagDEntity.setCmDiagnosisCodeCh10(String.valueOf(TnCompUtil.nullCheck(object[0])));;
			}
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				urClosureDiagDEntity.setDescreption(String.valueOf(TnCompUtil.nullCheck(object[1])));
			}						
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				urClosureConcurrentDEntity.setCptCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[2]))));
			}
			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				urClosureConcurrentDEntity.setDespencyCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[3]))));
			}			
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				urClosureConcurrentDEntity.setCost(new BigDecimal(String.valueOf(TnCompUtil.nullCheck(object[4]))));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				urClosureConcurrentDEntity.setUrClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[5]))));
			}
			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				urClosureConcurrentDEntity.setAssgtId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[6]))));
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				urClosureConcurrentDEntity.setProcId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[7]))));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				urClosureRetroHEntity.setTotalSavings(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[8]))));
			}			
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				urClosureRetroHEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[9])));
			}
			
			urClosureDetails.setUrClosureConcurrentDEntity(urClosureConcurrentDEntity);
			urClosureDetails.setUrClosureRetroHEntity(urClosureRetroHEntity);
			urClosureDetails.setUrClosureDiagDEntity(urClosureDiagDEntity);
		}
		return urClosureDetails;
		}
	
	public URClosureWorkList getURClosureRetrospectiveReview(URClosureMain urClosureMain)

			throws ApplicationException {
		Session URClosureSession = null;
		StringBuilder sbQuery = queryUtil.getURRetrospectiveReviewQuery();
		log.info("Closure Query :  " + sbQuery);

		sbQuery = searchCriteria(urClosureMain, sbQuery);

		URClosureSession = getSession();
		URClosureWorkList urClosureDetails = new URClosureWorkList();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());

		List<Object[]> clmHstObjects = (List<Object[]>) query.list();

		for (Object[] object : clmHstObjects) {
			
			UrClosureRetroDEntity  urClosureRetroDEntity = new UrClosureRetroDEntity();
			UrClosureDiagDEntity urClosureDiagDEntity= new UrClosureDiagDEntity();
			
			
			URClosureRetroHEntity urClosureRetroHEntity=new  URClosureRetroHEntity();
	
			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				urClosureDiagDEntity.setCmDiagnosisCodeCh10(String.valueOf(TnCompUtil.nullCheck(object[0])));;
			}
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				urClosureDiagDEntity.setDescreption(String.valueOf(TnCompUtil.nullCheck(object[1])));
			}						
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				urClosureRetroDEntity.setCptCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[2]))));
			}
			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				urClosureRetroDEntity.setDespencyCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[3]))));
			}			
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				urClosureRetroDEntity.setCost(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[4]))));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				urClosureRetroDEntity.setUrClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[5]))));
			}
			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				urClosureRetroDEntity.setAssgtId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[6]))));
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				urClosureRetroDEntity.setProcId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[7]))));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				urClosureRetroHEntity.setTotalSavings(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[8]))));
			}			
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				urClosureRetroHEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[9])));
			}
			urClosureDetails.setUrclosureRetroDEntity(urClosureRetroDEntity);
			urClosureDetails.setUrClosureRetroHEntity(urClosureRetroHEntity);
			urClosureDetails.setUrClosureDiagDEntity(urClosureDiagDEntity);
		}
		return urClosureDetails;
		}
	@Override
	public URClosureWorkList getURClosureChiropracticReview(URClosureMain urClosureMain)

			throws ApplicationException {
		Session URClosureSession = null;
		StringBuilder sbQuery = queryUtil.getURChiropracticServiceQuery();
		log.info("Closure Query :  " + sbQuery);

		sbQuery = searchCriteria(urClosureMain, sbQuery);

		URClosureSession = getSession();
		URClosureWorkList urClosureDetails = new URClosureWorkList();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());

		List<Object[]> clmHstObjects = (List<Object[]>) query.list();

		for (Object[] object : clmHstObjects) {
			
		//	URClosureConcurrentDEntity urClosureConcurrentDEntity= new URClosureConcurrentDEntity();
			UrClosureDiagDEntity urClosureDiagDEntity = new UrClosureDiagDEntity();
			URClosureChiroDEntity urClosureChiroDEntity =new URClosureChiroDEntity();
			URClosureChiroHEntity urClosureChiroHEntity =new URClosureChiroHEntity();
		
	
			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				urClosureDiagDEntity.setCmDiagnosisCodeCh10(String.valueOf(TnCompUtil.nullCheck(object[0])));;
			}
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				urClosureDiagDEntity.setDescreption(String.valueOf(TnCompUtil.nullCheck(object[1])));
			}						
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				urClosureChiroDEntity.setUrClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[2]))));
			}
			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				urClosureChiroDEntity.setRequestService(String.valueOf(TnCompUtil.nullCheck(object[3])));
			}
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				urClosureChiroDEntity.setCost(new BigDecimal(String.valueOf(TnCompUtil.nullCheck(object[4]))));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				urClosureChiroDEntity.setAutherisedService(String.valueOf(TnCompUtil.nullCheck(object[5])));
			}
			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				urClosureChiroDEntity.setDespencyCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[6]))));
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				urClosureChiroDEntity.setSavings(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[7]))));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				urClosureChiroHEntity.setTotalCostTmnt(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[8]))));
			}
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				urClosureChiroHEntity.setTotalSavings(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[9]))));
			}
			if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
				urClosureChiroHEntity.setLengthTmntWeek(Double.parseDouble(TnCompUtil.nullCheck(object[10])));
			}
			if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
				urClosureChiroHEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[11])));
			}
			
			if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
				urClosureChiroDEntity.setAssgtId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[12]))));
			}
			
			urClosureDetails.setUrClosureChiroDEntity(urClosureChiroDEntity);
			urClosureDetails.setUrClosureChiroHEntity(urClosureChiroHEntity);
			urClosureDetails.setUrClosureDiagDEntity(urClosureDiagDEntity);
		}
		return urClosureDetails;
		}
	@Override
	public URClosureWorkList getURClosurePhysicalTheraphyReview(URClosureMain urClosureMain)

			throws ApplicationException {
		Session URClosureSession = null;
		StringBuilder sbQuery = queryUtil.getURPhysicalTheraphyQuery();
		log.info("Closure Query :  " + sbQuery);

		sbQuery = searchCriteria(urClosureMain, sbQuery);

		URClosureSession = getSession();
		URClosureWorkList urClosureDetails = new URClosureWorkList();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());

		List<Object[]> clmHstObjects = (List<Object[]>) query.list();

		for (Object[] object : clmHstObjects) {
			
			UrClosureDiagDEntity urClosureDiagDEntity = new UrClosureDiagDEntity();
			UrClosurePhysicianTherDEntity urClosurePhysicianTherDEntity =new UrClosurePhysicianTherDEntity();
		    UrClosurePhysicianTherHEntity urClosurePhysicianTherHEntity =new UrClosurePhysicianTherHEntity();
		
	
			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				urClosureDiagDEntity.setCmDiagnosisCodeCh10(String.valueOf(TnCompUtil.nullCheck(object[0])));;
			}
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				urClosureDiagDEntity.setDescreption(String.valueOf(TnCompUtil.nullCheck(object[1])));
			}						
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				urClosurePhysicianTherDEntity.setCptCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[2]))));
			}
			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				urClosurePhysicianTherDEntity.setDespencyCode(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[3]))));
			}		
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				urClosurePhysicianTherDEntity.setCost(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[4]))));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				urClosurePhysicianTherHEntity.setLengthTmntWeek(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[5]))));
			}
			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				urClosurePhysicianTherHEntity.setTotalSavings(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[6]))));
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				urClosurePhysicianTherHEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[7])));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				urClosurePhysicianTherHEntity.setTotalCostTmnt(Double.parseDouble(String.valueOf(TnCompUtil.nullCheck(object[8]))));
			}
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				urClosurePhysicianTherDEntity.setUrClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[9]))));
			}
			
			urClosureDetails.setUrClosurePhysicianTherDEntity(urClosurePhysicianTherDEntity);
			urClosureDetails.setUrClosurePhysicianTherHEntity(urClosurePhysicianTherHEntity);
			urClosureDetails.setUrClosureDiagDEntity(urClosureDiagDEntity);
		}
		return urClosureDetails;
		}
	
	@Override
	public URClosureWorkList getURClosureTreatments(URClosureMain urClosureMain)			throws ApplicationException {
		Session URClosureSession = null;
		StringBuilder sbQuery = queryUtil.getURTreatmentQuery();
		log.info("Closure Query :  " + sbQuery);

		sbQuery = searchCriteria(urClosureMain, sbQuery);

		URClosureSession = getSession();
		URClosureWorkList urClosureDetails = new URClosureWorkList();
		Query query = URClosureSession.createSQLQuery(sbQuery.toString());

		List<Object[]> clmHstObjects = (List<Object[]>) query.list();
		
        URClosureTreatmentEntity urTreatmentEntity = new URClosureTreatmentEntity();
		for (Object[] object : clmHstObjects) {
			
	
			if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
				urTreatmentEntity.setUrClosureId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[0]))));
			}
			if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
				urTreatmentEntity.setOutPatMedsInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[1]))));
			}
			if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
				urTreatmentEntity.setOutPatMedsComment(String.valueOf(TnCompUtil.nullCheck(object[2])));
			}
			if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
				urTreatmentEntity.setOutPatMedsApprovInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[3]))));
			}
			if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
				urTreatmentEntity.setOutPatMedsModComment(String.valueOf(TnCompUtil.nullCheck(object[4])));
			}
			if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
				urTreatmentEntity.setOutPatMedsDenyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[5]))));
			}
			if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
				urTreatmentEntity.setOutPatMedsDenyComment(String.valueOf(TnCompUtil.nullCheck(object[6])));
			}
			if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[7]))));
			}
			if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsComment(String.valueOf(TnCompUtil.nullCheck(object[8])));
			}
			if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsApproveInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[9]))));
			}
			if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsModInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[10]))));
			}
			if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsModComment((String.valueOf(TnCompUtil.nullCheck(object[11]))));
			}
			if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsDenyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[12]))));
			}
			if (TnCompUtil.nullCheck(object[13]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsDenyComment(String.valueOf(TnCompUtil.nullCheck(object[13])));
			}
			if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsApproveInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[14]))));
			}
			if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsModInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[15]))));
			}
			if (TnCompUtil.nullCheck(object[16]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsModComment(String.valueOf(TnCompUtil.nullCheck(object[16])));
			}
			if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsDenyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[17]))));
			}
			if (TnCompUtil.nullCheck(object[18]).trim().length() > 0) {
				urTreatmentEntity.setNonOPMedsDenyComment(String.valueOf(TnCompUtil.nullCheck(object[18])));
			}			
			if (TnCompUtil.nullCheck(object[19]).trim().length() > 0) {
				urTreatmentEntity.setTherapyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[19]))));
			}
			if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
				urTreatmentEntity.setTherapyComment(String.valueOf(TnCompUtil.nullCheck(object[20])));
			}
			if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
				urTreatmentEntity.setTherapyProcId(String.valueOf(TnCompUtil.nullCheck(object[21])));
			}
			if (TnCompUtil.nullCheck(object[22]).trim().length() > 0) {
				urTreatmentEntity.setTherapyApprInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[22]))));
			}
			if (TnCompUtil.nullCheck(object[23]).trim().length() > 0) {
				urTreatmentEntity.setTherapyModInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[23]))));
			}
			if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
				urTreatmentEntity.setTherapyModComment(String.valueOf(TnCompUtil.nullCheck(object[24])));
			}
			if (TnCompUtil.nullCheck(object[25]).trim().length() > 0) {
				urTreatmentEntity.setTherapyDenyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[25]))));
			}
			if (TnCompUtil.nullCheck(object[26]).trim().length() > 0) {
				urTreatmentEntity.setTherapyDenyComment(String.valueOf(TnCompUtil.nullCheck(object[26])));
			}
			if (TnCompUtil.nullCheck(object[27]).trim().length() > 0) {
				urTreatmentEntity.setTherapyProcId(String.valueOf(TnCompUtil.nullCheck(object[27])));
			}
			if (TnCompUtil.nullCheck(object[28]).trim().length() > 0) {
				urTreatmentEntity.setTherapyApprInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[28]))));
			}
			if (TnCompUtil.nullCheck(object[29]).trim().length() > 0) {
				urTreatmentEntity.setTherapyModInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[29]))));
			}
			if (TnCompUtil.nullCheck(object[30]).trim().length() > 0) {
				urTreatmentEntity.setTherapyModComment(String.valueOf(TnCompUtil.nullCheck(object[30])));
			}
			if (TnCompUtil.nullCheck(object[31]).trim().length() > 0) {
				urTreatmentEntity.setTherapyDenyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[31]))));
			}
			if (TnCompUtil.nullCheck(object[32]).trim().length() > 0) {
				urTreatmentEntity.setTherapyDenyComment(String.valueOf(TnCompUtil.nullCheck(object[32])));
			}
			if (TnCompUtil.nullCheck(object[33]).trim().length() > 0) {
				urTreatmentEntity.setPainComment(String.valueOf(TnCompUtil.nullCheck(object[33])));
			}
			if (TnCompUtil.nullCheck(object[34]).trim().length() > 0) {
				urTreatmentEntity.setPainProcId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[34]))));
			}
			if (TnCompUtil.nullCheck(object[35]).trim().length() > 0) {
				urTreatmentEntity.setPainApprvInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[35]))));
			}
			if (TnCompUtil.nullCheck(object[36]).trim().length() > 0) {
				urTreatmentEntity.setPainModInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[36]))));
			}
			if (TnCompUtil.nullCheck(object[37]).trim().length() > 0) {
				urTreatmentEntity.setPainModComment(String.valueOf(TnCompUtil.nullCheck(object[37])));
			}
			if (TnCompUtil.nullCheck(object[38]).trim().length() > 0) {
				urTreatmentEntity.setPainDenyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[38]))));
			}
			if (TnCompUtil.nullCheck(object[39]).trim().length() > 0) {
				urTreatmentEntity.setPainDenyComment(String.valueOf(TnCompUtil.nullCheck(object[39])));
			}
			if (TnCompUtil.nullCheck(object[40]).trim().length() > 0) {
				urTreatmentEntity.setAllProcInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[40]))));
			}
			if (TnCompUtil.nullCheck(object[41]).trim().length() > 0) {
				urTreatmentEntity.setAllComment(String.valueOf(TnCompUtil.nullCheck(object[41])));
			}
			if (TnCompUtil.nullCheck(object[42]).trim().length() > 0) {
				urTreatmentEntity.setAllProcId(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[42]))));
			}
			if (TnCompUtil.nullCheck(object[43]).trim().length() > 0) {
				urTreatmentEntity.setAllApprovInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[43]))));
			}
			if (TnCompUtil.nullCheck(object[44]).trim().length() > 0) {
				urTreatmentEntity.setAllModInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[44]))));
			}
			if (TnCompUtil.nullCheck(object[45]).trim().length() > 0) {
				urTreatmentEntity.setAllModComment(String.valueOf(TnCompUtil.nullCheck(object[45])));
			}
			if (TnCompUtil.nullCheck(object[46]).trim().length() > 0) {
				urTreatmentEntity.setAllDenyInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[46]))));
			}
			if (TnCompUtil.nullCheck(object[47]).trim().length() > 0) {
				urTreatmentEntity.setAllDenyComment(String.valueOf(TnCompUtil.nullCheck(object[47])));
			}
			if (TnCompUtil.nullCheck(object[48]).trim().length() > 0) {
				urTreatmentEntity.setInfoInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[48]))));
			}
			if (TnCompUtil.nullCheck(object[48]).trim().length() > 0) {
				urTreatmentEntity.setRequestSubInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[49]))));
			}
			if (TnCompUtil.nullCheck(object[50]).trim().length() > 0) {
				urTreatmentEntity.setRequestSubDate((Date) object[50]);
			}
			if (TnCompUtil.nullCheck(object[51]).trim().length() > 0) {
				urTreatmentEntity.setRequestRespInd(Long.parseLong(String.valueOf(TnCompUtil.nullCheck(object[51]))));
			}
			if (TnCompUtil.nullCheck(object[52]).trim().length() > 0) {
				urTreatmentEntity.setRequestRespDate((Date) object[53]);
			}
			if (TnCompUtil.nullCheck(object[54]).trim().length() > 0) {
				urTreatmentEntity.setComment(String.valueOf(TnCompUtil.nullCheck(object[54])));
			}
			if (TnCompUtil.nullCheck(object[55]).trim().length() > 0) {
				urTreatmentEntity.setSubmitBy(String.valueOf(TnCompUtil.nullCheck(object[55])));
			}
		}
		return urClosureDetails;
		}
	
	StringBuilder searchCriteria(URClosureMain urClosure, StringBuilder sb) {
		
		 
		String and = " AND ";
		if (urClosure.getClaimantSsn() != null) {
			sb.append(and).append(" TNC_CLT_CLAIMANT.CLMNT_SSN = ").append(urClosure.getClaimantSsn()).append(" ");
			and = " AND ";
		}
		if (urClosure.getStateFileYear() != null) {
			sb.append(and).append(" TNC_CLT_INJURY.ST_FILE_YR = ").append(urClosure.getStateFileYear()).append(" ");
			and = " AND ";
		}

		if (urClosure.getClaimantLastName() != null) {
			sb.append(and).append(" UPPER(TNC_CLT_CLAIMANT.CLMNT_LAST_NME) LIKE '%")
					.append(urClosure.getClaimantLastName().toUpperCase()).append("%' ");
			and = " AND ";
		}
		if (urClosure.getEmprAddId() != null) {
			sb.append(and).append(" TNC_CLT_INJURY.EMPR_ADDR_ID = ").append(urClosure.getEmprAddId())
					.append("  ");
			and = " AND ";
		}
		if (urClosure.getDateOfInjury() != null) {
			sb.append(and).append(" TO_CHAR(TNC_CLT_INJURY.DTE_OF_INJR,'mm-dd-yyyy') = '")
					.append(format.format(urClosure.getDateOfInjury())).append("' ");
			and = " AND ";
		}
		if (urClosure.getClaimTrnNumber() != null) {
			sb.append(and).append(" TNC_CLT_INJURY.CLM_TRAN_NBR =").append(urClosure.getClaimTrnNumber())
					.append(" ");
			and = " AND ";

		}
		if (urClosure.getFein() != null) {
			sb.append(and).append(" TNC_EMT_EMPLOYER.FEIN LIKE '%").append(urClosure.getFein()).append("%' ");
			and = " AND ";

		}

		if (urClosure.getDba() != null) {
			sb.append(" AND ");

			sb.append("(TNC_EMT_EMPLOYER.EMPR_NME='" + urClosure.getDba() + "')");
		}
		
		
		return sb;
	
	}
	
}

