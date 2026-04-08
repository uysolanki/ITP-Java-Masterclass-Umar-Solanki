package multithreadingdemo;

public class BankDriver {

	public static void main(String[] args) {
		Account account=new Account(5000);
		
		Son thread1=new Son(account);
		Father thread2=new Father(account);
		
		thread1.start();
		thread2.start();
	}

}
