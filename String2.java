package stringFunctions;

public class String2 {

	public static void main(String[] args) {
         String a="ram";
         String b="Manual Testing";
         System.out.println(a.replace('r','R'));
         System.out.println(b.replace("Manual", "Automation"));
         System.out.println(b.replaceAll("[a-z]", "A"));   //Replace all small letters
         System.out.println(a.charAt(2));
         System.out.println(a.indexOf('r'));

	}

}
