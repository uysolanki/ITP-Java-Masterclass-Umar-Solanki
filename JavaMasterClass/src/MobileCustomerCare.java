//discrete values

import java.util.Scanner;

public class MobileCustomerCare {

	public static void main(String[] args) {
		System.out.println("1. English");	//call route London
		System.out.println("2. Hindi");		//call route Delhi
		System.out.println("3. Marathi");	//call route Pune
		System.out.println("0. Exit");
		Scanner ob=new Scanner(System.in);
		int choice;
		System.out.println("Enter choice");  //1,2,3
		choice=ob.nextInt();
		if(choice==1)			//is choice==1 False								//=  assignment    ==comparison
		{
			System.out.println("Call Routed to London");
		}
		
		else if(choice==2)		//is choice==2 True
		{
			System.out.println("Call Routed to Delhi");
		}
		
		else if(choice==3)
		{
			System.out.println("Call Routed to Pune");
		}
		
		else if(choice==0)
		{
			System.out.println("Thank you for using our service");
			System.exit(0);
		}
		
		
		
	}

}
