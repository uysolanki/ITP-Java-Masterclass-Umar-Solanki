package staticdemo;

import java.util.Scanner;


public class Student {

	private int rno;									//non static  --> instance variable/scope   --> this
	private String studentName;							//non static  --> instance variable/scope
	private double per;									//non static  --> instance variable/scope
	static String collegeName;		//static  --> class variable/class scope    -->className
	static int strength;								//static  --> class variable/class scope
	
	static
	{
		collegeName="Fergusson";
		strength=100;
	}
		
	public void acceptStudentDetails()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter roll number");	//18
		this.rno=sc.nextInt();
		
		System.out.println("Enter Student Name");
		this.studentName=sc.next();
		
		System.out.println("Enter Student Percentage");
		this.per=sc.nextDouble();
	}
	
	public void displayStudentDetails()		//non static
	{
		
		System.out.println("Roll number is " + this.rno);
		
		System.out.println("Student Name is "+ this.studentName);
		
		System.out.println("Student Percentage is "+ this.per);
	}
	
	public Student()      //NoArgsConstructor
	{
		rno=1;
		studentName="Raj";
		per=40.0;
	}
	
	public Student(int rollno,String studName,double percent)      //AllArgsConstructor
	{
		rno=rollno;
		studentName=studName;
		per=percent;
	}
	
	public Student(Student stud)      //Copy Constructor
	{
		rno=stud.rno;
		studentName=stud.studentName;
		per=stud.per;
	}

	public int getRno() {
		return rno;
	}

	public void setRno(int rno) {
		this.rno = rno;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public double getPer() {
		return per;
	}

	public void setPer(double per)	//non static
	{
		this.per = per;
	}
	
	public static void displayCollegeName()
	{
		System.out.println("College name is "+Student.collegeName);
		displayclassStrength();
	}
	
	public static void displayclassStrength()
	{
		System.out.println("Total Students in class is  "+Student.strength);
	}
	
}
