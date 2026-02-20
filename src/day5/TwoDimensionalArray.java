package day5;

public class TwoDimensionalArray 
{
	public static void main(String[] args) 
	{
	   // Approach - 1
		int a[][] = new int[3][2];
		a[0][0] = 100;
		a[0][1] = 200;
		
		a[1][0] = 300;
		a[1][1] = 400;
		
		a[2][0] = 500;
		a[2][1] = 600;
		
		// Approach - 2
		
		int b[][] = {{100,200},{300,400},{500,600}};
		// find the size of array
		
		System.out.println("length of row " + b.length);
		System.out.println("length of the column " + a[0].length);
		
		// Read single value of an array
		System.out.println(a[1][1]);
		
		// Read multiple values of an arrays
		for(int i = 0; i<= b.length-1; i++) 
		{
			for(int j = 0 ; j <= b[0].length-1; j++)
			{
				System.out.print(b[i][j] + " ");
			}
			
			System.out.println(" ");
		}
	}
}
