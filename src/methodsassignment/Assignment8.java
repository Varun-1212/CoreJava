package methodsassignment;

import java.util.Scanner;

public class Assignment8 {

	public static void main(String[] args) {
		
	amount();

	}
	public static void amount() {
		Scanner sc= new Scanner(System.in);
				
	    System.out.println("enter amount");
		int amount=sc.nextInt();
		
		int balance=800;
		
		if(balance>amount)
		{
			System.out.println("remaining balance "+(balance-amount));
		}
		else
		{
			System.out.println("Insufficient balance");
		}
	}

}
