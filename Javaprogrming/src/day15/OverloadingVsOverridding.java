package day15;

class Abc
{
	void m1(int a)
	{
		System.out.println(a);
	}
	void m2(int b)
	{
		System.out.println(b);
	}
}

class Xyz extends Abc
{
	void m1(int a)  //overriding
	{
		System.out.println(a*a);
	}
	
	void m2(int a, int b)  //Overloading
	{
		System.out.println(a+b);
	}
}


public class OverloadingVsOverridding 
{

	public static void main(String[] args) 
	{
	      Abc ab=new Abc();
	      ab.m1(100);
	      ab.m2(500);
	      
	      Xyz xy=new Xyz();
	      xy.m1(1000);
	      xy.m2(1000, 2000);
	   
	    	 		  

	}

}
