package collections_class;

import java.util.Collections;
import java.util.LinkedList;

public class example {
public static void main(String[] args) {
	LinkedList<Integer> ll=new LinkedList<Integer>();
	ll.add(40);
	ll.add(30);
	ll.add(60);
	ll.add(50);
	ll.add(70);
	System.out.println("Before sorting");
	for(int i:ll) {
		System.out.println(i);
	}
	Collections.reverse(ll);
	System.out.println("Reverse sorting");
	for(int i:ll) {
		System.out.println(i);
	}
		Collections.sort(ll);
		System.out.println("After sorting");
		for(int i : ll) {
			System.out.println(i);
		
	}
		
}
}



