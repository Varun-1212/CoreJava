//method to take age and return if eligible to vote or not
package methodsassignment;

import java.util.Scanner;

public class Assignment
{

	public static void main(String[] args)
	{
		vote();
			
	}
	public static void vote()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter age");
        int a=sc.nextInt();
		if(a>18)
		{
			System.out.println("eligible to vote");
		}
		else
		{
			System.out.println("not eligible to vote");
		}
	}

}
