package constructor_overloading;

public class Product {
	Product(){
		System.out.println("Shoes Purchased Successfully");
		}
	Product(int price){
		System.out.println("Price:"+ price);
		}
	Product(String brand){
		System.out.println("Brand:"+ brand);
		}
	Product(String model,int discount){
		System.out.println("model:" + model);
		System.out.println("Discount:"+ discount+"%");
		}

}
