package iterator;

import java.util.Iterator;

import java.util.LinkedHashSet;
import java.util.Set;

public class Iterator_set_Example {
	public static void main(String[] args) {

		Set<String> names = new LinkedHashSet<String>();
		
		names.add("Adam");
		names.add("Peter");
		names.add("Charles");
		names.add("James");
		names.add("Ben");
		
		System.out.println(names);
		
		Iterator<String> itr = names.iterator();
		
		while(itr.hasNext()) {
			String element = itr.next();
			if(element == "Peter" || element == "James") {
				itr.remove();
			}
		}
		
		System.out.println(names);

	
	}

}
