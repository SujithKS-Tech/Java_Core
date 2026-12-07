package hashmap;

import java.util.LinkedHashMap;
import java.util.Set;

public class Country_LinkedHashMap {
	
	public static void main(String[] args) {
		
		Country c1 = new Country(91, "India", "1.6B");
		Country c2 = new Country(81, "Japan", "123 M");
		Country c3 = new Country(55, "Brazil", "125 M");
		Country c4 = new Country(60, "Spain", "68 M");
		Country c5 = new Country(60, "Spain", "68 M");
		Country c6 = new Country(61, "Australia", "28 M");
		Country c7 = new Country(61, "Australia", "28 M");
		
		LinkedHashMap<Country, String> hs = new LinkedHashMap<Country, String>();
		
		hs.put(c1,"Asia");
		hs.put(c2,"Asia");
		hs.put(c3,"Sount America");
		hs.put(c4,"Europe");
		hs.put(c5,"Europe");
		hs.put(c6,"Australia");
		hs.put(c7,"Australia");
		
		System.out.println("Size : " + hs.size() + "\n");
		
		Set<Country> keys = hs.keySet();
		for(Country c : keys) {
			System.out.println(c + " -> " + hs.get(c));
		}

		
	}

}
