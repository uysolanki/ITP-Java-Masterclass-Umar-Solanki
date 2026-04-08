package collectiondemo;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		Set<String> names= new HashSet();   //upcasting
		
		names.add("Alice");
		names.add("Ben");
		names.add("Chris");
		names.add("David");
		names.add(null);
		names.add(null);
		names.add(null);
		
		System.out.println(names);
		
		
	}

}
