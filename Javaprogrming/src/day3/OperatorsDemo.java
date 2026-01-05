package day3;

public class OperatorsDemo 
{

	public static void main(String[] args) 
	{
		//1 Arithmetic operators +-*/
         int a=10, b=20;
         System.out.println("Sum of a and b is:" +(a+b));
         System.out.println("difference of a and b is:" +(a-b));
         System.out.println("Multiplication of a and b is:" +(a*b));
         System.out.println("division of a and b is:" +(a/b));
         System.out.println("modulos of a and b is:" +(a%b));
         
         //2 Relational / Comparison Operators > >= < <= != ==
         //Returns boolean values True/false
           
         System.out.println(a>b);
         System.out.println(a<b);
         System.out.println(a>=b);
         System.out.println(a<=b);
         
         //3  Logical Operators && || !
       //Returns boolean values True/false
         // works between 2 boolean values
         
         boolean x=true;
         boolean y=false;
         
         System.out.println(x && y);
         System.out.println(x || y);
         System.out.println(!x);
         System.out.println(!y);
         
         boolean b1=10>20;
         System.out.println(b1);
         
         boolean b2=20>10;
         System.out.println(b2);
         
         System.out.println(b1 && b2 );
         System.out.println(b1 || b2);
         
         System.out.println((10<20 && 20>10));
         
        // Incremental and Decrement operator ++  - -
         
         
         
         
         
	}

}
