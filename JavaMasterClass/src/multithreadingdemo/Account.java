package multithreadingdemo;

public class Account {

	private double balance;
	
	public Account(double amount)
	{
		this.balance=amount;
	}
	
	public synchronized void withdraw(double wAmt) 
	{
		System.out.println("Son trying to withdraw "+wAmt);
		
		if(wAmt>balance)		//10000 > 5000
		{
			System.out.println("InSufficient Balance "+ balance);
			System.out.println("Son calling dad, please deposit money");
			
			try {
				wait();		//will release the lock
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println("Funds Recived , Balance "+ balance);
			balance-=wAmt;
			System.out.println("Updated Balance "+ balance);
		}
	}
	
	public synchronized void deposit(double dAmt)
	{
		balance+=dAmt;
		notify();
	}
}
