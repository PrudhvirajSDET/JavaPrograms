package day13;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) 
	{
		// Declaration of HashSet
		
		HashSet hs = new HashSet();
		Set hs1 = new HashSet();
		
		HashSet <Integer> hs2 = new HashSet<Integer>();
		
		// Add element in hashset
		
			hs.add(102);
			hs.add(10.5);
			hs.add("Welcome");
			hs.add(true);
			hs.add('A');
			hs.add(100);
			hs.add(null);
			hs.add(null);
			
			// Printing hashset
			
			System.out.println(hs);  // [null, A, 100, 10.5, 102, Welcome, true]
			
			// removing element from hashset
			
			hs.remove(10.5);  // not index direct pass value
			
			// Inserting element not possible in hashset
			// Accessing specific element it not posiible
			
			// Convert  Hashset -- > Arraylist
			
			ArrayList al = new ArrayList(hs);
			System.out.println(al.get(2));
			
			// Reading all element using for each loop 
			
			for(Object x : al)
			{
				System.out.println(x);
			}
			
			// using iterator 
			
			Iterator it = hs.iterator();
			
			while(it.hasNext())
			{
				System.out.println(it.next());
			}
			
			// Size of HashSet 
			System.out.println(hs.size());
			// set is not possible in multiple value 
			
			// clear all the elements in hashset
			
			hs.clear();
			System.out.println(hs.isEmpty());
			System.out.println(hs);
			
		
			
		
		
		

	}

}
