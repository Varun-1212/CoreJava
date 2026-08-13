package abstraction;
class BOI implements ATM
{

	@Override
	public void checkBalance() {
		System.out.println("1");
		
	}

	@Override
	public void withdraw() {
		System.out.println("2");
		
	}

	@Override
	public void deposit() {
		System.out.println("3");
		
	}
	
}
class BOB implements ATM
{

	@Override
	public void checkBalance() {
		System.out.println("Hiiiii");
		
	}

	@Override
	public void withdraw() {
		System.out.println("Byeeee");
		
	}

	@Override
	public void deposit() {
		System.out.println("Hello");
		
	}
	
	
}
public class Driver {
public static void main(String[] args) {

	ATM a1=new BOB();
	ATM a2=new BOI();
	a1.checkBalance();
	a1.deposit();
	a1.withdraw();
	a2.checkBalance();
	a2.deposit();
	a2.withdraw();
}

}
