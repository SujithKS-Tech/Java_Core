package throwable_methods;
public class Example {
	public static void main(String[] args) {
		System.out.println("Start");
		try
		{
			System.out.println(20/0);
			throw new ArithmeticException();
		}
		catch(ArithmeticException e)
		{
			e.printStackTrace();
		}
		System.out.println("End");
	}
}
	

