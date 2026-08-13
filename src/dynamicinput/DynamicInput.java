package dynamicinput;
import java.util.Scanner;

public class DynamicInput {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter Name");
		String name = sc.nextLine();
		
		System.out.println("Enter age");
		int age=sc.nextInt();
		
		System.out.println("Enter Grade");
		char grade=sc.next().charAt(0);
	}

}