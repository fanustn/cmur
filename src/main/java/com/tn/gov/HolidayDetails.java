package com.tn.gov;

import java.util.Calendar;

public class HolidayDetails {

	
	public static Calendar independenceDayObserved(int nYear) {
		int nX;
		int nMonth = 6;// July

		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 4);

		nX = cal.get(Calendar.DAY_OF_WEEK);
		// System.out.println("nx"+nX);
		switch (nX) {
		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 5);
			return cal;
		}
		case 2: // Monday
		case 3: // Tuesday
		case 4: // Wednesday
		case 5: // Thursday
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 4);
			return cal;
		}
		case 7:// Saturday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 3);
			return cal;
		}

		}
		return cal;

	}

	public static Calendar christmasDayObserved(int nYear) {

		int nX;
		int nMonth = 11;

		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 25);
		nX = cal.get(Calendar.DAY_OF_WEEK);

		switch (nX) {
		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 26);
			return cal;
		}
		case 2: // Monday
		case 3: // Tuesday
		case 4: // Wednesday
		case 5: // Thrusday
		case 6: // Friday

		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 25);
			return cal;
		}
		case 7: {
			// Saturday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 27);
			return cal;
		}
		}
		return cal;
	}

	public static Calendar christmasEveDayObserved(int nYear) {
		int nX;
		int nMonth = 11;

		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 24);
		nX = cal.get(Calendar.DAY_OF_WEEK);

		switch (nX) {
		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 26);
			return cal;
		}
		case 2: // Monday
		case 3: // Tuesday
		case 4: // Wednesday
		case 5: // Thrusday
		case 6: // Friday

		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 24);
			return cal;
		}

		case 7: {
			// Saturday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 23);
			return cal;
		}
		}
		return cal;
	}

	public static Calendar laborDayObserved(int nYear) {
		// The first Monday in September
		int nX;
		int nMonth = 8; // September
		java.util.Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 1);

		nX = cal.get(Calendar.DAY_OF_WEEK);

		switch (nX) {
		case 1: // Sunday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 2);
			return cal;
		}
		case 2: // Monday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 1);
			return cal;
		}
		case 3: // Tuesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 7);
			return cal;
		}
		case 4: // Wednesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 6);
			return cal;
		}
		case 5: // Thrusday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 5);
			return cal;
		}
		case 6: // Friday
		{
			cal = java.util.Calendar.getInstance();
			cal.set(nYear, nMonth, 4);
			return cal;
		}
		case 7: // Saturday
		{
			cal = java.util.Calendar.getInstance();
			cal.set(nYear, nMonth, 3);
			return cal;
		}
		}
		return cal;
	}

	public static Calendar martinLutherKingObserved(int nYear) {
		// Third Monday in January
		int nX;
		int nMonth = 0; // January
		java.util.Calendar cal;

		cal = java.util.Calendar.getInstance();
		cal.set(nYear, nMonth, 1);
		nX = cal.get(Calendar.DAY_OF_WEEK);

		switch (nX) {
		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 16);
			return cal;
		}
		case 2: {// Monday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 15);
			return cal;
		}
		case 3: // Tuesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 21);
			return cal;
		}
		case 4: // Wednesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 20);
			return cal;
		}
		case 5: // Thrusday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 19);
			return cal;
		}
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 18);
			return cal;
		}
		case 7: // Saturday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 17);
			return cal;
		}

		}
		return cal;
	}

	public static Calendar memorialDayObserved(int nYear) {
		// Last Monday in May
		int nX;
		int nMonth = 4; // May
		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 31);

		nX = cal.get(Calendar.DAY_OF_WEEK);

		switch (nX) {
		case 1: // Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 25);
			return cal;
		case 2: // Monday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 31);
			return cal;
		case 3: // Tuesday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 30);
			return cal;
		case 4: // Wednesday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 29);
			return cal;
		case 5: // Thrusday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 28);
			return cal;
		case 6: // Friday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 27);
			return cal;
		case 7: // Saturday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 26);
			return cal;

		}
		return cal;
	}

	public static Calendar presidentsDayObserved(int nYear) {
		// Third Monday in February
		int nX;
		int nMonth = 1; // February

		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 1);

		nX = cal.get(Calendar.DAY_OF_WEEK);

		switch (nX) {
		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 16);
			return cal;
		}
		case 2: {// Monday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 15);
			return cal;
		}
		case 3: // Tuesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 21);
			return cal;
		}
		case 4: // Wednesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 20);
			return cal;
		}
		case 5: // Thrusday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 19);
			return cal;
		}
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 18);
			return cal;
		}
		case 7: // Saturday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 17);
			return cal;
		}
		}
		return cal;
	}

	public static Calendar thanksgivingDayObserved(int nYear) {
		// Fourth thursday in November
		int nX;
		int nMonth = 10; // November
		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 1);

		nX = cal.get(Calendar.DAY_OF_WEEK);
		switch (nX) {

		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 26);
			return cal;
		}
		case 2: {// Monday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 25);
			return cal;
		}
		case 3: // Tuesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 24);
			return cal;
		}
		case 4: // Wednesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 23);
			return cal;
		}
		case 5: // Thrusday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 22);
			return cal;
		}
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 28);
			return cal;
		}
		case 7: // Saturday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 27);
			return cal;
		}
		}
		return cal;
	}

	public static Calendar columbusDayObserved(int nYear) {
		// next day after thanksGviing which is Fourth thursday in November
		int nX;
		int nMonth = 10; // November
		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 1);

		nX = cal.get(Calendar.DAY_OF_WEEK);
		switch (nX) {

		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 27);
			return cal;
		}
		case 2: {// Monday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 26);
			return cal;
		}
		case 3: // Tuesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 25);
			return cal;
		}
		case 4: // Wednesday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 24);
			return cal;
		}
		case 5: // Thrusday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 23);
			return cal;
		}
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 29);
			return cal;
		}
		case 7: // Saturday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 28);
			return cal;
		}
		}
		return cal;
	}

	public static Calendar goodFridayObserved(int nYear) {
		// Get Easter Sunday and subtract two days
		int nEasterMonth = 0;
		int nEasterDay = 0;
		int nGoodFridayMonth = 0;
		int nGoodFridayDay = 0;
		java.util.Calendar cEasterSunday;

		cEasterSunday = EasterSunday(nYear);
		nEasterMonth = cEasterSunday.get(Calendar.MONTH);
		nEasterDay = cEasterSunday.get(Calendar.DAY_OF_MONTH);
		if (nEasterDay <= 3 && nEasterMonth == 3) { // Check if <= April 3rd

			switch (nEasterDay) {
			case 4:
				nGoodFridayMonth = nEasterMonth - 1;
				nGoodFridayDay = nEasterDay - 2;
				break;
			case 3:
				nGoodFridayMonth = nEasterMonth - 1;
				nGoodFridayDay = 31;
				break;
			case 2:
				nGoodFridayMonth = nEasterMonth - 1;
				nGoodFridayDay = 31;
				break;
			case 1:
				nGoodFridayMonth = nEasterMonth;
				nGoodFridayDay = nEasterDay - 2;
			}
		} else {
			nGoodFridayMonth = nEasterMonth;
			nGoodFridayDay = nEasterDay - 2;
		}

		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nGoodFridayMonth, nGoodFridayDay);
		return cal;
	}

	public static Calendar EasterSunday(int nYear) {
		/*
		 * Calculate Easter Sunday
		 * 
		 * Written by Gregory N. Mirsky
		 * 
		 * Source: 2nd Edition by Peter Duffett-Smith. It was originally from
		 * Butcher's Ecclesiastical Calendar, published in 1876. This algorithm
		 * has also been published in the 1922 book General Astronomy by Spencer
		 * Jones; in The Journal of the British Astronomical Association
		 * (Vol.88, page 91, December 1977); and in Astronomical Algorithms
		 * (1991) by Jean Meeus.
		 * 
		 * This algorithm holds for any year in the Gregorian Calendar, which
		 * (of course) means years including and after 1583.
		 * 
		 * a=year%19 b=year/100 c=year%100 d=b/4 e=b%4 f=(b+8)/25 g=(b-f+1)/3
		 * h=(19*a+b-d-g+15)%30 i=c/4 k=c%4 l=(32+2*e+2*i-h-k)%7
		 * m=(a+11*h+22*l)/451 Easter Month =(h+l-7*m+114)/31 [3=March, 4=April]
		 * p=(h+l-7*m+114)%31 Easter Date=p+1 (date in Easter Month)
		 * 
		 * Note: Integer truncation is already factored into the calculations.
		 * Using higher percision variables will cause inaccurate calculations.
		 */

		int nA = 0;
		int nB = 0;
		int nC = 0;
		int nD = 0;
		int nE = 0;
		int nF = 0;
		int nG = 0;
		int nH = 0;
		int nI = 0;
		int nK = 0;
		int nL = 0;
		int nM = 0;
		int nP = 0;
		int nEasterMonth = 0;
		int nEasterDay = 0;

		// Calculate Easter
		if (nYear < 1900) {
			// if year is in java format put it into standard
			// format for the calculation
			nYear += 1900;
		}
		nA = nYear % 19;
		nB = nYear / 100;
		nC = nYear % 100;
		nD = nB / 4;
		nE = nB % 4;
		nF = (nB + 8) / 25;
		nG = (nB - nF + 1) / 3;
		nH = (19 * nA + nB - nD - nG + 15) % 30;
		nI = nC / 4;
		nK = nC % 4;
		nL = (32 + 2 * nE + 2 * nI - nH - nK) % 7;
		nM = (nA + 11 * nH + 22 * nL) / 451;

		// [3=March, 4=April]
		nEasterMonth = (nH + nL - 7 * nM + 114) / 31;
		--nEasterMonth;
		nP = (nH + nL - 7 * nM + 114) % 31;

		// Date in Easter Month.
		nEasterDay = nP + 1;

		// Uncorrect for our earlier correction.
		nYear -= 1900;

		// Populate the date object...
		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nEasterMonth, nEasterDay);
		return cal;
	}

	public static Calendar newYearsDayObserved(int nYear) {
		int nX;
		int nMonth = 0; // January
		int nMonthDecember = 11; // December

		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 1);

		nX = cal.get(Calendar.DAY_OF_WEEK);

		/*
		 * if (nYear > 1900) nYear -= 1900;
		 */
		switch (nX) {
		case 1: // Sunday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 2);
			return cal;
		}
		case 2: // Monday
		case 3: // Tuesday
		case 4: // Wednesday
		case 5: // Thrusday
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 1);
			return cal;
		}
		case 7:
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 3);
			return cal;
		}
		return cal;
	}

	public static Calendar newYearEveDayObserved(int nYear) {
		int nX;
		int nMonth = 0; // January
		int nMonthDecember = 11; // December
		int nyearPrev = nYear - 1;

		Calendar cal = Calendar.getInstance();
		cal.set(nyearPrev, nMonthDecember, 31);

		nX = cal.get(Calendar.DAY_OF_WEEK);

		/*
		 * if (nYear > 1900) nYear -= 1900;
		 */

		switch (nX) {
		case 1: // Sunday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 2);
			return cal;
		}
		case 2: // Monday
		case 3: // Tuesday
		case 4: // Wednesday
		case 5: // Thrusday
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nyearPrev, nMonthDecember, 31);
			return cal;
		}
		case 7:
			// Saturday, then observe on friday of previous year
			cal = Calendar.getInstance();
			cal.set(nyearPrev, nMonthDecember, 30);
			return cal;
		}
		return cal;
	}
	
	
	public static Calendar veteransDayObserved(int nYear) {
		int nX;
		int nMonth = 10;// November

		Calendar cal = Calendar.getInstance();
		cal.set(nYear, nMonth, 11);

		nX = cal.get(Calendar.DAY_OF_WEEK);
		// System.out.println("nx"+nX);
		switch (nX) {
		case 1: {// Sunday
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 12);
			return cal;
		}
		case 2: // Monday
		case 3: // Tuesday
		case 4: // Wednesday
		case 5: // Thursday
		case 6: // Friday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 11);
			return cal;
		}
		case 7:// Saturday
		{
			cal = Calendar.getInstance();
			cal.set(nYear, nMonth, 10);
			return cal;
		}

		}
		return cal;

	}

}
