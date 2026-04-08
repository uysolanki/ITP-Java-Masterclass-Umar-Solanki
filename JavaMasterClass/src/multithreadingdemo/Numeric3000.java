package multithreadingdemo;

public class Numeric3000 implements Runnable
{

	@Override
	public void run() {
		for (int i = 3000; i <= 4000; i++) // start to end
		{
			System.out.println("\t" + i);
		}
		
	}

}
