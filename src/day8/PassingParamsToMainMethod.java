package day8;

public class PassingParamsToMainMethod {
	public static void main(String args []) 
	{
     System.out.println(args.length);
     args[0] = "raj";
     args[1] = "prudhvi";
     for(String value : args)
     {
    	 System.out.println(value);
     }
	}
}
