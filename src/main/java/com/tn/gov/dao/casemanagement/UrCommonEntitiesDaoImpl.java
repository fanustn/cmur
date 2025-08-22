package com.tn.gov.dao.casemanagement;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tn.gov.UserUtil;
import com.tn.gov.dao.CourtOrderDao;
import com.tn.gov.entity.cm.CMMediCarePrvrEntity;
import com.tn.gov.entity.cm.CMTreatingFacilityEntity;
import com.tn.gov.entity.cm.PortalFormLogEntity;
import com.tn.gov.entity.cm.URAuthTreatingPhysicianEntity;
import com.tn.gov.entity.cm.URClosureChiroDEntity;
import com.tn.gov.entity.cm.URClosureChiroHEntity;
import com.tn.gov.entity.cm.URClosureConcurrentDEntity;
import com.tn.gov.entity.cm.URClosureConcurrentHEntity;
import com.tn.gov.entity.cm.URClosureHEntity;
import com.tn.gov.entity.cm.URClosurePreAdmissionDEntity;
import com.tn.gov.entity.cm.URClosureRetroHEntity;
import com.tn.gov.entity.cm.URClosureTreatmentEntity;
import com.tn.gov.entity.cm.URPrvrRegistrationHEntity;
import com.tn.gov.entity.cm.UrClosureAdjusterEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherDEntity;
import com.tn.gov.entity.cm.UrClosurePhysicianTherHEntity;
import com.tn.gov.entity.cm.UrClosureRetroDEntity;
import com.tn.gov.entity.coverage.CarrierMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.util.CustomHibernateDaoSupport;
import com.tn.gov.util.MessagesUtil;

@Repository("urCommonEntitiesDao")
public class UrCommonEntitiesDaoImpl extends CustomHibernateDaoSupport implements UrCommonEntitiesDao {
	private static final Logger log = LogManager.getLogger(UrCommonEntitiesDaoImpl.class);
	@Autowired
	CourtOrderDao courtOrderDao;
	@Autowired
	private MessagesUtil messageUtil;

	@Override
	public URClosureHEntity urClosureHentitySaveOrUpdate(URClosureHEntity urClosureHEntity) throws ApplicationException {

		Session newSession = null;

		Date newDate = new Date();
		List<URClosureHEntity> urCloseHeaderUpdateList = null;
		try {
			String seqName = "TNC_CUT_UR_CLOS_H_SEQ";
			newSession = getSession();
			newSession.beginTransaction();
			if (urClosureHEntity.getAction().equalsIgnoreCase("NEW")) {

				urClosureHEntity.setUrClosureId(getSequenceId(newSession,seqName));
				urClosureHEntity.setDateCreated(newDate);
				urClosureHEntity.setLastUpdatedDate(newDate);
				newSession.save(urClosureHEntity);
			} else if (urClosureHEntity.getAction().equalsIgnoreCase("EDIT")) {

				urCloseHeaderUpdateList = (List<URClosureHEntity>) newSession.createCriteria(URClosureHEntity.class).add(Restrictions.eq("urClosureId", urClosureHEntity.getUrClosureId())).list();
				URClosureHEntity urCloseHeaderUpdate = urCloseHeaderUpdateList.get(0);

				urCloseHeaderUpdate.setUrClosureId(urClosureHEntity.getUrClosureId());

				urCloseHeaderUpdate.setAdmaReviewInd(urClosureHEntity.getAdmaReviewInd());
				urCloseHeaderUpdate.setCncurReviewInd(urClosureHEntity.getCncurReviewInd());
				urCloseHeaderUpdate.setRtrsprReviewInd(urClosureHEntity.getRtrsprReviewInd());
				urCloseHeaderUpdate.setPhysicalTherepyReviewInd(urClosureHEntity.getPhysicalTherepyReviewInd());
				urCloseHeaderUpdate.setNoActionTakenInd(urClosureHEntity.getNoActionTakenInd());
				urCloseHeaderUpdate.setUrCost(urClosureHEntity.getUrCost());
				urCloseHeaderUpdate.setRevName(urClosureHEntity.getRevName());
				urCloseHeaderUpdate.setDateStateRecieved(urClosureHEntity.getDateStateRecieved());
				urCloseHeaderUpdate.setComment(urClosureHEntity.getComment());
				urCloseHeaderUpdate.setMedCareId(urClosureHEntity.getMedCareId());
				urCloseHeaderUpdate.setClaimTranNumber(urClosureHEntity.getClaimTranNumber());
				urCloseHeaderUpdate.setLastUpdatedDate(urClosureHEntity.getLastUpdatedDate());
				urCloseHeaderUpdate.setLastUpdatedBy(urClosureHEntity.getLastUpdatedBy());
				newSession.saveOrUpdate(urCloseHeaderUpdate);

			}
			newSession.getTransaction().commit();

		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urClosureHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}
		return urClosureHEntity;

	}
	

	private Long getSequenceId(Session newSession, String  sequenceName) throws ApplicationException {
		//Session newSession = null;
		Query sequenceQuery = null;
		Long nextSequenceNumber = null;
		try {
			//newSession = getSession();
			log.info("Getting Sequence ::sequenceName ");
			sequenceQuery = newSession.createSQLQuery(
					"SELECT TO_NUMBER( TO_CHAR(SYSDATE, 'YYYY') || LPAD("+sequenceName+".NEXTVAL, 6, '0') )  FROM DUAL");
			Object claimTranObj = sequenceQuery.uniqueResult();
			nextSequenceNumber = Long.parseLong(claimTranObj.toString());
		} catch (Exception ex) {
			log.error("getNewSequence => Unable to get new  sequence: " + ex);
			throw new ApplicationException(messageUtil.message("injury.save.error"), ex);
		} finally {
			//closeSession(newSession);
		}
		return nextSequenceNumber;
	}
	

	@Override
	public URPrvrRegistrationHEntity urClosurePrvrRegistrationHSaveOrUpdate(URPrvrRegistrationHEntity urPrvrRegistrationHEntity)
			throws ApplicationException {
		
		Session newSession = null;

		Date newDate = new Date();
		List<URPrvrRegistrationHEntity> urPrvrRegistrationHEntityUpdtList = null;
		try {
			String seqName = "TNC_CUT_UR_PRVR_RGST_H_SEQ";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urPrvrRegistrationHEntity.getAction().equalsIgnoreCase("NEW")) {
				urPrvrRegistrationHEntity.setUrRegistrationID(getSequenceId(newSession, seqName));
				urPrvrRegistrationHEntity.setUrRegistrationNbr(urPrvrRegistrationHEntity.getUrRegistrationNbr());
				urPrvrRegistrationHEntity.setDateFormRecieved(newDate);
				urPrvrRegistrationHEntity.setDateCreated(newDate);
				urPrvrRegistrationHEntity.setLastUpdatedDate(newDate);
				newSession.save(urPrvrRegistrationHEntity);
				
			}else if(urPrvrRegistrationHEntity.getAction().equalsIgnoreCase("EDIT")){
				urPrvrRegistrationHEntityUpdtList = (List<URPrvrRegistrationHEntity>) newSession.createCriteria(URPrvrRegistrationHEntity.class).add(Restrictions.eq("urRegistrationID", urPrvrRegistrationHEntity.getUrRegistrationID())).list();
				
				URPrvrRegistrationHEntity urPrvrRegistrationHEntityUpadate = urPrvrRegistrationHEntityUpdtList.get(0);
				urPrvrRegistrationHEntityUpadate.setUrRegistrationNbr(urPrvrRegistrationHEntity.getUrRegistrationNbr());
				urPrvrRegistrationHEntityUpadate.setLastUpdatedBy(urPrvrRegistrationHEntity.getUserId());
				urPrvrRegistrationHEntityUpadate.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urPrvrRegistrationHEntityUpadate);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urClosureHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urPrvrRegistrationHEntity;
	}

	
	
	@Override
	public CMMediCarePrvrEntity urClosureMediCareProvSaveOrUpdate(CMMediCarePrvrEntity cmMediCarePrvrEntity)
			throws ApplicationException {
		
		Session newSession = null;

		Date newDate = new Date();
		List<CMMediCarePrvrEntity> cmMediCarePrvrEntityUpdtList = null;
		try {
			String seqName = "TNC_CUT_CM_MED_CARE_SEQ";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(cmMediCarePrvrEntity.getAction().equalsIgnoreCase("NEW")) {
				cmMediCarePrvrEntity.setMedCareId(cmMediCarePrvrEntity.getMedCareId());
				cmMediCarePrvrEntity.setDateCreated(newDate);
				cmMediCarePrvrEntity.setLastUpdatedDate(newDate);
				newSession.save(cmMediCarePrvrEntity);
				
			}else if(cmMediCarePrvrEntity.getAction().equalsIgnoreCase("EDIT")){
				cmMediCarePrvrEntityUpdtList = (List<CMMediCarePrvrEntity>) newSession.createCriteria(CMMediCarePrvrEntity.class).add(Restrictions.eq("medCareId", cmMediCarePrvrEntity.getMedCareId())).list();
				
				CMMediCarePrvrEntity cmMediCarePrvrEntityUpadate = cmMediCarePrvrEntityUpdtList.get(0);
				cmMediCarePrvrEntityUpadate.setMiddleName(cmMediCarePrvrEntity.getMiddleName());
				cmMediCarePrvrEntityUpadate.setFirstName(cmMediCarePrvrEntity.getFirstName());
				cmMediCarePrvrEntityUpadate.setLastName(cmMediCarePrvrEntity.getLastName());
				cmMediCarePrvrEntityUpadate.setLicenseNbr(cmMediCarePrvrEntity.getLicenseNbr());
				cmMediCarePrvrEntityUpadate.setLastUpdatedBy(cmMediCarePrvrEntity.getUserId());
				cmMediCarePrvrEntityUpadate.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(cmMediCarePrvrEntityUpadate);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urClosureHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return cmMediCarePrvrEntity;
	}
	
	@Override
	public CMTreatingFacilityEntity urClosureTreatingFacilitySaveOrUpdate(CMTreatingFacilityEntity urClosureTreatmentFacltyEntity)
			throws ApplicationException {
		
		Session newSession = null;

		Date newDate = new Date();
		List<CMTreatingFacilityEntity > urClosureTreatmentEntityFaclityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_treating_facility";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosureTreatmentFacltyEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureTreatmentFacltyEntity.setFacilityId(urClosureTreatmentFacltyEntity.getFacilityId());
				urClosureTreatmentFacltyEntity.setDateCreated(newDate);
				urClosureTreatmentFacltyEntity.setLastUpdatedDate(newDate);
				newSession.save(urClosureTreatmentFacltyEntity);
				
			}else if(urClosureTreatmentFacltyEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosureTreatmentEntityFaclityUpdtList = (List<CMTreatingFacilityEntity>) newSession.createCriteria(URClosureTreatmentEntity.class).add(Restrictions.eq("urClosureId", urClosureTreatmentFacltyEntity.getFacilityId())).list();
				
				CMTreatingFacilityEntity urClosureTreatmentEntityFaciltyUpadate = urClosureTreatmentEntityFaclityUpdtList.get(0);
				urClosureTreatmentEntityFaciltyUpadate.setStreet1(urClosureTreatmentFacltyEntity.getStreet1());
				urClosureTreatmentEntityFaciltyUpadate.setStreet2(urClosureTreatmentFacltyEntity.getStreet2());
				urClosureTreatmentEntityFaciltyUpadate.setCity(urClosureTreatmentFacltyEntity.getCity());
				urClosureTreatmentEntityFaciltyUpadate.setLastUpdatedBy(urClosureTreatmentFacltyEntity.getUserId());
				urClosureTreatmentEntityFaciltyUpadate.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urClosureTreatmentEntityFaciltyUpadate);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urClosureTreatmentEntityFaciltyUpadate: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureTreatmentFacltyEntity;
	}
	
	

	@Override
	public URAuthTreatingPhysicianEntity urClosureAuthrTreatPhysEntySaveOrUpdate(URAuthTreatingPhysicianEntity urAuthTreatingPhysicianEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<URAuthTreatingPhysicianEntity > urAuthTreatingPhysicianEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_auth_treat_physn";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urAuthTreatingPhysicianEntity.getAction().equalsIgnoreCase("NEW")) {
				urAuthTreatingPhysicianEntity.setAuthPhysicianId(urAuthTreatingPhysicianEntity.getAuthPhysicianId());
				urAuthTreatingPhysicianEntity.setDateCreated(newDate);
				urAuthTreatingPhysicianEntity.setLastUpdatedDate(newDate);
				newSession.save(urAuthTreatingPhysicianEntity);
				
			}else if(urAuthTreatingPhysicianEntity.getAction().equalsIgnoreCase("EDIT")){
				urAuthTreatingPhysicianEntityUpdtList = (List<URAuthTreatingPhysicianEntity>) newSession.createCriteria(URAuthTreatingPhysicianEntity.class).add(Restrictions.eq("authPhysicianId", urAuthTreatingPhysicianEntity.getAuthPhysicianId())).list();
				
				URAuthTreatingPhysicianEntity urClosureTreatmentEntityFaciltyUpadate = urAuthTreatingPhysicianEntityUpdtList.get(0);
				urClosureTreatmentEntityFaciltyUpadate.setAuthStreet1(urAuthTreatingPhysicianEntity.getAuthStreet1());
				urClosureTreatmentEntityFaciltyUpadate.setAuthStreet2(urAuthTreatingPhysicianEntity.getAuthStreet2());
				urClosureTreatmentEntityFaciltyUpadate.setAuthCity(urAuthTreatingPhysicianEntity.getAuthCity());
				urClosureTreatmentEntityFaciltyUpadate.setAuthZip1(urAuthTreatingPhysicianEntity.getAuthZip1());
				urClosureTreatmentEntityFaciltyUpadate.setAuthZip2(urAuthTreatingPhysicianEntity.getAuthZip2());
				urClosureTreatmentEntityFaciltyUpadate.setAuthPhNumber(urAuthTreatingPhysicianEntity.getAuthPhNumber());
				urClosureTreatmentEntityFaciltyUpadate.setAuthState(urAuthTreatingPhysicianEntity.getAuthState());
				urClosureTreatmentEntityFaciltyUpadate.setAuthFax(urAuthTreatingPhysicianEntity.getAuthFax());
				urClosureTreatmentEntityFaciltyUpadate.setLastUpdatedBy(urAuthTreatingPhysicianEntity.getUserId());
				urClosureTreatmentEntityFaciltyUpadate.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urClosureTreatmentEntityFaciltyUpadate);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urAuthTreatingPhysicianEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urAuthTreatingPhysicianEntity;
	}
	
	
	@Override
	public PortalFormLogEntity urClosurePortalFormEntySaveOrUpdate(PortalFormLogEntity portalFormLogEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<PortalFormLogEntity > portalFormLogEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_portal_form_log";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(portalFormLogEntity.getAction().equalsIgnoreCase("NEW")) {
				//required sequence here.
				//portalFormLogEntity.setFormLogId(1);
				portalFormLogEntity.setFormTranNum(portalFormLogEntity.getFormTranNum());
			//	portalFormLogEntity.setDateCreated(newDate);
			//	portalFormLogEntity.setLastUpdatedDate(newDate);
				newSession.save(portalFormLogEntity);
				
			}else if(portalFormLogEntity.getAction().equalsIgnoreCase("EDIT")){
				portalFormLogEntityUpdtList = (List<PortalFormLogEntity>) newSession.createCriteria(PortalFormLogEntity.class).add(Restrictions.eq("formLogId", portalFormLogEntity.getFormLogId())).list();
				
				PortalFormLogEntity portalFormLogEntityUpdate = portalFormLogEntityUpdtList.get(0);
				portalFormLogEntityUpdate.setConformNum(portalFormLogEntity.getConformNum());
				newSession.saveOrUpdate(portalFormLogEntityUpdate);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update portalFormLogEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return portalFormLogEntity;
	}
	
	
	@Override
	public URClosurePreAdmissionDEntity urClosurePreAdmnDEntySaveOrUpdate(URClosurePreAdmissionDEntity urClosurePreAdmissionDEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<URClosurePreAdmissionDEntity > urClosurePreAdmissionDEntityUpdtList = null;
		CMMediCarePrvrEntity portalFormLogEntity;
		try {
			String seqName = "tnc_cut_portal_form_log";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosurePreAdmissionDEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosurePreAdmissionDEntity.setUrClosureTd(urClosurePreAdmissionDEntity.getUrClosureTd());
				urClosurePreAdmissionDEntity.setDateCreated(newDate);
				urClosurePreAdmissionDEntity.setLastUpdatedDate(newDate);
				newSession.save(urClosurePreAdmissionDEntity);
				
			}else if(urClosurePreAdmissionDEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosurePreAdmissionDEntityUpdtList = (List<URClosurePreAdmissionDEntity>) newSession.createCriteria(URClosurePreAdmissionDEntity.class).add(Restrictions.eq("urClosureTd", urClosurePreAdmissionDEntity.getUrClosureTd())).list();
				
				URClosurePreAdmissionDEntity urClosurePreAdmissionDEntityUpdt = urClosurePreAdmissionDEntityUpdtList.get(0);
				urClosurePreAdmissionDEntityUpdt.setDespencyCode(urClosurePreAdmissionDEntity.getDespencyCode());
				urClosurePreAdmissionDEntityUpdt.setRqstLengthStay(urClosurePreAdmissionDEntity.getRqstLengthStay());
				urClosurePreAdmissionDEntityUpdt.setAuthLengthStay(urClosurePreAdmissionDEntity.getAuthLengthStay());
				urClosurePreAdmissionDEntityUpdt.setActualLengthStay(urClosurePreAdmissionDEntity.getActualLengthStay());
				urClosurePreAdmissionDEntityUpdt.setDateFrom(urClosurePreAdmissionDEntity.getDateFrom());
				urClosurePreAdmissionDEntityUpdt.setDateTo(urClosurePreAdmissionDEntity.getDateTo());
				urClosurePreAdmissionDEntityUpdt.setInPetientSavings(urClosurePreAdmissionDEntity.getInPetientSavings());
				urClosurePreAdmissionDEntityUpdt.setComment(urClosurePreAdmissionDEntity.getComment());
				urClosurePreAdmissionDEntityUpdt.setUrClosureTd(urClosurePreAdmissionDEntity.getUrClosureTd());
				newSession.saveOrUpdate(urClosurePreAdmissionDEntityUpdt);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosurePreAdmissionDEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosurePreAdmissionDEntity;
	}
	
	
	@Override
	public URClosureConcurrentDEntity urClosureconcurrentDEntySaveOrUpdate(URClosureConcurrentDEntity urClosureConcurrentDEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<URClosureConcurrentDEntity > urClosureConcurrentDEntityUpdtList = null;
		URClosureConcurrentDEntity portalFormLogEntity;
		try {
			String seqName = "tnc_cut_ur_clos_concurrent_d";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosureConcurrentDEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureConcurrentDEntity.setUrClosureId(urClosureConcurrentDEntity.getUrClosureId());
				urClosureConcurrentDEntity.setDateCreated(newDate);
				urClosureConcurrentDEntity.setLastUpdatedDate(newDate);
				newSession.save(urClosureConcurrentDEntity);
				
			}else if(urClosureConcurrentDEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosureConcurrentDEntityUpdtList = (List<URClosureConcurrentDEntity>) newSession.createCriteria(URClosureConcurrentDEntity.class).add(Restrictions.eq("urClosureId", urClosureConcurrentDEntity.getUrClosureId())).list();
				
				URClosureConcurrentDEntity urClosureConcurrentDEntityUpdt = urClosureConcurrentDEntityUpdtList.get(0);
				urClosureConcurrentDEntityUpdt.setDespencyCode(urClosureConcurrentDEntity.getDespencyCode());
				urClosureConcurrentDEntityUpdt.setAssgtId(urClosureConcurrentDEntity.getAssgtId());
				urClosureConcurrentDEntityUpdt.setCost(urClosureConcurrentDEntity.getCost());
				urClosureConcurrentDEntityUpdt.setCptCode(urClosureConcurrentDEntity.getCptCode());
				urClosureConcurrentDEntityUpdt.setDateCreated(newDate);
				urClosureConcurrentDEntityUpdt.setLastUpdatedDate(newDate);
				
				newSession.saveOrUpdate(urClosureConcurrentDEntityUpdt);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urClosureconcurrentDEntySaveOrUpdate: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureConcurrentDEntity;
	}
	
	@Override
	public URClosureConcurrentHEntity urClosureconcurrentHEntySaveOrUpdate(URClosureConcurrentHEntity urClosureConcurrentHEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<URClosureConcurrentHEntity > urClosureConcurrentHEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_concurrent_h";  
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosureConcurrentHEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureConcurrentHEntity.setUrClosureId(urClosureConcurrentHEntity.getUrClosureId());
				urClosureConcurrentHEntity.setDateCreated(newDate);
			
				newSession.save(urClosureConcurrentHEntity);
				
			}else if(urClosureConcurrentHEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosureConcurrentHEntityUpdtList = (List<URClosureConcurrentHEntity>) newSession.createCriteria(URClosureConcurrentHEntity.class).add(Restrictions.eq("urClosureId", urClosureConcurrentHEntity.getUrClosureId())).list();
				
				URClosureConcurrentHEntity urClosureConcurrentHEntityUpdt = urClosureConcurrentHEntityUpdtList.get(0);
				urClosureConcurrentHEntityUpdt.setTotSavings(urClosureConcurrentHEntity.getTotSavings());
				urClosureConcurrentHEntityUpdt.setComment(urClosureConcurrentHEntity.getComment());
				urClosureConcurrentHEntityUpdt.setLastUpdatedDate(newDate);
				
				
				newSession.saveOrUpdate(urClosureConcurrentHEntityUpdt);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosurePreAdmissionDEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureConcurrentHEntity;
	}

	@Override
	public UrClosureRetroDEntity urClosureRetroDEntitySaveOrUpdate(UrClosureRetroDEntity urClosureRetroDEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<UrClosureRetroDEntity > urClosureRetroDEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_retro_d";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosureRetroDEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureRetroDEntity.setUrClosureId(urClosureRetroDEntity.getUrClosureId());
				urClosureRetroDEntity.setDateCreated(newDate);
				newSession.save(urClosureRetroDEntity);
				
			}else if(urClosureRetroDEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosureRetroDEntityUpdtList = (List<UrClosureRetroDEntity>) newSession.createCriteria(UrClosureRetroDEntity.class).add(Restrictions.eq("urClosureId", urClosureRetroDEntity.getUrClosureId())).list();
				
				UrClosureRetroDEntity urClosureRetroDEntityUpdt = urClosureRetroDEntityUpdtList.get(0);
				urClosureRetroDEntityUpdt.setAssgtId(urClosureRetroDEntity.getAssgtId());
				urClosureRetroDEntityUpdt.setCost(urClosureRetroDEntity.getCost());
				urClosureRetroDEntityUpdt.setUrClosureId(urClosureRetroDEntity.getUrClosureId());
				urClosureRetroDEntityUpdt.setProcId(urClosureRetroDEntity.getProcId());
				urClosureRetroDEntityUpdt.setDespencyCode(urClosureRetroDEntity.getDespencyCode());
				urClosureRetroDEntityUpdt.setLastUpdatedDate(newDate);
				
				newSession.saveOrUpdate(urClosureRetroDEntityUpdt);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosurePreAdmissionDEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureRetroDEntity;
	}
	
	
	@Override
	public URClosureRetroHEntity urClosureRetroHEntitySaveOrUpdate(URClosureRetroHEntity urClosureRetroHEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<URClosureRetroHEntity > urClosureRetroHEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_retro_d";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosureRetroHEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureRetroHEntity.setUrClosureId(urClosureRetroHEntity.getUrClosureId());
				urClosureRetroHEntity.setDateCreated(newDate);
				newSession.save(urClosureRetroHEntity);
				
			}else if(urClosureRetroHEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosureRetroHEntityUpdtList = (List<URClosureRetroHEntity>) newSession.createCriteria(URClosureRetroHEntity.class).add(Restrictions.eq("urClosureId", urClosureRetroHEntity.getUrClosureId())).list();
				
				URClosureRetroHEntity urClosureRetroHEntityUpdt = urClosureRetroHEntityUpdtList.get(0);
				urClosureRetroHEntityUpdt.setTotalSavings(urClosureRetroHEntity.getTotalSavings());
				urClosureRetroHEntityUpdt.setComment(urClosureRetroHEntity.getComment());
				urClosureRetroHEntityUpdt.setLastUpdatedDate(newDate);
				
				newSession.saveOrUpdate(urClosureRetroHEntityUpdt);
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosurePreAdmissionHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureRetroHEntity;
	}
	
	@Override
	public URClosureChiroDEntity urClosureChiroDEntitySaveOrUpdate(URClosureChiroDEntity urClosureChiroDEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<URClosureChiroDEntity > urClosureChiroDEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_chiro_d";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosureChiroDEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureChiroDEntity.setUrClosureId(urClosureChiroDEntity.getUrClosureId());
				urClosureChiroDEntity.setAssgtId(urClosureChiroDEntity.getAssgtId());
				urClosureChiroDEntity.setDateCreated(newDate);
				newSession.save(urClosureChiroDEntity);
				
			}else if(urClosureChiroDEntity.getAction().equalsIgnoreCase("EDIT")){
				Criteria criteria = newSession.createCriteria(URClosureChiroDEntity.class);
						
				Criterion  urclosureId = Restrictions.eq("urClosureId", urClosureChiroDEntity.getUrClosureId());
				Criterion  assignId = Restrictions.eq("assgtId", urClosureChiroDEntity.getAssgtId());
			//	Criterion  despencyCode = Restrictions.eq("despencyCode", urClosureChiroDEntity.getDespencyCode());
				Criterion  urclurAndAssId=  Restrictions.and(urclosureId,assignId);
				
				urClosureChiroDEntityUpdtList= (List<URClosureChiroDEntity >)criteria.add(urclurAndAssId).list();
				if(!urClosureChiroDEntityUpdtList.isEmpty()) {		
				URClosureChiroDEntity urClosureChiroDEntityUpdt = urClosureChiroDEntityUpdtList.get(0);
				
				urClosureChiroDEntityUpdt.setRequestService(urClosureChiroDEntity.getRequestService());
				urClosureChiroDEntityUpdt.setCost(urClosureChiroDEntity.getCost());
				urClosureChiroDEntityUpdt.setAutherisedService(urClosureChiroDEntity.getAutherisedService());
				urClosureChiroDEntityUpdt.setDespencyCode(urClosureChiroDEntity.getDespencyCode());
				urClosureChiroDEntityUpdt.setSavings(urClosureChiroDEntity.getSavings());
				urClosureChiroDEntityUpdt.setAssgtId(urClosureChiroDEntity.getAssgtId());
				urClosureChiroDEntityUpdt.setLastUpdatedDate(newDate);
				
				newSession.saveOrUpdate(urClosureChiroDEntityUpdt);
				}
				
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosurePreAdmissionHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureChiroDEntity;
	}
	
	@Override
	public URClosureChiroHEntity urClosureChiroHEntitySaveOrUpdate(URClosureChiroHEntity urClosureChiroHEntity)throws ApplicationException {
		
		Session newSession = null;
		
		Date newDate = new Date();
		List<URClosureChiroHEntity > urClosureChiroHEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_chiro_h";
			newSession = getSession();
			newSession.beginTransaction();
			
			if(urClosureChiroHEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureChiroHEntity.setUrClosureId(urClosureChiroHEntity.getUrClosureId());
				urClosureChiroHEntity.setDateCreated(newDate);
				newSession.save(urClosureChiroHEntity);
				
			}else if(urClosureChiroHEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosureChiroHEntityUpdtList = (List<URClosureChiroHEntity>) newSession.createCriteria(URClosureChiroHEntity.class).add(Restrictions.eq("urClosureId", urClosureChiroHEntity.getUrClosureId())).list();
				
				if(!urClosureChiroHEntityUpdtList.isEmpty()) {
				URClosureChiroHEntity urClosureChiroHEntityUpdt = urClosureChiroHEntityUpdtList.get(0);
				urClosureChiroHEntityUpdt.setTotalCostTmnt(urClosureChiroHEntity.getTotalCostTmnt());
				urClosureChiroHEntityUpdt.setTotalSavings(urClosureChiroHEntity.getTotalSavings());
				urClosureChiroHEntityUpdt.setLengthTmntWeek(urClosureChiroHEntity.getLengthTmntWeek());
				urClosureChiroHEntityUpdt.setComment(urClosureChiroHEntity.getComment());
				urClosureChiroHEntityUpdt.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urClosureChiroHEntityUpdt);
				}
				
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosureChiroHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureChiroHEntity;
	}
	
	@Override
	public UrClosurePhysicianTherHEntity urClosurePhysicianTherHEntitySaveOrUpdate(UrClosurePhysicianTherHEntity urClosurePhysicianTherHEntity)throws ApplicationException {
		
		Session newSession = null;
		Transaction tx = null;
		
		Date newDate = new Date();
		List<UrClosurePhysicianTherHEntity > urClosurePhysicianTherHEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_phy_ther_h";
			newSession = getSession();
			tx = newSession.beginTransaction();
			
			if(urClosurePhysicianTherHEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosurePhysicianTherHEntity.setUrClosureId(urClosurePhysicianTherHEntity.getUrClosureId());
				urClosurePhysicianTherHEntity.setDateCreated(newDate);
				newSession.save(urClosurePhysicianTherHEntity);
				
				tx.commit();
				
			}else if(urClosurePhysicianTherHEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosurePhysicianTherHEntityUpdtList = (List<UrClosurePhysicianTherHEntity>) newSession.createCriteria(UrClosurePhysicianTherHEntity.class).add(Restrictions.eq("urClosureId", urClosurePhysicianTherHEntity.getUrClosureId())).list();
				
				UrClosurePhysicianTherHEntity urClosurePhysicianTherHEntityUpdate = urClosurePhysicianTherHEntityUpdtList.get(0);
				urClosurePhysicianTherHEntityUpdate.setLengthTmntWeek(urClosurePhysicianTherHEntity.getLengthTmntWeek());
				urClosurePhysicianTherHEntityUpdate.setTotalSavings(urClosurePhysicianTherHEntity.getTotalSavings());
				urClosurePhysicianTherHEntityUpdate.setComment(urClosurePhysicianTherHEntity.getComment());
				urClosurePhysicianTherHEntityUpdate.setTotalCostTmnt(urClosurePhysicianTherHEntity.getTotalCostTmnt());
				urClosurePhysicianTherHEntityUpdate.setLastUpdatedDate(newDate);
				
				newSession.saveOrUpdate(urClosurePhysicianTherHEntityUpdate);
				tx.commit();
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosureChiroHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosurePhysicianTherHEntity;
	}
	
	@Override
	public UrClosurePhysicianTherDEntity urClosurePhysicianTherDEntitySaveOrUpdate(UrClosurePhysicianTherDEntity urClosurePhysicianTherDEntity)throws ApplicationException {
		
		Session newSession = null;
		Transaction tx = null;
		
		Date newDate = new Date();
		List<UrClosurePhysicianTherDEntity > urClosurePhysicianTherDEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_phy_ther_d";
			newSession = getSession();
			
			tx = newSession.beginTransaction();
			
			if(urClosurePhysicianTherDEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosurePhysicianTherDEntity.setUrClosureId(urClosurePhysicianTherDEntity.getUrClosureId());
				urClosurePhysicianTherDEntity.setAssgtId(urClosurePhysicianTherDEntity.getAssgtId());
				urClosurePhysicianTherDEntity.setDateCreated(newDate);
				newSession.save(urClosurePhysicianTherDEntity);
				tx.commit();
				
			}else if(urClosurePhysicianTherDEntity.getAction().equalsIgnoreCase("EDIT")){
				//urClosurePhysicianTherDEntityUpdtList = (List<UrClosurePhysicianTherDEntity>) newSession.createCriteria(UrClosurePhysicianTherDEntity.class).add(Restrictions.eq("urClosureId", urClosurePhysicianTherDEntity.getUrClosureId())).list();
				
				Criteria criteria = newSession.createCriteria(UrClosurePhysicianTherDEntity.class);
				
				Criterion  urclosureId = Restrictions.eq("urClosureId", urClosurePhysicianTherDEntity.getUrClosureId());
				Criterion  assignId = Restrictions.eq("assgtId", urClosurePhysicianTherDEntity.getAssgtId());
				Criterion  urclurAndAssId=  Restrictions.and(urclosureId,assignId); 
				urClosurePhysicianTherDEntityUpdtList= (List<UrClosurePhysicianTherDEntity >)criteria.add(urclurAndAssId).list();
				
				UrClosurePhysicianTherDEntity urClosurePhysicianTherDEntityUpdate = urClosurePhysicianTherDEntityUpdtList.get(0);
				urClosurePhysicianTherDEntityUpdate.setDespencyCode(urClosurePhysicianTherDEntity.getDespencyCode());
				urClosurePhysicianTherDEntityUpdate.setCost(urClosurePhysicianTherDEntity.getCost());
				urClosurePhysicianTherDEntityUpdate.setAssgtId(urClosurePhysicianTherDEntity.getAssgtId());
				urClosurePhysicianTherDEntityUpdate.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urClosurePhysicianTherDEntityUpdate);
				tx.commit();
				
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urClosurePhysicianTherDEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosurePhysicianTherDEntity;
	}
	
	@Override
	public UrClosureAdjusterEntity urClosureAdjusterEntitySaveOrUpdate(UrClosureAdjusterEntity urClosureAdjusterEntity)throws ApplicationException {
		
		Session newSession = null;
		Transaction tx = null;
		
		Date newDate = new Date();
		List<UrClosureAdjusterEntity > urClosurAdjusterEntityUpdtList = null;
		try {
			String seqName = "tnc_cut_ur_clos_phy_ther_h";
			newSession = getSession();
			tx = newSession.beginTransaction();
			
			if(urClosureAdjusterEntity.getAction().equalsIgnoreCase("NEW")) {
				//urClosureAdjusterEntity.setUrTransId(urClosureAdjusterEntity.getUrTransId());
				urClosureAdjusterEntity.setDateCreated(newDate);
				newSession.save(urClosureAdjusterEntity);
				
				tx.commit();
				
			}else if(urClosureAdjusterEntity.getAction().equalsIgnoreCase("EDIT")){
				UrClosureAdjusterEntity urClosurAdjusternTherHEntityUpdate=null;
				urClosurAdjusterEntityUpdtList = (List<UrClosureAdjusterEntity>) newSession.createCriteria(UrClosureAdjusterEntity.class).add(Restrictions.eq("urTransId", urClosureAdjusterEntity.getUrTransId())).list();
				if(!urClosurAdjusterEntityUpdtList.isEmpty())
				urClosurAdjusternTherHEntityUpdate = urClosurAdjusterEntityUpdtList.get(0);
				urClosurAdjusternTherHEntityUpdate.setAdjusterName(urClosureAdjusterEntity.getAdjusterName());
				urClosurAdjusternTherHEntityUpdate.setAdjusterEmail(urClosureAdjusterEntity.getAdjusterEmail());
				urClosurAdjusternTherHEntityUpdate.setCmplyEmail(urClosureAdjusterEntity.getCmplyEmail());
				urClosurAdjusternTherHEntityUpdate.setPhoneNumber(urClosureAdjusterEntity.getPhoneNumber());
				urClosurAdjusternTherHEntityUpdate.setFaxNumber(urClosureAdjusterEntity.getFaxNumber());
				urClosurAdjusternTherHEntityUpdate.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(urClosurAdjusternTherHEntityUpdate);
				tx.commit();
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update URClosureChiroHEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureAdjusterEntity;
	}
	
	@Override
	public URClosureTreatmentEntity urClosureTreatmentEntitySaveOrUpdate(URClosureTreatmentEntity urClosureTreatmentEntity)throws ApplicationException {
		
		Session newSession = null;
		 Transaction tx = null;
		
		Date newDate = new Date();
		List<URClosureTreatmentEntity > urClosureTreatmentEntityUpdtList = null;
		try {
			String seqName = "TNC_CUT_UR_CLOS_TREATMENT";
			newSession = getSession();
			 tx = newSession.beginTransaction();
			
			if(urClosureTreatmentEntity.getAction().equalsIgnoreCase("NEW")) {
				urClosureTreatmentEntity.setUrClosureId(urClosureTreatmentEntity.getUrClosureId());
				urClosureTreatmentEntity.setDateCreated(newDate);
				newSession.save(urClosureTreatmentEntity);
				tx.commit();
				
			}else if(urClosureTreatmentEntity.getAction().equalsIgnoreCase("EDIT")){
				urClosureTreatmentEntityUpdtList = (List<URClosureTreatmentEntity>) newSession.createCriteria(URClosureTreatmentEntity.class).add(Restrictions.eq("urClosureId", urClosureTreatmentEntity.getUrClosureId())).list();
				URClosureTreatmentEntity urClosureTreatmentEntityUpdate = null;
				if(!urClosureTreatmentEntityUpdtList.isEmpty()) {
				 urClosureTreatmentEntityUpdate = urClosureTreatmentEntityUpdtList.get(0);
				} else {
				 urClosureTreatmentEntityUpdate = new URClosureTreatmentEntity();
				}
				
				urClosureTreatmentEntityUpdate.setUrClosureId(urClosureTreatmentEntity.getUrClosureId());
				urClosureTreatmentEntityUpdate.setOutPatMedsInd(urClosureTreatmentEntity.getOutPatMedsInd());
				urClosureTreatmentEntityUpdate.setOutPatMedsComment(urClosureTreatmentEntity.getOutPatMedsComment());
				urClosureTreatmentEntityUpdate.setOutPatMedsApprovInd(urClosureTreatmentEntity.getOutPatMedsApprovInd());
				urClosureTreatmentEntityUpdate.setOutPatMedsModInd(urClosureTreatmentEntity.getOutPatMedsModInd());
				urClosureTreatmentEntityUpdate.setOutPatMedsModComment(urClosureTreatmentEntity.getOutPatMedsModComment());
				urClosureTreatmentEntityUpdate.setOutPatMedsDenyInd(urClosureTreatmentEntity.getOutPatMedsDenyInd());
				urClosureTreatmentEntityUpdate.setOutPatMedsDenyComment(urClosureTreatmentEntity.getOutPatMedsDenyComment());
				urClosureTreatmentEntityUpdate.setNonOPMedsInd(urClosureTreatmentEntity.getNonOPMedsInd());
				urClosureTreatmentEntityUpdate.setNonOPMedsComment(urClosureTreatmentEntity.getNonOPMedsComment());
				urClosureTreatmentEntityUpdate.setNonOPMedsApproveInd(urClosureTreatmentEntity.getNonOPMedsApproveInd());
				urClosureTreatmentEntityUpdate.setNonOPMedsModInd(urClosureTreatmentEntity.getNonOPMedsModInd());
				urClosureTreatmentEntityUpdate.setNonOPMedsModComment(urClosureTreatmentEntity.getNonOPMedsModComment());
				urClosureTreatmentEntityUpdate.setNonOPMedsDenyInd(urClosureTreatmentEntity.getNonOPMedsDenyInd());
				urClosureTreatmentEntityUpdate.setNonOPMedsDenyComment(urClosureTreatmentEntity.getNonOPMedsDenyComment());
				urClosureTreatmentEntityUpdate.setTherapyInd(urClosureTreatmentEntity.getTherapyInd());
				urClosureTreatmentEntityUpdate.setTherapyComment(urClosureTreatmentEntity.getTherapyComment());
				urClosureTreatmentEntityUpdate.setTherapyProcId(urClosureTreatmentEntity.getTherapyProcId());
				urClosureTreatmentEntityUpdate.setTherapyApprInd(urClosureTreatmentEntity.getTherapyApprInd());
				urClosureTreatmentEntityUpdate.setTherapyModInd(urClosureTreatmentEntity.getTherapyModInd());
				urClosureTreatmentEntityUpdate.setTherapyModComment(urClosureTreatmentEntity.getTherapyModComment());
				urClosureTreatmentEntityUpdate.setTherapyDenyInd(urClosureTreatmentEntity.getTherapyDenyInd());
				urClosureTreatmentEntityUpdate.setTherapyDenyComment(urClosureTreatmentEntity.getTherapyDenyComment());
				urClosureTreatmentEntityUpdate.setPainProcInd(urClosureTreatmentEntity.getPainProcInd());
				urClosureTreatmentEntityUpdate.setPainComment(urClosureTreatmentEntity.getPainComment());
				urClosureTreatmentEntityUpdate.setPainProcId(urClosureTreatmentEntity.getPainProcId());
				urClosureTreatmentEntityUpdate.setPainApprvInd(urClosureTreatmentEntity.getPainApprvInd());
				urClosureTreatmentEntityUpdate.setPainModInd(urClosureTreatmentEntity.getPainModInd());
				urClosureTreatmentEntityUpdate.setPainModComment(urClosureTreatmentEntity.getPainModComment());
				urClosureTreatmentEntityUpdate.setPainDenyInd(urClosureTreatmentEntity.getPainDenyInd());
				urClosureTreatmentEntityUpdate.setPainDenyComment(urClosureTreatmentEntity.getPainDenyComment());
				urClosureTreatmentEntityUpdate.setAllProcInd(urClosureTreatmentEntity.getAllProcInd());
				urClosureTreatmentEntityUpdate.setAllComment(urClosureTreatmentEntity.getAllComment());
				urClosureTreatmentEntityUpdate.setAllProcId(urClosureTreatmentEntity.getAllProcId());
				urClosureTreatmentEntityUpdate.setAllApprovInd(urClosureTreatmentEntity.getAllApprovInd());
				urClosureTreatmentEntityUpdate.setAllModInd(urClosureTreatmentEntity.getAllModInd());
				urClosureTreatmentEntityUpdate.setAllModComment(urClosureTreatmentEntity.getAllModComment());
				urClosureTreatmentEntityUpdate.setAllDenyInd(urClosureTreatmentEntity.getAllDenyInd());
				urClosureTreatmentEntityUpdate.setAllDenyComment(urClosureTreatmentEntity.getAllDenyComment());
				urClosureTreatmentEntityUpdate.setOthProcInd(urClosureTreatmentEntity.getOthProcInd());
				urClosureTreatmentEntityUpdate.setOthComment(urClosureTreatmentEntity.getOthComment());
				urClosureTreatmentEntityUpdate.setOthProcId(urClosureTreatmentEntity.getOthProcId());
				urClosureTreatmentEntityUpdate.setOthApprovInd(urClosureTreatmentEntity.getOthApprovInd());
				urClosureTreatmentEntityUpdate.setOthModInd(urClosureTreatmentEntity.getOthModInd());
				urClosureTreatmentEntityUpdate.setOthModComment(urClosureTreatmentEntity.getOthModComment());
				urClosureTreatmentEntityUpdate.setOthDenyInd(urClosureTreatmentEntity.getOthDenyInd());
				urClosureTreatmentEntityUpdate.setOthDenyComment(urClosureTreatmentEntity.getOthDenyComment());
				urClosureTreatmentEntityUpdate.setInfoInd(urClosureTreatmentEntity.getInfoInd());
				urClosureTreatmentEntityUpdate.setRequestSubInd(urClosureTreatmentEntity.getRequestSubInd());
				urClosureTreatmentEntityUpdate.setRequestSubDate(urClosureTreatmentEntity.getRequestSubDate());
				urClosureTreatmentEntityUpdate.setRequestRespInd(urClosureTreatmentEntity.getRequestRespInd());
				urClosureTreatmentEntityUpdate.setRequestRespDate(urClosureTreatmentEntity.getRequestRespDate());
				urClosureTreatmentEntityUpdate.setComment(urClosureTreatmentEntity.getComment());
				urClosureTreatmentEntityUpdate.setSubmitBy(urClosureTreatmentEntity.getSubmitBy());
				urClosureTreatmentEntityUpdate.setLastUpdatedDate(newDate);
				
				newSession.saveOrUpdate(urClosureTreatmentEntityUpdate);
				tx.commit();
			}
		} catch (Exception ex) {
			tx.rollback();

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update urClosureTreatmentEntityUpdate: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return urClosureTreatmentEntity;
	}


	@Override
	public CarrierMasterEntity urClosureCarrierEntitySaveOrUpdate(CarrierMasterEntity carrierMasterEntity)
			throws ApplicationException {
		
		Session newSession = null;
		Transaction tx = null;
		
		Date newDate = new Date();
		List<CarrierMasterEntity > urClosurCarrierEntityUpdtList = null;
		try {
			
			String seqName = "TNC_COT_CARRIER_SEQ";
			newSession = getSession();
			tx = newSession.beginTransaction();
			
			if(carrierMasterEntity.getAction().equalsIgnoreCase("NEW")) {
			    carrierMasterEntity.setCarrierId(getSequenceId(newSession, seqName));
				carrierMasterEntity.setCreatedDate(newDate);
				carrierMasterEntity.setOriginalDate(newDate);
				carrierMasterEntity.setUserId(UserUtil.getUserId());
				carrierMasterEntity.setCreatedDate(newDate);
				carrierMasterEntity.setStatus(1);
				carrierMasterEntity.setLastUpdatedDate(newDate);
				newSession.save(carrierMasterEntity);
				
				tx.commit();
				
			}else if(carrierMasterEntity.getAction().equalsIgnoreCase("EDIT")){
				CarrierMasterEntity carrierMasterEntityUpdate=null;
				urClosurCarrierEntityUpdtList = (List<CarrierMasterEntity>) newSession.createCriteria(CarrierMasterEntity.class).add(Restrictions.eq("carrierId", carrierMasterEntity.getCarrierId())).list();
				if(!urClosurCarrierEntityUpdtList.isEmpty())
				carrierMasterEntityUpdate = urClosurCarrierEntityUpdtList.get(0);
				carrierMasterEntityUpdate.setCarrierName(carrierMasterEntity.getCarrierName());
				carrierMasterEntity.setLastUpdatedDate(newDate);
				newSession.saveOrUpdate(carrierMasterEntityUpdate);
				tx.commit();
			}
		} catch (Exception ex) {

			log.error("UrCommonEntitiesDaoImpl => Unable to save or update CarrierMasterEntity: " + ex);
			throw new ApplicationException(messageUtil.message("carrAddr.save.error"), ex);
		} finally {
			closeSession(newSession);
		}	
		return carrierMasterEntity;
	}

	}
