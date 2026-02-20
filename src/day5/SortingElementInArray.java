package day5;

import java.util.Arrays;

public class SortingElementInArray 
{
	void sortingElementNumber()
	{
		   int a[] = {100,600,200,400,500};
		   System.out.println("before sorting ..... " + Arrays.toString(a));
		   Arrays.sort(a);				// default methods present in array
		   System.out.println("After sorting .... " +Arrays.toString(a));
		   System.out.println();
	}
	
	void sortingCharacter()
	{
		char s[] = { 'D','C','B','A'};
		   System.out.println("before sorting ..... " + Arrays.toString(s));
		   Arrays.sort(s);				// default methods present in array
		   System.out.println("After sorting .... " +Arrays.toString(s));
		   System.out.println();
	}
	
	void sortingString()
	{
		String c[] = {"scott","marry","john","david"};
		   System.out.println("before sorting ..... " + Arrays.toString(c));
		   Arrays.sort(c);				// default methods present in array
		   System.out.println("After sorting .... " +Arrays.toString(c));
		   System.out.println();
	}
		public static void main(String[] args) 
		{
		   SortingElementInArray se = new SortingElementInArray();
		   se.sortingElementNumber();
		   se.sortingCharacter();
		   se.sortingString();
		}
}
