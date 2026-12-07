package Set.Linked_HashSet;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Demo1 {
	public static void main(String[] args) {
		LinkedHashSet lhs=new LinkedHashSet();
		lhs.add(10);
		lhs.add("java");
		lhs.add(false);
		lhs.add(23.1);
		lhs.add(null);
		lhs.add(10);//duplicate value
		lhs.add("java");//duplicate value
		lhs.add(null);//duplicate value
		System.out.println("size:"+lhs.size());
		for(Object o:lhs) {
			System.out.println(o);
		}
}
}
