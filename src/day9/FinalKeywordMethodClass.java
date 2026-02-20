package day9;
final class Test
{
	final void m()
	{
		System.out.println("This is m method from test");
	}
}

class Test2 extends Test   // final class not extends 
{
	void m()  // Final not overriding method
	{
		System.out.println("This is m method from test1");
	}
}
public class FinalKeywordMethodClass 
{
  public static void main(String[] args) 
  {
	
  }
}
