package hybrid;

public class SmartPhone {
	double price;
	String brand;
	String model;
	
	void call() {
		System.out.println("calling feature is available in " + brand+" " + model+" ");
	}
    void message() {
    	System.out.println("message feature is available in " + brand+" " +model+" ");
    }
    void details() {
    	System.out.println("Brand name:" + brand);
    	System.out.println("model name:" + model);
    	System.out.println("price:" + price);
    	
    }
}
