package com;

public class ElectricCar extends Car {

	@Override
	void openboot() {
		System.out.println("opening boot space");
		
	}

	@Override
	void chargebattery() {
		System.out.println("Battery is charging");
	}
	void checkpressure() {
		System.out.println("checking tyre pressure");
	}
}
