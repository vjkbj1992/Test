package day13;

public class ThisKeyword 
{
	int x,y; // class variable/instance variables
	/* ThisKeyword(int x, int y)
	{
		this.x=x;
		this.y=y;
	}
	*/
	
	void SetData(int a, int b)
	{
		x=a;
		y=b;
	}
	void display()
	{
		System.out.println(x);
		System.out.println(y);
	}

	public static void main(String[] args) 
	{
		/*ThisKeyword th=new ThisKeyword(100,200);
		th.display(); */
		ThisKeyword th=new ThisKeyword();
		th.SetData(100,200);
		th.display();
	}

}
