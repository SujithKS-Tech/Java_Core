package static_block;

public class Demo2 {
	static int a;
	static {
		a=20;
	}
	public static void main(String[] args) {
		System.out.println(a);
        a=60;
        System.out.println(a);
	}
	static {
		a=40;
	}
}
