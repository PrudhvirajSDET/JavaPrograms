package day7;

public class Employee 
{
    int eid,sal;
    String name,job;
    void display()
    {
    	System.out.println(eid);
    	System.out.println(sal);
    	System.out.println(name);
    	System.out.println(job);
    }
    
	public static void main(String[] args) 
	{
		Employee e = new Employee();
		e.eid=101;
		e.sal=50000;
		e.name="Prudhviraj";
		e.job="Manager";
		
		e.display();
	}

}
