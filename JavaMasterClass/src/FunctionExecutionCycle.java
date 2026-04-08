
public class FunctionExecutionCycle {

	public static void main(String[] args) {
		System.out.println("I am in main function/method");
		brazil(); //functio call is made caller func is main , main will go to sleep mode
		System.out.println("I am in finally back in main function/method");
	}

	private static void brazil() 	//waken up
	{
		System.out.println("I am in Brazil");
		argentina(); //functio call is made caller func is brazil , brazil will go to sleep mode
		System.out.println("I am in Back in Brazil");
	}

	private static void argentina() //waken up
	{
		System.out.println("I am in Argentina");
	}

}
/*
1 : "I am in main function/method
2 : I am in Brazil
3 : I am in Argentina
4 : I am in Back in Brazil
5: I am in finally back in main function/method
*/