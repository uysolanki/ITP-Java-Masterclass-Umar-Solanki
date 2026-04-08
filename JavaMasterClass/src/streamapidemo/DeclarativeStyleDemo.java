package streamapidemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DeclarativeStyleDemo {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList(Arrays.asList(7,2,3,4,5));
		//Convert each number to its square and print
		//numbers.stream().map(num->num*num).forEach(num->System.out.println(num));
			//[1,2,3,4,5]=>[1,4,9,16,25]=>		//num
		
		//numbers.stream().map(DeclarativeStyleDemo::findSquare).forEach(num->System.out.println(num));
		
		numbers.stream().map(DeclarativeStyleDemo::findSquare).forEach(DeclarativeStyleDemo::display);
		
		
		// Convert each number to its square and collect in List
		
		List<Integer> doubledNumbers=numbers.stream().map(num->num*2).collect(Collectors.toList());
		System.out.println(doubledNumbers);
		
		//Multiply all numbers by 10 and collect in List
		List<Integer> multiplyBy10=numbers
				.stream()
				.map(num->num*10)
				.collect(Collectors.toList());
		System.out.println(multiplyBy10);
		
		//display factorial of each number
		
//		numbers
//		.stream()
//		.map(num->{
//			int fact=1;
//			for(int i=1;i<=num;i++)
//			{
//				fact=fact*i;
//			}
//			
//			return fact;
//		}).forEach(num->System.out.println(num));
//		
		
//		numbers
//		.stream()
//		.map(DeclarativeStyleDemo::getFactorial).forEach(num->System.out.println(num));
		
//		numbers
//		.stream()
//		.map(DeclarativeStyleDemo::getFactorial).forEach(System.out::println);
//		
		
		List<String> months=new ArrayList(Arrays.asList("January","February","March","April","May","June","July","August","September","October","November","December"));
		
		// Convert all month names to uppercase and print it
		months.stream().map(mon->mon.toUpperCase()).forEach(num->System.out.println(num));
	}											
												
	
	
	public static int findSquare(int n)
	{
		return n*n;
	}
	
	public static void display(int n)
	{
		System.out.println(n);
	}
	
	public static int getFactorial(int num)
	{
		int fact=1;
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		
		return fact;
	}
}												
