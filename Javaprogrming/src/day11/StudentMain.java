package day11;

public class StudentMain {

	public static void main(String[] args) 
	{
		//Student Std=new Student();
		
		//1 Using object reference variables
		/*Std.sid=11101;
		Std.sname="Vijay";
		Std.grade='A';
		Std.PrintStudentdata();
         */
		//2 using method
		//Std.setStudentData(10, "kumar", 'A');
		//Std.PrintStudentdata();
		
		//3 using constructor
		Student Std=new Student(500,"Lakshmi",'A');
		Std.PrintStudentdata();		
	}

}
