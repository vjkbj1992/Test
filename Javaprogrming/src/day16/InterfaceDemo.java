package day16;

interface shape
{
	int length=10; //final & Static
	int width=20; //Final & Static
	
	void circle(); //abstract method
	
	default void square()
	{
		System.out.println("This is default method");
	}
	
	static void rectangle()
	{
	System.out.println("This a static method");
	}
}




public class InterfaceDemo implements shape
{
	public	void circle()
	{
		System.out.println("This is circle- Abstract method");
	}

	void Trinagle()
	{
		System.out.println("This is a Triangle... from InterfaceDemo class");
	}

	public static void main(String[] args) 
	{
		//Scenario-1
		InterfaceDemo obj=new InterfaceDemo();
			obj.circle(); // Abstract method
			obj.square(); //Default method
			shape.rectangle(); // Static method can be directly access from interface
			obj.Trinagle();
		
		//Scenario-2
		 shape sh=new InterfaceDemo();
		sh.circle();//Abstract Method
		sh.square();//Default Method
		shape.rectangle();//Static method can be directly access from interface
		//sh.Triangle(); We cannot access because it is not present in interface shape but present in InterfaceDemo class
		System.out.println(shape.length*shape.width);//accessing static variables directly
	}

}