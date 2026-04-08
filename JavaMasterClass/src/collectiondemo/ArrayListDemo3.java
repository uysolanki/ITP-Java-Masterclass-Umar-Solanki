package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListDemo3 {

	public static void main(String[] args) {
		ArrayList<String> names=new ArrayList(Arrays.asList("Alice","Ben","Chris"));
		System.out.println(names);
		names.add(null);
		names.add(null);
		names.add(null);
		System.out.println(names);	
		names.add("David");
		System.out.println(names);		//[Alice, Ben, Chris, David]
		
		System.out.println("Containes " +names.contains("Virat"));  //true
		
		names.add(2,"Tom");	
		System.out.println(names);		//[Alice, Ben, Tom, Chris, David]
		
		names.remove(3)	;				//[Alice, Ben, Tom, David]
		System.out.println(names);	
		
		names.remove("Ben")	;
		System.out.println(names);		//[Alice, Tom, David]
		
		System.out.println(names.isEmpty());
		
		String str=names.get(1);
		System.out.println(str);
		
		names.clear();
		System.out.println(names.size());
		System.out.println(names.isEmpty());
		System.out.println(names);
	}

}
