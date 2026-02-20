package day11;

public class DataConversionMethods1 
{
	public static void main(String[] args) {
		
    // String -----> int,float,double,char 
		
	  // String  --- int     Integer.parseInteger(String value)
	  // String  --- double  Double.parseDouble(String value)
	  // String  --- boolen  Boolean.parseBoolean(String value
	  // String  --- char	 It's not possible
		
		
	  // char is not possible in string to charters
	
	  // String s = "Welcome";
	 
	   String s = "10";
	   String s1 = "20";
	   System.out.println(s+s1);    // 1020
	   System.out.println(Integer.parseInt(s) + Integer.parseInt(s1));   // 30
	   
	   String a = "10.50";
	   String b =  "20.50";
	   
	   System.out.println(a + b);
	   System.out.println(Double.parseDouble(a) + Double.parseDouble(b));   // 31.0
	   
	   String x = "prudhvi";
	   //  System.out.println(Character.parseCharater(x));
	   // The method parseCharater(String) is undefined for the type Character
	   
	   
	   String c = "false";
	   System.out.println(Boolean.parseBoolean(c));   // false
	   
	}
	
}
