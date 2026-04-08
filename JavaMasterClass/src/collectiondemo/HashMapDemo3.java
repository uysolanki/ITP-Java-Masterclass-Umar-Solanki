package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class HashMapDemo3 {

	public static void main(String[] args) {
		HashMap<String,Integer> hashmap=new HashMap();
		
		ArrayList<Integer> numbers=new ArrayList(Arrays.asList(1,2,3,4,5));
		hashmap.put("odd", 0);
		hashmap.put("even", 0);
		
		for(int num:numbers)				//num
		{									//3
			
			if(num%2==1)	//even
			{
				int value=hashmap.get("odd");
				value++;
				hashmap.put("odd", value);
			}
			else
			{
				int value=hashmap.get("even");
				value++;
				hashmap.put("even", value);
			}
			
		}
		
		System.out.println(hashmap);
	}

}
