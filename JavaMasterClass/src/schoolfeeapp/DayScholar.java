package schoolfeeapp;

public class DayScholar extends Student {
	
	private double busFare;
	

	public DayScholar(int rno, String sname, String course, double baseFees,double busFare) {
		super(rno, sname, course, baseFees);
		this.busFare = busFare;
	}
	
	

	public double getBusFare() {
		return busFare;
	}



	public void setBusFare(double busFare) {
		this.busFare = busFare;
	}



	@Override
	public double calculateFees() {
		return this.baseFees+this.busFare;
	}

	@Override
	public void printFeeReceipt() {
		System.out.println("Bus Fare is "+ this.busFare);
		System.out.println("Total Fees "+ calculateFees());
		
	}

}
