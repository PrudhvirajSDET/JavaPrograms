package day11;

import java.util.Scanner;

public class UncheckedExceptionDemo 
{
   public static void main(String[] args) 
   {
	  System.out.println("Prgram started ......");
	  Scanner sc = new Scanner(System.in);
	  
	  // example - 1
	  
	  System.out.println("Enter the number: ");
	  int num = sc.nextInt();
	  System.out.println(100/num);   // ArithmeticException 
	  
	  // example - 2
	  
	  int a[] = new int[5];
	  System.out.println("Enter the position (0-4) :");
	  int pos = sc.nextInt();
	  
	  System.out.println("Enter the value :");
	  int value = sc.nextInt();
	  
	  a[pos] = value;
	  
	  System.out.println(a[pos]);  // ArrayIndexOutOfBoundsException
	  
	  // example -3 
	  
	  String s = null;
	//  System.out.println(s.length());   // NullPointerException
	  
	  // example - 4
	  
	  String s1 = "Welcome";
	  int num2 = Integer.parseInt(s1);    
	  System.out.println(num);     // NumberFormatException
   }
}
