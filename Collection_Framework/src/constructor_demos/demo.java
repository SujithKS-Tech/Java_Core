package constructor_demos;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class demo {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<Integer>();
	al.add(10);
	al.add(20);
	System.out.println("Size"+al.size());
	System.out.println("Array List Elements"+al);
	LinkedList<Integer> ll=new LinkedList<Integer>(al);
	ll.add(30);
	ll.add(40);
	System.out.println("Size"+ll.size());
	System.out.println("LinkedList Elements"+ll);
	Vector<Integer> v=new Vector<Integer>(ll);
	v.add(50);
	v.add(60);
	System.out.println("Size"+v.size());
	System.out.println("Vector Elements"+v);
	
}
}
