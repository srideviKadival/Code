package stringFunctions;

import java.util.Arrays;

public class ToCharToString 
{
	public static void main(String[] args) 
	{
     String a="cloud";
     char[] c=a.toCharArray();
     for(int i=0;i<5;i++)
     {
     System.out.println(c[i]);
     }
     System.out.println(Arrays.toString(c));
	}

}
