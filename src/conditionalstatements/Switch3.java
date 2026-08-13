package conditionalstatements;
import java.util.Scanner;
public class Switch3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a choice");
		System.out.println("1 for Bike");
		System.out.println ( "2 for Auto");
		System.out.println ("3 for Car");
		System.out.println ("4 for Lorry");
		int a=sc.nextInt();
		
				switch (a)
				{
				
				case 1: System.out.println("Petrol");
					break;
					
				case 2: System.out.println("LPG");
					break;
					
				case 3 :System.out.println("Diesel/Petrol");
				   break;
				   
				case 4: System.out.println("Diesel");
				  break;
				  
				default :System.out.println("nothing");
				}
		// TODO Auto-generated method stub

	}

}
