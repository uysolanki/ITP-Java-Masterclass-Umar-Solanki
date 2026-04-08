
public class WhileLoopDemo {

	public static void main(String[] args) {
		System.out.println("Alice");		//task
		
		int i=5;		//initialisation 
		
		while(i>=1)	//condition		true loop execute  
		{						//	false loop terminate
			System.out.println(i);		//task
			
			i=i-2;		//increment
		}
	}

}


//dry run
//i										//output
//5		is 5>=1 true 					5
//3     is 3>=1 true					3
//1     is 1>=1 true					1
//-1    is -1>=1 false