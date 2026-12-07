package ArrayList;

import java.util.ArrayList;

//Adding heterogeneous Data in ArrayList
public class Demo {
	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(10);
		al.add("Java");
		al.add(78.5);
		al.add('A');
		al.add(false);
		al.add(null);
		
		System.out.println(al.size());
		System.out.println(al);
	}

}
