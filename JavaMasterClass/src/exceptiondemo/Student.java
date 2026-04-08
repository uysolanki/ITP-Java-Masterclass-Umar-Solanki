package exceptiondemo;

import java.util.Scanner;

public class Student {

	private int rno;
	private String studentName;
	private double per;
	
	public void acceptStudentDetails()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter roll number");	//18
		rno=sc.nextInt();
		
		System.out.println("Enter Student Name");
		studentName=sc.next();
		
		System.out.println("Enter Student Percentage");
		per=sc.nextDouble();
	}
	
	public void displayStudentDetails()
	{
		
		System.out.println("Roll number is " + rno);
		
		System.out.println("Student Name is "+ studentName);
		
		System.out.println("Student Percentage is "+ per);
	}
	
	public Student()      //NoArgsConstructor
	{
		rno=1;
		studentName="Raj";
		per=40.0;
	}
	
	public Student(int rollno,String studName,double percent)  throws Exception   
	{
		if(rollno<0 || studName==null)
			throw new Exception("Invalid Details");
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

	public void setPer(double per) {
		this.per = per;
	}
	
	
}
