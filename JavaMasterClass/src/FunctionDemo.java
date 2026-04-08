
public class FunctionDemo {

	public static void main(String[] args) {
	
		greet("Rahul");	//Arguements
		greet("Virat");	
		
		//int r=;
		areaOfCircle(5);				//funtion call - actual parameter
		areaOfCircle(17);
	}
	
	
	public static void greet(String name)
	{
		System.out.println("Welcome, "+name);
	}
	
	public static void areaOfCircle(int radius)	//function defination also known function body
	{											//formal parameter
		System.out.println(3.14*radius*radius);
	}

}
