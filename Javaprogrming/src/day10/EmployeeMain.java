package day10;

public class EmployeeMain 
{

	public static void main(String[] args) 
	{
		Employee emp1=new Employee(); //Object
		emp1.eid=101;
		emp1.ename="Mokshal";
		emp1.Job="Manager";
		emp1.sal=1000000;
		emp1.display();
		
		Employee emp2=new Employee();
		emp2.eid=102;
		emp2.ename="Medasvi";
		emp2.Job="Manager";
		emp2.sal=1000000;
		emp2.display();


	}

}
