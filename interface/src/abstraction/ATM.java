package abstraction;

public class ATM implements Bank {
int balance=10000;
	@Override
	public void deposit(int amount) {
	System.out.println("Amount Depositing:"+amount);
	balance=balance+amount;
	System.out.println("Amount deposited Successfully");
	}
 
	@Override
	public void withdraw(int amount) {
		System.out.println("Amount Withdrawing:"+amount);
		balance=balance-amount;
		System.out.println("Amount withdrawmn Successfully");
		
	}

	@Override
	public void checkbalance() {
		System.out.println("Available balance:"+balance);
		
	}
	
	
}
