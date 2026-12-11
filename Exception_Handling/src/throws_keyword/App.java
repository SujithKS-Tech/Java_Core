package throws_keyword;

import java.io.FileNotFoundException;

public class App {
public static void main(String[] args) {
	System.out.println("Start");
	Telivision tv=new Telivision();
	try
	{
		tv.display();
	}
	catch(ArithmeticException e) {
		System.out.println(e.getMessage());
	}
	try
	{
		tv.read();
	}
	catch(FileNotFoundException e) 
	{
		System.out.println(e.getMessage());
	}
	
	catch(ClassNotFoundException e)
	{
		System.out.println(e.getMessage());
	}
	System.out.println("End");
	}
}

