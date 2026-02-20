package day5;

public class SingleDimensionalArray 
{
   public static void main(String[] args) 
   {
	// Declared array
	   // Approach - 1
	   
	   int a[] = new int[3];
	   a[0] = 101;
	   a[1] = 102;
	   a[2] = 103;
	   
	   // Approach - 2
	   int b [] = {101,102,103,104};
	   
	   // Find the array length 
	   
	   System.out.println(b.length);
	   
	   // read multiple values form an array
	   
	   for(int i = 0; i <= b.length-1 ; i++)
	   {
		   System.out.println(b[i]);
	   }
    }
}
