import java.util.Scanner;

public class ArrayDemo2D {									//outer loop will increment once
															//inner loop will go from start to end
	public static void main(String[] args) {
		int matrix[][]=new int[3][3];
		
		Scanner ob=new Scanner(System.in);
				//i<=2
		for(int i=0;i<3;i++)	//rows							//i				j
		{														//0				0
			for(int j=0;j<3;j++)	//rows						//0				1				
			{													//0				2
				System.out.println("enter a number");			//1				0
				matrix[i][j]=ob.nextInt();						//				1
			}													//				2
		}
	
	
		for(int i=0;i<3;i++)	//rows							//i				j
		{														//0				0
			for(int j=0;j<3;j++)	//rows						//0				1				
			{													//0				2
				System.out.print(matrix[i][j]+ "  ");						//				1
			}	
			System.out.println("");	//				2
		}
	
		int sum=0;
		for(int i=0;i<3;i++)	
		{													
			for(int j=0;j<3;j++)					
			{													
			sum=sum+matrix[i][j];						
			}					
		}
		
		System.out.println("Sum of All elements in Array is "+sum);
		
		int sumDiagonal=0;
		for(int i=0;i<3;i++)	
		{													
			for(int j=0;j<3;j++)					
			{	
				if(i==j)
				{
					//sumDiagonal=sumDiagonal+matrix[i][j];
					sumDiagonal+=matrix[i][j];
				}
			}					
		}
		System.out.println("Sum of  Diagonal elements in Array is "+sumDiagonal);
		
	}															
																//				1
}																//				2
