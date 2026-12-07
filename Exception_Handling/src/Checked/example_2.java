package Checked;

public class example_2 {
public static void main(String[] args) {
	System.out.println("Start");
	try {
		
		//Step 1 of jdbc
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Class was found in the project");
	}
	catch(ClassNotFoundException e) {
		//e.printStackTrace();
		System.out.println(e.getMessage());
	}
	
	System.out.println("End");
}
}
