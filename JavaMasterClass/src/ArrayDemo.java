import java.util.Scanner;

public class ArrayDemo {

	public static void main(String[] args) {
		int marks[]=new int[5];	  //declaring an array   size = 5 type =5
		
		Scanner ob=new Scanner(System.in);
		
		System.out.println("Enter marks for 5 subjects");	//76 86 96 56 78
		
		for(int i=0;i<marks.length;i++)
		{
			marks[i]=ob.nextInt();
		}
		
		
	
		for(int i=0;i<marks.length;i++)
		{
			System.out.println(marks[i]);
		}
		
		int total=0;
		
		for(int i=0;i<marks.length;i++)
		{
			total=total+marks[i];
		}
		
		System.out.println("Total Marks is " +total);
		
		double percentage = total/5;
		System.out.println("Percentage Marks is " +percentage);
	}

}
