package map.hashmap;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;

public class Demo2 {
	public static void main(String[] args) {
		
		HashMap<Integer, String> pinCode = new HashMap<Integer, String>();
		
		pinCode.put(560076, "Bengaluru");
		pinCode.put(560068, "Bengaluru");
		pinCode.put(461771, "Narmadapuram");
		pinCode.put(574103, "Mangalore");
		pinCode.put(577401, "Shivamogga");
		
		System.out.println("Size : " + pinCode.size());
		
		/*keySet() - */
		System.out.println("\nAll keys in the Map");
		Set<Integer> keys = pinCode.keySet();
		for(int i : keys) {
			System.out.println(i);
		}
		
		/*valueSet() - */
		System.out.println("\nAll values in the Map");
		Collection<String> values = pinCode.values();
		for(String s : values) {
			System.out.println(s);
		}
		
	    System.out.println("\nAll Keys in the Map");
	    Set<Integer> allKeys = pinCode.keySet();
	    for(int i : allKeys) {
	    	System.out.println(i + "-->" + pinCode.get(i));
	    }
 		
	}

}
