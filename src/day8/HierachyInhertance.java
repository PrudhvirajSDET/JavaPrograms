package day8;

public class HierachyInhertance {

	public static void main(String[] args) 
	{
		Child1 c = new Child1();
		c.display(10);
		c.show(20);
		//c.print(40);  // not defined method
		
		Child2 c1 = new Child2();
		c1.display(30);
		c1.print(50);
	}

}
