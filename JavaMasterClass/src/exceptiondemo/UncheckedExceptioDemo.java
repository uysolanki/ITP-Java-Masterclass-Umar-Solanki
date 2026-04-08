package exceptiondemo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedExceptioDemo {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	try
	{
	System.out.println("Enter Numerator");		
	int num=sc.nextInt();   // chances InputMismatchException
	
	System.out.println("Enter Denominator");
	int den=sc.nextInt();						
	
	double result=num/den;			// chances ArithmeticException	
									
	System.out.println(result);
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
