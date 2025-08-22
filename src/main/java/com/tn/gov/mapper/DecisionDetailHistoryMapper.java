package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.DecisionDetailHistoryEntity;
import com.tn.gov.model.DecisionDetailHistory;

public class DecisionDetailHistoryMapper {
	private static final Logger log = LogManager.getLogger(DecisionDetailHistoryMapper.class);
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");

	public static DecisionDetailHistory decisionDetailHistoryMapper(DecisionDetailHistoryEntity decisionDetailEntity) {
		DecisionDetailHistory decisionDetail = new DecisionDetailHistory();
		if (decisionDetailEntity == null) {
			return decisionDetail;
		}
		decisionDetail.setDecisionDetailHistoryId(decisionDetailEntity.getDecisionDetailHistoryId());
		decisionDetail.setDecisionDetailId(decisionDetailEntity.getDecisionDetailId());
		decisionDetail.setDecisionId(decisionDetailEntity.getDecisionId());
		
		decisionDetail.setAppealPlace(decisionDetailEntity.getAppealPlace());
		if(decisionDetailEntity.getAppealRequestReceivedDate()!=null){
			decisionDetail.setAppealRequestReceivedDate(format.format(decisionDetailEntity.getAppealRequestReceivedDate()));
		}
		decisionDetail.setAppealRequestReceivedFrom(decisionDetailEntity.getAppealRequestReceivedFrom());
		if(decisionDetailEntity.getAffidavitIndigencyReceivedDate()!=null){
			decisionDetail.setAffidavitIndigencyReceivedDate(format.format(decisionDetailEntity.getAffidavitIndigencyReceivedDate()));
		}
		decisionDetail.setIsAffidavitIndigencyReceived(decisionDetailEntity.getIsAffidavitIndigencyReceived());
		decisionDetail.setAmountReceived(decisionDetailEntity.getAmountReceived());
		decisionDetail.setIsFeesReceived(decisionDetailEntity.getIsFeesReceived());
		decisionDetail.setIsAppealRequested(decisionDetailEntity.getIsAppealRequested());
		decisionDetail.setIsAppealSaved(decisionDetailEntity.getIsAppealSaved());
		decisionDetail.setIsAppealSubmitted(decisionDetailEntity.getIsAppealSubmitted());
		decisionDetail.setIsAppealFiledTimely(decisionDetailEntity.getIsAppealFiledTimely());
		if(decisionDetailEntity.getDecisionSubmittedDate()!=null){
			decisionDetail.setDecisionSubmittedDate(format.format(decisionDetailEntity.getDecisionSubmittedDate()));
		}
		if(decisionDetailEntity.getDueDate()!=null){
			decisionDetail.setDueDate(format.format(decisionDetailEntity.getDueDate()));
		}
		decisionDetail.setAppealRequestReceivedFromRole(decisionDetailEntity.getAppealRequestReceivedFromRole());
		decisionDetail.setCreateBy(decisionDetailEntity.getCreateBy());
		decisionDetail.setCreateDate(decisionDetailEntity.getCreateDate());
		decisionDetail.setLastUpdateBy(decisionDetailEntity.getLastUpdateBy());
		decisionDetail.setLastUpdateDate(decisionDetailEntity.getLastUpdateDate());
		decisionDetail.setAction(decisionDetailEntity.getAction());
		decisionDetail.setStatus(decisionDetailEntity.getStatus());
		decisionDetail.setStatusCode(decisionDetailEntity.getStatusCode());
		
		return decisionDetail;
	}

	public static DecisionDetailHistoryEntity decisionDetailHistoryEntityMapper(DecisionDetailHistory decisionDetail) {
		DecisionDetailHistoryEntity decisionDetailEntity = new DecisionDetailHistoryEntity();
		if (decisionDetail == null) {
			return decisionDetailEntity;
		}
		decisionDetailEntity.setDecisionDetailHistoryId(decisionDetail.getDecisionDetailHistoryId());
		decisionDetailEntity.setDecisionDetailId(decisionDetail.getDecisionDetailId());
		decisionDetailEntity.setDecisionId(decisionDetail.getDecisionId());
		decisionDetailEntity.setAppealPlace(decisionDetail.getAppealPlace());
		try {
			if(decisionDetail.getAppealRequestReceivedDate()!=null){
				decisionDetailEntity.setAppealRequestReceivedDate(format.parse(decisionDetail.getAppealRequestReceivedDate()));
			}
			if(decisionDetail.getAffidavitIndigencyReceivedDate()!=null){
				decisionDetailEntity.setAffidavitIndigencyReceivedDate(format.parse(decisionDetail.getAffidavitIndigencyReceivedDate()));
			}
			if(decisionDetail.getDecisionSubmittedDate()!=null){
				decisionDetailEntity.setDecisionSubmittedDate(format.parse(decisionDetail.getDecisionSubmittedDate()));
			}
			if(decisionDetail.getDueDate()!=null){
				decisionDetailEntity.setDueDate(format.parse(decisionDetail.getDueDate()));
			}
		} catch (ParseException e) {
			log.error("DecisionDetailHistoryMapper::decisionDetailHistoryEntityMapper => Unable to parse date: "+e);
		}
		decisionDetailEntity.setAppealRequestReceivedFrom(decisionDetail.getAppealRequestReceivedFrom());
		decisionDetailEntity.setIsAppealFiledTimely(decisionDetail.getIsAppealFiledTimely());
		decisionDetailEntity.setIsAffidavitIndigencyReceived(decisionDetail.getIsAffidavitIndigencyReceived());
		decisionDetailEntity.setAmountReceived(decisionDetail.getAmountReceived());
		decisionDetailEntity.setIsFeesReceived(decisionDetail.getIsFeesReceived());
		decisionDetailEntity.setIsAppealRequested(decisionDetail.getIsAppealRequested());
		decisionDetailEntity.setIsAppealSaved(decisionDetail.getIsAppealSaved());
		decisionDetailEntity.setIsAppealSubmitted(decisionDetail.getIsAppealSubmitted());
		
		decisionDetailEntity.setAppealRequestReceivedFromRole(decisionDetail.getAppealRequestReceivedFromRole());
		decisionDetailEntity.setCreateDate(decisionDetail.getCreateDate());
		decisionDetailEntity.setLastUpdateDate(decisionDetail.getLastUpdateDate());
		decisionDetailEntity.setCreateBy(decisionDetail.getCreateBy());
		decisionDetailEntity.setLastUpdateBy(decisionDetail.getLastUpdateBy());
		decisionDetailEntity.setAction(decisionDetail.getAction());
		decisionDetailEntity.setStatus(decisionDetail.getStatus());
		decisionDetailEntity.setStatusCode(decisionDetail.getStatusCode());
		return decisionDetailEntity;
	}
	
	
	public static List<DecisionDetailHistory> mapDecisionDetailHistoryEntities(List<DecisionDetailHistoryEntity> entities) {
		List<DecisionDetailHistory> decisionDetails = new ArrayList<DecisionDetailHistory>();
		for (DecisionDetailHistoryEntity entity : entities) {
			decisionDetails.add(decisionDetailHistoryMapper(entity));
		}
		return decisionDetails;
	}

}
