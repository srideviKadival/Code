package stringFunctions;
import java.util.Date;
public class DateTimeFunction 
{
	public static void main(String[] args) 
	{
      Date d1=new Date();  
      System.out.println(d1.getTime());
      
      Date d2=new Date(d1.getTime());
      System.out.println(d2);       //Current Time
      String format1=d2.toString();
      String date=format1.substring(8, 10);
      System.out.println(date);
      String month=format1.substring(4,7);
      System.out.println(month);
      String year=format1.substring(format1.length()-4);
      System.out.println(year);
      String hour=format1.substring(11,13);
      System.out.println(hour);
      String minute=format1.substring(14,16);
      System.out.println(minute);
      String second=format1.substring(17,19);
      System.out.println(second);

      String format2=date.concat(" ").concat(month).concat(" ").concat(year).concat(" ").concat(hour).concat(":").concat(minute).concat(":").concat(second);
      System.out.println(format2);   //Current time after converting to String
     
      Date d3=new Date(d1.getTime()+(1000*60*60*1*24*1));   //Future Time 1 day
      Date d4=new Date(d1.getTime()+(1000*60*60*1*24*30l)); //Future Time after 30 days
      System.out.println(d3);
      System.out.println(d4);
      Date d5=new Date(d1.getTime()-(1000*60*60*1*24*1));   //Past Time 1 day
      System.out.println(d5);
	}
}
