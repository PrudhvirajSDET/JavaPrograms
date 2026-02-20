package day9;
class ABC
{
	void m1(int a)
	{
		System.out.println(a);
	}
	void m2(int b)
	{
		System.out.println(b);
	}
}
class XYZ extends ABC
{
	void m1(int a)      // overriding method
	{
		System.out.println(a*a);
	}
	void m2(int a , int b)   //  Overloading method
	{
		System.out.println(a + b);
	}
}
public class OverloadingVsOverriding 
{
	public static void main(String[] args) 
	{
		XYZ s = new XYZ();
		s.m1(2);
		s.m2(20);
		s.m2(10, 20);

	}

}
