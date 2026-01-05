package day12;

public class OverloadingMianmethod 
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
		System.out.println(s1+s2);
	}
	public static void main(String[] args) 
	{
		OverloadingMianmethod Ov=new OverloadingMianmethod();
		Ov.main(500);
		Ov.main("Medasvi");
		Ov.main("Pooja","Mokshal");

	}

}
