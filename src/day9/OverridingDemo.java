package day9;
class Bank
{
	double roi()
	{
		return 0;
	}
}
class ICIC extends Bank
{
	double roi()
	{
		return 10.5;
	}
}
class SBI extends Bank
{
	double roi()
	{
		return 11.6;
	}
}
public class OverridingDemo 
{
	public static void main(String[] args) 
	{
		ICIC ic = new ICIC();
		System.out.println(ic.roi());
		SBI s = new SBI();
		System.out.println(s.roi());
	}

}
