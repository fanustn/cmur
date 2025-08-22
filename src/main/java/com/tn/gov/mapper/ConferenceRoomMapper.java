package com.tn.gov.mapper;

import java.util.ArrayList;
import java.util.List;

import com.tn.gov.entity.ConferenceRoomEntity;
import com.tn.gov.model.ConferenceRoom;

public class ConferenceRoomMapper {
	public static ConferenceRoom conferenceRoomMapper(ConferenceRoomEntity conferenceRoomEntity){
		ConferenceRoom conferenceRoom=new ConferenceRoom();
		if(conferenceRoomEntity==null){
			return conferenceRoom;
		}
		conferenceRoom.setConferenceRoomId(conferenceRoomEntity.getConferenceRoomId());
		conferenceRoom.setLocationId(conferenceRoomEntity.getLocationId());
		conferenceRoom.setConferenceRoomDescription(conferenceRoomEntity.getConferenceRoomDescription());
		conferenceRoom.setCreateBy(conferenceRoomEntity.getCreateBy());
		conferenceRoom.setCreateDate(conferenceRoomEntity.getCreateDate());
		conferenceRoom.setLastUpdateBy(conferenceRoomEntity.getLastUpdateBy());
		conferenceRoom.setLastUpdateDate(conferenceRoomEntity.getLastUpdateDate());
		conferenceRoom.setEmail(conferenceRoomEntity.getEmail());
		return conferenceRoom;
	}
    
    public static ConferenceRoomEntity conferenceRoomEntityMapper(ConferenceRoom conferenceRoom){
    	ConferenceRoomEntity conferenceRoomEntity=new ConferenceRoomEntity();
    	if(conferenceRoom==null){
			return conferenceRoomEntity;
		}
    	conferenceRoomEntity.setConferenceRoomId(conferenceRoom.getConferenceRoomId());
    	conferenceRoomEntity.setLocationId(conferenceRoom.getLocationId());
    	conferenceRoomEntity.setConferenceRoomDescription(conferenceRoom.getConferenceRoomDescription());
    	conferenceRoomEntity.setCreateBy(conferenceRoom.getCreateBy());
    	conferenceRoomEntity.setCreateDate(conferenceRoom.getCreateDate());
    	conferenceRoomEntity.setLastUpdateBy(conferenceRoom.getLastUpdateBy());
    	conferenceRoomEntity.setLastUpdateDate(conferenceRoom.getLastUpdateDate());
    	conferenceRoomEntity.setEmail(conferenceRoom.getEmail());

    	return conferenceRoomEntity;
    }
    
    public static List<ConferenceRoom> conferenceRoomListMapper(List<ConferenceRoomEntity> conferenceRoomEntityList){
    	List<ConferenceRoom> conferenceRooms=new ArrayList<ConferenceRoom>();
    	for(ConferenceRoomEntity conferenceRoomEntity : conferenceRoomEntityList){    		
    		conferenceRooms.add(conferenceRoomMapper(conferenceRoomEntity));
    	}
    	return conferenceRooms;
    }
}
