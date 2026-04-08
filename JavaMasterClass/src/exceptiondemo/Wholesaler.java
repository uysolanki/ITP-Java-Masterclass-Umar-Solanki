package exceptiondemo;

import java.util.Scanner;

public class Wholesaler {

	public static void main(String[] args) {
		int quantity;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter quantity");
		quantity=sc.nextInt();
//		try
//		{
		if(quantity>=500)
			System.out.println("Order Accepted");
		else
		throw new LowQuantityException("please enter qty > 500");
//		}
//		catch(LowQuantityException ex1)
//		{
//			System.out.println(ex1.getMessage());
//		}
//		finally
//		{
//			System.out.println("Thank You!!, Visit again");
//		}

	}

}
