package java8features;

public interface Shape {

		void area();
		void perimeter();
		
		default void sampleDefault1()
		{
			System.out.println("Welcome");
		}
		
		default void sampleDefault2()
		{
			System.out.println("to Java Masterclass");
		}
		
		
		
		
}
