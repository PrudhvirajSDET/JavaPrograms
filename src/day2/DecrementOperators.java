package day2;

public class DecrementOperators 
{
	public static void main(String[] args) 
	{
	   int a = 10;
	   System.out.println(a);
	   int res = a --;   // post decrement operator
	   System.out.println(res);
	   System.out.println(a);
	   
	   int b = 10;
	   System.out.println(b);
	   int res1 = --b;   // pre decrement operator
	   System.out.println(res1);
	   System.out.println(b);
	}
}
