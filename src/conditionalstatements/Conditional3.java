package conditionalstatements;
import java.util.Scanner;
class Conditional3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter number 1");
				int a=sc.nextInt();
				
				System.out.println("Enter number 2");
				int b=sc.nextInt();
				
				System.out.println("Enter number 3");
				int c=sc.nextInt();
		
		if (a>b&&a>c)
		{
		System.out.println("Largest number is : "+a);
		}
		else if (b>a&&b>c)
		{
			System.out.println("Largest number is :"+b);
		}
		else if (c>a&&c>b)
		{
			System.out.println("Largets number is :"+c);
		}

	}
}
