package multithreadingdemo;

public class Numeric2000 implements Runnable
{
	
	@Override
	public void run() {
		for (int i = 2000; i <= 3000; i++) // start to end
		{
			System.out.println("\t\t" + i);
		}
		
	}

}
