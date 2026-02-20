package day4;

public class ForLoop 
{
	void printnumber(int a)
	{
		for( int i = a; i <= 10; i++)
		 {
			 System.out.println(i);
		 }
	}
	void evenNumber(int a)
	{
		for( int i = a; i <= 10; i++)
		 {
			if(i%2==0)
			 System.out.println(i);
		 }
	}
	void evenOrAdd(int a)
	{
		for( int i = a; i <= 10; i++)
		 {
			if(i%2==0)
			{
			 System.out.println("Even Number is : " +i);
			}
			else
			{
				System.out.println("Odd Number is : " +i);
			}
		 }	
	}
	void descendingOrder(int a)
	{		
			for( int i = a; i >= 1; i--)
			 {
				 System.out.println(i);
			 }
	}
   public static void main(String[] args) 
   {
	 ForLoop fl = new ForLoop();
	 fl.printnumber(1);
	 fl.evenNumber(1);
	 fl.evenOrAdd(1);
	 fl.descendingOrder(10);
   }
}
