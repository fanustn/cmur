package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.dao.ClaimsDaoImpl;
import com.tn.gov.entity.AttorneyEntity;
import com.tn.gov.entity.EmployeeEntity;
import com.tn.gov.model.Employee;
//import com.tn.gov.util.SecurityUtil;

public class EmployeeMapper {
	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static Logger log = LogManager.getLogger(ClaimsDaoImpl.class);
	public static Employee employeeMapper(EmployeeEntity employeeEntity){
		Employee employee=new Employee();
    	if(employeeEntity==null){
    		return employee;
    	}
    	String ssn = employeeEntity.getSsn();
    	while(ssn.length()<9){
    		ssn = "0"+ssn;
    	}
    	String ssndisplay = "";
    	employee.setEmployeeId(employeeEntity.getEmployeeId());
    	employee.setFirstName(employeeEntity.getFirstName());
    	employee.setLastName(employeeEntity.getLastName());  
    	employee.setMiddleInit(employeeEntity.getMiddleInit());
    	employee.setEmail(employeeEntity.getEmail());
    	
    	employee.setSsn(ssn);
    	if(null != ssn && ssn.length() == 9){
    		ssndisplay = "***-**-" + ssn.substring((ssn.length())-4);
		}else if(null != ssn && (ssn.length() != 9)){
    		ssndisplay =ssn;
		}else{
			ssndisplay ="";
		}
    	employee.setSsnDisplay(ssndisplay);
    	
    	employee.setAddress1(employeeEntity.getAddress1());    	
    	employee.setAddress2(employeeEntity.getAddress2());    	
    	employee.setCity(employeeEntity.getCity());
    	employee.setCounty(employeeEntity.getCounty());
    	employee.setState(employeeEntity.getState());
    	employee.setZip(employeeEntity.getZip());
    	employee.setZip2(employeeEntity.getZip2());
    	employee.setServiceBy(employeeEntity.getServiceBy());
    	employee.setHomePhoneNo(employeeEntity.getHomePhoneNo());
    	employee.setMobileNo(employeeEntity.getCellPhoneNo());
    	employee.setWorkNo(employeeEntity.getWorkPhoneNo());
    	employee.setFaxNo(employeeEntity.getFaxNo());
    	if(employeeEntity.getDob()!=null){
    		employee.setDob(format.format(employeeEntity.getDob()));
		}
    	employee.setCreateBy(employeeEntity.getCreateBy());
    	employee.setUpdateBy(employeeEntity.getLastUpdateBy());    	
		return employee;
    }
    
	public static EmployeeEntity employeeEntityMapper(Employee employee){
		EmployeeEntity employeeEntity=new EmployeeEntity();
    	if(employee==null){
    		return employeeEntity;
    	}
    	employeeEntity.setEmployeeId(employee.getEmployeeId());
    	employeeEntity.setFirstName(employee.getFirstName());
    	employeeEntity.setLastName(employee.getLastName());  
    	employeeEntity.setMiddleInit(employee.getMiddleInit());
    	employeeEntity.setEmail(employee.getEmail());
    	employeeEntity.setSsn(employee.getSsn()); 
    	employeeEntity.setAddress1(employee.getAddress1());    	
    	employeeEntity.setAddress2(employee.getAddress2());    	
    	employeeEntity.setCity(employee.getCity());
    	employeeEntity.setCounty(employee.getCounty());
    	employeeEntity.setState(employee.getState());
    	employeeEntity.setZip(employee.getZip());
    	employeeEntity.setZip2(employee.getZip2());
    	employeeEntity.setServiceBy(employee.getServiceBy());
    	employeeEntity.setHomePhoneNo(employee.getHomePhoneNo());
    	employeeEntity.setCellPhoneNo(employee.getMobileNo());
    	employeeEntity.setWorkPhoneNo(employee.getWorkNo());
    	employeeEntity.setFaxNo(employee.getFaxNo());
    	try{
	    	if(employee.getDob()!=null && employee.getDob().trim().length()>0){
	    		employeeEntity.setDob(format.parse(employee.getDob()));
			}
		} catch(Exception ex){
			log.error("EmployeeMapper::employeeEntityMapper => Unable to parse date: "+ex);
		}
    	employeeEntity.setCreateBy(employee.getCreateBy());
    	employeeEntity.setLastUpdateBy(employee.getUpdateBy());    	
		return employeeEntity;
    }
	
	public static AttorneyEntity getAttorneyEntity(Employee employee){
		AttorneyEntity attorneyEntity=new AttorneyEntity();
    	if(employee==null){
    		return attorneyEntity;
    	}
    	attorneyEntity.setAttorneyId(employee.getAttorneyId());
    	attorneyEntity.setAttorneyName(employee.getAttorneyName());
    	attorneyEntity.setAttorneyEmail(employee.getAttorneyEmail());    	
    	attorneyEntity.setBpr(employee.getBpr());
    	attorneyEntity.setAttorneyHomePhoneNo(employee.getAttorneyHomePhoneNo()); 
    	attorneyEntity.setAttorneyfaxNo(employee.getAttorneyFaxNo()); 
    	attorneyEntity.setAttorneyMobilePhoneNo(employee.getAttorneyMobilePhoneNo());
    	attorneyEntity.setAttorneyWorkPhoneNo(employee.getAttorneyWorkNo());
    	attorneyEntity.setContactPerson(employee.getContactPerson());
    	attorneyEntity.setContactEmail(employee.getContactEmail());  
    	attorneyEntity.setContactHomePhoneNo(employee.getContactHomePhoneNo()); 
    	attorneyEntity.setContactfaxNo(employee.getContactFaxNo()); 
    	attorneyEntity.setContactMobilePhoneNo(employee.getContactMobilePhoneNo());
    	attorneyEntity.setContactWorkPhoneNo(employee.getContactWorkNo());
    	attorneyEntity.setCreateBy(employee.getCreateBy());
    	attorneyEntity.setLastUpdateBy(employee.getUpdateBy());    	
    	attorneyEntity.setAddress1(employee.getAttorneyAddress1());    	
    	attorneyEntity.setAddress2(employee.getAttorneyAddress2());    	
    	attorneyEntity.setCity(employee.getAttorneyCity());    	
    	attorneyEntity.setState(employee.getAttorneyState());    	
    	attorneyEntity.setCounty(employee.getAttorneyCounty());    	
    	attorneyEntity.setZip(employee.getAttorneyZip());    	
    	attorneyEntity.setZip2(employee.getAttorneyZip2());    	
    	attorneyEntity.setStateAttorney(employee.isStateAttorney());
    	attorneyEntity.setAttorneyServiceBy(employee.getEmpAttyServiceBy());
    	attorneyEntity.setAttorneyContactServiceBy(employee.getEmpAttyCTServiceBy());
		return attorneyEntity;
    }
	
	public static void attorneyMapper(Employee employee, AttorneyEntity attorneyEntity){
		if(attorneyEntity==null){
    		return;
    	}
		employee.setAttorneyId(attorneyEntity.getAttorneyId());
		employee.setAttorneyName(attorneyEntity.getAttorneyName());
		employee.setAttorneyEmail(attorneyEntity.getAttorneyEmail());    	
    	employee.setBpr(attorneyEntity.getBpr());
    	employee.setAttorneyHomePhoneNo(attorneyEntity.getAttorneyHomePhoneNo()); 
    	employee.setAttorneyFaxNo(attorneyEntity.getAttorneyfaxNo()); 
    	employee.setAttorneyMobilePhoneNo(attorneyEntity.getAttorneyMobilePhoneNo());
    	employee.setAttorneyWorkNo(attorneyEntity.getAttorneyWorkPhoneNo());
    	employee.setContactPerson(attorneyEntity.getContactPerson());
    	employee.setContactEmail(attorneyEntity.getContactEmail());	
    	employee.setContactHomePhoneNo(attorneyEntity.getContactHomePhoneNo()); 
    	employee.setContactFaxNo(attorneyEntity.getContactfaxNo()); 
    	employee.setContactMobilePhoneNo(attorneyEntity.getContactMobilePhoneNo());
    	employee.setContactWorkNo(attorneyEntity.getAttorneyWorkPhoneNo());
        employee.setAttorneyAddress1(attorneyEntity.getAddress1 ());       
        employee.setAttorneyAddress2(attorneyEntity.getAddress2());       
        employee.setAttorneyCity(attorneyEntity.getCity());      
        employee.setAttorneyState(attorneyEntity.getState());       
        employee.setAttorneyCounty(attorneyEntity.getCounty());     
        employee.setAttorneyZip(attorneyEntity.getZip());     
        employee.setAttorneyZip2(attorneyEntity.getZip2());   
        employee.setStateAttorney(attorneyEntity.isStateAttorney()); 
        employee.setEmpAttyServiceBy(attorneyEntity.getAttorneyServiceBy());
        employee.setEmpAttyCTServiceBy(attorneyEntity.getAttorneyContactServiceBy());
    }	
}
