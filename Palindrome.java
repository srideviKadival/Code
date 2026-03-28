package stringFunctions;
import java.util.Scanner;
public class Palindrome
{

	public static void main(String[] args)
	{
		Scanner S1=new Scanner(System.in);
        System.out.println("Enter the String");
        String Input=S1.next();
        String Reverse="";
        
        for(int i=Input.length()-1;i>=0;i--)
        {
        	char C1=Input.charAt(i);
        	Reverse=Reverse+C1;
        }
      System.out.println("This is your input --> "+Input);
      System.out.println("This is your output --> "+Reverse);
	   
      if(Input.equals(Reverse))
      {
          System.out.println("String is Palindrome");
      }
      else
      {
         System.out.println("String is Not Palindrome");
      }
      S1.close();
	}
}
