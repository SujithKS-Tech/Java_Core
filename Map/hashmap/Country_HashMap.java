package map.hashmap;

import java.util.HashMap;
import java.util.Set;

public class Country_HashMap {
	public static void main(String[] args) {
		Country c1 = new Country(91, "India", "1.6B");
		Country c2 = new Country(81, "Japan", "123M");
		Country c3 = new Country(61, "Australia", "28M");
		Country c4 = new Country(61, "Australia", "28M");
		Country c5 = new Country(60, "Spain", "49.9M");
		Country c6 = new Country(55, "Brazil", "214M");
		Country c7 = new Country(55, "Brazil", "214M");
		
		HashMap<Country, String> countries = new HashMap<Country, String>();
		countries.put(c1, "Asia");
		countries.put(c2, "Asia");
		countries.put(c3, "Australia");
		countries.put(c4, "Australia");
		countries.put(c5, "Europe");
		countries.put(c6, "South America");
		countries.put(c7, "South America");
		
		System.out.println("Size : "+countries.size()+"\n");
		
		Set<Country> keys = countries.keySet();
		for(Country c : keys) {
		System.out.println(c);
		}	
		
		 Set<Country> allKeys = countries.keySet();
		    for(Country c : allKeys) {
		    	System.out.println(c + "-->" + countries.get(c));
		    }
		    
		    
	}

}
