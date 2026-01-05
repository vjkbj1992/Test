package day12;

public class AccountMaincls 
{

	public static void main(String[] args) 
	{
		
		Account acc=new Account();
		acc.setAccount_no(525);
		acc.setAmount(25000);
		acc.setName("Vijay");
		
		System.out.println(acc.getAccount_no());
		System.out.println(acc.getAmount());
		System.out.println(acc.getName());
	}

}
