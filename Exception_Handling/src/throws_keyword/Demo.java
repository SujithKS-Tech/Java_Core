package throws_keyword;

public class Demo {
void PrintNumbers() throws InterruptedException {
	for(int i=1; i<=5; i++) {
		System.out.println(i);
		Thread.sleep(1000);
	}
}
public static void main(String[] args) {
	System.out.println("Start");
	Demo d1=new Demo();
	try
	{
		d1.PrintNumbers();
	}
	catch(InterruptedException e)
	{
		System.out.println(e.getMessage());
	}
	System.out.println("End");
}
}
