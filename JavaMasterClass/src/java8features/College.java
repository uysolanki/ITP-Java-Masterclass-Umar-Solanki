package java8features;

public interface College {
	
	void abstractDemo1();
	void abstractDemo2();
	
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
