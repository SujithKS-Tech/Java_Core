package abstraction;

public class App {
	public static void main(String[] args) {
		Bank b=new ATM();
		b.checkbalance();
		b.deposit(5000);
		b.checkbalance();
		b.withdraw(2000);
		b.checkbalance();
		
	}

}
