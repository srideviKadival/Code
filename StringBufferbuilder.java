package stringFunctions;

public class StringBufferbuilder 
{

	public static void main(String[] args)
	{
      String a="Manual";
      String b=a.concat(" Testing");
      System.out.println(a);  //Strings are immutable
      System.out.println(b);  //Strings cannot change but give birth to new String
      
      StringBuffer s1=new StringBuffer("Automation");
      s1.append(" Testing"); //String buffer is mutable. When you perform any string function., the String gets changed
      System.out.println(s1);
      
      StringBuilder s2=new StringBuilder("API");
      s2.append(" Testing");
      System.out.println(s2);  //String builder is mutable. When you perform any string function., the String gets changed
	}

}
