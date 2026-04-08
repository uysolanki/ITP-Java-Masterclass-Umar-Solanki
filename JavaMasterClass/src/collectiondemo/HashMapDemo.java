package collectiondemo;

import java.util.HashMap;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<String,Double> hashmap=new HashMap();
		
		hashmap.put("Alice", 800.0);
		hashmap.put("Ben", 900.0);
		hashmap.put("Chris", 600.0);
		
		System.out.println(hashmap);
		
		hashmap.put("Ben",1100.0);

		double sum=0;
		for(Entry<String,Double> singleRecord:hashmap.entrySet())
		{
			sum+=singleRecord.getValue();
		}
		
		System.out.println(sum);
		
		
	}

}
