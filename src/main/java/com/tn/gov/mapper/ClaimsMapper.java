package com.tn.gov.mapper;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.AttachmentEntity;
import com.tn.gov.entity.ClaimEntity;
import com.tn.gov.entity.ClaimSummaryEntity;
import com.tn.gov.entity.DCNAIEntity;
import com.tn.gov.entity.DCNEntity;
import com.tn.gov.model.Attachment;
import com.tn.gov.model.Claim;
import com.tn.gov.model.ClaimForCSV;
import com.tn.gov.model.ClaimSummary;
import com.tn.gov.model.ClaimSummaryForCSV;
import com.tn.gov.model.DCN;
import com.tn.gov.model.DCNAI;

public class ClaimsMapper {
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static final Logger log = LogManager.getLogger(ClaimsMapper.class);
	
	public static Claim claimsMapper(ClaimEntity claimEntity){
		Claim claim=new Claim();
    	if(claimEntity==null){
    		return claim;
    	}
    	claim.setAction(claimEntity.getAction());
    	claim.setClaimId(claimEntity.getClaimId());
    	claim.setDocketNo(claimEntity.getDocketNo());
    
    	if(claimEntity.getPbdRecDate()!=null){
    		claim.setPbdRecDate(format.format(claimEntity.getPbdRecDate()));
		}
    	claim.setCreateDate(claimEntity.getCreateDate());
		claim.setLastUpdateDate(claimEntity.getLastUpdateDate());
    	
    	if(claimEntity.getAcknowDate()!=null){
    		claim.setAcknowDate(format.format(claimEntity.getAcknowDate()));
		}
    	if(claimEntity.getRefCreateDate()!=null){
    		claim.setRefCreateDate(format.format(claimEntity.getRefCreateDate()));
		}
    	if(claimEntity.getResolvedDate()!=null){
    		claim.setResolvedDate(format.format(claimEntity.getResolvedDate()));
		}
    	if(claimEntity.getDcnCloseDate()!=null){
    		claim.setDcnCloseDate(format.format(claimEntity.getDcnCloseDate()));
		}
    	if(claimEntity.getDateFirstAppealReceived()!=null){
    		claim.setDateFirstAppealReceived(format.format(claimEntity.getDateFirstAppealReceived()));
		}    	
    	claim.setPetitionFor(claimEntity.getPetitionFor());
    	claim.setMediator(claimEntity.getMediator());
    	claim.setResolved(claimEntity.getResolved());  
    	claim.setSifAttyId(claimEntity.getSifAttyId());
    	claim.setOmbudsmanId(claimEntity.getOmbudsmanId());
    	claim.setEmployeeId(claimEntity.getEmployeeId());
    	claim.setEmployeeAttorneyId(claimEntity.getEmployeeAttorneyId());
    	claim.setEmployeeRfaId(claimEntity.getEmployeeRfaId());
    	claim.setCreateBy(claimEntity.getCreateBy());
    	claim.setUpdateBy(claimEntity.getLastUpdateBy());
    	claim.setDcnCloseReason(claimEntity.getDcnCloseReason());
    	
    	claim.setTrialCtAssignedJudge(claimEntity.getTrialCtAssignedJudge());
    	claim.setAppealCtAssignedJudge(claimEntity.getAppealCtAssignedJudge());
    	
    	if(claimEntity.getDateAsgnToTrCtJdg()!=null){
    		claim.setDateAsgnToTrCtJdg(format.format(claimEntity.getDateAsgnToTrCtJdg()));
		}
    	
    	if(claimEntity.getDateAsgnToAplCtJdg()!=null){
    		claim.setDateAsgnToAplCtJdg(format.format(claimEntity.getDateAsgnToAplCtJdg()));
		}
    	claim.setApplRequested(claimEntity.getApplRequested());
    	claim.setApplReqToSupCt(claimEntity.getApplReqToSupCt());
    	
    	if(claimEntity.getDateApplPackSent()!=null){
    		claim.setDateApplPackSent(format.format(claimEntity.getDateApplPackSent()));
		}
    	if(claimEntity.getDateApplReceived()!=null){
    		claim.setDateApplReceived(format.format(claimEntity.getDateApplReceived()));
		}
    	if(claimEntity.getDateTrCtRes()!=null){
    		claim.setDateTrCtRes(format.format(claimEntity.getDateTrCtRes()));
		}
    	if(claimEntity.getDateAppCtRes()!=null){
    		claim.setDateAppCtRes(format.format(claimEntity.getDateAppCtRes()));
		}
    	if(claimEntity.getDocketReOpenDate()!=null){
    		claim.setDocketReOpenDateST(format.format(claimEntity.getDocketReOpenDate()));
		}
    	claim.setDaysAppCtToRes(claimEntity.getDaysAppCtToRes());
    	claim.setDaysTrCtToRes(claimEntity.getDaysTrCtToRes());
    	claim.setDocketStatusCode(claimEntity.getDocketStatusCode());
    	claim.setMostStatusCode(claimEntity.getMostStatusCode());
    	claim.setTcStatusCode(claimEntity.getTcStatusCode());
    	if(claimEntity.getDcnSaveDate()!=null){
    		claim.setDcnSaveDate(format.format(claimEntity.getDcnSaveDate()));
		}
    	if(claimEntity.getDcnAISaveDate()!=null){
    		claim.setDcnAISaveDate(format.format(claimEntity.getDcnAISaveDate()));
		}
    	format = new SimpleDateFormat("MM-dd-yyyy hh:mm a");
    	if(claimEntity.getDcnSentOutDate()!=null){
    		claim.setDcnSentOutDate(format.format(claimEntity.getDcnSentOutDate()));
		}
    	if(claimEntity.getDcnRecDate()!=null){
    		claim.setDcnRecDate(format.format(claimEntity.getDcnRecDate()));
		}
    	format = new SimpleDateFormat("MM-dd-yyyy");
    	if(claimEntity.getDcnAISentOutDate()!=null){
    		claim.setDcnAISentOutDate(format.format(claimEntity.getDcnAISentOutDate()));
		}
    	claim.setIsEmployeeExists(claimEntity.getIsEmployeeExists());
    	claim.setIsEmployerExists(claimEntity.getIsEmployerExists());
    	claim.setDocketReOpenReason(claimEntity.getDocketReOpenReason());
    	claim.setDocketReOpenedBy(claimEntity.getDocketReOpenedBy());
    	claim.setDocketReOpenDate(claimEntity.getDocketReOpenDate());
    	
    	
    	claim.setTrialCtReAssignedJudge(claimEntity.getTrialCtReAssignedJudge());
    	
    	if(claimEntity.getDateReAsgnToTrCtJdg()!=null){
    		claim.setDateReAsgnToTrCtJdg(format.format(claimEntity.getDateReAsgnToTrCtJdg()));
		}
    	
		return claim;
    }
    
	public static ClaimEntity claimEntityMapper(Claim claim){
		ClaimEntity claimEntity=new ClaimEntity();
    	if(claim==null){
    		return claimEntity;
    	}
    	claimEntity.setAction(claim.getAction());
    	claimEntity.setClaimId(claim.getClaimId());
    	claimEntity.setDocketNo(claim.getDocketNo());
    	claimEntity.setCreateDate(claim.getCreateDate());
    	claimEntity.setLastUpdateDate(claim.getLastUpdateDate());
    	try{
	    	
	    	if(claim.getPbdRecDate()!=null){
	    		claimEntity.setPbdRecDate(format.parse(claim.getPbdRecDate()));
			}
	    	
	    	if(claim.getAcknowDate()!=null){
	    		claimEntity.setAcknowDate(format.parse(claim.getAcknowDate()));
			}
	    	if(claim.getRefCreateDate()!=null){
	    		claimEntity.setRefCreateDate(format.parse(claim.getRefCreateDate()));
			}
	    	if(claim.getResolvedDate()!=null){
	    		claimEntity.setResolvedDate(format.parse(claim.getResolvedDate()));
			}
	    	if(claim.getDcnCloseDate()!=null){
	    		claimEntity.setDcnCloseDate(format.parse(claim.getDcnCloseDate()));
			}
	    	if(claim.getDateAsgnToTrCtJdg()!=null){
	    		claimEntity.setDateAsgnToTrCtJdg(format.parse(claim.getDateAsgnToTrCtJdg()));
			}
	    	if(claim.getDateAsgnToAplCtJdg()!=null){
	    		claimEntity.setDateAsgnToAplCtJdg(format.parse(claim.getDateAsgnToAplCtJdg()));
			}    	
	    	if(claim.getDateApplPackSent()!=null){
	    		claimEntity.setDateApplPackSent(format.parse(claim.getDateApplPackSent()));
			}
	    	if(claim.getDateApplReceived()!=null){
	    		claimEntity.setDateApplReceived(format.parse(claim.getDateApplReceived()));
			}
	    	if(claim.getDateTrCtRes()!=null){
	    		claimEntity.setDateTrCtRes(format.parse(claim.getDateTrCtRes()));
			}
	    	if(claim.getDateAppCtRes()!=null){
	    		claimEntity.setDateAppCtRes(format.parse(claim.getDateAppCtRes()));
			}
	    	if(claim.getDcnSaveDate()!=null){
	    		claimEntity.setDcnSaveDate(format.parse(claim.getDcnSaveDate()));
			}
	    	if(claim.getDcnAISaveDate()!=null){
	    		claimEntity.setDcnAISaveDate(format.parse(claim.getDcnAISaveDate()));
			}
	    	if(claim.getDateReAsgnToTrCtJdg()!=null){
	    		claimEntity.setDateReAsgnToTrCtJdg(format.parse(claim.getDateReAsgnToTrCtJdg()));
			}
	    	
	    	format = new SimpleDateFormat("MM-dd-yyyy hh:mm a");
	    	if(claim.getDcnSentOutDate()!=null){
	    		claimEntity.setDcnSentOutDate(format.parse(claim.getDcnSentOutDate()));
			}
	    	if(claim.getDcnRecDate()!=null){
	    		claimEntity.setDcnRecDate(format.parse(claim.getDcnRecDate()));
			}
	    	format = new SimpleDateFormat("MM-dd-yyyy");
	    	if(claim.getDcnAISentOutDate()!=null){
	    		claimEntity.setDcnAISentOutDate(format.parse(claim.getDcnAISentOutDate()));
			}
	    	if(claim.getDateFirstAppealReceived()!=null){
	    		claimEntity.setDateFirstAppealReceived(format.parse(claim.getDateFirstAppealReceived()));
			}
    	} catch(Exception ex){
    		log.error("ClaimsMapper::claimEntityMapper => Unable to parse date: "+ex);
    	}
    	    	
    	claimEntity.setPetitionFor(claim.getPetitionFor());
    	claimEntity.setMediator(claim.getMediator());
    	claimEntity.setResolved(claim.getResolved());   
    	claimEntity.setEmployeeId(claim.getEmployeeId());
    	claimEntity.setEmployeeAttorneyId(claim.getEmployeeAttorneyId());
    		
    	claimEntity.setSifAttyId(claim.getSifAttyId());
    	claimEntity.setOmbudsmanId(claim.getOmbudsmanId());
    	claimEntity.setEmployeeRfaId(claim.getEmployeeRfaId());
    	claimEntity.setCreateBy(claim.getCreateBy());
    	claimEntity.setLastUpdateBy(claim.getUpdateBy());
    	claimEntity.setDcnCloseReason(claim.getDcnCloseReason());
    	claimEntity.setTrialCtAssignedJudge(claim.getTrialCtAssignedJudge());
    	claimEntity.setAppealCtAssignedJudge(claim.getAppealCtAssignedJudge());
    	claimEntity.setApplRequested(claim.getApplRequested());
    	claimEntity.setApplReqToSupCt(claim.getApplReqToSupCt());
    	
    	claimEntity.setDaysAppCtToRes(claim.getDaysAppCtToRes());
    	claimEntity.setDaysTrCtToRes(claim.getDaysTrCtToRes());
    	claimEntity.setDocketStatusCode(claim.getDocketStatusCode());
    	claimEntity.setMostStatusCode(claim.getMostStatusCode());
    	claimEntity.setTcStatusCode(claim.getTcStatusCode());
    	claimEntity.setIsEmployeeExists(claim.getIsEmployeeExists());
    	claimEntity.setIsEmployerExists(claim.getIsEmployerExists());
    	claimEntity.setDocketReOpenReason(claim.getDocketReOpenReason());
    	claimEntity.setDocketReOpenedBy(claim.getDocketReOpenedBy());
    	claimEntity.setDocketReOpenDate(claim.getDocketReOpenDate());
    	
    	claimEntity.setTrialCtReAssignedJudge(claim.getTrialCtReAssignedJudge());
		return claimEntity;
    }
	
	
	 public static List<ClaimForCSV> claimForCSVListMapper(List<Claim> claimList){
	    	List<ClaimForCSV> claimForCSVs=new ArrayList<ClaimForCSV>();
	    	for(Claim claim : claimList){
	    		claimForCSVs.add(claimForCSVMapper(claim));
	    	}
	    	return claimForCSVs;
	    }
	
	public static ClaimForCSV claimForCSVMapper(Claim claim){
		ClaimForCSV claimForCsv=new ClaimForCSV();
    	if(claim==null){
    		return claimForCsv;
    	}
    	claimForCsv.setAction(claim.getAction());
    	claimForCsv.setClaimId(claim.getClaimId());
    	claimForCsv.setDocketNo(claim.getDocketNo());
    	claimForCsv.setCreateDate(claim.getCreateDate());
    	claimForCsv.setLastUpdateDate(claim.getLastUpdateDate());
    	claimForCsv.setEmployeeFirstName(claim.getEmployee().getFirstName());
    	claimForCsv.setEmployeeLastName(claim.getEmployee().getLastName());
    	claimForCsv.setDocketStatusDesc(claim.getDocketStatusDesc());
    	claimForCsv.setMostStatusDesc(claim.getMostStatusDesc());
	    claimForCsv.setPbdRecDate(claim.getPbdRecDate());
		claimForCsv.setDcnRecDate(claim.getDcnRecDate());
		claimForCsv.setAcknowDate(claim.getAcknowDate());
		claimForCsv.setRefCreateDate(claim.getRefCreateDate());
		claimForCsv.setResolvedDate(claim.getResolvedDate());
		claimForCsv.setDcnCloseDate(claim.getDcnCloseDate());
		claimForCsv.setDateAsgnToTrCtJdg(claim.getDateAsgnToTrCtJdg());
		claimForCsv.setDateAsgnToAplCtJdg(claim.getDateAsgnToAplCtJdg());
		claimForCsv.setDateApplPackSent(claim.getDateApplPackSent());
		claimForCsv.setDateApplReceived(claim.getDateApplReceived());
		claimForCsv.setDateTrCtRes(claim.getDateTrCtRes());
		claimForCsv.setDateAppCtRes(claim.getDateAppCtRes());
		claimForCsv.setDcnSaveDate(claim.getDcnSaveDate());
		claimForCsv.setDcnAISaveDate(claim.getDcnAISaveDate());
		claimForCsv.setDcnSentOutDate(claim.getDcnSentOutDate());
		claimForCsv.setDcnAISentOutDate(claim.getDcnAISentOutDate());
		claimForCsv.setDateFirstAppealReceived(claim.getDateFirstAppealReceived());
		
    	    	
    	claimForCsv.setPetitionFor(claim.getPetitionFor());
    	claimForCsv.setMediator(claim.getMediator());
    	claimForCsv.setMediatorName(claim.getMediatorName());
    	claimForCsv.setResolved(claim.getResolved());   
    	claimForCsv.setEmployeeId(claim.getEmployeeId());
    	claimForCsv.setEmployeeAttorneyId(claim.getEmployeeAttorneyId());
    		
    	claimForCsv.setSifAttyId(claim.getSifAttyId());
    	claimForCsv.setOmbudsmanId(claim.getOmbudsmanId());
    	claimForCsv.setEmployeeRfaId(claim.getEmployeeRfaId());
    	claimForCsv.setCreateBy(claim.getCreateBy());
    	claimForCsv.setUpdateBy(claim.getUpdateBy());
    	claimForCsv.setDcnCloseReason(claim.getDcnCloseReason());
    	claimForCsv.setTrialCtAssignedJudge(claim.getTrialCtAssignedJudge());
    	claimForCsv.setAppealCtAssignedJudge(claim.getAppealCtAssignedJudge());

    	claimForCsv.setTrialCtAssignedJudgeName(claim.getTrialCtAssignedJudgeName());
    	claimForCsv.setAppealCtAssignedJudgeName(claim.getAppealCtAssignedJudgeName());
    	
    	claimForCsv.setApplRequested(claim.getApplRequested());
    	claimForCsv.setApplReqToSupCt(claim.getApplReqToSupCt());
    	
    	claimForCsv.setDaysAppCtToRes(claim.getDaysAppCtToRes());
    	claimForCsv.setDaysTrCtToRes(claim.getDaysTrCtToRes());
    	claimForCsv.setDocketStatusCode(claim.getDocketStatusCode());
    	claimForCsv.setMostStatusCode(claim.getMostStatusCode());
    	claimForCsv.setTcStatusCode(claim.getTcStatusCode());
    	claimForCsv.setDocketReOpenReason(claim.getDocketReOpenReason());
    	claimForCsv.setDocketReOpenedBy(claim.getDocketReOpenedBy());
    	claimForCsv.setDocketReOpenDate(claim.getDocketReOpenDate());
		return claimForCsv;
    }
	
    public static List<Claim> claimsListMapper(List<ClaimEntity> claimEntityList){
    	List<Claim> claims=new ArrayList<Claim>();
    	for(ClaimEntity claimEntity : claimEntityList){
    		claims.add(claimsMapper(claimEntity));
    	}
    	return claims;
    }

	public static DCNEntity createEntityFromDCN(DCN dcn) {
		DCNEntity entity = new DCNEntity();	
		entity.setClaimId(dcn.getClaimId());
		entity.setCreateDate(dcn.getCreateDate());		
		entity.setLastUpdateDate(dcn.getLastUpdateDate());
		entity.setCreateBy(dcn.getCreateBy());
		entity.setLastUpdateBy(dcn.getLastUpdateBy());
		entity.setAverageWeeklyWage(dcn.getAverageWeeklyWage());
		entity.setBodyPartInjured(dcn.getBodyPartInjured());
		
		entity.setCompensationRate(dcn.getCompensationRate());
		entity.setDcnId(dcn.getDcnId());
		entity.setDcnTempMedicalBenefit(dcn.getDcnTempMedicalBenefits());
		entity.setDcnPermMedicalBenefit(dcn.getDcnPermMedicalBenefits());
		entity.setDefenses(dcn.getDefenses());
		entity.setDefensesAdditionalSheets(dcn.getDefensesAdditionalSheets());
		entity.setDefensesAdditionalSheetsNumber(dcn.getDefensesAdditionalSheetsNumber());
		entity.setDisputedIssueJurisdication(dcn.getDisputedIssueJurisdication());
		entity.setDisputedIssueCompensability(dcn.getDisputedIssueCompensability());
		entity.setDisputedIssueMedicalBenefits(dcn.getDisputedIssueMedicalBenefits());
		entity.setDisputedIssueOther(dcn.getDisputedIssueOther());
		entity.setDisputedIssueOtherPageNumber(dcn.getDisputedIssueOtherPageNumber());
		entity.setDisputedIssueTempDisblBenefits(dcn.getDisputedIssueTempDisblBenefits());
		entity.setDisputedIssuePermDisblBenefits(dcn.getDisputedIssuePermDisblBenefits());
		entity.setMedicalRecordsExchanged(dcn.getMedicalRecordsExchanged());
		entity.setWageStatementFiled(dcn.getWageStatementFiled());
		if(null != dcn.getUefClaimant()){
			entity.setUefClaimant(dcn.getUefClaimant());
		}else{
			entity.setUefClaimant(false);
		}
	
		return entity;
		
	}

	public static DCN createDCNFromEntity(DCNEntity savedEntity) {
		DCN dcn = new DCN();
		dcn.setClaimId(savedEntity.getClaimId());
		dcn.setCreateDate(savedEntity.getCreateDate());		
		dcn.setLastUpdateDate(savedEntity.getLastUpdateDate());
	    dcn.setCreateBy(savedEntity.getCreateBy());
	    dcn.setLastUpdateBy(savedEntity.getLastUpdateBy());
	    dcn.setAverageWeeklyWage(savedEntity.getAverageWeeklyWage());
	    dcn.setBodyPartInjured(savedEntity.getBodyPartInjured());
	  
	    dcn.setCompensationRate(savedEntity.getCompensationRate());
	    dcn.setDcnId(savedEntity.getDcnId());
	    dcn.setDcnTempMedicalBenefits(savedEntity.getDcnTempMedicalBenefit());
	    dcn.setDcnPermMedicalBenefits(savedEntity.getDcnPermMedicalBenefit());
	    dcn.setDefenses(savedEntity.getDefenses());
	    dcn.setDefensesAdditionalSheets(savedEntity.getDefensesAdditionalSheets());
	    dcn.setDefensesAdditionalSheetsNumber(savedEntity.getDefensesAdditionalSheetsNumber());
	    dcn.setDisputedIssueJurisdication(savedEntity.getDisputedIssueJurisdication());
	    dcn.setDisputedIssuePermDisblBenefits(savedEntity.getDisputedIssuePermDisblBenefits());
	    dcn.setDisputedIssueCompensability(savedEntity.getDisputedIssueCompensability());
	    dcn.setDisputedIssueMedicalBenefits(savedEntity.getDisputedIssueMedicalBenefits());
	    dcn.setDisputedIssueOther(savedEntity.getDisputedIssueOther());
	    dcn.setDisputedIssueOtherPageNumber(savedEntity.getDisputedIssueOtherPageNumber());
	    dcn.setDisputedIssueTempDisblBenefits(savedEntity.getDisputedIssueTempDisblBenefits());
	    dcn.setMedicalRecordsExchanged(savedEntity.getMedicalRecordsExchanged());
	    dcn.setWageStatementFiled(savedEntity.getWageStatementFiled());
	    if(null != savedEntity.getUefClaimant()){
	    	 dcn.setUefClaimant(savedEntity.getUefClaimant());
	    }else{
	    	 dcn.setUefClaimant(false);
	    }
	   
		return dcn;
	}

	public static DCNAIEntity createEntityFromDCNAI(DCNAI dcnAI) {
		DCNAIEntity entity = new DCNAIEntity();
		entity.setClaimId(dcnAI.getClaimId());
		entity.setDcnAIId(dcnAI.getDcnAIId());
		entity.setAdditionalIssuesIncluded(dcnAI.getAdditionalIssuesIncluded());
		try {
		entity.setDcnSentDate(StringUtils.isNotBlank(dcnAI.getDcnSentDate()) ? format.parse(dcnAI.getDcnSentDate()) : null);
		} catch (ParseException e) {
			log.error("ClaimsMapper::createEntityFromDCNAI => Unable to parse date: " + e);
		}
		entity.setAttachedPBD(dcnAI.getAttachedPBD());
		entity.setAttachedPositionStatements(dcnAI.getAttachedPositionStatements());
		entity.setAttachedAffidavits(dcnAI.getAttachedAffidavits());
		entity.setAttachedDepositions(dcnAI.getAttachedDepositions());
		entity.setAttachedStateForms(dcnAI.getAttachedStateForms());
		entity.setAttachedPersonelRecords(dcnAI.getAttachedPersonelRecords());
		entity.setAttachedStipParties(dcnAI.getAttachedStipParties());
		entity.setAttachedOthersComments(dcnAI.getAttachedOthersComments());
		entity.setAttachedWageStatement(dcnAI.getAttachedWageStatement());
		entity.setAttachedMedicalRecords(dcnAI.getAttachedMedicalRecords());
		entity.setAttachedAdditionalIssues(dcnAI.getAttachedAdditionalIssues());
		entity.setAttachedDefensesRaised(dcnAI.getAttachedDefensesRaised());
		entity.setAttachedOthers(dcnAI.getAttachedOthers());
		entity.setDcnPagesAmount(dcnAI.getDcnPagesAmount());		
		entity.setCreateDate(dcnAI.getCreateDate());
		entity.setLastUpdateDate(dcnAI.getLastUpdateDate());
		entity.setCreateBy(dcnAI.getCreateBy());
		entity.setLastUpdateBy(dcnAI.getLastUpdateBy());
		return entity;
	}

	public static DCNAI createDCNAIFromEntity(DCNAIEntity savedEntity) {
		DCNAI dcnAI = new DCNAI();
		dcnAI.setDcnAIId(savedEntity.getDcnAIId());
		dcnAI.setClaimId(savedEntity.getClaimId());
		dcnAI.setAdditionalIssuesIncluded(savedEntity.getAdditionalIssuesIncluded());
		dcnAI.setAttachedPBD(savedEntity.getAttachedPBD());
		dcnAI.setAttachedWageStatement(savedEntity.getAttachedWageStatement());
		dcnAI.setAttachedMedicalRecords(savedEntity.getAttachedMedicalRecords());
		dcnAI.setAttachedAdditionalIssues(savedEntity.getAttachedAdditionalIssues());
		dcnAI.setAttachedDefensesRaised(savedEntity.getAttachedDefensesRaised());
		
		dcnAI.setAttachedPositionStatements(savedEntity.getAttachedPositionStatements());
		dcnAI.setAttachedAffidavits(savedEntity.getAttachedAffidavits());
		dcnAI.setAttachedDepositions(savedEntity.getAttachedDepositions());
		dcnAI.setAttachedStateForms(savedEntity.getAttachedStateForms());
		dcnAI.setAttachedPersonelRecords(savedEntity.getAttachedPersonelRecords());
		dcnAI.setAttachedStipParties(savedEntity.getAttachedStipParties());
		dcnAI.setAttachedOthersComments(savedEntity.getAttachedOthersComments());
		
		dcnAI.setAttachedOthers(savedEntity.getAttachedOthers());
		dcnAI.setDcnPagesAmount(savedEntity.getDcnPagesAmount());
		dcnAI.setDcnSentDate(savedEntity.getDcnSentDate() != null ? format.format(savedEntity.getDcnSentDate()) : StringUtils.EMPTY);
		dcnAI.setCreateDate(savedEntity.getCreateDate());
		dcnAI.setLastUpdateDate(savedEntity.getLastUpdateDate());
		dcnAI.setCreateBy(savedEntity.getCreateBy());
		dcnAI.setLastUpdateBy(savedEntity.getLastUpdateBy());
		return dcnAI;
	}

	public static Attachment createAttachmentFromEntity(AttachmentEntity entity) throws SQLException {
		Attachment attachment = new Attachment();
		attachment.setClaimId(entity.getClaimId());
		attachment.setDocketNo(entity.getDocketNo());
		attachment.setStateFileNumber(entity.getStateFileNumber());
		attachment.setStateFileYear(entity.getStateFileYear());
		attachment.setRfaId(entity.getRfaId());
		attachment.setDateOfInjury(entity.getDateOfInjury());
		attachment.setFormType(entity.getFormType());
		attachment.setWcType(entity.getWcType());
		attachment.setWcSubType(entity.getWcSubType());
		attachment.setWcDescription(entity.getWcDescription());
		attachment.setDocHash(entity.getDocHash());
		attachment.setDocId(entity.getDocId());
		attachment.setUpdatedModule(entity.getUpdatedModule());
		attachment.setPurpose(entity.getPurpose());
		attachment.setCreateBy(entity.getCreateBy());
		attachment.setCreateDate(entity.getCreateDate());
		attachment.setSsn(entity.getSsn());
		attachment.setLastUpdateBy(entity.getLastUpdateBy());
		attachment.setLastUpdateDate(entity.getLastUpdateDate());
		return attachment;
	}
	
	public static AttachmentEntity createEntityFromAttachment(Attachment attachment) {
		AttachmentEntity entity = new AttachmentEntity();
		entity.setClaimId(attachment.getClaimId());
		entity.setDocketNo(attachment.getDocketNo());
		entity.setStateFileNumber(attachment.getStateFileNumber());
		entity.setStateFileYear(attachment.getStateFileYear());
		entity.setRfaId(attachment.getRfaId());
		entity.setDateOfInjury(attachment.getDateOfInjury());
		entity.setFormType(attachment.getFormType());
		entity.setWcType(attachment.getWcType());
		entity.setWcSubType(attachment.getWcSubType());
		entity.setWcDescription(attachment.getWcDescription());
		entity.setDocHash(attachment.getDocHash());
		entity.setDocId(attachment.getDocId());
		entity.setUpdatedModule(attachment.getUpdatedModule());
		entity.setPurpose(attachment.getPurpose());
		entity.setCreateBy(attachment.getCreateBy());
		entity.setCreateDate(attachment.getCreateDate());
		entity.setSsn(attachment.getSsn());
	
		entity.setLastUpdateBy(attachment.getLastUpdateBy());
		entity.setLastUpdateDate(attachment.getLastUpdateDate());
		return entity;
	}
	
	public static ClaimSummaryEntity claimSummaryEntityMapper (ClaimSummary claimSummary){
		ClaimSummaryEntity claimSummaryEntity = new ClaimSummaryEntity();
		
		claimSummaryEntity.setClaimSummaryId(claimSummary.getClaimSummaryId());
		claimSummaryEntity.setClaimId(claimSummary.getClaimId());
		claimSummaryEntity.setEventDescription(claimSummary.getEventDescription());
		claimSummaryEntity.setEventDetail(claimSummary.getEventDetail());

		claimSummaryEntity.setCreateBy(claimSummary.getCreateBy());
		claimSummaryEntity.setLastUpdateBy(claimSummary.getUpdateBy());
		
		try {
			claimSummaryEntity.setEventDate(format.parse(claimSummary.getEventDate()));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
		
		return claimSummaryEntity;
	}
	
	
	public static ClaimSummary claimSummaryMapper (ClaimSummaryEntity claimSummaryEntity){
		ClaimSummary claimSummary = new ClaimSummary();
		
		claimSummary.setClaimId(claimSummaryEntity.getClaimId());
		claimSummary.setClaimSummaryId(claimSummaryEntity.getClaimSummaryId());
		claimSummary.setEventDescription(claimSummaryEntity.getEventDescription());
		claimSummary.setEventDetail(claimSummaryEntity.getEventDetail());

		claimSummary.setEventDateDT(claimSummaryEntity.getEventDate());
		claimSummary.setEventDate(format.format(claimSummaryEntity.getEventDate()));

		claimSummary.setCreateBy(claimSummaryEntity.getCreateBy());
		claimSummary.setUpdateBy(claimSummaryEntity.getLastUpdateBy());
		
		
		return claimSummary;
	}
	
	 public static List<ClaimSummary> claimSummaryListMapper(List<ClaimSummaryEntity> ClaimSummaryEntityList){
	    	List<ClaimSummary> ClaimSummaryList=new ArrayList<ClaimSummary>();
	    	for(ClaimSummaryEntity claimSummaryEntity : ClaimSummaryEntityList){
	    		ClaimSummaryList.add(claimSummaryMapper(claimSummaryEntity));
	    	}
	    	return ClaimSummaryList;
	    }
	
	 
	 public static List<ClaimSummaryForCSV> claimSummaryForCSVListMapper(List<ClaimSummary> claimSummaryList){
	    	List<ClaimSummaryForCSV> claimSummaryForCSVList=new ArrayList<ClaimSummaryForCSV>();
	    	for(ClaimSummary claimSummary : claimSummaryList){
	    		claimSummaryForCSVList.add(claimSummaryForCSVMapper(claimSummary));
	    	}
	    	return claimSummaryForCSVList;
	    }
	
	 
	 public static ClaimSummaryForCSV claimSummaryForCSVMapper (ClaimSummary claimSummary){
		 ClaimSummaryForCSV claimSummaryForCSV = new ClaimSummaryForCSV();
			
		 claimSummaryForCSV.setClaimId(claimSummary.getClaimId());
		 claimSummaryForCSV.setEventDescription(claimSummary.getEventDescription());
		 claimSummaryForCSV.setEventDetail(claimSummary.getEventDetail());

		 claimSummaryForCSV.setEventDate(claimSummary.getEventDate());

			
			return claimSummaryForCSV;
		}
}
