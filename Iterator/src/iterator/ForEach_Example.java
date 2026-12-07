package iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ForEach_Example {
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		
		System.out.println(list);
		
		for(Integer i : list) {
			if(i == 20 || i == 40) {
				list.remove(i);
		}
		}
		System.out.println(list);

	}

}

