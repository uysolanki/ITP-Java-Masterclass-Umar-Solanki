package collectiondemo;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		Set<String> names= new TreeSet();   //upcasting
		
		names.add("Alice");
		names.add("Ben");
		names.add("Tom");
		names.add("Chris");
		names.add("Frank");
		names.add("David");
	
		
		System.out.println(names);
		
		
	}

}
