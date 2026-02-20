package day3;

public class CondtionalStatements 
{
   void positiveOrNegitieNumber(int num)
   {
	   if (num > 0)
		   System.out.println("Positive number is : " + num);
	   else if(num < 0)
		   System.out.println("Negitive number is : " + num);
	   else
		   System.out.println("zero number is : " + num);   
   }
   
   void largestOfThreeNumbers(int a, int b, int c)
   {
	   if(a>b&& a>c)
		   System.out.println("Largest number is : " + a);
	   else if (b>a && b>c)
		   System.out.println("Largest number is : " +b);
	   else
		   System.out.println("Largest number is : " +c);   
   }
   public static void main(String[] args) 
   {
	   CondtionalStatements cs = new CondtionalStatements();
	   
	   cs.positiveOrNegitieNumber(0);
	   cs.largestOfThreeNumbers(10, 200, 50);
	   
   }
}
