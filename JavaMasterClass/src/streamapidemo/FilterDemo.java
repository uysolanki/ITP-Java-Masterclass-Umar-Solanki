package streamapidemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FilterDemo {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList(Arrays.asList(7,12,3,4,5));
		
		//Print even numbers
		//numbers.stream().filter(num->num%2==0).forEach(System.out::println);

		//Count how many numbers are > 3 
//		long count=numbers.stream().filter(num->num>3).count();
//		System.out.println(count);
		
		
		List<String> months=new ArrayList(Arrays.asList("January","February","March","April","May","June","July","August","September","October","November","December"));
//		months.stream().filter(mon->mon.startsWith("J")).map(mon->mon.toUpperCase()).forEach(System.out::println);
	
	
		//months.stream().filter(mon->mon.length()>5).forEach(System.out::println);
		
		long monCountEndWithY= months.stream().filter(mon->mon.endsWith("y")).count();
		System.out.println(monCountEndWithY);
	}

}
