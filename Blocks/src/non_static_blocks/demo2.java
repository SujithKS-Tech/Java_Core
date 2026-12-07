package non_static_blocks;

public class demo2 {
	{
	System.out.println("inside non static block 1");
}
	{
	System.out.println("inside non static block 2");
}
	public static void main(String[] args) {
		System.out.println("inside main()");
	demo2 d2 = new demo2();
	}
	{
	System.out.println("inside non static block 3");
	}
}
	

