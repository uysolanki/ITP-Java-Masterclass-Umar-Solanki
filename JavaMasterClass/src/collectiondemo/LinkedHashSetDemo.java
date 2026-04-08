package collectiondemo;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		Set<String> names= new LinkedHashSet();   //upcasting
		
		names.add("Alice");
		names.add("Ben");
		names.add("Tom");
		names.add("Chris");
		names.add("Frank");
		names.add("David");
	
		
		System.out.println(names);
		
		
	}

}
