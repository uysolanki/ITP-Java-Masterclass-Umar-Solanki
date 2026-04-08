package inheritance;

public class Manager extends Emp
{

	private double hra;			//total DM = 
	private double ta;
	
	public Manager()
	{
		super();		 //call the NoArgsConstructor of super clas
		this.hra=50.0;
		this.ta=30.0;
	}
	
	
	public Manager(double basicSal,String empName,double hra,double ta)
	{
		super(basicSal,empName);
		this.hra=hra;
		this.ta=ta;
	}
	
	public void displayManager()
	{
		
		System.out.println("House Rent Allowance"+this.hra);
		System.out.println("Travel Allowance "+this.ta);
		super.displayEmp();  //call to regular function
	}
	
	
	public double calculateTotalSalaryOfManager()
	{
		double result=super.getBasicSal()+this.ta+this.hra;
		return result;
		
	}
	
	
}
