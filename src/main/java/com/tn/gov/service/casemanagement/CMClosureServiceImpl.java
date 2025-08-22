package com.tn.gov.service.casemanagement;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tn.gov.dao.ClaimantMasterDao;
import com.tn.gov.dao.CourtOrderDao;
import com.tn.gov.dao.EmployerMasterDao;
import com.tn.gov.dao.InjuryDao;
import com.tn.gov.dao.casemanagement.CMClosureD1Dao;
import com.tn.gov.dao.casemanagement.CMClosureD2Dao;
import com.tn.gov.dao.casemanagement.CMClosureD3Dao;
import com.tn.gov.dao.casemanagement.CMClosureD4Dao;
import com.tn.gov.dao.casemanagement.CMClosureD6Dao;
import com.tn.gov.dao.casemanagement.CMClosureDao;
import com.tn.gov.dao.casemanagement.CMClosureHeaderDao;
import com.tn.gov.dao.casemanagement.CaseManagementDao;
import com.tn.gov.dao.coverage.CarrierMasterDao;
import com.tn.gov.dao.coverage.TPAMasterDao;
import com.tn.gov.dao.most.WorklistFormEntryDao;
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
import com.tn.gov.model.casemanagement.CMClosureMain;
import com.tn.gov.model.casemanagement.CMClosureWorkList;

@Service("cmClosureService")
@Transactional
public class CMClosureServiceImpl implements CMClosureService {
	private static final Logger log = LogManager.getLogger(CMClosureServiceImpl.class);

	@Autowired
	private CMClosureDao cmClosureDao;
	
	@Autowired
	ClaimantMasterDao claimantMasterDao;
	
	@Autowired
	private CarrierMasterDao carrierDao;

	@Autowired
	private TPAMasterDao tpaDao;

	@Autowired
	private InjuryDao injuryDao;

	@Autowired
	private CaseManagementDao caseManagementDao;
	
	@Autowired
	private WorklistFormEntryDao worklistFormEntryDao;

	@Autowired
	private EmployerMasterDao employerMasterDao;
	
	@Autowired
	private CMClosureHeaderDao cmClosureHeaderDao;
	
	@Autowired
	private CMClosureD4Dao  cmClosureD4Dao;
	
	@Autowired
	private CMClosureD1Dao  cmClosureD1Dao;
	
	@Autowired
	private CMClosureD2Dao  cmClosureD2Dao;
	
	@Autowired
	private CMClosureD6Dao  cmClosureD6Dao;
	
	@Autowired
	private CMClosureD3Dao  cmClosureD3Dao;
	
	@Autowired
	private CourtOrderDao  courtOrderDao;

	/**
	 * This method is used to retrieve a list of ClaimsHistoryInquiryMain objects for the given ClaimsHistoryInquiryMain  object.
	 * 
	 * @author cg10934
	 * @param claimsHistoryInquiry of type ClaimsHistoryInquiryMain
	 * @return List<ClaimsHistoryInquiryMain> list of ClaimsHistoryInquiryMain objects
	 * @exception throws ApplicationException
	 * 
	 */	
	@Override
	public List<CMClosureWorkList> getSearchList(CMClosureMain cmClosureMain) throws ApplicationException {
		
		List<CMClosureWorkList> cmClosureWorkList = new ArrayList<CMClosureWorkList> ();
		try {
			cmClosureWorkList = cmClosureDao.getSearchList(cmClosureMain);
			
			
		} catch (Exception ex) {
			log.error("CMClosureServiceImpl::getSearchList => Unable to fetch CMClosureMain List: " + ex);
			throw new ApplicationException(ex.getMessage());
		}
		
		return cmClosureWorkList;
	}

	@Override
	public CMClosureWorkList saveOrUpdateCMClousure(CMClosureWorkList cmClosureWorkList) throws ApplicationException {
		
		// TNC_CLT_CLAIMANT
				ClaimantMasterEntity claimantMasterEntity = null;
				if (cmClosureWorkList.getClaimantMasterEntity().getClaimantId() != null) {
					claimantMasterEntity = claimantMasterDao.getClaimantMasterById(cmClosureWorkList.getClaimantMasterEntity().getClaimantId());
				}
				if ((claimantMasterEntity != null) && (claimantMasterEntity.getClaimantId() != null)) {
					claimantMasterEntity.setAction("Edit");
					claimantMasterEntity.setClaimantFirstName(cmClosureWorkList.getClaimantMasterEntity().getClaimantFirstName());
					claimantMasterEntity.setClaimantLastName(cmClosureWorkList.getClaimantMasterEntity().getClaimantLastName());
					claimantMasterEntity.setClaimantMiddleInitial(cmClosureWorkList.getClaimantMasterEntity().getClaimantMiddleInitial());
					claimantMasterEntity.setClaimantSsn(cmClosureWorkList.getClaimantMasterEntity().getClaimantSsn());
					claimantMasterEntity = claimantMasterDao.createOrUpdateClaimantMaster(claimantMasterEntity);
				} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
					claimantMasterEntity = new ClaimantMasterEntity();
					claimantMasterEntity.setAction("New");
					claimantMasterEntity
							.setClaimantFirstName(cmClosureWorkList.getClaimantMasterEntity().getClaimantFirstName());
					claimantMasterEntity
							.setClaimantLastName(cmClosureWorkList.getClaimantMasterEntity().getClaimantLastName());
					claimantMasterEntity.setClaimantMiddleInitial(
							cmClosureWorkList.getClaimantMasterEntity().getClaimantMiddleInitial());
					claimantMasterEntity.setClaimantSsn(cmClosureWorkList.getClaimantMasterEntity().getClaimantSsn());
					claimantMasterEntity = claimantMasterDao.createOrUpdateClaimantMaster(claimantMasterEntity);
				}

				InjuryEntity injuryEntity = null;
				// udpate TNC_CLT_INJURY

				if (cmClosureWorkList.getInjuryEntity().getClaimTranNumber() != null) {
					injuryEntity = injuryDao.getInjuryByClaimTransNumber(cmClosureWorkList.getInjuryEntity().getClaimTranNumber());
				}
				if ((injuryEntity != null) && (injuryEntity.getClaimantId() != null)) {
					injuryEntity.setAction("Edit");
					cmClosureWorkList.getInjuryEntity()
							.setClaimTranNumber(Long.parseLong(String.valueOf(injuryEntity.getClaimTranNumber())));
					injuryEntity.setStateFileNumber(cmClosureWorkList.getInjuryEntity().getStateFileNumber());
					injuryEntity.setStateFileYear(cmClosureWorkList.getInjuryEntity().getStateFileYear());
					injuryEntity.setEmployeeFirstName(cmClosureWorkList.getInjuryEntity().getEmployeeFirstName());
					injuryEntity.setEmployeeMiddleInit(cmClosureWorkList.getInjuryEntity().getEmployeeMiddleInit());
					injuryEntity.setEmployeeLastName(cmClosureWorkList.getInjuryEntity().getEmployeeLastName());
					injuryEntity.setClaimEmployerName(cmClosureWorkList.getInjuryEntity().getClaimEmployerName());
					injuryEntity.setInsurerClaimNumber(cmClosureWorkList.getInjuryEntity().getInsurerClaimNumber()); // need
																															// to
					injuryEntity.setDateofInjury(cmClosureWorkList.getInjuryEntity().getDateofInjury());

					injuryEntity = worklistFormEntryDao.createOrUpdateInjury(injuryEntity);
				} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
					injuryEntity = new InjuryEntity();
					injuryEntity.setAction("New");
					injuryEntity.setStateFileNumber(cmClosureWorkList.getInjuryEntity().getStateFileNumber());
					injuryEntity.setStateFileYear(cmClosureWorkList.getInjuryEntity().getStateFileYear());
					injuryEntity.setEmployeeFirstName(cmClosureWorkList.getInjuryEntity().getEmployeeFirstName());
					injuryEntity.setEmployeeMiddleInit(cmClosureWorkList.getInjuryEntity().getEmployeeMiddleInit());
					injuryEntity.setEmployeeLastName(cmClosureWorkList.getInjuryEntity().getEmployeeLastName());
					injuryEntity.setClaimEmployerName(cmClosureWorkList.getInjuryEntity().getClaimEmployerName());
					injuryEntity.setInsurerClaimNumber(cmClosureWorkList.getInjuryEntity().getInsurerClaimNumber()); // need
																															// to
					injuryEntity.setDateofInjury(cmClosureWorkList.getInjuryEntity().getDateofInjury());

					injuryEntity = worklistFormEntryDao.createOrUpdateInjury(injuryEntity);
				}

				// TNC_EMT_EMPLOYER_ADDRESS
				if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& cmClosureWorkList.getEmployerAddressEntity().getEmployerId() != null) {
					EmployerAddressEntity employerAddressEntity = employerMasterDao.getEmployerAddressByEmployeeId(
							cmClosureWorkList.getEmployerAddressEntity().getEmployerId());
					employerAddressEntity.setAction("Edit");
					employerAddressEntity.setAddress1(cmClosureWorkList.getEmployerAddressEntity().getAddress1());
					employerAddressEntity.setCity(cmClosureWorkList.getEmployerAddressEntity().getCity());
					employerAddressEntity.setZip1(cmClosureWorkList.getEmployerAddressEntity().getZip1());
					employerAddressEntity.setZip2(cmClosureWorkList.getEmployerAddressEntity().getZip2());

					employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
				} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
					EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();
					employerAddressEntity.setAction("New");
					employerAddressEntity.setAddress1(cmClosureWorkList.getEmployerAddressEntity().getAddress1());
					employerAddressEntity.setCity(cmClosureWorkList.getEmployerAddressEntity().getCity());
					employerAddressEntity.setZip1(cmClosureWorkList.getEmployerAddressEntity().getZip1());
					employerAddressEntity.setZip2(cmClosureWorkList.getEmployerAddressEntity().getZip2());
					employerAddressEntity.setAction(cmClosureWorkList.getAction());
					employerMasterDao.createOrUpdateEmployerAddress(employerAddressEntity);
				}
				EmployerMasterEntity employerMasterEntity = null;
				if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& cmClosureWorkList.getEmployerMasterEntity() != null) {
					// TNC_EMT_EMPLOYER
					employerMasterEntity = employerMasterDao
							.getEmployerMasterById(cmClosureWorkList.getEmployerMasterEntity().getEmployerId());
				}
				if ((employerMasterEntity != null) && (employerMasterEntity.getEmployerId() != null)) {
					employerMasterEntity.setAction("Edit");
					employerMasterEntity.setFein(cmClosureWorkList.getEmployerMasterEntity() != null
							? cmClosureWorkList.getEmployerMasterEntity().getFein()
							: null);
					employerMasterEntity.setEmployerName(cmClosureWorkList.getEmployerMasterEntity().getEmployerName());
					employerMasterDao.createOrUpdateEmployerMaster(employerMasterEntity);

				} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
					employerMasterEntity = new EmployerMasterEntity();
					employerMasterEntity.setAction("New");
					employerMasterEntity.setFein(cmClosureWorkList.getEmployerMasterEntity() != null
							? cmClosureWorkList.getEmployerMasterEntity().getFein()
							: null);
					employerMasterEntity.setEmployerName(cmClosureWorkList.getEmployerMasterEntity().getEmployerName());
					employerMasterDao.createOrUpdateEmployerMaster(employerMasterEntity);
				}

				// TNC_EMT_STATE
				StateMasterEntity stateMasterEntity = null;
				if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& cmClosureWorkList.getStateMasterEntity().getStateCode() != null) {
					stateMasterEntity = employerMasterDao
							.getStateMaster(cmClosureWorkList.getStateMasterEntity().getStateCode());
				}
				if ((stateMasterEntity != null) && (stateMasterEntity.getStateCode() != null)) {
					stateMasterEntity.setAction("Edit");
					stateMasterEntity.setStateCode(cmClosureWorkList.getStateMasterEntity().getStateCode());
					stateMasterEntity.setStateName(cmClosureWorkList.getStateMasterEntity().getStateName());
					employerMasterDao.createOrUpdateStateMaster(stateMasterEntity);

				} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
					stateMasterEntity = new StateMasterEntity();
					stateMasterEntity.setAction("New");
					stateMasterEntity.setStateCode(cmClosureWorkList.getStateMasterEntity().getStateCode());
					stateMasterEntity.setStateName(cmClosureWorkList.getStateMasterEntity().getStateName());
					//employerMasterDao.createOrUpdateStateMaster(stateMasterEntity);
				}

				// TNC_COT_CARRIER_ADDRESS for Insurance Carrier need to change
				CarrierAddressEntity carrierAddressEntity = new CarrierAddressEntity();
				// String addressId = "505";
				carrierAddressEntity.setCarrierAddrId(cmClosureWorkList.getCarrierAddressEntity().getCarrierAddrId());
				carrierAddressEntity.setStreet1(cmClosureWorkList.getCarrierAddressEntity().getStreet1());
				carrierAddressEntity.setStreet2(cmClosureWorkList.getCarrierAddressEntity().getStreet2());
				carrierAddressEntity.setZip1(cmClosureWorkList.getCarrierAddressEntity().getZip1());
				carrierAddressEntity.setZip2(cmClosureWorkList.getCarrierAddressEntity().getZip2());
				carrierAddressEntity.setAddrType(cmClosureWorkList.getCarrierAddressEntity().getAddrType());
				carrierAddressEntity.setStateCode(cmClosureWorkList.getCarrierAddressEntity().getStateCode());
				carrierAddressEntity.setCityName(cmClosureWorkList.getCarrierAddressEntity().getCityName());
				if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& cmClosureWorkList.getCarrierAddressEntity().getCarrierAddrId() != null) {
					carrierAddressEntity.setAction("Edit");
					carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
				} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
					carrierAddressEntity.setAction(cmClosureWorkList.getAction());
					carrierDao.createOrUpdateCarrierAddress(carrierAddressEntity);
				}

				// TNC_COT_TPA_ADDRESS
				TPAMasterAddressEntity tpaMasterAddressEntity = new TPAMasterAddressEntity();
				tpaMasterAddressEntity.setAddressId(cmClosureWorkList.getTpaMasterAddressEntity().getAddressId()); // addressId
				tpaMasterAddressEntity.setAddrType(cmClosureWorkList.getTpaMasterAddressEntity().getAddrType());
				tpaMasterAddressEntity.setStreet1(cmClosureWorkList.getTpaMasterAddressEntity().getStreet1());
				tpaMasterAddressEntity.setStreet2(cmClosureWorkList.getTpaMasterAddressEntity().getStreet2());
				tpaMasterAddressEntity.setZip1(cmClosureWorkList.getTpaMasterAddressEntity().getZip1());
				tpaMasterAddressEntity.setZip2(cmClosureWorkList.getTpaMasterAddressEntity().getZip2());
				tpaMasterAddressEntity.setStateCode(cmClosureWorkList.getTpaMasterAddressEntity().getStateCode());
				tpaMasterAddressEntity.setCityName(cmClosureWorkList.getTpaMasterAddressEntity().getCityName());
				if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit")
						&& cmClosureWorkList.getTpaMasterAddressEntity().getAddressId() != null) {
					tpaMasterAddressEntity.setAction(cmClosureWorkList.getAction());
					tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
				} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
					tpaMasterAddressEntity.setAction(cmClosureWorkList.getAction());
					tpaDao.createOrUpdateTPAAddress(tpaMasterAddressEntity);
				}
				cmClosureWorkList.setSuccess(true);
		return cmClosureWorkList;
		
	}

	public CMClosureWorkList saveOrUpdateCMClosureDetails(CMClosureWorkList cmClosureWorkList) throws ApplicationException {
		//TNC_CUT_CM_CLOS_H 
		
		CMCloseHeaderEntity cmCloseHeaderEntity=new CMCloseHeaderEntity();
		cmCloseHeaderEntity.setConformationNbr(cmClosureWorkList.getCmCloseHeaderEntity().getConformationNbr());
		cmCloseHeaderEntity.setCmClosureId(cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId());
		cmCloseHeaderEntity.setCmNoteId(cmClosureWorkList.getCmCloseHeaderEntity().getCmNoteId());
		cmCloseHeaderEntity.setDateCseClosure(cmClosureWorkList.getCmCloseHeaderEntity().getDateCseClosure());
		cmCloseHeaderEntity.setNbrOfWksOpn(cmClosureWorkList.getCmCloseHeaderEntity().getNbrOfWksOpn());
		cmCloseHeaderEntity.setClosureCode(cmClosureWorkList.getCmCloseHeaderEntity().getClosureCode());
		cmCloseHeaderEntity.setMedSvgsAmount(cmClosureWorkList.getCmCloseHeaderEntity().getMedSvgsAmount());
		cmCloseHeaderEntity.setIdmtySvgsAmount(cmClosureWorkList.getCmCloseHeaderEntity().getIdmtySvgsAmount());
		cmCloseHeaderEntity.setCmPrvrRgstId(cmClosureWorkList.getCmCloseHeaderEntity().getCmPrvrRgstId());
		cmCloseHeaderEntity.setMedSvgsComment(cmClosureWorkList.getCmCloseHeaderEntity().getMedSvgsComment());
		cmCloseHeaderEntity.setIdmtySvgsComment(cmClosureWorkList.getCmCloseHeaderEntity().getIdmtySvgsComment());
		cmCloseHeaderEntity.setDateStReceived(cmClosureWorkList.getCmCloseHeaderEntity().getDateStReceived());
		cmCloseHeaderEntity.setRtwDate(cmClosureWorkList.getCmCloseHeaderEntity().getRtwDate());
		cmCloseHeaderEntity.setPhysicalTherpInd(cmClosureWorkList.getCmCloseHeaderEntity().getPhysicalTherpInd());
		cmCloseHeaderEntity.setComment(cmClosureWorkList.getCmCloseHeaderEntity().getComment());
		if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit") && cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId()!= null) {
			cmCloseHeaderEntity.setAction(cmClosureWorkList.getAction());
			cmClosureHeaderDao.createOrUpdateClosureHeader(cmCloseHeaderEntity);
		} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
			cmCloseHeaderEntity.setAction(cmClosureWorkList.getAction());
			cmClosureHeaderDao.createOrUpdateClosureHeader(cmCloseHeaderEntity);
		}
		cmClosureWorkList.setSuccess(true);
		return cmClosureWorkList;
	}

	@Override
	public CMClosureWorkList saveOrUpdateCMClousurePhysician(CMClosureWorkList cmClosureWorkList)
			throws ApplicationException {
		
		CmClosureD4Entity cmClosureD4Entity=new CmClosureD4Entity();
		cmClosureD4Entity.setCmClosureId(cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId());
		cmClosureD4Entity.setCmMedCarweFirstName(cmClosureWorkList.getCmClosureD4Entity().getCmMedCarweFirstName());
		cmClosureD4Entity.setCmMedCarweMidInit(cmClosureWorkList.getCmClosureD4Entity().getCmMedCarweMidInit());
		cmClosureD4Entity.setCmMedCarweLastName(cmClosureWorkList.getCmClosureD4Entity().getCmMedCarweLastName());
		//cmClosureD4Entity.setCmMedCarweFirstName(cmClosureWorkList.getCmClosureD4Entity().getCmMedCarweFirstName());
		//cmClosureD4Entity.setCmLicNumber(cmClosureWorkList.getCmClosureD4Entity().getCmLicNumber());
		cmClosureD4Entity.setCmMedCareId(cmClosureWorkList.getCmClosureD4Entity().getCmMedCareId());
		if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit") && cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId()!= null) {
			cmClosureD4Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD4Dao.createOrUpdateClosurePhysician(cmClosureD4Entity);
		} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
			cmClosureD4Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD4Dao.createOrUpdateClosurePhysician(cmClosureD4Entity);
		}

		cmClosureWorkList.setSuccess(true);
      return cmClosureWorkList;
	}
	
	@Override
	public CMClosureWorkList saveOrUpdateCMClousureDiagnosis(CMClosureWorkList cmClosureWorkList)
			throws ApplicationException {
		
		CmClosureD1Entity cmDiagnosisD1Entity = new CmClosureD1Entity();
		cmDiagnosisD1Entity.setCmClosureId(cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId());
		cmDiagnosisD1Entity.setCmDiagnosisCodeCh10(cmClosureWorkList.getCmClosureD1Entity().getCmDiagnosisCodeCh10());
		if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit") && cmClosureWorkList.getCmClosureD1Entity().getCmClosureId()!= null) {
			cmDiagnosisD1Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD1Dao.createOrUpdateClosureDignosis(cmDiagnosisD1Entity);
		} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
			cmDiagnosisD1Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD1Dao.createOrUpdateClosureDignosis(cmDiagnosisD1Entity);
		}
		
		CmClosureD2Entity cmDiagnosisD2Entity = new CmClosureD2Entity();
		cmDiagnosisD2Entity.setCmClosureId(cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId());
		cmDiagnosisD2Entity.setProcedureCode(cmClosureWorkList.getCmClosureD2Entity().getProcedureCode());
		if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit") && cmClosureWorkList.getCmClosureD2Entity().getCmClosureId()!= null) {
			cmDiagnosisD2Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD2Dao.createOrUpdateClosureDignosis(cmDiagnosisD2Entity);
		} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
			cmDiagnosisD2Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD2Dao.createOrUpdateClosureDignosis(cmDiagnosisD2Entity);
		}
		
		cmClosureWorkList.setSuccess(true);
	      return cmClosureWorkList;
	}

	@Override
	public CMClosureWorkList saveOrUpdateCMClousureCaseManagement(CMClosureWorkList cmClosureWorkList)
			throws ApplicationException {
		CmClosureD6Entity caseManagementD6Entity = new CmClosureD6Entity();
		caseManagementD6Entity.setCmClosureId(cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId());
		caseManagementD6Entity.setCmPriRegNum(cmClosureWorkList.getCmClosureD6Entity().getCmPriRegNum());
		caseManagementD6Entity.setCmSecRegNbr(cmClosureWorkList.getCmClosureD6Entity().getCmSecRegNbr());
		caseManagementD6Entity.setCmTerRegNbr(cmClosureWorkList.getCmClosureD6Entity().getCmTerRegNbr());
		caseManagementD6Entity.setEmpAbleReturnInd(cmClosureWorkList.getCmClosureD6Entity().getEmpAbleReturnInd());
		caseManagementD6Entity.setEmpAbleRtw(cmClosureWorkList.getCmClosureD6Entity().getEmpAbleRtw());
		caseManagementD6Entity.setEmpPrscrOpiodsInd(cmClosureWorkList.getCmClosureD6Entity().getEmpPrscrOpiodsInd());
		caseManagementD6Entity.setEmprPrscrOpiods(cmClosureWorkList.getCmClosureD6Entity().getEmprPrscrOpiods());
		caseManagementD6Entity.setEeNoteClmClosureInd(cmClosureWorkList.getCmClosureD6Entity().getEeNoteClmClosureInd());
		caseManagementD6Entity.setEeNoteClaimClosure(cmClosureWorkList.getCmClosureD6Entity().getEeNoteClaimClosure());
		caseManagementD6Entity.setAccessToCare(cmClosureWorkList.getCmClosureD6Entity().getAccessToCare());
		caseManagementD6Entity.setAccessToCareInd(cmClosureWorkList.getCmClosureD6Entity().getAccessToCareInd());
		if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit") && cmClosureWorkList.getCmClosureD6Entity().getCmClosureId()!= null) {
			caseManagementD6Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD6Dao.createOrUpdateCaseManagement(caseManagementD6Entity);
		} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
			caseManagementD6Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD6Dao.createOrUpdateCaseManagement(caseManagementD6Entity);
		}
		
		CMIndividualRegisterEntity individualRegisterEntity =new CMIndividualRegisterEntity();
		 if(null !=cmClosureWorkList.getCmIndividualRegisterEntity().getIndividualRegisterID()) {
		individualRegisterEntity.setIndividualRegisterID(cmClosureWorkList.getCmIndividualRegisterEntity().getIndividualRegisterID());
		individualRegisterEntity.setIndividualFisrtName(cmClosureWorkList.getCmIndividualRegisterEntity().getIndividualFisrtName());
		individualRegisterEntity.setIndividualMidIntial(cmClosureWorkList.getCmIndividualRegisterEntity().getIndividualMidIntial());
		individualRegisterEntity.setIndividualLastName(cmClosureWorkList.getCmIndividualRegisterEntity().getIndividualLastName());
		 }
		
		
		if(cmClosureWorkList.getAction().equalsIgnoreCase("Edit") ) {
			individualRegisterEntity.setAction(cmClosureWorkList.getAction());
			caseManagementDao.createOrUpdateCMIndividualRegisterEntity(individualRegisterEntity);
		} else if(cmClosureWorkList.getAction().equalsIgnoreCase("New") ) {
			individualRegisterEntity.setAction(cmClosureWorkList.getAction());
			caseManagementDao.createOrUpdateCMIndividualRegisterEntity(individualRegisterEntity);
		}
		
		if (null !=cmClosureWorkList.getCmCaseManagers().getIndividualSecRegisterID() ) {
			individualRegisterEntity.setIndividualRegisterID(cmClosureWorkList.getCmCaseManagers().getIndividualSecRegisterID());
			individualRegisterEntity.setIndividualFisrtName(cmClosureWorkList.getCmCaseManagers().getIndividualSecFisrtName());
			individualRegisterEntity.setIndividualMidIntial(cmClosureWorkList.getCmCaseManagers().getIndividualSecMidIntial());
			individualRegisterEntity.setIndividualLastName(cmClosureWorkList.getCmCaseManagers().getIndividualSecLastName());
			if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit")) {
				individualRegisterEntity.setAction(cmClosureWorkList.getAction());
				caseManagementDao.createOrUpdateCMIndividualRegisterEntity(individualRegisterEntity);
			} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
				individualRegisterEntity.setAction(cmClosureWorkList.getAction());
				caseManagementDao.createOrUpdateCMIndividualRegisterEntity(individualRegisterEntity);
			}
		}
		
		if(null !=cmClosureWorkList.getCmCaseManagers().getIndividualTerRegisterID() ) {
			individualRegisterEntity.setIndividualRegisterID(cmClosureWorkList.getCmCaseManagers().getIndividualTerRegisterID());
			individualRegisterEntity.setIndividualFisrtName(cmClosureWorkList.getCmCaseManagers().getIndividualTerFisrtName());
			individualRegisterEntity.setIndividualMidIntial(cmClosureWorkList.getCmCaseManagers().getIndividualTerMidIntial());
			individualRegisterEntity.setIndividualLastName(cmClosureWorkList.getCmCaseManagers().getIndividualTerLastName());
			if(cmClosureWorkList.getAction().equalsIgnoreCase("Edit") ) {
				individualRegisterEntity.setAction(cmClosureWorkList.getAction());
				caseManagementDao.createOrUpdateCMIndividualRegisterEntity(individualRegisterEntity);
			} else if(cmClosureWorkList.getAction().equalsIgnoreCase("New") ) {
				individualRegisterEntity.setAction(cmClosureWorkList.getAction());
				caseManagementDao.createOrUpdateCMIndividualRegisterEntity(individualRegisterEntity);
			}
			}
		
		
		CMPrvrRegistrationEntity cmPrvrRegistrationEntity=new  CMPrvrRegistrationEntity();
		cmPrvrRegistrationEntity.setRegistrationID(cmClosureWorkList.getCmCloseHeaderEntity().getCmPrvrRgstId());
		cmPrvrRegistrationEntity.setProviderCompanyName(cmClosureWorkList.getCmProviderRegisterEntity().getProviderCompanyName());
		cmPrvrRegistrationEntity.setRegistrationNbr(cmClosureWorkList.getCmProviderRegisterEntity().getRegistrationNbr());
		if(cmClosureWorkList.getAction().equalsIgnoreCase("Edit") ) {
			cmPrvrRegistrationEntity.setAction(cmClosureWorkList.getAction());
			caseManagementDao.createOrUpdateCMPrvrRegistrationEntity(cmPrvrRegistrationEntity);
		} else if(cmClosureWorkList.getAction().equalsIgnoreCase("New") ) {
			cmPrvrRegistrationEntity.setAction(cmClosureWorkList.getAction());
			caseManagementDao.createOrUpdateCMPrvrRegistrationEntity(cmPrvrRegistrationEntity);
		}
		
		cmClosureWorkList.setSuccess(true);
	      return cmClosureWorkList;
	}

	@Override
	public CMClosureWorkList saveOrUpdateCMClousureSaving(CMClosureWorkList cmClosureWorkList)
			throws ApplicationException {
		CmClosureD3Entity cmClosureD3Entity = new CmClosureD3Entity();

		cmClosureD3Entity.setCmClosureId(cmClosureWorkList.getCmCloseHeaderEntity().getCmClosureId());
		cmClosureD3Entity.setCmRsnId(cmClosureWorkList.getCmClosureD3Entity().getCmRsnId());
		if (cmClosureWorkList.getAction().equalsIgnoreCase("Edit")) {
			cmClosureD3Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD3Dao.createOrUpdateCmClosureSaving(cmClosureD3Entity);
		} else if (cmClosureWorkList.getAction().equalsIgnoreCase("New")) {
			cmClosureD3Entity.setAction(cmClosureWorkList.getAction());
			cmClosureD3Dao.createOrUpdateCmClosureSaving(cmClosureD3Entity);
		}

		cmClosureWorkList.setSuccess(true);
		return cmClosureWorkList;
	}

	@Override
	public Long getNewSequencecmCloseHeaderEntity() throws ApplicationException {
		return courtOrderDao.getNewSequenceId("TNC_CUT_CM_CLOS_H_SEQ");
		
	}

}