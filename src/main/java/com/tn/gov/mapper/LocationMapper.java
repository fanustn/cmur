package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;

import com.tn.gov.entity.LocationEntity;
import com.tn.gov.model.Location;

public class LocationMapper {
	public static Location locationMapper(LocationEntity locationEntity){
		Location location=new Location();
		if(locationEntity==null){
			return location;
		}
		location.setLocationId(locationEntity.getLocationId());
		location.setAddress(locationEntity.getAddress());
		location.setCity(locationEntity.getCity());
		location.setCounty(locationEntity.getCounty());
		location.setState(locationEntity.getState());
		location.setZip(locationEntity.getZip());
		location.setPhoneNo(locationEntity.getPhoneNo());
		location.setFaxNo(locationEntity.getFaxNo());
		location.setCreateBy(locationEntity.getCreateBy());
		location.setCreateDate(locationEntity.getCreateDate());
		location.setLastUpdateBy(locationEntity.getLastUpdateBy());
		location.setLastUpdateDate(locationEntity.getLastUpdateDate());
		return location;
	}
    
    public static LocationEntity locationEntityMapper(Location location){
    	LocationEntity locationEntity=new LocationEntity();
    	if(location==null){
			return locationEntity;
		}
    	locationEntity.setLocationId(location.getLocationId());
    	locationEntity.setAddress(location.getAddress());
    	locationEntity.setCity(location.getCity());
    	locationEntity.setCounty(location.getCounty());
    	locationEntity.setState(location.getState());
    	locationEntity.setZip(location.getZip());
    	locationEntity.setPhoneNo(location.getPhoneNo());
    	locationEntity.setFaxNo(location.getFaxNo());
    	locationEntity.setCreateBy(location.getCreateBy());
    	locationEntity.setCreateDate(location.getCreateDate());
    	locationEntity.setLastUpdateBy(location.getLastUpdateBy());
    	locationEntity.setLastUpdateDate(location.getLastUpdateDate());
    	return locationEntity;
    }
    
    public static List<Location> locationListMapper(List<LocationEntity> locationEntityList){
    	List<Location> locations=new ArrayList<Location>();
    	for(LocationEntity locationEntity : locationEntityList){    		
    		locations.add(locationMapper(locationEntity));
    	}
    	return locations;
    }
}
