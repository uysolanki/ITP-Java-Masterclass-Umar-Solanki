package collectiondemo;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class PrirotyQueueDemo {

	public static void main(String[] args) {
//		PriorityQueue<Integer> pqueue=new PriorityQueue<Integer>(Arrays.asList(1,4,9,5,3));
//		System.out.println(pqueue);
//
//		System.out.println(pqueue.remove());
//		System.out.println(pqueue);
//		
//		System.out.println(pqueue.remove());
//		System.out.println(pqueue);
		
		
		PriorityQueue<Integer> pqueue1=new PriorityQueue<Integer>(Collections.reverseOrder());
		pqueue1.addAll(Arrays.asList(1,4,9,5,3));
		
		System.out.println(pqueue1.remove());
		System.out.println(pqueue1);
	}

}
