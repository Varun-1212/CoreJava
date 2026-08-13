//ask user to enter no. until user enters positive no. using do while
package loopsAssignment;
import java.util.Scanner;

public class Assignment4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int n;
		
		do
		{
		System.out.println("enter a number");	
		n=sc.nextInt();
		}
	    while(n<0);
        
		System.out.println("Ended");
	}

}
