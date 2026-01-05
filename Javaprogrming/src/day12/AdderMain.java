package day12;

public class AdderMain 
{

	public static void main(String[] args) 
	{
		Adder addobject=new Adder();
		addobject.sum();            //1
		addobject.sum(500, 600);   //2
		addobject.sum(5.5, 4);    //3
		addobject.sum(6, 9.7);   //4
		addobject.sum(7, 7, 9); //5
		//addobject.sum(5.5,5.5,5.5);//Invalid
	}

}
