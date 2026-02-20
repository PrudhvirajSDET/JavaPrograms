package day10;
interface I1
{
	int x = 100;
	void m1();
}
interface I2
{
	int y = 200;
	void m2();
}
class c2 
{
	int z = 300;
	void m3()
	{
		System.out.println(z);
	}
}
public class c1 extends c2 implements I1,I2
{

	public static void main(String[] args) {
		c1 obj = new c1();
		obj.m1();
		obj.m2();
		obj.m3();

	}

	@Override
	public void m2() {
		System.out.println(y);
		
	}

	@Override
	public void m1() {
		System.out.println(x);
	}

}
