package abstraction;

public class SBI implements ATM {
	double balance;

	@Override
	public void checkBalance() {
		System.out.println("Available Balance : "+balance+" Rs");
		System.out.println("---------------------------------");
	}

	@Override
	public void withdraw() {
		
		System.out.println("Enter the amount to be Withdrawn : ");
		double amt=sc.nextDouble();
		if(amt<=balance) {
		balance=balance-amt;
		System.out.println("Withdraw Successful!");
		checkBalance();
		} else {
			System.out.println("Insufficient Balance");
			System.out.println("---------------------------------");
		}
		
	}

	@Override
	public void deposit() {
		
		System.out.println("Enter the amount to be Deposited : ");
		double amt=sc.nextDouble();
		balance=balance+amt;
		System.out.println("Amount deposited Successfully!");
		checkBalance();
	}
}
