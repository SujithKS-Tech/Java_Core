package Queue.priorityQueue;

import java.util.PriorityQueue;

public class Demo {
public static void main(String[] args) {
	PriorityQueue<Integer> pq=new PriorityQueue<Integer>();
	pq.offer(20);
	pq.add(40);
	pq.add(10);
	pq.offer(30);
	pq.add(50);
	System.out.println(pq);
	System.out.println("-----------------");
	System.out.println(pq.poll());
	System.out.println(pq);
	System.out.println(pq.remove());
	System.out.println(pq);
	System.out.println("-----------------");
	System.out.println(pq.peek());
	System.out.println(pq.element());
	System.out.println(pq);
	System.out.println("-----------------");
	System.out.println(pq.poll());
	System.out.println(pq.poll());
	System.out.println(pq.remove());
	System.out.println(pq);
	System.out.println(pq.remove());
	
	
	
	
	
}
}
