package conditionalstatements;
import java.util.Scanner;
class Elseif2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter the marks");
				int n=sc.nextInt();
		
		if (n>=90)
		{
		System.out.println("Super Exellent!");
		}
		else if (n>=75&&n<90)
		{
			System.out.println("Very Good!");
		}
		else if (n>=50&&n<75)
		{
			System.out.println("Average");
		}
		else
		{
			System.out.println("Idiot....Study well");
		}

	}

}