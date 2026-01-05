package day11;

public class GreetingsMainClass 
{

	public static void main(String[] args) 
	{
		Greetings gr=new Greetings();
		gr.m1();  //1
		String s=gr.m2();    //2
		System.out.println(s);
		gr.m3("Medasvi");   //3
		String var=gr.m4("Mokshal");
		System.out.println(var);  //4
			
	}

}
