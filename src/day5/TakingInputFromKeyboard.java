package day5;

import java.util.Scanner;

public class TakingInputFromKeyboard 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the num value : ");
		int num = sc.nextInt();
		System.out.println(num);
		
		System.out.println("enter the decimal number :");
		double  d = sc.nextDouble();
		System.out.println(d);
		
		System.out.println("enter the string ");
		String s = sc.next();
		System.out.println(s);

	}

}
