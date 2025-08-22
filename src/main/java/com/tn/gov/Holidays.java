package com.tn.gov;

public class Holidays {
	
	private String holidayName;
	private String holidayDte;
	// Test from Stephen
	// Test from Saundra
	
	public Holidays( String hName, String hDate) {
		
		holidayName=hName;
		holidayDte=hDate;
		
	}
	
	public String getHolidayName() {
		return holidayName;
	}
	public void setHolidayName(String holidayName) {
		this.holidayName = holidayName;
	}
	public String getHolidayDte() {
		return holidayDte;
	}
	public void setHolidayDte(String holidayDte) {
		this.holidayDte = holidayDte;
	}

}
