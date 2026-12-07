package custom_exception;
import java.util.Scanner;
public class ATM {
public static void main(String[] args) {
	System.out.println("START");
	Scanner scan=new Scanner(System.in);
	int balance=10000;
	System.out.println("Enter amount to withdraw");
	int amount=scan.nextInt();
	
	if(amount<=balance) {
		System.out.println(amount+"Withdrawn Successfully");
		System.out.println("Available balance:"+(balance-amount));
	}else {
		try
		{
		throw new InsufficientBalanceException("Insufficient Balance in the Bank");
		}
		catch(InsufficientBalanceException e)
		{
			System.out.println(e.getMessage());
		}
	}
	System.out.println("END");
	
}
}
