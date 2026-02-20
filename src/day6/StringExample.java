package day6;

import java.util.Arrays;

public class StringExample 
{
     void example()
     {
    	 String amount = "$15,20,55";
    	 System.out.println(amount.replace("$", " "));
    	 System.out.println(amount.replace("$", " ").replace(",", " "));
     }
     void example1()
     {
    	 String s = "abc,123@xyz";
    	 String arr1[] = s.split(",");
    	 System.out.println(Arrays.toString(arr1));
    	 String arr[] = arr1[1].split("@");
    	 System.out.println(Arrays.toString(arr));
    	 System.out.println(arr1[0]);
    	 System.out.println(arr[0]);
    	 System.out.println(arr[1]);
     }
     void example2()
     {
    	 String s = "abc 123";
    	 String ar[] = s.split(" ");
    	 System.out.println(Arrays.toString(ar));
    	 for(String value : ar)
    	 {
    		 System.out.println(value);
    	 }
     }
     
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringExample se = new StringExample();
		se.example();
		se.example1();
		se.example2();
	}

}
