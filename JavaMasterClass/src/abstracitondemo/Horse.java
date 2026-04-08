package abstracitondemo;

public class Horse implements Animal
{
	@Override
	public void eat()
	{
		System.out.println("Horse eats Grass");
	}
	
	@Override
	public void sleep()
	{
		System.out.println("Horse sleeps stading");
	}
	
	@Override
	public void run()
	{
		System.out.println("Horse runs fast");
	}
	
	public void race()
	{
		System.out.println("Horde race");
	}
}
