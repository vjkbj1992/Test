package day11;

public class ConstructorDemo 
{
	int x,y;
	ConstructorDemo()    //Default Constructor
	{
		x=100;
		y=200;
	}
	
	ConstructorDemo(int a, int b)   //Parameterized constructor 
	{
		x=a;
		y=b;
	}
	
	void sum()
	{
		System.out.println(x+y);
	}
	
	public static void main(String[] args) 
	{
		ConstructorDemo cd=new ConstructorDemo();  //Invoke Default Constructor
		ConstructorDemo cd1=new ConstructorDemo(10,20);
		cd.sum();
		cd1.sum();
	}

}
