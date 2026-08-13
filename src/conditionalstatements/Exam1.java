package conditionalstatements;
import java.util.Scanner;
public class Exam1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number");
		int a=sc.nextInt();
		
		if (a<20)
		{
			a=a+5;
			System.out.println(a);
		if(a>21)
		{
	        a=a-2;
			System.out.println(a);
		}
		}
		// TODO Auto-generated method stub

	}

}