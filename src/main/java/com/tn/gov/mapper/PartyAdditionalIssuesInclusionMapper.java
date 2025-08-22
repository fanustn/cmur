package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;

import com.tn.gov.entity.PartyAdditionalIssuesInclusionEntity;
import com.tn.gov.model.PartyAdditionalIssuesInclusion;

public class PartyAdditionalIssuesInclusionMapper {
	public static PartyAdditionalIssuesInclusion partyAdditionalIssuesInclusionMapper(PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntity){
		PartyAdditionalIssuesInclusion partyAdditionalIssuesInclusion=new PartyAdditionalIssuesInclusion();
		if(partyAdditionalIssuesInclusionEntity==null){
			return partyAdditionalIssuesInclusion;
		}
		partyAdditionalIssuesInclusion.setPartyId(partyAdditionalIssuesInclusionEntity.getPartyId());
		partyAdditionalIssuesInclusion.setPartyRole(partyAdditionalIssuesInclusionEntity.getPartyRole());
		partyAdditionalIssuesInclusion.setPartyName(partyAdditionalIssuesInclusionEntity.getPartyName());
		partyAdditionalIssuesInclusion.setDcnAIId(partyAdditionalIssuesInclusionEntity.getDcnAIId());
		partyAdditionalIssuesInclusion.setPartyPageNos(partyAdditionalIssuesInclusionEntity.getPartyPageNos());
/*		partyAdditionalIssuesInclusion.setPartyUserId(partyAdditionalIssuesInclusionEntity.getPartyUserId());*/
		return partyAdditionalIssuesInclusion;
	}
    
    public static PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntityMapper(PartyAdditionalIssuesInclusion partyAdditionalIssuesInclusion){
    	PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntity=new PartyAdditionalIssuesInclusionEntity();
    	if(partyAdditionalIssuesInclusion==null){
			return partyAdditionalIssuesInclusionEntity;
		}
    	partyAdditionalIssuesInclusionEntity.setPartyId(partyAdditionalIssuesInclusion.getPartyId());
    	partyAdditionalIssuesInclusionEntity.setPartyRole(partyAdditionalIssuesInclusion.getPartyRole());
    	partyAdditionalIssuesInclusionEntity.setPartyName(partyAdditionalIssuesInclusion.getPartyName());
    	partyAdditionalIssuesInclusionEntity.setDcnAIId(partyAdditionalIssuesInclusion.getDcnAIId());
    	partyAdditionalIssuesInclusionEntity.setPartyPageNos(partyAdditionalIssuesInclusion.getPartyPageNos());
/*    	partyAdditionalIssuesInclusionEntity.setPartyUserId(partyAdditionalIssuesInclusion.getPartyUserId());*/
    	return partyAdditionalIssuesInclusionEntity;
    }
    
    public static List<PartyAdditionalIssuesInclusion> partyAdditionalIssuesInclusionListMapper(List<PartyAdditionalIssuesInclusionEntity> partyAdditionalIssuesInclusionEntityList){
    	List<PartyAdditionalIssuesInclusion> partyAdditionalIssuesInclusions=new ArrayList<PartyAdditionalIssuesInclusion>();
    	for(PartyAdditionalIssuesInclusionEntity partyAdditionalIssuesInclusionEntity : partyAdditionalIssuesInclusionEntityList){    		
    		partyAdditionalIssuesInclusions.add(partyAdditionalIssuesInclusionMapper(partyAdditionalIssuesInclusionEntity));
    	}
    	return partyAdditionalIssuesInclusions;
    }
}
