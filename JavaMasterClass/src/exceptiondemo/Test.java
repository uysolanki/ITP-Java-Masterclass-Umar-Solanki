package exceptiondemo;

public class Test {
public static void main(String[] args) {
	
	System.out.println("Hi");
	
	int num=10;
	int den=2;
	
	try
	{
	double result=num/den;			
									//remaining part of try block will be skipped
	System.out.println(result);
	}
	catch(ArithmeticException ex1)
	{
		System.out.println("Please enter valid deniminator");
	}
	
	finally  //cleanup
	{
	System.out.println("Hiiiiiiii");
	}
}
}
