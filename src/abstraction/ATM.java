package abstraction;

import java.util.Scanner;

public interface ATM {
	Scanner sc=new Scanner(System.in);
	void checkBalance();
	void withdraw();
	void deposit();
}
