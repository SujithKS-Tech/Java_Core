package com;

public class Bike {
	private int cost=200000;
	private void start() {
		int servicecost=5000;
		System.out.println("Bike under service");
		System.out.println("Bike service cost:"+servicecost);
	}
	private void stop(){
		int partscost=8000;
		System.out.println("Bike under maintainance");
		System.out.println("Bike parts:"+partscost);
		
	}
	public void charge() {
		System.out.println("Bike is charging");
	}
	public void controle() {
		System.out.println("bike is under controle");
	}
	private Bike() {
		System.out.println("Bike object created");
	}
	public static void main(String[] args) {
		Bike b1 = new Bike();
		System.out.println(b1.cost);
		b1.start();
		b1.stop();
		b1.charge();
	}

}
