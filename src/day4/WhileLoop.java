package day4;

public class WhileLoop 
{
	
	/*  Conditional Statement  --> if, if-else,nested if-else, switch
	 *  Looping statement	   --> For,While,do_While
	 *  Jumping statement      --> break,continue
	 */
	void printnumbers(int i)
	{
		while(i <= 10)
		{
			System.out.println(i);
			i++;
		}
		
		System.out.println("***********");
	}
	void evenNumbers(int i)
	{
		/* Approach - 1
		 
		while(i <= 10)
		{
		System.out.println(i);
		i += 2;
		}
		*/
		// Approach - 2
		
		while( i <= 10)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
			i++;
		}
	}
	public static void main(String[] args) 
	{
		WhileLoop wl = new WhileLoop();
		wl.printnumbers(1);
		wl.evenNumbers(1);
	}

}
