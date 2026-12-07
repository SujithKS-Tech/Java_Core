package hashmap;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class Demo2 {
	public static void main(String[] args) {
		HashMap<Integer, String> pinCodes = new HashMap<Integer, String>();
		
		pinCodes.put(560076, "Bengaluru");
		pinCodes.put(560068, "Bengaluru");
		pinCodes.put(577213, "Davangere");
		pinCodes.put(574103, "Mangaluru");
		pinCodes.put(577401, "Shivamoge");

		System.out.println("SIze : " + pinCodes.size());
		
		//keySet()
		System.out.println("\nAll Keys in the Map");
		Set<Integer> keys = pinCodes.keySet();
		for(int i : keys) {
			System.out.println(i);
		}
		
		//values()
		System.out.println("\nAll Values in the Map");
		Collection<String> values = pinCodes.values();
		for(String s : values) {
			System.out.println(s);
		}
		
		System.out.println("\nAll keys in the Map");
		Set<Integer> allkeys = pinCodes.keySet();
		for(int i : allkeys) {
			System.out.println(i + "->" + pinCodes.get(i));
		}
	}

}
