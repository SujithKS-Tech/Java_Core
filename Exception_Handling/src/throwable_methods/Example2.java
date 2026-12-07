package throwable_methods;

public class Example2 {
	public static void main(String[] args) {
		System.out.println("Start");
		try
		{
			System.out.println(20/0);
			throw new ArithmeticException();
		}
		catch(ArithmeticException e)
		{
		String message=e.getMessage();
				System.out.println(message);
				//OR
				System.out.println(e.getMessage());
		}
		System.out.println("End");
	}
}
