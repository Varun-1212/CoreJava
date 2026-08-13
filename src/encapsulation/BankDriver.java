package encapsulation;

public class BankDriver {

	public static void main(String[] args) {
				
		Bank b = new Bank();
		
		b.setbalance(20000);
		
		b.setamount(1000);
		
		System.out.println("Amount is : "+b.getamount());
		System.out.println("Balance is : "+b.getbalance());

	}

}
