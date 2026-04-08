package streamapidemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReduceDemo {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList(Arrays.asList(1,12,3,4,5));
		
		//Find the sum of all numbers		ans=15
//		int sum=numbers.stream().reduce(0,(acc,num)->acc+num);
//		System.out.println(sum);
		
//		int max=numbers.stream().reduce(Integer::max).orElse(0);
//		System.out.println(max);
		
		List<String> months=new ArrayList(Arrays.asList("January","February","March","April","May","June","July","August","September","October","November","December"));
		String combined=months.stream().reduce("",(acc,num)->acc+ " " +num);
		System.out.println(combined);
		
	}

}

//"JanuaryFebruaryMarch...December"

//acc			num
//0				1
//1				2
//3				3
//6				4
//10			5
//15