package grocerystore;

import java.util.Scanner;

public class GroceryStoreApp {

	public static void main(String[] args) {
		
		String items[]= {"Rice","Sugar","Wheat","Oil","Salt"};
		double prices[]= {50.0,30.0,40.0,100.0,20.0};
		int quantity[]=new int[5];
		double total[]=new double[5];
		 printMenu(items,prices);
		
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<items.length;i++)
		{
			System.out.println("Please enter quantity of " + items[i]);
			quantity[i]=sc.nextInt();
		}
				
		
		for(int i=0;i<items.length;i++)					//i
		{												//0		prices[0]   50.0	quantity[0]  2		total[0]  100
					total[i]=prices[i]*quantity[i];		//1    	prices[1]   30.0	quantity[1]  1		total[1]  30.0	
		}
		
		displayBill(items,prices,quantity,total);    //function call
		
	}

	private static void displayBill(String[] items, double[] prices, int[] quantity, double[] total) {
		double totalBill=0.0;
		double discount=0.0;
		double netPayable=0.0;
		for(int i=0;i<items.length;i++)					//totalBill			discount 		netPayable 
		{												//430				43				387
			totalBill=totalBill+total[i];
		}
		
		if(totalBill>=500)
		{
			discount=0.10*totalBill;
		}
		
		netPayable=totalBill-discount;
		
		System.out.println("==============================");
		
		System.out.println("        UMAR'S Grocery        ");
		
		System.out.println("==============================");
		
		System.out.println(String.format("%-16s %-5s %-5s %-5s", "Items","Qty","Price","Total"));
		for(int i=0;i<prices.length;i++)
		{
			 System.out.println(String.format("%-15s %-5d %7.2f %7.2f", items[i], quantity[i], prices[i], total[i]));
		}
		
		System.out.println("---------------------------------");
		System.out.println(String.format("%-20s %7.2f","Gross Amount",totalBill));
		System.out.println(String.format("%-20s %7.2f","Discount Applied",discount));
		System.out.println(String.format("%-20s %7.2f","Net Payable",netPayable));
		System.out.println("==============================");
	}

	public static void printMenu(String items[],double prices[])
	{
		System.out.println(String.format("%-15s%-10s","Item","Price"));
		for(int i=0;i<items.length;i++)
		{
			System.out.println(String.format("%-15s%-10.2f",items[i],prices[i]));
		}
	}
}
