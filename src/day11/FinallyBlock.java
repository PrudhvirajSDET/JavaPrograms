package day11;

import java.util.Scanner;

public class FinallyBlock {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		String s = "Welcome";
		try
		{
			System.out.println(s.length());
		}
		catch(Exception e )
		{
			System.out.println(e.getMessage());
		}
		
		finally
		{
			System.out.println("Enter the finally block......");
		}
		
	}

}
