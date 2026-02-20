package day6;

public class StringVsStringBufferVsStringBuilder 
{
	public static void main(String[] args) 
	{
		// String - immutable 
		
		String s = "prudhviraj";
		s.concat("to java");
		System.out.println(s);  // immutable cannot change original value string
		
		// StringBuffer - mutable
		
		StringBuffer sb = new StringBuffer("welcome");
		System.out.println(sb);
		sb.append(" To Java");
		System.out.println(sb);  // mutable change original value of string
		
		// StringBuilder  - mutable
		
		StringBuilder sd = new StringBuilder("Raj");
		System.out.println(sd);
		sd.append(" To Java");
		System.out.println(sd);
		

	}

}
