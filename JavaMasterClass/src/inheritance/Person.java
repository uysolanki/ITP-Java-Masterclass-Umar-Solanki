package inheritance;

import java.util.Scanner;

public class Person {
		protected int ano;
		protected String name;
		protected int age;
		
		public void acceptPerson()
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter adhar number");	//18
			this.ano=sc.nextInt();
			
			System.out.println("Enter Person Name");
			this.name=sc.next();
			
			System.out.println("Enter Person age");
			this.age=sc.nextInt();
		}
		
		public void displayPerson()		//non static
		{
			
			System.out.println("Adhar number is " + this.ano);
			
			System.out.println("Name is "+ this.name);
			
			System.out.println("Age is "+ this.age);
		}

}
