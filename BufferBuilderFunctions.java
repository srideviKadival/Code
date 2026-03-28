package stringFunctions;

public class BufferBuilderFunctions 
{
	public static void main(String[] args) 
	{
      StringBuffer s1=new StringBuffer("Manual");
      s1.append(" Testing");
      System.out.println(s1);
      s1.insert(7, "API ");
      System.out.println(s1);
      s1.replace(0, 6, "Learn");
      System.out.println(s1);
      s1.delete(0, 6);
      System.out.println(s1);

      StringBuffer s2=new StringBuffer("Automation");
      s2.reverse();
      System.out.println(s2);
      
      StringBuffer s3=new StringBuffer("Java Notes");
      System.out.println(s3.substring(4));
      System.out.println(s3.substring(2,7));
      
      StringBuilder s4=new StringBuilder("School");
      s4.append(" Name");
      System.out.println(s4);
      s4.insert(0, "My ");
      System.out.println(s4);
      System.out.println(s4.delete(10, 14));
      System.out.println(s4.replace(0,2,"SACHS"));
      
      StringBuilder s5=new StringBuilder("Hello");
      System.out.println(s5.substring(2));
      System.out.println(s5.substring(1,3));
      s5.reverse();
      System.out.println(s5);

      
	}

}
