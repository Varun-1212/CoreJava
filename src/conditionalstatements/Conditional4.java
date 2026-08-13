package conditionalstatements;
import java.util.Scanner;
class Conditional4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter the number");
				int n=sc.nextInt();
		
		if (n>0)
		{
		System.out.println("Positive");
		}
		else if (n==0)
		{
			System.out.println("Neutral");
		}
		else
		{
		System.out.print("Negative");
		}

	}
}
