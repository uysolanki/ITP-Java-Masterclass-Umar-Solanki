package polymorphismdemo;

public class Abhishek extends Amitabh
{
	public void car()
	{
		System.out.println("Audi");
	}
	
	@Override  //annotation
	public void home()
	{
		System.out.println("New Jalsa");
	}
	
	
}
