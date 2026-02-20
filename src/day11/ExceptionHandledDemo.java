package day11;

import java.util.Scanner;

public class ExceptionHandledDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		  
		  // example - 1
		  
		  System.out.println("Enter the number: ");
		  int num = sc.nextInt();
		  try
		  {
		  System.out.println(100/num);   // ArithmeticException 
		  }  
		  catch(Exception e)
		  {
			  System.out.println(e.getMessage());
		  }
		  // example - 2
		  
		  int a[] = new int[5];
		  System.out.println("Enter the position (0-4) :");
		  int pos = sc.nextInt();
		  
		  System.out.println("Enter the value :");
		  int value = sc.nextInt();
		  try
		  {
			  a[pos] = value;
		  }
		  catch(Exception e )
		  {
			  System.out.println(e.getMessage());
		  }
		  System.out.println(a[pos]);
		 
		  
	}

}
