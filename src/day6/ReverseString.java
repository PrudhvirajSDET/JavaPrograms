package day6;

public class ReverseString 
{
    void approach1()
    {
    	String s = "welcome";
    	String result = "";
    	
    	for(int i = s.length()-1 ; i >= 0 ; i--)
    	{
    		result = result + s.charAt(i);
    	}
    	System.out.println("Reverse String : " + result);
    }
    
    void approach2() // without using string methods by coverting string to char array type
    {
    	String s = "prudhviraj";
    	String result = "";
    	
    	char a[] = s.toCharArray();
    	for(int i = a.length-1 ; i >= 0 ; i--)
    	{
    		result = result + a[i];
    	}
    	System.out.println(result);
    }
    void approach3()
    {
    	StringBuffer s = new StringBuffer("Welcome");
    	System.out.println("Reverse String : " +s.reverse());
    	
    }
	public static void main(String[] args) 
	{
		ReverseString rs = new ReverseString();
		rs.approach1();
		rs.approach2();
		rs.approach3();

	}

}