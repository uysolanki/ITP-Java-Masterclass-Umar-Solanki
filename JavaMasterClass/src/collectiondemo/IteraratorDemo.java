package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class IteraratorDemo {

	public static void main(String[] args) {
		ArrayList<String> names=new ArrayList(Arrays.asList("Alice","Ben","Chris"));
		
		Iterator<String> itr=names.iterator();
		
		while(itr.hasNext())
		{
			if(itr.next().length()==3)
				itr.remove();
		}
		
		System.out.println(names);   //[Alice,Chris]
 
	}

}
