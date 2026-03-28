package stringFunctions;

public class ReverseString 
{
	public static void main(String[] args) 
	{
      String Input="silent";
      String Reverse="";
      
      for(int i=Input.length()-1;i>=0;i--)
      {
    	  char c1=Input.charAt(i);
    	  Reverse=Reverse+c1;
      }
      System.out.println(Reverse);
	}

}
