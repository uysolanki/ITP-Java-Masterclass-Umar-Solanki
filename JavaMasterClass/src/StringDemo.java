import java.util.Scanner;

public class StringDemo {

	public static void main(String[] args) {
		//1. String literal
		String name="Virat";
		
		//2. String Object
		String name1=new String("Virat");
		
		//3. char Array
		
		char arr[]= {'V','i','r','a','t'};
		String name2=new String(arr);
		
		System.out.println(name);
		System.out.println(name1);
		System.out.println(name2);
		
		
		//join / merge 2 string
		//1. + operator
		
		String name3="Virat" + "Kohli";
		System.out.println(name3);
		
		//2 predefined String methods concat()
		
		String name4="Rohit".concat("Sharma");
		System.out.println(name4);
		
		String name5="Rohit".concat(" ").concat("Sharma");
		System.out.println(name5);
		
	

	}

}
