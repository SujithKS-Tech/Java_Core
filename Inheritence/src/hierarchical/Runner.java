package hierarchical;

public class Runner {
	public static void main(String[] args) {
		Tiger t1 = new Tiger();
		t1.type="wild";
		t1.name="sheru";
		t1.details();
		t1.eat();
		t1.sleep();
		t1.roar();
		t1.hunt();
		
		Cow c1 = new Cow();
		c1.type="pet";
		c1.name="peru";
		c1.details();
		c1.eat();
		c1.sleep();
		c1.moo();
		c1.graze();
	}

}
