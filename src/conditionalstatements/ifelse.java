package conditionalstatements;
import java.util.Scanner;
public class ifelse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the marks");
		int a=sc.nextInt();
		
		System.out.println("Enter Family Income");
		int b=sc.nextInt();
		


if (a>=85&&b<=300000)
{
System.out.println("Eligible for Scholarship");
}
else
{
	System.out.println("Not eligible");
}

}
}
