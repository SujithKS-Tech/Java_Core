package non_static_blocks;

public class demo1 {
int x;
{
	System.out.println("initializing non static variables");
	x=10;
}
public static void main(String[] args) {
	demo1 obj1 = new demo1();
	System.out.println(obj1.x);
	demo1 obj2 = new demo1();
	System.out.println(obj2.x);
	
	
}
}
