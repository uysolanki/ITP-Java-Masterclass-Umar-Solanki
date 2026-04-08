package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		ArrayList<Integer> numbers=new ArrayList(Arrays.asList(10,20,30,40,50));
		System.out.println(numbers);
		
		int sum=0;
		for(int i=0;i<numbers.size();i++)
		{
			sum+=numbers.get(i);
		}
		
		System.out.println(sum);
		
		double avg=sum/numbers.size();
		System.out.println(avg);
		
	}

}
