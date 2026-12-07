package comparator;

public class Shoes implements Comparable<Shoes>{
	String brand;
	String color;
	Integer size;
	Double price;
	public Shoes(String brand, String color, int size, double price) {
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.price = price;
	}
	@Override
	public String toString() {
		return brand+" "+color+" "+size+" "+price+" ";
	}
	
    @Override
    public int compareTo(Shoes anotherShoes) {
    	return this.brand.compareTo(anotherShoes.brand);
    }
	
}
