package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name="ConferenceRoomEntity")
@Table(name="TNC_MAIN_CNFR_MSTR")
public class ConferenceRoomEntity extends AbstractDateEntity implements Serializable {	
	private static final long serialVersionUID = 2475730166378971292L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="CNFR_MSTR_SEQ")
	@SequenceGenerator(name="CNFR_MSTR_SEQ", sequenceName="CNFR_MSTR_SEQ", allocationSize=1)
	@Column(name = "CNFR_ROOM_ID")
    private Long conferenceRoomId;
	
	@Column(name = "LOC_ID")
    private Long locationId;

	@Column(name = "CNFR_ROOM_DESC", length = 100)
	private String conferenceRoomDescription;

	@Column(name = "EMAIL")
	private String email;


	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public Long getConferenceRoomId() {
		return conferenceRoomId;
	}
	public void setConferenceRoomId(Long conferenceRoomId) {
		this.conferenceRoomId = conferenceRoomId;
	}
	public String getConferenceRoomDescription() {
		return conferenceRoomDescription;
	}
	public void setConferenceRoomDescription(String conferenceRoomDescription) {
		this.conferenceRoomDescription = conferenceRoomDescription;
	}
	@Override
	public String toString() {
		return "ConferenceRoomEntity [conferenceRoomId=" + conferenceRoomId + ", locationId=" + locationId
				+ ", conferenceRoomDescription=" + conferenceRoomDescription + ", email=" + email + "]";
	}
}