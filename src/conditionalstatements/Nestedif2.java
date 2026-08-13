package conditionalstatements;
import java.util.Scanner;
public class Nestedif2 {

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int a=sc.nextInt();
		
		if (a>0)
		{
			if(a%2==0)
			    System.out.println("positive and even");
			else
				System.out.println("Positive and odd");
		}
		else
		{
			if(a<0)
			{
			if (a%2==0)
				System.out.println("odd and even");
			else
				System.out.println("negative and odd");
		}
	else
		{
			System.out.println("number is 0");
		}
		// TODO Auto-generated method stub

	}

}
}
