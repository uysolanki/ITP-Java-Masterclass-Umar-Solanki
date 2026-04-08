package exceptiondemo;

public class FinallyDemo {

	public static void main(String[] args) {

		int result=divide();
		System.out.println(result);

	}

	private static int divide() {
		int num=10;
		int den=0;
		try
		{
		double result=num/den;
		return 1;
		}
		catch(ArithmeticException ex1)
		{
		return 2;	
		}
		finally
		{
		return 3;	
		}
	}

}
