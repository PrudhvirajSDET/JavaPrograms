package day6;

import java.util.Arrays;

public class StringMethods {
	public static void main(String[] args) {
		String s = "Welcome";
		String s1 = new String("Welcome ");

		System.out.println(s);
		System.out.println(s1);

		// length() - return length of string ( number of characters)

		int l = s.length();
		int l1 = s1.length();
		System.out.println(l);
		System.out.println(l1);
		System.out.println("prudhviraj".length());

		// concat : To join the Strings

		String s2 = "to Java";

		System.out.println(s + s2);
		System.out.println(s.concat(s2));

		// trim() : remove spaces right and left side

		s1 = " prudhvi raj ";
		System.out.println("Before triming : " + s1.length());
		System.out.println(s1.trim());
		System.out.println("After triming : " + s1.trim().length());

		// charAt() : returns a character from a string based on index
		// index starts from zero

		s1 = "welcome";
		System.out.println(s.charAt(0));

		// Contains() : compare to the two Strings
		// returns true (or) false

		System.out.println(s.contains("Wel")); // case senctive
		System.out.println(s.contains("come"));
		System.out.println(s.contains("WEL"));

		// equals() : equalsIgnorecase() : compare to string
		s1 = "prudhviraj";
		s2 = "prudhviraj";

		System.out.println(s1 == s2);
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals("welcome"));
		System.out.println(s1.equalsIgnoreCase(s2));

		// replace() : single/multiple (Sequence) of characters in a string

		s = "Welcome to selenium python selenium c#";
		System.out.println(s.replace('e', 'x'));
		System.out.println(s.replace("selenium", "playwrite"));
		
		// Substring() : extract substring from the mainString
		// Start index = 0
		// ending index = 1
		
		s = "selenium";
	
		System.out.println(s.substring(2,5));
		System.out.println(s.substring(5));
		
		// toUppercase() : toLowercase()
		
		s = "selenium";
		System.out.println(s.toUpperCase());
		
		s = "SELENIUM";
		System.out.println(s.toLowerCase());
		
		// Split() : split the string into multiple parts based on delimiter
		
		s = "abc@gmail.com";
		String a [] = s.split("@");
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(Arrays.toString(a));

	}

}
