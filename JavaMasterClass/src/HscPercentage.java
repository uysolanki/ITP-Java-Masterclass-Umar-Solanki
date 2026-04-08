//Auther : Alice
//Date : 
//Title : 
//100 users 100 diff percetnages
import java.util.Scanner;

public class HscPercentage {

	public static void main(String[] args) {
		double hscPercentage;
		Scanner ob=new Scanner(System.in);
		
		System.out.println("Please enter HSC Percentage");  //23.5		comments compiler ignore
		hscPercentage=ob.nextDouble();
		
		if(hscPercentage>=70)		//is 23.5 >=70 False				
			{
			System.out.println("DIST");  
			}
		
			else if(hscPercentage>=60)			//is 23.5 >=60 False			
				{
				System.out.println("First Class");
				}
		
					else if(hscPercentage>=50)		//is 23.5 >=50 False					
						{
						System.out.println("Second Class");
						}
		
							else if(hscPercentage>=35)			//is 23.5 >=35 False				
								{
								System.out.println("Pass Class");
								}
		
									else
									{
										System.out.println("Not Pass");  //code will executed
									}	
		
		
		System.out.println("Thank You!!");

	}

}

/* greater than 70 : DIST
   greater than 60 : FC
   greater than 50 : SC
   greater than 35 : Pass Class
   less than 35 : Fail
 */
