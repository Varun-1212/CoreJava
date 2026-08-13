package abstraction;

import java.util.Scanner;

public class User {
	public static void main(String[] args) {
		
	ATM a=new SBI();
	Scanner sc=new Scanner(System.in);
	boolean flag=true;
	while(flag)
	{
		System.out.println("Welcome to SBI ATM🙏");
		System.out.println("1.Check Balance\n2.Withdraw Amount\n3.Deposit Amount\n4.Exit");
		System.out.println("Enter your Choice");
		int choice=sc.nextInt();
	switch (choice) {
	case 1: {
		
		a.checkBalance();
	} break;
    case 2: {
		
		a.withdraw();
	} break;
    case 3: {
		
		a.deposit();
	} break;
    case 4: {
		
		flag=false;
		System.out.println("Thank you🙏\n---------------------------------");
	} break;
	default:
		System.out.println("Invalid Choice\n---------------------------------");
	}
	}
}
}
