package day13;

import java.util.HashMap;
import java.util.Iterator.*;
import java.util.Map;

import org.w3c.dom.Entity;

public class HashMapDemo {

	public static void main(String[] args) 
	{
		// Declaration  of HashMap
		
		HashMap hm = new HashMap();
		Map m = new HashMap();
		
		HashMap <Integer,String> hm1= new HashMap<Integer,String>();
		
		// Adding pair hashmap
		
		hm.put(101, "Raju");
		hm.put(102,"Ramya");
		hm.put(103, "Bindu");
		hm.put(102, "Saritha");
		
		// Printing the HashMap 
		
		System.out.println(hm);  // {101=Raju, 102=Saritha, 103=Bindu}
		
		// Size of HashMap
		
		System.out.println(hm.size());
		
		// remove of pair
		
		hm.remove(102);
		System.out.println(hm);
	
		// accesss the value of hashmap
		
		System.out.println(hm.get(101));
		
		// Get all keys and Values
		
		System.out.println(hm.keySet());
		System.out.println(hm.values());
		System.out.println(hm.entrySet());
		
		// Reading all data from HashMap
		
		for (Object k : hm.keySet())
		{
			System.out.println(k + " " + hm.get(k));
		}
		
		hm.clear();
		System.out.println(hm.isEmpty());
		System.out.println(hm);
		
		
	}

}
