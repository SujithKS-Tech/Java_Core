package iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iterator_Example_List {
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		System.out.println(list);
		
		Iterator<Integer> itr = list.iterator();
		
		while(itr.hasNext()) {
			int element = itr.next();
			if(element == 20 || element == 40) {
				itr.remove();
			}
		}
		
		System.out.println(list);

	}

}
