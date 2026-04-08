package polymorphismdemo;

public class OverloadingDriverApp {

	public static void main(String[] args) {
		Shape shape=new Shape();
		shape.areaOfCircle(5);  //bind to the function which has code of area of circle
		shape.areaOfRectangle(5,10);//bind to the function which has code of area of rectangle
		
		
		int ans =10+20;
		System.out.println(ans);
		
		String fullname ="Virat" + "Kohli";
		System.out.println(fullname);
	}

}
