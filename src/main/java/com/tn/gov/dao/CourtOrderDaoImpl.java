/**
 * 
 */
package com.tn.gov.dao;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.context.annotation.Lazy;
import com.tn.gov.UserUtil;
import com.tn.gov.entity.CourtOrderDetailEntity;
import com.tn.gov.entity.CourtOrderEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.coverage.CarrierAddress;
import com.tn.gov.model.CourtOrder;
import com.tn.gov.model.CourtOrderDetail;
import com.tn.gov.model.EmployerAddress;
import com.tn.gov.model.EmployerMaster;
import com.tn.gov.model.coverage.TPAMasterAddress;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;
import com.tn.gov.util.TnCompUtil;

/**
 * @author cg10947
 *
 */
@Repository("courtOrderDao")
@Transactional
public class CourtOrderDaoImpl extends CustomHibernateDaoSupport implements CourtOrderDao {

	private static final Logger log = LogManager.getLogger(CourtOrderDaoImpl.class);
	
	
	/*
	 * @Autowired
		private MessagesUtil messageUtil;
	 * @Autowired
	 * changed 29.07.25
	 * @Lazy private NoticeOfLawsuitDao lawsuitDao;
	 */
	private final MessagesUtil messageUtil;
	private final NoticeOfLawsuitDao lawsuitDao;
	private DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	
	public CourtOrderDaoImpl (MessagesUtil messageUtil, @Lazy NoticeOfLawsuitDao lawsuitDao) {
		this.lawsuitDao = lawsuitDao;
		this.messageUtil = messageUtil;
	}
	
	@Override
	public List<CourtOrder> getCourtOrderSearchList(CourtOrder courtOrder) throws ApplicationException {
		List<CourtOrder> courtOrderList = null;
		Session newSession = null;
		try {
			log.info("CourtOrderDaoImpl::getCourtOrderSearchList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append(" SELECT INJURY.CLM_TRAN_NBR,INJURY.ST_FILE_NBR,INJURY.ST_FILE_YR, "
					+ " INJURY.EMPL_SSN ,INJURY.DTE_OF_INJR,INJURY.EMPL_FRST_NME, "
					+ " INJURY.EMPL_MID_INIT ,INJURY.EMPL_LAST_NME, C.SECURITY_ID FROM TNC_CLT_INJURY INJURY "
					+ " LEFT OUTER JOIN TNC_CLT_CLAIMANT C on INJURY.CLMNT_ID = C.CLMNT_ID  "
					);
			courtOrderList = new ArrayList<CourtOrder>();
			StringBuilder sbQueryWhere = new StringBuilder();
			if (courtOrder.getClaimTranNumber() != null) {
				sbQueryWhere.append(" INJURY.CLM_TRAN_NBR = " + courtOrder.getClaimTranNumber() + " ");
			}
			if (courtOrder.getStateFileNumber() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" INJURY.ST_FILE_NBR = " + courtOrder.getStateFileNumber() + " ");
			}
			if (courtOrder.getStateFileYear() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" INJURY.ST_FILE_YR = " + courtOrder.getStateFileYear() + " ");
			}
			
			if (courtOrder.getSecurityId() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" C.SECURITY_ID LIKE '%" + courtOrder.getSecurityId() + "%' ");
			}

			if (courtOrder.getEmployeeSsn() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" INJURY.EMPL_SSN LIKE '%" + courtOrder.getEmployeeSsn() + "%' ");
			}

			if (courtOrder.getEmployeeFirstName() != null && !courtOrder.getEmployeeFirstName().equalsIgnoreCase("null")
					&& courtOrder.getEmployeeFirstName() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(
						" (UPPER(INJURY.EMPL_FRST_NME) LIKE UPPER('%" + courtOrder.getEmployeeFirstName() + "%')) ");
			}
			if (courtOrder.getEmployeeMiddleInitital() != null
					&& !courtOrder.getEmployeeMiddleInitital().equalsIgnoreCase("null")
					&& courtOrder.getEmployeeMiddleInitital() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" (UPPER(INJURY.EMPL_MID_INIT) LIKE UPPER('%"
						+ courtOrder.getEmployeeMiddleInitital() + "%')) ");
			}

			if (courtOrder.getEmployeeLastName() != null && !courtOrder.getEmployeeLastName().equalsIgnoreCase("null")
					&& courtOrder.getEmployeeLastName() != "") {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(
						" (UPPER(INJURY.EMPL_LAST_NME) LIKE UPPER('%" + courtOrder.getEmployeeLastName() + "%')) ");
			}

			if (courtOrder.getDateOfInjury() != null) {
				if (sbQueryWhere.length() != 0) {
					sbQueryWhere.append(" AND ");
				}
				sbQueryWhere.append(" TO_CHAR(INJURY.DTE_OF_INJR,'mm-dd-yyyy') = '"
						+ format.format(courtOrder.getDateOfInjury()) + "' ");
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
			List<Object[]> courtOrderDtlObjects = (List<Object[]>) query.list();
			for (Object[] object : courtOrderDtlObjects) {
				CourtOrder courtOrderDtl = new CourtOrder();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					courtOrderDtl.setClaimTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					courtOrderDtl.setStateFileNumber(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					courtOrderDtl.setStateFileYear(Integer.parseInt(TnCompUtil.nullCheck(object[2])));
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					courtOrderDtl.setEmployeeSsn(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				if (object[4] != null) {
					courtOrderDtl.setDateOfInjury((Date) object[4]);
				}
				courtOrderDtl.setEmployeeFirstName(TnCompUtil.nullCheck(object[5]));
				courtOrderDtl.setEmployeeMiddleInitital(TnCompUtil.nullCheck(object[6]));
				courtOrderDtl.setEmployeeLastName(TnCompUtil.nullCheck(object[7]));
				courtOrderDtl.setSecurityId(TnCompUtil.nullCheck(object[8]));
				courtOrderList.add(courtOrderDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CourtOrderDaoImpl::getCourtOrderSearchList => Unable to fetch courtOrderList: " + ex);
			throw new ApplicationException(messageUtil.message("courtorder.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return courtOrderList;

	}

	@Override
	public List<CourtOrder> getCourtOrderList(CourtOrder courtOrder) throws ApplicationException {
		List<CourtOrder> courtOrderList = null;
		Session newSession = null;
		try {
			log.info("CourtOrderDaoImpl::getCourtOrderList");
			StringBuilder sbQuery = new StringBuilder();
	//zd95059 SGF 04/19/23 adding securityId to call
			sbQuery.append(" SELECT CTORDER.CT_ORDR_ID,CTORDER.DCKT_NBR,CTORDER.ST_RCV_DTE, C.SECURITY_ID "
					+ " FROM TNC_CLT_CT_ORDER CTORDER, TNC_CLT_CLAIMANT C WHERE CTORDER.CLM_TRAN_NBR =:claimTranNumber "
					+ "AND C.CLMNT_ID = CTORDER.CLMNT_ID ");
	//		sbQuery.append(" SELECT CTORDER.CT_ORDR_ID,CTORDER.DCKT_NBR,CTORDER.ST_RCV_DTE "
	//				+ " FROM TNC_CLT_CT_ORDER CTORDER WHERE CTORDER.CLM_TRAN_NBR =:claimTranNumber ");
			courtOrderList = new ArrayList<CourtOrder>();
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString()).setLong("claimTranNumber",
					courtOrder.getClaimTranNumber());
			List<Object[]> courtOrderDtlObjects = (List<Object[]>) query.list();
			for (Object[] object : courtOrderDtlObjects) {
				CourtOrder courtOrderDtl = new CourtOrder();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					courtOrderDtl.setCourtOrderId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				courtOrderDtl.setDocketNumber(TnCompUtil.nullCheck(object[1]));
				if (object[2] != null) {
					courtOrderDtl.setStReceiveDate((Date) object[2]);
				}
				courtOrderDtl.setClaimTranNumber(courtOrder.getClaimTranNumber());
				courtOrderDtl.setStateFileNumber(courtOrder.getStateFileNumber());
				courtOrderDtl.setStateFileYear(courtOrder.getStateFileYear());
				courtOrderDtl.setDateOfInjury(courtOrder.getDateOfInjury());
				courtOrderDtl.setEmployeeSsn(courtOrder.getEmployeeSsn());
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					courtOrderDtl.setSecurityId(TnCompUtil.nullCheck(object[3]));
				}else {
					courtOrderDtl.setSecurityId(courtOrder.getSecurityId());
				}
				courtOrderDtl.setAction("Edit");
				courtOrderList.add(courtOrderDtl);
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CourtOrderDaoImpl::getCourtOrderList => Unable to fetch courtOrderList: " + ex);
			throw new ApplicationException(messageUtil.message("courtorder.list.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return courtOrderList;

	}

	public CourtOrder getCourtOrderDtl(CourtOrder courtOrder) throws ApplicationException {
		Session newSession = null;
		Query query = null;

		StringBuilder sbQuery = new StringBuilder();
		CourtOrder courtOrderDtl = null;
		try {
			log.info("CourtOrderDaoImpl::getcourtOrderDtl");

			sbQuery.append("SELECT INJURY.ST_FILE_NBR,INJURY.ST_FILE_YR,INJURY.DTE_OF_INJR,INJURY.EMPL_SSN ,"
					+ "	INJURY.EMPL_FRST_NME, INJURY.EMPL_MID_INIT ,INJURY.EMPL_LAST_NME,INJURY.EMPR_ADDR_ID, "
					+ " INJURY.EMPR_ID,INJURY.CARR_ADDR_ID,INJURY.CARR_ID,INJURY.TPA_ADDR_ID,INJURY.TPA_ID,"
					+ "	INJURY.CLM_SRCE,INJURY.CMNT,NTLG.FORM_TRAN_NBR,EMPLYR.FEIN,CLMNT.CLMNT_FRST_NME, "
					+ " CLMNT.CLMNT_MID_INIT, CLMNT.CLMNT_LAST_NME, INJURY.CLMNT_ID,EMPLYR.EMPR_NME, "
					+ " CARR.CARR_NME,TPA.THRD_PARTY_ADM_NME,CARR.CARR_FEIN,TPA.THRD_PARTY_ADM_FEIN, "
					+ " CTORDER.DSMSS_TYP, CTORDER.DSMSS_DTE,CTORDER.CT_APPRV_ORDR_IND,CTORDER.PERM_TOT_DSBL, "
					+ " CTORDER.CT_ORDR_DTE,CTORDER.DCKT_NBR,CTORDER.ST_RCV_DTE,CTORDER.CT_ORDR_ID, CLMNT.CLMNT_DOB "
					+ " FROM TNC_CLT_INJURY  INJURY "
					+ "	LEFT OUTER JOIN TNC_CLT_CT_ORDER CTORDER ON INJURY.CLM_TRAN_NBR = CTORDER.CLM_TRAN_NBR "					
					+ " LEFT OUTER JOIN TNC_CLT_CLAIMANT CLMNT on INJURY.CLMNT_ID = CLMNT.CLMNT_ID "					
					+ " LEFT OUTER JOIN TNC_EMT_EMPLOYER EMPLYR ON EMPLYR.EMPR_ID = INJURY.EMPR_ID "
					+ " LEFT OUTER JOIN TNC_COT_CARRIER CARR ON CARR.CARR_ID = INJURY.CARR_ID "
					+ " LEFT OUTER JOIN TNC_COT_TPA TPA ON TPA.THRD_PARTY_ADM_ID = INJURY.TPA_ID "
					+ " LEFT OUTER JOIN TNC_CLT_NOTE_LOG  NTLG ON NTLG.CLM_TRAN_NBR = CTORDER.CLM_TRAN_NBR ");
//u5140 by SGF 2/22/22 - removed CT_EMPL_MSTR DOB from call and replaced with TNC_CLT_CLAIMANT DOB
//  + " FROM  TNC_CT_EMPL_MSTR TC, TNC_CLT_INJURY INJURY "
			if (courtOrder.getCourtOrderId() != null) {
				sbQuery.append(" WHERE NTLG.FORM_TYP = 'COT' AND CTORDER.CT_ORDR_ID = " + courtOrder.getCourtOrderId()
						+ " AND INJURY.CLM_TRAN_NBR =:claimTranNumber ");
			} else {
				sbQuery.append(" WHERE INJURY.CLM_TRAN_NBR =:claimTranNumber");
			}
			
////u5140 by SGF 2/22/22 - removed CT_EMPL_MSTR table from call and the following added condition
			//			sbQuery.append(" AND INJURY.EMPL_SSN = TC.SSN");
			newSession = getSession();
			newSession.beginTransaction();
			query = newSession.createSQLQuery(sbQuery.toString());
			query.setLong("claimTranNumber", courtOrder.getClaimTranNumber());
			List<Object[]> courtOrderDtlObjs = (List<Object[]>) query.list();
			for (Object[] object : courtOrderDtlObjs) {
				courtOrderDtl = new CourtOrder();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					courtOrderDtl.setStateFileNumber(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					courtOrderDtl.setStateFileYear(Integer.parseInt(TnCompUtil.nullCheck(object[1])));
				}
				if (object[2] != null) {
					courtOrderDtl.setDateOfInjury((Date) object[2]);
				}
				if (object[34] != null) {
					courtOrderDtl.setDob((Date) object[34]);
				}
				if (TnCompUtil.nullCheck(object[3]).trim().length() > 0) {
					courtOrderDtl.setEmployeeSsn(Long.parseLong(TnCompUtil.nullCheck(object[3])));
				}
				courtOrderDtl.setEmployeeFirstName(TnCompUtil.nullCheck(object[4]));
				courtOrderDtl.setEmployeeMiddleInitital(TnCompUtil.nullCheck(object[5]));
				courtOrderDtl.setEmployeeLastName(TnCompUtil.nullCheck(object[6]));
				if (TnCompUtil.nullCheck(object[7]).trim().length() > 0) {
					courtOrderDtl.setEmprAddrId(Long.parseLong(TnCompUtil.nullCheck(object[7])));
				}
				if (TnCompUtil.nullCheck(object[8]).trim().length() > 0) {
					courtOrderDtl.setEmprId(Long.parseLong(TnCompUtil.nullCheck(object[8])));
					List<EmployerAddress> emprAddressList = new ArrayList<EmployerAddress>();
					emprAddressList = lawsuitDao.getAddressListByEmployerId(courtOrderDtl.getEmprId());
					for (EmployerAddress emprAddr : emprAddressList) {
						if (TnCompUtil.nullCheck(emprAddr.getAddressId()).trim().length() > 0
								&& TnCompUtil.nullCheck(courtOrderDtl.getEmprAddrId()).trim().length() > 0
								&& emprAddr.getAddressId().compareTo(courtOrderDtl.getEmprAddrId()) == 0) {
							emprAddr.setSelected(true);
						} else {
							emprAddr.setSelected(false);
						}
					}
					courtOrderDtl.setEmprAddressList(emprAddressList);

				}

				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					courtOrderDtl.setCarrAddressId(Long.parseLong(TnCompUtil.nullCheck(object[9])));
				}

				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					courtOrderDtl.setCarrierId(Long.parseLong(TnCompUtil.nullCheck(object[10])));
					List<CarrierAddress> carrierAddressList = new ArrayList<CarrierAddress>();
					carrierAddressList = lawsuitDao.getAddressListByCarrierId(courtOrderDtl.getCarrierId());
					for (CarrierAddress carrAddr : carrierAddressList) {
						if (TnCompUtil.nullCheck(carrAddr.getCarrierAddrId()).trim().length() > 0
								&& TnCompUtil.nullCheck(courtOrderDtl.getCarrAddressId()).trim().length() > 0
								&& carrAddr.getCarrierAddrId().compareTo(courtOrderDtl.getCarrAddressId()) == 0) {
							carrAddr.setSelected(true);
						} else {
							carrAddr.setSelected(false);
						}
					}
					courtOrderDtl.setCarrierAddressList(carrierAddressList);
				}

				if (TnCompUtil.nullCheck(object[11]).trim().length() > 0) {
					courtOrderDtl.setTpaAddressId(Long.parseLong(TnCompUtil.nullCheck(object[11])));
				}

				if (TnCompUtil.nullCheck(object[12]).trim().length() > 0) {
					courtOrderDtl.setTpaId(Long.parseLong(TnCompUtil.nullCheck(object[12])));
					List<TPAMasterAddress> tpaAddressList = new ArrayList<TPAMasterAddress>();
					tpaAddressList = lawsuitDao.getAddressListByTpaId(courtOrderDtl.getTpaId());
					for (TPAMasterAddress tpaAddr : tpaAddressList) {
						if (TnCompUtil.nullCheck(tpaAddr.getAddressId()).trim().length() > 0
								&& TnCompUtil.nullCheck(courtOrderDtl.getTpaAddressId()).trim().length() > 0
								&& tpaAddr.getAddressId().compareTo(courtOrderDtl.getTpaAddressId()) == 0) {
							tpaAddr.setSelected(true);
						} else {
							tpaAddr.setSelected(false);
						}
					}
					courtOrderDtl.setTpaAddressList(tpaAddressList);
				}
				courtOrderDtl.setClaimSrc(TnCompUtil.nullCheck(object[13]));
				courtOrderDtl.setComment(TnCompUtil.nullCheck(object[14]));				

				if (TnCompUtil.nullCheck(object[15]).trim().length() > 0) {
					courtOrderDtl.setFormTranNumber(Long.parseLong(TnCompUtil.nullCheck(object[15])));
				}

				courtOrderDtl.setEmprFein(TnCompUtil.nullCheck(object[16]));
				courtOrderDtl.setClmntFirstName(TnCompUtil.nullCheck(object[17]));
				courtOrderDtl.setClmntMiddleInit(TnCompUtil.nullCheck(object[18]));
				courtOrderDtl.setClmntLastName(TnCompUtil.nullCheck(object[19]));
				if (TnCompUtil.nullCheck(object[20]).trim().length() > 0) {
					courtOrderDtl.setClaimantId(Long.parseLong(TnCompUtil.nullCheck(object[20])));
				}
				courtOrderDtl.setEmprName(TnCompUtil.nullCheck(object[21]));
				courtOrderDtl.setCarrName(TnCompUtil.nullCheck(object[22]));
				courtOrderDtl.setTpaName(TnCompUtil.nullCheck(object[23]));
				courtOrderDtl.setCarrFein(TnCompUtil.nullCheck(object[24]));
				courtOrderDtl.setTpaFein(TnCompUtil.nullCheck(object[25]));
				if (courtOrder.getAction() != null && courtOrder.getAction().equalsIgnoreCase("Edit")) {

					if (TnCompUtil.nullCheck(object[26]).trim().length() > 0) {
						courtOrderDtl.setDismissalType(Integer.parseInt(TnCompUtil.nullCheck(object[26])));
					}
					if (object[27] != null) {
						courtOrderDtl.setDateOfDismissal((Date) object[27]);
					}
					if (TnCompUtil.nullCheck(object[28]).trim().length() > 0) {
						courtOrderDtl.setConclusionType(Long.parseLong(TnCompUtil.nullCheck(object[28])));
					}
					if (TnCompUtil.nullCheck(object[29]).trim().length() > 0) {
						courtOrderDtl.setPermTotDisable(Long.parseLong(TnCompUtil.nullCheck(object[29])));
					}
					if (object[30] != null) {
						courtOrderDtl.setDateOfCourtOrder((Date) object[30]);
					}
					courtOrderDtl.setDocketNumber(TnCompUtil.nullCheck(object[31]));
					if (object[32] != null) {
						courtOrderDtl.setStReceiveDate((Date) object[32]);
					}
					if (TnCompUtil.nullCheck(object[33]).trim().length() > 0) {
						courtOrderDtl.setCourtOrderId(Long.parseLong(TnCompUtil.nullCheck(object[33])));
					}

				}
				if (courtOrderDtl.getCourtOrderId() != null) {
					courtOrderDtl.setAction("Edit");
				}
				courtOrderDtl.setClaimTranNumber(courtOrder.getClaimTranNumber());
			}
			newSession.getTransaction().commit();
		} catch (Exception ex) {
			log.error("CourtOrderDaoImpl::getcourtOrderDtl => Unable to fetch courtOrderDtl: " + ex);
			throw new ApplicationException(messageUtil.message("courtOrderDtl.retrive.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return courtOrderDtl;
	}

	public CourtOrderEntity saveOrUpdateCourtOrderDtl(CourtOrderEntity courtOrderEntity) throws ApplicationException {
		Session newSession = null;
		try {
			log.info("CourtOrderDaoImpl::updatecourtOrderDtl => courtOrder data=" + courtOrderEntity.toString());
			Date newDate = new Date();
			newSession = getSession();
			newSession.beginTransaction();
			String courtOrderSq ="TNC_CLT_CT_ORDER_SEQ";
			String courtOrderDtlSq ="TNC_CLT_CT_ORDR_DTL_SEQ";

			if (courtOrderEntity.getCourtOrderId() == null) {
				courtOrderEntity.setCourtOrderId(getNewSequenceId(courtOrderSq));
				courtOrderEntity.setUserId(UserUtil.getUserId());
				courtOrderEntity.setCreatedDate(newDate);
				courtOrderEntity.setLastUpdatedBy(courtOrderEntity.getUserId());
				courtOrderEntity.setLastUpdatedDate(newDate);				
				newSession.save(courtOrderEntity);
				CourtOrderDetailEntity courtOrderDtlEntity = new CourtOrderDetailEntity();
				courtOrderDtlEntity.setCourtOrderDtlId(getNewSequenceId(courtOrderDtlSq));
				courtOrderDtlEntity.setCourtOrderId(courtOrderEntity.getCourtOrderId());
				courtOrderDtlEntity.setUserId(courtOrderEntity.getUserId());
				courtOrderDtlEntity.setCreatedDate(newDate);
				courtOrderDtlEntity.setLastUpdatedBy(courtOrderEntity.getUserId());
				courtOrderDtlEntity.setLastUpdatedDate(newDate);
				newSession.save(courtOrderDtlEntity);

			} else {

				StringBuilder sb = new StringBuilder();
				sb.append("UPDATE TNC_CLT_CT_ORDER SET ");
				if (courtOrderEntity.getCourtOrderDate() != null)
					sb.append(" CT_ORDR_DTE =:dateOfCourtOrder,");
				if (courtOrderEntity.getDismissType() != null)
					sb.append(" DSMSS_TYP =:dismissalType,");
				if (courtOrderEntity.getDismissDate() != null)
					sb.append(" DSMSS_DTE =:dateOfDismissal,");
				if (courtOrderEntity.getStReceiveDate() != null)
					sb.append(" ST_RCV_DTE =:stReceiveDate,");
				if (courtOrderEntity.getCtApprovalOrderInd() != null)
					sb.append(" CT_APPRV_ORDR_IND =:conclusionType,");
				if (courtOrderEntity.getPermTotalDisable() != null)
					sb.append(" PERM_TOT_DSBL =:permTotDisable,");
				if (courtOrderEntity.getDocketNumber() != null)
					sb.append(" DCKT_NBR =:docketNumber,");
				sb.append(" USERID=:userId, ");
				sb.append(" DTE_CRTE=:createdDate ,");
				sb.append(" LAST_UPDT_BY=:lastUpdatedBy, ");
				sb.append(" DTE_LAST_UPDT=:lastUpdatedDate ");
				if (courtOrderEntity.getCourtOrderId() != null)
					sb.append(" where CT_ORDR_ID = :courtOrderId");
				Query query = newSession.createSQLQuery(sb.toString());
				if (courtOrderEntity.getCourtOrderDate() != null)
					query.setDate("dateOfCourtOrder", courtOrderEntity.getCourtOrderDate());
				if (courtOrderEntity.getDismissType() != null)
					query.setInteger("dismissalType", courtOrderEntity.getDismissType());
				if (courtOrderEntity.getDismissDate() != null)
					query.setDate("dateOfDismissal", courtOrderEntity.getDismissDate());
				if (courtOrderEntity.getStReceiveDate() != null)
					query.setDate("stReceiveDate", courtOrderEntity.getStReceiveDate());
				if (courtOrderEntity.getCtApprovalOrderInd() != null)
					query.setLong("conclusionType", courtOrderEntity.getCtApprovalOrderInd());
				if (courtOrderEntity.getPermTotalDisable() != null)
					query.setLong("permTotDisable", courtOrderEntity.getPermTotalDisable());
				if (courtOrderEntity.getDocketNumber() != null)
					query.setString("docketNumber", courtOrderEntity.getDocketNumber());
				query.setString("userId", "CG10947");
				query.setDate("createdDate", newDate);
				query.setString("lastUpdatedBy", "CG10947");
				query.setDate("lastUpdatedDate", newDate);
				if (courtOrderEntity.getCourtOrderId() != null)
					query.setLong("courtOrderId", courtOrderEntity.getCourtOrderId());
				query.executeUpdate();
			}
			newSession.getTransaction().commit();
			courtOrderEntity.setAction("Edit");
		} catch (Exception ex) {
			log.error("CourtOrderDaoImpl::updatecourtOrderDtl => Unable to update courtOrder : " + ex);
			throw new ApplicationException(messageUtil.message("courtOrder.update.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return courtOrderEntity;
	}

	public CourtOrderDetailEntity updateAttorneyDtl(CourtOrderDetailEntity ctOrderDtlEntity) throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();
		List<CourtOrderDetailEntity> ctOrderDtlList = new ArrayList<CourtOrderDetailEntity>();
		String seqName="TNC_CLT_CT_ORDR_DTL_SEQ";
		try {
			newSession = getSession();
			newSession.beginTransaction();
			if (ctOrderDtlEntity.getCourtOrderDtlId() != null 
					&& ctOrderDtlEntity.getAction().equalsIgnoreCase("Edit")) {
				ctOrderDtlEntity.setLastUpdatedDate(newDate);
				newSession.update(ctOrderDtlEntity);
			} else {
				ctOrderDtlList = (List<CourtOrderDetailEntity>) newSession
						.createCriteria(CourtOrderDetailEntity.class)
						.add(Restrictions.eq("courtOrderId", ctOrderDtlEntity.getCourtOrderId()))
						.add(Restrictions.isNull("attorneyId"))
						.list();
				if (ctOrderDtlList != null && !ctOrderDtlList.isEmpty()) {
					ctOrderDtlEntity.setCourtOrderDtlId(ctOrderDtlList.get(0).getCourtOrderDtlId());
					ctOrderDtlEntity.setLastUpdatedDate(newDate);
					newSession.merge(ctOrderDtlEntity);
				}else {
					ctOrderDtlEntity.setCourtOrderDtlId(getNewSequenceId(seqName));
					ctOrderDtlEntity.setCreatedDate(newDate);
					ctOrderDtlEntity.setLastUpdatedDate(newDate);
					newSession.save(ctOrderDtlEntity);
				}
			}
			newSession.getTransaction().commit();			

		} catch (Exception ex) {
			log.error("updateAttorneyDtl => Unable to create or update Attorney: " + ex);
			throw new ApplicationException(messageUtil.message("attorney.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return ctOrderDtlEntity;
	
	}	

	

	public List<EmployerMaster> getEmployerMasterList(String fein, Long employerId) throws ApplicationException {
		List<EmployerMaster> emprMasterList = new ArrayList<EmployerMaster>();
		Session newSession = null;
		try {
			log.info("CourtOrderDaoImpl::getEmployerMasterList");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT EMPR.EMPR_ID, EMPR.EMPR_NME,EMPR.FEIN FROM TNC_EMT_EMPLOYER EMPR");
			sbQuery.append(" WHERE EMPR.CLOS_DTE IS NULL");
			if(fein != null ) {
				sbQuery.append(" AND EMPR.FEIN Like :fein");
			}

			if(employerId != null && employerId > 0) {
				sbQuery.append(" AND EMPR.EMPR_ID = :employerId");
			}
			newSession = getSession();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString());
			if(fein != null ) {
				query.setParameter("fein",  "%" + fein + "%");
			}
			if(employerId != null && employerId > 0) {
				query.setParameter("employerId",  employerId);
			}
			List<Object[]> carrierObjects = (List<Object[]>) query.list();

			for (Object[] object : carrierObjects) {
				EmployerMaster emprMaster = new EmployerMaster();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					emprMaster.setEmployerId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				emprMaster.setEmployerName(TnCompUtil.nullCheck(object[1]));
				emprMaster.setFein(TnCompUtil.nullCheck(object[2]));
				emprMasterList.add(emprMaster);
			}
		} catch (Exception ex) {
			log.error("NoticeOfLawsuitDaoImpl::getEmployerMasterList => Unable to fetch emprMasterList: " + ex);
			throw new ApplicationException(messageUtil.message("emprMasterList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return emprMasterList;
	}

	public List<StatusDescriptionMasterEntity> getAttorneyTypeList() throws ApplicationException {
		List<StatusDescriptionMasterEntity> statusDescList = new ArrayList<StatusDescriptionMasterEntity>();
		Session newSession = null;
		try {
			log.info("CourtOrderDaoImpl::getAttorneyTypeList  ");
			newSession = getSession();

			statusDescList = (List<StatusDescriptionMasterEntity>) newSession
					.createCriteria(StatusDescriptionMasterEntity.class).add(Restrictions.eq("columnName", "ATTY_TYP"))
					.add(Restrictions.eq("tableName", "TNC_CLT_CT_ORDR_DTL"))
					.addOrder(Order.asc("statusDescription")).list();

		} catch (Exception ex) {
			log.error("getAttorneyTypeList => Unable to fetch StatusDescriptionMasterEntity list: " + ex);
			throw new ApplicationException(messageUtil.message("status.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}

		return statusDescList;
	}
	
//	As soon as the sequence reaches 1 million this going to blow up, the solution is expand the field by 1 byte - Don 
	public Long getNewSequenceId(String sequenceName) throws ApplicationException {
		Session newSession = null;
		Query claimTranQuery = null;
		Long claimTranNumber = null;
		StringBuilder sbQuery = new StringBuilder();
		sbQuery.append("SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD("+sequenceName+".NEXTVAL, 6, '0') )  FROM DUAL");
		try {
			newSession = getSession();
			log.info("CourtOrderDaoImpl::getNewSequenceId ");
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
	
	public List<CourtOrderDetail> getAttnyListByCtOrderId(Long courtOrderId) throws ApplicationException {
		List<CourtOrderDetail> courtOrderDtlList = new ArrayList<CourtOrderDetail>();
		Session newSession = null;
		try {
			log.info("NoticeOfDenialDaoImpl::getReasonListByDenialId");
			StringBuilder sbQuery = new StringBuilder();
			sbQuery.append("SELECT CTORDRDTL.CT_ORDR_DTL_ID,CTORDRDTL.ATTY_ID,CTORDRDTL.ATTY_TYP,"
					+ " ATTY.ATTY_NME,ATTY.LIC_NBR,ATTY.ATTY_ADDR1,ATTY.ATTY_ADDR2 ,ATTY.ATTY_CTY,"
					+ " ATTY.ATTY_ST,ATTY.ATTY_ZIP1 ,ATTY.ATTY_ZIP2,(SELECT  ST.STA_DESC FROM "
					+ " TNC_GET_STATUS_DESC ST WHERE ST.VAL = CTORDRDTL.ATTY_TYP AND "
					+ " ST.TBL_NME = 'TNC_CLT_CT_ORDR_DTL' AND ST.COL_NME = 'ATTY_TYP') AS TYPDESC "
					+ " FROM TNC_CLT_CT_ORDR_DTL CTORDRDTL "
					+ " LEFT OUTER JOIN TNC_CLT_ATTORNEY ATTY ON ATTY.ATTY_ID = CTORDRDTL.ATTY_ID " 
					+ " WHERE CTORDRDTL.ATTY_ID IS NOT NULL AND CTORDRDTL.CT_ORDR_ID =:courtOrderId ");			
			newSession = getSession();
			newSession.beginTransaction();
			Query query = null;
			query = newSession.createSQLQuery(sbQuery.toString()).setLong("courtOrderId", courtOrderId);

			List<Object[]> courtOrderDtlObjects = (List<Object[]>) query.list();

			for (Object[] object : courtOrderDtlObjects) {
				CourtOrderDetail courtOrderDtl = new CourtOrderDetail();
				if (TnCompUtil.nullCheck(object[0]).trim().length() > 0) {
					courtOrderDtl.setCourtOrderDtlId(Long.parseLong(TnCompUtil.nullCheck(object[0])));
				}
				if (TnCompUtil.nullCheck(object[1]).trim().length() > 0) {
					courtOrderDtl.setAttyId(Long.parseLong(TnCompUtil.nullCheck(object[1])));
				}
				if (TnCompUtil.nullCheck(object[2]).trim().length() > 0) {
					courtOrderDtl.setAttyType(Long.parseLong(TnCompUtil.nullCheck(object[2])));
				}
				courtOrderDtl.setAttyName(TnCompUtil.nullCheck(object[3]));	
				courtOrderDtl.setAttyLicNo(TnCompUtil.nullCheck(object[4]));				
				courtOrderDtl.setAttyAddress1(TnCompUtil.nullCheck(object[5]));
				courtOrderDtl.setAttyAddress2(TnCompUtil.nullCheck(object[6]));
				courtOrderDtl.setAttyCity(TnCompUtil.nullCheck(object[7]));
				courtOrderDtl.setAttyStateCode(TnCompUtil.nullCheck(object[8]));
				if (TnCompUtil.nullCheck(object[9]).trim().length() > 0) {
					courtOrderDtl.setAttyZip1(Integer.parseInt(TnCompUtil.nullCheck(object[9])));
				}
				if (TnCompUtil.nullCheck(object[10]).trim().length() > 0) {
					courtOrderDtl.setAttyZip2(Integer.parseInt(TnCompUtil.nullCheck(object[10])));
				}
				courtOrderDtl.setAttyTypeDesc(TnCompUtil.nullCheck(object[11]));
				courtOrderDtl.setCourtOrderId(courtOrderId);
				if (courtOrderDtl.getCourtOrderDtlId() != null) {
					courtOrderDtl.setAction("Edit");
				}
				courtOrderDtlList.add(courtOrderDtl);
			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("CourtOrderDaoImpl::getAttnyListByCourtId => Unable to fetch courtOrderDtlList: " + ex);
			throw new ApplicationException(messageUtil.message("courtOrderDtlList.fetch.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return courtOrderDtlList;
	}
	public CourtOrderDetailEntity deleteAttorneyDtl(CourtOrderDetailEntity ctOrderDtlEntity)
			throws ApplicationException {
		Session newSession = null;
		Date newDate = new Date();		
		try {
			newSession = getSession();
			newSession.beginTransaction();			
			ctOrderDtlEntity.setLastUpdatedDate(newDate);
			newSession.delete(ctOrderDtlEntity);
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("CourtOrderDaoImpl::deleteAttorneyDtl => Unable to delete Attorney Details: " + ex);
			throw new ApplicationException(messageUtil.message("ctOrderDtl.delete.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return ctOrderDtlEntity;
	}
	
	// 04/11/2023 SGF ZD95059  added the method below
	public void deleteCourtOrder(CourtOrderEntity courtOrderEntity) throws ApplicationException {
		Session newSession = null;		
		try {
			newSession = getSession();
			newSession.beginTransaction();			
			newSession.delete(courtOrderEntity);
			newSession.getTransaction().commit();

		} catch (Exception ex) {
			log.error("CourtOrderDaoImpl::deleteCourtOrder => Unable to delete Court Order: " + ex);
			throw new ApplicationException(messageUtil.message("courtOrder.delete.error"), ex);
		} finally {
			closeSession(newSession);
		}
	}
	
	// 04/11/2023 SGF ZD95059  added the method below
		public void deleteCourtOrderDtl(CourtOrderDetailEntity courtOrderDetailEntity) throws ApplicationException {
			Session newSession = getSession();
			try {
				log.info("CourtOrderDaoImpl::deleteCourtOrderDtl");
				newSession.beginTransaction();
				Query query =null;
				query = newSession.createQuery("delete from CourtOrderDetailEntity where courtOrderId=:courtOrderId" );
				query.setLong("courtOrderId", courtOrderDetailEntity.getCourtOrderId());
				query.executeUpdate();
				newSession.getTransaction().commit();
			} catch (Exception ex) {
				log.error("CourtOrderDaoImpl::deleteCourtOrderDtl => Unable to delete deleteCourtOrderDtl details: " + ex);
				throw new ApplicationException(messageUtil.message("courtOrderDetailEntity.delete.error"), ex);
			} finally {
				closeSession(newSession);
			}
		}
		
//add method to remove forms received from tnc note log when the court order is deleted
//Z95059 SGF 04/25/23  
		@Override
		public void deleteTncLog(Long courtOrderId) throws ApplicationException {
			
			Session newSession= null;
			Query query =null;
			try {
				log.info("CourtOrderDaoImpl::deleteTncLog: CourtOrderID" + courtOrderId);
				newSession=getSession();
				newSession.beginTransaction();
				query = newSession.createQuery("delete from ClaimNoteLogEntity where formTranNumber="+  courtOrderId );
				query.executeUpdate();
				newSession.getTransaction().commit();
			} catch (Exception ex) {
				log.error("CourtOrderDaoImpl::deleteTncLog => Unable to delete CourtOrderId from note log: " + ex);
				throw new ApplicationException(messageUtil.message("tncNoteLog.delete.error"), ex);
			} finally {
				closeSession(newSession);
			}
		}

}
