package com.tn.gov.mapper;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.tn.gov.entity.CountyMasterEntity;
import com.tn.gov.entity.EmployerAddressEntity;
import com.tn.gov.entity.EmployerIndividualEntity;
import com.tn.gov.entity.EmployerIndividualPKEntity;
import com.tn.gov.entity.EmployerLocationEntity;
import com.tn.gov.entity.EmployerLocationProgramEntity;
import com.tn.gov.entity.EmployerLocationProgramPKEntity;
import com.tn.gov.entity.EmployerLocationSICCodeEntity;
import com.tn.gov.entity.EmployerMasterEntity;
import com.tn.gov.entity.EmployerOwnerMappingEntity;
import com.tn.gov.entity.EmployerOwnerMappingPKEntity;
import com.tn.gov.entity.FormMasterEntity;
import com.tn.gov.entity.FormMasterPKEntity;
import com.tn.gov.entity.ModuleMasterEntity;
import com.tn.gov.entity.SICCategoriesMasterEntity;
import com.tn.gov.entity.SICCodesMasterEntity;
import com.tn.gov.entity.SelfInsuredEmployerHEntity;
import com.tn.gov.entity.StateMasterEntity;
import com.tn.gov.entity.StatusDescriptionMasterEntity;
import com.tn.gov.entity.ZipCountyMapEntity;
import com.tn.gov.entity.ZipCountyMapPKEntity;
import com.tn.gov.entity.ZipMasterEntity;
//import com.tn.gov.entity.ZipPKEntity;
import com.tn.gov.entity.SelfInsuredEmployerDEntity;
import com.tn.gov.model.CountyMaster;
import com.tn.gov.model.EmployerAddress;
import com.tn.gov.model.EmployerIndividual;
import com.tn.gov.model.EmployerLocation;
import com.tn.gov.model.EmployerLocationProgram;
import com.tn.gov.model.EmployerLocationSICCode;
import com.tn.gov.model.EmployerMaster;
import com.tn.gov.model.EmployerOwnerMapping;
import com.tn.gov.model.FormMaster;
import com.tn.gov.model.ModuleMaster;
import com.tn.gov.model.SICCategoriesMaster;
import com.tn.gov.model.SICCodesMaster;
import com.tn.gov.model.SelfInsuredEmployerD;
import com.tn.gov.model.SelfInsuredEmployerH;
import com.tn.gov.model.StateMaster;
import com.tn.gov.model.StatusDescriptionMaster;
import com.tn.gov.model.ZipCountyMap;
import com.tn.gov.model.ZipMaster;

public class EmployerMasterMapper {

	private static DateFormat format = new SimpleDateFormat("MM-dd-yyyy");
	private static final Logger log = LogManager.getLogger(EmployerMasterMapper.class);

	public static EmployerMaster employerMasterMapper(EmployerMasterEntity employerMasterEntity) {
		EmployerMaster employerMaster = new EmployerMaster();
		employerMaster.setEmployerId(employerMasterEntity.getEmployerId());
		employerMaster.setEmployerName(employerMasterEntity.getEmployerName());
		employerMaster.setRelatedEmployerId(employerMasterEntity.getRelatedEmployerId());
		employerMaster.setSsnFlag(employerMasterEntity.getSsnFlag());
		employerMaster.setBusinessType(employerMasterEntity.getBusinessType());
		employerMaster.setBusinessDescription(employerMasterEntity.getBusinessDescription());
		employerMaster.setOwnershipType(employerMasterEntity.getOwnershipType());
		employerMaster.setFein(employerMasterEntity.getFein());
		employerMaster.setRelatedFein(employerMasterEntity.getRelatedFein());
		employerMaster.setModuleId(employerMasterEntity.getModuleId());
		employerMaster.setFormId(employerMasterEntity.getFormId());
		employerMaster.setRemarks(employerMasterEntity.getRemarks());
		employerMaster.setCreatedDate(employerMasterEntity.getCreatedDate());
		employerMaster.setUserId(employerMasterEntity.getUserId());
		employerMaster.setLastUpdatedBy(employerMasterEntity.getLastUpdatedBy());
		employerMaster.setLastUpdatedDate(employerMasterEntity.getLastUpdatedDate());
		employerMaster.setCloseDate(employerMasterEntity.getCloseDate());
		employerMaster.setEdiFlag(employerMasterEntity.getEdiFlag());
		employerMaster.setAction(employerMasterEntity.getAction());
		employerMaster.setciIndicator(employerMasterEntity.getCiIndicator());
		return employerMaster;

	}

	public static EmployerMasterEntity employerMasterEntityMapper(EmployerMaster employerMaster) {
		EmployerMasterEntity employerMasterEntity = new EmployerMasterEntity();
		employerMasterEntity.setEmployerId(employerMaster.getEmployerId());
		employerMasterEntity.setEmployerName(employerMaster.getEmployerName());
		employerMasterEntity.setRelatedEmployerId(employerMaster.getRelatedEmployerId());
		employerMasterEntity.setSsnFlag(employerMaster.getSsnFlag());
		employerMasterEntity.setBusinessType(employerMaster.getBusinessType());
		employerMasterEntity.setBusinessDescription(employerMaster.getBusinessDescription());
		employerMasterEntity.setOwnershipType(employerMaster.getOwnershipType());
		employerMasterEntity.setFein(employerMaster.getFein());
		employerMasterEntity.setRelatedFein(employerMaster.getRelatedFein());
		employerMasterEntity.setModuleId(employerMaster.getModuleId());
		employerMasterEntity.setFormId(employerMaster.getFormId());
		employerMasterEntity.setRemarks(employerMaster.getRemarks());
		employerMasterEntity.setCiIndicator(employerMaster.getciIndicator());
		try {
			if (employerMaster.getCreatedDate() != null) {
				employerMasterEntity.setCreatedDate(employerMaster.getCreatedDate());
			}
			if (employerMaster.getLastUpdatedDate() != null) {
				employerMasterEntity.setLastUpdatedDate(employerMaster.getLastUpdatedDate());
			}
			if (employerMaster.getCloseDate() != null) {
				employerMasterEntity.setCloseDate(employerMaster.getCloseDate());
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerMasterEntityMapper => Unable to parse date: " + ex);
		}
		employerMasterEntity.setUserId(employerMaster.getUserId());
		employerMasterEntity.setLastUpdatedBy(employerMaster.getLastUpdatedBy());
		employerMasterEntity.setEdiFlag(employerMaster.getEdiFlag());
		employerMasterEntity.setAction(employerMaster.getAction());
		return employerMasterEntity;
	}

	public static List<EmployerMaster> employerMasterListMapper(List<EmployerMasterEntity> employerEntityList) {
		List<EmployerMaster> employers = new ArrayList<EmployerMaster>();
		for (EmployerMasterEntity employerEntity : employerEntityList) {
			employers.add(employerMasterMapper(employerEntity));
		}
		return employers;
	}

	public static StateMaster stateMasterMapper(StateMasterEntity stateMasterEntity) {
		StateMaster stateMaster = new StateMaster();
		stateMaster.setStateCode(stateMasterEntity.getStateCode());
		stateMaster.setStateName(stateMasterEntity.getStateName());
		if (stateMasterEntity.getCreatedDate() != null) {
			stateMaster.setCreatedDate(format.format(stateMasterEntity.getCreatedDate()));
		}
		stateMaster.setUserId(stateMasterEntity.getUserId());
		stateMaster.setLastUpdatedBy(stateMasterEntity.getLastUpdatedBy());
		if (stateMasterEntity.getLastUpdatedDate() != null) {
			stateMaster.setLastUpdatedDate(format.format(stateMasterEntity.getLastUpdatedDate()));
		}
		if (stateMasterEntity.getCloseDate() != null) {
			stateMaster.setCloseDate(format.format(stateMasterEntity.getCloseDate()));
			stateMaster.setCloseDateDT(stateMasterEntity.getCloseDate());
		}
		stateMaster.setAction(stateMasterEntity.getAction());

		return stateMaster;

	}

	public static StateMasterEntity stateMasterEntityMapper(StateMaster stateMaster) {
		StateMasterEntity stateMasterEntity = new StateMasterEntity();
		stateMasterEntity.setStateCode(stateMaster.getStateCode().trim().toUpperCase());
		stateMasterEntity.setStateName(stateMaster.getStateName().trim().toUpperCase());
		try {
			if (stateMaster.getCreatedDate() != null) {
				stateMasterEntity.setCreatedDate(format.parse(stateMaster.getCreatedDate()));
			}
			if (stateMaster.getLastUpdatedDate() != null) {
				stateMasterEntity.setLastUpdatedDate(format.parse(stateMaster.getLastUpdatedDate()));
			}
			// if(stateMaster.getCloseDate()!=null || stateMaster.getCloseDate()!=""){
			stateMasterEntity.setCloseDate(stateMaster.getCloseDateDT());
			// }
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::stateMasterEntityMapper => Unable to parse date: " + ex);
		}
		stateMasterEntity.setUserId(stateMaster.getUserId());
		stateMasterEntity.setLastUpdatedBy(stateMaster.getLastUpdatedBy());
		stateMasterEntity.setAction(stateMaster.getAction());
		return stateMasterEntity;

	}

	public static List<StateMaster> stateMasterListMapper(List<StateMasterEntity> stateEntityList) {
		List<StateMaster> states = new ArrayList<StateMaster>();
		for (StateMasterEntity stateEntity : stateEntityList) {
			states.add(stateMasterMapper(stateEntity));
		}
		return states;
	}

	public static CountyMaster countyMasterMapper(CountyMasterEntity countyMasterEntity) {
		CountyMaster countyMaster = new CountyMaster();
		countyMaster.setCountyCode(countyMasterEntity.getCountyCode());
		countyMaster.setCountyName(countyMasterEntity.getCountyName());
		if (countyMasterEntity.getCreatedDate() != null) {
			countyMaster.setCreatedDate(format.format(countyMasterEntity.getCreatedDate()));
		}
		countyMaster.setUserId(countyMasterEntity.getUserId());
		countyMaster.setLastUpdatedBy(countyMasterEntity.getLastUpdatedBy());
		if (countyMasterEntity.getLastUpdatedDate() != null) {
			countyMaster.setLastUpdatedDate(format.format(countyMasterEntity.getLastUpdatedDate()));
		}
		if (countyMasterEntity.getCloseDate() != null) {
			countyMaster.setCloseDate(format.format(countyMasterEntity.getCloseDate()));
			countyMaster.setCloseDateDT(countyMasterEntity.getCloseDate());
		}
		countyMaster.setZone(countyMasterEntity.getZone());
		countyMaster.setExternalCountyCodeHospital(countyMasterEntity.getExternalCountyCodeHospital());
		countyMaster.setAction(countyMasterEntity.getAction());
		return countyMaster;

	}

	public static CountyMasterEntity countyMasterEntityMapper(CountyMaster countyMaster) {
		CountyMasterEntity countyMasterEntity = new CountyMasterEntity();
		countyMasterEntity.setCountyCode(countyMaster.getCountyCode());
		countyMasterEntity.setCountyName(countyMaster.getCountyName().trim().toUpperCase());
		try {
			if (countyMaster.getCreatedDate() != null) {
				countyMasterEntity.setCreatedDate(format.parse(countyMaster.getCreatedDate()));
			}
			if (countyMaster.getLastUpdatedDate() != null) {
				countyMasterEntity.setLastUpdatedDate(format.parse(countyMaster.getLastUpdatedDate()));
			}
			// if(countyMaster.getCloseDate()!=null){
			countyMasterEntity.setCloseDate(countyMaster.getCloseDateDT());
			// }
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::countyMasterEntityMapper => Unable to parse date: " + ex);
		}
		countyMasterEntity.setUserId(countyMaster.getUserId());
		countyMasterEntity.setLastUpdatedBy(countyMaster.getLastUpdatedBy());
		countyMasterEntity.setZone(countyMaster.getZone());
		countyMasterEntity.setExternalCountyCodeHospital(countyMaster.getExternalCountyCodeHospital());
		countyMasterEntity.setAction(countyMaster.getAction());
		return countyMasterEntity;

	}

	public static List<CountyMaster> countyMasterListMapper(List<CountyMasterEntity> countyEntityList) {
		List<CountyMaster> countyList = new ArrayList<CountyMaster>();
		for (CountyMasterEntity countyEntity : countyEntityList) {
			countyList.add(countyMasterMapper(countyEntity));
		}
		return countyList;
	}

	public static ZipMaster zipMasterMapper(ZipMasterEntity zipMasterEntity) {
		ZipMaster zipMaster = new ZipMaster();
		
	//	if(zipMasterEntity.getZipPKId() != null) {
	//		zipMaster.setZip1(zipMasterEntity.getZipPKId().getZip1());
	//		zipMaster.setZip2(zipMasterEntity.getZipPKId().getZip2());
	//	}
		if(zipMasterEntity.getZip1() != null) {
			zipMaster.setZip1(zipMasterEntity.getZip1());
		}
		if(zipMasterEntity.getZip2() != null) {
			zipMaster.setZip2(zipMasterEntity.getZip2());
		}
		if (zipMasterEntity.getCreatedDate() != null) {
			zipMaster.setCreatedDate(format.format(zipMasterEntity.getCreatedDate()));
		}
		zipMaster.setUserId(zipMasterEntity.getUserId());
		zipMaster.setLastUpdatedBy(zipMasterEntity.getLastUpdatedBy());
		if (zipMasterEntity.getLastUpdatedDate() != null) {
			zipMaster.setLastUpdatedDate(format.format(zipMasterEntity.getLastUpdatedDate()));
		}
		if (zipMasterEntity.getCloseDate() != null) {
			zipMaster.setCloseDate(format.format(zipMasterEntity.getCloseDate()));
			zipMaster.setCloseDateDT(zipMasterEntity.getCloseDate());
		}
		zipMaster.setZone(zipMasterEntity.getZone());
		zipMaster.setAction(zipMasterEntity.getAction());
		return zipMaster;

	}

	public static ZipMasterEntity zipMasterEntityMapper(ZipMaster zipMaster) {
		ZipMasterEntity zipMasterEntity = new ZipMasterEntity();

		//ZipPKEntity zipPKEntity = new ZipPKEntity();
		//zipPKEntity.setZip1(zipMaster.getZip1());
		//zipPKEntity.setZip2(zipMaster.getZip2());

		//zipMasterEntity.setZipPKId(zipPKEntity);
		zipMasterEntity.setZip1(zipMaster.getZip1());
		zipMasterEntity.setZip2(zipMaster.getZip2());
		
		try {
			if (zipMaster.getCreatedDate() != null) {
				zipMasterEntity.setCreatedDate(format.parse(zipMaster.getCreatedDate()));
			}
			if (zipMaster.getLastUpdatedDate() != null) {
				zipMasterEntity.setLastUpdatedDate(format.parse(zipMaster.getLastUpdatedDate()));
			}
			// if(zipMaster.getCloseDate()!=null){
			zipMasterEntity.setCloseDate(zipMaster.getCloseDateDT());
			// }
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::countyMasterEntityMapper => Unable to parse date: " + ex);
		}
		zipMasterEntity.setUserId(zipMaster.getUserId());
		zipMasterEntity.setLastUpdatedBy(zipMaster.getLastUpdatedBy());
		zipMasterEntity.setZone(zipMaster.getZone());
		zipMasterEntity.setAction(zipMaster.getAction());
		return zipMasterEntity;

	}

	public static List<ZipMaster> zipMasterListMapper(List<ZipMasterEntity> zipEntityList) {
		List<ZipMaster> zipList = new ArrayList<ZipMaster>();
		for (ZipMasterEntity zipEntity : zipEntityList) {
			if (zipEntity != null) {
				zipList.add(zipMasterMapper(zipEntity));
			}
		}
		return zipList;
	}

	public static ZipCountyMap zipCountyMapMapper(ZipCountyMapEntity zipCountyMapEntity) {
		ZipCountyMap zipCountyMap = new ZipCountyMap();
		zipCountyMap.setZip(zipCountyMapEntity.getZipCountyMapPKEntity().getZip());
		zipCountyMap.setCountyCode(zipCountyMapEntity.getZipCountyMapPKEntity().getCountyCode());
		zipCountyMap.setStateCode(zipCountyMapEntity.getZipCountyMapPKEntity().getStateCode());

		zipCountyMap.setCountyName(zipCountyMapEntity.getCountyName());
		return zipCountyMap;

	}

	public static ZipCountyMapEntity zipCountyMapEntityMapper(ZipCountyMap zipCountyMap) {
		ZipCountyMapEntity zipCountyMapEntity = new ZipCountyMapEntity();

		ZipCountyMapPKEntity zipCountyMapPKEntity = new ZipCountyMapPKEntity();
		zipCountyMapPKEntity.setZip(zipCountyMap.getZip());
		zipCountyMapPKEntity.setCountyCode(zipCountyMap.getCountyCode());
		zipCountyMapPKEntity.setStateCode(zipCountyMap.getStateCode());

		zipCountyMapEntity.setZipCountyMapPKEntity(zipCountyMapPKEntity);

		zipCountyMapEntity.setCountyName(zipCountyMap.getCountyName());
		return zipCountyMapEntity;

	}

	public static List<ZipCountyMap> zipCountyMapListMapper(List<ZipCountyMapEntity> zipCountyMapEntityList) {
		List<ZipCountyMap> zipCountyMapList = new ArrayList<ZipCountyMap>();
		for (ZipCountyMapEntity zipCountyMapEntity : zipCountyMapEntityList) {
			zipCountyMapList.add(zipCountyMapMapper(zipCountyMapEntity));
		}
		return zipCountyMapList;
	}

	public static SICCodesMaster sicCodesMasterMapper(SICCodesMasterEntity sicCodesMasterEntity) {
		SICCodesMaster sicCodesMaster = new SICCodesMaster();
		sicCodesMaster.setCategoryId(sicCodesMasterEntity.getCategoryId());
		sicCodesMaster.setCategoryDescription(sicCodesMasterEntity.getCategoryDescription());
		sicCodesMaster.setSicCode(sicCodesMasterEntity.getSicCode());
		sicCodesMaster.setNaicsCode(sicCodesMasterEntity.getNaicsCode());
		if (sicCodesMasterEntity.getCreatedDate() != null) {
			sicCodesMaster.setCreatedDate(format.format(sicCodesMasterEntity.getCreatedDate()));
		}
		sicCodesMaster.setUserId(sicCodesMasterEntity.getUserId());
		sicCodesMaster.setLastUpdatedBy(sicCodesMasterEntity.getLastUpdatedBy());
		if (sicCodesMasterEntity.getLastUpdatedDate() != null) {
			sicCodesMaster.setLastUpdatedDate(format.format(sicCodesMasterEntity.getLastUpdatedDate()));
		}
		sicCodesMaster.setAction(sicCodesMasterEntity.getAction());
		return sicCodesMaster;

	}

	public static SICCodesMasterEntity sicCodesMasterEntityMapper(SICCodesMaster sicCodesMaster) {
		SICCodesMasterEntity sicCodesMasterEntity = new SICCodesMasterEntity();

		sicCodesMasterEntity.setCategoryId(sicCodesMaster.getCategoryId());
		sicCodesMasterEntity.setCategoryDescription(sicCodesMaster.getCategoryDescription());
		sicCodesMasterEntity.setSicCode(sicCodesMaster.getSicCode());
		sicCodesMasterEntity.setNaicsCode(sicCodesMaster.getNaicsCode());
		try {
			if (sicCodesMaster.getCreatedDate() != null) {
				sicCodesMasterEntity.setCreatedDate(format.parse(sicCodesMaster.getCreatedDate()));
			}
			if (sicCodesMaster.getLastUpdatedDate() != null) {
				sicCodesMasterEntity.setLastUpdatedDate(format.parse(sicCodesMaster.getLastUpdatedDate()));
			}

		} catch (Exception ex) {
			log.error("EmployerMasterMapper::sicCodesMasterEntityMapper => Unable to parse date: " + ex);
		}
		sicCodesMasterEntity.setUserId(sicCodesMaster.getUserId());
		sicCodesMasterEntity.setLastUpdatedBy(sicCodesMaster.getLastUpdatedBy());
		sicCodesMasterEntity.setAction(sicCodesMaster.getAction());
		return sicCodesMasterEntity;

	}

	public static List<SICCodesMaster> sicCodesMasterListMapper(List<SICCodesMasterEntity> sicCodesEntityList) {
		List<SICCodesMaster> sicCodesList = new ArrayList<SICCodesMaster>();
		for (SICCodesMasterEntity sicCodesEntity : sicCodesEntityList) {
			sicCodesList.add(sicCodesMasterMapper(sicCodesEntity));
		}
		return sicCodesList;
	}

	public static SICCategoriesMaster sicCategoriesMasterMapper(SICCategoriesMasterEntity sicCategoriesMasterEntity) {
		SICCategoriesMaster sicCategoriesMaster = new SICCategoriesMaster();
		sicCategoriesMaster.setCategoryId(sicCategoriesMasterEntity.getCategoryId());
		sicCategoriesMaster.setCategoryDescription(sicCategoriesMasterEntity.getCategoryDescription());

		if (sicCategoriesMasterEntity.getCreatedDate() != null) {
			sicCategoriesMaster.setCreatedDate(format.format(sicCategoriesMasterEntity.getCreatedDate()));
		}
		sicCategoriesMaster.setUserId(sicCategoriesMasterEntity.getUserId());
		sicCategoriesMaster.setLastUpdatedBy(sicCategoriesMasterEntity.getLastUpdatedBy());
		if (sicCategoriesMasterEntity.getLastUpdatedDate() != null) {
			sicCategoriesMaster.setLastUpdatedDate(format.format(sicCategoriesMasterEntity.getLastUpdatedDate()));
		}
		sicCategoriesMaster.setAction(sicCategoriesMasterEntity.getAction());
		return sicCategoriesMaster;

	}

	public static SICCategoriesMasterEntity sicCategoriesMasterEntityMapper(SICCategoriesMaster sicCategoriesMaster) {
		SICCategoriesMasterEntity sicCategoriesMasterEntity = new SICCategoriesMasterEntity();

		sicCategoriesMasterEntity.setCategoryId(sicCategoriesMaster.getCategoryId());
		sicCategoriesMasterEntity.setCategoryDescription(sicCategoriesMaster.getCategoryDescription());

		try {
			if (sicCategoriesMaster.getCreatedDate() != null) {
				sicCategoriesMasterEntity.setCreatedDate(format.parse(sicCategoriesMaster.getCreatedDate()));
			}
			if (sicCategoriesMaster.getLastUpdatedDate() != null) {
				sicCategoriesMasterEntity.setLastUpdatedDate(format.parse(sicCategoriesMaster.getLastUpdatedDate()));
			}

		} catch (Exception ex) {
			log.error("EmployerMasterMapper::sicCategoriesMasterEntityMapper => Unable to parse date: " + ex);
		}
		sicCategoriesMasterEntity.setUserId(sicCategoriesMaster.getUserId());
		sicCategoriesMasterEntity.setLastUpdatedBy(sicCategoriesMaster.getLastUpdatedBy());
		sicCategoriesMasterEntity.setAction(sicCategoriesMaster.getAction());
		return sicCategoriesMasterEntity;

	}

	public static List<SICCategoriesMaster> sicCategoriesMasterListMapper(
			List<SICCategoriesMasterEntity> sicCategoriesEntityList) {
		List<SICCategoriesMaster> sicCategoriesList = new ArrayList<SICCategoriesMaster>();
		for (SICCategoriesMasterEntity sicCategoriesEntity : sicCategoriesEntityList) {
			sicCategoriesList.add(sicCategoriesMasterMapper(sicCategoriesEntity));
		}
		return sicCategoriesList;
	}

	public static EmployerIndividual employerIndividualMapper(EmployerIndividualEntity employerIndividualEntity) {
		EmployerIndividual employerIndividual = new EmployerIndividual();

		employerIndividual.setEmployerId(employerIndividualEntity.getEmployerId());
		employerIndividual.setIndividualId(employerIndividualEntity.getIndividualId());
		employerIndividual.setRelatedEmployerId(employerIndividualEntity.getRelatedEmployerId());

		if (employerIndividualEntity.getCloseDate() != null) {
			employerIndividual.setCloseDate(employerIndividualEntity.getCloseDate());
		}
		employerIndividual.setOwnerName(employerIndividualEntity.getOwnerName());
		employerIndividual.setOwnerType(employerIndividualEntity.getOwnerType());

		employerIndividual.setRemarks(employerIndividualEntity.getRemarks());
		if (employerIndividualEntity.getCreatedDate() != null) {
			employerIndividual.setCreatedDate(employerIndividualEntity.getCreatedDate());
		}
		employerIndividual.setUserId(employerIndividualEntity.getUserId());
		employerIndividual.setLastUpdatedBy(employerIndividualEntity.getLastUpdatedBy());
		if (employerIndividualEntity.getLastUpdatedDate() != null) {
			employerIndividual.setLastUpdatedDate(employerIndividualEntity.getLastUpdatedDate());
		}
		employerIndividual.setHistoryFlag(employerIndividualEntity.getHistoryFlag());
		employerIndividual.setIndividualFirstName(employerIndividualEntity.getIndividualFirstName());
		employerIndividual.setIndividualmiddleInitial(employerIndividualEntity.getIndividualmiddleInitial());
		employerIndividual.setIndividualLastName(employerIndividualEntity.getIndividualLastName());

		employerIndividual.setEdiFlag(employerIndividualEntity.getEdiFlag());
		employerIndividual.setAction(employerIndividualEntity.getAction());
		return employerIndividual;

	}

	public static EmployerIndividualEntity employerIndividualEntityMapper(EmployerIndividual employerIndividual) {
		EmployerIndividualEntity employerIndividualEntity = new EmployerIndividualEntity();

		EmployerIndividualPKEntity employerIndividualPKEntity = new EmployerIndividualPKEntity();

		employerIndividualEntity.setEmployerId(employerIndividual.getEmployerId());
		employerIndividualEntity.setIndividualId(employerIndividual.getIndividualId());

		// employerIndividualEntity.setEmployerIndividualPKId(employerIndividualPKEntity);

		employerIndividualEntity.setRelatedEmployerId(employerIndividual.getRelatedEmployerId());

		employerIndividualEntity.setOwnerName(employerIndividual.getOwnerName());
		employerIndividualEntity.setOwnerType(employerIndividual.getOwnerType());

		employerIndividualEntity.setRemarks(employerIndividual.getRemarks());
		employerIndividualEntity.setUserId(employerIndividual.getUserId());
		employerIndividualEntity.setLastUpdatedBy(employerIndividual.getLastUpdatedBy());
		employerIndividualEntity.setHistoryFlag(employerIndividual.getHistoryFlag());
		employerIndividualEntity.setIndividualFirstName(employerIndividual.getIndividualFirstName());
		employerIndividualEntity.setIndividualmiddleInitial(employerIndividual.getIndividualmiddleInitial());
		employerIndividualEntity.setIndividualLastName(employerIndividual.getIndividualLastName());

		employerIndividualEntity.setEdiFlag(employerIndividual.getEdiFlag());
		employerIndividualEntity.setAction(employerIndividual.getAction());

		try {
			if (employerIndividual.getCreatedDate() != null) {
				employerIndividualEntity.setCreatedDate(employerIndividual.getCreatedDate());
			}
			if (employerIndividual.getLastUpdatedDate() != null) {
				employerIndividualEntity.setLastUpdatedDate(employerIndividual.getLastUpdatedDate());
			}
			if (employerIndividual.getCloseDate() != null) {
				employerIndividualEntity.setCloseDate(employerIndividual.getCloseDate());
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerIndividualEntityMapper => Unable to parse date: " + ex);
		}
		return employerIndividualEntity;
	}

	public static List<EmployerIndividual> employerIndividualListMapper(
			List<EmployerIndividualEntity> employerIndividualEntityList) {
		List<EmployerIndividual> employerIndividualList = new ArrayList<EmployerIndividual>();
		for (EmployerIndividualEntity employerIndividualEntity : employerIndividualEntityList) {
			employerIndividualList.add(employerIndividualMapper(employerIndividualEntity));
		}
		return employerIndividualList;
	}

	public static EmployerAddress employerAddressMapperUpdateAddrDtls(EmployerAddress employerAddress, EmployerAddressEntity employerAddressEntity) {
		//EmployerAddress employerAddress = new EmployerAddress();

		employerAddress.setAddressId(employerAddressEntity.getAddressId());
		employerAddress.setEmployerId(employerAddressEntity.getEmployerId());

		employerAddress.setRelatedEmployerId(employerAddressEntity.getRelatedEmployerId());

		employerAddress.setAddress1(employerAddressEntity.getAddress1());
		employerAddress.setAddress2(employerAddressEntity.getAddress2());
		employerAddress.setStateCode(employerAddressEntity.getStateCode());
		employerAddress.setCountyCode(employerAddressEntity.getCountyCode());
		employerAddress.setCity(employerAddressEntity.getCity());
		employerAddress.setZip1(employerAddressEntity.getZip1());
		employerAddress.setZip2(employerAddressEntity.getZip2());
		employerAddress.setTelephone(employerAddressEntity.getTelephone());
		employerAddress.setFax(employerAddressEntity.getFax());
		employerAddress.setEmail(employerAddressEntity.getEmail());
		employerAddress.setOutOfCountryAddress(employerAddressEntity.getOutOfCountryAddress());

		employerAddress.setCloseDate(employerAddressEntity.getCloseDate());

		employerAddress.setCreatedDate(employerAddressEntity.getCreatedDate());

		employerAddress.setUserId(employerAddressEntity.getUserId());
		employerAddress.setLastUpdatedBy(employerAddressEntity.getLastUpdatedBy());

		employerAddress.setLastUpdatedDate(employerAddressEntity.getLastUpdatedDate());

		employerAddress.setHistoryFlag(employerAddressEntity.getHistoryFlag());

		employerAddress.setValidated(employerAddressEntity.getValidated());

		employerAddress.setEdiFlag(employerAddressEntity.getEdiFlag());
		employerAddress.setAction(employerAddressEntity.getAction());
		return employerAddress;

	}
	
	public static EmployerAddress employerAddressMapper(EmployerAddressEntity employerAddressEntity) {
		EmployerAddress employerAddress = new EmployerAddress();

		employerAddress.setAddressId(employerAddressEntity.getAddressId());
		employerAddress.setEmployerId(employerAddressEntity.getEmployerId());

		employerAddress.setRelatedEmployerId(employerAddressEntity.getRelatedEmployerId());

		employerAddress.setAddress1(employerAddressEntity.getAddress1());
		employerAddress.setAddress2(employerAddressEntity.getAddress2());
		employerAddress.setStateCode(employerAddressEntity.getStateCode());
		employerAddress.setCountyCode(employerAddressEntity.getCountyCode());
		employerAddress.setCity(employerAddressEntity.getCity());
		employerAddress.setZip1(employerAddressEntity.getZip1());
		employerAddress.setZip2(employerAddressEntity.getZip2());
		employerAddress.setTelephone(employerAddressEntity.getTelephone());
		employerAddress.setFax(employerAddressEntity.getFax());
		employerAddress.setEmail(employerAddressEntity.getEmail());
		employerAddress.setOutOfCountryAddress(employerAddressEntity.getOutOfCountryAddress());

		employerAddress.setCloseDate(employerAddressEntity.getCloseDate());

		employerAddress.setCreatedDate(employerAddressEntity.getCreatedDate());

		employerAddress.setUserId(employerAddressEntity.getUserId());
		employerAddress.setLastUpdatedBy(employerAddressEntity.getLastUpdatedBy());

		employerAddress.setLastUpdatedDate(employerAddressEntity.getLastUpdatedDate());

		employerAddress.setHistoryFlag(employerAddressEntity.getHistoryFlag());

		employerAddress.setValidated(employerAddressEntity.getValidated());

		employerAddress.setEdiFlag(employerAddressEntity.getEdiFlag());
		employerAddress.setAction(employerAddressEntity.getAction());
		return employerAddress;

	}
	
	public static EmployerAddress employerAddressMapperAddLocDetails(EmployerAddress employerAddress, EmployerLocationEntity employerLocationEntity) {
		
		employerAddress.setLocationId(employerLocationEntity.getLocationId());
		employerAddress.setLocationName(employerLocationEntity.getLocationName());
		employerAddress.setHomeOfficeIndicator(employerLocationEntity.getHomeOfficeIndicator());
		employerAddress.setCoverageType(employerLocationEntity.getCoverageType());
		employerAddress.setAddressId(employerLocationEntity.getAddressId());
		//employerAddress.setNumberOfEmployees(employerLocationEntity.getNumberOfEmployees());
		
		return employerAddress;

	}

	public static EmployerAddressEntity employerAddressEntityMapper(EmployerAddress employerAddress) {
		EmployerAddressEntity employerAddressEntity = new EmployerAddressEntity();

		employerAddressEntity.setAddressId(employerAddress.getAddressId());
		employerAddressEntity.setEmployerId(employerAddress.getEmployerId());

		employerAddressEntity.setRelatedEmployerId(employerAddress.getRelatedEmployerId());

		employerAddressEntity.setAddress1(employerAddress.getAddress1());
		employerAddressEntity.setAddress2(employerAddress.getAddress2());
		employerAddressEntity.setStateCode(employerAddress.getStateCode());
		employerAddressEntity.setCountyCode(employerAddress.getCountyCode());
		employerAddressEntity.setCity(employerAddress.getCity());
		employerAddressEntity.setZip1(employerAddress.getZip1());
		employerAddressEntity.setZip2(employerAddress.getZip2());
		employerAddressEntity.setTelephone(employerAddress.getTelephone());
		employerAddressEntity.setFax(employerAddress.getFax());
		employerAddressEntity.setEmail(employerAddress.getEmail());
		employerAddressEntity.setOutOfCountryAddress(employerAddress.getOutOfCountryAddress());

		try {
			employerAddressEntity.setCreatedDate(employerAddress.getCreatedDate());

			employerAddressEntity.setLastUpdatedDate(employerAddress.getLastUpdatedDate());

			employerAddressEntity.setCloseDate(employerAddress.getCloseDate());

		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerAddressEntityMapper => Unable to parse date: " + ex);
		}
		employerAddressEntity.setUserId(employerAddress.getUserId());
		employerAddressEntity.setLastUpdatedBy(employerAddress.getLastUpdatedBy());

		employerAddressEntity.setHistoryFlag(employerAddress.getHistoryFlag());

		employerAddressEntity.setValidated(employerAddress.getValidated());

		employerAddressEntity.setEdiFlag(employerAddress.getEdiFlag());
		employerAddressEntity.setAction(employerAddress.getAction());
		return employerAddressEntity;

	}

	public static List<EmployerAddress> employerAddressListMapper(
			List<EmployerAddressEntity> employerAddressEntityList) {
		List<EmployerAddress> employerAddresses = new ArrayList<EmployerAddress>();
		for (EmployerAddressEntity employerAddressEntity : employerAddressEntityList) {
			employerAddresses.add(employerAddressMapper(employerAddressEntity));
		}
		return employerAddresses;
	}

	public static EmployerLocation employerLocationMapper(EmployerLocationEntity employerLocationEntity) {
		EmployerLocation employerLocation = new EmployerLocation();

		employerLocation.setLocationId(employerLocationEntity.getLocationId());
		employerLocation.setLeaseLocation(employerLocationEntity.getLeaseLocation());
		employerLocation.setLocationName(employerLocationEntity.getLocationName());

		employerLocation.setCoverageType(employerLocationEntity.getCoverageType());
		employerLocation.setHomeOfficeIndicator(employerLocationEntity.getHomeOfficeIndicator());

		employerLocation.setAddressId(employerLocationEntity.getAddressId());
		employerLocation.setAddressType(employerLocationEntity.getAddressType());
		employerLocation.setEmployerId(employerLocationEntity.getEmployerId());

		employerLocation.setRelatedEmployerId(employerLocationEntity.getRelatedEmployerId());
		employerLocation.setDetailsExist(employerLocationEntity.getDetailsExist());

		if (employerLocationEntity.getCloseDate() != null) {
			employerLocation.setCloseDate(format.format(employerLocationEntity.getCloseDate()));
		}
		if (employerLocationEntity.getNumberOfEmployees() != null)
			employerLocation.setNumberOfEmployees(employerLocationEntity.getNumberOfEmployees().intValue());

		if (employerLocationEntity.getCreatedDate() != null) {
			employerLocation.setCreatedDate(format.format(employerLocationEntity.getCreatedDate()));
		}
		employerLocation.setUserId(employerLocationEntity.getUserId());
		employerLocation.setLastUpdatedBy(employerLocationEntity.getLastUpdatedBy());
		if (employerLocationEntity.getLastUpdatedDate() != null) {
			employerLocation.setLastUpdatedDate(format.format(employerLocationEntity.getLastUpdatedDate()));
		}
		employerLocation.setHistoryFlag(employerLocationEntity.getHistoryFlag());
		if (employerLocationEntity.getPrintOnDate() != null) {
			employerLocation.setPrintOnDate(format.format(employerLocationEntity.getPrintOnDate()));
		}

		employerLocation.setLocationCreationIndicator(employerLocationEntity.getLocationCreationIndicator());

		employerLocation.setEdiFlag(employerLocationEntity.getEdiFlag());
		employerLocation.setEmployerUICode(employerLocationEntity.getEmployerUICode());

		employerLocation.setAction(employerLocationEntity.getAction());
		return employerLocation;

	}

	public static EmployerLocationEntity employerLocationEntityMapper(EmployerLocation employerLocation) {
		EmployerLocationEntity employerLocationEntity = new EmployerLocationEntity();

		employerLocationEntity.setLocationId(employerLocation.getLocationId());
		employerLocationEntity.setLeaseLocation(employerLocation.getLeaseLocation());
		employerLocationEntity.setLocationName(employerLocation.getLocationName());

		employerLocationEntity.setCoverageType(employerLocation.getCoverageType());
		employerLocationEntity.setHomeOfficeIndicator(employerLocation.getHomeOfficeIndicator());

		employerLocationEntity.setAddressId(employerLocation.getAddressId());
		employerLocationEntity.setAddressType(employerLocation.getAddressType());
		employerLocationEntity.setEmployerId(employerLocation.getEmployerId());

		employerLocationEntity.setRelatedEmployerId(employerLocation.getRelatedEmployerId());
		employerLocationEntity.setDetailsExist(employerLocation.getDetailsExist());

		try {
			if (employerLocation.getCreatedDate() != null) {
				employerLocationEntity.setCreatedDate(format.parse(employerLocation.getCreatedDate()));
			}
			if (employerLocation.getLastUpdatedDate() != null) {
				employerLocationEntity.setLastUpdatedDate(format.parse(employerLocation.getLastUpdatedDate()));
			}
			if (employerLocation.getCloseDate() != null) {
				employerLocationEntity.setCloseDate(format.parse(employerLocation.getCloseDate()));
			}
			if (employerLocation.getPrintOnDate() != null) {
				employerLocationEntity.setPrintOnDate(format.parse(employerLocation.getPrintOnDate()));
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerLocationEntityMapper => Unable to parse date: " + ex);
		}
		if (employerLocation.getNumberOfEmployees() != null)
			employerLocationEntity.setNumberOfEmployees(employerLocation.getNumberOfEmployees().longValue());

		employerLocationEntity.setUserId(employerLocation.getUserId());
		employerLocationEntity.setLastUpdatedBy(employerLocation.getLastUpdatedBy());

		employerLocationEntity.setHistoryFlag(employerLocation.getHistoryFlag());

		employerLocationEntity.setLocationCreationIndicator(employerLocation.getLocationCreationIndicator());

		employerLocationEntity.setEdiFlag(employerLocation.getEdiFlag());
		employerLocationEntity.setEmployerUICode(employerLocation.getEmployerUICode());

		employerLocationEntity.setAction(employerLocation.getAction());
		return employerLocationEntity;

	}
	
	public static EmployerLocationEntity employerLocationEntityFromAddressMapper(EmployerAddress employerAddress) {
		EmployerLocationEntity employerLocationEntity = new EmployerLocationEntity();

		
		employerLocationEntity.setLocationId(employerAddress.getLocationId());
		if (employerAddress.getLeaseLocation() == null) {
			employerLocationEntity.setLeaseLocation(0);
		}else {
			employerLocationEntity.setLeaseLocation(employerAddress.getLeaseLocation());
		}
		
		employerLocationEntity.setLocationName(employerAddress.getLocationName());
		if (employerAddress.getCoverageType() == null) {
			employerLocationEntity.setCoverageType(0);
		}else {		
			employerLocationEntity.setCoverageType(employerAddress.getCoverageType());
		}
		if (employerAddress.getHomeOfficeIndicator() == null) {
			employerLocationEntity.setHomeOfficeIndicator("0");
		}else {
			employerLocationEntity.setHomeOfficeIndicator(employerAddress.getHomeOfficeIndicator());
		}
		employerLocationEntity.setAddressId(employerAddress.getAddressId());
		if(employerAddress.getAddrType() == null) {
			employerLocationEntity.setAddressType(0);
		}else {
			employerLocationEntity.setAddressType(employerAddress.getAddrType());
		}
		employerLocationEntity.setEmployerId(employerAddress.getEmployerId());

		employerLocationEntity.setRelatedEmployerId(employerAddress.getRelatedEmployerId());
		employerLocationEntity.setDetailsExist(null);

		try {
			if (employerAddress.getCreatedDate() != null) {
				employerLocationEntity.setCreatedDate(employerAddress.getCreatedDate());
			}
			if (employerAddress.getLastUpdatedDate() != null) {
				employerLocationEntity.setLastUpdatedDate(employerAddress.getLastUpdatedDate());
			}
			if (employerAddress.getCloseDate() != null) {
				employerLocationEntity.setCloseDate(employerAddress.getCloseDate());
			}		
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerLocationEntityMapper => Unable to parse date: " + ex);
		}
		if (employerAddress.getNumberOfEmployees() != null)
			employerLocationEntity.setNumberOfEmployees(employerAddress.getNumberOfEmployees().longValue());
		employerLocationEntity.setPrintOnDate(null);
		employerLocationEntity.setUserId(employerAddress.getUserId());
		employerLocationEntity.setLastUpdatedBy(employerAddress.getLastUpdatedBy());

		employerLocationEntity.setHistoryFlag(employerAddress.getHistoryFlag());

		employerLocationEntity.setLocationCreationIndicator(null);

		employerLocationEntity.setEdiFlag(employerAddress.getEdiFlag());
		employerLocationEntity.setEmployerUICode(null);

		employerLocationEntity.setAction(employerAddress.getAction());
		return employerLocationEntity;

	}

	public static List<EmployerLocation> employerLocationListMapper(
			List<EmployerLocationEntity> employerLocationEntityList) {
		List<EmployerLocation> employerLocations = new ArrayList<EmployerLocation>();
		for (EmployerLocationEntity employerLocationEntity : employerLocationEntityList) {
			employerLocations.add(employerLocationMapper(employerLocationEntity));
		}
		return employerLocations;
	}

	public static EmployerLocationProgramEntity employerLocationProgramEntityMapper(
			EmployerLocationProgram employerLocationProgram) {
		EmployerLocationProgramEntity employerLocationProgramEntity = new EmployerLocationProgramEntity();
		EmployerLocationProgramPKEntity employerLocationProgramPKEntity = new EmployerLocationProgramPKEntity();

		employerLocationProgramPKEntity.setLocationId(employerLocationProgram.getLocationId());
		employerLocationProgramPKEntity.setEmployerId(employerLocationProgram.getEmployerId());
		employerLocationProgramPKEntity.setProgramType(employerLocationProgram.getProgramType());
		employerLocationProgramEntity.setEmployerLocationProgramPKId(employerLocationProgramPKEntity);

		employerLocationProgramEntity.setAddressId(employerLocationProgram.getAddressId());
		employerLocationProgramEntity.setAddressType(employerLocationProgram.getAddressType());

		employerLocationProgramEntity.setRelatedEmployerId(employerLocationProgram.getRelatedEmployerId());
		employerLocationProgramEntity.setContactName(employerLocationProgram.getContactName());
		employerLocationProgramEntity.setPhone(employerLocationProgram.getPhone());

		employerLocationProgramEntity.setDetailsExist(employerLocationProgram.getDetailsExist());

		employerLocationProgramEntity.setFax(employerLocationProgram.getFax());
		employerLocationProgramEntity.setEmail(employerLocationProgram.getEmail());

		try {
			if (employerLocationProgram.getCreatedDate() != null) {
				employerLocationProgramEntity.setCreatedDate(format.parse(employerLocationProgram.getCreatedDate()));
			}
			if (employerLocationProgram.getLastUpdatedDate() != null) {
				employerLocationProgramEntity
						.setLastUpdatedDate(format.parse(employerLocationProgram.getLastUpdatedDate()));
			}
			if (employerLocationProgram.getCloseDate() != null) {
				employerLocationProgramEntity.setCloseDate(format.parse(employerLocationProgram.getCloseDate()));
			}

		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerLocationProgramEntityMapper => Unable to parse date: " + ex);
		}
		employerLocationProgramEntity.setUserId(employerLocationProgram.getUserId());
		employerLocationProgramEntity.setLastUpdatedBy(employerLocationProgram.getLastUpdatedBy());

		employerLocationProgramEntity.setAction(employerLocationProgram.getAction());
		return employerLocationProgramEntity;

	}

	public static EmployerLocationProgram employerLocationProgramMapper(
			EmployerLocationProgramEntity employerLocationProgramEntity) {
		EmployerLocationProgram employerLocationProgram = new EmployerLocationProgram();

		employerLocationProgram
				.setLocationId(employerLocationProgramEntity.getEmployerLocationProgramPKId().getLocationId());
		employerLocationProgram
				.setEmployerId(employerLocationProgramEntity.getEmployerLocationProgramPKId().getEmployerId());
		employerLocationProgram
				.setProgramType(employerLocationProgramEntity.getEmployerLocationProgramPKId().getProgramType());

		employerLocationProgram.setAddressId(employerLocationProgramEntity.getAddressId());
		employerLocationProgram.setAddressType(employerLocationProgramEntity.getAddressType());

		employerLocationProgram.setRelatedEmployerId(employerLocationProgramEntity.getRelatedEmployerId());
		employerLocationProgram.setContactName(employerLocationProgramEntity.getContactName());
		employerLocationProgram.setPhone(employerLocationProgramEntity.getPhone());

		employerLocationProgram.setDetailsExist(employerLocationProgramEntity.getDetailsExist());

		if (employerLocationProgramEntity.getCloseDate() != null) {
			employerLocationProgram.setCloseDate(format.format(employerLocationProgramEntity.getCloseDate()));
		}
		employerLocationProgram.setFax(employerLocationProgramEntity.getFax());
		employerLocationProgram.setEmail(employerLocationProgramEntity.getEmail());

		if (employerLocationProgramEntity.getCreatedDate() != null) {
			employerLocationProgram.setCreatedDate(format.format(employerLocationProgramEntity.getCreatedDate()));
		}
		employerLocationProgram.setUserId(employerLocationProgramEntity.getUserId());
		employerLocationProgram.setLastUpdatedBy(employerLocationProgramEntity.getLastUpdatedBy());
		if (employerLocationProgramEntity.getLastUpdatedDate() != null) {
			employerLocationProgram
					.setLastUpdatedDate(format.format(employerLocationProgramEntity.getLastUpdatedDate()));
		}

		employerLocationProgram.setAction(employerLocationProgramEntity.getAction());
		return employerLocationProgram;

	}

	public static List<EmployerLocationProgram> employerLocationProgramListMapper(
			List<EmployerLocationProgramEntity> employerLocationProgramEntityList) {
		List<EmployerLocationProgram> employerLocations = new ArrayList<EmployerLocationProgram>();
		for (EmployerLocationProgramEntity employerLocationProgramEntity : employerLocationProgramEntityList) {
			employerLocations.add(employerLocationProgramMapper(employerLocationProgramEntity));
		}
		return employerLocations;
	}

	public static EmployerLocationSICCode employerLocationSICCodeMapper(
			EmployerLocationSICCodeEntity employerLocationSICCodeEntity) {
		EmployerLocationSICCode employerLocationSICCode = new EmployerLocationSICCode();

		employerLocationSICCode.setLocationSICID(employerLocationSICCodeEntity.getLocationSICID());
		employerLocationSICCode.setEmployerId(employerLocationSICCodeEntity.getEmployerId());
		employerLocationSICCode.setLocationId(employerLocationSICCodeEntity.getLocationId());
		employerLocationSICCode.setCategoryId(employerLocationSICCodeEntity.getCategoryId());

		employerLocationSICCode.setRelatedEmployerId(employerLocationSICCodeEntity.getRelatedEmployerId());
		employerLocationSICCode.setSicCode(employerLocationSICCodeEntity.getSicCode());
		employerLocationSICCode.setEdiSICCode(employerLocationSICCodeEntity.getEdiSICCode());

		if (employerLocationSICCodeEntity.getCreatedDate() != null) {
			employerLocationSICCode.setCreatedDate(format.format(employerLocationSICCodeEntity.getCreatedDate()));
		}
		employerLocationSICCode.setUserId(employerLocationSICCodeEntity.getUserId());
		employerLocationSICCode.setLastUpdatedBy(employerLocationSICCodeEntity.getLastUpdatedBy());
		if (employerLocationSICCodeEntity.getLastUpdatedDate() != null) {
			employerLocationSICCode
					.setLastUpdatedDate(format.format(employerLocationSICCodeEntity.getLastUpdatedDate()));
		}

		employerLocationSICCode.setAction(employerLocationSICCodeEntity.getAction());
		return employerLocationSICCode;

	}

	public static EmployerLocationSICCodeEntity employerLocationSICCodeEntityMapper(
			EmployerLocationSICCode employerLocationSICCode) {
		EmployerLocationSICCodeEntity employerLocationSICCodeEntity = new EmployerLocationSICCodeEntity();

		employerLocationSICCodeEntity.setLocationSICID(employerLocationSICCode.getLocationSICID());
		employerLocationSICCodeEntity.setEmployerId(employerLocationSICCode.getEmployerId());
		employerLocationSICCodeEntity.setLocationId(employerLocationSICCode.getLocationId());
		employerLocationSICCodeEntity.setCategoryId(employerLocationSICCode.getCategoryId());

		employerLocationSICCodeEntity.setRelatedEmployerId(employerLocationSICCode.getRelatedEmployerId());
		employerLocationSICCodeEntity.setSicCode(employerLocationSICCode.getSicCode());
		employerLocationSICCodeEntity.setEdiSICCode(employerLocationSICCode.getEdiSICCode());

		employerLocationSICCodeEntity.setUserId(employerLocationSICCode.getUserId());
		employerLocationSICCodeEntity.setLastUpdatedBy(employerLocationSICCode.getLastUpdatedBy());
		try {
			if (employerLocationSICCode.getCreatedDate() != null) {
				employerLocationSICCodeEntity.setCreatedDate(format.parse(employerLocationSICCode.getCreatedDate()));
			}
			if (employerLocationSICCode.getLastUpdatedDate() != null) {
				employerLocationSICCodeEntity
						.setLastUpdatedDate(format.parse(employerLocationSICCode.getLastUpdatedDate()));
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerLocationSICCodeEntityMapper => Unable to parse date: " + ex);
		}

		employerLocationSICCodeEntity.setAction(employerLocationSICCode.getAction());
		return employerLocationSICCodeEntity;

	}

	public static List<EmployerLocationSICCode> employerLocationSICCodeListMapper(
			List<EmployerLocationSICCodeEntity> employerLocationSICCodeEntityList) {
		List<EmployerLocationSICCode> employerLocationSICCodes = new ArrayList<EmployerLocationSICCode>();
		for (EmployerLocationSICCodeEntity employerLocationSICCodeEntity : employerLocationSICCodeEntityList) {
			employerLocationSICCodes.add(employerLocationSICCodeMapper(employerLocationSICCodeEntity));
		}
		return employerLocationSICCodes;
	}

	public static EmployerOwnerMapping employerOwnerMappingMapper(
			EmployerOwnerMappingEntity employerOwnerMappingEntity) {
		EmployerOwnerMapping employerOwnerMapping = new EmployerOwnerMapping();

		employerOwnerMapping
				.setEmployerId(employerOwnerMappingEntity.getEmployerOwnerMappingPKEntity().getEmployerId());
		employerOwnerMapping.setOwnerId(employerOwnerMappingEntity.getEmployerOwnerMappingPKEntity().getOwnerId());

		employerOwnerMapping.setRelatedEmployerId(employerOwnerMappingEntity.getRelatedEmployerId());

		if (employerOwnerMappingEntity.getCreatedDate() != null) {
			employerOwnerMapping.setCreatedDate(format.format(employerOwnerMappingEntity.getCreatedDate()));
		}
		employerOwnerMapping.setUserId(employerOwnerMappingEntity.getUserId());
		employerOwnerMapping.setLastUpdatedBy(employerOwnerMappingEntity.getLastUpdatedBy());
		if (employerOwnerMappingEntity.getLastUpdatedDate() != null) {
			employerOwnerMapping.setLastUpdatedDate(format.format(employerOwnerMappingEntity.getLastUpdatedDate()));
		}

		employerOwnerMapping.setAction(employerOwnerMappingEntity.getAction());
		return employerOwnerMapping;

	}

	public static EmployerOwnerMappingEntity employerOwnerMappingEntityMapper(
			EmployerOwnerMapping employerOwnerMapping) {
		EmployerOwnerMappingEntity employerOwnerMappingEntity = new EmployerOwnerMappingEntity();

		EmployerOwnerMappingPKEntity employerOwnerMappingPKEntity = new EmployerOwnerMappingPKEntity();

		employerOwnerMappingPKEntity.setEmployerId(employerOwnerMapping.getEmployerId());
		employerOwnerMappingPKEntity.setOwnerId(employerOwnerMapping.getOwnerId());

		employerOwnerMappingEntity.setEmployerOwnerMappingPKEntity(employerOwnerMappingPKEntity);

		employerOwnerMappingEntity.setRelatedEmployerId(employerOwnerMapping.getRelatedEmployerId());

		try {
			if (employerOwnerMapping.getCreatedDate() != null) {
				employerOwnerMappingEntity.setCreatedDate(format.parse(employerOwnerMapping.getCreatedDate()));
			}
			if (employerOwnerMapping.getLastUpdatedDate() != null) {
				employerOwnerMappingEntity.setLastUpdatedDate(format.parse(employerOwnerMapping.getLastUpdatedDate()));
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::employerOwnerMappingEntityMapper => Unable to parse date: " + ex);
		}
		employerOwnerMappingEntity.setUserId(employerOwnerMapping.getUserId());
		employerOwnerMappingEntity.setLastUpdatedBy(employerOwnerMapping.getLastUpdatedBy());

		employerOwnerMappingEntity.setAction(employerOwnerMapping.getAction());
		return employerOwnerMappingEntity;

	}

	public static List<EmployerOwnerMapping> employerOwnerMappingListMapper(
			List<EmployerOwnerMappingEntity> employerOwnerMappingEntityList) {
		List<EmployerOwnerMapping> employerOwnerMappingList = new ArrayList<EmployerOwnerMapping>();
		for (EmployerOwnerMappingEntity employerOwnerMappingEntity : employerOwnerMappingEntityList) {
			employerOwnerMappingList.add(employerOwnerMappingMapper(employerOwnerMappingEntity));
		}
		return employerOwnerMappingList;
	}

/*
	public static SelfInsuredEmployerDEntity selfInsuredEmployerDEntityMapper(
			SelfInsuredEmployerD selfInsuredEmployerD) {
		SelfInsuredEmployerDEntity selfInsuredEmployerDEntity = new SelfInsuredEmployerDEntity();

		selfInsuredEmployerDEntity.setDtlTranId(selfInsuredEmployerD.getDtlTranId());
		selfInsuredEmployerDEntity.setHdrTranId(selfInsuredEmployerD.getHdrTranId());
		selfInsuredEmployerDEntity.setEmployerId(selfInsuredEmployerD.getEmployerId());
		selfInsuredEmployerDEntity.setLocationId(selfInsuredEmployerD.getLocationId());

		selfInsuredEmployerDEntity.setRelatedEmployerId(selfInsuredEmployerD.getRelatedEmployerId());

		selfInsuredEmployerDEntity.setUserId(selfInsuredEmployerD.getUserId());
		selfInsuredEmployerDEntity.setLastUpdatedBy(selfInsuredEmployerD.getLastUpdatedBy());
		try {
			if (selfInsuredEmployerD.getCreatedDate() != null) {
				selfInsuredEmployerDEntity.setCreatedDate(format.parse(selfInsuredEmployerD.getCreatedDate()));
			}
			if (selfInsuredEmployerD.getLastUpdatedDate() != null) {
				selfInsuredEmployerDEntity.setLastUpdatedDate(format.parse(selfInsuredEmployerD.getLastUpdatedDate()));
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::selfInsuredEmployerDEntityMapper => Unable to parse date: " + ex);
		}

		selfInsuredEmployerDEntity.setAction(selfInsuredEmployerD.getAction());
		return selfInsuredEmployerDEntity;

	}

*/	
	public static SelfInsuredEmployerDEntity selfInsuredEmployerDEntityMapper(SelfInsuredEmployerD selfInsuredEmployerD) {
		SelfInsuredEmployerDEntity selfInsuredEmployerDEntity = new SelfInsuredEmployerDEntity();

		selfInsuredEmployerDEntity.setDtlTranId(selfInsuredEmployerD.getDtlTranId());
		selfInsuredEmployerDEntity.setHdrTranId(selfInsuredEmployerD.getHdrTranId());
		selfInsuredEmployerDEntity.setEmployerId(selfInsuredEmployerD.getEmployerId());
		selfInsuredEmployerDEntity.setLocationId(selfInsuredEmployerD.getLocationId());
		selfInsuredEmployerDEntity.setReason(selfInsuredEmployerDEntity.getReason());
		selfInsuredEmployerDEntity.setRelatedEmployerId(selfInsuredEmployerD.getRelatedEmployerId());

		selfInsuredEmployerDEntity.setUserId(selfInsuredEmployerD.getUserId());
		selfInsuredEmployerDEntity.setLastUpdatedBy(selfInsuredEmployerD.getLastUpdatedBy());
		try {
			if (selfInsuredEmployerD.getCreatedDate() != null) {
				selfInsuredEmployerDEntity.setCreatedDate(selfInsuredEmployerD.getCreatedDate());
			}
			if (selfInsuredEmployerD.getLastUpdatedDate() != null) {
				selfInsuredEmployerDEntity.setLastUpdatedDate(selfInsuredEmployerD.getLastUpdatedDate());
			}
			if (selfInsuredEmployerD.getEffectiveDate() != null) {
				selfInsuredEmployerDEntity.setEffectiveDate(selfInsuredEmployerD.getEffectiveDate());
			}
			if (selfInsuredEmployerD.getReceiveDate() != null) {
				selfInsuredEmployerDEntity.setReceiveDate(selfInsuredEmployerD.getReceiveDate());
			}
			if (selfInsuredEmployerD.getCancelDate() != null) {
				selfInsuredEmployerDEntity.setCancelDate(selfInsuredEmployerD.getCancelDate());
			}
			if (selfInsuredEmployerD.getCancelReceiveDate() != null) {
				selfInsuredEmployerDEntity.setCancelReceiveDate(selfInsuredEmployerD.getCancelReceiveDate());
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::selfInsuredEmployerDEntityMapper => Unable to parse date: " + ex);
		}

		selfInsuredEmployerDEntity.setAction(selfInsuredEmployerD.getAction());
		return selfInsuredEmployerDEntity;

	}

/*	
	public static SelfInsuredEmployerD selfInsuredEmployerDMapper(
			SelfInsuredEmployerDEntity selfInsuredEmployerDEntity) {
		SelfInsuredEmployerD selfInsuredEmployerD = new SelfInsuredEmployerD();

		selfInsuredEmployerD.setDtlTranId(selfInsuredEmployerDEntity.getDtlTranId());
		selfInsuredEmployerD.setHdrTranId(selfInsuredEmployerDEntity.getHdrTranId());
		selfInsuredEmployerD.setEmployerId(selfInsuredEmployerDEntity.getEmployerId());
		selfInsuredEmployerD.setLocationId(selfInsuredEmployerDEntity.getLocationId());

		selfInsuredEmployerD.setRelatedEmployerId(selfInsuredEmployerDEntity.getRelatedEmployerId());

		selfInsuredEmployerD.setUserId(selfInsuredEmployerDEntity.getUserId());
		selfInsuredEmployerD.setLastUpdatedBy(selfInsuredEmployerDEntity.getLastUpdatedBy());
		if (selfInsuredEmployerDEntity.getCreatedDate() != null) {
			selfInsuredEmployerD.setCreatedDate(format.format(selfInsuredEmployerDEntity.getCreatedDate()));
		}
		if (selfInsuredEmployerDEntity.getLastUpdatedDate() != null) {
			selfInsuredEmployerD.setLastUpdatedDate(format.format(selfInsuredEmployerDEntity.getLastUpdatedDate()));
		}

		selfInsuredEmployerD.setAction(selfInsuredEmployerDEntity.getAction());
		return selfInsuredEmployerD;

	}
	*/
	
	public static SelfInsuredEmployerD selfInsuredEmployerDMapper(SelfInsuredEmployerDEntity selfInsuredEmployerDEntity) {
		SelfInsuredEmployerD selfInsuredEmployerD = new SelfInsuredEmployerD();

		selfInsuredEmployerD.setDtlTranId(selfInsuredEmployerDEntity.getDtlTranId());
		selfInsuredEmployerD.setHdrTranId(selfInsuredEmployerDEntity.getHdrTranId());
		selfInsuredEmployerD.setEmployerId(selfInsuredEmployerDEntity.getEmployerId());
		selfInsuredEmployerD.setLocationId(selfInsuredEmployerDEntity.getLocationId());

		selfInsuredEmployerD.setRelatedEmployerId(selfInsuredEmployerDEntity.getRelatedEmployerId());
		selfInsuredEmployerD.setReason(selfInsuredEmployerDEntity.getReason());
		if (selfInsuredEmployerD.getEffectiveDate() != null) {
			selfInsuredEmployerD.setEffectiveDate(selfInsuredEmployerDEntity.getEffectiveDate());
		}
		if (selfInsuredEmployerD.getReceiveDate() != null) {
			selfInsuredEmployerD.setReceiveDate(selfInsuredEmployerDEntity.getReceiveDate());
		}
		if (selfInsuredEmployerD.getCancelDate() != null) {
			selfInsuredEmployerD.setCancelDate(selfInsuredEmployerDEntity.getCancelDate());
		}
		if (selfInsuredEmployerD.getCancelReceiveDate() != null) {
			selfInsuredEmployerD.setCancelReceiveDate(selfInsuredEmployerDEntity.getCancelReceiveDate());
		}
		selfInsuredEmployerD.setUserId(selfInsuredEmployerDEntity.getUserId());
		selfInsuredEmployerD.setLastUpdatedBy(selfInsuredEmployerDEntity.getLastUpdatedBy());
		if (selfInsuredEmployerDEntity.getCreatedDate() != null) {
			selfInsuredEmployerD.setCreatedDate(selfInsuredEmployerDEntity.getCreatedDate());
		}
		if (selfInsuredEmployerDEntity.getLastUpdatedDate() != null) {
			selfInsuredEmployerD.setLastUpdatedDate(selfInsuredEmployerDEntity.getLastUpdatedDate());
		}

		selfInsuredEmployerD.setAction(selfInsuredEmployerDEntity.getAction());
		return selfInsuredEmployerD;

	}

	/*
	public static List<SelfInsuredEmployerD> selfInsuredEmployerDListMapper(
			List<SelfInsuredEmployerDEntity> selfInsuredEmployerDEntityList) {
		List<SelfInsuredEmployerD> selfInsuredEmployerDList = new ArrayList<SelfInsuredEmployerD>();
		for (SelfInsuredEmployerDEntity selfInsuredEmployerDEntity : selfInsuredEmployerDEntityList) {
			selfInsuredEmployerDList.add(selfInsuredEmployerDMapper(selfInsuredEmployerDEntity));
		}
		return selfInsuredEmployerDList;
	}*/
	
	public static List<SelfInsuredEmployerD> selfInsuredEmployerDListMapper(
			List<SelfInsuredEmployerDEntity> selfInsuredEmployerDEntityList) {
		List<SelfInsuredEmployerD> selfInsuredEmployerDList = new ArrayList<SelfInsuredEmployerD>();
		for (SelfInsuredEmployerDEntity selfInsuredEmployerDEntity : selfInsuredEmployerDEntityList) {
			selfInsuredEmployerDList.add(selfInsuredEmployerDMapper(selfInsuredEmployerDEntity));
		}
		return selfInsuredEmployerDList;
	}

	public static SelfInsuredEmployerH selfInsuredEmployerHMapper(
			SelfInsuredEmployerHEntity selfInsuredEmployerHEntity) {
		SelfInsuredEmployerH selfInsuredEmployerH = new SelfInsuredEmployerH();

		selfInsuredEmployerH.setHdrTranId(selfInsuredEmployerHEntity.getHdrTranId());
		selfInsuredEmployerH.setEmployerId(selfInsuredEmployerHEntity.getEmployerId());
		selfInsuredEmployerH.setReason(selfInsuredEmployerHEntity.getReason());
		selfInsuredEmployerH.setRelatedEmployerId(selfInsuredEmployerHEntity.getRelatedEmployerId());
		if (selfInsuredEmployerH.getEffectiveDate() != null) {
			selfInsuredEmployerH.setEffectiveDate(selfInsuredEmployerHEntity.getEffectiveDate());
		}
		if (selfInsuredEmployerH.getReceiveDate() != null) {
			selfInsuredEmployerH.setReceiveDate(selfInsuredEmployerHEntity.getReceiveDate());
		}
		if (selfInsuredEmployerH.getCancelDate() != null) {
			selfInsuredEmployerH.setCancelDate(selfInsuredEmployerHEntity.getCancelDate());
		}
		if (selfInsuredEmployerH.getCancelReceiveDate() != null) {
			selfInsuredEmployerH.setCancelReceiveDate(selfInsuredEmployerHEntity.getCancelReceiveDate());
		}
		
		selfInsuredEmployerH.setUserId(selfInsuredEmployerHEntity.getUserId());
		selfInsuredEmployerH.setLastUpdatedBy(selfInsuredEmployerHEntity.getLastUpdatedBy());
		if (selfInsuredEmployerHEntity.getCreatedDate() != null) {
			selfInsuredEmployerH.setCreatedDate(selfInsuredEmployerHEntity.getCreatedDate());
		}
		if (selfInsuredEmployerHEntity.getLastUpdatedDate() != null) {
			selfInsuredEmployerH.setLastUpdatedDate(selfInsuredEmployerHEntity.getLastUpdatedDate());
		}
		selfInsuredEmployerH.setParentEmployerId(selfInsuredEmployerHEntity.getParentEmployerId());

		selfInsuredEmployerH.setAction(selfInsuredEmployerHEntity.getAction());
		return selfInsuredEmployerH;

	}

	public static SelfInsuredEmployerHEntity selfInsuredEmployerHEntityMapper(
			SelfInsuredEmployerH selfInsuredEmployerH) {
		SelfInsuredEmployerHEntity selfInsuredEmployerHEntity = new SelfInsuredEmployerHEntity();

		selfInsuredEmployerHEntity.setHdrTranId(selfInsuredEmployerH.getHdrTranId());
		selfInsuredEmployerHEntity.setEmployerId(selfInsuredEmployerH.getEmployerId());
		selfInsuredEmployerHEntity.setReason(selfInsuredEmployerH.getReason());
		selfInsuredEmployerHEntity.setRelatedEmployerId(selfInsuredEmployerH.getRelatedEmployerId());		
		try {
			if (selfInsuredEmployerH.getCreatedDate() != null) {
				selfInsuredEmployerHEntity.setCreatedDate(selfInsuredEmployerH.getCreatedDate());
			}
			if (selfInsuredEmployerH.getLastUpdatedDate() != null) {
				selfInsuredEmployerHEntity.setLastUpdatedDate(selfInsuredEmployerH.getLastUpdatedDate());
			}
			if (selfInsuredEmployerH.getEffectiveDate() != null) {
				selfInsuredEmployerHEntity.setEffectiveDate(selfInsuredEmployerH.getEffectiveDate());
			}
			if (selfInsuredEmployerH.getReceiveDate() != null) {
				selfInsuredEmployerHEntity.setReceiveDate(selfInsuredEmployerH.getReceiveDate());
			}
			if (selfInsuredEmployerH.getCancelDate() != null) {
				selfInsuredEmployerHEntity.setCancelDate(selfInsuredEmployerH.getCancelDate());
			}
			if (selfInsuredEmployerH.getCancelReceiveDate() != null) {
				selfInsuredEmployerHEntity.setCancelReceiveDate(selfInsuredEmployerH.getCancelReceiveDate());
			}
			
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::selfInsuredEmployerHEntityMapper => Unable to parse date: " + ex);
		}

		selfInsuredEmployerHEntity.setUserId(selfInsuredEmployerH.getUserId());
		selfInsuredEmployerHEntity.setLastUpdatedBy(selfInsuredEmployerH.getLastUpdatedBy());

		selfInsuredEmployerHEntity.setParentEmployerId(selfInsuredEmployerH.getParentEmployerId());

		selfInsuredEmployerHEntity.setAction(selfInsuredEmployerH.getAction());
		return selfInsuredEmployerHEntity;

	}

	public static List<SelfInsuredEmployerH> selfInsuredEmployerHListMapper(
			List<SelfInsuredEmployerHEntity> selfInsuredEmployerHEntityList) {
		List<SelfInsuredEmployerH> selfInsuredEmployerHList = new ArrayList<SelfInsuredEmployerH>();
		for (SelfInsuredEmployerHEntity selfInsuredEmployerHEntity : selfInsuredEmployerHEntityList) {
			selfInsuredEmployerHList.add(selfInsuredEmployerHMapper(selfInsuredEmployerHEntity));
		}
		return selfInsuredEmployerHList;
	}

	public static ModuleMaster mapModuleMasterEntityToModuleMaster(ModuleMasterEntity moduleEntity) {
		ModuleMaster module = new ModuleMaster();
		module.setModuleId(moduleEntity.getModuleId());
		module.setModuleDescription(moduleEntity.getModuleDescription());
		return module;
	}

	public static List<ModuleMaster> mapListOfModuleMasters(List<ModuleMasterEntity> moduleEntityList) {
		List<ModuleMaster> modules = new ArrayList<ModuleMaster>();
		for (ModuleMasterEntity moduleEntity : moduleEntityList) {
			modules.add(mapModuleMasterEntityToModuleMaster(moduleEntity));
		}
		return modules;
	}

	public static FormMaster mapFormMasterEntityToFormMaster(FormMasterEntity formEntity) {
		FormMaster form = new FormMaster();
		form.setFormId(formEntity.getFormMasterPKEntity().getFormId());
		form.setModuleId(formEntity.getFormMasterPKEntity().getModuleId());
		form.setFormDescription(formEntity.getFormDescription());
		if (formEntity.getCloseDate() != null) {
			form.setCloseDate(formEntity.getCloseDate());
			form.setCloseDateDT(formEntity.getCloseDate());
		}
		form.setUserId(formEntity.getUserId());
		form.setLastUpdatedBy(formEntity.getLastUpdatedBy());
		if (formEntity.getCreatedDate() != null) {
			form.setCreatedDate(format.format(formEntity.getCreatedDate()));
		}
		if (formEntity.getLastUpdatedDate() != null) {
			form.setLastUpdatedDate(format.format(formEntity.getLastUpdatedDate()));
		}
		form.setAction(formEntity.getAction());
		return form;
	}

	public static FormMasterEntity mapFormMasterToFormMasterEntity(FormMaster form) {
		FormMasterEntity formEntity = new FormMasterEntity();
		FormMasterPKEntity formPKEntity = new FormMasterPKEntity();

		formPKEntity.setFormId(form.getFormId());
		formPKEntity.setModuleId(form.getModuleId());

		formEntity.setFormMasterPKEntity(formPKEntity);

		formEntity.setFormDescription(form.getFormDescription());

		formEntity.setUserId(form.getUserId());
		formEntity.setLastUpdatedBy(form.getLastUpdatedBy());
		try {
			if (form.getCloseDate() != null) {
				formEntity.setCloseDate(form.getCloseDate());
			}
			if (form.getCreatedDate() != null) {
				formEntity.setCreatedDate(format.parse(form.getCreatedDate()));
			}
			if (form.getLastUpdatedDate() != null) {
				formEntity.setLastUpdatedDate(format.parse(form.getLastUpdatedDate()));
			}
		} catch (Exception ex) {
			log.error("EmployerMasterMapper::mapFormMasterToFormMasterEntity => Unable to parse date: " + ex);
		}
		formEntity.setAction(form.getAction());
		return formEntity;
	}

	public static List<FormMaster> mapListOfFormMasters(List<FormMasterEntity> formEntityList) {
		List<FormMaster> forms = new ArrayList<FormMaster>();
		for (FormMasterEntity formEntity : formEntityList) {
			forms.add(mapFormMasterEntityToFormMaster(formEntity));
		}
		return forms;
	}

	public static StatusDescriptionMaster statusDescriptionMasterMapper(
			StatusDescriptionMasterEntity statusDescriptionMasterEntity) {
		StatusDescriptionMaster statusDescriptionMaster = new StatusDescriptionMaster();
		statusDescriptionMaster.setStatusId(statusDescriptionMasterEntity.getStatusId());
		statusDescriptionMaster.setTableName(statusDescriptionMasterEntity.getTableName());
		statusDescriptionMaster.setColumnName(statusDescriptionMasterEntity.getColumnName());
		statusDescriptionMaster.setStatusDescription(statusDescriptionMasterEntity.getStatusDescription());
		statusDescriptionMaster.setValue(statusDescriptionMasterEntity.getValue());
		statusDescriptionMaster.setValueCharacter(statusDescriptionMasterEntity.getValueCharacter());
		return statusDescriptionMaster;
	}

	public static List<StatusDescriptionMaster> statusDescriptionMasterListMapper(
			List<StatusDescriptionMasterEntity> statusDescriptionMasterEntityList) {
		List<StatusDescriptionMaster> statusDescriptionMasterList = new ArrayList<StatusDescriptionMaster>();
		for (StatusDescriptionMasterEntity formEntity : statusDescriptionMasterEntityList) {
			statusDescriptionMasterList.add(statusDescriptionMasterMapper(formEntity));
		}
		return statusDescriptionMasterList;
	}
	
	
}
