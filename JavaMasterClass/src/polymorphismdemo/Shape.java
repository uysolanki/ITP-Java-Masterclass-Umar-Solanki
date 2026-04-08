package polymorphismdemo;

public class Shape {

		public void areaOfCircle(int radius)
		{
			double result=3.14*radius*radius;
			System.out.println("Area of Circle is "+result);
		}
		
		public void areaOfRectangle(int length,int width)
		{
			double result=length*width;
			System.out.println("Area of Rectangle is "+result);
		}
		
		public void areaOfCircle(double radius)
		{
			double result=3.14*radius*radius;
			System.out.println("Area of Circle is "+result);
		}
	
}
