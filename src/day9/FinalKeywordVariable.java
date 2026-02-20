package day9;
class Test
{
	final int a = 100;
}
public class FinalKeywordVariable {

	public static void main(String[] args) 
	{
		Test t = new Test(); 
	//	System.out.println(t.a);  // can't access final variable
		// t.a = 200;   // incorrect bcoz a is final variable
	}

}
