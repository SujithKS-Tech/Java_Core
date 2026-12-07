package throws_keyword;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Telivision {
	
public void display()throws ArithmeticException{
	System.out.println(10/0);
}
public void read()throws FileNotFoundException,ClassNotFoundException{
	System.out.println("Start of read()");
	FileReader fr=new FileReader("test.txt");
	Class.forName("com.mysql.cj.jdbc.Driver");
	System.out.println("End of read()");
}
}
