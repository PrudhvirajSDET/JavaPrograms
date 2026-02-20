package day12;

public class TypecastingObject3 {

	public static void main(String[] args) 
	{
		// Example 1
		 Object o = new String("Welcome");
		 //StringBuffer sb = (StringBuffer) o;  // Rule 1 - yes , Rule2 - yes , Rule3 - No
		 
		// Example 2
		 String s = new String("Welcome");
		// StringBuffer sb1 = (StringBuffer) s;  // Rule 1 - No
		 
		// Example 3
		 Object o1 = new String("Welcome");
		//  StringBuffer sb2 = (String) o1; // Rule1 - yes, Rule2 - No
		 
		// Example 4
		 String s1 = new String("Welcome");
		 //StringBuffer sb3 = (String) s1;  // Rule1 - Yes , Rule2 - No
		
		 //Example 5 
		 
		 Object o2 = new String("Welcome");
		 String s2 = (String) o2;   // Rule1 - yes, Rule2 - yes, Rule3 - yes
		 System.out.println(s2);
	}

}
