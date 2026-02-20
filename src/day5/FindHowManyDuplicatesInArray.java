package day5;

public class FindHowManyDuplicatesInArray 
{
      public static void main(String[] args) 
      {
    	int a[] = {10,20,30,40,50,30,30};
    	
    	int num = 30;
    	int count = 0;
    	for(int value : a)
    	{
    		if(value == num)
    		{
    			count++;
    		}
    	}System.out.println("Number is : " + num + " count : " + count);
		
      }
}
