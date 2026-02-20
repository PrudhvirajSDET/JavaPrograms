package day10;
interface Shape {
	int length = 100; // final and static
	int width = 200; // final and static default

	void circle(); // abstract method

	default void square() // default method
	{
		System.out.println("This is square - default method ...");
	}

	static void rectangle() // static method
	{
		System.out.println("This is rectangle - static method....");
	}
}

public class InterfaceDemo implements Shape {
	@Override
	public void circle() {
		System.out.println("This is circle - abstract method ....");
	}

	void triangle() {
		System.out.println("This is triangle - normal method");
	}

	public static void main(String[] args) {

		// Approach - 1
		
		InterfaceDemo obj = new InterfaceDemo();
		obj.circle();
		obj.square();
		obj.triangle();
		Shape.rectangle();  // static method can directly access from interface
		System.out.println(Shape.length+Shape.width);
		
		// Approach - 2
		
		// Shape sh = new Shape(); // It's not possible
		Shape sh = new InterfaceDemo();
		
		sh.circle();
		Shape.rectangle();  // static method can directly access from interface
		sh.square();
		// sh.triangle();  // we can't access
		System.out.println(sh.length+sh.width);
	}

}
