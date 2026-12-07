package iterator_user_defined_objects;

public class Car {
	
	String brand;
	double price;
	String colour;
	
	public Car(String brand, double price, String colour) {
		this.brand = brand;
		this.price = price;
		this.colour = colour;
	}
	
	@Override
	public String toString() {
		return brand + " " + price + " " + colour;
	}
	
	

}
