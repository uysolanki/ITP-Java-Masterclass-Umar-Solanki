package collectiondemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class HashMapDemo5 {

	public static void main(String[] args) {
		String sentance="one two three one two two three one four five";
		HashMap<String,Integer> hashmap=new HashMap();
		
		String words[]=sentance.split(" ");
		System.out.println(Arrays.toString(words));
		
		for(String word:words)		//word
		{							//one
			hashmap.put(word, hashmap.getOrDefault(word, 0)+1);
		}
		
		System.out.println(hashmap);
	}

}
