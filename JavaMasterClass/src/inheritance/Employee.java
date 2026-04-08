package inheritance;

import java.util.Scanner;

public class Employee extends Person
{

	int eno;
	String designation;
	double salary;
	
	public void acceptEmployee()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter emp number");	//18
		this.eno=sc.nextInt();
		
		System.out.println("Enter emp designation ");
		this.designation=sc.next();
		
		System.out.println("Enter emp salary");
		this.salary=sc.nextDouble();
	}
	
	public void displayEmployee()		//non static
	{
		
		System.out.println("Employee number is " + this.eno);
		
		System.out.println("Designation is "+ this.designation);
		
		System.out.println("Salary is "+ this.salary);
	}
}
