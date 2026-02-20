package day12;

public class TypecastingDemo {

	public static void main(String[] args) 
	{
		// upcasting - automatic smaller - larger
		
		int intvalue = 100;
		long longvalue = intvalue;
		System.out.println(longvalue);
		
		float floatvalue = 10.5f;
		double doublevalue = floatvalue;
		System.out.println(doublevalue);
		
		// Downcasting   - manually - larger - smaller
		long longvalue1 = 10000; 
		int intvalue1 = (int)longvalue1;
		System.out.println(intvalue1);
		
		double doublevalue1 = 125.55;
		float floatvalue1 = (float) doublevalue1;
		System.out.println(floatvalue1);
		
		// example 1 - upcasting
		
		int i = 100;
		double d = i;
		System.out.println(d);
		
		// example 2 - downcasting 
		
		double d1 = 10.5;
		int x = (int)d1;
		System.out.println(x);
		

	}

}
