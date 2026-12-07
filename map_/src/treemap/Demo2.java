package treemap;

import java.util.Set;
import java.util.TreeMap;

public class Demo2 {
	public static void main(String[] args) {
		TreeMap<String, Double> tm = new TreeMap<String, Double>();
		
		tm.put("Mango",250.23);
		tm.put("Apple",180.56);
		tm.put("Kivi", 90.95);
		tm.put("Avacado", 799.50);
		tm.put("Grapes", 50.45);
		
		for(String s : tm.keySet()) {
			System.out.println(s + " -> " + tm.get(s));
		}

	}
}


