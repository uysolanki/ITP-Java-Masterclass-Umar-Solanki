package schoolfeeapp;

public class DriverApp {

	public static void main(String[] args) {
		double discount=0;
		Student stud1=new DayScholar(101, "Alice", "Btech", 80000, 10000);
		Student stud2=new Hostelite(102, "Ben", "BCS", 40000,20000);
		
		Student batch[]=new Student[2];
		
		
		stud1.displayStudentDetails();
		stud1.printFeeReceipt();
		discount=stud1.applyDiscount(10.0);	//90000 - 9000
		
//		System.out.println("Discount (10%) "+ discount);
//		System.out.println("Net Payable "+ (stud1.calculateFees()-discount));
		
		System.out.println(String.format("%-37s %-15.2f","10% Discount Applied : ",discount));
		System.out.println(String.format("%-37s %-15.2f","Total Payable : ",(stud1.calculateFees()-discount)));
		
		
		System.out.print("\n=======================================\n");
		stud2.displayStudentDetails();
		stud2.printFeeReceipt();
		
		discount=stud2.applyDiscount(5000.0,true);	//90000 - 9000
//		System.out.println("Flat Discount  "+ discount);
//		System.out.println("Net Payable "+ (stud2.calculateFees()-discount));
		
		System.out.println(String.format("%-37s %-15.2f","Flat 5000 Rs Discount Applied : ",discount));
		System.out.println(String.format("%-37s %-15.2f","Total Payable : ",(stud2.calculateFees()-discount)));
		
	}

}
