package map.hashmap;

public class Country {

	int code;
	String name;
	String population;
	
	public Country(int code, String name, String population) {
		this.code = code;
		this.name = name;
		this.population = population;
	}
	
	@Override
	public String toString() {
		return code+" "+name+" "+population+" ";
	}
	
	@Override
	public int hashCode() {
		return code;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if(obj instanceof Country) {
	    	Country c = (Country)obj;
	    	return this.code == c.code;
	    }
	    return false;
	}
	
	
	

}
