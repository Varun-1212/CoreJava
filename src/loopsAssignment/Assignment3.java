//ask user to enter a no. until they enter 0 using do while
package loopsAssignment;
import java.util.Scanner;

public class Assignment3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int n;
		
		do
		{
		System.out.println("enter a number");	
		n=sc.nextInt();
		}
	    while(n!=0);
        
		System.out.println("Ended");
	}

}
