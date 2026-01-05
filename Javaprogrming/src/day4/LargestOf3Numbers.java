package day4;

public class LargestOf3Numbers {

	public static void main(String[] args) 
	{
		/*a>b and a>c --a is the largest number
		b>a and b>c --b is the largest number
		c>a and c>b --c is the largest number */
		
		int a=100, b=209, c=30;
		if(a>b && a>c)
		{
			System.out.println("a is the largest number"+a);
		}
		else if(b>a && b>c)
		{
			System.out.println("b is the largest number"+b);
		}
		else
		{
			System.out.println("c is the largest number"+c);
		}
		

	}

}
