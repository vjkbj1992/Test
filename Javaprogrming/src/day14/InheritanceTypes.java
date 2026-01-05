package day14;

class A
{
	int a=100;
	void display()
	{
		System.out.println(a);
	}
}

class B extends A
{
	int b=200;
	void show()
	{
		System.out.println(b);
	}
}                                                                                                        

class C extends B
{
	int C=300;
	void print()
	{
		System.out.println(C);
	}
}





public class InheritanceTypes 
{

	public static void main(String[] args) 
	{
		/*B bobj=new B();
		
		bobj.display();
		bobj.show();
		*/
		C cobj=new C();
		cobj.a=100;
		cobj.b=200;
		cobj.C=300;
		
		cobj.display();
		cobj.show();
		cobj.print();
	}

}
