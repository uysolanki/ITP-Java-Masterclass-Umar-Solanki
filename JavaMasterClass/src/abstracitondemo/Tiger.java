package abstracitondemo;

public abstract class Tiger implements Animal
{

	@Override
	public void eat() {
		System.out.println("Tiger eats flesh");
		
	}

	@Override
	public void sleep() {
		System.out.println("Tiger sleeps lying down");
		
	}

	

}
