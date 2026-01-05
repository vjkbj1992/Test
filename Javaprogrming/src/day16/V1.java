package day16;

public class V1 extends V2 implements I1,I2 //This is also an hybrid Inheritance
{
	public void m()
	{
		System.out.println(x);
	}
	public void m2()
	{
		System.out.println(y);
	}

	public static void main(String[] args) 
	{
		V1 v1obj=new V1();
		v1obj.m();
		v1obj.m2();
		
		V2 v2obj=new V2();
		v2obj.m3();

	}

}
