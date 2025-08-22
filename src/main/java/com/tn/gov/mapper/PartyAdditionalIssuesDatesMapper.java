package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.PartyAdditionalIssuesDatesEntity;
import com.tn.gov.model.PartyAdditionalIssuesDates;

public class PartyAdditionalIssuesDatesMapper {
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static final Logger log = LogManager.getLogger(AppealsBoardDecisionMapper.class);
	
	public static PartyAdditionalIssuesDates partyAdditionalIssuesDatesMapper(PartyAdditionalIssuesDatesEntity partyAdditionalIssuesDatesEntity){
		PartyAdditionalIssuesDates partyAdditionalIssuesDates=new PartyAdditionalIssuesDates();
		if(partyAdditionalIssuesDatesEntity==null){
			return partyAdditionalIssuesDates;
		}
		partyAdditionalIssuesDates.setPartyDatesId(partyAdditionalIssuesDatesEntity.getPartyDatesId());
		partyAdditionalIssuesDates.setPartyId(partyAdditionalIssuesDatesEntity.getPartyId());
		if(partyAdditionalIssuesDatesEntity.getPartyAdditionalIssuesDate()!=null){
			partyAdditionalIssuesDates.setPartyAdditionalIssuesDate(format.format(partyAdditionalIssuesDatesEntity.getPartyAdditionalIssuesDate()));
		}
		return partyAdditionalIssuesDates;
	}
    
    public static PartyAdditionalIssuesDatesEntity partyAdditionalIssuesDatesEntityMapper(PartyAdditionalIssuesDates partyAdditionalIssuesDates){
    	PartyAdditionalIssuesDatesEntity partyAdditionalIssuesDatesEntity=new PartyAdditionalIssuesDatesEntity();
    	if(partyAdditionalIssuesDates==null){
			return partyAdditionalIssuesDatesEntity;
		}
    	partyAdditionalIssuesDatesEntity.setPartyDatesId(partyAdditionalIssuesDates.getPartyDatesId());
    	partyAdditionalIssuesDatesEntity.setPartyId(partyAdditionalIssuesDates.getPartyId());
    	try {
			if(partyAdditionalIssuesDates.getPartyAdditionalIssuesDate()!=null){
				partyAdditionalIssuesDatesEntity.setPartyAdditionalIssuesDate(format.parse(partyAdditionalIssuesDates.getPartyAdditionalIssuesDate()));
			}
		} catch (ParseException e) {
			log.error("PartyAdditionalIssuesDatesMapper::partyAdditionalIssuesDatesEntityMapper => Unable to parse date: "+e);
		}
    	return partyAdditionalIssuesDatesEntity;
    }
    
    public static List<PartyAdditionalIssuesDates> partyAdditionalIssuesDatesListMapper(List<PartyAdditionalIssuesDatesEntity> partyAdditionalIssuesDatesEntityList){
    	List<PartyAdditionalIssuesDates> partyAdditionalIssuesDatess=new ArrayList<PartyAdditionalIssuesDates>();
    	for(PartyAdditionalIssuesDatesEntity partyAdditionalIssuesDatesEntity : partyAdditionalIssuesDatesEntityList){    		
    		partyAdditionalIssuesDatess.add(partyAdditionalIssuesDatesMapper(partyAdditionalIssuesDatesEntity));
    	}
    	return partyAdditionalIssuesDatess;
    }
}
