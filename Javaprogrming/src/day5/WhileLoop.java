package day5;

public class WhileLoop 
{

	public static void main(String[] args) 
	{
		/* //Example 1
		int i=1;        //Initialization
		while(i<=10)   //Condition
		{
			System.out.println(i);
			i++;      //increment  */
			
	/*	Example2
	 * int i=1;
		while(i<=10)
		{
			System.out.println("Hello");
			i++;
			
		} */
		
		/*//Example3 print even numbers 1...10
		int i=2; Approch1
		while(i<=10)
		{
			System.out.println(i);
			i=i+2;
		}  */
		/*//Approch2
		int i=20;
		
		while(i<=10)
		{
			if(i%2==0)
			{
				System.out.println(i);
				i++;
			}
		}*/
		/* Example 4
		int i=1;
		while(i<=10)
		{
			if(i%2==0)
			{
				System.out.println(i+ "Even");
			}
			else
			{
				System.out.println(i+ "Odd");
			}
			i++;
		}  */
        //Example-5
		int i=10;
		while(i>0)
		{
			System.out.println(i);
			i--;
		}
	}

}
