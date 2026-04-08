package multithreadingdemo;

public class Numeric1000 extends Thread
{

	public Numeric1000(String threadName)
	{
		super(threadName);
	}
@Override
public void run() {
	System.out.println(Thread.currentThread().getName());
	for(int i=10;i<=20;i++)           
	{
		System.out.println(i);
		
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
