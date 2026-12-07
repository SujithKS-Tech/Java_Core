package Checked;
import java.io.FileNotFoundException;
import java.io.FileReader;
public class example_1 {
public static void main(String[] args) {
	System.out.println("Start");
	try {
	FileReader fr=new FileReader("demo.txt");
	System.out.println("File is Available");
	}
	catch(FileNotFoundException e)
	{
		//e.printStackTrace();
		System.out.println(e.getMessage());
	}
	System.out.println("End");
}
}
