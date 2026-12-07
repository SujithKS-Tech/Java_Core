package com;

public class App {
	public static void main(String[] args) {
		ElectricCar ev= new ElectricCar();
		ev.start();
		ev.stop();
		ev.checkpressure();
		ev.openboot();
		ev.chargebattery();
		
		System.out.println("*************************");
		
		Car c1=new ElectricCar();
		c1.start();
		c1.openboot();
		c1.chargebattery();
		c1.stop();
		
		System.out.println("*************************");
		
		Vehicle v1=new ElectricCar();
		v1.start();
		v1.stop();
		v1.chargebattery();
	}
}
