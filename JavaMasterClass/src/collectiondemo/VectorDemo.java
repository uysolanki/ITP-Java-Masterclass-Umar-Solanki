package collectiondemo;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		Vector<String> vector=new Vector();
		System.out.println("Capacity " +vector.capacity());
		System.out.println("Size " +vector.size());
		
		for(int i=1;i<=10;i++)
		{
			vector.add("Alice");
		}

		System.out.println("Capacity " +vector.capacity());
		System.out.println("Size " +vector.size());
		
		vector.add("Alice");
		
		System.out.println("Capacity " +vector.capacity());			//20
		System.out.println("Size " +vector.size());					//11
	}

}
