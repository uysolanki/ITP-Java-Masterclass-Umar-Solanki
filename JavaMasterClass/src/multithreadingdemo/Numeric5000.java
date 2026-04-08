package multithreadingdemo;

public class Numeric5000 extends Thread {
	public Numeric5000(String threadName)
	{
		super(threadName);
	}
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		for (int i = 50; i <= 60; i++) // start to end
		{
			System.out.println("\t" + i);
			try 
			{
				Thread.sleep(1000);
			} catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
		}
	}
}
