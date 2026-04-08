package collectiondemo;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {

	public static void main(String[] args) {
		HashMap<String,Double> hashmap=new LinkedHashMap();
		
		hashmap.put("Alice", 800.0);
		hashmap.put("Ben", 900.0);
		hashmap.put("Tom", 1000.0);
		hashmap.put("Frank", 900.0);
		hashmap.put("Chris", 600.0);
		
		System.out.println(hashmap);
		
	
		
		
	}

}
