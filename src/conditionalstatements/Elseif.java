package conditionalstatements;
import java.util.Scanner;
class Elseif {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter a Number");
				int n=sc.nextInt();
		
		if (n<=20)
		{
		System.out.println("Low");
		}
		else if (n<=50&&n>20)
		{
			System.out.println("Medium");
		}
		else
		{
			System.out.println("High");
		}
		// TODO Auto-generated method stub

	}

}