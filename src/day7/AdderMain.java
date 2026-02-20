package day7;

public class AdderMain {

	public static void main(String[] args) 
	{
		Adder a = new Adder();
		a.sum();
		a.sum(10,20);
		a.sum(10,10.5);
		a.sum(20.5, 10);
		a.sum(10, 20, 30);
	}

}
