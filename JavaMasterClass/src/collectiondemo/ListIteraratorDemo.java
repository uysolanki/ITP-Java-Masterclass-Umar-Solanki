package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class ListIteraratorDemo {

	public static void main(String[] args) {
		ArrayList<String> names=new ArrayList(Arrays.asList("Alice","Ben","Chris"));
		
		ListIterator<String> itr=names.listIterator();
		
		while(itr.hasNext())
		{
			if(itr.next().length()==3)
				itr.set("Apple");
		}
		
		System.out.println(names);   //[Alice,Apple,Chris]
		
		System.out.println("----");
		
		while(itr.hasPrevious())
		{
			System.out.println(itr.previous());
		}
 
	}

}
