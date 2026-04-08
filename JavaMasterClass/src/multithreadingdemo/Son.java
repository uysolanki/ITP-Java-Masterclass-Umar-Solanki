package multithreadingdemo;

public class Son extends Thread {

	private Account account;
	public Son(Account account)
	{
		this.account=account;
	}
	
	@Override
	public void run() {
		account.withdraw(10000);
	}
}
