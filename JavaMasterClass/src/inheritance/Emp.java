package inheritance;

public class Emp {
	protected double basicSal;
	protected String empName;
	
	public Emp() {
		this.basicSal = 100.0;
		this.empName = "Alice";
	}
	
	
	
	public Emp(double basicSal, String empName) {
		this.basicSal = basicSal;
		this.empName = empName;
	}
	
	public void displayEmp()
	{
		System.out.println("Emp name "+this.empName);
		System.out.println("Basic Sal "+this.basicSal);
	}



	public double getBasicSal() {
		return basicSal;
	}

	
}
