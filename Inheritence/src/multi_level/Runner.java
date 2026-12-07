package multi_level;

public class Runner {
	public static void main(String[] args) {
		Vehicle v1 = new Vehicle();
		System.out.println(v1.brand);
		v1.start();
		v1.stop();
		
		Car c1 = new Car();
		System.out.println(c1.brand);
		System.out.println(c1.model);
		c1.start();
		c1.stop();
		c1.turnSportsMode();
		
		ElectricCar ev = new ElectricCar();
		System.out.println(ev.brand);
		System.out.println(ev.model);
		System.out.println(ev.battery);
		ev.start();
		ev.stop();
		ev.turnSportsMode();
		ev.charge();
		
		
	}

}
