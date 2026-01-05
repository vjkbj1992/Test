package day15;


class Test
{
	final int x=100;
	final void m()
	{
		System.out.println('S');
	}
}

class test1 extends Test
{
	//void m()
	{
		System.out.println('E');
	}
}



public class FinalKeyword 
{

	public static void main(String[] args) 
	{
		Test te=new Test();
		
		System.out.println(te.x);
	}

}
