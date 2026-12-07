package static_block;

public class Demo {
static {
	System.out.println("Inside the static block 1 ");
	}
public static void main(String[] args) {
	System.out.println("Inside the main()");
}
static {
	System.out.println("Inside the static block 2 ");
	}
static {
	System.out.println("Inside the static block 3 ");
	}
}
