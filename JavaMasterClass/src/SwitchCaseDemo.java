import java.util.Scanner;

public class SwitchCaseDemo {

	public static void main(String[] args) {
		System.out.println("1. English");	//call route London
		System.out.println("2. Hindi");		//call route Delhi
		System.out.println("3. Marathi");	//call route Pune
		System.out.println("0. Exit");
		Scanner ob=new Scanner(System.in);
		int choice;
		System.out.println("Enter choice");  //1,2,3,0 ,7
		choice=ob.nextInt();
		
		switch(choice) //choice=6
		{
		case 1: System.out.println("Call Routed to London"); break;
		case 2: System.out.println("Call Routed to Delhi"); break;
		case 3: System.out.println("Call Routed to Pune"); break;
		case 0: System.exit(0); break;
		default: System.out.println("Invalid Input");break;
		}
		
		System.out.println("Thank you");

	}

}
