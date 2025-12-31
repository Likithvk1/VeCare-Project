package com.crm.VeCare.testscript;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Calender {
	public static void main(String[] args) {
		Calendar cal= Calendar.getInstance();
		Date d = cal.getTime();
		System.out.println(d);
		SimpleDateFormat sdf=new SimpleDateFormat("dd mm yyyy HH MM SS");
		String data = sdf.format(d);
		System.out.println(data);
	}

}
