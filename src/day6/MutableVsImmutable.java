package day6;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) 
	{
		// mutable  - can change
		
		 int a[] = {20,10,40,50,30};
		 System.out.println(Arrays.toString(a));
		 Arrays.sort(a);
		 System.out.println(Arrays.toString(a));
		 
		 // Immutable - It can't change
		 
		 String s = new String("Welcome");
		 System.out.println(s);
		 s.concat("to java");
		 System.out.println(s);

	}

}
