package day7;

public class AccountMain {

	public static void main(String[] args) 
	{
		Account a = new Account();
		a.setAccno(101);
		a.setName("Prudhviraj");
		a.setAmount(50000);
		System.out.println(a.getAccno());
		System.out.println(a.getName());
		System.out.println(a.getAmount());
	}

}
