package Day1;

public class TypesOfVariables 
{
    int a = 100;          // Instance variable
    static int b = 200;	  // Static variable
    
	public static void main(String[] args) 
	{
		int c = 30; // Local variable
		TypesOfVariables tv = new TypesOfVariables();
		
		System.out.println("Calling the instance variable is : " +tv.a);
		System.out.println("Static variable is : " +b);
		System.out.println("Local Variables is : " +c);
		
	}

}
