package conditionalstatements;
import java.util.Scanner;
public class Nestedif {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int a=sc.nextInt();


if ((a>0)&&(a%2==0))
{
     System.out.println("Positive and even");
}
else if ((a<0)&&(a%2==0))
{
		System.out.println("negative and even");
	}
else if ((a>0)&&(a%2!=0))
	{
		System.out.println("positive and odd");
	}
else if ((a<0)&&(a%2!=0))
{
	System.out.println("Negative and odd");
}
else
{
	System.out.println("number is 0");
	}
}
}

