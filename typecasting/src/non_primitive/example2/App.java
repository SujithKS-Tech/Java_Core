package non_primitive.example2;

public class App {
public static void main(String[] args) {
	Vehicle v=new Car(); 
	System.out.println(v.brand);
	v.start();
	System.out.println();
	Car c=(Car) v;
	System.out.println(c.brand);
	System.out.println(c.model);
	c.start();
	c.changegear();
}
}
