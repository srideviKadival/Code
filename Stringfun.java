package stringFunctions;

import java.util.Arrays;

public class Stringfun
{
	public static void main(String[] args) 
	{
      String a="Sridevi Kadival Joshi";
      String[] output=a.split(" ");
      String[] output1=a.split(" ",2);
      System.out.println(Arrays.toString(output));
      System.out.println(Arrays.toString(output1));
      String b="College ";
      String b1=b.repeat(5);
      System.out.println(b1); 
      System.out.println(b.isEmpty());  //checks length
      String c="    ";
      System.out.println(c.isBlank());  //checks length and blanks,returns true if blank/space is present
      System.out.println(c.isEmpty());
      System.out.println(a.startsWith("Kadival"));
      System.out.println(a.endsWith("Joshi"));
       int d=a.indexOf('i');
       System.out.println(d);
       int e=a.lastIndexOf('i');
       System.out.println(e);
	}

}
