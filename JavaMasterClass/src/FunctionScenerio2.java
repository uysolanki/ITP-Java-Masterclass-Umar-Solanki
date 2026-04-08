import java.util.Scanner;

public class FunctionScenerio2 {

	public static void main(String[] args)		//common man
	{
		double answer=areaOfRect();		//calling the function   answer is vessel of common man
		System.out.println("Area of Rectangle is "+answer);						//serving
	}

	private static double areaOfRect()		//honest caterer   //function is not returning any value
	{
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter length");					//matter
		int length=sc.nextInt();
		
		System.out.println("Enter width");					//paneer
		int width=sc.nextInt();													//buy
		
		
		double result=length*width;	//vessel of the caterer											//cooking
		
		return result;
		
	}

}


//ctrl + shift + O