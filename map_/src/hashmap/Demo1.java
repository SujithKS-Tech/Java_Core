package hashmap;

import java.util.HashMap;

public class Demo1 {
	public static void main(String[] args) {
		
		HashMap hm = new HashMap();
		
//		put() - create a new entry in the Map
		
		hm.put(10, "Java");
		hm.put("HTML", 12.45);
		hm.put(43.65, false);
		hm.put(null, 'A');
		
		System.out.println(hm);
		
		System.out.println("----------------------");

		
//		Size() - returns the number of entries in a Map
		System.out.println("Size : " + hm.size());
		
		System.out.println("----------------------");
		
//		get() - returns the value based on key
		System.out.println(hm.get(10));
		System.out.println(hm.get("HTML"));
		System.out.println(hm.get(null));
		
		System.out.println("----------------------");

		System.out.println(hm);
		
//		remove() - delete the entry based on key
		hm.remove(43.65);
		System.out.println(hm);
		
		System.out.println("----------------------");

//		containsKey() - checks if the key is exists in the Map
		System.out.println(hm.containsKey("HTML"));
		System.out.println(hm.containsKey("SQL"));
		
		System.out.println("----------------------");
		
//		containsValue() - checks if the value is exists in the Map
		System.out.println(hm.containsValue("Java"));
		System.out.println(hm.containsValue("Git"));

		System.out.println("----------------------");
		
//		isEmpty() - checks if the Map is empty or not
		System.out.println(hm.isEmpty());
		
		System.out.println("----------------------");

		
//		clear() - deletes all the entries from the Map
		
		hm.clear();
		
		System.out.println(hm.isEmpty());
		
		System.out.println("----------------------");




		
	}

}
