package exceptiondemo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MultipleCatchBlock {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	try
	{
	System.out.println("Enter Numerator");		
	int num=sc.nextInt();
	
	System.out.println("Enter Denominator");
	int den=sc.nextInt();						
	
	String name=null;
	System.out.println(name.length()); //remaining part of try block will be skipped
	
	double result=num/den;			
									
	System.out.println(result);
	}
	catch(ArithmeticException ex1)
	{
		System.out.println("Please enter valid deniminator");
	}
	catch(InputMismatchException ex2)
	{
		System.out.println("Please enter valid integer value");
	}
	catch(Exception ex3)
	{
		System.out.println("Some Exception occured");
	}
	
	finally  //cleanup
	{
	System.out.println("Thank You! Visit Again!!");
	}
}
}
