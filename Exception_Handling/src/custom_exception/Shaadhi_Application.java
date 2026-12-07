package custom_exception;

import java.util.Scanner;
public class Shaadhi_Application {
public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.println("START");
	System.out.println("Enter your age:");
	int age=scan.nextInt();
	if(age>=18) {
		System.out.println("Get married Soon");
	}else {
		try {
			throw new InvalidAgeException("Ruko zara,Sabr Karo");
		}
		catch(InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
		
	}
	System.out.println("END");
}
}
