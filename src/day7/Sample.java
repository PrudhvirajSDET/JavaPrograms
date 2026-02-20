package day7;

public class Sample 
{
   private void m1()
   {
	   System.out.println("Private method m1() running");
   }
   private int m2()
   {
	   System.out.println("private method m2() running");
	   return 456;
   }
   //Getters for methods
   public void getm1()
   {
	   m1();
   }
   public int getm2()
   {
	   return m2();
   }
}

