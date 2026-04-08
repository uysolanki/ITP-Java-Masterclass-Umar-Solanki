package schoolfeeapp;

public abstract class Student implements FeeOperation
{

	protected int rno;
	protected String sname;
	protected String course;
	protected double baseFees;
	
	public Student() {}
	public Student(int rno, String sname, String course, double baseFees) {
		this.rno = rno;
		this.sname = sname;
		this.course = course;
		this.baseFees = baseFees;
	}
	public int getRno() {
		return rno;
	}
	public void setRno(int rno) {
		this.rno = rno;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getBaseFees() {
		return baseFees;
	}
	public void setBaseFees(double baseFees) {
		this.baseFees = baseFees;
	}
	
	public void displayStudentDetails()
	{
//		System.out.println("Roll Number  is  : "+this.rno);
//		System.out.println("Student Name  is  : "+this.sname);
//		System.out.println("Student Course  is  : "+this.course);
//		System.out.println("Base fees is  : "+this.baseFees);
		
		System.out.println(String.format("%s","                  Fee Receipt               "));
		System.out.println(String.format("%s","--------------------------------------------"));
		System.out.println(String.format("%-37s %-7d","Rno :",this.rno));
		System.out.println(String.format("%-37s %-15s","Student Name :",this.sname));
		System.out.println(String.format("%-37s %-15s","Student Course :",this.course));
		System.out.println(String.format("%-37s %-15.2f","Base fees is :",this.baseFees));
	}
	
	public double applyDiscount(double percentage)	//10.0
	{
		return (calculateFees()*(percentage/100));
	}
	
	public double applyDiscount(double flatAmount,boolean flat)	//10.0
	{
		return (flatAmount);
	}

}
