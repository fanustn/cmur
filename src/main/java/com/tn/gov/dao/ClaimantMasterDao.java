package com.tn.gov.dao;

import java.util.List;

import com.tn.gov.entity.ClaimantMasterDeactivateEntity;
import com.tn.gov.entity.ClaimantMasterEntity;
import com.tn.gov.exception.ApplicationException;
import com.tn.gov.model.ClaimantMaster;

public interface ClaimantMasterDao {

	List<ClaimantMasterEntity> getClaimantMasterListBySsn(String claimantSsn) throws ApplicationException;

	ClaimantMasterEntity createOrUpdateClaimantMaster(ClaimantMasterEntity claimantMasterEntity)
			throws ApplicationException;

	ClaimantMasterEntity getClaimantMasterById(Long claimantId) throws ApplicationException;

	ClaimantMasterEntity inactivateClaimantMaster(ClaimantMasterEntity claimantMasterEntity, String userID)
			throws ApplicationException;

	ClaimantMasterEntity reactivateClaimantMaster(ClaimantMasterEntity claimantMasterEntity, String userID)
			throws ApplicationException;
	
	List<ClaimantMasterEntity> getClaimantMasterList(ClaimantMaster claimant) throws ApplicationException;

	ClaimantMasterEntity getClaimantMasterBySSN(Long claimantSsn) throws ApplicationException;

	ClaimantMasterDeactivateEntity saveDeactivateEntry(ClaimantMasterDeactivateEntity claimantMasterEntity,
			String userID) throws ApplicationException;

	
}
