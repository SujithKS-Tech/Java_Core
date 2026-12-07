package stack;

import java.util.Stack;

public class Demo {
public static void main(String[] args) {
	Stack<Integer> ages=new Stack<Integer>();
	
	ages.add(10);
	ages.push(20);
	ages.add(30);
	ages.push(40);
	ages.push(50);
	System.out.println("Elements in Stack"+ages);
	System.out.println(ages.peek());
	System.out.println("Elements in Stack"+ages);
	System.out.println(ages.pop());
	System.out.println(ages.pop());
	System.out.println("Elements in Stack"+ages);
	System.out.println(ages.empty());
	System.out.println("Position of Element:"+ages.search(20));
	
}
}
