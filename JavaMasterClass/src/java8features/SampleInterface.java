package java8features;

@FunctionalInterface
public interface SampleInterface {
	
	void display();

	default void defaultDemo1()
	{
		System.out.println("Hii");
	}

	default void defaultDemo2()
	{
		System.out.println("Byee");
	}
	
	static void staticDemo1()
	{
		System.out.println("Welcome");
	}
	
	static void staticDemo2()
	{
		System.out.println("GoodBye");
	}

}
