package day15;

public class Animal 
{
 String colour="White";

void eat()
{
	System.out.println("eating....");
}
}



 class Dog extends Animal
{
	 String colour="Black";
     void colourdisplay()
     {
    	 System.out.println(super.colour);
    	 
     }
     void eat()
	 {
	    //System.out.println("Eating bread"); 
	    super.eat();
	 }
}
