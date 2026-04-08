package inheritance;

public class DriverApp1 {

	public static void main(String[] args) {
		Manager mg1=new Manager(); //Noargs
		mg1.displayManager();
		
		Manager mg2=new Manager(990.0,"Tom",200.0,250.0); //Noargs
		mg2.displayManager();
		
		System.out.println("Total Salary is " + mg2.calculateTotalSalaryOfManager());
	}

}
