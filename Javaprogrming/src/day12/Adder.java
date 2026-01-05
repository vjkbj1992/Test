package day12;

public class Adder 
{	//Method overloading
	int a=10, b=30;
	void sum() //1 Definition
	{
		System.out.println(a+b);  //Implementation
	}
	void sum(int x,int y)  //2
	{
		System.out.println(x+y);
	}
	void sum(double x,int y)  //3
	{
		System.out.println(x+y);
	}
	void sum(int y,double x) //4
	{
		System.out.println(x+y);
	}
	void sum(int a,int b,int c) //5
	{
		System.out.println(a+b+c);
	}
}
