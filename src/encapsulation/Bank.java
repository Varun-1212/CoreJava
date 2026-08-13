package encapsulation;

public class Bank {

	private int amount;
	private int balance;
	
	
	public void setbalance(int balance) {
		this.balance=balance;
	}
	
	public void setamount(int amount) {
		
		if((amount>0)&&(balance>15000)) {
	
			this.amount=amount;
			this.balance=balance-amount;
			
		}
		
		else {
			System.out.println("Error");
		}
	}
	
	
	
	public int getbalance() {
		return balance;
	}
	public int getamount() {
		return amount;
	}
}
