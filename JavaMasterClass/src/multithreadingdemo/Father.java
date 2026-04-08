package multithreadingdemo;

public class Father extends Thread {
	
	private Account account;
	
	public Father(Account account) {
		this.account=account;
	}

	@Override
	public void run() {
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		account.deposit(8000);

	}
}
