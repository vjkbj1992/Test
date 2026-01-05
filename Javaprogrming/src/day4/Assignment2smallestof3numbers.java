package day4;

public class Assignment2smallestof3numbers 
{

	public static void main(String[] args) 
	{
		int x=300,y=90,z=120;
		if(x<y && x<z)
		{
			System.out.println("x is the smallest number  "+x);
		}
		else if (y<x && y<z)
		{
			System.out.println("y is the smallest number "+y);
		}
		else if(z<x && z<y)
		{
			System.out.println("z is the smallest number "+z);
		}

	}

}
