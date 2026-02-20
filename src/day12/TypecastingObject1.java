package day12;
class Parent
{
	String name = "john";
	void m1()
	{
		System.out.println("This is m1 from parent");
	}
}
class Child extends Parent
{
	int id = 100;
	void m2()
	{
		System.out.println("This is m2 from Child");
	}
}

public class TypecastingObject1 {

	public static void main(String[] args) 
	{
		// Case - 1 
		
		Child c = new Child();
		System.out.println(c.name);
		System.out.println(c.id);
		c.m1();
		c.m2();
		
		// Case - 2 
		
		Parent p = new Child();
		System.out.println(p.name);
		p.m1();
		
		// System.out.println(p.id); We can't access child variables and methods
		// p.m2();
		
		// Case - 3
		Parent p1 = new Parent();
		Child c1 = (Child) p;
		
			//	(OR)
		Child c11 = (Child) new Parent();   // downcasting   it's not possible
		
		System.out.println(c1.name);
		System.out.println(c1.id);
		c1.m1();
		c1.m2();				// Run time error shows " ClasscastException "
		
		
		
		

	}

}
