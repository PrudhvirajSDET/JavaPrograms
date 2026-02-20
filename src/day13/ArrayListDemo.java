package day13;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) 
	{
	 
	  // Declaration of ArrayList
		
		ArrayList mylist = new ArrayList();
		List mylist1 = new ArrayList();
		ArrayList <Integer> list = new ArrayList<Integer>();  // it only integer type of data 
		
		// How to add data into arraylist
		
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Raju");
		mylist.add('A');
		mylist.add(true);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		
		// Size of arraylist
		
		System.out.println("ArrayList Size : " +mylist.size()); // 8
		
		// Printing data in ArrayList
		
		System.out.println("ArrayList : " +mylist); // [100, 10.5, Raju, A, true, 100, null, null]
		
		// Remove elements from arraylist
		
		System.out.println("removing arraylist : " +mylist.remove(3)); //  A
		
		// Insert elements from Arraylist 
		
		mylist.add(2, "Java");
		
		System.out.println("After arraylist : " + mylist);   // [100, 10.5, Java, Raju, true, 100, null, null]
		
		// Replace element from arraylist
		
		mylist.set(2, "Python");
		System.out.println("After replace arraylist : " + mylist); // [100, 10.5, Python, Raju, true, 100, null, null]
		
		
		//Access specific element from ArrayList
		
		System.out.println(mylist.get(3));     // Raju
		
		// Reading all the element from ArrayList
		
		// using for loop
		
		for(int i = 0; i < mylist.size(); i++)
		{
			System.out.println(mylist.get(i));
		}
		
		//using for each loop
		
		for(Object x : mylist)
		{
			System.out.println(x);
		}
		
		// using iterator 
		
		Iterator it = mylist.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		// checking Arraylist is empty or not
		
		System.out.println("Is arraylist empty ? : " +mylist.isEmpty());   // false

		// remove all the element from Arraylist
		
		ArrayList mylist2 = new ArrayList();
		mylist2.add(100);
		mylist2.add(null);
		
		mylist.removeAll(mylist2);
		System.out.println(mylist);   // [10.5, Python, Raju, true]
		
		mylist.clear(); // remove all elements in ArrayList  []
		
		System.out.println(mylist);  // empty arraylist	
	}

}
