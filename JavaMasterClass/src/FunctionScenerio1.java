import java.util.Scanner;

public class FunctionScenerio1 {

	public static void main(String[] args)		//rich man
	{
		areaOfRectangle();		//calling the function if the () is empty is known as non parameterised func

	}

	private static void areaOfRectangle()		//5 * Hotel   //function is not returning any value
	{
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter length");					//matter
		int length=sc.nextInt();
		
		System.out.println("Enter width");					//paneer
		int width=sc.nextInt();													//buy
		
		
		int result=length*width;												//cooking
		
		System.out.println("Area of Rectangle is "+result);						//serving
		
	}

}


//ctrl + shift + O