package ArrayList;

import java.util.ArrayList;

public class Collection_methods {
public static void main(String[] args) {
	ArrayList anotherlist=new ArrayList();
	anotherlist.add(40);
	anotherlist.add(50);
	
	ArrayList al=new ArrayList();
	al.add(10);
	al.add(20);
	al.add(30);
	
	System.out.println("Size"+al.size()); 
	
	System.out.println("--------------------");
	System.out.println("Initial Elements in List"+al);
	al.addAll(anotherlist);
	
	System.out.println("--------------------");
	System.out.println("Updated Elements in List"+al);
	al.remove(Integer.valueOf(20));
	System.out.println("--------------------");
	System.out.println("Elements in list after Removal : " + al);

	System.out.println("----------------");

	System.out.println("Contains Element 10 : " + al.contains(10)); // true
	System.out.println("Contains All Elements from AnotherList : " + al.containsAll(anotherlist));

	System.out.println("----------------");

	System.out.println("Is the List Empty : " + al.isEmpty());

	al.clear();

	System.out.println("Is the List Empty after clear() : " + al.isEmpty());

	System.out.println("----------------");
}
}
