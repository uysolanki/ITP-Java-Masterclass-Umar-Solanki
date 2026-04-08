package exceptiondemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CheckedExceptioDemo {
public static void main(String[] args) {
	
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	
	try
	{
	System.out.println("Enter Numerator");		
	int num=Integer.parseInt(br.readLine());  // chances InputMismatchException
	
	System.out.println("Enter Denominator");		
	int den=Integer.parseInt(br.readLine()); 						
	
	double result=num/den;			// chances ArithmeticException	
									
	System.out.println(result);
	}
	catch(IOException ex1)
	{
		
	}
	
	
}
}
