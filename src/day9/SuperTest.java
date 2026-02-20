package day9;

class Animal
{
	String color = "White";
	void eat()
	{
		System.out.println("Eating ....");
	}
}
class Dog extends Animal
{
	String color = "balck";
	void displayColor()
	{
		System.out.println(color);   // child class variable 
		System.out.println(super.color);   //  parent class variable to called
	}
	void eat()
	{
		System.out.println("Eating bread ...");   // child class method
		super.eat();     						  // parent class method
	}
}
public class SuperTest 
{
   public static void main(String[] args) 
   {
	   Dog  d = new Dog();
	   d.displayColor();
	   d.eat();
   }
}
