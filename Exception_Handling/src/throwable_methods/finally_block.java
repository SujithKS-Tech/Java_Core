package throwable_methods;

public class finally_block {
	public static void main(String[] args) {
	System.out.println("Start");
	try
	{
		System.out.println(20/0);
		throw new ArithmeticException();
	}
	catch(NullPointerException e)
	{
		System.out.println("Null reference");
	}
	finally {
		System.out.println("Mandatory Lines");
	}
	System.out.println("End");
}
}


