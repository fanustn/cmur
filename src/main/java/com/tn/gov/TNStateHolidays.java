package com.tn.gov;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TNStateHolidays {

	private Map<String, Holidays> holidayListMap = new HashMap<String, Holidays>();
	
	private List<Holidays>  holidayList = new ArrayList<Holidays>();

	public List<Holidays> getHolidayList( int nyear){
		
		if(nyear >0 && nyear >1900){
		
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");	
		
		holidayList.add(new Holidays("NewYearDay",sdf.format(HolidayDetails.newYearsDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("NewYearEveDay",sdf.format(HolidayDetails.newYearEveDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("MLKDay",sdf.format(HolidayDetails.martinLutherKingObserved(nyear).getTime())));
		holidayList.add(new Holidays("PresidentsDay",sdf.format(HolidayDetails.presidentsDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("GoodFriday",sdf.format(HolidayDetails.goodFridayObserved(nyear).getTime())));
		holidayList.add(new Holidays("MemorialDay",sdf.format(HolidayDetails.memorialDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("IndependenceDay",sdf.format(HolidayDetails.independenceDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("LaborDay",sdf.format( HolidayDetails.laborDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("VeteransDay",sdf.format( HolidayDetails.veteransDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("ThanksGivingDay",sdf.format(HolidayDetails.thanksgivingDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("DayAfterThanksGiving",sdf.format(HolidayDetails.columbusDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("ChristmasDay",sdf.format(HolidayDetails.christmasDayObserved(nyear).getTime())));
		holidayList.add(new Holidays("ChristmasEveDay",sdf.format(HolidayDetails.christmasEveDayObserved(nyear).getTime())));
		
	}
		return holidayList;	
	}
	
	public Map<String, Holidays> getHolidayListMap(int nyear){
		
		if(nyear >0 && nyear >1900){		
		
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		
		holidayListMap.put("NewYearDay", new Holidays("NewYearDay",sdf.format(HolidayDetails.newYearsDayObserved(nyear).getTime())));
		holidayListMap.put("NewYearEveDay", new Holidays("NewYearEveDay",sdf.format(HolidayDetails.newYearEveDayObserved(nyear).getTime())));
		holidayListMap.put("MLKDay",new Holidays("MLKDay",sdf.format(HolidayDetails.martinLutherKingObserved(nyear).getTime())));
		holidayListMap.put("PresidentsDay",new Holidays("PresidentsDay",sdf.format(HolidayDetails.presidentsDayObserved(nyear).getTime())));
		holidayListMap.put("GoodFriday", new Holidays("GoodFriday",sdf.format(HolidayDetails.goodFridayObserved(nyear).getTime())));
		holidayListMap.put("MemorialDay", new Holidays("MemorialDay",sdf.format(HolidayDetails.memorialDayObserved(nyear).getTime())));
		holidayListMap.put("IndependenceDay", new Holidays("IndependenceDay",sdf.format(HolidayDetails.independenceDayObserved(nyear).getTime())));
		holidayListMap.put("LaborDay", new Holidays("LaborDay",sdf.format( HolidayDetails.laborDayObserved(nyear).getTime())));
		holidayListMap.put("VeteransDay", new Holidays("VeteransDay",sdf.format( HolidayDetails.veteransDayObserved(nyear).getTime())));
		holidayListMap.put("ThanksGivingDay", new Holidays("ThanksGivingDay",sdf.format(HolidayDetails.thanksgivingDayObserved(nyear).getTime())));
		holidayListMap.put("DayAfterThanksGiving", new Holidays("DayAfterThanksGiving",sdf.format(HolidayDetails.columbusDayObserved(nyear).getTime())));
		holidayListMap.put("ChristmasDay",new Holidays("ChristmasDay",sdf.format(HolidayDetails.christmasDayObserved(nyear).getTime())));
		holidayListMap.put("ChristmasEveDay", new Holidays("ChristmasEveDay",sdf.format(HolidayDetails.christmasEveDayObserved(nyear).getTime())));
	
		}
		return holidayListMap;
		
	}
	
	
	
	
	
	
	
	


	
}
