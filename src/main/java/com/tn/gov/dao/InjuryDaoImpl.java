package com.tn.gov.dao;

import java.math.BigDecimal;
import java.math.BigInteger;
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
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.UserUtil;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.entity.EmploymentClassMasterEntity;
import com.tn.gov.entity.FroiClaimantRelativeEntity;
import com.tn.gov.entity.FroiPhysicianHospitalEntity;
import com.tn.gov.entity.InjuryAdditionalDetailEntity;
import com.tn.gov.entity.InjuryEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.TncCltInuryDetailEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.C20ReportModel;
import com.tn.gov.model.FROICarrierAddressModel;
import com.tn.gov.model.FROICarrierModel;
import com.tn.gov.model.FROIClaimHandlerAddressModel;
import com.tn.gov.model.FROIClaimHandlerModel;
import com.tn.gov.model.FroiCarrier;
import com.tn.gov.model.FroiClaimHandler;
import com.tn.gov.model.FroiEmployee;
import com.tn.gov.model.FroiEmployer;
import com.tn.gov.model.FroiInjuryInfo;
import com.tn.gov.model.FroiMain;
import com.tn.gov.model.FroiNolosttimeClaimInfo;
import com.tn.gov.model.FroiSearch;
import com.tn.gov.model.FroiSelfInsured;
import com.tn.gov.model.FroiSelfInsuredEmployer;
import com.tn.gov.model.FroiSelfInsuredEmployerAddress;
import com.tn.gov.model.TncCltInjuryDetail;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

@Repository("injuryDao")
@Transactional
public class InjuryDaoImpl extends CustomHibernateDaoSupport implements InjuryDao {
	private static final Logger log = LogManager.getLogger(InjuryDaoImpl.class);
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	@Autowired
	private MessagesUtil messageUtil;

	@Autowired
	private ClaimantMasterDao claimantMasterDao;
	@Override
	public void updateInjury(InjuryEntity injuryEntity) throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
//		Long clmTransNumber = null;
		try {
			log.info("InjuryDaoImpl::updateInjury => InjuryEntity data=" + injuryEntity.toString());

			newSession = getSession();
			newSession.beginTransaction();

			injuryEntity.setLastDateWorked(newDate);
			injuryEntity.setLastUpdatedDate(newDate);
			injuryEntity.setLastUpdatedBy(UserUtil.getUserId());

			newSession.update(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryEntity::updateInjury => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}

	@Override
	public InjuryEntity createOrUpdateFroiMain(InjuryEntity injuryEntity) throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		Long clmTransNumber = null;
		try {
			log.info("InjuryDaoImpl::createOrUpdateFroiMain => InjuryEntity data=" + injuryEntity.toString());

			newSession = getSession();
			
			
			Query toiQuery = newSession.createSQLQuery(" Select CLMNT_FRST_NME, CLMNT_MID_INIT, " +  
					 " CLMNT_LAST_NME, floor(months_between(sysdate, CLMNT_DOB)/12)  " +  
	 " FROM TNC_CLT_CLAIMANT WHERE CLMNT_SSN =  " +  injuryEntity.getEmployeeSSN() + 
			" order by DTE_CRTE desc  " +  
	" FETCH FIRST 1 ROWS ONLY ");
			List<Object[]> tois = (List<Object[]>) toiQuery.list();
			for (Object[] toi : tois) {
				if (TnCompUtil.nullCheck(toi[0]).trim().length() > 0) {
					injuryEntity.setEmployeeFirstName(TnCompUtil.nullCheck(toi[0]));
				}
				
				if (TnCompUtil.nullCheck(toi[1]).trim().length() > 0) {
					injuryEntity.setEmployeeMiddleInit(TnCompUtil.nullCheck(toi[1]));
				}
				
				if (TnCompUtil.nullCheck(toi[2]).trim().length() > 0) {
					injuryEntity.setEmployeeLastName(TnCompUtil.nullCheck(toi[2]));
				}
				
				if (TnCompUtil.nullCheck(toi[3]).trim().length() > 0) {
					injuryEntity.setEmployeeAge(Integer.parseInt(TnCompUtil.nullCheck(toi[3])));
				}
				
				break;
			}
			
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(injuryEntity.getAction()) && injuryEntity.getClaimTranNumber() == null) {
				// injuryEntity.setCreatedDate(newDate);
				// clmTransNumber = (Long) newSession.save(injuryEntity);
				injuryEntity.setClaimTranNumber(getNewClaimTranNumber());
				injuryEntity.setStateFileNumber(getNewStateFileNumber());
				injuryEntity.setStateFileYear(getNewStateFileYear());
				injuryEntity.setCreatedDate(newDate);
				injuryEntity.setLastUpdatedDate(newDate);
				newSession.save(injuryEntity);
			} else if (injuryEntity.getClaimTranNumber() != null) {

				StringBuilder sb = new StringBuilder();
				sb.append("update TNC_CLT_INJURY set ");
				if (injuryEntity.getStateFileNumber() != null) {
					sb.append(" ST_FILE_NBR =:stateFileNumber ,");
				} else {
					sb.append(" ST_FILE_NBR =null ,");
				}
				if (injuryEntity.getStateFileYear() != null) {
					sb.append(" ST_FILE_YR =:stateFileYear ,");
				} else {
					sb.append(" ST_FILE_YR =null ,");
				}
				if (injuryEntity.getDateofInjury() != null) {
					sb.append(" DTE_OF_INJR =:dateofInjury ,");
				} else {
					sb.append(" DTE_OF_INJR =null ,");
				}
				if (injuryEntity.getEmployeeSSN() != null) {
					sb.append(" EMPL_SSN =:emplSsn ,");
				} else {
					sb.append(" EMPL_SSN =null ,");
				}
				if (injuryEntity.getEdiFlag() != null) {
					sb.append(" EDI_FLG =:ediFlag ,");
				} else {
					sb.append(" EDI_FLG =null ,");
				}
				if (injuryEntity.getClaimSource() != null) {
					sb.append(" CLM_SRCE =:claimSource ,");
				} else {
					sb.append(" CLM_SRCE =null ,");
				}
				if (injuryEntity.getInsuredName() != null) {
					sb.append(" INSD_NME =:insuredName ,");
				} else {
					sb.append(" INSD_NME =null ,");
				}
				if (injuryEntity.getInsurerClaimNumber() != null) {
					sb.append(" INSR_CLM_NBR=:insurerClaimNumber ,");
				} else {
					sb.append(" INSR_CLM_NBR =null ,");
				}
				if (injuryEntity.getCottonGinnerInd() != null) {
					sb.append(" CTTN_GIN_IND=:cttnGinInd ,");
				} else {
					sb.append(" CTTN_GIN_IND =null ,");
				}
				if (injuryEntity.getCoalMineInd() != null) {
					sb.append(" COAL_MNER_IND=:coalMnerInd ,");
				} else {
					sb.append(" COAL_MNER_IND =null ,");
				}
				if (injuryEntity.getLastUpdatedBy() != null) {
					sb.append(" LAST_UPDT_BY=:lastUpdatedBy ,");
				} else {
					sb.append(" LAST_UPDT_BY =null ,");
				}
				sb.append(" DTE_LAST_UPDT=:lastUpdatedDate ");

				sb.append(" where CLM_TRAN_NBR = :claimTransNumber ");

				Query query = newSession.createSQLQuery(sb.toString());
				if (injuryEntity.getStateFileNumber() != null)
					query.setLong("stateFileNumber", injuryEntity.getStateFileNumber());
				if (injuryEntity.getStateFileYear() != null)
					query.setInteger("stateFileYear", injuryEntity.getStateFileYear());
				if (injuryEntity.getStateFileYear() != null)
					query.setDate("dateofInjury", injuryEntity.getDateofInjury());
				if (injuryEntity.getEmployeeSSN() != null)
					query.setLong("emplSsn", injuryEntity.getEmployeeSSN());
				if (injuryEntity.getEdiFlag() != null)
					query.setInteger("ediFlag", injuryEntity.getEdiFlag());
				if (injuryEntity.getClaimSource() != null)
					query.setString("claimSource", injuryEntity.getClaimSource());
				if (injuryEntity.getInsuredName() != null)
					query.setString("insuredName", injuryEntity.getInsuredName());
				if (injuryEntity.getInsurerClaimNumber() != null)
					query.setString("insurerClaimNumber", injuryEntity.getInsurerClaimNumber());
				if (injuryEntity.getCottonGinnerInd() != null)
					query.setInteger("cttnGinInd", injuryEntity.getCottonGinnerInd());
				if (injuryEntity.getCoalMineInd() != null)
					query.setInteger("coalMnerInd", injuryEntity.getCoalMineInd());
				if (injuryEntity.getLastUpdatedBy() != null)
					query.setString("lastUpdatedBy", injuryEntity.getLastUpdatedBy());

				query.setDate("lastUpdatedDate", newDate);
				if (injuryEntity.getClaimTranNumber() != null)
					query.setLong("claimTransNumber", injuryEntity.getClaimTranNumber());

				query.executeUpdate();

				clmTransNumber = injuryEntity.getClaimTranNumber();
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryEntity::createOrUpdateFroiMain => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		injuryEntity = this.getFroi(injuryEntity.getClaimTranNumber());
		return injuryEntity;
	}

	@Override
	public List<FroiMain> getInjuryList(FroiSearch froiSearch) throws ApplicationException {

		List<FroiMain> froiMainList = new ArrayList<FroiMain>();
		Session newSession = null;
		try {
			log.info("ClaimsDaoImpl::getClaimsList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT DISTINCT I.CLM_TRAN_NBR, I.ST_FILE_NBR, I.ST_FILE_YR, I.EMPL_SSN,  "
					+ "I.DTE_OF_INJR, I.EMPL_FRST_NME, I.EMPL_MID_INIT, I.EMPL_LAST_NME, "
					+ "I.CLM_SRCE, I.EDI_FLG, I.INSD_NME, I.INSR_CLM_NBR, " 
					+ "I.CTTN_GIN_IND,I.COAL_MNER_IND, "
					+ " C.CLMNT_FRST_NME, C.CLMNT_MID_INIT, C.CLMNT_LAST_NME,  C.SECURITY_ID, C.CLMNT_DOB "
					+ " FROM TNC_CLT_INJURY I " 
					+ " LEFT OUTER JOIN TNC_CLT_CLAIMANT C on I.CLMNT_ID = C.CLMNT_ID  ");
			
//u5139 by SGF 2/7/22 - removed CT_EMPL_MSTR DOB from call and replaced with TNC_CLT_CLAIMANT DOB
//  + " FROM  TNC_CT_EMPL_MSTR TC, TNC_CLT_INJURY I "

			StringBuilder sbQueryWhere = new StringBuilder();
			if (null != froiSearch.getClaimTransNumber()) {
				sbQueryWhere.append("I.CLM_TRAN_NBR = " + froiSearch.getClaimTransNumber() + " ");
			}
			if (null != froiSearch.getStFileNumber()) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(" I.ST_FILE_NBR = " + froiSearch.getStFileNumber() + " ");
			}
			if (null != froiSearch.getStFileYr()) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(" I.ST_FILE_YR = " + froiSearch.getStFileYr() + " ");
			}
			if (froiSearch.getSsn() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(" I.EMPL_SSN LIKE '%" + froiSearch.getSsn() + "%' ");

			}
			
			if (froiSearch.getSecurityId() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(" C.SECURITY_ID LIKE '%" + froiSearch.getSecurityId() + "%' ");
			}

			if (froiSearch.getEmployeeFirstName() != null && !froiSearch.getEmployeeFirstName().equalsIgnoreCase("null")
					&& froiSearch.getEmployeeFirstName() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere
						.append(" (UPPER(I.EMPL_FRST_NME) LIKE UPPER('%" + froiSearch.getEmployeeFirstName() + "%') ");
				sbQueryWhere.append(" OR UPPER(C.CLMNT_FRST_NME) LIKE UPPER('%"+froiSearch.getEmployeeFirstName()+"%') ) ");
			}

			if (froiSearch.getEmployeeLastName() != null && !froiSearch.getEmployeeLastName().equalsIgnoreCase("null")
					&& froiSearch.getEmployeeLastName() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere
						.append(" (UPPER(I.EMPL_LAST_NME) LIKE UPPER('%" + froiSearch.getEmployeeLastName() + "%') ");
				sbQueryWhere.append(" OR UPPER(C.CLMNT_LAST_NME) LIKE UPPER('%"+froiSearch.getEmployeeLastName()+"%') ) ");
			}

			if (froiSearch.getEmployeeMiddleName() != null
					&& !froiSearch.getEmployeeMiddleName().equalsIgnoreCase("null")
					&& froiSearch.getEmployeeMiddleName() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(
						" (UPPER(I.EMPL_MID_INIT) LIKE UPPER('%" + froiSearch.getEmployeeMiddleName() + "%')) ");

			}

			if (froiSearch.getDtOfInjury() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(
						" TO_CHAR(I.DTE_OF_INJR,'mm-dd-yyyy') = '" + format.format(froiSearch.getDtOfInjury()) + "' ");
			}

//u5139 by SGF 2/7/22 - removed CT_EMPL_MSTR from call above and removed this added condition referencing the table
/*
			if (sbQueryWhere.length() != 0) {
				sbQueryWhere.append(" and ");
			}
			sbQueryWhere.append(
					"  I.EMPL_SSN = TC.SSN ");
*/

			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" WHERE ");
				sbQuery.append(sbQueryWhere);
			}

			froiMainList = new ArrayList<FroiMain>();
			newSession = getSession();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.append(" FETCH FIRST 101 ROWS ONLY ").toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				FroiMain froiMain = new FroiMain();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					froiMain.setClaimTransNumber(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					froiMain.setStFileNumber(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					froiMain.setStFileYr(Integer.parseInt(TnCompUtil.nullCheck(object[2])));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					froiMain.setSsn(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}

				if (null != object[4]) {
					froiMain.setDtOfInjury((Date) object[4]);
				}

				froiMain.setEmployeeFirstName(TnCompUtil.nullCheck(object[5]));
				froiMain.setEmployeeMiddleName(TnCompUtil.nullCheck(object[6]));
				froiMain.setEmployeeLastName(TnCompUtil.nullCheck(object[7]));

				froiMain.setClaimSource(TnCompUtil.nullCheck(object[8]));

				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					froiMain.setEdiFlag(Integer.parseInt(TnCompUtil.nullCheck(object[9])));
				}

				froiMain.setInsuredName(TnCompUtil.nullCheck(object[10]));
				froiMain.setInsurerClaimNumber(TnCompUtil.nullCheck(object[11]));

				if (null != object[12]) {
					froiMain.setCtnGinInd(Integer.parseInt(TnCompUtil.nullCheck(object[12])));
				} else {
					froiMain.setCtnGinInd(0);
				}
				if (null != object[13]) {
					froiMain.setCoalMnerInd(Integer.parseInt(TnCompUtil.nullCheck(object[13])));
				} else {
					froiMain.setCoalMnerInd(0);
				}
				
				froiMain.setClaimantFirstName(TnCompUtil.nullCheck(object[14]));
				froiMain.setClaimantMiddleName(TnCompUtil.nullCheck(object[15]));
				froiMain.setClaimantLastName(TnCompUtil.nullCheck(object[16]));
				froiMain.setSecurityId(TnCompUtil.nullCheck(object[17]));
				if (null != object[18]) {
					froiMain.setDob((Date) object[18]);
				}
				
				froiMainList.add(froiMain);

			}

		} catch (Exception ex) {
			log.error(
					"StatisticalDataFormDaoImpl::getStatisticalDataFormMainList => Unable to fetch statisticalDataFormMain List: "
							+ ex);
			throw new ApplicationException(messageUtil.message("statisticalDataFormMainlist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiMainList;
	}

	/*
	 * @Override public List<InjuryEntity> getInjuryList() throws
	 * ApplicationException { List<InjuryEntity> injuryEntityList = new
	 * ArrayList<InjuryEntity>(); Session newSession = null; try {
	 * log.info("InjuryDaoImpl::getInjuryList  "); newSession = getSession();
	 * injuryEntityList = (List<InjuryEntity>)
	 * newSession.createQuery("from InjuryEntity where claimTranNumber=5") .list();
	 * 
	 * 
	 * } catch (Exception ex) {
	 * log.error("InjuryDaoImpl::getInjuryList => Unable to fetch injury list: " +
	 * ex); throw new
	 * ApplicationException(messageUtil.message("empr.form.fetch.error"), ex); }
	 * finally{ closeSession(newSession); } return injuryEntityList; }
	 */

	@Override
	public InjuryEntity getFroi(Long claimTranNumber) throws ApplicationException {
		InjuryEntity injuryEntity = null;
		Session newSession = null;
		try {
			List<InjuryEntity> injuryEntities = null;
			newSession = getSession();

			injuryEntities = (List<InjuryEntity>) newSession.createCriteria(InjuryEntity.class)
					.add(Restrictions.eq("claimTranNumber", claimTranNumber)).list();

			if (injuryEntities != null && injuryEntities.size() > 0) {
				injuryEntity = injuryEntities.get(0);
			}
		} catch (Exception ex) {
			log.error("::getFroi => Unable to fetch getFroi: " + ex);
			throw new ApplicationException(messageUtil.message("claimNoteLog.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return injuryEntity;
	}

	@Override
	public void createOrUpdateFroiEmployer(FroiEmployer froiEmployer) throws ApplicationException {
		Session newSession = null;

		try {
			log.info("InjuryDaoImpl::createOrUpdateFroiEmployer => FroiEmployer data=" + froiEmployer.toString());

			newSession = getSession();
			newSession.beginTransaction();
			InjuryEntity injuryEntity = (InjuryEntity) newSession.get(InjuryEntity.class,
					froiEmployer.getClaimTransNumber());
			injuryEntity.setEmployerId(froiEmployer.getNameDBA());
			injuryEntity.setEmployerAddressId(froiEmployer.getClmEmprAddrId());
			injuryEntity.setClaimEmployerName(froiEmployer.getClmEmprName());
			this.updateInjury(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryEntity::createOrUpdateFroiMain => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}

	@Override
	public List<FroiSelfInsuredEmployer> getSelfInsuredEmployersByFein(String fein) throws ApplicationException {
		List<FroiSelfInsuredEmployer> froiSelfInsuredEmployerList = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT SELF_INSD_EMPR_ID,  SELF_INSD_EMPR_NME, FEIN,RLT_EMPR_ID   "
					+ " FROM TNC_EMV_SELF_INSURED_EMPLOYER EMPR "

			);
			sbQuery.append(" WHERE ");
			sbQuery.append(" (TRIM(FEIN) LIKE  '%");
			sbQuery.append(fein);
			sbQuery.append("%'  ");
			sbQuery.append(" OR ");
			sbQuery.append("  (UPPER(TRIM(SELF_INSD_EMPR_NME)) LIKE UPPER('%");
			if (fein == null) {
				fein = "";
			}
			sbQuery.append(fein.trim());
			sbQuery.append("%' ))) ");
			froiSelfInsuredEmployerList = new ArrayList<FroiSelfInsuredEmployer>();

			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiSelfInsuredEmployer sourceData = new FroiSelfInsuredEmployer();

				if (null != object[0]) {
					sourceData.setEmprId(Integer.parseInt(nullCheck(object[0])));
				} else {
					sourceData.setEmprId(null);
				}
				sourceData.setEmprName(nullCheck(object[1]));

				sourceData.setFein(nullCheck(object[2]));
				if (null != object[3]) {
					sourceData.setRltEmprId(Integer.parseInt(nullCheck(object[3])));
				} else {
					sourceData.setRltEmprId(null);
				}

				froiSelfInsuredEmployerList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println(
					"Error in  getSelfInsuredEmployersByFein ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		return froiSelfInsuredEmployerList;
	}

	@Override
	public FroiSelfInsuredEmployer getSelfInsuredEmployersByEmpId(Long empId) throws ApplicationException {
		List<FroiSelfInsuredEmployer> froiSelfInsuredEmployerList = null;
		FroiSelfInsuredEmployer froiSelfInsuredEmployer = new FroiSelfInsuredEmployer();
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT SELF_INSD_EMPR_ID,  SELF_INSD_EMPR_NME, FEIN,RLT_EMPR_ID   "
					+ " FROM TNC_EMV_SELF_INSURED_EMPLOYER EMPR "

			);
			sbQuery.append(" WHERE ");

			sbQuery.append(" (TRIM(SELF_INSD_EMPR_ID) =  '");
			sbQuery.append(empId);
			sbQuery.append("' ) ");
			froiSelfInsuredEmployerList = new ArrayList<FroiSelfInsuredEmployer>();

			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiSelfInsuredEmployer sourceData = new FroiSelfInsuredEmployer();

				if (null != object[0]) {
					sourceData.setEmprId(Integer.parseInt(nullCheck(object[0])));
				} else {
					sourceData.setEmprId(null);
				}
				sourceData.setEmprName(nullCheck(object[1]));

				sourceData.setFein(nullCheck(object[2]));
				if (null != object[3]) {
					sourceData.setRltEmprId(Integer.parseInt(nullCheck(object[3])));
				} else {
					sourceData.setRltEmprId(null);
				}

				froiSelfInsuredEmployerList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println(
					"Error in  getSelfInsuredEmployersByFein ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		if (CollectionUtils.isNotEmpty(froiSelfInsuredEmployerList)) {
			froiSelfInsuredEmployer = froiSelfInsuredEmployerList.get(0);
		}
		return froiSelfInsuredEmployer;
	}

	public static String nullCheck(Object param) {
		if (param != null) {
			return param.toString();
		} else {
			return "";
		}
	}

	@Override
	public List<FroiSelfInsuredEmployerAddress> getFroiSelfInsuredAddressesByEmpId(Long empId)
			throws ApplicationException {
		List<FroiSelfInsuredEmployerAddress> froiSelfInsuredEmployerAddressList = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					" SELECT SELF_INSD_EMPR_ID, SELF_INSD_EMPR_ADDR_ID,  STR1, STR2,ST_CDE,  CNTY_CDE, CTY_NME, ZIP1, ZIP2 "
							+ " FROM TNC_EMV_SELF_INSURED_ADDRESS EMPRADDR "

			);
			sbQuery.append(" WHERE ");

			sbQuery.append(" (TRIM(SELF_INSD_EMPR_ID) =  '");
			sbQuery.append(empId);
			sbQuery.append("' ) ");
			froiSelfInsuredEmployerAddressList = new ArrayList<FroiSelfInsuredEmployerAddress>();

			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiSelfInsuredEmployerAddress sourceData = new FroiSelfInsuredEmployerAddress();

				if (null != object[0]) {
					sourceData.setEmprId(Long.parseLong(nullCheck(object[0])));
				} else {
					sourceData.setEmprId(null);
				}
				if (null != object[1]) {
					sourceData.setEmprAddrId(Long.parseLong(nullCheck(object[1])));
				} else {
					sourceData.setEmprAddrId(null);
				}

				sourceData.setEmprAddrStr1(nullCheck(object[2]));
				sourceData.setEmprAddrStr2(nullCheck(object[3]));
				sourceData.setEmprAddrState(nullCheck(object[4]));
				if (null != object[5]) {
					sourceData.setEmprAddrCounty(Long.parseLong(nullCheck(object[5])));
				} else {
					sourceData.setEmprAddrCounty(null);
				}
				sourceData.setEmprAddrCity(nullCheck(object[6]));

				if (null != object[7]) {
					sourceData.setEmprAddrZip1(Integer.parseInt(nullCheck(object[7])));
				} else {
					sourceData.setEmprAddrZip1(null);
				}

				if (null != object[8]) {
					sourceData.setEmprAddrZip2(Integer.parseInt(nullCheck(object[8])));
				} else {
					sourceData.setEmprAddrZip2(null);
				}

				froiSelfInsuredEmployerAddressList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println(
					"Error in  getFroiSelfInsuredAddresses ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		return froiSelfInsuredEmployerAddressList;
	}

	@Override
	public FroiSelfInsuredEmployerAddress getFroiSelfInsuredAddressesByAddrId(Long addrId) throws ApplicationException {
		FroiSelfInsuredEmployerAddress selectedAddress = new FroiSelfInsuredEmployerAddress();
		List<FroiSelfInsuredEmployerAddress> froiSelfInsuredEmployerAddressList = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					" SELECT SELF_INSD_EMPR_ID, SELF_INSD_EMPR_ADDR_ID,  STR1, STR2,ST_CDE,  CNTY_CDE, CTY_NME, ZIP1, ZIP2 "
							+ " FROM TNC_EMV_SELF_INSURED_ADDRESS EMPRADDR "

			);
			sbQuery.append(" WHERE ");

			sbQuery.append(" (TRIM(SELF_INSD_EMPR_ADDR_ID) =  '");
			sbQuery.append(addrId);
			sbQuery.append("' ) ");
			froiSelfInsuredEmployerAddressList = new ArrayList<FroiSelfInsuredEmployerAddress>();

			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiSelfInsuredEmployerAddress sourceData = new FroiSelfInsuredEmployerAddress();

				if (null != object[0]) {
					sourceData.setEmprId(Long.parseLong(nullCheck(object[0])));
				} else {
					sourceData.setEmprId(null);
				}
				if (null != object[1]) {
					sourceData.setEmprAddrId(Long.parseLong(nullCheck(object[1])));
				} else {
					sourceData.setEmprAddrId(null);
				}

				sourceData.setEmprAddrStr1(nullCheck(object[2]));
				sourceData.setEmprAddrStr2(nullCheck(object[3]));
				sourceData.setEmprAddrState(nullCheck(object[4]));
				if (null != object[5]) {
					sourceData.setEmprAddrCounty(Long.parseLong(nullCheck(object[5])));
				} else {
					sourceData.setEmprAddrCounty(null);
				}
				sourceData.setEmprAddrCity(nullCheck(object[6]));

				if (null != object[7]) {
					sourceData.setEmprAddrZip1(Integer.parseInt(nullCheck(object[7])));
				} else {
					sourceData.setEmprAddrZip1(null);
				}

				if (null != object[8]) {
					sourceData.setEmprAddrZip2(Integer.parseInt(nullCheck(object[8])));
				} else {
					sourceData.setEmprAddrZip2(null);
				}

				froiSelfInsuredEmployerAddressList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println(
					"Error in  getFroiSelfInsuredAddresses ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		if (CollectionUtils.isNotEmpty(froiSelfInsuredEmployerAddressList)) {
			selectedAddress = froiSelfInsuredEmployerAddressList.get(0);
		}
		return selectedAddress;
	}

	@Override
	public void createOrUpdateFroiInsured(FroiSelfInsured froiSelfInsured) throws ApplicationException {

		Session newSession = null;

		try {
			log.info("InjuryDaoImpl::createOrUpdateFroiInsured => FroiSelfInsured data=" + froiSelfInsured.toString());

			newSession = getSession();
			newSession.beginTransaction();
			InjuryEntity injuryEntity = (InjuryEntity) newSession.get(InjuryEntity.class,
					froiSelfInsured.getClmTranNbr());
			injuryEntity.setSelfInsuredEmployerId(froiSelfInsured.getSelfInsdEmprId());
			injuryEntity.setSelfInsuredEmployerAddressId(froiSelfInsured.getSelfInsdEmprAddrId());
			/*
			 * if(null != froiSelfInsured.getSelfInsdEmprId()){
			 * injuryEntity.setSelfInsuredInd("Y"); }else{
			 * injuryEntity.setSelfInsuredInd("N"); }
			 */
			injuryEntity.setSelfInsuredInd(froiSelfInsured.getSelfInsdInd());

			this.updateInjury(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryEntity::createOrUpdateFroiInsured => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}

	@Override
	public void createOrUpdateFroiNolosttimeClaimInfo(FroiNolosttimeClaimInfo froiNolosttimeClaimInfo)
			throws ApplicationException {

		Session newSession = null;

		try {
			log.info("InjuryDaoImpl::createOrUpdateFroiNolosttimeClaimInfo => froiNolosttimeClaimInfo data="
					+ froiNolosttimeClaimInfo.toString());

			newSession = getSession();
			newSession.beginTransaction();
			InjuryEntity injuryEntity = (InjuryEntity) newSession.get(InjuryEntity.class,
					froiNolosttimeClaimInfo.getClaimTransNumber());
			injuryEntity.setTotalMedicalExpensePD(froiNolosttimeClaimInfo.getTotalMedicalExpensesPaid());
			injuryEntity.setNumberOfDayLost(froiNolosttimeClaimInfo.getNumberOfDayLost());

			this.updateInjury(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryEntity::createOrUpdateFroiNolosttimeClaimInfo => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}

	@Override
	public FroiClaimantRelativeEntity getFroiRelative(Long relativeId) throws ApplicationException {

		FroiClaimantRelativeEntity froiClaimantRelativeEntity = null;
		Session newSession = null;
		try {
			List<FroiClaimantRelativeEntity> froiRelativesEntities = null;
			newSession = getSession();

			froiRelativesEntities = (List<FroiClaimantRelativeEntity>) newSession
					.createCriteria(FroiClaimantRelativeEntity.class)
					.add(Restrictions.eq("claimantRelativeId", relativeId)).list();

			if (froiRelativesEntities != null && froiRelativesEntities.size() > 0) {
				froiClaimantRelativeEntity = froiRelativesEntities.get(0);
			}
		} catch (Exception ex) {
			log.error("::getFroi => Unable to fetch getFroiRelative: " + ex);
			throw new ApplicationException(messageUtil.message("claimNoteLog.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiClaimantRelativeEntity;
	}

	public Long getNewSequenceId(String sequenceName) throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		StringBuilder sbQuery = new StringBuilder();
		sbQuery.append("SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD(" + sequenceName
				+ ".NEXTVAL, 6, '0') )  FROM DUAL");
		try {
			newSession = getSession();
			log.info("StatisticalDataFormDaoImpl::getNewSequenceId ");
			claimTranQuery = newSession.createSQLQuery(sbQuery.toString());
			Object claimTranObj = claimTranQuery.uniqueResult();
			claimTranNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewSequenceId => Unable to get new sequence Id: " + ex);
			throw new ApplicationException(messageUtil.message("seqId.gen.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return claimTranNumber;
	}

	@Override
	public FroiClaimantRelativeEntity createOrUpdateFroiRelative(FroiClaimantRelativeEntity froiClaimantRelativeEntity)
			throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		Long claimantRelativeId = null;
		try {
			log.info("InjuryDaoImpl::createOrUpdateFroiRelative => FroiClaimantRelativeEntity data="
					+ froiClaimantRelativeEntity.toString());

			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(froiClaimantRelativeEntity.getAction())
					&& froiClaimantRelativeEntity.getClaimantRelativeId() == null) {

				froiClaimantRelativeEntity.setClaimantRelativeId(getNewSequenceId("TNC_CLT_CLMNT_RNT_DTL_SEQ"));

				froiClaimantRelativeEntity.setCreatedDate(newDate);

				claimantRelativeId = (Long) newSession.save(froiClaimantRelativeEntity);

			} else if (froiClaimantRelativeEntity.getClaimantRelativeId() != null) {

				newSession.update(froiClaimantRelativeEntity);
				claimantRelativeId = froiClaimantRelativeEntity.getClaimantRelativeId();

			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryEntity::createOrUpdateFroiMain => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		froiClaimantRelativeEntity = this.getFroiRelative(claimantRelativeId);
		return froiClaimantRelativeEntity;
	}

	@Override
	public List<FroiClaimantRelativeEntity> getFROIRelativeList(Long claimTranNumber) throws ApplicationException {
		List<FroiClaimantRelativeEntity> froiRelativesEntities = null;
		Session newSession = null;
		try {

			newSession = getSession();

			froiRelativesEntities = (List<FroiClaimantRelativeEntity>) newSession
					.createCriteria(FroiClaimantRelativeEntity.class)
					.add(Restrictions.eq("claimtransNumber", claimTranNumber)).list();

		} catch (Exception ex) {
			log.error("::getFroi => Unable to fetch getFroiRelative: " + ex);
			throw new ApplicationException(messageUtil.message("claimNoteLog.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		if (null == froiRelativesEntities) {
			froiRelativesEntities = new ArrayList<FroiClaimantRelativeEntity>();
		}
		return froiRelativesEntities;
	}

	@Override
	public FroiPhysicianHospitalEntity getFroiPhysicianHospitalEntity(Long claimTranNumber)
			throws ApplicationException {
		FroiPhysicianHospitalEntity froiPhysicianHospitalEntity = null;
		Session newSession = null;
		try {
			List<FroiPhysicianHospitalEntity> froiPhysicianHospitalEntities = null;
			newSession = getSession();

			froiPhysicianHospitalEntities = (List<FroiPhysicianHospitalEntity>) newSession
					.createCriteria(FroiPhysicianHospitalEntity.class)
					.add(Restrictions.eq("claimtransNumber", claimTranNumber)).list();

			if (froiPhysicianHospitalEntities != null && froiPhysicianHospitalEntities.size() > 0) {
				froiPhysicianHospitalEntity = froiPhysicianHospitalEntities.get(0);
			}
		} catch (Exception ex) {
			log.error("::getFroi => Unable to fetch getFroi: " + ex);
			throw new ApplicationException(messageUtil.message("claimNoteLog.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiPhysicianHospitalEntity;
	}

	@Override
	public FroiPhysicianHospitalEntity createOrUpdateFroiPhysician(
			FroiPhysicianHospitalEntity froiPhysicianHospitalEntity) throws ApplicationException {
		Session newSession = null;
		Long claimTransNumber = froiPhysicianHospitalEntity.getClaimtransNumber();
		try {

			newSession = getSession();
			newSession.beginTransaction();
			Date newDate = new Date();
			FroiPhysicianHospitalEntity froiPhysicianHospitalEntitytemp = (FroiPhysicianHospitalEntity) newSession
					.get(FroiPhysicianHospitalEntity.class, froiPhysicianHospitalEntity.getClaimtransNumber());
			if (null != froiPhysicianHospitalEntitytemp) {

				froiPhysicianHospitalEntitytemp.setPhysicianId(froiPhysicianHospitalEntity.getPhysicianId());
				froiPhysicianHospitalEntitytemp.setLastUpdatedDate(newDate);
				newSession.update(froiPhysicianHospitalEntitytemp);

			} else {
				froiPhysicianHospitalEntitytemp = new FroiPhysicianHospitalEntity();
				froiPhysicianHospitalEntitytemp.setClaimtransNumber(froiPhysicianHospitalEntity.getClaimtransNumber());
				froiPhysicianHospitalEntitytemp.setPhysicianId(froiPhysicianHospitalEntity.getPhysicianId());
				froiPhysicianHospitalEntitytemp.setCreatedDate(newDate);
				newSession.save(froiPhysicianHospitalEntitytemp);
			}

			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"FroiPhysicianHospitalEntity::createOrUpdateFroiPhysician => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		try {

			newSession = getSession();
			newSession.beginTransaction();
			froiPhysicianHospitalEntity = (FroiPhysicianHospitalEntity) newSession
					.get(FroiPhysicianHospitalEntity.class, froiPhysicianHospitalEntity.getClaimtransNumber());
		} catch (Exception ex) {
			log.error(
					"FroiPhysicianHospitalEntity::createOrUpdateFroiPhysician => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiPhysicianHospitalEntity;
	}

	@Override
	public FroiPhysicianHospitalEntity createOrUpdateFroiHospital(
			FroiPhysicianHospitalEntity froiPhysicianHospitalEntity) throws ApplicationException {
		Session newSession = null;
		Long claimTransNumber = froiPhysicianHospitalEntity.getClaimtransNumber();
		try {

			newSession = getSession();
			newSession.beginTransaction();
			Date newDate = new Date();
			FroiPhysicianHospitalEntity froiPhysicianHospitalEntitytemp = (FroiPhysicianHospitalEntity) newSession
					.get(FroiPhysicianHospitalEntity.class, froiPhysicianHospitalEntity.getClaimtransNumber());
			if (null != froiPhysicianHospitalEntitytemp) {

				froiPhysicianHospitalEntitytemp.setHospitalId(froiPhysicianHospitalEntity.getHospitalId());
				froiPhysicianHospitalEntitytemp.setLastUpdatedDate(newDate);
				newSession.update(froiPhysicianHospitalEntitytemp);

			} else {
				froiPhysicianHospitalEntitytemp = new FroiPhysicianHospitalEntity();
				froiPhysicianHospitalEntitytemp.setClaimtransNumber(froiPhysicianHospitalEntity.getClaimtransNumber());
				froiPhysicianHospitalEntitytemp.setHospitalId(froiPhysicianHospitalEntity.getHospitalId());
				froiPhysicianHospitalEntitytemp.setCreatedDate(newDate);
				newSession.save(froiPhysicianHospitalEntitytemp);
			}

			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error(
					"FroiPhysicianHospitalEntity::createOrUpdateFroiPhysician => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		try {

			newSession = getSession();
			newSession.beginTransaction();
			froiPhysicianHospitalEntity = (FroiPhysicianHospitalEntity) newSession
					.get(FroiPhysicianHospitalEntity.class, froiPhysicianHospitalEntity.getClaimtransNumber());
		} catch (Exception ex) {
			log.error(
					"FroiPhysicianHospitalEntity::createOrUpdateFroiPhysician => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiPhysicianHospitalEntity;
	}

	@Override
	public FroiEmployee createOrUpdateFroiEmployee(FroiEmployee froiEmployee) throws ApplicationException {

		try {
			createorupdateFroiClaimant(froiEmployee);

			updateFroiEmployee(froiEmployee);

			createorupdateInjuryAdditionalDetail(froiEmployee);
		} catch (Exception ex) {
			log.error("InjuryDaoImpl::createOrUpdateFroiEmployee => Unable to create/Update froiEmployee : " + ex);
			froiEmployee.setError(ex.getMessage());
			throw new ApplicationException(messageUtil.message("froiEmployee.error"), ex);
		}

		return froiEmployee;
	}

	private void createorupdateFroiClaimant(FroiEmployee froiEmployee) throws ApplicationException {
		ClaimantMasterEntity claimantMasterEntity = null;
		Session newSession = null;
		Date newDate = new Date();
		try {
			newSession = getSession();
			newSession.beginTransaction();
			if (null != froiEmployee.getClaimantId() && froiEmployee.getClaimantId() != 0) {
				claimantMasterEntity = claimantMasterDao.getClaimantMasterById(froiEmployee.getClaimantId());
				if (null != claimantMasterEntity) {
					claimantMasterEntity.setClaimantId(froiEmployee.getClaimantId());
					claimantMasterEntity.setClaimantAddress1(froiEmployee.getMailingAddress1());
					claimantMasterEntity.setClaimantAddress2(froiEmployee.getMailingAddress2());
					claimantMasterEntity.setClaimantCity(froiEmployee.getCity());
					claimantMasterEntity.setClaimantStateCode(froiEmployee.getStateCode());
					claimantMasterEntity.setClaimantZip1(froiEmployee.getZip());
					claimantMasterEntity.setClaimantZip2(froiEmployee.getZip4());
					claimantMasterEntity.setClaimantCounty(froiEmployee.getCountyCode());
					if(froiEmployee.getPhoneNumber() != null){
						claimantMasterEntity.setClaimantPhone(String.valueOf(froiEmployee.getPhoneNumber()));
					}
					claimantMasterEntity.setClaimantFirstName(froiEmployee.getEmpPresentFirstName());
					claimantMasterEntity.setClaimantMiddleInitial(froiEmployee.getEmpPresentMiddleInit());
					claimantMasterEntity.setClaimantLastName(froiEmployee.getEmpPresentLastName());
					claimantMasterEntity.setClaimantGender(froiEmployee.getGender());
					claimantMasterEntity.setClaimantDob(froiEmployee.getDateOfBirth());
					claimantMasterEntity.setClaimantSsn(Long.parseLong(froiEmployee.getEmpSsn()));
					claimantMasterEntity.setLastUpdatedDate(newDate);
					newSession.update(claimantMasterEntity);
					newSession.getTransaction().commit();
				} else {
					claimantMasterEntity = new ClaimantMasterEntity();
					claimantMasterEntity.setClaimantAddress1(froiEmployee.getMailingAddress1());
					claimantMasterEntity.setClaimantAddress2(froiEmployee.getMailingAddress2());
					claimantMasterEntity.setClaimantCity(froiEmployee.getCity());
					claimantMasterEntity.setClaimantStateCode(froiEmployee.getStateCode());
					claimantMasterEntity.setClaimantZip1(froiEmployee.getZip());
					claimantMasterEntity.setClaimantZip2(froiEmployee.getZip4());
					claimantMasterEntity.setClaimantCounty(froiEmployee.getCountyCode());
					if(froiEmployee.getPhoneNumber() != null){
						claimantMasterEntity.setClaimantPhone(froiEmployee.getPhoneNumber().toString());
					}
					claimantMasterEntity.setClaimantFirstName((froiEmployee.getEmpPresentFirstName() != null
							&& froiEmployee.getEmpPresentFirstName() != "") ? froiEmployee.getEmpPresentFirstName()
									: froiEmployee.getEmpTOIFirstName());
					claimantMasterEntity.setClaimantMiddleInitial((froiEmployee.getEmpPresentMiddleInit() != null
							&& froiEmployee.getEmpPresentMiddleInit() != "") ? froiEmployee.getEmpPresentMiddleInit()
									: froiEmployee.getEmpTOIMiddleInit());
					claimantMasterEntity.setClaimantLastName(
							(froiEmployee.getEmpPresentLastName() != null && froiEmployee.getEmpPresentLastName() != "")
									? froiEmployee.getEmpPresentLastName()
									: froiEmployee.getEmpTOILastName());
					claimantMasterEntity.setClaimantGender(froiEmployee.getGender());
					claimantMasterEntity.setClaimantSsn(Long.parseLong(froiEmployee.getEmpSsn()));
					claimantMasterEntity.setClaimantDob(froiEmployee.getDateOfBirth());
//					 longClmntId = Long.valueOf(newSession.createSQLQuery(
//							" Select concat(to_char(sysdate,'yyyy'), lpad(TNC_CLT_CLMNT_SEQ.NextVal,6,0)) From Dual ")
//							.uniqueResult().toString());
//					claimantMasterEntity.setClaimantId(longClmntId);
					insertClaimantMaster(newSession, claimantMasterEntity);
					newSession.getTransaction().commit();
				}
			} else {
				claimantMasterEntity = new ClaimantMasterEntity();
				claimantMasterEntity.setClaimantAddress1(froiEmployee.getMailingAddress1());
				claimantMasterEntity.setClaimantAddress2(froiEmployee.getMailingAddress2());
				claimantMasterEntity.setClaimantCity(froiEmployee.getCity());
				claimantMasterEntity.setClaimantStateCode(froiEmployee.getStateCode());
				claimantMasterEntity.setClaimantZip1(froiEmployee.getZip());
				claimantMasterEntity.setClaimantZip2(froiEmployee.getZip4());
				claimantMasterEntity.setClaimantSsn(Long.parseLong(froiEmployee.getEmpSsn()));
				claimantMasterEntity.setClaimantCounty(froiEmployee.getCountyCode());
				if(froiEmployee.getPhoneNumber() != null){
					claimantMasterEntity.setClaimantPhone(String.valueOf(froiEmployee.getPhoneNumber()));
				}
				claimantMasterEntity.setClaimantFirstName(
						(froiEmployee.getEmpPresentFirstName() != null && froiEmployee.getEmpPresentFirstName() != "")
								? froiEmployee.getEmpPresentFirstName()
								: froiEmployee.getEmpTOIFirstName());
				claimantMasterEntity.setClaimantMiddleInitial(
						(froiEmployee.getEmpPresentMiddleInit() != null && froiEmployee.getEmpPresentMiddleInit() != "")
								? froiEmployee.getEmpPresentMiddleInit()
								: froiEmployee.getEmpTOIMiddleInit());
				claimantMasterEntity.setClaimantLastName(
						(froiEmployee.getEmpPresentLastName() != null && froiEmployee.getEmpPresentLastName() != "")
								? froiEmployee.getEmpPresentLastName()
								: froiEmployee.getEmpTOILastName());
				claimantMasterEntity.setClaimantGender(froiEmployee.getGender());
				claimantMasterEntity.setClaimantDob(froiEmployee.getDateOfBirth());
//				 longClmntId = Long.valueOf(newSession.createSQLQuery(
//						" Select concat(to_char(sysdate,'yyyy'), lpad(TNC_CLT_CLMNT_SEQ.NextVal,6,0)) From Dual ")
//						.uniqueResult().toString());
//				claimantMasterEntity.setClaimantId(longClmntId);
				insertClaimantMaster(newSession, claimantMasterEntity);
				newSession.getTransaction().commit();
				
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			log.error("InjuryEntity::createorupdateFroiClaimant => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
	}
	
	private final String SQL_INSERT_CLAIMANT_MSTR = " INSERT INTO TNC_CLT_CLAIMANT "
			+ " ( CLMNT_FRST_NME, CLMNT_MID_INIT, CLMNT_LAST_NME, CLMNT_SSN, " + 
			" CLMNT_DOB, CLMNT_PHNE, CLMNT_GNDR, CLMNT_ADDR1, CLMNT_ADDR2, " + 
			" CLMNT_CTY, CLMNT_ST_CDE, CLMNT_ZIP1, CLMNT_ZIP2, CLMNT_OUT_CNTRY, " + 
			" CLMNT_CNTY, CLOS_DTE, USERID, DTE_CRTE, LAST_UPDT_BY, DTE_LAST_UPDT, VLDT, " + 
			" SECURITY_ID, CLMNT_LST_NME_SUFF, EMPL_ID_TYP_QUAL ) "
			+ " values ( "
			+ " :CLMNT_FRST_NME, :CLMNT_MID_INIT, :CLMNT_LAST_NME, :CLMNT_SSN, " + 
			" :CLMNT_DOB, :CLMNT_PHNE, :CLMNT_GNDR, :CLMNT_ADDR1, :CLMNT_ADDR2, " + 
			" :CLMNT_CTY, :CLMNT_ST_CDE, :CLMNT_ZIP1, :CLMNT_ZIP2, :CLMNT_OUT_CNTRY, " + 
			" :CLMNT_CNTY, :CLOS_DTE, :USERID, :DTE_CRTE, :LAST_UPDT_BY, :DTE_LAST_UPDT, :VLDT, " + 
			" :SECURITY_ID, :CLMNT_LST_NME_SUFF, :EMPL_ID_TYP_QUAL "
			+ " )";
	private void insertClaimantMaster(Session newSession, ClaimantMasterEntity claimantMasterEntity) {
		Query query = newSession.createSQLQuery(SQL_INSERT_CLAIMANT_MSTR);
		
		query.setString("CLMNT_FRST_NME", claimantMasterEntity.getClaimantFirstName());
		query.setString("CLMNT_MID_INIT", claimantMasterEntity.getClaimantMiddleInitial());
		query.setString("CLMNT_LAST_NME", claimantMasterEntity.getClaimantLastName());
		query.setLong("CLMNT_SSN", claimantMasterEntity.getClaimantSsn());
		query.setDate("CLMNT_DOB", claimantMasterEntity.getClaimantDob());
		query.setString("CLMNT_PHNE", claimantMasterEntity.getClaimantPhone());
		query.setBigInteger("CLMNT_GNDR", getInt(claimantMasterEntity.getClaimantGender()));
		query.setString("CLMNT_ADDR1", claimantMasterEntity.getClaimantAddress1());
		query.setString("CLMNT_ADDR2", claimantMasterEntity.getClaimantAddress2());
		query.setString("CLMNT_CTY", claimantMasterEntity.getClaimantCity());
		query.setString("CLMNT_ST_CDE", claimantMasterEntity.getClaimantStateCode());
		query.setBigInteger("CLMNT_ZIP1", getInt(claimantMasterEntity.getClaimantZip1()));
		query.setBigInteger("CLMNT_ZIP2", getInt(claimantMasterEntity.getClaimantZip2()));
		query.setString("CLMNT_OUT_CNTRY", claimantMasterEntity.getClaimantOutOfCountry());
		query.setBigInteger("CLMNT_CNTY", getInt(claimantMasterEntity.getClaimantCounty()));
		query.setDate("CLOS_DTE", claimantMasterEntity.getCloseDate());
		query.setString("USERID", claimantMasterEntity.getUserId());
		query.setDate("DTE_CRTE", claimantMasterEntity.getCreatedDate());
		query.setString("LAST_UPDT_BY", claimantMasterEntity.getLastUpdatedBy());
		query.setDate("DTE_LAST_UPDT", claimantMasterEntity.getLastUpdatedDate());
		query.setBigInteger("VLDT", getInt(claimantMasterEntity.getValidated()));
		query.setString("SECURITY_ID", claimantMasterEntity.getSecurityId());
		query.setString("CLMNT_LST_NME_SUFF", claimantMasterEntity.getClaimantLastNameSuff());
		query.setString("EMPL_ID_TYP_QUAL", claimantMasterEntity.getEmplIdTypeQual());
		
		query.executeUpdate();
	}
	
	private BigInteger getInt(Integer val) {
		if(val == null) {
			return null;
		}
		return BigInteger.valueOf(val);
	}
	
	private Long getClaimantIdById(Long longClmntId) throws ApplicationException {
		

		List<ClaimantMasterEntity> injuryAdditionalDetailEntityList = new ArrayList<ClaimantMasterEntity>();
		ClaimantMasterEntity injuryAdditionalDetailEntity = null;
		Session newSession = null;
		try {
			newSession = getSession();

			injuryAdditionalDetailEntityList = (List<ClaimantMasterEntity>) newSession
					.createCriteria(ClaimantMasterEntity.class)
					.add(Restrictions.eq("claimTranNumber", longClmntId)).list();

			if (injuryAdditionalDetailEntityList != null && injuryAdditionalDetailEntityList.size() > 0) {
				injuryAdditionalDetailEntity = injuryAdditionalDetailEntityList.get(0);
			}

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getInjuryAdditionalDetailById => Unable to fetch InjuryAdditionalDetailEntity: "
					+ ex);
			throw new ApplicationException(messageUtil.message("claimant.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return injuryAdditionalDetailEntity.getClaimantId();
	
	
	}

	private void updateFroiEmployee(FroiEmployee froiEmployee) throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		try {

			newSession = getSession();
			newSession.beginTransaction();
			InjuryEntity injuryEntity = getFroi(froiEmployee.getClaimTransNumber());
			injuryEntity.setEmployeeFirstName(froiEmployee.getEmpTOIFirstName());
			injuryEntity.setEmployeeMiddleInit(froiEmployee.getEmpTOIMiddleInit());
			injuryEntity.setEmployeeLastName(froiEmployee.getEmpTOILastName());
			injuryEntity.setEmployeeAge(froiEmployee.getAge());
			injuryEntity.setEmployeemaritalStatus(froiEmployee.getMaritalStatus());
			injuryEntity.setEmployeeJobTitle(froiEmployee.getOccupation());
			injuryEntity.setEmployeeDepartment(froiEmployee.getDepartment());
			injuryEntity.setLastUpdatedDate(newDate);
			newSession.update(injuryEntity);

			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryEntity::updateFroiEmployee => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
	}

	private void createorupdateInjuryAdditionalDetail(FroiEmployee froiEmployee) throws ApplicationException {
		Session newSession = null;
		try {
			newSession = getSession();
			Date newDate = new Date();
			newSession.beginTransaction();
			InjuryAdditionalDetailEntity injuryAdditionalDetailEntity = null;
			if (null != froiEmployee.getClaimTransNumber() && froiEmployee.getClaimTransNumber() != 0) {
				injuryAdditionalDetailEntity = getInjuryAdditionalDetailById(froiEmployee.getClaimTransNumber());
				if (null != injuryAdditionalDetailEntity) {
					injuryAdditionalDetailEntity.setHireDate(froiEmployee.getDateOfHire());
					injuryAdditionalDetailEntity.setEmploymentStatusCode(froiEmployee.getEmploymentStatusCode());
					injuryAdditionalDetailEntity.setEmploymentClassCode(froiEmployee.getEmploymentClassCode());
					injuryAdditionalDetailEntity.setDateLastUpdated(newDate);
					newSession.update(injuryAdditionalDetailEntity);

					newSession.getTransaction().commit();
				} else {
					injuryAdditionalDetailEntity = new InjuryAdditionalDetailEntity();
					injuryAdditionalDetailEntity.setClaimTranNumber(froiEmployee.getClaimTransNumber());
					injuryAdditionalDetailEntity.setHireDate(froiEmployee.getDateOfHire());
					injuryAdditionalDetailEntity.setEmploymentStatusCode(froiEmployee.getEmploymentStatusCode());
					injuryAdditionalDetailEntity.setEmploymentClassCode(froiEmployee.getEmploymentClassCode());
					injuryAdditionalDetailEntity.setDateCreated(newDate);
					newSession.save(injuryAdditionalDetailEntity);
					newSession.getTransaction().commit();
				}
			} else {
				injuryAdditionalDetailEntity = new InjuryAdditionalDetailEntity();
				injuryAdditionalDetailEntity.setClaimTranNumber(froiEmployee.getClaimTransNumber());
				injuryAdditionalDetailEntity.setHireDate(froiEmployee.getDateOfHire());
				injuryAdditionalDetailEntity.setEmploymentStatusCode(froiEmployee.getEmploymentStatusCode());
				injuryAdditionalDetailEntity.setEmploymentClassCode(froiEmployee.getEmploymentClassCode());
				injuryAdditionalDetailEntity.setDateCreated(newDate);
				newSession.save(injuryAdditionalDetailEntity);
				newSession.getTransaction().commit();
			}
		} catch (Exception ex) {
			log.error("InjuryEntity::createorupdateInjuryAdditionalDetail => Unable to create/update form : " + ex);
			throw new ApplicationException(messageUtil.message("form.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
	}

	@Override
	public InjuryAdditionalDetailEntity getInjuryAdditionalDetailById(Long claimTransNumber)
			throws ApplicationException {
		List<InjuryAdditionalDetailEntity> injuryAdditionalDetailEntityList = new ArrayList<InjuryAdditionalDetailEntity>();
		InjuryAdditionalDetailEntity injuryAdditionalDetailEntity = null;
		Session newSession = null;
		try {
			newSession = getSession();

			injuryAdditionalDetailEntityList = (List<InjuryAdditionalDetailEntity>) newSession
					.createCriteria(InjuryAdditionalDetailEntity.class)
					.add(Restrictions.eq("claimTranNumber", claimTransNumber)).list();

			if (injuryAdditionalDetailEntityList != null && injuryAdditionalDetailEntityList.size() > 0) {
				injuryAdditionalDetailEntity = injuryAdditionalDetailEntityList.get(0);
			}

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getInjuryAdditionalDetailById => Unable to fetch InjuryAdditionalDetailEntity: "
					+ ex);
			throw new ApplicationException(messageUtil.message("claimant.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return injuryAdditionalDetailEntity;
	}

	@Override
	public FroiEmployee getFroiEmployee(Long claimTranNbr) throws ApplicationException {
		List<FroiEmployee> froiEmployeeList = new ArrayList<FroiEmployee>();
		FroiEmployee froiEmployee = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					" SELECT UNIQUE INJURY.CLM_TRAN_NBR, INJURY.CLMNT_ID,  INJURY.EMPL_FRST_NME, INJURY.EMPL_MID_INIT,   "
							+ " INJURY.EMPL_LAST_NME, INJURY.EMPL_AGE, INJURY.EMPL_MRTL_STA, INJURY.EMPL_JOB_TTL,   "
							+ " INJURY.EMPL_DEPT, INJURY.EMPL_SSN, EMPL.CLMNT_ADDR1, EMPL.CLMNT_ADDR2,   "
							+ " EMPL.CLMNT_CTY,  EMPL.CLMNT_ST_CDE,  EMPL.CLMNT_ZIP1,EMPL.CLMNT_ZIP2,   "
							+ " EMPL.CLMNT_CNTY, EMPL.CLMNT_PHNE, EMPL.CLMNT_FRST_NME, EMPL.CLMNT_MID_INIT,   "
							+ " EMPL.CLMNT_LAST_NME, EMPL.CLMNT_GNDR,EMPL.CLMNT_DOB,INADDL.HIRE_DTE,        "
							+ " INADDL.EMPLM_STA_CDE, INADDL.EMPLMT_CLS_CDE, EMPL.clmnt_id AS EMPL_CLMNT_ID "
							+ " FROM TNC_CLT_CLAIMANT EMPL, TNC_CLT_INJURY INJURY ,  TNC_CLT_INJURY_ADDL_DETAILS INADDL    ");
			sbQuery.append(" WHERE ");
			sbQuery.append(" (( EMPL.clmnt_id  = INJURY.clmnt_id) OR (EMPL.CLMNT_SSN  = INJURY.EMPL_SSN) ) and ");
			sbQuery.append(" ( INJURY.CLM_TRAN_NBR = INADDL.CLM_TRAN_NBR(+))  and ");
			sbQuery.append(" ( INJURY.CLM_TRAN_NBR =  ");
			sbQuery.append(claimTranNbr);
			sbQuery.append(" ) ");
			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			/*
			 * if(userSourcesObjects.size()==0) { StringBuilder sbQuerySSN = new
			 * StringBuilder(); sbQuery.
			 * append(" SELECT INJURY.CLM_TRAN_NBR, INJURY.CLMNT_ID,  INJURY.EMPL_FRST_NME, INJURY.EMPL_MID_INIT,   "
			 * +
			 * " INJURY.EMPL_LAST_NME, INJURY.EMPL_AGE, INJURY.EMPL_MRTL_STA, INJURY.EMPL_JOB_TTL,   "
			 * + " INJURY.EMPL_DEPT, EMPL.CLMNT_SSN, EMPL.CLMNT_ADDR1, EMPL.CLMNT_ADDR2,   "
			 * + " EMPL.CLMNT_CTY,  EMPL.CLMNT_ST_CDE,  EMPL.CLMNT_ZIP1,EMPL.CLMNT_ZIP2,   "
			 * +
			 * " EMPL.CLMNT_CNTY, EMPL.CLMNT_PHNE, EMPL.CLMNT_FRST_NME, EMPL.CLMNT_MID_INIT,   "
			 * +
			 * " EMPL.CLMNT_LAST_NME, EMPL.CLMNT_GNDR,EMPL.CLMNT_DOB,INADDL.HIRE_DTE,        "
			 * + " INADDL.EMPLM_STA_CDE, INADDL.EMPLMT_CLS_CDE " +
			 * " FROM TNC_CLT_CLAIMANT EMPL, TNC_CLT_INJURY INJURY ,  TNC_CLT_INJURY_ADDL_DETAILS INADDL    "
			 * ); sbQuerySSN.append(" WHERE ");
			 * sbQuerySSN.append(" ( EMPL.CLMNT_SSN (+) = INJURY.EMPL_SSN) and ");
			 * sbQuerySSN.append(" ( INJURY.CLM_TRAN_NBR = INADDL.CLM_TRAN_NBR(+))  and ");
			 * sbQuerySSN.append(" ( INJURY.CLM_TRAN_NBR =  "); sbQuerySSN.append(
			 * claimTranNbr ); sbQuerySSN.append(" ) "); Query querySSN = null;
			 * 
			 * 
			 * querySSN = newSession.createSQLQuery(sbQuerySSN.toString());
			 * 
			 * userSourcesObjects = (List<Object[]>) querySSN.list(); }
			 */
			for (Object[] object : userSourcesObjects) {
				FroiEmployee sourceData = new FroiEmployee();

				if (null != object[0]) {
					sourceData.setClaimTransNumber(Long.parseLong(nullCheck(object[0])));
				} else {
					sourceData.setClaimTransNumber(null);
				}
				if (null != object[1]) {
					sourceData.setClaimantId(Long.parseLong(nullCheck(object[1])));
				} else {
					sourceData.setClaimantId(null);
				}
				sourceData.setEmpTOIFirstName(nullCheck(object[2]));
				sourceData.setEmpTOIMiddleInit(nullCheck(object[3]));
				sourceData.setEmpTOILastName(nullCheck(object[4]));
				if (null != object[5]) {
					sourceData.setAge(Integer.parseInt(nullCheck(object[5])));
				} else {
					sourceData.setAge(null);
				}

				if (null != object[6]) {
					sourceData.setMaritalStatus(Integer.parseInt(nullCheck(object[6])));
				} else {
					sourceData.setMaritalStatus(null);
				}

				sourceData.setOccupation(nullCheck(object[7]));
				sourceData.setDepartment(nullCheck(object[8]));
				sourceData.setEmpSsn(nullCheck(object[9]));
				sourceData.setMailingAddress1(nullCheck(object[10]));
				sourceData.setMailingAddress2(nullCheck(object[11]));
				sourceData.setCity(nullCheck(object[12]));
				sourceData.setStateCode(nullCheck(object[13]));

				if (null != object[14]) {
					sourceData.setZip(Integer.parseInt(nullCheck(object[14])));
				} else {
					sourceData.setZip(null);
				}
				if (null != object[15]) {
					sourceData.setZip4(Integer.parseInt(nullCheck(object[15])));
				} else {
					sourceData.setZip4(null);
				}
				if (null != object[16]) {
					sourceData.setCountyCode(Integer.parseInt(nullCheck(object[16])));
				} else {
					sourceData.setCountyCode(null);
				}
				if (null != object[17]) {
					sourceData.setPhoneNumber(Long.parseLong(nullCheck(object[17])));
				} else {
					sourceData.setPhoneNumber(null);
				}
				sourceData.setEmpPresentFirstName(nullCheck(object[18]));
				sourceData.setEmpPresentMiddleInit(nullCheck(object[19]));
				sourceData.setEmpPresentLastName(nullCheck(object[20]));
				/*
				 * if (sourceData.getEmpTOIFirstName() == null ||
				 * sourceData.getEmpTOIFirstName().equals("")) {
				 * sourceData.setEmpTOIFirstName(sourceData.getEmpPresentFirstName()); } if
				 * (sourceData.getEmpTOIMiddleInit() == null ||
				 * sourceData.getEmpTOIMiddleInit().equals("")) {
				 * sourceData.setEmpTOIMiddleInit(sourceData.getEmpPresentMiddleInit()); } if
				 * (sourceData.getEmpTOILastName() == null ||
				 * sourceData.getEmpTOILastName().equals("")) {
				 * sourceData.setEmpTOILastName(sourceData.getEmpPresentLastName()); }
				 */
				if (null != object[21]) {
					sourceData.setGender(Integer.parseInt(nullCheck(object[21])));
				} else {
					sourceData.setGender(null);
				}
				if (null != object[22]) {
					sourceData.setDateOfBirth((Date) object[22]);
				}
				if (null != object[23]) {
					sourceData.setDateOfHire((Date) object[23]);
				}
				sourceData.setEmploymentStatusCode(nullCheck(object[24]));
				sourceData.setEmploymentClassCode(nullCheck(object[25]));

				if (sourceData.getClaimantId() == null) {
					if (null != object[26]) {
						sourceData.setClaimantId(Long.parseLong(nullCheck(object[26])));
					}
				}
				sourceData.setAction("Edit");
				froiEmployeeList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println("Error in  getFroiEmployee ::: " + e.getMessage() + "Caused By : " + e.getCause());
			log.error("InjuryDaoImpl::getFroiEmployee => Unable to fetch froi employee : " + e);
			froiEmployee = new FroiEmployee();
			froiEmployee.setError(e.getMessage());
			throw new ApplicationException(messageUtil.message("froiEmployee.error"), e);

		} finally {
			closeSession(newSession);
		}
		if (null != froiEmployeeList && froiEmployeeList.size() > 0) {
			froiEmployee = froiEmployeeList.get(0);
		}
		return froiEmployee;

	}

	@Override
	public FroiInjuryInfo createOrUpdateFroiInjuryInfo(FroiInjuryInfo froiInjuryInfo) throws ApplicationException {

		InjuryEntity injuryEntity = this.getFroi(froiInjuryInfo.getClaimTransNumber());
		Session newSession = null;
		Date newDate = new Date();
		try {

			newSession = getSession();
			newSession.beginTransaction();
			injuryEntity.setTimeofInjury(froiInjuryInfo.getTimeOfInjury().replace(":", ""));
			injuryEntity.setDateEmployerInfo(froiInjuryInfo.getDateEmployerInfo());
			injuryEntity.setInjuryEmployerPromise(froiInjuryInfo.getInjuryEmployerpremises());
			injuryEntity.setInjuryOccursTN(froiInjuryInfo.getInjuryOccurTN());
			injuryEntity.setTnCountyOfInjury(froiInjuryInfo.getTnCountyofInjury());
			injuryEntity.setInjuryOccurRSN(froiInjuryInfo.getInjuryOccurReason());
			injuryEntity.setOccpDsesInd(froiInjuryInfo.getOccupationalDiseaseInd());
			injuryEntity.setEmployeePDNoActive(injuryEntity.getEmployeePDNoActive());
			injuryEntity.setLostMore7Day(froiInjuryInfo.getLostMore7Day());
			injuryEntity.setSecInjuryInd(froiInjuryInfo.getSecondaryInjuryInd());
			injuryEntity.setReturnWorkInd(froiInjuryInfo.getReturnWorkedInd());
			injuryEntity.setReturnWorkDate(froiInjuryInfo.getReturnWorkedDate());
			injuryEntity.setReturnWagePerHr(froiInjuryInfo.getReturnWagePerHour());
			injuryEntity.setReturnWagePerDay(froiInjuryInfo.getReturnWagePerDay());
			injuryEntity.setReturnWagePerWeek(froiInjuryInfo.getReturnWagePerWeek());
			injuryEntity.setFatalInd(froiInjuryInfo.getFatalInd());
			injuryEntity.setHourWorkPerDay(froiInjuryInfo.getHourWorkedPerDay());
			injuryEntity.setHourWorkPerWeek(froiInjuryInfo.getHourWorkedPerWeek());
			injuryEntity.setDaysPerWeek(froiInjuryInfo.getDaysPerWeek());
			injuryEntity.setWagePerHour(froiInjuryInfo.getWagePerHour());
			injuryEntity.setWagePerDay(froiInjuryInfo.getWagePerDay());
			injuryEntity.setWagePerWeek(froiInjuryInfo.getWagePerWeek());
			injuryEntity.setExtraWage(froiInjuryInfo.getExtraWage());
			injuryEntity.setDateC20Prep(froiInjuryInfo.getDateC20Prep());
			injuryEntity.setPrepareByName(froiInjuryInfo.getPrepByName());
			injuryEntity.setTitlePSTN(froiInjuryInfo.getTitlePstn());
			injuryEntity.setEmployeeSignInd(froiInjuryInfo.getEmployeeSignInd());
			injuryEntity.setRefuseToSignRSN(froiInjuryInfo.getRefuseToSignReason());
			injuryEntity.setWageBiWeekly(froiInjuryInfo.getWageBiWeekly());
			injuryEntity.setWageMonthly(froiInjuryInfo.getWageMonthly());
			injuryEntity.setLastDateWorked(froiInjuryInfo.getLastDateWorked());
			injuryEntity.setDateDsblBegin(froiInjuryInfo.getDateDsblBegin());
			injuryEntity.setDateofDeath(froiInjuryInfo.getDateOfDeath());
			injuryEntity.setEmployeePDNoActive(froiInjuryInfo.getEmployeePaidNoActv());
			injuryEntity.setDeathWorkRelativeInd(froiInjuryInfo.getDeathWorkRelated());
			injuryEntity.setLastUpdatedDate(newDate);
			newSession.update(injuryEntity);
			newSession.getTransaction().commit();
		} catch (Exception e) {
			System.out.println("Error in  getFroiEmployee ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}

		InjuryAdditionalDetailEntity injuryAdditionalDetailEntity = this
				.getInjuryAdditionalDetailById(froiInjuryInfo.getClaimTransNumber());

		try {
			newSession = getSession();
			newSession.beginTransaction();
			if (null != injuryAdditionalDetailEntity) {
				injuryAdditionalDetailEntity.setDateRptToClaimAdmin(froiInjuryInfo.getDateRptToClaimAdmin());
				injuryAdditionalDetailEntity.setPstlInjurySite(froiInjuryInfo.getPstlInjurySite());
				injuryAdditionalDetailEntity.setSalaryPDForComp(froiInjuryInfo.getSalaryPaidForComp());
				injuryAdditionalDetailEntity.setNumberOfDependent(froiInjuryInfo.getNbrOfDependents());
				injuryAdditionalDetailEntity.setInitTmnt(froiInjuryInfo.getInitTmnt());
				injuryAdditionalDetailEntity.setClaimType(froiInjuryInfo.getClaimType());
				newSession.update(injuryAdditionalDetailEntity);
				newSession.getTransaction().commit();
			} else {
				injuryAdditionalDetailEntity = new InjuryAdditionalDetailEntity();
				injuryAdditionalDetailEntity.setClaimTranNumber(froiInjuryInfo.getClaimTransNumber());
				injuryAdditionalDetailEntity.setDateRptToClaimAdmin(froiInjuryInfo.getDateRptToClaimAdmin());
				injuryAdditionalDetailEntity.setPstlInjurySite(froiInjuryInfo.getPstlInjurySite());
				injuryAdditionalDetailEntity.setSalaryPDForComp(froiInjuryInfo.getSalaryPaidForComp());
				injuryAdditionalDetailEntity.setNumberOfDependent(froiInjuryInfo.getNbrOfDependents());
				injuryAdditionalDetailEntity.setInitTmnt(froiInjuryInfo.getInitTmnt());
				injuryAdditionalDetailEntity.setClaimType(froiInjuryInfo.getClaimType());
				injuryAdditionalDetailEntity.setDateCreated(newDate);
				newSession.save(injuryAdditionalDetailEntity);
				newSession.getTransaction().commit();
			}

		} catch (Exception e) {
			System.out.println("Error in  getFroiEmployee ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		return froiInjuryInfo;
	}

	@Override
	public FroiInjuryInfo getFroiInjuryInfo(Long claimTranNbr) throws ApplicationException {

		List<FroiInjuryInfo> froiInjuryInfoList = new ArrayList<FroiInjuryInfo>();
		FroiInjuryInfo froiInjuryInfo = null;
		Transaction tx = null;
		Session newSession = null;
		try {
			newSession = getSession();

			tx = newSession.beginTransaction();
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("  SELECT INJURY.TME_OF_INJR, INJURY.DTE_EMPR_INFO, INJURY.INJR_EMPR_PRMIS, "
					+ " INJURY.INJR_OCCR_TN, INJURY.TN_CNTY_OF_INJR, INJURY.INJR_OCCR_RSN,  INJURY.OCCP_DSES_IND,   "
					+ " INJURY.EMPL_PD_NO_ACTV,  INJURY.LOST_MORE_7_DAY, INJURY.SEC_INJR_IND,   "
					+ " INJURY.RTRN_WRK_IND, INJURY.RTRN_WRK_DTE, INJURY.RTRN_WGE_PER_HR,   "
					+ " INJURY.RTRN_WGE_PER_DAY, INJURY.RTRN_WGE_PER_WK, INJURY.FATAL_IND,   "
					+ " INJURY.HR_WRK_PER_DAY,   INJURY.HR_WRK_PER_WK,  INJURY.DAYS_PER_WK,        "
					+ " INJURY.WGE_PER_HR,  INJURY.WGE_PER_DAY,   INJURY.WGE_PER_WK, "
					+ " INJURY.XTRA_WGE,  INJURY.DTE_C20_PREP,  INJURY.PREP_BY_NME,   "
					+ " INJURY.TTL_PSTN, INJURY.EMPL_SIGN_IND, INJURY.RFUS_TO_SIGN_RSN,        "
					+ " INJURY.CLM_TRAN_NBR ,INJURY.WGE_BI_WKLY,INJURY.WGE_MO ,  "
					+ " INADDL.DTE_RPT_TO_CLM_ADMN ,INADDL.PSTL_INJR_SITE ,INADDL.SLRY_PD_FOR_COMP,   "
					+ " INJURY.LAST_DTE_WRKD,INJURY.DTE_DSBL_BEG,INJURY.DTE_OF_DTH,        "
					+ " INJURY.DTH_WRK_RLT_IND,INADDL.NBR_OF_DPND ,INADDL.INIT_TMNT,INADDL.CLM_TYP  "
					+ " FROM TNC_CLT_INJURY  INJURY ,  TNC_CLT_INJURY_ADDL_DETAILS  INADDL     ");
			sbQuery.append(" WHERE ");

			sbQuery.append(" ( INJURY.CLM_TRAN_NBR = INADDL.CLM_TRAN_NBR(+))  and ");
			sbQuery.append(" ( INJURY.CLM_TRAN_NBR =  ");
			sbQuery.append(claimTranNbr);
			sbQuery.append(" ) ");
			Query query = null;

			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				FroiInjuryInfo sourceData = new FroiInjuryInfo();
				sourceData.setTimeOfInjury(nullCheck(object[0]));
				if (null != object[1]) {
					sourceData.setDateEmployerInfo((Date) object[1]);
				}
				if (null != object[2]) {
					sourceData.setInjuryEmployerpremises(Integer.parseInt(nullCheck(object[2])));
				}

				if (null != object[3]) {
					sourceData.setInjuryOccurTN(Integer.parseInt(nullCheck(object[3])));
				} else {
					sourceData.setInjuryOccurTN(null);
				}
				if (null != object[4]) {
					sourceData.setTnCountyofInjury(Integer.parseInt(nullCheck(object[4])));
				} else {
					sourceData.setTnCountyofInjury(null);
				}
				sourceData.setInjuryOccurReason(nullCheck(object[5]));
				if (null != object[6]) {
					sourceData.setOccupationalDiseaseInd(Integer.parseInt(nullCheck(object[6])));
				} else {
					sourceData.setOccupationalDiseaseInd(null);
				}
				if (null != object[7]) {
					sourceData.setEmployeePaidNoActv(Integer.parseInt(nullCheck(object[7])));
				} else {
					sourceData.setEmployeePaidNoActv(null);
				}
				if (null != object[8]) {
					sourceData.setLostMore7Day(Integer.parseInt(nullCheck(object[8])));
				} else {
					sourceData.setLostMore7Day(null);
				}
				if (null != object[9]) {
					sourceData.setSecondaryInjuryInd(Integer.parseInt(nullCheck(object[9])));
				} else {
					sourceData.setSecondaryInjuryInd(null);
				}
				if (null != object[10]) {
					sourceData.setReturnWorkedInd(Integer.parseInt(nullCheck(object[10])));
				} else {
					sourceData.setReturnWorkedInd(null);
				}
				if (null != object[11]) {
					sourceData.setReturnWorkedDate((Date) object[11]);
				}
				if (null != object[12]) {
					sourceData.setReturnWagePerHour(new BigDecimal(nullCheck(object[12])));
				}
				if (null != object[13]) {
					sourceData.setReturnWagePerDay(new BigDecimal(nullCheck(object[13])));
				}
				if (null != object[14]) {
					sourceData.setReturnWagePerWeek(new BigDecimal(nullCheck(object[14])));
				}
				if (null != object[15]) {
					sourceData.setFatalInd(Integer.parseInt(nullCheck(object[15])));
				}
				if (null != object[16]) {
					sourceData.setHourWorkedPerDay(new BigDecimal(nullCheck(object[16])));
				}
				if (null != object[17]) {
					sourceData.setHourWorkedPerWeek(new BigDecimal(nullCheck(object[17])));
				}
				if (null != object[18]) {
					sourceData.setDaysPerWeek(Integer.parseInt(nullCheck(object[18])));
				}
				if (null != object[19]) {
					sourceData.setWagePerHour(new BigDecimal(nullCheck(object[19])));
				}
				if (null != object[20]) {
					sourceData.setWagePerDay(new BigDecimal(nullCheck(object[20])));
				}
				if (null != object[21]) {
					sourceData.setWagePerWeek(new BigDecimal(nullCheck(object[21])));
				}
				if (null != object[22]) {
					sourceData.setExtraWage(new BigDecimal(nullCheck(object[22])));
				}
				if (null != object[23]) {
					sourceData.setDateC20Prep((Date) object[23]);
				}
				sourceData.setPrepByName(nullCheck(object[24]));
				sourceData.setTitlePstn(nullCheck(object[25]));
				if (null != object[26]) {
					sourceData.setEmployeeSignInd(Integer.parseInt(nullCheck(object[26])));
				} else {
					sourceData.setEmployeeSignInd(null);
				}
				sourceData.setRefuseToSignReason(nullCheck(object[27]));
				if (null != object[28]) {
					sourceData.setClaimTransNumber(Long.parseLong(nullCheck(object[28])));
				} else {
					sourceData.setClaimTransNumber(null);
				}
				if (null != object[29]) {
					sourceData.setWageBiWeekly(new BigDecimal(nullCheck(object[29])));
				}
				if (null != object[30]) {
					sourceData.setWageMonthly(new BigDecimal(nullCheck(object[30])));
				}
				if (null != object[31]) {
					sourceData.setDateRptToClaimAdmin((Date) object[31]);
				}
				sourceData.setPstlInjurySite(nullCheck(object[32]));
				sourceData.setSalaryPaidForComp(nullCheck(object[33]));
				if (null != object[34]) {
					sourceData.setLastDateWorked((Date) object[34]);
				}
				if (null != object[35]) {
					sourceData.setDateDsblBegin((Date) object[35]);
				}
				if (null != object[36]) {
					sourceData.setDateOfDeath((Date) object[36]);
				}
				if (null != object[37]) {
					sourceData.setDeathWorkRelated(Integer.parseInt(nullCheck(object[37])));
				} else {
					sourceData.setDeathWorkRelated(null);
				}
				if (null != object[38]) {
					sourceData.setNbrOfDependents(Integer.parseInt(nullCheck(object[38])));
				} else {
					sourceData.setNbrOfDependents(null);
				}
				sourceData.setInitTmnt(nullCheck(object[39]));
				sourceData.setClaimType(nullCheck(object[40]));

				froiInjuryInfoList.add(sourceData);

			}

		} catch (Exception e) {
			System.out.println("Error in  getFroiEmployee ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
		if (null != froiInjuryInfoList && froiInjuryInfoList.size() > 0) {
			froiInjuryInfo = froiInjuryInfoList.get(0);
		} else {
			froiInjuryInfo = new FroiInjuryInfo();
		}
		return froiInjuryInfo;
	}

	/**
	 * This method is used to retrieve a FroiCarrier object for the given
	 * claimTranNbr.
	 * 
	 * @author cg10934
	 * @param claimTranNbr of type Long
	 * @return froiCarrier object of type FroiCarrier
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FroiCarrier getFroiCarrier(Long claimTranNbr) throws ApplicationException {
		List<FroiCarrier> froiCarrierList = new ArrayList<FroiCarrier>();
		Session newSession = null;
		FroiCarrier froiCarrier = null;
		try {
			log.info("InjuryDaoImpl::getFroiCarrier");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CARR_FEIN, I.CARR_ID, C.CARR_NME, I.CARR_ADDR_ID, A.STR1, A.STR2, A.CTY_NME,"
					+ " A.ST_CDE, A.ZIP1, A.ZIP2, " + " I.CLM_TRAN_NBR, C.RLT_CARR_ID " + " FROM TNC_CLT_INJURY I "
					+ " LEFT OUTER JOIN TNC_COT_CARRIER C on I.CARR_ID = C.CARR_ID "
					+ " LEFT OUTER JOIN TNC_COT_CARRIER_ADDRESS A on I.CARR_ADDR_ID = A.CARR_ADDR_ID ");

			StringBuilder sbQueryWhere = new StringBuilder();
			sbQueryWhere.append(" I.CLM_TRAN_NBR = " + claimTranNbr + " ");

			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" WHERE ");
				sbQuery.append(sbQueryWhere);
			}

			froiCarrierList = new ArrayList<FroiCarrier>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				FroiCarrier froiCarr = new FroiCarrier();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					froiCarr.setCarrierFein(TnCompUtil.nullCheck(object[0]));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					froiCarr.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					froiCarr.setCarrierName(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					froiCarr.setCarrierAddressId(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					froiCarr.setStreet1(TnCompUtil.nullCheck(object[4]));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					froiCarr.setStreet2(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					froiCarr.setCity(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					froiCarr.setState(TnCompUtil.nullCheck(object[7]));
				}

				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					froiCarr.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[8])));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					froiCarr.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[9])));
				}

				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					froiCarr.setClaimTransNumber(Long.parseLong(TnCompUtil.nullCheck(object[10])));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					froiCarr.setRelatedCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[11])));
				}

				froiCarrierList.add(froiCarr);

			}

			if (froiCarrierList.size() > 0) {
				froiCarrier = froiCarrierList.get(0);
			} else {
				froiCarrier = new FroiCarrier();
			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getFroiCarrier => Unable to fetch froi carrier: " + ex);
			throw new ApplicationException(messageUtil.message("froiCarrier.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiCarrier;
	}

	/**
	 * This method is used to update froi with the carrier details.
	 * 
	 * @author cg10934
	 * @param froiCarrier of type FroiCarrier
	 * @return froiCarrier of type FroiCarrier
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FroiCarrier updateFroiCarrier(FroiCarrier froiCarrier) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::updateFroiCarrier => froiCarrier data=" + froiCarrier.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();

			StringBuilder sb = new StringBuilder();
			sb.append("update TNC_CLT_INJURY set ");
			if (froiCarrier.getCarrierId() != null) {
				sb.append(" CARR_ID =:carrierId ,");
			} else {
				sb.append(" CARR_ID =null ,");
			}
			if (froiCarrier.getCarrierAddressId() != null) {
				sb.append(" CARR_ADDR_ID =:carrierAddressId ,");
			} else {
				sb.append(" CARR_ADDR_ID =null ,");
			}
			if (froiCarrier.getCarrierAddressId() != null) {
				sb.append(" LAST_UPDT_BY=:lastUpdatedBy ,");
			} else {
				sb.append(" LAST_UPDT_BY =null ,");
			}

			sb.append(" DTE_LAST_UPDT=:lastUpdatedDate ");
			sb.append(" where CLM_TRAN_NBR = :claimTranNumber ");

			Query query = newSession.createSQLQuery(sb.toString());
			if (froiCarrier.getCarrierId() != null)
				query.setLong("carrierId", froiCarrier.getCarrierId());
			if (froiCarrier.getCarrierAddressId() != null)
				query.setLong("carrierAddressId", froiCarrier.getCarrierAddressId());

			if (froiCarrier.getCarrierAddressId() != null)
				query.setString("lastUpdatedBy", froiCarrier.getLastUpdatedBy());

			query.setDate("lastUpdatedDate", newDate);

			query.setLong("claimTranNumber", froiCarrier.getClaimTransNumber());

			if (froiCarrier.getClaimTransNumber() != null)
				query.executeUpdate();

			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryDaoImpl::updateFroiCarrier => Unable to update froi : " + ex);
			throw new ApplicationException(messageUtil.message("froi.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiCarrier;

	}

	/**
	 * This method is used to retrieve a FroiClaimHandler object for the given
	 * claimTranNbr.
	 * 
	 * @author cg10934
	 * @param claimTranNbr of type Long
	 * @return froiClaimHandler object of type FroiClaimHandler
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FroiClaimHandler getFroiClaimHandler(Long claimTranNbr) throws ApplicationException {
		List<FroiClaimHandler> froiClaimHandlerList = new ArrayList<FroiClaimHandler>();
		Session newSession = null;
		FroiClaimHandler froiClaimHandler = null;
		try {
			log.info("InjuryDaoImpl::getFroiClaimHandler");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					"SELECT T.THRD_PARTY_ADM_FEIN, I.TPA_ID, T.THRD_PARTY_ADM_NME, I.TPA_ADDR_ID, A.STR1, A.STR2, A.CTY_NME,"
							+ " A.ST_CDE, A.ZIP1, A.ZIP2, " + " I.CLM_TRAN_NBR, T.RLT_THRD_PARTY_ADM_ID "
							+ " FROM TNC_CLT_INJURY I "
							+ " LEFT OUTER JOIN TNC_COT_TPA T on I.TPA_ID = T.THRD_PARTY_ADM_ID "
							+ " LEFT OUTER JOIN TNC_COT_TPA_ADDRESS A on I.TPA_ADDR_ID = A.THRD_PARTY_ADDR_ID ");

			StringBuilder sbQueryWhere = new StringBuilder();
			sbQueryWhere.append(" I.CLM_TRAN_NBR = " + claimTranNbr + " ");

			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" WHERE ");
				sbQuery.append(sbQueryWhere);
			}

			froiClaimHandlerList = new ArrayList<FroiClaimHandler>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				FroiClaimHandler froiClmHdlr = new FroiClaimHandler();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					froiClmHdlr.setTpaFein(TnCompUtil.nullCheck(object[0]));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					froiClmHdlr.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					froiClmHdlr.setTpaName(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					froiClmHdlr.setTpaAddressId(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					froiClmHdlr.setStreet1(TnCompUtil.nullCheck(object[4]));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					froiClmHdlr.setStreet2(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					froiClmHdlr.setCity(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					froiClmHdlr.setState(TnCompUtil.nullCheck(object[7]));
				}

				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					froiClmHdlr.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[8])));
				}
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					froiClmHdlr.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[9])));
				}

				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					froiClmHdlr.setClaimTransNumber(Long.parseLong(TnCompUtil.nullCheck(object[10])));
				}
				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					froiClmHdlr.setRelatedTpaId(Long.parseLong(TnCompUtil.nullCheck(object[11])));
				}

				froiClaimHandlerList.add(froiClmHdlr);

			}

			if (froiClaimHandlerList.size() > 0) {
				froiClaimHandler = froiClaimHandlerList.get(0);
			} else {
				froiClaimHandler = new FroiClaimHandler();
			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getFroiClaimHandler => Unable to fetch froi carrier: " + ex);
			throw new ApplicationException(messageUtil.message("froiClaimHandler.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiClaimHandler;
	}

	/**
	 * This method is used to update froi with the claim handler/tpa details.
	 * 
	 * @author cg10934
	 * @param froiClaimHandler of type FroiClaimHandler
	 * @return froiClaimHandler of type FroiClaimHandler
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public FroiClaimHandler updateFroiClaimHandler(FroiClaimHandler froiClaimHandler) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::updateFroiClaimHandler => froiClaimHandler data=" + froiClaimHandler.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();

			StringBuilder sb = new StringBuilder();
			sb.append("update TNC_CLT_INJURY set ");
			if (froiClaimHandler.getTpaId() != null) {
				sb.append(" TPA_ID =:tpaId ,");
			} else {
				sb.append(" TPA_ID =null ,");
			}
			if (froiClaimHandler.getTpaAddressId() != null) {
				sb.append(" TPA_ADDR_ID =:tpaAddressId ,");
			} else {
				sb.append(" TPA_ADDR_ID =null ,");
			}

			if (froiClaimHandler.getLastUpdatedBy() != null) {
				sb.append(" LAST_UPDT_BY=:lastUpdatedBy ,");
			} else {
				sb.append(" LAST_UPDT_BY =null ,");
			}

			sb.append(" DTE_LAST_UPDT=:lastUpdatedDate ");
			sb.append(" where CLM_TRAN_NBR = :claimTranNumber ");

			Query query = newSession.createSQLQuery(sb.toString());
			if (froiClaimHandler.getTpaId() != null)
				query.setLong("tpaId", froiClaimHandler.getTpaId());
			if (froiClaimHandler.getTpaAddressId() != null)
				query.setLong("tpaAddressId", froiClaimHandler.getTpaAddressId());

			if (froiClaimHandler.getLastUpdatedBy() != null)
				query.setString("lastUpdatedBy", froiClaimHandler.getLastUpdatedBy());

			query.setDate("lastUpdatedDate", newDate);

			query.setLong("claimTranNumber", froiClaimHandler.getClaimTransNumber());

			if (froiClaimHandler.getClaimTransNumber() != null)
				query.executeUpdate();

			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("InjuryDaoImpl::updateFroiClaimHandler => Unable to update froi : " + ex);
			throw new ApplicationException(messageUtil.message("froi.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiClaimHandler;

	}

	/**
	 * This method is used to retrieve froi carrier list for the given fein.
	 * 
	 * @author cg10934
	 * @param fein of type String
	 * @return froiCarrierList list of FROICarrierModel objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<FROICarrierModel> getFroiCarrierList(String fein) throws ApplicationException {
		List<FROICarrierModel> froiCarrierList = new ArrayList<FROICarrierModel>();
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::getFroiCarrierList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT C.CARR_ID , C.CARR_NME , C.CARR_FEIN " + " FROM TNC_COT_CARRIER C");

			sbQuery.append(" WHERE ");
			sbQuery.append(" (C.CARR_FEIN LIKE '%" + fein.trim() + "%'  " + " OR  (UPPER( C.CARR_NME) LIKE UPPER('%"
					+ fein.trim() + "%')))  AND" + " ( (C.STA = 1)  OR (C.STA = 2) AND EXISTS ( "
					+ " SELECT I.CARR_ID FROM TNC_COT_INACTIVE_CARRIER I WHERE I.CARR_ID = C.CARR_ID AND "
					+ " I.EFCT_DTE > SYSDATE )) ");

			froiCarrierList = new ArrayList<FROICarrierModel>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				FROICarrierModel froiCarrier = new FROICarrierModel();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					froiCarrier.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					froiCarrier.setCarrierName(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					froiCarrier.setCarrierFein(TnCompUtil.nullCheck(object[2]));
				}

				froiCarrierList.add(froiCarrier);

			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getFroiCarrierList => Unable to fetch carrier List: " + ex);
			throw new ApplicationException(messageUtil.message("froiCarrier.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiCarrierList;
	}

	/**
	 * This method is used to retrieve froi carrier address list for the given
	 * carrierId.
	 * 
	 * @author cg10934
	 * @param carrierId of type Long
	 * @return froiCarrierAddrList list of FROICarrierAddressModel objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<FROICarrierAddressModel> getFroiCarrierAddressList(Long carrierId) throws ApplicationException {
		List<FROICarrierAddressModel> froiCarrierAddrList = new ArrayList<FROICarrierAddressModel>();
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::getFroiCarrierAddressList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT CARR_ADDR_ID , STR1 , STR2 , CTY_NME, ST_CDE, ZIP1, ZIP2, CARR_ID "
					+ " FROM TNC_COT_CARRIER_ADDRESS ");

			sbQuery.append(" WHERE ");
			sbQuery.append(" CARR_ID = " + carrierId + " " + " AND CLOS_DTE IS NULL AND ADDR_TYP = 0 ");

			froiCarrierAddrList = new ArrayList<FROICarrierAddressModel>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				FROICarrierAddressModel froiCarrAddr = new FROICarrierAddressModel();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					froiCarrAddr.setCarrierAddressId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					froiCarrAddr.setStreet1(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					froiCarrAddr.setStreet2(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					froiCarrAddr.setCity(TnCompUtil.nullCheck(object[3]));
				}

				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					froiCarrAddr.setState(TnCompUtil.nullCheck(object[4]));
				}

				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					froiCarrAddr.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[5])));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					froiCarrAddr.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					froiCarrAddr.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[7])));
				}
				froiCarrierAddrList.add(froiCarrAddr);

			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getFroiCarrierAddressList => Unable to fetch Employer Address List: " + ex);
			throw new ApplicationException(messageUtil.message("froiCarrierAddr.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiCarrierAddrList;
	}

	/**
	 * This method is used to retrieve froi claimHandler list for the given fein.
	 * 
	 * @author cg10934
	 * @param fein of type String
	 * @return froiClaimHandlerList list of FROIClaimHandlerModel objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<FROIClaimHandlerModel> getFroiClaimHandlerList(String fein) throws ApplicationException {
		List<FROIClaimHandlerModel> froiClaimHandlerList = new ArrayList<FROIClaimHandlerModel>();
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::getFroiClaimHandlerList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT T.THRD_PARTY_ADM_ID , T.THRD_PARTY_ADM_NME , T.THRD_PARTY_ADM_FEIN "
					+ " FROM TNC_COT_TPA T ");

			sbQuery.append(" WHERE ");
			sbQuery.append(" (T.THRD_PARTY_ADM_FEIN LIKE '%" + fein.trim() + "%'  "
					+ " OR  (UPPER(T.THRD_PARTY_ADM_NME) LIKE UPPER('%" + fein.trim() + "%')))  AND"
					+ " ((T.STA=1) OR (T.STA=2) AND "
					+ " EXISTS (SELECT I.THRD_PARTY_ADM_ID FROM TNC_COT_INACTIVE_TPA I WHERE "
					+ " I.THRD_PARTY_ADM_ID = T.THRD_PARTY_ADM_ID AND I.EFCT_DTE > SYSDATE)) ");

			froiClaimHandlerList = new ArrayList<FROIClaimHandlerModel>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				FROIClaimHandlerModel froiClaimHandler = new FROIClaimHandlerModel();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					froiClaimHandler.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					froiClaimHandler.setTpaName(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					froiClaimHandler.setTpaFein(TnCompUtil.nullCheck(object[2]));
				}

				froiClaimHandlerList.add(froiClaimHandler);

			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getFroiClaimHandlerList => Unable to fetch claimHandler List: " + ex);
			throw new ApplicationException(messageUtil.message("froiClaimHandler.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiClaimHandlerList;
	}

	/**
	 * This method is used to retrieve froi claimHandler address list for the given
	 * claimHandlerId.
	 * 
	 * @author cg10934
	 * @param claimHandlerId of type Long
	 * @return froiClaimHandlerAddrList list of FROIClaimHandlerAddressModel objects
	 * @exception throws ApplicationException
	 * 
	 */
	@Override
	public List<FROIClaimHandlerAddressModel> getFroiClaimHandlerAddressList(Long claimHandlerId)
			throws ApplicationException {
		List<FROIClaimHandlerAddressModel> froiClaimHandlerAddrList = new ArrayList<FROIClaimHandlerAddressModel>();
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::getFroiClaimHandlerAddressList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT THRD_PARTY_ADDR_ID , STR1 , STR2 , CTY_NME, ST_CDE, ZIP1, ZIP2, THRD_PARTY_ADM_ID "
					+ " FROM TNC_COT_TPA_ADDRESS ");

			sbQuery.append(" WHERE ");
			sbQuery.append(" THRD_PARTY_ADM_ID = " + claimHandlerId + " AND CLOS_DTE IS NULL ");

			froiClaimHandlerAddrList = new ArrayList<FROIClaimHandlerAddressModel>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				FROIClaimHandlerAddressModel froiClmHndAddr = new FROIClaimHandlerAddressModel();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					froiClmHndAddr.setTpaAddressId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					froiClmHndAddr.setStreet1(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					froiClmHndAddr.setStreet2(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					froiClmHndAddr.setCity(TnCompUtil.nullCheck(object[3]));
				}

				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					froiClmHndAddr.setState(TnCompUtil.nullCheck(object[4]));
				}

				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					froiClmHndAddr.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[5])));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					froiClmHndAddr.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					froiClmHndAddr.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[7])));
				}
				froiClaimHandlerAddrList.add(froiClmHndAddr);

			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getFroiClaimHandlerAddressList => Unable to fetch Employer Address List: " + ex);
			throw new ApplicationException(messageUtil.message("froiClaimHandlerAddr.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return froiClaimHandlerAddrList;
	}

	@Override
	public List<TncCltInjuryDetail> getTncCltDetailsList(Long sClmTranNbr) throws ApplicationException {
		List<TncCltInjuryDetail> injuryDtlList = new ArrayList<TncCltInjuryDetail>();
		Session newSession = null;

		try {
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT A.IA_BODY_PART_CAT_ID,A.INJR_BODY_PART_ID,H.IA_BODY_PART_CAT_DESC,"
					+ " B.IA_BODY_PART_DESC,A.NATR_OF_INJR,G.NATR_OF_INJR_DESC, "
					+ " A.TYP,F.IA_TYP_DESC,A.IA_SRCE_CAT_ID,I.IA_SRCE_CAT_DESC,A.SRCE, E.IA_SRCE_DESC,A.AGY,C.IA_AGY_DESC,"
					+ " A.INJR_DTL_ID ,A.DSBL, D.IA_DSBL_DESC,A.CLM_TRAN_NBR" + " FROM TNC_CLT_IAIABC_AGENCY C,"
					+ " TNC_CLT_IAIABC_BODY_PART B," + " TNC_CLT_IAIABC_DISABILITY D," + " TNC_CLT_IAIABC_SOURCE E,"
					+ " TNC_CLT_IAIABC_TYPE F," + " TNC_CLT_INJURY_DETAIL A," + " TNC_CLT_NATURE_OF_INJURY G,"
					+ " TNC_clt_iaiabc_body_part_cat H," + " tnc_clt_iaiabc_source_cat I"
					// + " WHERE A.CLM_TRAN_NBR = :clmtrannbr and "
					+ " where A.IA_BODY_PART_CAT_ID = h.IA_BODY_PART_CAT_ID (+) and "
					+ " A.INJR_BODY_PART_ID = B.IA_BODY_PART_ID (+)  and"
					+ " A.NATR_OF_INJR = G.NATR_OF_INJR_ID (+)  and " + " A.TYP = F.IA_TYP_ID (+)  and"
					+ " A.SRCE = E.IA_SRCE_ID (+)  and " + " A.AGY = C.IA_AGY_ID (+)  and "
					+ " A.IA_SRCE_CAT_ID = I.IA_SRCE_CAT_ID (+)   AND " + " A.DSBL = D.IA_DSBL_ID (+) and  ");

			if (sClmTranNbr > 0) {
				sbQuery.append(" A.CLM_TRAN_NBR = " + sClmTranNbr);
			}
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> dtlListObjects = (List<Object[]>) query.list();

			for (Object[] object : dtlListObjects) {
				TncCltInjuryDetail dtl = new TncCltInjuryDetail();
				dtl.setIaBodyPartCatId(TnCompUtil.nullCheck(object[0]));
				dtl.setInjrBodyPartId(TnCompUtil.nullCheck(object[1]));
				dtl.setIaBodyPartCatDesc(TnCompUtil.nullCheck(object[2]));
				dtl.setIdBodyPartDesc(TnCompUtil.nullCheck(object[3]));
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					dtl.setNatrOfInjr(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				dtl.setNatrOfInrDesc(TnCompUtil.nullCheck(object[5]));
				dtl.setTyp(TnCompUtil.nullCheck(object[6]));
				dtl.setIdSrceCatId(TnCompUtil.nullCheck(object[8]));
				dtl.setIaSrceCatDesc(TnCompUtil.nullCheck(object[9]));
				dtl.setSource(TnCompUtil.nullCheck(object[10]));
				;
				dtl.setIaSrceDesc(TnCompUtil.nullCheck(object[11]));
				if (TnCompUtil.nullCheck(object[14]).trim().length() > 0) {
					dtl.setInjrDtlId(Long.parseLong(TnCompUtil.nullCheck(object[14])));
				}
				if (TnCompUtil.nullCheck(object[17]).trim().length() > 0) {
					dtl.setClaimTranNbr(Long.parseLong(TnCompUtil.nullCheck(object[17])));
				}

				injuryDtlList.add(dtl);
			}
		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getTncCltDetailsList => Unable to fetch injuryDtlList: " + ex);
			throw new ApplicationException(messageUtil.message("injurydtllist.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		/*
		 * try { newSession=getSession();
		 * 
		 * injuryDtlList = (List<TncCltInuryDetailEntity>)
		 * newSession.createCriteria(TncCltInuryDetailEntity.class)
		 * .add(Restrictions.eq("claimTranNbr", sClmTranNbr)) .list();
		 * 
		 * } catch (Exception ex) { log.
		 * error("AttorneyMasterDaoImpl::getAttorneyMasterById => Unable to fetch pattorneyMaster: "
		 * + ex); throw new
		 * ApplicationException(messageUtil.message("attorney.fetch.error"), ex); }
		 * finally{ closeSession(newSession); }
		 */

		return injuryDtlList;

	}

	@Override
	public TncCltInuryDetailEntity getFroiCode(Long injuryDtlId) throws ApplicationException {
		Session newSession = null;
		TncCltInuryDetailEntity tncCltInuryDetailEntity = null;
		List<TncCltInuryDetailEntity> injuryDtlList = null;
		try {
			newSession = getSession();
			injuryDtlList = (List<TncCltInuryDetailEntity>) newSession.createCriteria(TncCltInuryDetailEntity.class)
					.add(Restrictions.eq("injrDtlId", injuryDtlId)).list();
			if (injuryDtlList != null && injuryDtlList.size() > 0) {
				tncCltInuryDetailEntity = injuryDtlList.get(0);
			}
		} catch (Exception ex) {
			log.error("::getFroi => Unable to fetch getFroiCode: " + ex);
			throw new ApplicationException(messageUtil.message("getFroiCode.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return tncCltInuryDetailEntity;
	}

	@Override
	public TncCltInuryDetailEntity createOrUpdateFroiCode(TncCltInuryDetailEntity injryEntity)
			throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();

		try {
			newSession = getSession();
			newSession.beginTransaction();
			if ("New".equalsIgnoreCase(injryEntity.getAction()) && injryEntity.getInjrDtlId() == null) {
				injryEntity.setInjrDtlId(getNewInjuryDetailId());
				injryEntity.setCreatedDate(newDate);
				injryEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(injryEntity);
				newSession.getTransaction().commit();
			} else if ("Edit".equalsIgnoreCase(injryEntity.getAction())) {
				injryEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(injryEntity);
				newSession.getTransaction().commit();

			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
		} finally {
			closeSession(newSession);
		}
		return injryEntity;
	}

	@Override
	public Long getNewInjuryDetailId() throws ApplicationException {
		Session newSession = null;
		Query query, query1 = null;
		Long id = (long) 0;
		Long injuryDtlId = (long) 0;

		try {
			newSession = getSession();
			log.info("InjuryDaoImpl::getNewInjuryDetailId ");

			query = newSession.createSQLQuery("select TNC_CLT_INJURY_DETAIL_SEQ.nextval from dual");
			Object obj = query.uniqueResult();
			id = Long.parseLong(obj.toString());
			query1 = newSession.createSQLQuery(" Select concat(to_char(sysdate,'yyyy'), lpad(:dtlId,6,0))  from dual");
			query1.setLong("dtlId", id);
			Object obj1 = query1.uniqueResult();
			injuryDtlId = Long.parseLong(obj1.toString());

			return injuryDtlId;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
		} finally {
			closeSession(newSession);
		}
		return injuryDtlId;
	}

	@Override
	public List<StatusDescriptionMasterEntity> getEmploymentStatusCodeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::public List<StatusDescriptionMaster> getEmploymentStatusCodeList  ");
			newSession = getSession();

			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", "EMPLM_STA_CDE"))
					.add(Restrictions.eq("tableName", "TNC_CLT_INJURY_ADDL_DETAILS"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error(
					"InjuryDaoImpl::getEmploymentStatusCodeList => Unable to fetch StatusDescriptionMasterEntity list: "
							+ ex);
			throw new ApplicationException(messageUtil.message("empr.busityp.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	@Override
	public List<EmploymentClassMasterEntity> getEmploymentClassCodeList() throws ApplicationException {
		List<EmploymentClassMasterEntity> emplmtclassMasterList = new ArrayList<EmploymentClassMasterEntity>();
		Session newSession = null;
		try {
			log.info(":getEmploymentClassCodeList  ");
			newSession = getSession();
			emplmtclassMasterList = (List<EmploymentClassMasterEntity>) newSession
					.createQuery("from EmploymentClassMasterEntity").list();

		} catch (Exception ex) {
			log.error(":getEmploymentClassCodeList => Unable to fetch state list: " + ex);
			throw new ApplicationException(messageUtil.message("empr.state.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return emplmtclassMasterList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public InjuryEntity getInjuryByClaimTransNumber(Long claimTransNumber) throws ApplicationException {
		InjuryEntity injuryEntity = new InjuryEntity();

		Session newSession = null;
		try {
			List<InjuryEntity> injuryList = null;
			newSession = getSession();
			newSession.beginTransaction();

			injuryList = (List<InjuryEntity>) newSession.createCriteria(InjuryEntity.class)
					.add(Restrictions.eq("claimTranNumber", claimTransNumber)).list();

			if (injuryList != null && injuryList.size() > 0) {
				injuryEntity = injuryList.get(0);
			}
			newSession.getTransaction().commit();;
		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getInjuryByClaimTransNumber => Unable to fetch state: " + ex);
			throw new ApplicationException("Injury not Available for" + claimTransNumber, ex);
		} finally {
			closeSession(newSession);
		}
		return injuryEntity;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<InjuryEntity> getInjuryByClaimantId(Long claimantId) throws ApplicationException {
		List<InjuryEntity> injuryList = null;
		Session newSession = null;
		try {
			
			newSession = getSession();
			newSession.beginTransaction();

			injuryList = (List<InjuryEntity>) newSession.createCriteria(InjuryEntity.class)
					.add(Restrictions.eq("claimantId", claimantId)).list();

			newSession.getTransaction().commit();;
		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getInjuryByClaimTransNumberAndSSN => Unable to fetch state: " + ex);
			throw new ApplicationException("Injury not Available for" + claimantId, ex);
		} finally {
			closeSession(newSession);
		}
		return injuryList;
	}


	@SuppressWarnings("unchecked")
	@Override
	public InjuryEntity getInjuryByStateFile(Long stateFileNumber, Integer stateFileYear) throws ApplicationException {
		InjuryEntity injuryEntity = new InjuryEntity();

		Session newSession = null;
		try {
			List<InjuryEntity> injuryList = null;
			newSession = getSession();

			injuryList = (List<InjuryEntity>) newSession.createCriteria(InjuryEntity.class)
					.add(Restrictions.eq("stateFileNumber", stateFileNumber))
					.add(Restrictions.eq("stateFileYear", stateFileYear)).list();

			if (injuryList != null && injuryList.size() > 0) {
				injuryEntity = injuryList.get(0);
			}
		} catch (Exception ex) {
			log.error("InjuryDaoImpl::getInjuryByStateFile => Unable to fetch state: ", ex);
			throw new ApplicationException("Injury not Available for" + stateFileNumber + "/" + stateFileYear, ex);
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
			log.info("InjuryDaoImpl::getNewClaimTranNumber ");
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

	private Long getNewStateFileNumber() throws ApplicationException {
		Session newSession = null;
		Query stFileNbrquery = null;
		Long stateFileNumber = null;

		try {
			newSession = getSession();
			log.info("InjuryDaoImpl::getNewStateFileNumber ");
			stFileNbrquery = newSession
					.createSQLQuery("SELECT TO_NUMBER(TNC_CLT_STATE_FILE_2000_SEQ.NEXTVAL) FROM DUAL");
			Object stFileNbrobj = stFileNbrquery.uniqueResult();
			stateFileNumber = Long.parseLong(stFileNbrobj.toString());

		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateFileNumber;
	}

	private Integer getNewStateFileYear() throws ApplicationException {
		Session newSession = null;
		Query stFileYrQuery = null;
		Integer stateFileYear = null;

		try {
			newSession = getSession();
			log.info("InjuryDaoImpl::getNewStateFileYear ");
			stFileYrQuery = newSession.createSQLQuery(" SELECT TO_NUMBER(TO_CHAR(SYSDATE,'YYYY')) FROM DUAL");
			Object stFileYrobj = stFileYrQuery.uniqueResult();
			stateFileYear = Integer.parseInt(stFileYrobj.toString());

		} catch (Exception ex) {
			log.error("getNewInjurySequence => Unable to get new Injury sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return stateFileYear;
	}

	public TncCltInuryDetailEntity deleteFroiCode(TncCltInuryDetailEntity injryEntity) throws ApplicationException {
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			newSession.delete(injryEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("deleteFroiCode => Unable to delete froi code: " + ex);
			throw new ApplicationException(messageUtil.message("froiCode.delete.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return injryEntity;
	}

	public void deleteFroiRelative(FroiClaimantRelativeEntity relativeEntity) throws ApplicationException {
		Session newSession = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			newSession.delete(relativeEntity);
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("deleteFroiRelative => Unable to delete froi code: " + ex);
			throw new ApplicationException(messageUtil.message("froiRelative.delete.error"), ex);
		} finally {
			closeSession(newSession);
		}

	}

	public List<StatusDescriptionMasterEntity> getMaritalStatusList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("InjuryDaoImpl::public List<StatusDescriptionMaster> getMaritalStatusList  ");
			newSession = getSession();

			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class)
					.add(Restrictions.eq("columnName", "EMPL_MRTL_STA"))
					.add(Restrictions.eq("tableName", "TNC_CLT_INJURY"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error(
					"InjuryDaoImpl::getMaritalStatusList => Unable to fetch StatusDescriptionMasterEntity list: " + ex);
			throw new ApplicationException(messageUtil.message("empl.maritalst.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}

	public Integer getLocationCounty(Integer zipCode) throws ApplicationException {
		Session newSession = null;
		Query query = null;
		Integer countyCode = null;
		try {
			newSession = getSession();
			newSession.beginTransaction();
			log.info("InjuryDaoImpl::getNewStateFileNumber ");
			query = newSession.createSQLQuery("SELECT CNTY_CDE FROM TNC_GET_ZIP_CNTY_MAP WHERE ZIP =:zipCode");
			query.setInteger("zipCode", zipCode);
			/*
			 * List<Object[]> countyCodeObjs = (List<Object[]>) query.list(); for (Object[]
			 * object : countyCodeObjs) { if
			 * (TnCompUtil.nullCheck(object[0]).trim().length() > 0) { countyCode =
			 * Integer.parseInt(TnCompUtil.nullCheck(object[0])); } }
			 */
			Object countyObj = query.uniqueResult();
			if (countyObj != null) {
				countyCode = Integer.parseInt(countyObj.toString());
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("getLocationCounty => Unable to get zipCode: " + ex);
			throw new ApplicationException(messageUtil.message("zipCode.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return countyCode;
	}
	
	private final String SQL_FETCH_INJURY_TPA_INFO = 
			" select  " + 
					" TPAADD.STR1 , TPAADD.STR2 , TPAADD.CTY_NME, TPAADD.ST_CDE, TPAADD.ZIP1, TPAADD.ZIP2 "
					+ " , INJURY.INSD_NME " + 
					" FROM TNC_CLT_INJURY  INJURY " +  
					" LEFT JOIN TNC_COT_TPA_ADDRESS TPAADD ON INJURY.TPA_ADDR_ID = TPAADD.THRD_PARTY_ADDR_ID " + 
					" WHERE  INJURY.CLM_TRAN_NBR =  ";
	@Override
	public void getFroiInjuryTPAInfo(Long claimTranNbr, C20ReportModel c20Object)  {

		Session newSession = null;
		try {
			newSession = getSession();
		
			Query query = newSession.createSQLQuery(SQL_FETCH_INJURY_TPA_INFO + claimTranNbr);

			List<Object[]> userSourcesObjects = (List<Object[]>) query.list();

			for (Object[] object : userSourcesObjects) {
				
				c20Object.setTpaAddress1(nullCheck(object[0]));
				c20Object.setTpaAddress2(nullCheck(object[1]));
				c20Object.setTpaCity(nullCheck(object[2]));
				c20Object.setTpaStateCode(nullCheck(object[3]));
				c20Object.setTpaZip1(nullCheck(object[4]));
				c20Object.setTpaZip2(nullCheck(object[5]));
				c20Object.setInsuredName(nullCheck(object[6]));
				
				}

		} catch (Exception e) {
			System.out.println("Error in  getFroiEmployee ::: " + e.getMessage() + "Caused By : " + e.getCause());
		} finally {
			closeSession(newSession);
		}
	}

	private String SQL_FETCH_EMLOYMENT_CLS_COD = 
			"SELECT EMPLMT_CLS_DESC FROM TNC_CLT_EMPLM_CLASS_MASTER WHERE EMPLMT_CLS_CDE = :clsCode";
	@Override
	public String getEmploymentClassCodeDesc(String employmentClassCode) {
		String desc = "";
		Session newSession = null;
		try {
			newSession = getSession();
			
			Query query = newSession.createSQLQuery(SQL_FETCH_EMLOYMENT_CLS_COD);
			query.setParameter("clsCode", employmentClassCode);
			
			List<Object> userSourcesObjects = (List<Object>) query.list();
			if(!CollectionUtils.isEmpty(userSourcesObjects)) {
				desc = nullCheck(userSourcesObjects.get(0));
			}

		} catch (Exception ex) {
			log.error(":getEmploymentClassCodeList => Unable to fetch state list: " + ex);
		} finally {
			closeSession(newSession);
		}
		return desc;
	}
	
	private final String SQL_FETCH_RELATION_COUNT = " select Relationship, COUNT(Relationship) FROM ( " + 
			" select  " + 
			" Coalesce(case when dpnd_paye_rltn like '2%' then 'Widow' else null end, " + 
			"        case when dpnd_paye_rltn like '3%' then 'Widower' else null end, " + 
			"        case when dpnd_paye_rltn like '4%' then 'Son or Daugther' else null end, " + 
			"        case when dpnd_paye_rltn like '5%' then 'Brother or Sister' else null end, " + 
			"        case when dpnd_paye_rltn like '6%' then 'Mother or Father' else null end, " + 
			"        case when dpnd_paye_rltn like '7%' then 'Handicapped Child' else null end, " + 
			"        case when dpnd_paye_rltn like '8%' then 'Jurisdiction' else null end, " + 
			"        case when dpnd_paye_rltn like '9%' then 'Other' else null end) Relationship     " + 
			" from wcs_bpt_benefit_payment_frst " + 
			" join wcs_clt_seg5_dpnd_relation " + 
			" on wcs_clt_seg5_dpnd_relation.form_tran_nbr = wcs_bpt_benefit_payment_frst.bp_frst_id " + 
			"        AND wcs_clt_seg5_dpnd_relation.dpnd_paye_rltn IS NOT NULL " + 
			" where wcs_bpt_benefit_payment_frst.clm_tran_nbr= :clmTran )  t " + 
			" Group by Relationship";
	
	@Override
	public void setRelationCount(Long claimTranNbr, C20ReportModel c20Object) {
		Session newSession = null;
		try {
			newSession = getSession();
			
			Query query = newSession.createSQLQuery(SQL_FETCH_RELATION_COUNT);
			query.setParameter("clmTran", claimTranNbr);
			
			List<Object[]> relations = (List<Object[]>) query.list();
			if(!CollectionUtils.isEmpty(relations)) {
				for (Object[] relation : relations) {
					switch (nullCheck(relation[0])) {
					case "Son":
						c20Object.setSoncount(relation[1].toString());
						break;
					case "Son or Daugther":
						c20Object.setDaughtercount(relation[1].toString());
						break;
					case "Brother":
						c20Object.setBrothercount(relation[1].toString());
						break;
					case "Brother or Sister":
						c20Object.setSistercount(relation[1].toString());
						break;
					case "Handicapped Child":
						c20Object.setHandicappedchildcount(relation[1].toString());
						break;
					default:
						break;
					}
				}
			}

		} catch (Exception ex) {
			log.error(":getEmploymentClassCodeList => Unable to fetch state list: " + ex);
		} finally {
			closeSession(newSession);
		}
	}
	
	private final String  SQL_FETCH_CODES_BODY_NATUR_INJURY = 
			" SELECT B.IA_BODY_PART_DESC, C.NATR_OF_INJR_DESC, D.IA_SRCE_CAT_DESC  from TNC_CLT_INJURY_DETAIL A " + 
			" INNER JOIN TNC_CLT_IAIABC_BODY_PART B ON A.INJR_BODY_PART_ID = B.IA_BODY_PART_ID " + 
			" INNER JOIN TNC_CLT_NATURE_OF_INJURY C ON A.NATR_OF_INJR = C.NATR_OF_INJR_ID " + 
			" INNER JOIN TNC_CLT_IAIABC_SOURCE_CAT D ON A.IA_SRCE_CAT_ID = D.IA_SRCE_CAT_ID " + 
			" where A.CLM_TRAN_NBR = :clmTran  " + 
			" Order By A.DTE_LAST_UPDT DESC Fetch First Row ONLY";
	
	@Override
	public void setBodPartAndNatureOfInjury(Long claimTranNbr, C20ReportModel c20Object) {
		Session newSession = null;
		try {
			newSession = getSession();
			
			Query query = newSession.createSQLQuery(SQL_FETCH_CODES_BODY_NATUR_INJURY);
			query.setParameter("clmTran", claimTranNbr);
			
			List<Object[]> rows = (List<Object[]>) query.list();
			if(!CollectionUtils.isEmpty(rows)) {
				Object[] row = rows.get(0);
				c20Object.setBodyPartId(nullCheck(row[0]));
				c20Object.setNatureOfInjuryId(nullCheck(row[1]));
				c20Object.setCauseofinjury(nullCheck(row[2]));
			}

		} catch (Exception ex) {
			log.error(":getEmploymentClassCodeList => Unable to fetch state list: " + ex);
		} finally {
			closeSession(newSession);
		}
	}
	
	private static final String SQL_GET_COUNTY_NAME_BY_CODE = "select CNTY_NME from TNC_EMT_COUNTY WHERE CNTY_CDE = :code ";
	
	@Override
	public String getCountyNameByCode(Integer countyCode) {
		Session newSession = null;
		try {
			newSession = getSession();
			
			Query query = newSession.createSQLQuery(SQL_GET_COUNTY_NAME_BY_CODE);
			query.setParameter("code", countyCode);
			
			List<Object> rows = (List<Object>) query.list();
			if(!CollectionUtils.isEmpty(rows)) {
				return nullCheck(rows.get(0));
			}

		} catch (Exception ex) {
			log.error(":getEmploymentClassCodeList => Unable to fetch state list: " + ex);
		} finally {
			closeSession(newSession);
		}
		
		return "";

	}
}

