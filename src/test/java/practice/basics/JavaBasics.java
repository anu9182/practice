package practice.basics;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class JavaBasics {
public static void main(String[] args) {
	//it is a java class
	Date dateobj = new Date();
	//it is java class here we are choosing format of date 
	SimpleDateFormat sim =new SimpleDateFormat("yyyy-MM-dd");
	//it is format method
	String actDate=sim.format(dateobj);
	System.out.println(actDate);
	//it is class
	Calendar cal = sim.getCalendar();
	cal.add(Calendar.DAY_OF_MONTH,30);
	String dateRequries=sim.format(cal.getTime());
	System.out.println(dateRequries);
	
}
	


}
