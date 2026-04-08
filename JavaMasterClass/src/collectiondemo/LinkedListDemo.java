package collectiondemo;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<String> names=new LinkedList();
		names.add("Alice");   //0
		names.add("Ben");     //1
		names.add("Chris");   //2
		names.add("David");   //3
		
		
		System.out.println(names.peekFirst());  //Alice
		System.out.println(names);
		System.out.println(names.peekLast());   //David
		System.out.println(names);
		
		System.out.println(names.pollFirst());
		System.out.println(names);
		

	}

}
