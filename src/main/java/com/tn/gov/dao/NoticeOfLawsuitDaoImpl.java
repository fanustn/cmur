/**
 * 
 */
package com.tn.gov.dao;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.context.annotation.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.entity.NoticeOfLawsuitEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.AttorneyFirmMaster;
import com.tn.gov.model.AttorneyMaster;
import com.tn.gov.model.EmployerAddress;
import com.tn.gov.model.EmployerMaster;
import com.tn.gov.model.NoticeOfLawsuit;
import com.tn.gov.model.coverage.TPAMasterAddress;
import com.tn.gov.model.coverage.CarrierAddress;
import com.tn.gov.model.coverage.CarrierMaster;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

/**
 * @author cg10947
 *
 */
@Repository("lawsuitDao")
@Transactional
public class NoticeOfLawsuitDaoImpl extends CustomHibernateDaoSupport implements NoticeOfLawsuitDao {

	private static final Logger log = LogManager.getLogger(NoticeOfLawsuitDaoImpl.class);
	/*
	 * @Autowired private MessagesUtil messageUtil;
	 * @Autowired 
	 * changed 29.07.25
	 * @Lazy private CourtOrderDao courtOrderDao;
	 */
	private final MessagesUtil messageUtil;
	private final CourtOrderDao courtOrderDao;
	public NoticeOfLawsuitDaoImpl (MessagesUtil messageUtil, @Lazy CourtOrderDao courtOrderDao ) {
		this.courtOrderDao = courtOrderDao;
		this.messageUtil = messageUtil;
	}
	
	
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	@Override
	public List<NoticeOfLawsuit> getLawsuitSearchList(NoticeOfLawsuit lawsuit) throws ApplicationException {
		List<NoticeOfLawsuit> lawsuitList = null;
		Session newSession = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getLawsuitSearchList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT INJURY.CLM_TRAN_NBR,INJURY.ST_FILE_NBR,INJURY.ST_FILE_YR,INJURY.EMPL_SSN ,"
					+ " INJURY.DTE_OF_INJR,INJURY.EMPL_FRST_NME, INJURY.EMPL_MID_INIT ,INJURY.EMPL_LAST_NME,  C.SECURITY_ID  "
					+ " FROM TNC_CLT_INJURY INJURY " + 
					" LEFT OUTER JOIN TNC_CLT_CLAIMANT C on INJURY.CLMNT_ID = C.CLMNT_ID ");
			lawsuitList = new ArrayList<NoticeOfLawsuit>();
			StringBuilder sbQueryWhere = new StringBuilder();

			if (lawsuit.getClaimTranNumber() != null) {
				sbQueryWhere.append(" INJURY.CLM_TRAN_NBR = " + lawsuit.getClaimTranNumber() + " ");
			}
			if (lawsuit.getStateFileNumber() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" INJURY.ST_FILE_NBR = " + lawsuit.getStateFileNumber() + " ");
			}
			if(lawsuit.getSecurityId() != null && !lawsuit.getSecurityId().equalsIgnoreCase("null") && lawsuit.getSecurityId() != ""){
				if(sbQueryWhere.length()!=0){
					sbQueryWhere.append(" and ");
				}
				sbQueryWhere.append(" C.SECURITY_ID LIKE '%"+lawsuit.getSecurityId()+"%' ");
			}
			if (lawsuit.getStateFileYear() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" INJURY.ST_FILE_YR = " + lawsuit.getStateFileYear() + " ");
			}

			if (lawsuit.getEmployeeSsn() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" INJURY.EMPL_SSN LIKE '%" + lawsuit.getEmployeeSsn() + "%' ");
			}

			if (lawsuit.getEmployeeFirstName() != null && !lawsuit.getEmployeeFirstName().equalsIgnoreCase("null")
					&& lawsuit.getEmployeeFirstName() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(
						" (UPPER(INJURY.EMPL_FRST_NME) LIKE UPPER('%" + lawsuit.getEmployeeFirstName() + "%') )");
			}
			if (lawsuit.getEmployeeMiddleInitital() != null
					&& !lawsuit.getEmployeeMiddleInitital().equalsIgnoreCase("null")
					&& lawsuit.getEmployeeMiddleInitital() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(
						" (UPPER(INJURY.EMPL_MID_INIT) LIKE UPPER('%" + lawsuit.getEmployeeMiddleInitital() + "%')) ");
			}

			if (lawsuit.getEmployeeLastName() != null && !lawsuit.getEmployeeLastName().equalsIgnoreCase("null")
					&& lawsuit.getEmployeeLastName() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(
						" (UPPER(INJURY.EMPL_LAST_NME) LIKE UPPER('%" + lawsuit.getEmployeeLastName() + "%')) ");
			}

			if (lawsuit.getDateOfInjury() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" TO_CHAR(INJURY.DTE_OF_INJR,'mm-dd-yyyy') = '"
						+ format.format(lawsuit.getDateOfInjury()) + "' ");
			}

			if (sbQueryWhere.length() != 0) {
				sbQuery.append(" WHERE ");
				sbQuery.append(sbQueryWhere);
				sbQuery.append(" FETCH FIRST 100 ROWS ONLY ");
			}

			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			List<Object[]> lawsuitDtlObjects = (List<Object[]>) query.list();
			for (Object[] object : lawsuitDtlObjects) {
				NoticeOfLawsuit lawsuitDtl = new NoticeOfLawsuit();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					lawsuitDtl.setClaimTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					lawsuitDtl.setStateFileNumber(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					lawsuitDtl.setStateFileYear(Integer.parseInt(TnCompUtil.nullCheck(object[2])));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					lawsuitDtl.setEmployeeSsn(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				if (object[4] != null) {
					lawsuitDtl.setDateOfInjury((Date) object[4]);
				}
				lawsuitDtl.setEmployeeFirstName(TnCompUtil.nullCheck(object[5]));
				lawsuitDtl.setEmployeeMiddleInitital(TnCompUtil.nullCheck(object[6]));
				lawsuitDtl.setEmployeeLastName(TnCompUtil.nullCheck(object[7]));
				lawsuitDtl.setSecurityId(TnCompUtil.nullCheck(object[8]));
				lawsuitList.add(lawsuitDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::getLawsuitSearchList => Unable to fetch lawsuitSearchList: " + ex);
			throw new ApplicationException(messageUtil.message("lawsuitSearch.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return lawsuitList;

	}

	public List<NoticeOfLawsuit> getLawsuitList(NoticeOfLawsuit lawsuit) throws ApplicationException {
		List<NoticeOfLawsuit> lawsuitList = null;
		Session newSession = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getLawsuitList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT LAWST.LAWST_ID,LAWST.DCKT_NBR ,LAWST.LAWST_FILE_DTE, "
					+ " LAWST.ST_RCV_DTE FROM TNC_CLT_LAWST LAWST WHERE LAWST.CLM_TRAN_NBR =:claimTranNumber  ");
			lawsuitList = new ArrayList<NoticeOfLawsuit>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString()).setLong("claimTranNumber",
					lawsuit.getClaimTranNumber());
			List<Object[]> lawsuitDtlObjects = (List<Object[]>) query.list();
			for (Object[] object : lawsuitDtlObjects) {
				NoticeOfLawsuit lawsuitDtl = new NoticeOfLawsuit();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					lawsuitDtl.setLawsuitId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				lawsuitDtl.setDocketNumber(TnCompUtil.nullCheck(object[1]));

				if (object[2] != null) {
					lawsuitDtl.setLawSuitFileDate((Date) object[2]);
				}
				if (object[3] != null) {
					lawsuitDtl.setStRcvDt((Date) object[3]);
				}
				lawsuitDtl.setDateOfInjury(lawsuit.getDateOfInjury());
				lawsuitDtl.setStateFileNumber(lawsuit.getStateFileNumber());
				lawsuitDtl.setStateFileYear(lawsuit.getStateFileYear());
				lawsuitDtl.setEmployeeSsn(lawsuit.getEmployeeSsn());
				lawsuitDtl.setClaimTranNumber(lawsuit.getClaimTranNumber());
				lawsuitDtl.setAction("Edit");
				lawsuitList.add(lawsuitDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::getLawsuitList => Unable to fetch lawsuitList: " + ex);
			throw new ApplicationException(messageUtil.message("lawsuit.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return lawsuitList;

	}

	public NoticeOfLawsuit getLawsuitDtl(NoticeOfLawsuit lawsuit) throws ApplicationException {
		Session newSession = null;
		Query query = null;
		StringBuilder sbQuery = new StringBuilder();
		NoticeOfLawsuit lawsuitDtl = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getLawsuitDtl");

			sbQuery.append(
					" SELECT INJURY.ST_FILE_NBR,INJURY.ST_FILE_YR,INJURY.DTE_OF_INJR,INJURY.INSR_CLM_NBR,INJURY.EMPR_ADDR_ID,INJURY.EMPR_ID,"
							+ " INJURY.CARR_ADDR_ID,INJURY.CARR_ID,INJURY.TPA_ADDR_ID,INJURY.TPA_ID,INJURY.CLM_SRCE, INJURY.CLMNT_ID, "
							+ " CLMNT.CLMNT_SSN,CLMNT.CLMNT_FRST_NME,CLMNT.CLMNT_MID_INIT,CLMNT.CLMNT_LAST_NME,CLMNT.CLMNT_ADDR1, "
							+ " CLMNT.CLMNT_ADDR2,CLMNT.CLMNT_CTY,CLMNT.CLMNT_ST_CDE ,CLMNT.CLMNT_ZIP1,CLMNT.CLMNT_ZIP2,CLMNT.CLMNT_CNTY ,"
							+ " EMPLYR.FEIN,NTLG.FORM_TRAN_NBR,EMPLYR.EMPR_NME,CARR.CARR_NME,TPA.THRD_PARTY_ADM_NME,CARR.CARR_FEIN,"
							+ " TPA.THRD_PARTY_ADM_FEIN,ATTY.LIC_NBR AS ATTYLIC,LAWST.ATTY_ID,LAWST.ATTY_FIRM_ID,ATTY.ATTY_ADDR1 AS ATTYADDR1,"
							+ " ATTY.ATTY_ADDR2 AS ATTYADDR2,ATTY.ATTY_CTY AS ATTYCITY,ATTY.ATTY_ST AS ATTYST, "
							+ " ATTY.ATTY_ZIP1 AS ATTYZIP1,ATTY.ATTY_ZIP2 AS ATTYZIP2,SIFATTY.LIC_NBR AS SIFATTYLIC,"
							+ " LAWST.SEC_INJR_FUND_ATTY,SIFATTY.ATTY_ADDR1 AS SIFATTYADDR1, SIFATTY.ATTY_ADDR2 AS SIFATTYADDR2,"
							+ " SIFATTY.ATTY_CTY AS SIFATTYCITY, SIFATTY.ATTY_ST AS SIFATTYST,SIFATTY.ATTY_ZIP1 AS SIFATTYZIP1, "
							+ " SIFATTY.ATTY_ZIP2 AS SIFATTYZIP2,LAWST.DSBL_DTE,LAWST.PTTN,LAWST.MTTR_DSPT,LAWST.LAWST_FILE_DTE, "
							+ " LAWST.CNTY,LAWST.CT_ID,LAWST.DCKT_NBR,LAWST.DTE_SEC_INJR_SMNS_RCV,LAWST.DTE_SMNS_FILE_CT,"
							+ " LAWST.CMPLN_DOCS_RCV,LAWST.C28_DTE,LAWST.ST_RCV_DTE,LAWST.LAWST_ID, atty.atty_nme "
							+ " FROM TNC_CLT_INJURY  INJURY "
							+ " LEFT OUTER JOIN TNC_CLT_LAWST LAWST ON INJURY.CLM_TRAN_NBR = LAWST.CLM_TRAN_NBR "
							+ " LEFT OUTER JOIN TNC_EMT_EMPLOYER EMPLYR ON EMPLYR.EMPR_ID = INJURY.EMPR_ID "
							+ "	LEFT OUTER JOIN TNC_CLT_CLAIMANT CLMNT ON CLMNT.CLMNT_ID = INJURY.CLMNT_ID "
							+ " LEFT OUTER JOIN TNC_COT_CARRIER CARR ON CARR.CARR_ID = INJURY.CARR_ID "
							+ " LEFT OUTER JOIN TNC_COT_TPA TPA ON TPA.THRD_PARTY_ADM_ID = INJURY.TPA_ID "
							+ " LEFT OUTER JOIN TNC_CLT_NOTE_LOG  NTLG ON NTLG.CLM_TRAN_NBR = LAWST.CLM_TRAN_NBR "
							+ " LEFT OUTER JOIN TNC_CLT_ATTORNEY ATTY ON ATTY.ATTY_ID = LAWST.ATTY_ID "
							+ " LEFT OUTER JOIN TNC_CLT_ATTORNEY SIFATTY ON SIFATTY.ATTY_ID = LAWST.SEC_INJR_FUND_ATTY ");

			if (lawsuit.getLawsuitId() != null) {
				sbQuery.append(" WHERE NTLG.FORM_TYP ='C28' AND LAWST.LAWST_ID = " + lawsuit.getLawsuitId()
						+ " AND INJURY.CLM_TRAN_NBR =:claimTranNumber ");
			} else {
				sbQuery.append(" WHERE INJURY.CLM_TRAN_NBR =:claimTranNumber");
			}
			newSession = getSession();
			newSession.beginTransaction();
			query = newSession.createSQLQuery(sbQuery.toString()).setLong("claimTranNumber",
					lawsuit.getClaimTranNumber());
			List<Object[]> lawsuitDtlObjs = (List<Object[]>) query.list();
			for (Object[] object : lawsuitDtlObjs) {
				lawsuitDtl = new NoticeOfLawsuit();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					lawsuitDtl.setStateFileNumber(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					lawsuitDtl.setStateFileYear(Integer.parseInt(TnCompUtil.nullCheck(object[1])));
				}
				if (object[2] != null) {
					lawsuitDtl.setDateOfInjury((Date) object[2]);
				}
				lawsuitDtl.setInsurerClaimNumber(TnCompUtil.nullCheck(object[3]));
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					lawsuitDtl.setEmprAddrId(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					lawsuitDtl.setEmprId(Long.parseLong(TnCompUtil.nullCheck(object[5])));
					List<EmployerAddress> emprAddressList = new ArrayList<EmployerAddress>();
					emprAddressList = getAddressListByEmployerId(lawsuitDtl.getEmprId());
					for (EmployerAddress emprAddr : emprAddressList) {
						if (TnCompUtil.nullCheck(emprAddr.getAddressId()).trim().length() > 0
								&& TnCompUtil.nullCheck(lawsuitDtl.getEmprAddrId()).trim().length() > 0
								&& emprAddr.getAddressId().compareTo(lawsuitDtl.getEmprAddrId()) == 0) {
							emprAddr.setSelected(true);
						} else {
							emprAddr.setSelected(false);
						}
					}
					lawsuitDtl.setEmprAddressList(emprAddressList);

				}

				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					lawsuitDtl.setCarrAddressId(Long.parseLong(TnCompUtil.nullCheck(object[6])));
				}

				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					lawsuitDtl.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[7])));
					List<CarrierAddress> carrierAddressList = new ArrayList<CarrierAddress>();
					carrierAddressList = getAddressListByCarrierId(lawsuitDtl.getCarrierId());
					for (CarrierAddress carrAddr : carrierAddressList) {
						if (TnCompUtil.nullCheck(carrAddr.getCarrierAddrId()).trim().length() > 0
								&& TnCompUtil.nullCheck(lawsuitDtl.getCarrAddressId()).trim().length() > 0
								&& carrAddr.getCarrierAddrId().compareTo(lawsuitDtl.getCarrAddressId()) == 0) {
							carrAddr.setSelected(true);
						} else {
							carrAddr.setSelected(false);
						}
					}
					lawsuitDtl.setCarrierAddressList(carrierAddressList);
				}

				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					lawsuitDtl.setTpaAddressId(Long.parseLong(TnCompUtil.nullCheck(object[8])));
				}

				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					lawsuitDtl.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[9])));
					List<TPAMasterAddress> tpaAddressList = new ArrayList<TPAMasterAddress>();
					tpaAddressList = getAddressListByTpaId(lawsuitDtl.getTpaId());
					for (TPAMasterAddress tpaAddr : tpaAddressList) {
						if (TnCompUtil.nullCheck(tpaAddr.getAddressId()).trim().length() > 0
								&& TnCompUtil.nullCheck(lawsuitDtl.getTpaAddressId()).trim().length() > 0
								&& tpaAddr.getAddressId().compareTo(lawsuitDtl.getTpaAddressId()) == 0) {
							tpaAddr.setSelected(true);
						} else {
							tpaAddr.setSelected(false);
						}
					}
					lawsuitDtl.setTpaAddressList(tpaAddressList);
				}

				lawsuitDtl.setSourceFrom(TnCompUtil.nullCheck(object[10]));

				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					lawsuitDtl.setClaimantId(Long.parseLong(TnCompUtil.nullCheck(object[11])));
				}
				lawsuitDtl.setClaimantSsn(TnCompUtil.nullCheck(object[12]));
				lawsuitDtl.setClmntFirstName(TnCompUtil.nullCheck(object[13]));
				lawsuitDtl.setClmntMiddleInit(TnCompUtil.nullCheck(object[14]));
				lawsuitDtl.setClmntLastName(TnCompUtil.nullCheck(object[15]));
				lawsuitDtl.setClmntAddr1(TnCompUtil.nullCheck(object[16]));
				lawsuitDtl.setClmntAddr2(TnCompUtil.nullCheck(object[17]));
				lawsuitDtl.setClmntCity(TnCompUtil.nullCheck(object[18]));
				lawsuitDtl.setClmntStateCode(TnCompUtil.nullCheck(object[19]));
				if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
					lawsuitDtl.setClmntZip1(Long.parseLong(TnCompUtil.nullCheck(object[20])));
				}
				if (TnCompUtil.nullCheck(object[21]).trim().length() > 0) {
					lawsuitDtl.setClmntZip2(Long.parseLong(TnCompUtil.nullCheck(object[21])));
				}
				lawsuitDtl.setClmntCounty(TnCompUtil.nullCheck(object[22]));
				lawsuitDtl.setEmprFein(TnCompUtil.nullCheck(object[23]));

				if (TnCompUtil.nullCheck(object[24]).trim().length() > 0) {
					lawsuitDtl.setFormTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[24])));
				}
				lawsuitDtl.setEmprName(TnCompUtil.nullCheck(object[25]));
				lawsuitDtl.setCarrName(TnCompUtil.nullCheck(object[26]));
				lawsuitDtl.setTpaName(TnCompUtil.nullCheck(object[27]));
				lawsuitDtl.setCarrFein(TnCompUtil.nullCheck(object[28]));
				lawsuitDtl.setTpaFein(TnCompUtil.nullCheck(object[29]));

				if (lawsuit.getAction() != null && lawsuit.getAction().equalsIgnoreCase("Edit")) {

					lawsuitDtl.setAttyLicNo(TnCompUtil.nullCheck(object[30]));
					if (TnCompUtil.nullCheck(object[31]).trim().length() > 0) {
						lawsuitDtl.setAttyId(Long.parseLong(TnCompUtil.nullCheck(object[31])));
					}
					if (TnCompUtil.nullCheck(object[32]).trim().length() > 0) {
						lawsuitDtl.setAttyFirmId(Long.parseLong(TnCompUtil.nullCheck(object[32])));
					}
					lawsuitDtl.setAttyAddress1(TnCompUtil.nullCheck(object[33]));
					lawsuitDtl.setAttyAddress2(TnCompUtil.nullCheck(object[34]));
					lawsuitDtl.setAttyCity(TnCompUtil.nullCheck(object[35]));
					lawsuitDtl.setAttyStateCode(TnCompUtil.nullCheck(object[36]));
					if (TnCompUtil.nullCheck(object[37]).trim().length() > 0) {
						lawsuitDtl.setAttyZip1(Integer.parseInt(TnCompUtil.nullCheck(object[37])));
					}
					if (TnCompUtil.nullCheck(object[38]).trim().length() > 0) {
						lawsuitDtl.setAttyZip2(Integer.parseInt(TnCompUtil.nullCheck(object[38])));
					}
					lawsuitDtl.setSifAttyLicNo(TnCompUtil.nullCheck(object[39]));
					if (TnCompUtil.nullCheck(object[40]).trim().length() > 0) {
						lawsuitDtl.setSifAttyId(Long.parseLong(TnCompUtil.nullCheck(object[40])));
					}
					lawsuitDtl.setSifAttyAddress1(TnCompUtil.nullCheck(object[41]));
					lawsuitDtl.setSifAttyAddress2(TnCompUtil.nullCheck(object[42]));
					lawsuitDtl.setSifAttyCity(TnCompUtil.nullCheck(object[43]));
					lawsuitDtl.setSifAttyStateCode(TnCompUtil.nullCheck(object[44]));
					if (TnCompUtil.nullCheck(object[45]).trim().length() > 0) {
						lawsuitDtl.setSifAttyZip1(Integer.parseInt(TnCompUtil.nullCheck(object[45])));
					}
					if (TnCompUtil.nullCheck(object[46]).trim().length() > 0) {
						lawsuitDtl.setSifAttyZip2(Integer.parseInt(TnCompUtil.nullCheck(object[46])));
					}
					if (object[47] != null) {
						lawsuitDtl.setDisableDate((Date) object[47]);
					}
					lawsuitDtl.setPetitioner(TnCompUtil.nullCheck(object[48]));
					lawsuitDtl.setMttrDspt(TnCompUtil.nullCheck(object[49]));
					if (object[50] != null) {
						lawsuitDtl.setLawSuitFileDate((Date) object[50]);
					}
					if (TnCompUtil.nullCheck(object[51]).trim().length() > 0) {
						lawsuitDtl.setLawsuitCounty(Long.parseLong(TnCompUtil.nullCheck(object[51])));
					}
					if (TnCompUtil.nullCheck(object[52]).trim().length() > 0) {
						lawsuitDtl.setCourtId(Long.parseLong(TnCompUtil.nullCheck(object[52])));
					}
					lawsuitDtl.setDocketNumber(TnCompUtil.nullCheck(object[53]));

					if (object[54] != null) {
						lawsuitDtl.setDateSecInjurySMNSReceived((Date) object[54]);
					}
					if (object[55] != null) {
						lawsuitDtl.setDateSMNSFileCt((Date) object[55]);
					}
					if (TnCompUtil.nullCheck(object[56]).trim().length() > 0) {
						lawsuitDtl.setComplnDocsRcvd(Integer.parseInt(TnCompUtil.nullCheck(object[56])));
					}
					if (object[57] != null) {
						lawsuitDtl.setC28Date((Date) object[57]);
					}
					if (object[58] != null) {
						lawsuitDtl.setStRcvDt((Date) object[58]);
					}
					if (TnCompUtil.nullCheck(object[59]).trim().length() > 0) {
						lawsuitDtl.setLawsuitId(Long.parseLong(TnCompUtil.nullCheck(object[59])));
					}
					if (TnCompUtil.nullCheck(object[60]).trim().length() > 0) {
						lawsuitDtl.setAttyName(TnCompUtil.nullCheck(object[60]));
					}
				}
				if (lawsuitDtl.getLawsuitId() != null) {
					lawsuitDtl.setAction("Edit");
				}
				lawsuitDtl.setClaimTranNumber(lawsuit.getClaimTranNumber());
				lawsuitDtl.setEmployeeSsn(lawsuit.getEmployeeSsn());
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::getLawsuitDtl => Unable to fetch lawsuitDtl: " + ex);
			throw new ApplicationException(messageUtil.message("lawsuitDtl.retrive.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return lawsuitDtl;
	}

	public NoticeOfLawsuitEntity saveOrUpdateLawsuitDtl(NoticeOfLawsuitEntity lawsuitEntity)
			throws ApplicationException {

		Session newSession = null;
		String seqName = "TNC_CLT_LAWST_SEQ";
		try {
			log.info("NoticeOfLawsuitDaoImpl::saveOrUpdateLawsuitDtl");
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			if (lawsuitEntity.getLawsuitId() == null) {
				lawsuitEntity.setLawsuitId(courtOrderDao.getNewSequenceId(seqName));
				lawsuitEntity.setCreatedDate(newDate);
				lawsuitEntity.setLastUpdatedBy(lawsuitEntity.getUserId());
				lawsuitEntity.setLastUpdatedDate(newDate);
				newSession.save(lawsuitEntity);
			} else {
				StringBuilder sb = new StringBuilder();
				sb.append("update TNC_CLT_LAWST SET ");
				if (lawsuitEntity.getPetitioner() != null)
					sb.append(" PTTN =:petitioner,");
				if (lawsuitEntity.getMttrDspt() != null)
					sb.append(" MTTR_DSPT =:mttrDspt,");
				if (lawsuitEntity.getDateSecInjurySMNSReceived() != null)
					sb.append(" DTE_SEC_INJR_SMNS_RCV =:dateSecInjurySMNSReceived,");
				if (lawsuitEntity.getComplnDocsRcvd() != null)
					sb.append(" CMPLN_DOCS_RCV =:complnDocsRcvd,");
				if (lawsuitEntity.getDateSMNSFileCt() != null) {
					sb.append(" DTE_SMNS_FILE_CT =:dateSMNSFileCt,");
				}
				if (lawsuitEntity.getStRcvDt() != null) {
					sb.append(" ST_RCV_DTE =:stRcvDt,");
				}
				if (lawsuitEntity.getC28Date() != null)
					sb.append(" C28_DTE =:c28Date,");
				if (lawsuitEntity.getLawSuitFileDate() != null)
					sb.append(" LAWST_FILE_DTE =:lawSuitFileDate,");
				if (lawsuitEntity.getCounty() != null)
					sb.append(" CNTY =:county,");
				if (lawsuitEntity.getCtId() != null)
					sb.append(" CT_ID =:courtId,");
				if (lawsuitEntity.getDocketNumber() != null)
					sb.append(" DCKT_NBR =:docketNumber,");
				if (lawsuitEntity.getClaimTranNumber() != null) {
					sb.append(" CLM_TRAN_NBR =:claimTranNumber,");
				}
				if (lawsuitEntity.getAttorneyId() != null) {
					sb.append(" ATTY_ID =:attyId,");
				}
				if (lawsuitEntity.getAttorneyFirmId() != null) {
					sb.append(" ATTY_FIRM_ID =:attyFirmId,");
				}
				if (lawsuitEntity.getDisableDate() != null) {
					sb.append(" DSBL_DTE =:disableDate,");
				}
				sb.append(" USERID=:userId, ");
				sb.append(" DTE_CRTE=:createdDate, ");
				sb.append(" LAST_UPDT_BY=:lastUpdatedBy, ");
				sb.append(" DTE_LAST_UPDT=:lastUpdatedDate ");
				if (lawsuitEntity.getLawsuitId() != null)
					sb.append(" where LAWST_ID = :lawsuitId");
				Query query = newSession.createSQLQuery(sb.toString());
				if (lawsuitEntity.getPetitioner() != null)
					query.setString("petitioner", lawsuitEntity.getPetitioner());
				if (lawsuitEntity.getMttrDspt() != null)
					query.setString("mttrDspt", lawsuitEntity.getMttrDspt());
				if (lawsuitEntity.getDateSecInjurySMNSReceived() != null)
					query.setDate("dateSecInjurySMNSReceived", lawsuitEntity.getDateSecInjurySMNSReceived());
				if (lawsuitEntity.getComplnDocsRcvd() != null)
					query.setInteger("complnDocsRcvd", lawsuitEntity.getComplnDocsRcvd());
				if (lawsuitEntity.getDateSMNSFileCt() != null)
					query.setDate("dateSMNSFileCt", lawsuitEntity.getDateSMNSFileCt());
				if (lawsuitEntity.getStRcvDt() != null)
					query.setDate("stRcvDt", lawsuitEntity.getStRcvDt());
				if (lawsuitEntity.getC28Date() != null)
					query.setDate("c28Date", lawsuitEntity.getC28Date());
				if (lawsuitEntity.getLawSuitFileDate() != null)
					query.setDate("lawSuitFileDate", lawsuitEntity.getLawSuitFileDate());
				if (lawsuitEntity.getCounty() != null)
					query.setLong("county", lawsuitEntity.getCounty());
				if (lawsuitEntity.getCtId() != null)
					query.setLong("courtId", lawsuitEntity.getCtId());
				if (lawsuitEntity.getDocketNumber() != null)
					query.setString("docketNumber", lawsuitEntity.getDocketNumber());
				if (lawsuitEntity.getClaimTranNumber() != null)
					query.setLong("claimTranNumber", lawsuitEntity.getClaimTranNumber());
				if (lawsuitEntity.getAttorneyId() != null)
					query.setLong("attyId", lawsuitEntity.getAttorneyId());
				if (lawsuitEntity.getAttorneyFirmId() != null)
					query.setLong("attyFirmId", lawsuitEntity.getAttorneyFirmId());
				if (lawsuitEntity.getDisableDate() != null)
					query.setDate("disableDate", lawsuitEntity.getDisableDate());
				query.setString("userId", "CG10947");
				query.setDate("createdDate", newDate);
				query.setString("lastUpdatedBy", "CG10947");
				query.setDate("lastUpdatedDate", newDate);
				if (lawsuitEntity.getLawsuitId() != null)
					query.setLong("lawsuitId", lawsuitEntity.getLawsuitId());
				query.executeUpdate();
			}
			newSession.getTransaction().commit();
			lawsuitEntity.setAction("Edit");
		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::updateLawsuitDtl => Unable to update Lawsuit : " + ex);
			throw new ApplicationException(messageUtil.message("lawsuit.update.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return lawsuitEntity;
	}

	public List<CarrierMaster> getCarrierMasterList() throws ApplicationException {
		List<CarrierMaster> carrierMasterList = new ArrayList<CarrierMaster>();
		Session newSession = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getCarrierMasterList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT CARRIER.CARR_ID,CARRIER.CARR_NME  FROM TNC_COT_CARRIER CARRIER "
					+ "	WHERE (CARRIER.STA = 1 ) OR (CARRIER.STA = 2  AND EXISTS (  "
					+ " SELECT INACTCARRIER.CARR_ID   FROM TNC_COT_INACTIVE_CARRIER INACTCARRIER "
					+ "	WHERE INACTCARRIER.CARR_ID = CARRIER.CARR_ID  AND INACTCARRIER.EFCT_DTE > SYSDATE )) ");

			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> carrierObjects = (List<Object[]>) query.list();

			for (Object[] object : carrierObjects) {
				CarrierMaster carrier = new CarrierMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					carrier.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				carrier.setCarrierName(TnCompUtil.nullCheck(object[1]));
				carrierMasterList.add(carrier);
			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::getCarrierMasterList => Unable to fetch carrierMasterList: " + ex);
			throw new ApplicationException(messageUtil.message("carrierMasterList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return carrierMasterList;
	}

	public List<AttorneyFirmMaster> getAttorneyFirmMasterList() throws ApplicationException {
		List<AttorneyFirmMaster> attyFirmMasterList = new ArrayList<AttorneyFirmMaster>();
		Session newSession = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getCarrierMasterList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT ATTYFIRM.ATTY_FIRM_ID, ATTYFIRM.ATTY_FIRM_NME FROM TNC_CLT_ATTORNEY_FIRM ATTYFIRM");

			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> carrierObjects = (List<Object[]>) query.list();

			for (Object[] object : carrierObjects) {
				AttorneyFirmMaster attyFirm = new AttorneyFirmMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					attyFirm.setFirmId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				attyFirm.setFirmName(TnCompUtil.nullCheck(object[1]));
				attyFirmMasterList.add(attyFirm);
			}

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::getAttorneyFirmMasterList => Unable to fetch attyFirmMasterList: " + ex);
			throw new ApplicationException(messageUtil.message("attyFirmMasterList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return attyFirmMasterList;
	}

	public List<TPAMasterAddress> getAddressListByTpaId(Long tpaId) throws ApplicationException {
		Session newSession = getSession();

		List<TPAMasterAddress> tpaAddressList = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getAddressListByTpaId");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT THRD_PARTY_ADDR_ID , STR1 , STR2 , ST_CDE, CNTY_CDE, CTY_NME, ZIP1, ZIP2 "
					+ " FROM TNC_COT_TPA_ADDRESS ");
			sbQuery.append(" WHERE THRD_PARTY_ADM_ID = " + tpaId + " AND CLOS_DTE IS NULL");

			tpaAddressList = new ArrayList<TPAMasterAddress>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				TPAMasterAddress tpaAddress = new TPAMasterAddress();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					tpaAddress.setAddressId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					tpaAddress.setStreet1(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					tpaAddress.setStreet2(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					tpaAddress.setStateCode(TnCompUtil.nullCheck(object[3]));
				}
				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					tpaAddress.setCountyCode(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					tpaAddress.setCityName(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					tpaAddress.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					tpaAddress.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[7])));
				}

				tpaAddressList.add(tpaAddress);
			}
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("NoticeOfLawsuitDaoImpl::getAddressListByTpaId => Unable to fetch TPA Address list ", e);
			throw new ApplicationException(messageUtil.message("addressListByTpaId.fetch.error"));
		} finally {
			closeSession(newSession);
		}
		return tpaAddressList;
	}

	public List<EmployerAddress> getAddressListByEmployerId(Long emprId) throws ApplicationException {
		Session newSession = getSession();
		List<EmployerAddress> emprAddressList = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getAddressListByEmployerId");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT EADD.ADDR_ID,EADD.STR1,EADD.STR2,EADD.ST_CDE,EADD.CNTY_CDE,CT.CNTY_NME, "
					+ " EADD.CTY_NME, EADD.ZIP1,EADD.ZIP2,EADD.OUT_CTRY_ADDR,EADD.PHNE "
					+ " FROM TNC_EMT_EMPLOYER_ADDRESS EADD "
					+ " LEFT OUTER JOIN TNC_EMT_COUNTY CT ON CT.CNTY_CDE = EADD.CNTY_CDE "
					+ " WHERE EADD.EMPR_ID = " + emprId + " AND EADD.CLOS_DTE IS NULL");

			emprAddressList = new ArrayList<EmployerAddress>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				EmployerAddress emprAddress = new EmployerAddress();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					emprAddress.setAddressId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					emprAddress.setAddress1(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					emprAddress.setAddress2(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					emprAddress.setStateCode(TnCompUtil.nullCheck(object[3]));
				}

				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					emprAddress.setCountyCode(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				emprAddress.setCountyName(TnCompUtil.nullCheck(object[5]));

				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					emprAddress.setCity(TnCompUtil.nullCheck(object[6]));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					emprAddress.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[7])));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					emprAddress.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[8])));
				}
				emprAddress.setOutOfCountryAddress(TnCompUtil.nullCheck(object[9]));
				emprAddress.setTelephone(TnCompUtil.nullCheck(object[10]));
				emprAddressList.add(emprAddress);

			}
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("NoticeOfLawsuitDaoImpl::getAddressListByEmployerId => Unable to fetch Employer Address list ",
					e);
			throw new ApplicationException(messageUtil.message("addressListByEmployerId.fetch.error"));
		} finally {
			closeSession(newSession);
		}
		return emprAddressList;
	}

	public List<CarrierAddress> getAddressListByCarrierId(Long carrId) throws ApplicationException {
		Session newSession = getSession();
		Date closeDate = null;
		List<CarrierAddress> carrierddressList = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getAddressListByCarrierId");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT CARR_ADDR_ID , STR1 , STR2 , ST_CDE, CNTY_CDE, CTY_NME, ZIP1, ZIP2 "
					+ " FROM TNC_COT_CARRIER_ADDRESS ");
			sbQuery.append(" WHERE CARR_ID = " + carrId + " AND CLOS_DTE IS NULL");

			carrierddressList = new ArrayList<CarrierAddress>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				CarrierAddress carrAddress = new CarrierAddress();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					carrAddress.setCarrierAddrId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					carrAddress.setStreet1(TnCompUtil.nullCheck(object[1]));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					carrAddress.setStreet2(TnCompUtil.nullCheck(object[2]));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					carrAddress.setStateCode(TnCompUtil.nullCheck(object[3]));
				}

				if (TnCompUtil.nullCheck(object[4]).trim().length() > 0) {
					carrAddress.setCountyCode(Long.parseLong(TnCompUtil.nullCheck(object[4])));
				}
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					carrAddress.setCityName(TnCompUtil.nullCheck(object[5]));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					carrAddress.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					carrAddress.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[7])));
				}

				carrierddressList.add(carrAddress);
			}
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("NoticeOfLawsuitDaoImpl::getAddressListByCarrierId => Unable to fetch Carrier Address list ", e);
			throw new ApplicationException(messageUtil.message("addressListByCarrierId.fetch.error"));
		} finally {
			closeSession(newSession);
		}
		return carrierddressList;
	}
 
	private final static String GETALLEMPLOYERS = new StringBuilder(
	" SELECT DISTINCT EMPR.EMPR_ID,EMPR.FEIN,EMPR.EMPR_NME,EMPR.BUS_TYP ")
	.append(" , BST.STA_DESC AS BSDESC, EMPR.OWNRSHP_TYP, OST.STA_DESC AS OWDESC  ")
	.append("  FROM TNC_EMT_EMPLOYER EMPR  ")
	.append(" INNER JOIN TNC_EMT_EMPLOYER_LOCATION LC ON EMPR.EMPR_ID = LC.EMPR_ID AND LC.ADDR_TYP= 3   ")
	.append(" LEFT JOIN TNC_GET_STATUS_DESC BST ON EMPR.BUS_TYP = BST.VAL  AND BST.TBL_NME = 'TNC_EMT_EMPLOYER' AND BST.COL_NME = 'BUS_TYP' ")
	.append("  LEFT JOIN TNC_GET_STATUS_DESC OST ON EMPR.OWNRSHP_TYP = OST.VAL  AND OST.TBL_NME = 'TNC_EMT_EMPLOYER' AND OST.COL_NME = 'OWNRSHP_TYP' ")
	.toString();
	private final static String GETEMPLOYERSBYFEIN = GETALLEMPLOYERS + 
					" WHERE TRIM(EMPR.FEIN) LIKE :FEIN order by EMPR.EMPR_NME";
	
	
	
	public List<EmployerMaster> getEmployersByFein(String fein) throws ApplicationException {
		Session newSession = null;
		EmployerMaster empr = null;
		List<EmployerMaster> emprsList = null;

		try {
			log.info("NoticeOfLawsuitDaoImpl::getEmployerByFein");
			/*StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					"SELECT EMPR.EMPR_ID,EMPR.FEIN,EMPR.EMPR_NME,EMPR.BUS_TYP,(SELECT  ST.STA_DESC FROM TNC_GET_STATUS_DESC ST "
							+ " WHERE ST.VAL = EMPR.BUS_TYP AND ST.TBL_NME = 'TNC_EMT_EMPLOYER' AND ST.COL_NME = 'BUS_TYP') AS BSDESC,"
							+ " EMPR.OWNRSHP_TYP,(SELECT  ST.STA_DESC FROM TNC_GET_STATUS_DESC ST WHERE ST.VAL = EMPR.OWNRSHP_TYP "
							+ " AND ST.TBL_NME = 'TNC_EMT_EMPLOYER' AND ST.COL_NME = 'OWNRSHP_TYP') AS OWDESC "
							+ " FROM TNC_EMT_EMPLOYER EMPR,TNC_EMT_EMPLOYER_LOCATION LC WHERE EMPR.EMPR_ID = LC.EMPR_ID  "
							+ " AND LC.ADDR_TYP= 3 AND TRIM(EMPR.FEIN) LIKE '%" + fein.trim() + "%'");
*/
			emprsList = new ArrayList<EmployerMaster>();
			newSession = getSession();
			Query query = null;
			if(!StringUtils.isEmpty(fein)) {
				query = newSession.createSQLQuery(GETEMPLOYERSBYFEIN)
					.setParameter("FEIN", "%" + fein.trim() + "%");
			} else {
				query = newSession.createSQLQuery(GETALLEMPLOYERS);
			}

			List<Object[]> sdfObjects = (List<Object[]>) query.list();

			for (Object[] object : sdfObjects) {
				empr = new EmployerMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					empr.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				empr.setFein(TnCompUtil.nullCheck(object[1]));
				empr.setEmployerName(TnCompUtil.nullCheck(object[2]));

				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					empr.setBusinessType(Integer.parseInt(TnCompUtil.nullCheck(object[3])));
				}
				empr.setBusinessDescription(TnCompUtil.nullCheck(object[4]));

				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					empr.setOwnershipType(Integer.parseInt(TnCompUtil.nullCheck(object[5])));
				}
				empr.setOwnershipTypeDesc(TnCompUtil.nullCheck(object[6]));
				emprsList.add(empr);
			}
		} catch (Exception e) {
			log.error("NoticeOfLawsuitDaoImpl::getEmployersByFein => Unable to fetch employer details ", e);
			throw new ApplicationException(messageUtil.message("employers.fetch.error"));
		} finally {
			closeSession(newSession);
		}
		return emprsList;
	}

	public AttorneyMaster getAttorneyById(Long attorneyId) throws ApplicationException {
		Session newSession = getSession();
		Date closeDate = null;
		AttorneyMaster atty = null;
		List<AttorneyMaster> attyList = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::getEmployerByFein");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(
					"SELECT LIC_NBR , ATTY_ADDR1 , ATTY_ADDR2, ATTY_CTY,ATTY_ST,ATTY_ZIP1,ATTY_ZIP2  FROM TNC_CLT_ATTORNEY ");
			sbQuery.append(" WHERE ATTY_ID = '" + attorneyId + "' ");

			attyList = new ArrayList<AttorneyMaster>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> attyObjects = (List<Object[]>) query.list();

			for (Object[] object : attyObjects) {
				atty = new AttorneyMaster();

				atty.setLicNumber(TnCompUtil.nullCheck(object[0]));
				atty.setAddress1(TnCompUtil.nullCheck(object[1]));
				atty.setAddress2(TnCompUtil.nullCheck(object[2]));
				atty.setCity(TnCompUtil.nullCheck(object[3]));
				atty.setStateCode(TnCompUtil.nullCheck(object[4]));
				if (TnCompUtil.nullCheck(object[5]).trim().length() > 0) {
					atty.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[5])));
				}
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					atty.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[6])));
				}

				attyList.add(atty);
			}

			if (attyList != null && attyList.size() > 0) {
				atty = attyList.get(0);
			}
			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("NoticeOfLawsuitDaoImpl::getAttorneyById => Unable to fetch attorney ", e);
			throw new ApplicationException(messageUtil.message("atty.fetch.error"));
		} finally {
			closeSession(newSession);
		}
		return atty;
	}

	public AttorneyMaster getAttorneyByLicNo(String licNo) throws ApplicationException {
		Session newSession = getSession();
		AttorneyMaster atty = null;
		List<AttorneyMaster> attyList = null;

		try {
			log.info("NoticeOfLawsuitDaoImpl::getAttorneyByLicNo");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT ATTY.ATTY_ID , ATTY.ATTY_NME , ATTY.ATTY_ADDR1,ATTY.ATTY_ADDR2, "
					+ " ATTY.ATTY_CTY,ATTY.ATTY_ST,ATTY.ATTY_ZIP1,ATTY.ATTY_ZIP2 "
					+ " FROM TNC_CLT_ATTORNEY ATTY WHERE LIC_NBR = '" + licNo + "' ");

			attyList = new ArrayList<AttorneyMaster>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());

			List<Object[]> attyObjects = (List<Object[]>) query.list();

			for (Object[] object : attyObjects) {
				atty = new AttorneyMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					atty.setAttorneyId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				atty.setAttorneyName(TnCompUtil.nullCheck(object[1]));

				atty.setAddress1(TnCompUtil.nullCheck(object[2]));
				atty.setAddress2(TnCompUtil.nullCheck(object[3]));
				atty.setCity(TnCompUtil.nullCheck(object[4]));
				atty.setStateCode(TnCompUtil.nullCheck(object[5]));
				if (TnCompUtil.nullCheck(object[6]).trim().length() > 0) {
					atty.setZip1(Integer.parseInt(TnCompUtil.nullCheck(object[6])));
				}
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					atty.setZip2(Integer.parseInt(TnCompUtil.nullCheck(object[7])));
				}
				attyList.add(atty);
			}

			if (attyList != null && attyList.size() > 0) {
				atty = attyList.get(0);
			}

			newSession.getTransaction().commit();
		} catch (Exception e) {
			log.error("NoticeOfLawsuitDaoImpl::getAttorneyByLicNo => Unable to fetch attorney ", e);
			throw new ApplicationException(messageUtil.message("employer.fetch.error"));
		} finally {
			closeSession(newSession);
		}
		return atty;
	}

	public NoticeOfLawsuit updateAttorney(NoticeOfLawsuit lawsuit) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::updateAttorney => lawsuit" + lawsuit.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			NoticeOfLawsuit lawsuitDtl = new NoticeOfLawsuit();
			StringBuilder sb = new StringBuilder();

			sb.append("update TNC_CLT_LAWST SET ");
			if (lawsuit.getAttyId() != null)
				sb.append(" ATTY_ID = (SELECT ATTY_ID FROM TNC_CLT_ATTORNEY WHERE ATTY_ID = :attyId ),");
			if (lawsuit.getAttyFirmId() != null)
				sb.append(
						" ATTY_FIRM_ID = (SELECT ATTY_FIRM_ID FROM TNC_CLT_ATTORNEY_FIRM WHERE ATTY_FIRM_ID = :attyFirmId)");
			if (lawsuit.getLawsuitId() != null)
				sb.append(" where LAWST_ID = :lawsuitId");
			Query query = newSession.createSQLQuery(sb.toString());
			if (lawsuit.getAttyId() != null)
				query.setLong("attyId", lawsuit.getAttyId());
			if (lawsuit.getAttyFirmId() != null)
				query.setLong("attyFirmId", lawsuit.getAttyFirmId());
			if (lawsuit.getLawsuitId() != null)
				query.setLong("lawsuitId", lawsuit.getLawsuitId());
			query.executeUpdate();

			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::updateAttorney => Unable to update Attorney : " + ex);
			throw new ApplicationException(messageUtil.message("attyDtl.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return lawsuit;

	}

	public int updateCarrier(Long carrierId, Long carrAddressId, Long claimTranNumber) throws ApplicationException {
		Session newSession = null;
		int updateCount = 0;
		try {
			log.info("NoticeOfLawsuitDaoImpl::updateCarrier");

			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("UPDATE TNC_CLT_INJURY SET CARR_ID =" + carrierId + ",CARR_ADDR_ID = " + carrAddressId + " "
					+ "	 WHERE CLM_TRAN_NBR = " + claimTranNumber + "");
			Query query = newSession.createSQLQuery(sb.toString());
			updateCount = query.executeUpdate();
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::updateCarrier => Unable to update injury : " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return updateCount;

	}

	public NoticeOfLawsuit updateClaimant(NoticeOfLawsuit lawsuit) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::updateClaimant => lawsuit" + lawsuit.toString());
			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();

			/*
			 * update TNC_CLT_CLAIMANT CLMNT set CLMNT.CLMNT_ZIP2=2345 where exists (select
			 * 1 FROM TNC_CLT_INJURY INJURY where INJURY.CLMNT_ID = CLMNT.CLMNT_ID AND
			 * INJURY.CLMNT_ID = 2018000015)
			 */

			sb.append("UPDATE TNC_CLT_CLAIMANT CLMNT SET ");
			if (lawsuit.getClmntFirstName() != null)
				sb.append(" CLMNT.CLMNT_FRST_NME =:clmntFirstName,");

			if (lawsuit.getClmntLastName() != null)
				sb.append(" CLMNT.CLMNT_LAST_NME =:clmntLastName,");
			if (lawsuit.getClmntAddr1() != null)
				sb.append(" CLMNT.CLMNT_ADDR1 =:clmntAddr1,");

			if (lawsuit.getClmntAddr2() != null)
				sb.append(" CLMNT.CLMNT_ADDR2 =:clmntAddr2,");

			if (lawsuit.getClmntCounty() != null)
				sb.append(" CLMNT.CLMNT_CNTY =:clmntCounty,");

			if (lawsuit.getClmntCity() != null)
				sb.append(" CLMNT.CLMNT_CTY =:clmntCity,");

			if (lawsuit.getClmntZip1() != null)
				sb.append(" CLMNT.CLMNT_ZIP1 =:clmntZip1,");

			if (lawsuit.getClmntZip2() != null)
				sb.append(" CLMNT.CLMNT_ZIP2 =:clmntZip2");
			sb.append(" where exists (select 1 FROM TNC_CLT_INJURY INJURY");
			sb.append(" where INJURY.CLMNT_ID = CLMNT.CLMNT_ID AND ");
			if (lawsuit.getClaimantId() != null)
				sb.append(" CLMNT.CLMNT_ID = :claimantId)");
			Query query = newSession.createSQLQuery(sb.toString());
			if (lawsuit.getClmntFirstName() != null)
				query.setString("clmntFirstName", lawsuit.getClmntFirstName());
			if (lawsuit.getClmntLastName() != null)
				query.setString("clmntLastName", lawsuit.getClmntLastName());

			if (lawsuit.getClmntAddr1() != null)
				query.setString("clmntAddr1", lawsuit.getClmntAddr1());

			if (lawsuit.getClmntAddr2() != null)
				query.setString("clmntAddr2", lawsuit.getClmntAddr2());

			if (lawsuit.getClmntCounty() != null)
				query.setString("clmntCounty", lawsuit.getClmntCounty());

			if (lawsuit.getClmntCity() != null)
				query.setString("clmntCity", lawsuit.getClmntCity());
			if (lawsuit.getClmntZip1() != null)
				query.setLong("clmntZip1", lawsuit.getClmntZip1());
			if (lawsuit.getClmntZip2() != null)
				query.setLong("clmntZip2", lawsuit.getClmntZip2());
			if (lawsuit.getClaimantId() != null)
				query.setLong("claimantId", lawsuit.getClaimantId());
			query.executeUpdate();
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::updateClaimant => Unable to update injury : " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return lawsuit;
	}

	public int updateClaimHandler(Long tpaId, Long tpaAddressId, Long claimTranNumber) throws ApplicationException {
		Session newSession = null;
		int updateCount = 0;
		try {
			log.info("NoticeOfLawsuitDaoImpl::updateClaimHandler");

			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("UPDATE TNC_CLT_INJURY SET TPA_ID =" + tpaId + ",TPA_ADDR_ID = " + tpaAddressId + " "
					+ "	 WHERE CLM_TRAN_NBR = " + claimTranNumber + "");
			Query query = newSession.createSQLQuery(sb.toString());
			updateCount = query.executeUpdate();
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::updateClmHandler => Unable to update injury : " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return updateCount;
	}

	public int updateEmployer(Long emprId, Long emprAddrId, Long claimTranNumber) throws ApplicationException {
		Session newSession = null;
		int updateCount = 0;
		try {
			log.info("NoticeOfLawsuitDaoImpl::updateEmployer => lawsuit");
			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("UPDATE TNC_CLT_INJURY SET EMPR_ID =" + emprId + ",EMPR_ADDR_ID = " + emprAddrId + " "
					+ "	 WHERE CLM_TRAN_NBR = " + claimTranNumber + "");
			Query query = newSession.createSQLQuery(sb.toString());

			updateCount = query.executeUpdate();
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::updateEmployer => Unable to update injury : " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return updateCount;
	}

	public NoticeOfLawsuit updateSIFAttorney(NoticeOfLawsuit lawsuit) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("NoticeOfLawsuitDaoImpl::updateSIFAttorney => lawsuit" + lawsuit.toString());
			newSession = getSession();
			newSession.beginTransaction();
			StringBuilder sb = new StringBuilder();
			sb.append("UPDATE TNC_CLT_LAWST SET ");
			if (lawsuit.getSifAttyId() != null)
				sb.append(
						" SEC_INJR_FUND_ATTY = (SELECT ATTY_ID FROM TNC_CLT_ATTORNEY WHERE ATTY_ID = :sifAttorneyId )");
			if (lawsuit.getLawsuitId() != null)
				sb.append(" where LAWST_ID = :lawsuitId");
			Query query = newSession.createSQLQuery(sb.toString());
			if (lawsuit.getSifAttyId() != null)
				query.setLong("sifAttorneyId", lawsuit.getSifAttyId());
			if (lawsuit.getLawsuitId() != null)
				query.setLong("lawsuitId", lawsuit.getLawsuitId());
			query.executeUpdate();
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::updateSIFAttorney => Unable to update aifAttorney : " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return lawsuit;
	}

}
