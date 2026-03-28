package stringFunctions;

public class String1 {

	public static void main(String[] args) {
     String a="Automation Testing";
    boolean b1= a.contains("Testing");   //Contains
    System.out.println(b1);
    
    System.out.println(a.substring(7));  //Substring, from 7 till the end
    System.out.println(a.substring(3,8)); //Substring, from index 3 to 7
    
    //Check if String Starts with A            //Matches
    boolean b2=a.matches("A((.)*)");
    System.out.println(b2);
    
    //Check if String ends with g              //Matches
    boolean b3=a.matches("((.)*g)");
    System.out.println(b3);

    //Check if String contains men in it       //Matches
    boolean b4=a.matches("(.)*men(.)*");
    System.out.println(b4);
    
    //Check if String contains tom in it       //Matches
    boolean b5=a.matches("(.*)tom(.*)");
    System.out.println(b5);

    //Check if URL has a protocol              //Matches
    String URL="https://www.google.com";
    System.out.println(URL.matches("https(.*)"));
	}

}
