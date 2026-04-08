package schoolfeeapp;

public class Hostelite extends Student
{

	private double foodCharges;
	
	public Hostelite(int rno, String sname, String course, double baseFees,double foodCharges) {
		super(rno, sname, course, baseFees);
		this.foodCharges =foodCharges;
	}
	
	
	public double getFoodCharges() {
		return foodCharges;
	}


	public void setFoodCharges(double foodCharges) {
		this.foodCharges = foodCharges;
	}


	@Override
	public double calculateFees() {
		return this.baseFees+this.foodCharges;
	}

	@Override
	public void printFeeReceipt() {
		System.out.println("Food Charges is "+ this.foodCharges);
		System.out.println("Total Fees "+ calculateFees());
		
	}

}
