package day15;
class Bank
{
	double roi()
	{
		return 0;
	}
}
class Icici extends Bank
{
	double roi()
	{
		return 9.5;
	}
}

class Sbi extends Bank
{
	double roi()
	{
		return 8.1;
	}
}







public class OverriddingDemo 
{

	public static void main(String[] args) 
	{
		Icici ic=new Icici();
		System.out.println(ic.roi());
		
		Sbi sb=new Sbi();
		System.out.println(sb.roi());
		
		Bank ba=new Bank();
		System.out.println(ba.roi());

	}

}
