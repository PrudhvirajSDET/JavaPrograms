package day6;

public class StringComparsion 
{
	void case1()
	{
		String s1 = "welcome";
		String s2 = "welcome";
		System.out.println(s1== s2);
		System.out.println(s1.equals(s2));
		System.out.println();
	}
	void case2()
	{
		String s = new String("welcome");
		String s1 = new String("welcome");
		System.out.println(s==s1);
		System.out.println(s.equals(s1));
		System.out.println();
	}
	void case3()
	{
		String s = "abc";
		String s1 = new String("abc");
		System.out.println(s==s1);
		System.out.println(s.equals(s1));
		System.out.println();
	}
	void case4()
	{
		String s = "abc";
		String s1 = new String("abc");
		String s2 = s1;
		System.out.println(s==s1);
		System.out.println(s.equals(s1));
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		System.out.println(s==s2);
		System.out.println(s.equals(s2));
	}
	public static void main(String[] args) 
	{
		StringComparsion sc = new StringComparsion();
		sc.case1();
		sc.case2();
		sc.case3();
		sc.case4();

	}

}
