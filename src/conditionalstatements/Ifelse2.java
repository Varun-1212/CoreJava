package conditionalstatements;
import java.util.Scanner;
class Ifesle2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		        int b=500;
				
				System.out.println("Enter the withdrawal amount");
				int w=sc.nextInt();
				

		
		if (b>=w&&(w%100==0))
		{
		System.out.println("Withdrawal Succesful!");
		System.out.println("Balance amount is : "+(b-w));
		}
		else
		{
			System.out.println("Balance not sufficient or not multiple of 100");
			System.out.println("Balance amount is :"+b);
		}

	}
}