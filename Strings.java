package stringFunctions;

public class Strings {

	public static void main(String[] args) {

		String a="Bengaluru";
		int count=a.length();
		System.out.println(count);  //Count of String
		
		String b=a.toUpperCase();
		System.out.println(b);      //Convert to Uppercase
		
		System.out.println(a.toLowerCase());  //Convert to Lowercase
		
		String c="   Uttarahalli Bengaluru      ";
		System.out.println(c);
		System.out.println(c.trim());   //Trim extra spaces in beginning and end
		
		String d="Sridevi";
		String e="Sameer Joshi";
		System.out.println(d.concat(" Kadival"));     //Concating Strings
		System.out.println(d.concat(" ").concat(e));  //Concating Strings
		System.out.println(d.concat(" " +e));         //Concating Strings

		String s1="School";
		String s2="school";
		boolean b1=s1.equals(s2);
		System.out.println(b1);                       //Checking Strings are equal
		System.out.println(s1.equalsIgnoreCase(s2));  //Checking Strings are equal ignoring case
	}

}
