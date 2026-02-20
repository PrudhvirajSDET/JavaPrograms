package day8;

public class StaticDemoMain {

	public static void main(String[] args) 
	{
			System.out.println(StaticDemo.a);   // static variable or method access other class menstion class.variable or class.method
		    StaticDemo.m1();
		   
		   StaticDemo sd = new StaticDemo();
		   
		   System.out.println(sd.b);
		   sd.m2();
		   sd.m();
	}

}
