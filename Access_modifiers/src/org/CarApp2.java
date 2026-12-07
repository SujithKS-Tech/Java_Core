package org;
//Accessing private class in different class different package
//Not possible
import com.Car;
public class CarApp2 {
	public static void main(String[] args) {
		Car c1=new Car();
		System.out.println(c1.cost);
		c1.start();
	}

}
