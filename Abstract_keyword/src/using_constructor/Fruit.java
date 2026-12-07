package using_constructor;

abstract class Fruit {
	String type;
	Fruit(String type){
		System.out.println("Fruit object created");
		this.type=type;
	}

}
