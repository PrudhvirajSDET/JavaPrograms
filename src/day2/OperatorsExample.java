package day2;

public class OperatorsExample 
{
	public static void main(String[] args) 
	{
		// Arithmetic Operators  + , - , * , / , %
		
		int a = 20 , b = 10 ;
		
		System.out.println(" sum of two number is : " +(a+b));
		System.out.println("Subraction of two number is : " +(a-b));
		System.out.println("Multiplcation of two number is : " +(a*b));
		System.out.println("Division of two number is : " +(a/b));
		System.out.println("Modulse of two number is : " +(a%b));

		// Relational/Comparison  Operators  > ,>=,<,<=,!=,==
		// returns boolean value true / false
		
		System.out.println(a>b);  // true 
		System.out.println(a<b);  // false
		System.out.println(a>=b); // true
		System.out.println(a<=b); // false
		System.out.println(a!=b); // true
		System.out.println(a==b); // false
		
		// Logical Operators && , || , !
		// returns boolean value is true / false
		// works between 2 boolean values
		boolean x = true;
		boolean y = false;
		
		System.out.println(x && y );  // false
		System.out.println(x || y);   // true
		System.out.println(!x);       // false
		
		/*
		 *     x        y      x&&y       X||y   !x   1y
		 *     T 		T		T			T	 F		
		 *     T		F		F			T		   T
		 *     F		T		F			T	 T
		 *     F 		F		F			F		   F	
		 *     
		 */
		
		
		
	}

}
