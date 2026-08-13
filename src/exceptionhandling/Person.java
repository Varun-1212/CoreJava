//Custom Exception
package exceptionhandling;

import java.util.Scanner;

public class Person {
public static void main(String[] args) {
	System.out.println("Start");
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter age");
	int age=sc.nextInt();
	if(age>18) {
	System.out.println("Eligible for Voting");
	}
	else {
		try
		{
			throw new VoteNotEligibleException("Only Age of 18 above are elible for Vote");
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
			
	}
	System.out.println("End");
}
}
