import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		
		int age; 
		
		Scanner ob=new Scanner(System.in);
		
		System.out.println("Enter you age");  //21 25  //accept  value from the user
		age=ob.nextInt();
		
		if(age>=18)	//true   false
		{
			System.out.println("Adult");
		}
		else
		{
			System.out.println("Minor");
		}
		
		
		System.out.println("Thank You!!");
	}

}
