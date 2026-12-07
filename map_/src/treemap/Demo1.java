package treemap;

import java.util.Set;
import java.util.TreeMap;

public class Demo1 {
	public static void main(String[] args) {
		TreeMap<Integer, String> tm = new TreeMap<Integer, String>();
		
		tm.put(4, "B");
		tm.put(3, "A");
		tm.put(1, "E");
		tm.put(5, "C");
		tm.put(2, "D");
		
		Set<Integer> keys = tm.keySet();
		for(int i : keys) {
			System.out.println(i + " -> " + tm.get(i));
		}

	}

}
