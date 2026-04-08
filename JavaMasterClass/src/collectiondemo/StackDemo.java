package collectiondemo;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<Integer> stack=new Stack();
		stack.add(10);
		stack.add(20);
		stack.add(30);
		stack.add(40);
		stack.push(50);
		
		System.out.println(stack.pop());  //50
		System.out.println(stack);
	}

}
