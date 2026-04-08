package exceptiondemo;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ThrowsDemo {
public static void main(String[] args) 	//caller university
{
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter Numerator");		
	int num=sc.nextInt();
	
	System.out.println("Enter Denominator");
	int den=sc.nextInt();						
	try
	{
	double result=divide(num,den);
	System.out.println(result);
	}
	catch(ArithmeticException ex1)
	{
	System.out.println("Please enter valid deniminator");
	}
	finally  //cleanup
	{
	System.out.println("Thank You! Visit Again!!");
	}
}

private static double divide(int num,int den) 	throws ArithmeticException
{
	return num/den;										
}
}
