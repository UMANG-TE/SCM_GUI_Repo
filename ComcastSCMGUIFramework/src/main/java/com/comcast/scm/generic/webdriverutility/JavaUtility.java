package com.comcast.scm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int randomNumber()
	{
		int min = 1000; // Inclusive lower bound
        int max = 9999;
		
		Random random = new Random();
		System.out.println(random);
		int randomNumber = random.nextInt(max - min + 1) + min;
		System.out.println(randomNumber);
		return randomNumber;
	}
	
	public String getSystemDateYYYYMMDD()
	{
		Date dateObj = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String date = sdf.format(dateObj);
		return date;
	}
	
	public String getRequiredDateYYYYMMDD(int days)
	{
		Date dateObj = new Date();
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		sdf1.format(dateObj);
		Calendar cal = sdf1.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String reqDate = sdf1.format(cal.getTime());
		return reqDate;
	}

}