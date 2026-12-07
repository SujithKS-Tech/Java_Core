package compile_time;

public class Myntra {
	void purchase() {
		System.out.println("Product purchased from Myntra");
		
	}
	void purchase(int price) {
		System.out.println("Price of the Product is:"+price);
		
	}
	void purchase(String name,int price) {
		System.out.println(name+"is at a price:"+price);
		
	}
	void purchase(String brand) {
		System.out.println("Product is from:" + brand +"brand");
		
	}
}
