package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
//import com.tn.gov.dao.ClaimsDaoImpl;
import com.tn.gov.entity.AttorneyEntity;
import com.tn.gov.entity.EmployerEntity;
import com.tn.gov.entity.InsuranceEntity;
import com.tn.gov.entity.TPAEntity;
import com.tn.gov.model.Employer;

public class EmployerMapper {
	
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static final Logger log = LogManager.getLogger(EmployerMapper.class);

	public static Employer employerMapper(EmployerEntity employerEntity){
		Employer employer=new Employer();
    	if(employerEntity==null){
    		return employer;
    	}
    	employer.setEmployerId(employerEntity.getEmployerId());
    	employer.setEmployerName(employerEntity.getEmployerName());
    	employer.setAddress(employerEntity.getAddress());  
    	employer.setAddress2(employerEntity.getAddress2());  
    	employer.setCity(employerEntity.getCity());
    	employer.setCounty(employerEntity.getCounty());
    	employer.setState(employerEntity.getState());
    	employer.setEmplZip(employerEntity.getZip());
    	employer.setEmplZip2(employerEntity.getZip2());
    	employer.setEmpHomePhoneNo(employerEntity.getHomePhoneNo());
    	employer.setEmpFaxNo(employerEntity.getFaxNo());
    	employer.setEmpMobilePhoneNo(employerEntity.getMobilePhoneNo());
    	employer.setEmpWorkPhoneNo(employerEntity.getWorkPhoneNo());
    	employer.setEmpFein(employerEntity.getFein());
    	employer.setEmail(employerEntity.getEmail());
    	employer.setCreateBy(employerEntity.getCreateBy());
    	employer.setUpdateBy(employerEntity.getLastUpdateBy());    	
    	employer.setEmplServiceBy(employerEntity.getServiceBy());
    	employer.setIsClosed(employerEntity.getIsClosed());
    	if(employerEntity.getEmplrClsDate()!=null){
    		employer.setEmplrClsDate(format.format(employerEntity.getEmplrClsDate()));
		}
    	employer.setEmplrClsReason(employerEntity.getEmplrClsReason());
		return employer;
    }
    
	public static EmployerEntity employerEntityMapper(Employer employer){
		EmployerEntity employerEntity=new EmployerEntity();
    	if(employer==null){
    		return employerEntity;
    	}
    	employerEntity.setEmployerId(employer.getEmployerId());
    	employerEntity.setEmployerName(employer.getEmployerName());
    	employerEntity.setAddress(employer.getAddress());   
    	employerEntity.setAddress2(employer.getAddress2());    	
    	employerEntity.setCity(employer.getCity());
    	employerEntity.setCounty(employer.getCounty());
    	employerEntity.setState(employer.getState());
    	employerEntity.setZip(employer.getEmplZip());
    	employerEntity.setZip2(employer.getEmplZip2());
    	employerEntity.setHomePhoneNo(employer.getEmpHomePhoneNo());
    	employerEntity.setFaxNo(employer.getEmpFaxNo());
    	employerEntity.setMobilePhoneNo(employer.getEmpMobilePhoneNo());
    	employerEntity.setWorkPhoneNo(employer.getEmpWorkPhoneNo());
    	employerEntity.setFein(employer.getEmpFein());
    	employerEntity.setEmail(employer.getEmail());
    	employerEntity.setCreateBy(employer.getCreateBy());
    	employerEntity.setLastUpdateBy(employer.getUpdateBy());  
    	employerEntity.setServiceBy(employer.getEmplServiceBy());
    	employerEntity.setIsClosed(employer.getIsClosed());
    	try{
    		if(employer.getEmplrClsDate()!=null){
    		employerEntity.setEmplrClsDate(format.parse(employer.getEmplrClsDate()));
    		}
		} catch(Exception ex){
			log.error("EmployerMapper::employerEntity => Unable to parse date: "+ex);
		}
    	employerEntity.setEmplrClsReason(employer.getEmplrClsReason());
    	return employerEntity;
    }
	
	public static AttorneyEntity getAttorneyEntity(Employer employer){
		AttorneyEntity attorneyEntity=new AttorneyEntity();
    	if(employer==null){
    		return attorneyEntity;
    	}
    	attorneyEntity.setAttorneyId(employer.getAttorneyId());
    	attorneyEntity.setAttorneyName(employer.getAttorneyName());
    	attorneyEntity.setAttorneyEmail(employer.getAttorneyEmail());    	
    	attorneyEntity.setBpr(employer.getBpr());
    	attorneyEntity.setAttorneyHomePhoneNo(employer.getAttorneyHomePhoneNo()); 
    	attorneyEntity.setAttorneyfaxNo(employer.getAttorneyFaxNo()); 
    	attorneyEntity.setAttorneyMobilePhoneNo(employer.getAttorneyMobilePhoneNo());
    	attorneyEntity.setAttorneyWorkPhoneNo(employer.getAttorneyWorkNo());
    	attorneyEntity.setContactPerson(employer.getContactPerson());
    	attorneyEntity.setContactEmail(employer.getContactEmail());  
    	attorneyEntity.setContactHomePhoneNo(employer.getContactHomePhoneNo()); 
    	attorneyEntity.setContactfaxNo(employer.getContactFaxNo()); 
    	attorneyEntity.setContactMobilePhoneNo(employer.getContactMobilePhoneNo());
    	attorneyEntity.setContactWorkPhoneNo(employer.getContactWorkNo());
    	attorneyEntity.setCreateBy(employer.getCreateBy());
    	attorneyEntity.setLastUpdateBy(employer.getUpdateBy());    	
    	attorneyEntity.setAddress1(employer.getAttorneyAddress1());    	
    	attorneyEntity.setAddress2(employer.getAttorneyAddress2());    	
    	attorneyEntity.setCity(employer.getAttorneyCity());    	
    	attorneyEntity.setState(employer.getAttorneyState());    	
    	attorneyEntity.setCounty(employer.getAttorneyCounty());    	
    	attorneyEntity.setZip(employer.getAttorneyZip());    	
    	attorneyEntity.setZip2(employer.getAttorneyZip2());    	
    	attorneyEntity.setStateAttorney(employer.isStateAttorney());    
    	attorneyEntity.setAttorneyServiceBy(employer.getAttorneyServiceBy());
    	attorneyEntity.setAttorneyContactServiceBy(employer.getAttorneyCTServiceBy());
    	attorneyEntity.setAttyIsClosed(employer.getAttyIsClosed());
    	try{
    		if(employer.getAttyClsDate()!=null){
    			attorneyEntity.setAttyClsDate(format.parse(employer.getAttyClsDate()));
    		}
		} catch(Exception ex){
			log.error("EmployerMapper::attorneyEntity => Unable to parse date: "+ex);
		}
    	attorneyEntity.setAttyClsReason(employer.getAttyClsReason());
		return attorneyEntity;
    }
	
	public static InsuranceEntity getInsuranceEntity(Employer employer){
		InsuranceEntity insuranceEntity=new InsuranceEntity();
    	if(employer==null){
    		return insuranceEntity;
    	}
    	insuranceEntity.setInsuranceId(employer.getInsuranceId());
    	insuranceEntity.setInsuranceName(employer.getInsuranceName());
    	insuranceEntity.setAdjusterName(employer.getInsAdjusterName());    	
    	insuranceEntity.setInsAddress(employer.getInsAddress()); 
    	insuranceEntity.setInsAddress2(employer.getInsAddress2()); 
    	insuranceEntity.setInsCity(employer.getInsCity());   
    	insuranceEntity.setCounty(employer.getInsCounty());    
    	insuranceEntity.setInsState(employer.getInsState());
    	insuranceEntity.setInsZip(employer.getInsZip()); 
    	insuranceEntity.setInsZip2(employer.getInsZip2());  
    	insuranceEntity.setHomePhoneNo(employer.getInsHomePhoneNo());
    	insuranceEntity.setFaxNo(employer.getInsFaxNo());
    	insuranceEntity.setMobilePhoneNo(employer.getInsMobilePhoneNo());
    	insuranceEntity.setWorkPhoneNo(employer.getInsWorkNo());
    	insuranceEntity.setInsEmail(employer.getInsEmail());    	
    	insuranceEntity.setCreateBy(employer.getCreateBy());
    	insuranceEntity.setLastUpdateBy(employer.getUpdateBy()); 
    	insuranceEntity.setServiceBy(employer.getInsServiceBy());
    	insuranceEntity.setInsIsClosed(employer.getInsIsClosed());
    	try{
    		if(employer.getInsClsDate()!=null){
    			insuranceEntity.setInsClsDate(format.parse(employer.getInsClsDate()));
    		}
		} catch(Exception ex){
			log.error("EmployerMapper::insuranceEntity => Unable to parse date: "+ex);
		}
    	insuranceEntity.setInsClsReason(employer.getInsClsReason());
		return insuranceEntity;
    }
	
	public static void insuranceMapper(Employer employer,InsuranceEntity insuranceEntity){
		if(insuranceEntity==null){
    		return;
    	}
		employer.setInsuranceId(insuranceEntity.getInsuranceId());
		employer.setInsuranceName(insuranceEntity.getInsuranceName());
		employer.setInsAdjusterName(insuranceEntity.getAdjusterName());    	
		employer.setInsAddress(insuranceEntity.getInsAddress()); 
		employer.setInsAddress2(insuranceEntity.getInsAddress2()); 
		employer.setInsCity(insuranceEntity.getInsCity());  
		employer.setInsCounty(insuranceEntity.getCounty()); 
		employer.setInsState(insuranceEntity.getInsState());
		employer.setInsZip(insuranceEntity.getInsZip());  
		employer.setInsZip2(insuranceEntity.getInsZip2()); 
		employer.setInsHomePhoneNo(insuranceEntity.getHomePhoneNo());
		employer.setInsFaxNo(insuranceEntity.getFaxNo());
		employer.setInsMobilePhoneNo(insuranceEntity.getMobilePhoneNo());
		employer.setInsWorkNo(insuranceEntity.getWorkPhoneNo());
		employer.setInsEmail(insuranceEntity.getInsEmail());
		employer.setInsServiceBy(insuranceEntity.getServiceBy());
		employer.setInsIsClosed(insuranceEntity.getInsIsClosed());
    	if(insuranceEntity.getInsClsDate()!=null){
    		employer.setInsClsDate(format.format(insuranceEntity.getInsClsDate()));
		}
    	employer.setInsClsReason(insuranceEntity.getInsClsReason());
    }
	
	public static TPAEntity getTPAEntity(Employer employer){
		TPAEntity tpaEntity=new TPAEntity();
    	if(employer==null){
    		return tpaEntity;
    	}
    	tpaEntity.setTpaId(employer.getTpaId());
    	tpaEntity.setTpaName(employer.getTpaName());
    	tpaEntity.setAdjusterName(employer.getTpaAdjusterName());
    
    	tpaEntity.setTpaAddress(employer.getTpaAddress()); 
    	tpaEntity.setTpaAddress2(employer.getTpaAddress2()); 
    	tpaEntity.setTpaCity(employer.getTpaCity());    	
    	tpaEntity.setTpaState(employer.getTpaState());
    	tpaEntity.setTpaZip(employer.getTpaZip());   
    	tpaEntity.setTpaZip2(employer.getTpaZip2());   
    	tpaEntity.setHomePhoneNo(employer.getTpaHomePhoneNo());
    	tpaEntity.setFaxNo(employer.getTpaFaxNo());
    	tpaEntity.setMobilePhoneNo(employer.getTpaMobilePhoneNo());
    	tpaEntity.setWorkPhoneNo(employer.getTpaWorkNo());
    	tpaEntity.setTpaEmail(employer.getTpaEmail());    	
    	tpaEntity.setCreateBy(employer.getCreateBy());
    	tpaEntity.setLastUpdateBy(employer.getUpdateBy());
    	tpaEntity.setServiceBy(employer.getTpaServiceBy());
    	tpaEntity.setTpaIsClosed(employer.getTpaIsClosed());
    	try{
    		if(employer.getTpaClsDate()!=null){
    			tpaEntity.setTpaClsDate(format.parse(employer.getTpaClsDate()));
    		}
		} catch(Exception ex){
			log.error("EmployerMapper::TpaEntity => Unable to parse date: "+ex);
		}
    	tpaEntity.setTpaClsReason(employer.getTpaClsReason());
		return tpaEntity;
    }
	
	public static void tpaMapper(Employer employer,TPAEntity tpaEntity){
		if(tpaEntity==null){
    		return;
    	}
		employer.setTpaId(tpaEntity.getTpaId());
		employer.setTpaName(tpaEntity.getTpaName());
		employer.setTpaAdjusterName(tpaEntity.getAdjusterName());
		
		employer.setTpaAddress(tpaEntity.getTpaAddress()); 
		employer.setTpaAddress2(tpaEntity.getTpaAddress2()); 
		employer.setTpaCity(tpaEntity.getTpaCity());    	
		employer.setTpaState(tpaEntity.getTpaState());
		employer.setTpaZip(tpaEntity.getTpaZip());   
		employer.setTpaZip2(tpaEntity.getTpaZip2());   
		employer.setTpaHomePhoneNo(tpaEntity.getHomePhoneNo());
		employer.setTpaFaxNo(tpaEntity.getFaxNo());
		employer.setTpaMobilePhoneNo(tpaEntity.getMobilePhoneNo());
		employer.setTpaWorkNo(tpaEntity.getWorkPhoneNo());
		employer.setTpaEmail(tpaEntity.getTpaEmail());
		employer.setTpaServiceBy(tpaEntity.getServiceBy());
		employer.setTpaIsClosed(tpaEntity.getTpaIsClosed());
    	if(tpaEntity.getTpaClsDate()!=null){
    		employer.setTpaClsDate(format.format(tpaEntity.getTpaClsDate()));
		}
    	employer.setTpaClsReason(tpaEntity.getTpaClsReason());
    }
	
	
	public static void attorneyMapper(Employer employer, AttorneyEntity attorneyEntity){
		if(attorneyEntity==null){
    		return;
    	}
		employer.setAttorneyId(attorneyEntity.getAttorneyId());
		employer.setAttorneyName(attorneyEntity.getAttorneyName());
		employer.setAttorneyEmail(attorneyEntity.getAttorneyEmail());    	
		employer.setBpr(attorneyEntity.getBpr());
		employer.setAttorneyHomePhoneNo(attorneyEntity.getAttorneyHomePhoneNo()); 
		employer.setAttorneyFaxNo(attorneyEntity.getAttorneyfaxNo()); 
		employer.setAttorneyMobilePhoneNo(attorneyEntity.getAttorneyMobilePhoneNo());
		employer.setAttorneyWorkNo(attorneyEntity.getAttorneyWorkPhoneNo());
		employer.setContactPerson(attorneyEntity.getContactPerson());
		employer.setContactEmail(attorneyEntity.getContactEmail());	
		employer.setContactHomePhoneNo(attorneyEntity.getContactHomePhoneNo()); 
    	employer.setContactFaxNo(attorneyEntity.getContactfaxNo()); 
    	employer.setContactMobilePhoneNo(attorneyEntity.getContactMobilePhoneNo());
    	employer.setContactWorkNo(attorneyEntity.getAttorneyWorkPhoneNo());
    	employer.setAttorneyAddress1(attorneyEntity.getAddress1 ());       
    	employer.setAttorneyAddress2(attorneyEntity.getAddress2());       
    	employer.setAttorneyCity(attorneyEntity.getCity());      
    	employer.setAttorneyState(attorneyEntity.getState());       
    	employer.setAttorneyCounty(attorneyEntity.getCounty());     
    	employer.setAttorneyZip(attorneyEntity.getZip());     
    	employer.setStateAttorney(attorneyEntity.isStateAttorney()); 
    	employer.setAttorneyServiceBy(attorneyEntity.getAttorneyServiceBy());
    	employer.setAttorneyCTServiceBy(attorneyEntity.getAttorneyContactServiceBy());
		employer.setAttyIsClosed(attorneyEntity.getAttyIsClosed());
    	if(attorneyEntity.getAttyClsDate()!=null){
    		employer.setAttyClsDate(format.format(attorneyEntity.getAttyClsDate()));
		}
    	employer.setAttyClsReason(attorneyEntity.getAttyClsReason());
    }	
}
