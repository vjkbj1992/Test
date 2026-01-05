package day13;

public class StaticDemo 
{
		static	int a=10;  //Static Variable
		int b=20;		  // Non Static Variable
		
		static void m1()  //Static Method
		{
			System.out.println("This is m1 Static method");
		}
			
		void m2()  //Non static method
		{
			System.out.println("This is m2 non static method");
		}
		
		void m()
		{
			System.out.println(a);
			System.out.println(b);
			m1();
			m2();
		}
	public static void main(String[] args) 
	{
		//1. Static methods can access static stuff directly (without object).
		System.out.println(a);
		StaticDemo.m1();
		
		//System.out.println(b); can not access 'b' is non-static
		//m2(); cannot access, m2() is non static
		 StaticDemo sd=new StaticDemo();
		 System.out.println(sd.b);
		 sd.m2();
	}

}
