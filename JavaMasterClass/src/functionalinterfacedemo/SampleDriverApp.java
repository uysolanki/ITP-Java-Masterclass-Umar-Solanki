package functionalinterfacedemo;

public class SampleDriverApp {

	public static void main(String[] args) {
//		Sample sample1=new SampleImpl();
//		sample1.greet();
//		
		
//		Sample sample2=  (city,name)-> System.out.println("Welcome to  "+city + " " +name);
//		sample2.greet("Delhi","Raj");
//		
//
//		Shape shape=(radius)-> 3.14*radius*radius;
//		double result=shape.area(5);
//		System.out.println("Area of Circle is "+result);
		
//		Factorial factorial1=(num)->{
//			
//			int fact=1;
//			for(int i=1;i<=num;i++)
//			{
//				fact=fact*i;
//			}
//			
//			return fact;
//		};
//		
//		System.out.println(factorial1.getFactorial(5));
		
		//System.out.println(myFactorial(4));
		
		Factorial factorial1=SampleDriverApp::myFactorial;
	}
	
	
	public static int myFactorial(int num)
	{
		int fact=1;
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		
		return fact;
	}

}
