package collectiondemo;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList names=new ArrayList();
		names.add("Alice");   //0
		names.add(10);        //1
		names.add(true);
		names.add(10.5);
		names.add('a');
		
		String str=(String)names.get(0);
		
		int num=(int)names.get(1);
		

		System.out.println(names);
		
		ArrayList<String> names1=new ArrayList();
		names1.add("Alice");   //0
		names1.add("Ben");
		
		String str1=names1.get(0);
	}

}
