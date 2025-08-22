package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;

import com.tn.gov.entity.ModuleEntity;
import com.tn.gov.model.Module;

public class ModuleMapper {
    public static Module mapEntityToModule(ModuleEntity moduleEntity){
    	Module module=new Module();
    	module.setModuleId(moduleEntity.getModuleId());
    	module.setModuleName(moduleEntity.getModuleName());
    	module.setLink(moduleEntity.getLink());
    	return module;
    }
    
    public static List<Module> mapListOfModules(List<ModuleEntity> moduleEntityList){
    	List<Module> modules=new ArrayList<Module>();
    	for(ModuleEntity moduleEntity : moduleEntityList){
    		modules.add(mapEntityToModule(moduleEntity));
    	}
    	return modules;
    }

}
