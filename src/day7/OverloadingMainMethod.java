package day7;

public class OverloadingMainMethod 
{
    void main(int x)
    {
    	System.out.println(x);
    }
    void main(String s)
    {
    	System.out.println(s);
    }
    void main(String s1,String s2)
    {
    	System.out.println(s1 + s2);
    }
	public static void main(String[] args) 
	{
		OverloadingMainMethod omm = new OverloadingMainMethod();
		omm.main(10);
		omm.main("raj");
		omm.main("Prudhvi", "raj");

	}

}
