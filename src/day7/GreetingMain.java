package day7;

public class GreetingMain {

	public static void main(String[] args) 
	{
		Greeting g = new Greeting();
		g.m1();
		String s = g.m2();
		System.out.println(s);
		g.m3(10);
		String s1 = g.m4("raj");
		System.out.println(s1);
	}

}
