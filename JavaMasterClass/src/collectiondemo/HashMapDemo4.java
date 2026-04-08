package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class HashMapDemo4 {

	public static void main(String[] args) {
		HashMap<String,Integer> hashmap=new HashMap();
		
		ArrayList<Integer> numbers=new ArrayList(Arrays.asList(1,2,3,4,5));
		
		for(int num:numbers)				//num
		{									//1
			if(num%2==1)	//even
				hashmap.put("odd", hashmap.getOrDefault("odd", 0)+1);
			else
				hashmap.put("even", hashmap.getOrDefault("even", 0)+1);
			
		}
		
		System.out.println(hashmap);
	}

}
