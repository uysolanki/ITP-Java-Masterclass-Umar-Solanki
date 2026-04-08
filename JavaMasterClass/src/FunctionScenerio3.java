import java.util.Scanner;

public class FunctionScenerio3 {

	public static void main(String[] args)		//common man
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter length");					//matter
		int length=sc.nextInt();
		
		System.out.println("Enter width");					//paneer
		int width=sc.nextInt();													//buy
		
		
		double answer=areaOfRectangle(length,width);							//call		
		System.out.println("Area of Rectangle is "+answer);						//serving					
	}

	private static double areaOfRectangle(int length, int width) {

		double result=length*width;	//vessel of the caterer	 only cooking										
		
		return result;
	}

}


//ctrl + shift + O