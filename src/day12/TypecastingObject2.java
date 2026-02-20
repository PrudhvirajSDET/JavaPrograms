package day12;

// Cat ct = (Cat) an
// A   B      C    D
class Animal{}
class Dog extends Animal{}
class Cat extends Animal{}

public class TypecastingObject2 
{
    public static void main(String[] args) 
    {
		// Rule  - 1 Conversion is valid or not
    	// The type of  D & C must have some relationship (Either parent to child (or) Child to parent)
    	
    	Animal an = new Dog();
    	//Cat ct = (Cat) an;  // valid as per rule - 1
    	
    	Dog dg = new Dog();
    	//Cat ct1 = (Cat) dg;  // Invalid as per rule - 1
    	
    	// Rule - 2 Assignment is valid or not
    	//  C must be either same or Child of 'A'
    	
    	Animal an1 = new Dog();
    	//Cat ct1 = (Cat) an1;   // Valid as per rule - 2
    	
    	Animal an2 = new Dog();
    	// Cat ct2 = (CDog) an2;   // Invalid as per rule - 2
    	
    	// Rule - 3  The underlying object type of D must be either same or child of C
    	
    	Animal an3 = new Dog();
    	//Cat ct3 = (Cat) an3; // ClassCastException
    	
    	// Rule -1 ,Rule -2 , Rule -3
    	
    	Animal an4 = new Dog();
    	Dog dg1 = (Dog) an4;
    	
	}
}
